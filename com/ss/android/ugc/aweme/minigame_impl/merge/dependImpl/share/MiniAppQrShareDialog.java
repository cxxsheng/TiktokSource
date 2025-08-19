package com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.share;

import X.C1084000eCp;
import X.C20678615p7;
import X.C20699215sR;
import X.C20701515so;
import X.InterfaceC1094210eTI;
import X.InterfaceC1883700z0f;
import X.InterfaceC20696715s2;
import X.InterfaceC20699815sX;
import Y.ACallableS70S0300000_42;
import Y.AContinuationS320S0200000_42;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener;
import com.byted.mgl.merge.service.api.privacy.permission.PermitResult;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.metrics.QrCodeSaveEvent;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog;
import com.ss.android.ugc.aweme.utils.permission.PermissionUtils;
import java.util.List;

/* loaded from: classes38.dex */
public class MiniAppQrShareDialog extends BaseQRCodeShareDialog {
    public boolean isSaving;
    public TextView mAuthor;
    public TextView mAwemeNumber;
    public C20701515so mQrCodePresenter;
    public C20699215sR mQrShareViewHolder;
    public String mShareChannel;
    public C1084000eCp mShareData;
    public int mShareType;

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

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void bindBaseView() {
        super.bindBaseView();
        if (TextUtils.equals(this.mShareChannel, "fancyCodeShare")) {
            this.mShareToBtn.setText(this.mContext.getString(R.string.__res_0x7f117786));
        }
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void getQRCode() {
        C20701515so c20701515so = this.mQrCodePresenter;
        C1084000eCp c1084000eCp = this.mShareData;
        ((C20678615p7) c20701515so.a).LIZIZ(c1084000eCp.LIZ, 0, c1084000eCp.LJFF, null);
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void initUI() {
        this.mAuthor = (TextView) findViewById(R.id._1qa_res_0x7f0ab453);
        this.mAwemeNumber = (TextView) findViewById(R.id._2_i_res_0x7f0abdf6);
        this.mQrImage = (ImageView) findViewById(R.id.ll8);
        this.mQrShareViewHolder = new C20699215sR(this.mContext);
        this.mQrCodePresenter = new C20701515so(new C20678615p7(), this);
    }

    private void scaleForLandscape() {
        Window window;
        if (getContext().getResources().getConfiguration().orientation == 2 && (window = getWindow()) != null) {
            window.setLayout(-1, -1);
            ViewUtils.LJFF(this);
            View viewFindViewById = findViewById(R.id.x5w);
            viewFindViewById.getLayoutParams().height = -2;
            viewFindViewById.measure(0, 0);
            int measuredHeight = viewFindViewById.getMeasuredHeight();
            float screenHeight = UIUtils.getScreenHeight(r2) * 0.9f;
            float f = measuredHeight;
            if (f > screenHeight) {
                viewFindViewById.getLayoutParams().height = measuredHeight;
                float f2 = screenHeight / f;
                scaleView(viewFindViewById, f2);
                scaleView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById, R.id.cjk), 1.0f / f2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void bindView() {
        this.mAuthor.setText(this.mShareData.LIZLLL);
        this.mAwemeNumber.setText(this.mShareData.LIZJ);
        final C20699215sR c20699215sR = this.mQrShareViewHolder;
        C1084000eCp c1084000eCp = this.mShareData;
        c20699215sR.LJ.setText(c1084000eCp.LIZLLL);
        c20699215sR.LIZLLL.setText(c1084000eCp.LIZJ);
        c20699215sR.LIZJ.setVisibility(8);
        c20699215sR.LJFF.setImageLoadFinishListener(new InterfaceC1883700z0f() { // from class: X.15sU
            @Override // X.InterfaceC1883700z0f
            public final /* synthetic */ void LIZ(ImageInfo imageInfo) {
            }

            @Override // X.InterfaceC1883700z0f
            public final void onLoadFinish() {
                c20699215sR.getClass();
                System.currentTimeMillis();
            }
        });
        c20699215sR.LJFF.setDrawingCacheEnabled(true);
        c20699215sR.LIZIZ.setDrawingCacheEnabled(true);
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        scaleForLandscape();
    }

    public void saveShareImg2Gallery(final InterfaceC1094210eTI interfaceC1094210eTI) {
        saveShareImg(interfaceC1094210eTI, new InterfaceC20699815sX() { // from class: X.15sV
            @Override // X.InterfaceC20699815sX
            public final void LIZ(String str) {
                this.LIZ.lambda$saveShareImg2Gallery$0(interfaceC1094210eTI, str);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void onQRImageLoadSuccess(Bitmap bitmap) {
        super.onQRImageLoadSuccess(bitmap);
        C20699215sR c20699215sR = this.mQrShareViewHolder;
        if (c20699215sR != null) {
            ImageView imageView = c20699215sR.LIZIZ;
            if (imageView != null) {
                imageView.setImageBitmap(bitmap);
            }
            System.currentTimeMillis();
        }
        hideLoading();
    }

    private void scaleView(View view, float f) {
        view.setScaleX(f);
        view.setScaleY(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void lambda$saveShareImg$2(InterfaceC20699815sX interfaceC20699815sX, Task task) {
        interfaceC20699815sX.LIZ((String) task.getResult());
        this.isSaving = false;
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$saveShareImg2Gallery$0(InterfaceC1094210eTI interfaceC1094210eTI, String str) {
        if (!TextUtils.isEmpty(str) && UGFileUtilsKt.checkFileExists(str)) {
            saveToChannel(str, interfaceC1094210eTI.key(), interfaceC1094210eTI.label(), this.mListener);
        } else {
            this.isSaving = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: saveQrToImg, reason: merged with bridge method [inline-methods] */
    public String lambda$saveShareImg$1(InterfaceC1094210eTI interfaceC1094210eTI, Bitmap bitmap) {
        String strKey = interfaceC1094210eTI.key();
        if (interfaceC1094210eTI.key().equals("save_local")) {
            strKey = LiveAudienceAvatarConfig.DEFAULT;
        }
        QrCodeSaveEvent qrCodeSaveEvent = new QrCodeSaveEvent();
        qrCodeSaveEvent.LJIJJ = "miniapp";
        qrCodeSaveEvent.LJIJJLI = strKey;
        qrCodeSaveEvent.LJIL = "general";
        qrCodeSaveEvent.post();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("share_card_");
        sb.append(this.mShareData.LJ);
        return saveImageToFile(StringBuilderCache.release(sb), bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clickShare$3(final InterfaceC1094210eTI interfaceC1094210eTI, final String str) {
        if (!TextUtils.isEmpty(str) && UGFileUtilsKt.checkFileExists(str)) {
            if (Build.VERSION.SDK_INT < 33 && PermissionUtils.checkExternalStoragePermission(this.mContext) != 0) {
                ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getPermissionDelegate().requestPermissions(this.mContext, PrivacyTokenUtil.INSTANCE.getStorageToken(null), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, new AbsPermitListener() { // from class: X.15sS
                    @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                    public final void onDenied(List<PermitResult> list) {
                    }

                    @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                    public final void onGranted() {
                        this.LIZJ.shareImage(interfaceC1094210eTI, str);
                        this.LIZJ.dismiss();
                    }
                });
                return;
            }
            shareImage(interfaceC1094210eTI, str);
            dismiss();
        }
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void clickShare(View view, final InterfaceC1094210eTI interfaceC1094210eTI) {
        if (!this.isSaving && isShowing()) {
            if (showSingleShare()) {
                saveShareImg(interfaceC1094210eTI, new InterfaceC20699815sX() { // from class: X.15sW
                    @Override // X.InterfaceC20699815sX
                    public final void LIZ(String str) {
                        this.LIZ.lambda$clickShare$3(interfaceC1094210eTI, str);
                    }
                });
                return;
            }
            if (interfaceC1094210eTI.isInstalled(getContext())) {
                if (Build.VERSION.SDK_INT < 33 && PermissionUtils.checkExternalStoragePermission(this.mContext) != 0) {
                    ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getPermissionDelegate().requestPermissions(this.mContext, (String) null, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, new AbsPermitListener() { // from class: X.15sT
                        @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                        public final void onGranted() {
                            this.LIZIZ.saveShareImg2Gallery(interfaceC1094210eTI);
                        }

                        @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                        public final void onDenied(List<PermitResult> list) {
                            this.LIZIZ.isSaving = false;
                        }
                    });
                    return;
                }
                saveShareImg2Gallery(interfaceC1094210eTI);
                return;
            }
            this.isSaving = false;
            DmtToast.makeNeutralToast(getContext(), interfaceC1094210eTI.LJIIIZ(getContext()), 0).show();
        }
    }

    private void saveShareImg(InterfaceC1094210eTI interfaceC1094210eTI, InterfaceC20699815sX interfaceC20699815sX) {
        if (!this.isSaving && isShowing()) {
            this.isSaving = true;
            if (!canSave()) {
                DmtToast.makeNeutralToast(ApplicationHolder.getApplication(), R.string.__res_0x7f1172f8, 1).show();
                this.isSaving = false;
                return;
            }
            C20699215sR c20699215sR = this.mQrShareViewHolder;
            c20699215sR.getClass();
            try {
                c20699215sR.LIZ.measure(View.MeasureSpec.makeMeasureSpec(750, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                View view = c20699215sR.LIZ;
                view.layout(0, 0, view.getMeasuredWidth(), c20699215sR.LIZ.getMeasuredHeight());
                View view2 = c20699215sR.LIZ;
                try {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
                    view2.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                        Task.callInBackground(new ACallableS70S0300000_42(interfaceC1094210eTI, this, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 5)).continueWith(new AContinuationS320S0200000_42(this, interfaceC20699815sX, 8), Task.UI_THREAD_EXECUTOR);
                        return;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.dep1.sha.min78", "capv", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    ExceptionMonitor.ensureNotReachHere(e);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min3.me.dep1.sha.min78", "gcav", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                ExceptionMonitor.ensureNotReachHere(th);
            }
            this.isSaving = false;
            DmtToast.makeNeutralToast(ApplicationHolder.getApplication(), R.string.__res_0x7f1172f8, 1).show();
            ExceptionMonitor.ensureNotReachHere("build bitmap is null");
            interfaceC20699815sX.LIZ(null);
        }
    }

    public MiniAppQrShareDialog(Activity activity, C1084000eCp c1084000eCp, int i, String str) {
        super(activity);
        this.mContext = activity;
        this.mShareData = c1084000eCp;
        this.mShareType = i;
        this.mShareChannel = str;
    }

    public MiniAppQrShareDialog(Activity activity, C1084000eCp c1084000eCp, final OnMicroShareEventListener onMicroShareEventListener, InterfaceC20696715s2 interfaceC20696715s2) {
        super(activity);
        this.mShareType = -1;
        this.mContext = activity;
        this.mShareData = c1084000eCp;
        this.mShareChannel = c1084000eCp.LJI;
        this.mShareType = c1084000eCp.LJII;
        this.mListener = new OnMicroShareEventListener() { // from class: X.0x1b
            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
            public final /* synthetic */ void onDialogClick(String str, String str2) {
                OnMicroShareEventListener.CC.$default$onDialogClick(this, str, str2);
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
            public final /* synthetic */ void onDialogHide(String str) {
                OnMicroShareEventListener.CC.$default$onDialogHide(this, str);
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
            public final /* synthetic */ void onDialogShow(String str) {
                OnMicroShareEventListener.CC.$default$onDialogShow(this, str);
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
            public final /* synthetic */ void onFail(String str, List list) {
                onFail(str);
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
            public final /* synthetic */ void onSuccess(String str, List list) {
                onSuccess(str);
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
            public final void onCancel(String str) {
                onMicroShareEventListener.onCancel(str);
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
            public final void onFail(String str) {
                onMicroShareEventListener.onFail(str);
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
            public final void onSuccess(String str) {
                onMicroShareEventListener.onSuccess(str);
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
            public final void onItemClick(String str, boolean z) {
                onMicroShareEventListener.onItemClick(str, z);
            }
        };
        this.mQRChannelShareListener = interfaceC20696715s2;
    }
}
