package com.ss.android.ugc.aweme.services;

import X.C05CX;
import X.C05CZ;
import X.C0GHI;
import X.C0TDB;
import X.C1893040zFj;
import X.C1FTD;
import X.C1G59;
import X.C739390Ssg;
import X.C747830TFa;
import X.C748080TFz;
import X.C749400TLb;
import X.C755690Tds;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.services.utils.SaveLocalMobUtilKt;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.permission.AdoptStoragePermissionAboveR;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.creative.SaveLocalModel;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import java.io.File;
import java.util.List;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes5.dex */
public final class SaveSingleImageToLocalPublishEntrance extends BasePublishEntrance {
    public boolean cancelDownload;
    public final Bundle inputBundle;
    public final View loadingView;
    public long startTime;

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance
    public void toMainActivity() {
    }

    public final Bundle getInputBundle() {
        return this.inputBundle;
    }

    public final View getLoadingView() {
        return this.loadingView;
    }

    public final void hideLoading() {
        if (this.loadingView == null) {
            return;
        }
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            TimonTransmit.android_view_View_post(this.loadingView, new Runnable() { // from class: com.ss.android.ugc.aweme.services.SaveSingleImageToLocalPublishEntrance.hideLoading.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SaveSingleImageToLocalPublishEntrance.this.hideLoading();
                }
            });
        } else {
            this.loadingView.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance
    public void realPublish() {
        C1G59.LJIILIIL(C0GHI.LIZIZ, "SaveVideoToLocalPublishEntrance  >>> begin to save local");
        if (!TargetSdkAdaptKt.needAdaptToTarget33() && !AdoptStoragePermissionAboveR.LIZ() && !CreativePermissionManager.LJFF(9, getContext())) {
            CreativePermissionManager.LJJI(getContext(), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 9, new PermissionResultListener() { // from class: com.ss.android.ugc.aweme.services.SaveSingleImageToLocalPublishEntrance.realPublish.1
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                    Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                    Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                    if (z) {
                        SaveSingleImageToLocalPublishEntrance.this.onPermissionAllowed();
                    } else {
                        SaveSingleImageToLocalPublishEntrance.this.hideLoading();
                        SaveSingleImageToLocalPublishEntrance.this.showToast(R.string.__res_0x7f1186e2);
                    }
                }
            });
        } else {
            onPermissionAllowed();
        }
    }

    public final void onPermissionAllowed() {
        this.startTime = System.currentTimeMillis();
        if (getModel().getSaveLocalModel().getStartDownloadTime() == null) {
            getModel().getSaveLocalModel().setStartDownloadTime(Long.valueOf(this.startTime));
        }
        SaveLocalMobUtilKt.mobBeginDownloadImage(1, getModel());
        C0GHI c0ghi = C0GHI.LIZIZ;
        C1G59.LJIILIIL(c0ghi, "SaveVideoToLocalPublishEntrance >>> onPermissionAllowed");
        C747830TFa.LIZ(0);
        EditPermissionModel editPermissionModel = getModel().getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        C0TDB.LJIIL(new C1FTD(AwemePermissionModifierTag.OLD_SAVE_SINGLE_IMAGE_TO_LOCAL, C0TDB.LJIILIIL(getModel()).LIZ, null), editPermissionModel);
        if (!getContext().isFinishing()) {
            getModel().getPublishModel().setSaveModel(C749400TLb.LIZIZ(getModel()));
            if (getModel().getPublishModel().getSaveModel() != null) {
                UploadSaveModel saveModel = getModel().getPublishModel().getSaveModel();
                Intrinsics.checkNotNull(saveModel);
                saveModel.setSaveLocal(true);
            }
            if (getModel().getPublishModel().getSaveModel() == null) {
                C1G59.LJI(c0ghi, "SaveVideoToLocalPublishEntrance >>> mSaveModel is null");
                VideoEditPageMobHelper.LJJLIIIJ(false, "merge_failed", String.valueOf(System.currentTimeMillis() - this.startTime), getModel());
                checkSaveResultAndToast(false);
                return;
            } else {
                C755690Tds<SynthetiseResult> c755690TdsCreateSingleImageSynthesisFuture = new C748080TFz().createSingleImageSynthesisFuture(getContext(), getModel());
                Intrinsics.checkNotNullExpressionValue(c755690TdsCreateSingleImageSynthesisFuture, "createSingleImageSynthesisFuture(...)");
                showDialogCancelBtn(c755690TdsCreateSingleImageSynthesisFuture);
                c755690TdsCreateSingleImageSynthesisFuture.LIZLLL(Task.BACKGROUND_EXECUTOR, new Runnable() { // from class: com.ss.android.ugc.aweme.services.SaveSingleImageToLocalPublishEntrance.onPermissionAllowed.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SaveSingleImageToLocalPublishEntrance.this.getModel().getSaveLocalModel().setStartCopyFileTime(Long.valueOf(System.currentTimeMillis()));
                        File file = new File(SaveSingleImageToLocalPublishEntrance.this.getModel().getLocalTempPath());
                        SaveSingleImageToLocalPublishEntrance saveSingleImageToLocalPublishEntrance = SaveSingleImageToLocalPublishEntrance.this;
                        try {
                            if (!file.exists()) {
                                C1G59.LJI(C0GHI.LIZIZ, "SaveVideoToLocalPublishEntrance >>> file not exists");
                                if (!saveSingleImageToLocalPublishEntrance.cancelDownload) {
                                    VideoEditPageMobHelper.LJJLIIIJ(false, "merge_failed", String.valueOf(System.currentTimeMillis() - saveSingleImageToLocalPublishEntrance.startTime), saveSingleImageToLocalPublishEntrance.getModel());
                                    saveSingleImageToLocalPublishEntrance.checkSaveResultAndToast(false);
                                    return;
                                }
                                return;
                            }
                            if (!saveSingleImageToLocalPublishEntrance.cancelDownload) {
                                JSONObject jSONObjectPut = new JSONObject().put("product", "aweme");
                                jSONObjectPut.put("prop_list", saveSingleImageToLocalPublishEntrance.getModel().getStickers());
                                JSONObject jSONObjectPut2 = new JSONObject().put("data", jSONObjectPut);
                                String absolutePath = file.getAbsolutePath();
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut2);
                                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                FileMetaInfoQueryManager.LJIJ(absolutePath, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(FilesKt__UtilsKt.getNameWithoutExtension(file));
                                sb.append(System.currentTimeMillis());
                                sb.append(".jpeg");
                                boolean zIsSaveSuccess = saveSingleImageToLocalPublishEntrance.isSaveSuccess(C1893040zFj.LJFF(4, file.getAbsolutePath(), StringBuilderCache.release(sb), false, false, null));
                                if (!saveSingleImageToLocalPublishEntrance.cancelDownload) {
                                    if (zIsSaveSuccess) {
                                        if (saveSingleImageToLocalPublishEntrance.getModel().getSaveLocalModel().getStartCopyFileTime() != null) {
                                            SaveLocalModel saveLocalModel = saveSingleImageToLocalPublishEntrance.getModel().getSaveLocalModel();
                                            long jCurrentTimeMillis = System.currentTimeMillis();
                                            Long startCopyFileTime = saveSingleImageToLocalPublishEntrance.getModel().getSaveLocalModel().getStartCopyFileTime();
                                            Intrinsics.checkNotNull(startCopyFileTime);
                                            saveLocalModel.setCopyFileDuration(String.valueOf(jCurrentTimeMillis - startCopyFileTime.longValue()));
                                        }
                                        VideoEditPageMobHelper.LJJLIIIJ(true, "", String.valueOf(System.currentTimeMillis() - saveSingleImageToLocalPublishEntrance.startTime), saveSingleImageToLocalPublishEntrance.getModel());
                                    } else {
                                        VideoEditPageMobHelper.LJJLIIIJ(false, "local_save_failed", String.valueOf(System.currentTimeMillis() - saveSingleImageToLocalPublishEntrance.startTime), saveSingleImageToLocalPublishEntrance.getModel());
                                    }
                                    saveSingleImageToLocalPublishEntrance.checkSaveResultAndToast(zIsSaveSuccess);
                                }
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.SaveSingleImageToLocalPublishEntrance$onPermissionAllowed$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            C0GHI c0ghi2 = C0GHI.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("SaveVideoToLocalPublishEntrance >>> file save failed : ");
                            sb2.append(th.getMessage());
                            C1G59.LJI(c0ghi2, StringBuilderCache.release(sb2));
                            if (!saveSingleImageToLocalPublishEntrance.cancelDownload) {
                                VideoEditPageMobHelper.LJJLIIIJ(false, "local_save_failed", String.valueOf(System.currentTimeMillis() - saveSingleImageToLocalPublishEntrance.startTime), saveSingleImageToLocalPublishEntrance.getModel());
                                saveSingleImageToLocalPublishEntrance.checkSaveResultAndToast(false);
                            }
                        }
                    }
                });
                return;
            }
        }
        VideoEditPageMobHelper.LJJLIIIJ(false, "user_cancel", String.valueOf(System.currentTimeMillis() - this.startTime), getModel());
        hideLoading();
        showToast(R.string.__res_0x7f1186e8);
    }

    public final boolean isSaveSuccess(String str) {
        return FileUtils.LIZJ(str);
    }

    private final void showDialogCancelBtn(C755690Tds<SynthetiseResult> c755690Tds) {
        View view = this.loadingView;
        if (view != null && (view instanceof C05CX)) {
            ((C05CX) view).setCancelBtnListener(new ALambdaS537S0200000_12(this, (SaveSingleImageToLocalPublishEntrance) c755690Tds, (C755690Tds<SynthetiseResult>) 75));
        }
    }

    public final void checkSaveResultAndToast(boolean z) {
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
            TimonTransmit.android_view_View_post(this.loadingView, new Runnable() { // from class: com.ss.android.ugc.aweme.services.SaveSingleImageToLocalPublishEntrance.showToast.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CreativeStyleToastFactory.LIZJ(SaveSingleImageToLocalPublishEntrance.this.getContext(), C739390Ssg.LIZJ(i));
                }
            });
        } else {
            CreativeStyleToastFactory.LIZJ(getContext(), C739390Ssg.LIZJ(i));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveSingleImageToLocalPublishEntrance(FragmentActivity context, Bundle inputBundle, VideoPublishEditModel model, View view) {
        super(context, model);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inputBundle, "inputBundle");
        Intrinsics.checkNotNullParameter(model, "model");
        this.inputBundle = inputBundle;
        this.loadingView = view;
    }
}
