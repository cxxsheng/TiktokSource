package com.ss.android.ugc.aweme.services;

import X.C05CX;
import X.C05CZ;
import X.C0GHI;
import X.C0TDB;
import X.C1893040zFj;
import X.C1FTD;
import X.C1G59;
import X.C503140JhV;
import X.C701690RXo;
import X.C747830TFa;
import X.C749400TLb;
import X.C755690Tds;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.services.utils.SaveLocalMobUtilKt;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.permission.AdoptStoragePermissionAboveR;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.creative.SaveLocalModel;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import java.io.File;
import java.util.List;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import t.TimonTransmit;

/* loaded from: classes5.dex */
public final class SaveVideoToLocalPublishEntrance extends BasePublishEntrance {
    public boolean cancelDownload;
    public final Bundle inputBundle;
    public final View loadingView;
    public final ISaveVideoToLocalListener saveVideoToLocalListener;
    public long startTime;

    public interface ISaveVideoToLocalListener {
        boolean needCopyFile();

        boolean needSendDownloadMobEvent();

        boolean needWaterMask();

        void onCompileComplete(File file);

        void onProgress(int i);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance
    public void toMainActivity() {
    }

    public final Bundle getInputBundle() {
        return this.inputBundle;
    }

    public final View getLoadingView() {
        return this.loadingView;
    }

    private final boolean isMusicOffLine() {
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        if (aVMusic != null && aVMusic.musicStatus == 0) {
            return true;
        }
        return false;
    }

    private final boolean withoutCheck() {
        ISaveVideoToLocalListener iSaveVideoToLocalListener = this.saveVideoToLocalListener;
        if (iSaveVideoToLocalListener != null && !iSaveVideoToLocalListener.needCopyFile()) {
            return true;
        }
        return false;
    }

    public final void doVideoSynthetic() {
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS843S0100000_12(this, 297));
    }

    private final boolean isMusicCopyRightLimit() {
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        if (aVMusic != null && aVMusic.isPreventDownload()) {
            return true;
        }
        return false;
    }

    private final void sendBeginDownloadVideo() {
        ISaveVideoToLocalListener iSaveVideoToLocalListener = this.saveVideoToLocalListener;
        if (iSaveVideoToLocalListener != null && (!iSaveVideoToLocalListener.needCopyFile() || !this.saveVideoToLocalListener.needSendDownloadMobEvent())) {
            return;
        }
        SaveLocalMobUtilKt.mobBeginDownloadVideo(1, getModel());
    }

    private final void doImageBeatVideoSynthetic() {
        showDialogCancelBtn(BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new SaveVideoToLocalPublishEntrance$doImageBeatVideoSynthetic$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, this))), null, null, new SaveVideoToLocalPublishEntrance$doImageBeatVideoSynthetic$compileJob$2(this, null), 3, null));
    }

    public final void hideLoading() {
        if (this.loadingView == null) {
            return;
        }
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            View view = this.loadingView;
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: com.ss.android.ugc.aweme.services.SaveVideoToLocalPublishEntrance.hideLoading.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SaveVideoToLocalPublishEntrance.this.hideLoading();
                    }
                });
                return;
            }
            return;
        }
        View view2 = this.loadingView;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    public final void onCompileComplete() {
        getModel().getSaveLocalModel().setStartCopyFileTime(Long.valueOf(System.currentTimeMillis()));
        File file = new File(getModel().getLocalTempPath());
        ISaveVideoToLocalListener iSaveVideoToLocalListener = this.saveVideoToLocalListener;
        if (iSaveVideoToLocalListener != null) {
            iSaveVideoToLocalListener.onCompileComplete(file);
            if (!iSaveVideoToLocalListener.needCopyFile()) {
                return;
            }
        }
        try {
            if (!file.exists()) {
                C1G59.LJI(C0GHI.LIZIZ, "SaveVideoToLocalPublishEntrance >>> file not exists");
                if (!this.cancelDownload) {
                    sendDownloadStatusEvent(false, "merge_failed");
                    showResult(false);
                    return;
                }
                return;
            }
            if (this.cancelDownload) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(FilesKt__UtilsKt.getNameWithoutExtension(file));
            sb.append(System.currentTimeMillis());
            sb.append(".mp4");
            boolean zIsSaveSuccess = isSaveSuccess(C1893040zFj.LJFF(3, file.getAbsolutePath(), StringBuilderCache.release(sb), true, false, null));
            if (!this.cancelDownload) {
                if (zIsSaveSuccess) {
                    if (getModel().getSaveLocalModel().getStartCopyFileTime() != null) {
                        SaveLocalModel saveLocalModel = getModel().getSaveLocalModel();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Long startCopyFileTime = getModel().getSaveLocalModel().getStartCopyFileTime();
                        Intrinsics.checkNotNull(startCopyFileTime);
                        saveLocalModel.setCopyFileDuration(String.valueOf(jCurrentTimeMillis - startCopyFileTime.longValue()));
                    }
                    sendDownloadStatusEvent(true, "");
                } else {
                    sendDownloadStatusEvent(false, "local_save_failed");
                }
                showResult(zIsSaveSuccess);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.sav24", "ocom4com10", "java/lang/Throwable", ProfileManager.VERSION);
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SaveVideoToLocalPublishEntrance >>> file save failed : ");
            sb2.append(th.getMessage());
            C1G59.LJI(c0ghi, StringBuilderCache.release(sb2));
            if (!this.cancelDownload) {
                sendDownloadStatusEvent(false, "local_save_failed");
                showResult(false);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance
    public void realPublish() {
        C1G59.LJIILIIL(C0GHI.LIZIZ, "SaveVideoToLocalPublishEntrance  >>> begin to save local");
        if (!TargetSdkAdaptKt.needAdaptToTarget33() && !AdoptStoragePermissionAboveR.LIZ() && !CreativePermissionManager.LJFF(9, getContext()) && !withoutCheck()) {
            CreativePermissionManager.LJJI(getContext(), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 9, new PermissionResultListener() { // from class: com.ss.android.ugc.aweme.services.SaveVideoToLocalPublishEntrance.realPublish.1
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                    Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                    Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                    if (z) {
                        SaveVideoToLocalPublishEntrance.this.onPermissionAllowed();
                        return;
                    }
                    SaveVideoToLocalPublishEntrance.this.hideLoading();
                    SaveVideoToLocalPublishEntrance.this.showToast(R.string.__res_0x7f1186e2);
                    ISaveVideoToLocalListener iSaveVideoToLocalListener = SaveVideoToLocalPublishEntrance.this.saveVideoToLocalListener;
                    if (iSaveVideoToLocalListener != null) {
                        iSaveVideoToLocalListener.onCompileComplete(new File(""));
                    }
                }
            });
            return;
        }
        if (isMusicCopyRightLimit()) {
            if (!withoutCheck()) {
                showToast(R.string.__res_0x7f117778);
            }
            hideLoading();
            ISaveVideoToLocalListener iSaveVideoToLocalListener = this.saveVideoToLocalListener;
            if (iSaveVideoToLocalListener != null) {
                iSaveVideoToLocalListener.onCompileComplete(new File(""));
                return;
            }
            return;
        }
        if (isMusicOffLine()) {
            if (!withoutCheck()) {
                showToast(R.string.__res_0x7f116026);
            }
            hideLoading();
            ISaveVideoToLocalListener iSaveVideoToLocalListener2 = this.saveVideoToLocalListener;
            if (iSaveVideoToLocalListener2 != null) {
                iSaveVideoToLocalListener2.onCompileComplete(new File(""));
                return;
            }
            return;
        }
        onPermissionAllowed();
    }

    public final void onPermissionAllowed() {
        this.startTime = System.currentTimeMillis();
        if (getModel().getSaveLocalModel().getStartDownloadTime() == null) {
            getModel().getSaveLocalModel().setStartDownloadTime(Long.valueOf(this.startTime));
        }
        sendBeginDownloadVideo();
        C0GHI c0ghi = C0GHI.LIZIZ;
        C1G59.LJIILIIL(c0ghi, "SaveVideoToLocalPublishEntrance >>> onPermissionAllowed");
        C747830TFa.LIZ(0);
        EditPermissionModel editPermissionModel = getModel().getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        C0TDB.LJIIL(new C1FTD(AwemePermissionModifierTag.OLD_SAVE_VIDEO_TO_LOCAL, C0TDB.LJIILIIL(getModel()).LIZ, null), editPermissionModel);
        if (!getContext().isFinishing()) {
            getModel().getPublishModel().setSaveModel(C749400TLb.LIZJ());
            if (getModel().getPublishModel().getSaveModel() != null) {
                UploadSaveModel saveModel = getModel().getPublishModel().getSaveModel();
                Intrinsics.checkNotNull(saveModel);
                saveModel.setSaveLocal(true);
            }
            if (getModel().getPublishModel().getSaveModel() == null) {
                C1G59.LJI(c0ghi, "SaveVideoToLocalPublishEntrance >>> mSaveModel is null");
                ISaveVideoToLocalListener iSaveVideoToLocalListener = this.saveVideoToLocalListener;
                if (iSaveVideoToLocalListener != null) {
                    iSaveVideoToLocalListener.onCompileComplete(null);
                    if (!iSaveVideoToLocalListener.needCopyFile()) {
                        return;
                    }
                }
                sendDownloadStatusEvent(false, "merge_failed");
                showResult(false);
                return;
            }
            UploadSaveModel saveModel2 = getModel().getPublishModel().getSaveModel();
            Intrinsics.checkNotNull(saveModel2);
            saveModel2.setWaterMark(!C503140JhV.LIZ());
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            if (privacyPermissionService.selfWaterMarkSettingExperimentIsEnabled()) {
                UploadSaveModel saveModel3 = getModel().getPublishModel().getSaveModel();
                Intrinsics.checkNotNull(saveModel3);
                saveModel3.setWaterMark(privacyPermissionService.isWaterMarkChecked(null));
            }
            ISaveVideoToLocalListener iSaveVideoToLocalListener2 = this.saveVideoToLocalListener;
            if (iSaveVideoToLocalListener2 != null) {
                UploadSaveModel saveModel4 = getModel().getPublishModel().getSaveModel();
                Intrinsics.checkNotNull(saveModel4);
                saveModel4.setWaterMark(iSaveVideoToLocalListener2.needWaterMask());
            }
            if (VideoPublishEditModelExtKt.LJLL(getModel())) {
                doImageBeatVideoSynthetic();
                return;
            } else {
                doVideoSynthetic();
                return;
            }
        }
        ISaveVideoToLocalListener iSaveVideoToLocalListener3 = this.saveVideoToLocalListener;
        if (iSaveVideoToLocalListener3 != null) {
            iSaveVideoToLocalListener3.onCompileComplete(null);
            if (!iSaveVideoToLocalListener3.needCopyFile()) {
                return;
            }
        }
        sendDownloadStatusEvent(false, "user_cancel");
        hideLoading();
        showToast(R.string.__res_0x7f1186e2);
    }

    private final boolean isSaveSuccess(String str) {
        return FileUtils.LIZJ(str);
    }

    private final void showDialogCancelBtn(Job job) {
        View view = this.loadingView;
        if (view != null && (view instanceof C05CX)) {
            ((C05CX) view).setCancelBtnListener(new ALambdaS537S0200000_12(this, job, 78));
        }
    }

    private final void showResult(boolean z) {
        ISaveVideoToLocalListener iSaveVideoToLocalListener;
        if (!z && (iSaveVideoToLocalListener = this.saveVideoToLocalListener) != null) {
            iSaveVideoToLocalListener.onCompileComplete(new File(""));
        }
        checkSaveFileAndToast(z);
    }

    private final void checkSaveFileAndToast(boolean z) {
        if (z) {
            View view = this.loadingView;
            if (view != null && (view instanceof C05CX)) {
                C05CX c05cx = (C05CX) view;
                TimonTransmit.android_view_View_post(c05cx, new C05CZ(c05cx));
                return;
            } else {
                showToast(R.string.__res_0x7f1186e8);
                hideLoading();
                return;
            }
        }
        showToast(R.string.__res_0x7f1186e2);
        hideLoading();
    }

    public final void showDialogCancelBtn(C755690Tds<SynthetiseResult> c755690Tds) {
        View view = this.loadingView;
        if (view != null && (view instanceof C05CX)) {
            ((C05CX) view).setCancelBtnListener(new ALambdaS537S0200000_12(this, (SaveVideoToLocalPublishEntrance) c755690Tds, (C755690Tds<SynthetiseResult>) 77));
        }
    }

    public final void showToast(final int i) {
        if (this.loadingView == null) {
            return;
        }
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            TimonTransmit.android_view_View_post(this.loadingView, new Runnable() { // from class: com.ss.android.ugc.aweme.services.SaveVideoToLocalPublishEntrance.showToast.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CreativeStyleToastFactory.LIZIZ(i, SaveVideoToLocalPublishEntrance.this.getContext());
                }
            });
        } else {
            CreativeStyleToastFactory.LIZIZ(i, getContext());
        }
    }

    public final void sendDownloadStatusEvent(boolean z, String str) {
        ISaveVideoToLocalListener iSaveVideoToLocalListener = this.saveVideoToLocalListener;
        if (iSaveVideoToLocalListener != null && (!iSaveVideoToLocalListener.needCopyFile() || !this.saveVideoToLocalListener.needSendDownloadMobEvent())) {
            return;
        }
        VideoEditPageMobHelper.LJJLIIIJ(z, str, String.valueOf(System.currentTimeMillis() - this.startTime), getModel());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveVideoToLocalPublishEntrance(FragmentActivity context, Bundle inputBundle, VideoPublishEditModel model, View view, ISaveVideoToLocalListener iSaveVideoToLocalListener) {
        super(context, model);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inputBundle, "inputBundle");
        Intrinsics.checkNotNullParameter(model, "model");
        this.inputBundle = inputBundle;
        this.loadingView = view;
        this.saveVideoToLocalListener = iSaveVideoToLocalListener;
    }
}
