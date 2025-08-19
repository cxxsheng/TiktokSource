package com.bytedance.minigame.merge.app.minigame.business.social.share.record;

import O.O;
import X.C0J9U;
import X.C1783070wOM;
import X.C1783090wOO;
import X.C1793520wfD;
import X.C485620IuL;
import X.C496360JRv;
import X.InterfaceC1793510wfC;
import X.InterfaceC1793600wfL;
import X.InterfaceC1793610wfM;
import X.InterfaceC1793660wfR;
import android.app.Activity;
import android.app.Dialog;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.host.BdpGameVideoEditor;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.StopCallback;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import java.io.File;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class PreEditManager extends ContextService<BdpAppContext> implements InterfaceC1793660wfR {
    public JSONObject mAbSettings;
    public InterfaceC1793610wfM mCallback;
    public String mCurOutVideo;
    public Pair<String, Integer> mCurTask;
    public String mFilterType;
    public boolean mHasApplyFilter;
    public Dialog mLoadingDialog;
    public float mProgress;
    public InterfaceC1793510wfC mediaEditListener;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public String getCurOutVideo() {
        return this.mCurOutVideo;
    }

    public String getFilterType() {
        return this.mFilterType;
    }

    public float getProgress() {
        return this.mProgress;
    }

    public boolean isFilterApply() {
        return this.mHasApplyFilter;
    }

    public synchronized void clearCurMembers() {
        this.mCurTask = null;
        this.mCurOutVideo = null;
        this.mediaEditListener = null;
        this.mCallback = null;
    }

    private JSONObject getEffectConfig() {
        if (this.mAbSettings == null) {
            this.mAbSettings = getABSettings();
        }
        JSONObject jSONObject = this.mAbSettings;
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.optJSONObject("effect");
    }

    private int getLoadingLimit() {
        if (this.mAbSettings == null) {
            this.mAbSettings = getABSettings();
        }
        JSONObject jSONObject = this.mAbSettings;
        if (jSONObject == null) {
            return 10000;
        }
        return jSONObject.optInt("loadingLimit");
    }

    private int getTimeLimit() {
        if (this.mAbSettings == null) {
            this.mAbSettings = getABSettings();
        }
        JSONObject jSONObject = this.mAbSettings;
        if (jSONObject == null) {
            return 60;
        }
        return jSONObject.optInt("timeLimit");
    }

    private void showLoading() {
        Dialog loadingDialog = getLoadingDialog(C496360JRv.LJIIJJI(R.string.__res_0x7f115888));
        this.mLoadingDialog = loadingDialog;
        if (loadingDialog != null) {
            C0J9U.LIZLLL(new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.share.record.PreEditManager.4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(PreEditManager.this.mLoadingDialog);
                }
            }, true);
        }
    }

    public void hideLoading() {
        Dialog dialog = this.mLoadingDialog;
        if (dialog != null && dialog.isShowing()) {
            C0J9U.LIZLLL(new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.share.record.PreEditManager.5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    PreEditManager.this.mLoadingDialog.dismiss();
                }
            }, true);
        }
    }

    public boolean isEditing() {
        float f = this.mProgress;
        if (f > 0.0f && f < 1.0f) {
            return true;
        }
        return false;
    }

    private JSONObject getABSettings() {
        String videoPreEditSettings;
        try {
            videoPreEditSettings = C485620IuL.LIZLLL().getVideoPreEditSettings();
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.pro3.hos6", "gvipre1edset1", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("HostProcessBridge", "getVideoPreEditSettings ipc error", e);
            videoPreEditSettings = "";
        }
        if (!TextUtils.isEmpty(videoPreEditSettings)) {
            try {
                return new JSONObject(videoPreEditSettings);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.mi.me.min1.pro3.hos6", "gvipre1edset1", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return null;
            }
        }
        return null;
    }

    public String getPreEditVideoPath() {
        try {
            File currentContextTempDir = ((PathService) getAppContext().getService(PathService.class)).getCurrentContextTempDir();
            if (currentContextTempDir == null) {
                return "";
            }
            new StringBuilder();
            return O.C(currentContextTempDir.getCanonicalPath(), File.separator, "preEditedShareVideo.mp4");
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bu.so.sha.rec.pre37", "gpre1edvipat", "java/io/IOException", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "PreEditManager", e.getStackTrace());
            return "";
        }
    }

    public boolean isTargetUser() {
        JSONObject jSONObjectOptJSONObject;
        if (this.mAbSettings == null) {
            this.mAbSettings = getABSettings();
        }
        JSONObject jSONObject = this.mAbSettings;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("effect")) == null || TextUtils.isEmpty(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) || "{}".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject))) {
            return false;
        }
        return true;
    }

    public synchronized boolean stopPreEditTask() {
        BdpGameVideoEditor bdpGameVideoEditor;
        Pair<String, Integer> pair = this.mCurTask;
        if (pair != null) {
            int iIntValue = ((Integer) pair.second).intValue();
            C1783070wOM c1783070wOM = C1793520wfD.LIZ.LIZ;
            if (c1783070wOM != null && (bdpGameVideoEditor = c1783070wOM.LIZIZ.get(iIntValue)) != null) {
                bdpGameVideoEditor.cancel();
                bdpGameVideoEditor.destroy();
                c1783070wOM.LIZIZ.remove(iIntValue);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cancel task: ");
                sb.append(iIntValue);
                sb.append(" success");
                AppBrandLogger.d("MediaEditImpl", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cancel task success，oldTask = ");
                sb2.append((String) this.mCurTask.first);
                AppBrandLogger.d("PreEditManager", StringBuilderCache.release(sb2));
                this.mProgress = 0.0f;
                if (!TextUtils.isEmpty(this.mCurOutVideo)) {
                    File file = new File(this.mCurOutVideo);
                    if (file.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                }
                clearCurMembers();
                return true;
            }
        }
        return false;
    }

    public PreEditManager(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.mFilterType = "0";
    }

    public boolean isVideoTooLong(String str) {
        if (C1783090wOO.LIZIZ(str) > getTimeLimit() * 1000) {
            return true;
        }
        return false;
    }

    private String createOutputPath(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return new File(new File(str).getParentFile(), "preEditedShareVideo.mp4").getAbsolutePath();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean isVideoEditing(java.lang.String r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            android.util.Pair<java.lang.String, java.lang.Integer> r0 = r1.mCurTask     // Catch: java.lang.Throwable -> L1c
            if (r0 == 0) goto L19
            java.lang.Object r0 = r0.first     // Catch: java.lang.Throwable -> L1c
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0     // Catch: java.lang.Throwable -> L1c
            boolean r0 = android.text.TextUtils.equals(r0, r2)     // Catch: java.lang.Throwable -> L1c
            if (r0 != 0) goto L17
            java.lang.String r0 = r1.mCurOutVideo     // Catch: java.lang.Throwable -> L1c
            boolean r0 = android.text.TextUtils.equals(r0, r2)     // Catch: java.lang.Throwable -> L1c
            if (r0 == 0) goto L19
        L17:
            r0 = 1
            goto L1a
        L19:
            r0 = 0
        L1a:
            monitor-exit(r1)
            return r0
        L1c:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.app.minigame.business.social.share.record.PreEditManager.isVideoEditing(java.lang.String):boolean");
    }

    public void resetPreEditFile(String str) {
        if (isVideoEditing(str)) {
            stopPreEditTask();
            return;
        }
        File file = new File(createOutputPath(str));
        if (!file.exists()) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    private Dialog getLoadingDialog(String str) {
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity != null && !currentActivity.isFinishing()) {
            Dialog loadingDialog = ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).getLoadingDialog(currentActivity, str);
            if (loadingDialog != null) {
                loadingDialog.setCancelable(true);
                loadingDialog.setCanceledOnTouchOutside(false);
            }
            return loadingDialog;
        }
        return null;
    }

    @Override // X.InterfaceC1793660wfR
    public boolean stopRecord(BdpAppContext bdpAppContext, final InterfaceC1793600wfL interfaceC1793600wfL) {
        ((RecordService) bdpAppContext.getService(RecordService.class)).stop(new StopCallback() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.share.record.PreEditManager.2
            @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.StopCallback
            public void onException(Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                interfaceC1793600wfL.fail(th.getLocalizedMessage());
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.StopCallback
            public void onSucceed(String str, int i) {
                interfaceC1793600wfL.success();
            }

            @Override // com.bytedance.minigame.merge.app.minigame.business.social.share.record.callback.StopCallback
            public void onFailed(StopCallback.CallbackType callbackType, String str) {
                interfaceC1793600wfL.fail(callbackType.name());
            }
        });
        return true;
    }

    @Override // X.InterfaceC1793660wfR
    public void getPreEditResult(final String str, InterfaceC1793610wfM interfaceC1793610wfM) {
        this.mHasApplyFilter = false;
        if (!isTargetUser()) {
            AppBrandLogger.d("PreEditManager", "getPreEditResult: not target user");
            interfaceC1793610wfM.onResult("");
            return;
        }
        if (isVideoEditing(str)) {
            showLoading();
            this.mCallback = interfaceC1793610wfM;
            C0J9U.LIZJ(new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.share.record.PreEditManager.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    if (PreEditManager.this.isVideoEditing(str)) {
                        InterfaceC1793510wfC interfaceC1793510wfC = PreEditManager.this.mediaEditListener;
                        if (interfaceC1793510wfC != null) {
                            interfaceC1793510wfC.onFail(-1005, "preEdit timeout");
                            C1783090wOO.LIZLLL(PreEditManager.this.getAppContext(), -1005, 0L);
                        }
                        InterfaceC1793610wfM interfaceC1793610wfM2 = PreEditManager.this.mCallback;
                        if (interfaceC1793610wfM2 != null) {
                            interfaceC1793610wfM2.onResult("");
                            PreEditManager preEditManager = PreEditManager.this;
                            preEditManager.mCallback = null;
                            preEditManager.hideLoading();
                            PreEditManager.this.stopPreEditTask();
                        }
                        AppBrandLogger.d("PreEditManager", "getPreEditResult，timeout,cancel preprocess");
                    }
                }
            }, getLoadingLimit() * 1000);
            return;
        }
        String strCreateOutputPath = createOutputPath(str);
        File file = new File(strCreateOutputPath);
        if (file.exists() && file.length() > 0) {
            this.mHasApplyFilter = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getPreEditResult: preProcess complete = ");
            sb.append(strCreateOutputPath);
            AppBrandLogger.d("PreEditManager", StringBuilderCache.release(sb));
            interfaceC1793610wfM.onResult(strCreateOutputPath);
            return;
        }
        interfaceC1793610wfM.onResult("");
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0169 A[PHI: r6
      0x0169: PHI (r6v2 int) = (r6v1 int), (r6v3 int) binds: [B:69:0x0166, B:67:0x0161] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void preEdit(java.lang.String r19, org.json.JSONArray r20, final X.InterfaceC1793510wfC r21) throws org.json.JSONException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.app.minigame.business.social.share.record.PreEditManager.preEdit(java.lang.String, org.json.JSONArray, X.0wfC):void");
    }
}
