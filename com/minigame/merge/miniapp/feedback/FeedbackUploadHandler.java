package com.minigame.merge.miniapp.feedback;

import O.O;
import X.C0J9U;
import X.C0JEL;
import X.C0JEQ;
import X.C493130JFk;
import X.C493180JFp;
import X.RunnableC493230JFu;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.appbase.ui.toast.BdpToast;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.minigame.merge.miniapp.feedback.FeedbackUploadHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.util.StorageUtil;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class FeedbackUploadHandler extends ContextService<BdpAppContext> {
    public static final String PATH = new File(StorageUtil.getExternalCacheDir(HostAppInfoUtil.getHostApplication()), "bdp/feedback/tmg").getAbsolutePath();
    public static String TAG = "tmg_FeedbackUploadHandler";

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public void showUploadingConfirmDialog() {
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        C0J9U.LIZLLL(new RunnableC493230JFu(this, currentActivity), true);
    }

    public void startUpload() throws JSONException {
        if (getAppContext().getCurrentActivity() != null) {
            ToastManager.getGlobalInstance().showToast(getAppContext().getCurrentActivity(), "", 30000L, BdpToast.TOAST_ICON_TYPE_LOADING);
        }
        final JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("console", C0JEQ.LIZLLL);
            jSONObject.put("alog", C493130JFk.LIZJ);
            jSONObject.put("performance", C493180JFp.LIZLLL);
            jSONObject.put("event", C0JEL.LIZJ);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.fee2.fee148", "stupl", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        final IpcBaseCallback ipcBaseCallback = new IpcBaseCallback() { // from class: X.0JG3
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public final void onResponse(int i, String str, Object obj) {
                String str2 = (String) obj;
                if (i == 100) {
                    String str3 = FeedbackUploadHandler.TAG;
                    if ("ok".equals(str2)) {
                        BdpLogger.d(FeedbackUploadHandler.TAG, "upLoad feedback success");
                        return;
                    }
                }
                String str4 = FeedbackUploadHandler.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("upLoad feedback fail:");
                sb.append(str2);
                BdpLogger.d(str4, StringBuilderCache.release(sb));
            }
        };
        final String str = "log";
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0IuO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C485620IuL.LIZLLL().uploadFeedback(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), ipcBaseCallback);
            }
        });
        final String str2 = UGCMonitor.TYPE_VIDEO;
        final JSONObject jSONObject2 = new JSONObject();
        try {
            new StringBuilder();
            jSONObject2.put(UGCMonitor.TYPE_VIDEO, O.C(PATH, "ScreenCapture.mp4"));
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.fee2.fee148", "stupvi", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        final IpcBaseCallback ipcBaseCallback2 = new IpcBaseCallback() { // from class: X.0JFy
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public final void onResponse(int i, String str3, Object obj) {
                FeedbackUploadHandler feedbackUploadHandler = this.LIZ;
                String str4 = FeedbackUploadHandler.TAG;
                if (i == 100) {
                    ((BasicUiService) feedbackUploadHandler.getAppContext().getService(BasicUiService.class)).hideToast();
                    if ("ok".equals(obj)) {
                        Activity currentActivity = feedbackUploadHandler.getAppContext().getCurrentActivity();
                        if (currentActivity != null) {
                            C0J9U.LIZLLL(new RunnableC493280JFz(feedbackUploadHandler, currentActivity), true);
                            return;
                        }
                        return;
                    }
                    Activity currentActivity2 = feedbackUploadHandler.getAppContext().getCurrentActivity();
                    if (currentActivity2 == null) {
                        return;
                    }
                    C0J9U.LIZLLL(new RunnableC493280JFz(feedbackUploadHandler, currentActivity2), true);
                    return;
                }
                Activity currentActivity3 = feedbackUploadHandler.getAppContext().getCurrentActivity();
                if (currentActivity3 == null) {
                    return;
                }
                C0J9U.LIZLLL(new C0JG0(feedbackUploadHandler, currentActivity3), true);
            }
        };
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0IuO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C485620IuL.LIZLLL().uploadFeedback(str2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), ipcBaseCallback2);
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
