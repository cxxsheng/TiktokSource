package com.ss.bduploader.logupload;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.bduploader.BDUploadLog;
import com.ss.bduploader.BDUploadUtil;
import com.ss.bduploader.UploadEventManager;
import com.ss.bduploader.net.BDUploadThreadPool;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class AppLogEngineUploader implements VideoEventEngineUploader {

    public static class Holder {
        public static final AppLogEngineUploader instance = new AppLogEngineUploader();
    }

    public AppLogEngineUploader() {
    }

    public static AppLogEngineUploader getInstance() {
        return Holder.instance;
    }

    public static void logPrint(final JSONObject jSONObject) {
        BDUploadThreadPool.addExecuteTask(new Runnable() { // from class: com.ss.bduploader.logupload.AppLogEngineUploader.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (jSONObject == null) {
                    return;
                }
                BDUploadLog.i("ttmn", "++++++++++++++++");
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    try {
                        String next = itKeys.next();
                        if (next != null) {
                            BDUploadLog.i("ttmn", "++++:" + next + Constants.COLON_SEPARATOR + jSONObject.get(next));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.bdu.logupload.AppLogEngineUploader$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                BDUploadLog.i("ttmn", "++++++++++++++++++++");
            }
        });
    }

    @Override // com.ss.bduploader.logupload.VideoEventEngineUploader
    public void onEventV3(String str, JSONObject jSONObject) throws JSONException {
        if (jSONObject != null && !TextUtils.isEmpty(str)) {
            logPrint(jSONObject);
            if (BDUploadUtil.eventEngineUploader != null) {
                setJsonValue(jSONObject, "upload_log_type", "2");
                BDUploadUtil.eventEngineUploader.onEventV3(str, jSONObject);
                return;
            }
            setJsonValue(jSONObject, "upload_log_type", ProfileManager.VERSION);
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.common.lib.AppLogNewUtils").getMethod("onEventV3", String.class, JSONObject.class), null, new Object[]{str, jSONObject});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.bdu.logupload.app28", "oev3", "java/lang/Exception", ProfileManager.VERSION);
                setJsonValue(jSONObject, "upload_log_type", "0");
                UploadEventManager.instance.putEvent(jSONObject);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    private JSONObject setJsonValue(JSONObject jSONObject, String str, String str2) throws JSONException {
        try {
            jSONObject.put(str, str2);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.bdu.logupload.app28", "setJsonValue", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }
}
