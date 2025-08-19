package com.tt.miniapphost.util;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.process.callback.IpcCallback;
import com.tt.miniapphost.process.callback.IpcCallbackManagerProxy;
import com.tt.miniapphost.process.data.CallerProcess;
import com.tt.miniapphost.process.helper.AsyncIpcHandler;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ProcessIpcUtil {
    public static int com_tt_miniapphost_util_ProcessIpcUtil_1487063914_android_app_ActivityManager$RunningAppProcessInfo_importance(ActivityManager.RunningAppProcessInfo runningAppProcessInfo) {
        if (HeliosOptimize.shouldSkip(10000003, runningAppProcessInfo)) {
            return runningAppProcessInfo.importance;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(10000003, runningAppProcessInfo, objArr)) {
            return runningAppProcessInfo.importance;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "I");
        extraInfo.setHashTokenValue(1487063914);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int i = runningAppProcessInfo.importance;
        heliosApiHook.postInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, Integer.valueOf(i), extraInfo, true);
        return i;
    }

    public static List com_tt_miniapphost_util_ProcessIpcUtil_1487063914_android_app_ActivityManager_getRunningAppProcesses(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(1487063914);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, "java.util.List", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (List) resultPreInvoke.getReturnValue();
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, runningAppProcesses, extraInfo, true);
        return runningAppProcesses;
    }

    public static boolean isCurrentAppForeground(Context context) {
        List<ActivityManager.RunningAppProcessInfo> listCom_tt_miniapphost_util_ProcessIpcUtil_1487063914_android_app_ActivityManager_getRunningAppProcesses = com_tt_miniapphost_util_ProcessIpcUtil_1487063914_android_app_ActivityManager_getRunningAppProcesses((ActivityManager) context.getSystemService("activity"));
        if (listCom_tt_miniapphost_util_ProcessIpcUtil_1487063914_android_app_ActivityManager_getRunningAppProcesses != null && !listCom_tt_miniapphost_util_ProcessIpcUtil_1487063914_android_app_ActivityManager_getRunningAppProcesses.isEmpty()) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : listCom_tt_miniapphost_util_ProcessIpcUtil_1487063914_android_app_ActivityManager_getRunningAppProcesses) {
                if (com_tt_miniapphost_util_ProcessIpcUtil_1487063914_android_app_ActivityManager$RunningAppProcessInfo_importance(runningAppProcessInfo) == 100 && runningAppProcessInfo.importanceReasonCode == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static AsyncIpcHandler generateAsyncIpcHandlerFromBundle(Bundle bundle) {
        String string = bundle.getString("ma_callerProcessIdentify");
        int i = bundle.getInt("ma_callbackId", 0);
        if (!TextUtils.isEmpty(string) && i != 0) {
            return new AsyncIpcHandler(new CallerProcess(string, i));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("generateAsyncIpcHandlerFromBundle error. processIdentify: ");
        sb.append(string);
        sb.append(" callbackId: ");
        sb.append(i);
        DebugUtil.outputError("ProcessUtil", StringBuilderCache.release(sb));
        return null;
    }

    public static AsyncIpcHandler generateAsyncIpcHandlerFromIntent(Intent intent) {
        String stringExtra = intent.getStringExtra("ma_callerProcessIdentify");
        int intExtra = intent.getIntExtra("ma_callbackId", 0);
        if (!TextUtils.isEmpty(stringExtra) && intExtra != 0) {
            return new AsyncIpcHandler(new CallerProcess(stringExtra, intExtra));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("generateAsyncIpcHandlerFromIntent error. processIdentify: ");
        sb.append(stringExtra);
        sb.append(" callbackId: ");
        sb.append(intExtra);
        DebugUtil.outputError("ProcessUtil", StringBuilderCache.release(sb));
        return null;
    }

    public static AsyncIpcHandler generateAsyncIpcHandlerFromJSONObject(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("ma_callerProcessIdentify");
        int iOptInt = jSONObject.optInt("ma_callbackId", 0);
        if (!TextUtils.isEmpty(strOptString) && iOptInt != 0) {
            return new AsyncIpcHandler(new CallerProcess(strOptString, iOptInt));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("generateAsyncIpcHandlerFromIntent error. processIdentify: ");
        sb.append(strOptString);
        sb.append(" callbackId: ");
        sb.append(iOptInt);
        DebugUtil.outputError("ProcessUtil", StringBuilderCache.release(sb));
        return null;
    }

    public static AsyncIpcHandler generateAsyncIpcHandlerFromUri(Uri uri) {
        int iIntValue;
        String queryParameter = uri.getQueryParameter("ma_callerProcessIdentify");
        try {
            iIntValue = Integer.valueOf(uri.getQueryParameter("ma_callbackId")).intValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.uti.pro72", "geasipchanfuri", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("ProcessUtil", "generateAsyncIpcHandlerFromUri", e);
            iIntValue = 0;
        }
        if (!TextUtils.isEmpty(queryParameter) && iIntValue != 0) {
            return new AsyncIpcHandler(new CallerProcess(queryParameter, iIntValue));
        }
        DebugUtil.outputError("ProcessUtil", "generateAsyncIpcHandlerFromIntent error. processIdentify: " + queryParameter + " callbackId: " + iIntValue);
        return null;
    }

    public static void fillCrossProcessCallbackIntent(Intent intent, IpcCallback ipcCallback) {
        IpcCallbackManagerProxy.getInstance().registerIpcCallback(ipcCallback);
        intent.putExtra("ma_callerProcessIdentify", ProcessUtils.getProcessIdentify());
        intent.putExtra("ma_callbackId", ipcCallback.getCallbackId());
    }

    public static void fillCrossProcessCallbackUri(Uri.Builder builder, IpcCallback ipcCallback) {
        IpcCallbackManagerProxy.getInstance().registerIpcCallback(ipcCallback);
        builder.appendQueryParameter("ma_callerProcessIdentify", ProcessUtils.getProcessIdentify());
        builder.appendQueryParameter("ma_callbackId", String.valueOf(ipcCallback.getCallbackId()));
    }

    public static void transferAsyncIpcHandlerInIntent(AsyncIpcHandler asyncIpcHandler, Intent intent) {
        CallerProcess callerProcess = asyncIpcHandler.getCallerProcess();
        if (callerProcess == null) {
            return;
        }
        intent.putExtra("ma_callerProcessIdentify", callerProcess.getCallerProcessIdentify());
        intent.putExtra("ma_callbackId", callerProcess.getCallerProcessCallbackId());
    }

    public static void fillCrossProcessCallbackJSONObject(JSONObject jSONObject, IpcCallback ipcCallback) throws JSONException {
        IpcCallbackManagerProxy.getInstance().registerIpcCallback(ipcCallback);
        try {
            jSONObject.put("ma_callerProcessIdentify", ProcessUtils.getProcessIdentify());
            jSONObject.put("ma_callbackId", ipcCallback.getCallbackId());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.uti.pro72", "fil1cro2prcal1jsonob", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("ProcessUtil", "fillCrossProcessCallbackInformation fail", e);
        }
    }

    public static void transferAsyncIpcHandlerInJSONObject(AsyncIpcHandler asyncIpcHandler, JSONObject jSONObject) throws JSONException {
        CallerProcess callerProcess = asyncIpcHandler.getCallerProcess();
        if (callerProcess == null) {
            return;
        }
        try {
            jSONObject.put("ma_callerProcessIdentify", callerProcess.getCallerProcessIdentify());
            jSONObject.put("ma_callbackId", callerProcess.getCallerProcessCallbackId());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.uti.pro72", "tra3asipchaninjsonob", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("ProcessUtil", "transferAsyncIpcHandlerInJSONObject fail", e);
        }
    }
}
