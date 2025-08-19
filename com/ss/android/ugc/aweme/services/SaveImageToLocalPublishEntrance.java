package com.ss.android.ugc.aweme.services;

import X.C05CX;
import X.C05CZ;
import X.C0SDQ;
import X.C739390Ssg;
import X.C749400TLb;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.utils.SaveLocalMobUtilKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.permission.AdoptStoragePermissionAboveR;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.gamora.editor.image.VEImagePublishEditPresenter;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS949S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes5.dex */
public final class SaveImageToLocalPublishEntrance extends BasePublishEntrance {
    public boolean cancelDownload;
    public final ISaveImageToLocalListener listener;
    public final View loadingView;
    public long startTime;

    public interface ISaveImageToLocalListener {
        boolean needConvertToVideo();

        boolean needSendDownloadMobEvent();

        void onCompileComplete(List<C0SDQ> list);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance
    public void toMainActivity() {
    }

    private final void sendBeginDownloadImage() {
        ISaveImageToLocalListener iSaveImageToLocalListener = this.listener;
        if (iSaveImageToLocalListener != null && (iSaveImageToLocalListener.needConvertToVideo() || !this.listener.needSendDownloadMobEvent())) {
            return;
        }
        SaveLocalMobUtilKt.mobBeginDownloadImage(1, getModel());
    }

    public final void hideLoading() {
        if (this.loadingView == null) {
            return;
        }
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            TimonTransmit.android_view_View_post(this.loadingView, new Runnable() { // from class: com.ss.android.ugc.aweme.services.SaveImageToLocalPublishEntrance.hideLoading.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SaveImageToLocalPublishEntrance.this.hideLoading();
                }
            });
        } else {
            this.loadingView.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance
    public void realPublish() {
        ISaveImageToLocalListener iSaveImageToLocalListener;
        if (TargetSdkAdaptKt.needAdaptToTarget33() || AdoptStoragePermissionAboveR.LIZ() || CreativePermissionManager.LJFF(9, getContext()) || ((iSaveImageToLocalListener = this.listener) != null && iSaveImageToLocalListener.needConvertToVideo())) {
            onPermissionAllowed();
        } else {
            CreativePermissionManager.LJJI(getContext(), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 9, new PermissionResultListener() { // from class: com.ss.android.ugc.aweme.services.SaveImageToLocalPublishEntrance.realPublish.1
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                    Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                    Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                    if (z) {
                        SaveImageToLocalPublishEntrance.this.onPermissionAllowed();
                        return;
                    }
                    SaveImageToLocalPublishEntrance.this.hideLoading();
                    SaveImageToLocalPublishEntrance.this.showToast(R.string.__res_0x7f1186e2);
                    ISaveImageToLocalListener iSaveImageToLocalListener2 = SaveImageToLocalPublishEntrance.this.listener;
                    if (iSaveImageToLocalListener2 != null) {
                        iSaveImageToLocalListener2.onCompileComplete(new ArrayList());
                    }
                }
            });
        }
    }

    public final void onPermissionAllowed() {
        this.startTime = System.currentTimeMillis();
        if (getModel().getSaveLocalModel().getStartDownloadTime() == null) {
            getModel().getSaveLocalModel().setStartDownloadTime(Long.valueOf(this.startTime));
        }
        sendBeginDownloadImage();
        if (!getContext().isFinishing()) {
            getModel().getPublishModel().setSaveModel(C749400TLb.LIZ(getModel().getPublishModel().getSaveModel(), 1, true));
            if (getModel().getPublishModel().getSaveModel() != null) {
                UploadSaveModel saveModel = getModel().getPublishModel().getSaveModel();
                Intrinsics.checkNotNull(saveModel);
                saveModel.setSaveLocal(true);
            }
            if (getModel().getPublishModel().getSaveModel() == null) {
                ISaveImageToLocalListener iSaveImageToLocalListener = this.listener;
                if (iSaveImageToLocalListener != null && iSaveImageToLocalListener.needConvertToVideo()) {
                    this.listener.onCompileComplete(new ArrayList());
                    return;
                } else {
                    sendDownloadStatusEvent(false, "merge_failed");
                    showResult(false);
                    return;
                }
            }
            VEImagePublishEditPresenter vEImagePublishEditPresenter = new VEImagePublishEditPresenter(getContext(), false, true, 6);
            VideoPublishEditModel model = getModel();
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            vEImagePublishEditPresenter.LIZ(model, string, new ALambdaS896S0100000_12(this, 770), new ALambdaS949S0100000_12(this, 49));
            return;
        }
        ISaveImageToLocalListener iSaveImageToLocalListener2 = this.listener;
        if (iSaveImageToLocalListener2 != null && iSaveImageToLocalListener2.needConvertToVideo()) {
            iSaveImageToLocalListener2.onCompileComplete(new ArrayList());
            return;
        }
        sendDownloadStatusEvent(false, "user_cancel");
        hideLoading();
        showToast(R.string.__res_0x7f1186e2);
    }

    public final boolean isSaveSuccess(String str) {
        return FileUtils.LIZJ(str);
    }

    public final void showResult(boolean z) {
        ISaveImageToLocalListener iSaveImageToLocalListener;
        if (!z && (iSaveImageToLocalListener = this.listener) != null) {
            iSaveImageToLocalListener.onCompileComplete(new ArrayList());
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

    public final void showToast(final int i) {
        if (this.loadingView == null) {
            return;
        }
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            TimonTransmit.android_view_View_post(this.loadingView, new Runnable() { // from class: com.ss.android.ugc.aweme.services.SaveImageToLocalPublishEntrance.showToast.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CreativeStyleToastFactory.LIZJ(SaveImageToLocalPublishEntrance.this.getContext(), C739390Ssg.LIZJ(i));
                }
            });
        } else {
            CreativeStyleToastFactory.LIZJ(getContext(), C739390Ssg.LIZJ(i));
        }
    }

    public final void sendDownloadStatusEvent(boolean z, String str) {
        ISaveImageToLocalListener iSaveImageToLocalListener = this.listener;
        if (iSaveImageToLocalListener != null && (iSaveImageToLocalListener.needConvertToVideo() || !this.listener.needSendDownloadMobEvent())) {
            return;
        }
        VideoEditPageMobHelper.LJJLIIIJ(z, str, String.valueOf(System.currentTimeMillis() - this.startTime), getModel());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveImageToLocalPublishEntrance(FragmentActivity context, VideoPublishEditModel model, View view, ISaveImageToLocalListener iSaveImageToLocalListener) {
        super(context, model);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        this.loadingView = view;
        this.listener = iSaveImageToLocalListener;
    }
}
