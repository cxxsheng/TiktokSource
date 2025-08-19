package com.ss.android.ugc.aweme.share;

import X.C022I;
import X.C1027220cjF;
import X.C20678615p7;
import X.C20697015s5;
import X.C20697715sC;
import X.C20701515so;
import X.InterfaceC1094210eTI;
import X.InterfaceC20696215rx;
import X.InterfaceC20714515uu;
import Y.ACallableS70S0300000_42;
import Y.AContinuationS320S0200000_42;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.OnPermissionResult;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AnimatedImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.metrics.QrCodeSaveEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeImpl;
import com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;

/* loaded from: classes38.dex */
public class ProfileQrShareDialog extends BaseQRCodeShareDialog {
    public boolean isSaving;
    public TextView mAuthor;
    public AnimatedImageView mAvatar;
    public TextView mAwemeNumber;
    public FrameLayout mFlQRCode;
    public FrameLayout mFlShare;
    public ImageView mIvShareDou;
    public LinearLayout mLlTextInfo;
    public C20701515so mQrCodePresenter;
    public View mQrGuideV1;
    public View mQrGuideV2;
    public C20697715sC mQrShareViewHolder;
    public String mShareChannel;
    public final SharePackage mSharePackage;
    public int mShareType;
    public View mTopRight;
    public final User mUser;

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public int getResId() {
        return R.layout.__res_0x7f0d3345;
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public String getShareChannel() {
        return this.mShareChannel;
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public int getShareType() {
        return this.mShareType;
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public boolean showSingleShare() {
        return !TextUtils.isEmpty(this.mShareChannel);
    }

    private String getAwemeId() {
        String uniqueId;
        User user = this.mUser;
        if (user != null) {
            if (TextUtils.isEmpty(user.getUniqueId())) {
                uniqueId = this.mUser.getShortId();
            } else {
                uniqueId = this.mUser.getUniqueId();
            }
        } else {
            uniqueId = null;
        }
        if (StringUtils.isEmpty(uniqueId)) {
            return "";
        }
        return uniqueId;
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void getQRCode() {
        HashMap map = new HashMap();
        if (this.mSharePackage != null) {
            map.putAll(C1027220cjF.LIZIZ().getShareService().LIZ(this.mSharePackage.getExtras().getString("ecom_share_track_params", ""), this.mSharePackage.getItemType()));
        }
        C20701515so c20701515so = this.mQrCodePresenter;
        if (c20701515so != null) {
            ((C20678615p7) c20701515so.a).LIZIZ(4, 1, this.mUser.getUid(), C022I.LIZIZ(map));
        }
    }

    private void executeExperimentStyle() {
        this.mTopRight.setVisibility(0);
        this.mQrGuideV2.setVisibility(0);
        this.mQrGuideV1.setVisibility(8);
        this.mIvShareDou.setImageResource(R.drawable.__res_0x7f085a17);
        this.mIvShareDou.getLayoutParams().width = getValue(247.0f);
        this.mIvShareDou.getLayoutParams().height = getValue(134.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mIvShareDou.getLayoutParams();
        layoutParams.leftMargin = getValue(16.0f);
        layoutParams.rightMargin = getValue(16.0f);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.mFlQRCode.getLayoutParams();
        layoutParams2.width = getValue(175.0f);
        layoutParams2.height = getValue(175.0f);
        layoutParams2.topMargin = getValue(40.0f);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.mLlTextInfo.getLayoutParams();
        layoutParams3.topMargin = getValue(12.0f);
        layoutParams3.bottomMargin = getValue(16.0f);
        setSizeAndColor(this.mAuthor, 18.0f);
        setSizeAndColor(this.mAwemeNumber, 13.0f);
        setViewBackGround(120.0f, this.mQrImage);
        setViewBackGround(12.0f, this.mFlShare);
        setViewBackGround(21.0f, this.mTopRight);
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void bindView() {
        String uniqueId;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mAuthor.getLayoutParams();
        layoutParams.leftMargin = (int) UIUtils.dip2Px(this.mContext, 16.0f);
        layoutParams.rightMargin = (int) UIUtils.dip2Px(this.mContext, 16.0f);
        this.mAuthor.setGravity(1);
        this.mAwemeNumber.setGravity(1);
        this.mAwemeNumber.setTypeface(Typeface.DEFAULT);
        this.mAuthor.setText(this.mUser.getNickname());
        this.mAwemeNumber.setText(String.format(this.mContext.getString(R.string.__res_0x7f11673e), getAwemeId()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).requestLayout();
        C20697715sC c20697715sC = this.mQrShareViewHolder;
        User user = this.mUser;
        final C20697015s5 c20697015s5 = (C20697015s5) c20697715sC;
        if (user == null) {
            c20697015s5.getClass();
            return;
        }
        c20697015s5.LJII = user;
        c20697015s5.LIZLLL.setText(user.getNickname());
        TextView textView = c20697015s5.LJ;
        String string = c20697015s5.LIZ.getString(R.string.__res_0x7f11673e);
        Object[] objArr = new Object[1];
        User user2 = c20697015s5.LJII;
        if (user2 != null) {
            if (TextUtils.isEmpty(user2.getUniqueId())) {
                uniqueId = c20697015s5.LJII.getShortId();
            } else {
                uniqueId = c20697015s5.LJII.getUniqueId();
            }
        } else {
            uniqueId = null;
        }
        if (StringUtils.isEmpty(uniqueId)) {
            uniqueId = "";
        }
        objArr[0] = uniqueId;
        textView.setText(String.format(string, objArr));
        if (!TextUtils.isEmpty(c20697015s5.LJII.getSignature())) {
            c20697015s5.LJFF.setText(c20697015s5.LJII.getSignature());
        }
        if (c20697015s5.LJII.getAvatarMedium() == null) {
            return;
        }
        QrCodeImpl.LJIIJJI().LJ(c20697015s5.LJII.getAvatarMedium(), new InterfaceC20714515uu() { // from class: X.15s6
            @Override // X.InterfaceC20714515uu
            public final void LIZ(int i) {
                c20697015s5.LJI.setBackgroundColor(i);
                C20697015s5 c20697015s52 = c20697015s5;
                RemoteImageView remoteImageView = c20697015s52.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#");
                sb.append(Integer.toHexString(i));
                c20697015s52.LIZ(remoteImageView, StringBuilderCache.release(sb), 120.0f);
                C20697015s5 c20697015s53 = c20697015s5;
                View view = c20697015s53.LJIIIIZZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("#");
                sb2.append(Integer.toHexString(i));
                c20697015s53.LIZ(view, StringBuilderCache.release(sb2), 29.0f);
            }
        }, c20697015s5.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void initUI() {
        this.mQrCodePresenter = new C20701515so(new C20678615p7(), this);
        this.mAvatar = (AnimatedImageView) findViewById(R.id.k92);
        this.mAuthor = (TextView) findViewById(R.id._1qa_res_0x7f0ab453);
        this.mAwemeNumber = (TextView) findViewById(R.id._2_i_res_0x7f0abdf6);
        this.mQrImage = (ImageView) findViewById(R.id.ll8);
        this.mFlShare = (FrameLayout) findViewById(R.id.i6w);
        this.mIvShareDou = (ImageView) findViewById(R.id.nis);
        this.mFlQRCode = (FrameLayout) findViewById(R.id.i5l);
        this.mLlTextInfo = (LinearLayout) findViewById(R.id.ptu);
        this.mQrGuideV1 = findViewById(R.id.oc0);
        this.mQrGuideV2 = findViewById(R.id.u_j_res_0x7f0a8b92);
        this.mTopRight = findViewById(R.id._4s__res_0x7f0ac7b2);
        this.mQrShareViewHolder = new C20697015s5(this.mContext);
        executeExperimentStyle();
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog, X.InterfaceC20701615sp
    public void onGetQRCodeInfoSuccess(QRCodeInfo qRCodeInfo) {
        super.onGetQRCodeInfoSuccess(qRCodeInfo);
    }

    private int getValue(float f) {
        return (int) UIUtils.dip2Px(this.mContext, f);
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void onQRImageLoadSuccess(Bitmap bitmap) {
        super.onQRImageLoadSuccess(bitmap);
        RemoteImageView remoteImageView = ((C20697015s5) this.mQrShareViewHolder).LIZJ;
        if (remoteImageView != null) {
            remoteImageView.setImageBitmap(bitmap);
        }
        hideLoading();
    }

    public void saveShareImg2Gallery(final InterfaceC1094210eTI interfaceC1094210eTI) {
        if (canSave() && !this.isSaving && isShowing()) {
            this.isSaving = true;
            saveShareImg(interfaceC1094210eTI, new InterfaceC20696215rx() { // from class: X.15sA
                @Override // X.InterfaceC20696215rx
                public final void LIZ(String str) {
                    this.LIZ.lambda$saveShareImg2Gallery$0(interfaceC1094210eTI, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void lambda$saveShareImg$2(InterfaceC20696215rx interfaceC20696215rx, Task task) {
        interfaceC20696215rx.LIZ((String) task.getResult());
        this.isSaving = false;
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$clickShare$3(final InterfaceC1094210eTI interfaceC1094210eTI, final String str) {
        this.isSaving = false;
        if (str != null && UGFileUtilsKt.checkFileExists(str, false)) {
            Activity activity = this.mContext;
            UGPermissionsCert.LIZ.getClass();
            UGFileUtilsKt.doWithStoragePermission(activity, UGPermissionsCert.LJIILJJIL, new OnPermissionResult() { // from class: X.15s7
                @Override // com.bytedance.android.ug.OnPermissionResult
                public final void onSuccess() {
                    this.LIZJ.shareImage(interfaceC1094210eTI, str);
                    this.LIZJ.dismiss();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$saveShareImg2Gallery$0(InterfaceC1094210eTI interfaceC1094210eTI, String str) {
        if (str == null) {
            this.isSaving = false;
        } else {
            saveToChannel(str, interfaceC1094210eTI.key(), interfaceC1094210eTI.label());
        }
    }

    private void setSizeAndColor(TextView textView, float f) {
        textView.setTextSize(f);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.ConstTextInverse));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: saveQrToImg, reason: merged with bridge method [inline-methods] */
    public String lambda$saveShareImg$1(InterfaceC1094210eTI interfaceC1094210eTI, Bitmap bitmap) {
        String strKey = interfaceC1094210eTI.key();
        if ("save_local".equals(interfaceC1094210eTI.key())) {
            strKey = LiveAudienceAvatarConfig.DEFAULT;
        }
        QrCodeSaveEvent qrCodeSaveEvent = new QrCodeSaveEvent();
        qrCodeSaveEvent.LJIJJ = UGCMonitor.TYPE_VIDEO;
        qrCodeSaveEvent.LJIJJLI = strKey;
        qrCodeSaveEvent.LJIL = "general";
        qrCodeSaveEvent.post();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("share_card_profile_");
        sb.append(this.mUser.getUid());
        return saveImageToFile(StringBuilderCache.release(sb), bitmap);
    }

    private void setViewBackGround(float f, final View view) {
        float fDip2Px = UIUtils.dip2Px(this.mContext, f);
        final GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(fDip2Px);
        User user = this.mUser;
        if (user != null && user.getAvatarMedium() != null) {
            QrCodeImpl.LJIIJJI().LJ(this.mUser.getAvatarMedium(), new InterfaceC20714515uu() { // from class: X.15s8
                @Override // X.InterfaceC20714515uu
                public final void LIZ(int i) {
                    gradientDrawable.setColor(i);
                    view.setBackground(gradientDrawable);
                }
            }, getContext());
        }
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void clickShare(View view, final InterfaceC1094210eTI interfaceC1094210eTI) {
        if (this.mSharePackage != null) {
            C1027220cjF.LIZIZ().getShareService().LJIIIIZZ(this.mSharePackage.getExtras().getString("ecom_share_track_params"), this.mSharePackage.getItemType(), interfaceC1094210eTI.key(), "qr_code", null, null);
        }
        if (showSingleShare()) {
            if (!this.isSaving && isShowing()) {
                this.isSaving = true;
                saveShareImg(interfaceC1094210eTI, new InterfaceC20696215rx() { // from class: X.15sB
                    @Override // X.InterfaceC20696215rx
                    public final void LIZ(String str) {
                        this.LIZ.lambda$clickShare$3(interfaceC1094210eTI, str);
                    }
                });
                return;
            }
            return;
        }
        if (interfaceC1094210eTI.isInstalled(getContext())) {
            Activity activity = this.mContext;
            UGPermissionsCert.LIZ.getClass();
            UGFileUtilsKt.doWithStoragePermission(activity, UGPermissionsCert.LJIILJJIL, new OnPermissionResult() { // from class: X.15s9
                @Override // com.bytedance.android.ug.OnPermissionResult
                public final void onSuccess() {
                    this.LIZIZ.saveShareImg2Gallery(interfaceC1094210eTI);
                }
            });
            return;
        }
        DmtToast.makeNeutralToast(getContext(), interfaceC1094210eTI.LJIIIZ(getContext()), 0).show();
    }

    private void saveShareImg(InterfaceC1094210eTI interfaceC1094210eTI, InterfaceC20696215rx interfaceC20696215rx) {
        C20697015s5 c20697015s5 = (C20697015s5) this.mQrShareViewHolder;
        c20697015s5.getClass();
        try {
            c20697015s5.LIZIZ.measure(View.MeasureSpec.makeMeasureSpec(UIUtils.getScreenWidth(c20697015s5.LIZ), 1073741824), View.MeasureSpec.makeMeasureSpec((int) UIUtils.dip2Px(c20697015s5.LIZ, 560.0f), 1073741824));
            View view = c20697015s5.LIZIZ;
            view.layout(0, 0, view.getMeasuredWidth(), c20697015s5.LIZIZ.getMeasuredHeight());
            View view2 = c20697015s5.LIZIZ;
            try {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
                view2.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                    Task.callInBackground(new ACallableS70S0300000_42(interfaceC1094210eTI, this, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 4)).continueWith(new AContinuationS320S0200000_42(this, interfaceC20696215rx, 7), Task.UI_THREAD_EXECUTOR);
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.pro178", "capv", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                ExceptionMonitor.ensureNotReachHere(e);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha.pro184", "gcav", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            ExceptionMonitor.ensureNotReachHere(th);
        }
        this.isSaving = false;
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1172f8, 1).show();
        ExceptionMonitor.ensureNotReachHere("build bitmap is null");
        interfaceC20696215rx.LIZ(null);
    }

    public ProfileQrShareDialog(Activity activity, User user, SharePackage sharePackage) {
        super(activity);
        this.mShareType = -1;
        this.mUser = user;
        this.mContext = activity;
        this.mSharePackage = sharePackage;
    }

    public ProfileQrShareDialog(Context context, User user, int i, String str, SharePackage sharePackage) {
        super(context);
        this.mUser = user;
        this.mShareType = i;
        this.mShareChannel = str;
        this.mSharePackage = sharePackage;
    }
}
