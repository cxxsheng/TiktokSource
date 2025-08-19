package com.ss.android.ugc.aweme.refactor.douyin.share.improve.business;

import X.C1089300eLN;
import X.C1261570ipE;
import X.C20693015rR;
import X.C818860VxZ;
import X.InterfaceC1094210eTI;
import X.InterfaceC1883700z0f;
import Y.ACListenerS562S0100000_42;
import Y.ACListenerS77S1100000_42;
import Y.ACallableS429S0100000_42;
import Y.ADListenerS722S0100000_42;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.backflow.service.ICommandService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AnimatedImageView;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.metrics.QrCodeSaveEvent;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.share.utils.ShareHelper;
import com.ss.ttm.player.MediaPlayer;
import java.util.concurrent.CountDownLatch;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class BusinessQRShareDialog extends Dialog {
    public final Bitmap bitMap;
    public final int bottomBmpHeight;
    public final Activity context;
    public final Lazy mQrCodeImg$delegate;
    public boolean mQrCodeImgLoadSuccess;
    public final Lazy mShareImg$delegate;
    public final Lazy mShareToBtn$delegate;
    public final QRCodeInfo qrCodeInfo;
    public CountDownLatch qrCodeLatch;
    public final String shareChannel;

    public void com_ss_android_ugc_aweme_refactor_douyin_share_improve_business_BusinessQRShareDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_refactor_douyin_share_improve_business_BusinessQRShareDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_refactor_douyin_share_improve_business_BusinessQRShareDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_refactor_douyin_share_improve_business_BusinessQRShareDialog__onStop$___twin___() {
        super.onStop();
    }

    public abstract Uri drawQrCode(Bitmap bitmap, int i);

    public abstract String getEnterFrom();

    public abstract int getLayoutResID();

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_refactor_douyin_share_improve_business_BusinessQRShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_refactor_douyin_share_improve_business_BusinessQRShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_refactor_douyin_share_improve_business_BusinessQRShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public abstract void setEnterFrom(String str);

    public final AnimatedImageView getMQrCodeImg() {
        return (AnimatedImageView) this.mQrCodeImg$delegate.getValue();
    }

    public final ImageView getMShareImg() {
        return (ImageView) this.mShareImg$delegate.getValue();
    }

    public final DmtButton getMShareToBtn() {
        return (DmtButton) this.mShareToBtn$delegate.getValue();
    }

    public void initUI() {
        ImageView mShareImg = getMShareImg();
        if (mShareImg != null) {
            mShareImg.setImageBitmap(this.bitMap);
        }
        loadQRCode();
    }

    private final void loadQRCode() {
        ControllerListener<ImageInfo> controllerListener;
        this.qrCodeLatch = new CountDownLatch(1);
        AnimatedImageView mQrCodeImg = getMQrCodeImg();
        if (mQrCodeImg != null) {
            mQrCodeImg.setImageLoadFinishListener(new InterfaceC1883700z0f() { // from class: X.15se
                @Override // X.InterfaceC1883700z0f
                public final /* synthetic */ void LIZ(ImageInfo imageInfo) {
                }

                @Override // X.InterfaceC1883700z0f
                public final void onLoadFinish() {
                    AnimatedImageView mQrCodeImg2 = this.LIZ.getMQrCodeImg();
                    if (mQrCodeImg2 != null) {
                        mQrCodeImg2.setDrawingCacheEnabled(true);
                    }
                    CountDownLatch countDownLatch = this.LIZ.qrCodeLatch;
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                    }
                    this.LIZ.mQrCodeImgLoadSuccess = true;
                }
            });
        }
        QRCodeInfo qRCodeInfo = this.qrCodeInfo;
        if (qRCodeInfo != null) {
            AnimatedImageView mQrCodeImg2 = getMQrCodeImg();
            if (mQrCodeImg2 != null) {
                mQrCodeImg2.LJI(qRCodeInfo.LJJLJ());
            }
            AnimatedImageView mQrCodeImg3 = getMQrCodeImg();
            UrlModel urlModelLJJLJ = qRCodeInfo.LJJLJ();
            AnimatedImageView mQrCodeImg4 = getMQrCodeImg();
            if (mQrCodeImg4 != null) {
                controllerListener = mQrCodeImg4.getControllerListener();
            } else {
                controllerListener = null;
            }
            FrescoHelper.LJIIL(mQrCodeImg3, urlModelLJJLJ, controllerListener);
        }
    }

    private final void updateUI() {
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(this.shareChannel)) {
            String str = this.shareChannel;
            if (str == null) {
                str = "";
            }
            InterfaceC1094210eTI interfaceC1094210eTILIZ = C1089300eLN.LIZ(str, this.context);
            if (interfaceC1094210eTILIZ != null) {
                DmtButton mShareToBtn = getMShareToBtn();
                if (mShareToBtn != null) {
                    mShareToBtn.setText(this.context.getString(R.string.__res_0x7f1181c7, interfaceC1094210eTILIZ.label()));
                }
                DmtButton mShareToBtn2 = getMShareToBtn();
                if (mShareToBtn2 != null) {
                    ViewExtensionKt.LIZJ(mShareToBtn2, new ALambdaS515S0200000_42(this, interfaceC1094210eTILIZ, 81));
                }
            }
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_refactor_douyin_share_improve_business_BusinessQRShareDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_refactor_douyin_share_improve_business_BusinessQRShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(BusinessQRShareDialog businessQRShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(businessQRShareDialog, false);
        }
        businessQRShareDialog.com_ss_android_ugc_aweme_refactor_douyin_share_improve_business_BusinessQRShareDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_refactor_douyin_share_improve_business_BusinessQRShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(BusinessQRShareDialog businessQRShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(businessQRShareDialog, true);
        }
        businessQRShareDialog.com_ss_android_ugc_aweme_refactor_douyin_share_improve_business_BusinessQRShareDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_refactor_douyin_share_improve_business_BusinessQRShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(BusinessQRShareDialog businessQRShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(businessQRShareDialog, false);
        }
        businessQRShareDialog.com_ss_android_ugc_aweme_refactor_douyin_share_improve_business_BusinessQRShareDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getLayoutResID());
        setCanceledOnTouchOutside(false);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS722S0100000_42(this, 16));
        initUI();
        updateUI();
    }

    public final void saveShareImg(final InterfaceC1094210eTI interfaceC1094210eTI) {
        Task.callInBackground(new ACallableS429S0100000_42(this, 18)).continueWith(new Continuation() { // from class: X.14vr
            @Override // bolts.Continuation
            public final Object then(Task task) {
                if (!task.isFaulted() && task.getResult() != null) {
                    this.a.shareImage(interfaceC1094210eTI, (Uri) task.getResult());
                    this.a.dismiss();
                    return null;
                }
                return null;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public void gotoOtherApp(String shareType, String shareTypeName) {
        Intrinsics.checkNotNullParameter(shareType, "shareType");
        Intrinsics.checkNotNullParameter(shareTypeName, "shareTypeName");
        dismiss();
        if (Intrinsics.areEqual(shareType, "save_local")) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Activity activity = this.context;
            DuxToastV2.makeShowSystemToast$default(duxToastV2, activity, activity.getString(R.string.__res_0x7f1105cd), null, null, 0, false, null, false, 252, null);
            return;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(new AlertDialog.Builder(this.context, R.style.Theme_AppCompat_Light_Dialog_Alert).setTitle(R.string.__res_0x7f1105cd).setNegativeButton(R.string.__res_0x7f110cca, new ACListenerS562S0100000_42(this, 15)).setPositiveButton(this.context.getString(R.string.__res_0x7f118018, shareTypeName), new ACListenerS77S1100000_42(this, shareType, 2)));
    }

    public final void shareImage(InterfaceC1094210eTI interfaceC1094210eTI, Uri uri) {
        if (uri == null) {
            return;
        }
        QrCodeSaveEvent qrCodeSaveEvent = new QrCodeSaveEvent();
        qrCodeSaveEvent.LJIJJ = getEnterFrom();
        qrCodeSaveEvent.LJIJJLI = interfaceC1094210eTI.key();
        qrCodeSaveEvent.LJIL = "general";
        qrCodeSaveEvent.LJJ = "normal_share";
        qrCodeSaveEvent.post();
        String strMediaUriToPath = UGFileUtilsKt.mediaUriToPath(uri);
        ICommandService iCommandServiceLIZJ = CommandServiceImpl.LIZJ();
        Activity activity = this.context;
        UGPermissionsCert.LIZ.getClass();
        iCommandServiceLIZJ.saveImgFileName(activity, UGFileUtilsKt.convertToAbsPath(strMediaUriToPath, false, UGPermissionsCert.LJIJJ));
        if (interfaceC1094210eTI.isInstalled(this.context)) {
            if (ShareHelper.LJFF(interfaceC1094210eTI.key())) {
                gotoOtherApp(interfaceC1094210eTI.key(), interfaceC1094210eTI.label());
                return;
            } else {
                interfaceC1094210eTI.LJIILIIL(new C20693015rR(uri, strMediaUriToPath), this.context);
                return;
            }
        }
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        Activity activity2 = this.context;
        DuxToastV2.makeShowSystemToast$default(duxToastV2, activity2, interfaceC1094210eTI.LJIIIZ(activity2), null, null, 0, false, null, false, 252, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BusinessQRShareDialog(Activity context, Bitmap bitMap, QRCodeInfo qRCodeInfo, String str, int i) {
        super(context, R.style.__res_0x7f120946);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitMap, "bitMap");
        this.context = context;
        this.bitMap = bitMap;
        this.qrCodeInfo = qRCodeInfo;
        this.shareChannel = str;
        this.bottomBmpHeight = i;
        this.mShareImg$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
        this.mShareToBtn$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 515));
        this.mQrCodeImg$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
    }
}
