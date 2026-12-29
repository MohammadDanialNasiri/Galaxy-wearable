package com.example.wearableregionfix;
import android.content.Context;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodReplacement;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
public final class Hook implements IXposedHookLoadPackage {
 @Override public void handleLoadPackage(XC_LoadPackage.LoadPackageParam p) {
  if (!"com.samsung.android.app.watchmanager".equals(p.packageName)) return;
  try {
   XposedHelpers.findAndHookMethod("com.samsung.android.app.global.utils.GoogleRequirementUtils", p.classLoader, "isChinaEdition", Context.class, XC_MethodReplacement.returnConstant(false));
   XposedBridge.log("WearableRegionFix: hook installed in " + p.processName);
  } catch (Throwable t) { XposedBridge.log(t); }
 }
}
