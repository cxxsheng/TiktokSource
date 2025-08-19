package com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share;

import X.C1084000eCp;
import X.C20678615p7;
import X.C20701515so;
import X.InterfaceC1094210eTI;
import X.InterfaceC1883700z0f;
import X.InterfaceC20696715s2;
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
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionResult;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction;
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
    public g mQrShareViewHolder;
    public String mShareChannel;
    public C1084000eCp mShareData;
    public int mShareType;

    public interface c {
        void LIZ(String str);
    }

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

    public class b extends PermissionRequestAction {
        public final /* synthetic */ InterfaceC1094210eTI LIZ;

        @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
        public final void onGranted() {
            MiniAppQrShareDialog.this.saveShareImg2Gallery(this.LIZ);
        }

        @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
        public final void onDenied(List<BdpPermissionResult> list) {
            MiniAppQrShareDialog.this.isSaving = false;
        }

        public b(InterfaceC1094210eTI interfaceC1094210eTI) {
            this.LIZ = interfaceC1094210eTI;
        }
    }

    public class a extends PermissionRequestAction {
        public final /* synthetic */ InterfaceC1094210eTI LIZ;
        public final /* synthetic */ String LIZIZ;

        @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
        public final void onDenied(List<BdpPermissionResult> list) {
        }

        @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
        public final void onGranted() {
            MiniAppQrShareDialog.this.shareImage(this.LIZ, this.LIZIZ);
            MiniAppQrShareDialog.this.dismiss();
        }

        public a(InterfaceC1094210eTI interfaceC1094210eTI, String str) {
            this.LIZ = interfaceC1094210eTI;
            this.LIZIZ = str;
        }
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
        this.mQrShareViewHolder = new g(this.mContext);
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
        final g gVar = this.mQrShareViewHolder;
        C1084000eCp c1084000eCp = this.mShareData;
        gVar.LJ.setText(c1084000eCp.LIZLLL);
        gVar.LIZLLL.setText(c1084000eCp.LIZJ);
        gVar.LIZJ.setVisibility(8);
        gVar.LJFF.setImageLoadFinishListener(new InterfaceC1883700z0f() { // from class: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share.f
            @Override // X.InterfaceC1883700z0f
            public final /* synthetic */ void LIZ(ImageInfo imageInfo) {
            }

            @Override // X.InterfaceC1883700z0f
            public final void onLoadFinish() {
                gVar.getClass();
                System.currentTimeMillis();
            }
        });
        gVar.LJFF.setDrawingCacheEnabled(true);
        gVar.LIZIZ.setDrawingCacheEnabled(true);
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        scaleForLandscape();
    }

    public void saveShareImg2Gallery(final InterfaceC1094210eTI interfaceC1094210eTI) {
        saveShareImg(interfaceC1094210eTI, new c() { // from class: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share.d
            @Override // com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share.MiniAppQrShareDialog.c
            public final void LIZ(String str) {
                this.LIZ.lambda$saveShareImg2Gallery$0(interfaceC1094210eTI, str);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void onQRImageLoadSuccess(Bitmap bitmap) {
        super.onQRImageLoadSuccess(bitmap);
        g gVar = this.mQrShareViewHolder;
        if (gVar != null) {
            ImageView imageView = gVar.LIZIZ;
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
    public /* synthetic */ Void lambda$saveShareImg$2(c cVar, Task task) {
        cVar.LIZ((String) task.getResult());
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
    public /* synthetic */ void lambda$clickShare$3(InterfaceC1094210eTI interfaceC1094210eTI, String str) {
        if (!TextUtils.isEmpty(str) && UGFileUtilsKt.checkFileExists(str)) {
            if (Build.VERSION.SDK_INT < 29 && PermissionUtils.checkExternalStoragePermission(this.mContext) != 0) {
                ((BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class)).requestPermissions(this.mContext, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, new a(interfaceC1094210eTI, str), "bpea-awemeBDP_MiniAppQrShare_showSingleShare_permission");
            } else {
                shareImage(interfaceC1094210eTI, str);
                dismiss();
            }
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

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void clickShare(View view, final InterfaceC1094210eTI interfaceC1094210eTI) {
        if (!this.isSaving && isShowing()) {
            if (showSingleShare()) {
                saveShareImg(interfaceC1094210eTI, new c() { // from class: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share.e
                    @Override // com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share.MiniAppQrShareDialog.c
                    public final void LIZ(String str) {
                        this.LIZ.lambda$clickShare$3(interfaceC1094210eTI, str);
                    }
                });
                return;
            }
            if (interfaceC1094210eTI.isInstalled(getContext())) {
                if (Build.VERSION.SDK_INT < 29 && PermissionUtils.checkExternalStoragePermission(this.mContext) != 0) {
                    ((BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class)).requestPermissions(this.mContext, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, new b(interfaceC1094210eTI), "bpea-awemeBDP_MiniAppQrShare_permission");
                    return;
                }
                saveShareImg2Gallery(interfaceC1094210eTI);
                return;
            }
            this.isSaving = false;
            DmtToast.makeNeutralToast(getContext(), interfaceC1094210eTI.LJIIIZ(getContext()), 0).show();
        }
    }

    private void saveShareImg(InterfaceC1094210eTI interfaceC1094210eTI, c cVar) {
        if (!this.isSaving && isShowing()) {
            this.isSaving = true;
            if (!canSave()) {
                DmtToast.makeNeutralToast(ApplicationHolder.getApplication(), R.string.__res_0x7f1172f8, 1).show();
                this.isSaving = false;
                return;
            }
            g gVar = this.mQrShareViewHolder;
            gVar.getClass();
            try {
                gVar.LIZ.measure(View.MeasureSpec.makeMeasureSpec(750, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                View view = gVar.LIZ;
                view.layout(0, 0, view.getMeasuredWidth(), gVar.LIZ.getMeasuredHeight());
                View view2 = gVar.LIZ;
                try {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
                    view2.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                        Task.callInBackground(new ACallableS70S0300000_42(interfaceC1094210eTI, this, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 1)).continueWith(new AContinuationS320S0200000_42(this, cVar, 3), Task.UI_THREAD_EXECUTOR);
                        return;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.sha.min78", "capv", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    ExceptionMonitor.ensureNotReachHere(e);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.dep1.sha.min78", "gcav", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                ExceptionMonitor.ensureNotReachHere(th);
            }
            this.isSaving = false;
            DmtToast.makeNeutralToast(ApplicationHolder.getApplication(), R.string.__res_0x7f1172f8, 1).show();
            ExceptionMonitor.ensureNotReachHere("build bitmap is null");
            cVar.LIZ(null);
        }
    }

    public MiniAppQrShareDialog(Activity activity, C1084000eCp c1084000eCp, int i, String str) {
        super(activity);
        this.mContext = activity;
        this.mShareData = c1084000eCp;
        this.mShareType = i;
        this.mShareChannel = str;
    }

    public MiniAppQrShareDialog(Activity activity, C1084000eCp c1084000eCp, OnMicroShareEventListener onMicroShareEventListener, InterfaceC20696715s2 interfaceC20696715s2) {
        super(activity);
        this.mShareType = -1;
        this.mContext = activity;
        this.mShareData = c1084000eCp;
        this.mShareChannel = c1084000eCp.LJI;
        this.mShareType = c1084000eCp.LJII;
        this.mListener = onMicroShareEventListener;
        this.mQRChannelShareListener = interfaceC20696715s2;
    }
}
