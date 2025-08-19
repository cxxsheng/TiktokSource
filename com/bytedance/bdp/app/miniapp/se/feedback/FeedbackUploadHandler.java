package com.bytedance.bdp.app.miniapp.se.feedback;

import X.C0JEH;
import X.C0JEJ;
import X.C492990JEw;
import X.C493100JFh;
import X.RunnableC493190JFq;
import X.RunnableC493200JFr;
import X.RunnableC493210JFs;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.ui.toast.BdpToast;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapphost.process.HostProcessBridge;
import com.tt.miniapphost.util.StorageUtil;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class FeedbackUploadHandler extends ContextService<BdpAppContext> {
    public static final String PATH;
    public static String TAG = "tma_FeedbackUploadHandler";

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public void showErrorDialog() {
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        ThreadUtil.runOnUIThread(new RunnableC493200JFr(this, currentActivity));
    }

    public void showSuccessDialog() {
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        ThreadUtil.runOnUIThread(new RunnableC493190JFq(this, currentActivity));
    }

    public void showUploadingConfirmDialog() {
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        ThreadUtil.runOnUIThread(new RunnableC493210JFs(this, currentActivity));
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(StorageUtil.getExternalCacheDir(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication()));
        sb.append("/TT/feedback/");
        PATH = StringBuilderCache.release(sb);
    }

    public void startUpload() throws JSONException {
        ToastManager.getGlobalInstance().showToast(getAppContext().getCurrentActivity(), "", 30000L, BdpToast.TOAST_ICON_TYPE_LOADING);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("console", C0JEH.LIZLLL);
            jSONObject.put("alog", C493100JFh.LIZJ);
            jSONObject.put("performance", C492990JEw.LJ);
            jSONObject.put("event", C0JEJ.LIZJ);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fee2.fee148", "stupl", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        HostProcessBridge.uploadFeedback("log", jSONObject, new IpcBaseCallback<String>() { // from class: com.bytedance.bdp.app.miniapp.se.feedback.FeedbackUploadHandler.1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, String str2) {
                if (i == 100 && "ok".equals(str2)) {
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d(FeedbackUploadHandler.TAG, "upLoad feedback success");
                    }
                } else {
                    if (!DebugUtil.DEBUGLOG) {
                        return;
                    }
                    String str3 = FeedbackUploadHandler.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("upLoad feedback fail:");
                    sb.append(str2);
                    BdpLogger.d(str3, StringBuilderCache.release(sb));
                }
            }
        });
        JSONObject jSONObject2 = new JSONObject();
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(PATH);
            sb.append("ScreenCapture.mp4");
            jSONObject2.put(UGCMonitor.TYPE_VIDEO, StringBuilderCache.release(sb));
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.se.fee2.fee148", "stupvi", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        HostProcessBridge.uploadFeedback(UGCMonitor.TYPE_VIDEO, jSONObject2, new IpcBaseCallback<String>() { // from class: com.bytedance.bdp.app.miniapp.se.feedback.FeedbackUploadHandler.2
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, String str2) {
                if (i == 100) {
                    ToastManager.getGlobalInstance().hideToast();
                    if ("ok".equals(str2)) {
                        FeedbackUploadHandler.this.showSuccessDialog();
                        return;
                    } else {
                        FeedbackUploadHandler.this.showErrorDialog();
                        return;
                    }
                }
                FeedbackUploadHandler.this.showErrorDialog();
            }
        });
    }

    public FeedbackUploadHandler(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    public final boolean LIZ(File file) {
        if (file.isDirectory()) {
            for (String str : file.list()) {
                if (!LIZ(new File(file, str))) {
                    return false;
                }
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }
}
