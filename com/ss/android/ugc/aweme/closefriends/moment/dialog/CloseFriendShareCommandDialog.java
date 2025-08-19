package com.ss.android.ugc.aweme.closefriends.moment.dialog;

import X.C022I;
import X.C1084000eCp;
import X.C1121080fAd;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C20678615p7;
import X.C20698415sJ;
import X.C20701515so;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.InterfaceC1094210eTI;
import X.InterfaceC20696215rx;
import Y.ACallableS34S1200000_42;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.OnPermissionResult;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.drawee.view.DraweeView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.moment.dialog.CloseFriendShareCommandDialog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.share.DefaultShareMultiAppResServiceImp;
import com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog;
import com.ss.android.ugc.aweme.share.service.IShareMultiAppResService;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CloseFriendShareCommandDialog extends BaseQRCodeShareDialog {
    public static final C20698415sJ Companion = new Object() { // from class: X.15sJ
    };
    public boolean isSaving;
    public TextView mAuthorText;
    public final Context mContext;
    public SmartImageView mCoverImg;
    public String mEnterMethod;
    public final ShareCommandDialogCloseFriendParams mParams;
    public C20701515so mQrCodePresenter;
    public Bitmap mSaveBitmap;
    public final C1084000eCp mShareData;
    public TextView mShareTitleText;
    public int needLoadImageCount;

    private final int saveLayoutId() {
        return R.layout.__res_0x7f0d3392;
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public int getResId() {
        return R.layout.__res_0x7f0d336e;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final ShareCommandDialogCloseFriendParams getMParams() {
        return this.mParams;
    }

    public final C1084000eCp getMShareData() {
        return this.mShareData;
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public int getShareType() {
        return this.mParams.getShareType();
    }

    private final Drawable buildWindowBgDrawable() {
        return new ColorDrawable(this.mParams.getBgColor());
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        EventBusWrapper.post(new C1121080fAd(false, "close_friends_share"));
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public String getShareChannel() {
        String shareChannel = this.mParams.getShareChannel();
        if (shareChannel == null) {
            return "";
        }
        return shareChannel;
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog, android.app.Dialog
    public void show() {
        EventBusWrapper.post(new C1121080fAd(true, "close_friends_share"));
        INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_moment_dialog_CloseFriendShareCommandDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public boolean showSingleShare() {
        return !TextUtils.isEmpty(this.mParams.getShareChannel());
    }

    public final void tryToHideLoading() {
        int i = this.needLoadImageCount - 1;
        this.needLoadImageCount = i;
        if (i <= 0) {
            hideLoading();
        }
    }

    private final void loadSaveImage() {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(getImageUri());
        lightenImageRequestBuilderLoad.with(this.mContext);
        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.15sG
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                CloseFriendShareCommandDialog closeFriendShareCommandDialog = this.a;
                closeFriendShareCommandDialog.mSaveBitmap = bitmap;
                closeFriendShareCommandDialog.tryToHideLoading();
            }
        });
    }

    private final void resetUI() {
        Window window = getWindow();
        if (window == null) {
            return;
        }
        window.setLayout(-1, -1);
        setCanceledOnTouchOutside(true);
        Drawable drawableBuildWindowBgDrawable = buildWindowBgDrawable();
        if (drawableBuildWindowBgDrawable != null) {
            window.setBackgroundDrawable(drawableBuildWindowBgDrawable);
        }
    }

    private final void adjustViewMargin() {
        FrameLayout.LayoutParams layoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.mShareContent, 0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == null) {
            return;
        }
        int iDip2Px = (int) UIUtils.dip2Px(this.mContext, 366.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(this.mContext, 182.0f);
        int screenHeight = (UIUtils.getScreenHeight(getContext()) - UIUtils.getStatusBarHeight(this.mContext)) - iDip2Px;
        int iDip2Px3 = ((screenHeight - iDip2Px2) / 2) - (((screenHeight / 2) - ((int) UIUtils.dip2Px(this.mContext, 12.0f))) - iDip2Px2);
        if (iDip2Px3 > 0) {
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.gravity = 49;
                layoutParams.topMargin = iDip2Px3;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004c A[PHI: r0
      0x004c: PHI (r0v10 java.lang.String) = (r0v9 java.lang.String), (r0v18 java.lang.String) binds: [B:24:0x0049, B:13:0x0028] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String getImageUri() {
        /*
            r2 = this;
            X.0eCp r0 = r2.mShareData
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LJIIL
            boolean r0 = X.C21629519e6.LJIL(r0)
            java.lang.String r1 = ""
            if (r0 == 0) goto L2b
            X.0eCp r0 = r2.mShareData
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LJIIL
            if (r0 == 0) goto L2a
            java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r0.images
            if (r0 == 0) goto L2a
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.ugc.aweme.ImageUrlStruct r0 = (com.ss.ugc.aweme.ImageUrlStruct) r0
            if (r0 == 0) goto L2a
            java.util.List<java.lang.String> r0 = r0.urlList
            if (r0 == 0) goto L2a
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L4c
        L2a:
            return r1
        L2b:
            X.0eCp r0 = r2.mShareData
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LJIIL
            if (r0 == 0) goto L2a
            com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
            if (r0 == 0) goto L2a
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getOriginCover()
            if (r0 == 0) goto L2a
            java.util.List r0 = r0.getUrlList()
            if (r0 == 0) goto L2a
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L4c
            return r1
        L4c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.moment.dialog.CloseFriendShareCommandDialog.getImageUri():java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void bindView() {
        String desc;
        loadSaveImage();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(getImageUri());
        lightenImageRequestBuilderLoad.into(this.mCoverImg);
        lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.15sI
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                this.LIZIZ.tryToHideLoading();
            }
        });
        TextView textView = this.mShareTitleText;
        if (textView != null) {
            if (TextUtils.isEmpty(this.mParams.getDesc())) {
                desc = this.mContext.getString(R.string.__res_0x7f118039);
            } else {
                desc = this.mParams.getDesc();
            }
            textView.setText(desc);
        }
        TextView textView2 = this.mAuthorText;
        if (textView2 != null) {
            textView2.setText(this.mShareData.LIZLLL);
        }
        adjustViewMargin();
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void getQRCode() {
        Aweme aweme;
        String aid;
        String authorUid;
        String authorUid2;
        HashMap map = new HashMap();
        Aweme aweme2 = this.mShareData.LJIIL;
        String str = "";
        if ((aweme2 == null || (aid = aweme2.getAid()) == null) && ((aweme = this.mParams.getAweme()) == null || (aid = aweme.getAid()) == null)) {
            aid = "";
        }
        map.put("cf_aweme_id", aid);
        Aweme aweme3 = this.mShareData.LJIIL;
        if (aweme3 != null && (authorUid2 = aweme3.getAuthorUid()) != null) {
            str = authorUid2;
        } else {
            Aweme aweme4 = this.mParams.getAweme();
            if (aweme4 != null && (authorUid = aweme4.getAuthorUid()) != null) {
                str = authorUid;
            }
        }
        C20701515so c20701515so = this.mQrCodePresenter;
        if (c20701515so != null) {
            ((C20678615p7) c20701515so.a).LIZIZ(this.mShareData.LIZ, 1, str, C022I.LIZIZ(map));
        }
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void initUI() {
        View view = this.mShareListLayout;
        if (view != null) {
            view.setBackground(ContextCompat.getDrawable(this.mContext, R.drawable.__res_0x7f080b00));
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b5b);
            if (textView != null) {
                textView.setBackground(ContextCompat.getDrawable(this.mContext, R.drawable.__res_0x7f080d43));
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mContext, R.color.TextReverse));
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x5b);
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mContext, R.color.TextReverse));
            }
        }
        this.mCoverImg = (SmartImageView) findViewById(R.id.k92);
        this.mAuthorText = (TextView) findViewById(R.id._1qa_res_0x7f0ab453);
        this.mShareTitleText = (TextView) findViewById(R.id._2_i_res_0x7f0abdf6);
        ImageView imageView = (ImageView) findViewById(R.id.ll8);
        this.mQrImage = imageView;
        imageView.setDrawingCacheEnabled(true);
        SmartImageView smartImageView = this.mCoverImg;
        if (smartImageView != null) {
            smartImageView.setDrawingCacheEnabled(true);
        }
        this.mQrCodePresenter = new C20701515so(new C20678615p7(), this);
        resetUI();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_moment_dialog_CloseFriendShareCommandDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BaseQRCodeShareDialog baseQRCodeShareDialog) {
        super.show();
        DialogLancet.injectIfEnable(baseQRCodeShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_moment_dialog_CloseFriendShareCommandDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BaseQRCodeShareDialog baseQRCodeShareDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_moment_dialog_CloseFriendShareCommandDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(baseQRCodeShareDialog);
        C1254790ieI.LIZ(baseQRCodeShareDialog);
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void onQRImageLoadSuccess(Bitmap bitmap) {
        super.onQRImageLoadSuccess(bitmap);
        tryToHideLoading();
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void initShareContainerView(ViewGroup viewGroup) {
        super.initShareContainerView(viewGroup);
        if ((viewGroup instanceof View) && viewGroup != null) {
            setTextViewTextColor(viewGroup);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_moment_dialog_CloseFriendShareCommandDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BaseQRCodeShareDialog baseQRCodeShareDialog) {
        Intrinsics.checkNotNull(baseQRCodeShareDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(baseQRCodeShareDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(baseQRCodeShareDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_moment_dialog_CloseFriendShareCommandDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(baseQRCodeShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_moment_dialog_CloseFriendShareCommandDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BaseQRCodeShareDialog baseQRCodeShareDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_moment_dialog_CloseFriendShareCommandDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseQRCodeShareDialog);
        } else {
            ModalEventMonitor.record(3, baseQRCodeShareDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_moment_dialog_CloseFriendShareCommandDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseQRCodeShareDialog);
        }
    }

    public final void saveShareImg2Gallery(final InterfaceC1094210eTI interfaceC1094210eTI) {
        if (canSave() && !this.isSaving && isShowing()) {
            this.isSaving = true;
            savaShareImg(interfaceC1094210eTI, new InterfaceC20696215rx() { // from class: X.15sE
                @Override // X.InterfaceC20696215rx
                public final void LIZ(String str) {
                    if (!TextUtils.isEmpty(str) && UGFileUtilsKt.checkFileExists(str)) {
                        this.LIZ.saveToChannel(str, interfaceC1094210eTI.key(), interfaceC1094210eTI.label());
                    } else {
                        this.LIZ.isSaving = false;
                    }
                }
            });
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_moment_dialog_CloseFriendShareCommandDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BaseQRCodeShareDialog baseQRCodeShareDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_moment_dialog_CloseFriendShareCommandDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(baseQRCodeShareDialog);
        if (baseQRCodeShareDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((baseQRCodeShareDialog instanceof BottomSheetDialog) || (baseQRCodeShareDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (baseQRCodeShareDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(baseQRCodeShareDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(baseQRCodeShareDialog);
    }

    private final void mobShareVideo(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "close_friends_moment");
        eventMapBuilderNewBuilder.appendParam("aweme_type", String.valueOf(this.mShareData.LJIIL.getAwemeType()));
        eventMapBuilderNewBuilder.appendParam("enter_method", this.mEnterMethod);
        eventMapBuilderNewBuilder.appendParam("platform", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_video", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment.dialog.CloseFriendShareCommandDialog", "com.ss.android.ugc.aweme.closefriends.moment.dialog.CloseFriendShareCommandDialog", "mobShareVideo", "(Ljava/lang/String;)V", "0");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_moment_dialog_CloseFriendShareCommandDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BaseQRCodeShareDialog baseQRCodeShareDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_closefriends_moment_dialog_CloseFriendShareCommandDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(baseQRCodeShareDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((baseQRCodeShareDialog instanceof Dialog) && baseQRCodeShareDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(baseQRCodeShareDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (baseQRCodeShareDialog instanceof Dialog) && baseQRCodeShareDialog != null) {
                c2252541CzJ.LJIIIIZZ(baseQRCodeShareDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (baseQRCodeShareDialog instanceof Dialog) && baseQRCodeShareDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(baseQRCodeShareDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (baseQRCodeShareDialog instanceof Dialog) && baseQRCodeShareDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(baseQRCodeShareDialog));
        }
    }

    private final void setTextViewTextColor(View view) {
        try {
            if ((view instanceof TextView) && ((TextView) view).getId() == R.id.x00) {
                ((TextView) view).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mContext, R.color.TextReverse2));
                return;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
                    setTextViewTextColor(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom.di.clo47", "setevtecol", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere();
        }
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void clickShare(View view, final InterfaceC1094210eTI interfaceC1094210eTI) {
        if (interfaceC1094210eTI == null) {
            return;
        }
        if (showSingleShare()) {
            if (!this.isSaving && isShowing()) {
                this.isSaving = true;
                savaShareImg(interfaceC1094210eTI, new InterfaceC20696215rx() { // from class: X.15sD
                    @Override // X.InterfaceC20696215rx
                    public final void LIZ(final String str) {
                        Context mContext = this.LIZ.getMContext();
                        Intrinsics.checkNotNull(mContext, "null cannot be cast to non-null type android.app.Activity");
                        UGPermissionsCert.LIZ.getClass();
                        TokenCert tokenCert = UGPermissionsCert.LJI;
                        final CloseFriendShareCommandDialog closeFriendShareCommandDialog = this.LIZ;
                        final InterfaceC1094210eTI interfaceC1094210eTI2 = interfaceC1094210eTI;
                        UGFileUtilsKt.doWithStoragePermission1((Activity) mContext, tokenCert, new OnPermissionResult() { // from class: X.15sF
                            @Override // com.bytedance.android.ug.OnPermissionResult
                            public final void onSuccess() {
                                closeFriendShareCommandDialog.shareImage(interfaceC1094210eTI2, str);
                                closeFriendShareCommandDialog.dismiss();
                            }
                        });
                    }
                });
                return;
            }
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (interfaceC1094210eTI.isInstalled(context)) {
            Context context2 = this.mContext;
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
            UGPermissionsCert.LIZ.getClass();
            UGFileUtilsKt.doWithStoragePermission1((Activity) context2, UGPermissionsCert.LJI, new OnPermissionResult() { // from class: X.15sH
                @Override // com.bytedance.android.ug.OnPermissionResult
                public final void onSuccess() {
                    this.LIZ.saveShareImg2Gallery(interfaceC1094210eTI);
                }
            });
            return;
        }
        Context context3 = getContext();
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        DmtToast.makeNeutralToast(context3, interfaceC1094210eTI.LJIIIZ(context4), 0).show();
    }

    private final void savaShareImg(InterfaceC1094210eTI interfaceC1094210eTI, InterfaceC20696215rx interfaceC20696215rx) {
        CharSequence text;
        if (interfaceC1094210eTI == null) {
            return;
        }
        String strKey = interfaceC1094210eTI.key();
        if (Intrinsics.areEqual("save_local", interfaceC1094210eTI.key())) {
            strKey = LiveAudienceAvatarConfig.DEFAULT;
        }
        mobShareVideo(strKey);
        Bitmap drawingCache = null;
        View viewInflate = LayoutInflater.from(getContext()).inflate(saveLayoutId(), (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2r__res_0x7f0abaea);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_desc);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nix);
        DraweeView draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.k92);
        if (draweeView.getDrawable() != null) {
            draweeView.getDrawable().setVisible(true, false);
        }
        TextView textView3 = this.mShareTitleText;
        if (textView3 != null) {
            text = textView3.getText();
        } else {
            text = null;
        }
        textView2.setText(text);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('@');
        sb.append(this.mShareData.LIZLLL);
        textView.setText(StringBuilderCache.release(sb));
        if (this.mSaveBitmap == null) {
            SmartImageView smartImageView = this.mCoverImg;
            if (smartImageView != null) {
                drawingCache = smartImageView.getDrawingCache();
            }
            this.mSaveBitmap = drawingCache;
        }
        draweeView.setImageBitmap(this.mSaveBitmap);
        imageView.setImageBitmap(this.mQrImage.getDrawingCache());
        ImageView imageView2 = (ImageView) findViewById(R.id.logo);
        if (imageView2 != null) {
            imageView2.setImageResource(DefaultShareMultiAppResServiceImp.LIZ().getQrcodeDrawableRes());
        }
        TextView textView4 = (TextView) findViewById(R.id._2_7_res_0x7f0abde7);
        if (textView4 != null) {
            IShareMultiAppResService iShareMultiAppResServiceLIZ = DefaultShareMultiAppResServiceImp.LIZ();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView4.setText(iShareMultiAppResServiceLIZ.getShareScanTipsRes(context));
        }
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec((int) UIUtils.dip2Px(this.mContext, 375.0f), 1073741824), View.MeasureSpec.makeMeasureSpec((int) UIUtils.dip2Px(this.mContext, 597.0f), 1073741824));
        viewInflate.layout(0, 0, viewInflate.getMeasuredWidth(), viewInflate.getMeasuredHeight());
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(viewInflate.getMeasuredWidth(), viewInflate.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        viewInflate.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("share_card_");
        sb2.append(this.mShareData.LJ);
        Task.call(new ACallableS34S1200000_42(interfaceC20696215rx, saveImageToFile(StringBuilderCache.release(sb2), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap), this, 0), Task.UI_THREAD_EXECUTOR);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloseFriendShareCommandDialog(Context mContext, ShareCommandDialogCloseFriendParams mParams, C1084000eCp mShareData) {
        super(mContext, R.style.share_base_dialog);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mParams, "mParams");
        Intrinsics.checkNotNullParameter(mShareData, "mShareData");
        this.mContext = mContext;
        this.mParams = mParams;
        this.mShareData = mShareData;
        this.needLoadImageCount = 3;
        this.mEnterMethod = mParams.getEnterMethod();
    }
}
