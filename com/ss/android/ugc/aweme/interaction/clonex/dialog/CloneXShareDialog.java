package com.ss.android.ugc.aweme.interaction.clonex.dialog;

import X.C20678615p7;
import X.C20699115sQ;
import X.C20701515so;
import X.C3082011h;
import X.InterfaceC1094210eTI;
import X.InterfaceC20696215rx;
import Y.ACallableS34S1200000_42;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.OnPermissionResult;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.interaction.clonex.dialog.CloneXShareDialog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Calendar;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class CloneXShareDialog extends BaseQRCodeShareDialog {
    public static final C20699115sQ Companion = new Object() { // from class: X.15sQ
    };
    public final String[] avatarBgUrl;
    public ConstraintLayout clCloneShareRoot;
    public boolean isSaving;
    public SmartImageView ivAvatar;
    public SmartImageView ivShareBg;
    public final Context mContext;
    public C20701515so mQrCodePresenter;
    public int needLoadImageCount;
    public final ShareClonxDialogParams param;
    public DmtTextView tvDate;
    public DmtTextView tvUserName;
    public final User user;

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public int getResId() {
        return R.layout.__res_0x7f0d10bf;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final ShareClonxDialogParams getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public int getShareType() {
        return this.param.a;
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public String getShareChannel() {
        String str = this.param.b;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public boolean showSingleShare() {
        return !TextUtils.isEmpty(this.param.b);
    }

    public final void tryToHideLoading() {
        int i = this.needLoadImageCount - 1;
        this.needLoadImageCount = i;
        if (i <= 0) {
            hideLoading();
        }
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void getQRCode() {
        C20701515so c20701515so = this.mQrCodePresenter;
        if (c20701515so != null) {
            ((C20678615p7) c20701515so.a).LIZIZ(4, 0, this.user.getUid(), null);
        }
    }

    private final void resetUI() {
        Window window = getWindow();
        if (window == null) {
            return;
        }
        window.setLayout(-1, -1);
        setCanceledOnTouchOutside(true);
        window.setBackgroundDrawableResource(R.color.__res_0x7f060599);
        final int screenHeight = UIUtils.getScreenHeight(this.mContext);
        final int screenWidth = UIUtils.getScreenWidth(this.mContext);
        ViewGroup viewGroup = this.mShareContent;
        if (viewGroup != null) {
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.15sK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Integer numValueOf;
                    Integer numValueOf2;
                    ViewGroup.LayoutParams layoutParams;
                    ViewGroup.LayoutParams layoutParams2;
                    ViewGroup viewGroup2 = this.a.mShareContent;
                    ViewGroup.LayoutParams layoutParams3 = null;
                    if (viewGroup2 != null) {
                        numValueOf = Integer.valueOf(viewGroup2.getHeight());
                    } else {
                        numValueOf = null;
                    }
                    ViewGroup viewGroup3 = this.a.mShareContent;
                    if (viewGroup3 != null && (numValueOf2 = Integer.valueOf(viewGroup3.getWidth())) != null) {
                        int i = screenWidth;
                        CloneXShareDialog cloneXShareDialog = this.a;
                        float fIntValue = numValueOf2.intValue();
                        float f = (i * 0.78f) / fIntValue;
                        ViewGroup viewGroup4 = cloneXShareDialog.mShareContent;
                        if (viewGroup4 != null) {
                            layoutParams = viewGroup4.getLayoutParams();
                        } else {
                            layoutParams = null;
                        }
                        if (numValueOf != null) {
                            int iIntValue = numValueOf.intValue();
                            if (layoutParams != null) {
                                layoutParams.height = (int) (iIntValue * f);
                            }
                            ImageView imageView = cloneXShareDialog.mQrImage;
                            if (imageView != null) {
                                C1214150hak.LJFF(imageView, (int) (iIntValue * f * 0.036956523f));
                            }
                        }
                        if (layoutParams != null) {
                            layoutParams.width = (int) (fIntValue * f);
                        }
                        ViewGroup viewGroup5 = cloneXShareDialog.mShareContent;
                        if (viewGroup5 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup5, layoutParams);
                        }
                        ImageView imageView2 = cloneXShareDialog.mQrImage;
                        if (imageView2 != null) {
                            layoutParams2 = imageView2.getLayoutParams();
                            if (layoutParams2 != null) {
                                layoutParams2.width = (int) (UnitUtils.dp2px(48.0d) * f);
                                layoutParams2.height = (int) (UnitUtils.dp2px(48.0d) * f);
                            }
                        } else {
                            layoutParams2 = null;
                        }
                        ImageView imageView3 = cloneXShareDialog.mQrImage;
                        if (imageView3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, layoutParams2);
                        }
                        ImageView imageView4 = cloneXShareDialog.mQrImage;
                        if (imageView4 != null) {
                            C1214150hak.LJII(imageView4, (int) (fIntValue * f * 0.054237287f));
                        }
                    }
                    if (screenHeight / screenWidth > 1.7777778f) {
                        ViewGroup viewGroup6 = this.a.mShareContent;
                        if (viewGroup6 != null) {
                            C1214150hak.LJFF(viewGroup6, (int) (UIUtils.getScreenHeight(r0.getMContext()) * 0.04f));
                        }
                    } else {
                        ViewGroup viewGroup7 = this.a.mShareContent;
                        if (viewGroup7 != null) {
                            C1214150hak.LJFF(viewGroup7, (int) (UIUtils.getScreenHeight(r0.getMContext()) * 0.02f));
                        }
                    }
                    SmartImageView smartImageView = this.a.ivAvatar;
                    if (smartImageView != null && (layoutParams3 = smartImageView.getLayoutParams()) != null) {
                        layoutParams3.height = 0;
                    }
                    SmartImageView smartImageView2 = this.a.ivAvatar;
                    if (smartImageView2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams3);
                    }
                    SmartImageView smartImageView3 = this.a.ivAvatar;
                    if (smartImageView3 != null) {
                        C1214150hak.LJFF(smartImageView3, (int) (screenHeight * 0.07f));
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void doAnimate() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.mShareContent, 0).animate().translationY(0.0f).setDuration(200L).start();
        this.mShareListLayout.animate().translationY(0.0f).setDuration(200L).start();
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void initUI() {
        this.mQrCodePresenter = new C20701515so(new C20678615p7(), this);
        this.ivShareBg = (SmartImageView) findViewById(R.id.mh_);
        this.tvUserName = (DmtTextView) findViewById(R.id._1k__res_0x7f0ab384);
        this.tvDate = (DmtTextView) findViewById(R.id._1iw_res_0x7f0ab324);
        this.ivAvatar = (SmartImageView) findViewById(R.id.mgm);
        this.mQrImage = (ImageView) findViewById(R.id.ljc);
        this.clCloneShareRoot = (ConstraintLayout) findViewById(R.id.dmp);
        resetUI();
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void bindView() {
        SmartImageView smartImageView;
        String[] strArr = this.avatarBgUrl;
        if (strArr != null && strArr.length != 0) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strArr[0]);
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.cornersRadius(UnitUtils.dp2px(12.0d));
            lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f081e6c);
            lightenImageRequestBuilderLoad.LJIJI = R.drawable.__res_0x7f081e6c;
            lightenImageRequestBuilderLoad.into(this.ivShareBg);
            lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.15sN
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                    this.LIZIZ.tryToHideLoading();
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                    this.LIZIZ.tryToHideLoading();
                }
            });
        }
        SmartImageView smartImageView2 = this.ivAvatar;
        if (smartImageView2 != null) {
            smartImageView2.setBackgroundResource(R.color.transparent);
        }
        SmartImageView smartImageView3 = this.ivAvatar;
        if (smartImageView3 != null) {
            smartImageView3.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        Bitmap bitmap = this.param.c;
        if (bitmap != null && (smartImageView = this.ivAvatar) != null) {
            smartImageView.setImageBitmap(bitmap);
        }
        DmtTextView dmtTextView = this.tvUserName;
        if (dmtTextView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('@');
            sb.append(UserNameUtils.LIZIZ(this.user, ""));
            dmtTextView.setText(StringBuilderCache.release(sb));
        }
        int i = Calendar.getInstance().get(2) + 1;
        int i2 = Calendar.getInstance().get(5);
        String strValueOf = String.valueOf(i);
        if (i < 10) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('0');
            sb2.append(i);
            strValueOf = StringBuilderCache.release(sb2);
        }
        String strValueOf2 = String.valueOf(i2);
        if (i2 < 10) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('0');
            sb3.append(i2);
            strValueOf2 = StringBuilderCache.release(sb3);
        }
        DmtTextView dmtTextView2 = this.tvDate;
        if (dmtTextView2 != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strValueOf);
            sb4.append('.');
            sb4.append(strValueOf2);
            dmtTextView2.setText(StringBuilderCache.release(sb4));
        }
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void onQRImageLoadSuccess(Bitmap bitmap) {
        super.onQRImageLoadSuccess(bitmap);
        tryToHideLoading();
    }

    public final void saveShareImg2Gallery(final InterfaceC1094210eTI interfaceC1094210eTI) {
        if (canSave() && !this.isSaving && isShowing()) {
            this.isSaving = true;
            saveShareImg(interfaceC1094210eTI, new InterfaceC20696215rx() { // from class: X.15sM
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

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.param.d);
        eventMapBuilderNewBuilder.appendParam("enter_method", this.param.e);
        eventMapBuilderNewBuilder.appendParam("previous_page", this.param.f);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_avatar_share", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.clonex.dialog.CloneXShareDialog", "com.ss.android.ugc.aweme.interaction.clonex.dialog.CloneXShareDialog", "onCreate", "(Landroid/os/Bundle;)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloneXShareDialog(Context mContext, ShareClonxDialogParams param) {
        super(mContext, R.style.share_base_dialog);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(param, "param");
        this.mContext = mContext;
        this.param = param;
        this.avatarBgUrl = (String[]) SettingsManager.getInstance().getValueSafely("clonex_virtual_avatar_share_card_bg_image", String[].class, C3082011h.LIZ);
        this.needLoadImageCount = 2;
        User curUser = AccountProxyService.userService().getCurUser();
        Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
        this.user = curUser;
    }

    private final void saveShareImg(InterfaceC1094210eTI interfaceC1094210eTI, InterfaceC20696215rx interfaceC20696215rx) {
        if (interfaceC1094210eTI == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.param.d);
        eventMapBuilderNewBuilder.appendParam("previous_page", this.param.f);
        eventMapBuilderNewBuilder.appendParam("platform", interfaceC1094210eTI.key());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_avatar", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.clonex.dialog.CloneXShareDialog", "com.ss.android.ugc.aweme.interaction.clonex.dialog.CloneXShareDialog", "saveShareImg", "(Lcom/ss/android/ugc/aweme/sharer/Channel;Lcom/ss/android/ugc/aweme/share/dialog/BaseQRCodeShareDialog$IImageSave;)V", "0");
        ConstraintLayout constraintLayout = this.clCloneShareRoot;
        if (constraintLayout != null) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(constraintLayout.getMeasuredWidth(), constraintLayout.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            constraintLayout.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
            Task.call(new ACallableS34S1200000_42(interfaceC20696215rx, saveImageToFile("share_card_clonex", bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap), this, 1), Task.UI_THREAD_EXECUTOR);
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
                saveShareImg(interfaceC1094210eTI, new InterfaceC20696215rx() { // from class: X.15sL
                    @Override // X.InterfaceC20696215rx
                    public final void LIZ(final String str) {
                        Context mContext = this.LIZ.getMContext();
                        Intrinsics.checkNotNull(mContext, "null cannot be cast to non-null type android.app.Activity");
                        UGPermissionsCert.LIZ.getClass();
                        TokenCert tokenCert = UGPermissionsCert.LJII;
                        final CloneXShareDialog cloneXShareDialog = this.LIZ;
                        final InterfaceC1094210eTI interfaceC1094210eTI2 = interfaceC1094210eTI;
                        UGFileUtilsKt.doWithStoragePermission1((Activity) mContext, tokenCert, new OnPermissionResult() { // from class: X.15sO
                            @Override // com.bytedance.android.ug.OnPermissionResult
                            public final void onSuccess() {
                                cloneXShareDialog.shareImage(interfaceC1094210eTI2, str);
                                cloneXShareDialog.dismiss();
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
            UGFileUtilsKt.doWithStoragePermission1((Activity) context2, UGPermissionsCert.LJII, new OnPermissionResult() { // from class: X.15sP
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
}
