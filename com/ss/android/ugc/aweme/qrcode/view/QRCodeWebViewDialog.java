package com.ss.android.ugc.aweme.qrcode.view;

import X.C0G8J;
import X.C1008460cEz;
import X.C20678615p7;
import X.C20693015rR;
import X.C20699915sY;
import X.C20701515so;
import X.C530400KkN;
import X.C659690PnQ;
import X.CallableC20678715p8;
import X.InterfaceC1094210eTI;
import X.InterfaceC20696715s2;
import Y.ACallableS429S0100000_42;
import Y.AContinuationS320S0200000_42;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AnimatedImageView;
import com.ss.android.ugc.aweme.discover.absettings.SearchTarget15CompatExp;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.metrics.QrCodeSaveEvent;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class QRCodeWebViewDialog extends BaseQRCodeShareDialog {
    public int actualHeight;
    public int actualWidth;
    public float imageViewRatio;
    public String mActivityName;
    public Bitmap mBitmap;
    public Activity mContext;
    public int mDialogType;
    public C20701515so mQrCodePresenter;
    public String mQrCodeString;
    public String mQrcodeUrl;
    public TextView mShareDes;
    public String mShareDescString;
    public AnimatedImageView mShareImage;
    public boolean mShareImageLoaded;
    public String mShareType;
    public String mThumbUrl;
    public long qrImgLoadSucTimeStamp;
    public String u1;
    public String u2;

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog, X.InterfaceC20701615sp
    public void getQRCodeFailed(Exception exc) {
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public int getResId() {
        return R.layout.__res_0x7f0d44d3;
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public String getShareChannel() {
        return this.mShareType;
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public int getShareType() {
        return this.mDialogType;
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public boolean showSingleShare() {
        return !TextUtils.isEmpty(this.mShareType);
    }

    private boolean canNotSave() {
        if (!TextUtils.isEmpty(this.mQrCodeString) && !TextUtils.isEmpty(this.mThumbUrl) && this.mShareImageLoaded && this.qrImgLoadSucTimeStamp != 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void getQRCode() {
        C20701515so c20701515so = this.mQrCodePresenter;
        String strEncodeToString = Base64.encodeToString(this.mQrcodeUrl.getBytes(), 2);
        C0G8J c0g8j = (C0G8J) c20701515so.a;
        c0g8j.getClass();
        C1008460cEz.LIZIZ().LIZ(c0g8j.a, new CallableC20678715p8(11, strEncodeToString, null), 0);
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void initUI() {
        AnimatedImageView animatedImageView = (AnimatedImageView) findViewById(R.id.x3r);
        this.mShareImage = animatedImageView;
        animatedImageView.setDrawingCacheEnabled(true);
        this.mShareDes = (TextView) findViewById(R.id.x2e);
        ImageView imageView = (ImageView) findViewById(R.id.x5t);
        this.mQrImage = imageView;
        imageView.setDrawingCacheEnabled(true);
        this.mQrCodePresenter = new C20701515so(new C20678615p7(), this);
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void bindView() {
        this.mShareDes.setText(this.mShareDescString);
        UrlModel urlModel = new UrlModel();
        urlModel.setUri(this.mThumbUrl);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.mThumbUrl);
        urlModel.setUrlList(arrayList);
        this.mShareImage.setImageLoadFinishListener(new C20699915sY(this));
        this.mShareImage.getHierarchy().setActualImageScaleType(C659690PnQ.LIZ);
        AnimatedImageView animatedImageView = this.mShareImage;
        FrescoHelper.LJIIL(animatedImageView, urlModel, animatedImageView.getControllerListener());
        if (this.mShareImage.getDrawable() != null) {
            this.mShareImage.getDrawable().setVisible(true, false);
        }
    }

    public void setActivityName(String str) {
        this.mActivityName = str;
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void onQRImageLoadSuccess(Bitmap bitmap) {
        super.onQRImageLoadSuccess(bitmap);
        this.qrImgLoadSucTimeStamp = System.currentTimeMillis();
    }

    public Bitmap loadBitmapFromView(View view) {
        int width = view.getWidth();
        int height = view.getHeight();
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        canvas.drawColor(-1);
        view.layout(0, 0, width, height);
        view.draw(canvas);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog, X.InterfaceC20701615sp
    public void onGetQRCodeInfoSuccess(QRCodeInfo qRCodeInfo) {
        if (qRCodeInfo != null) {
            super.onGetQRCodeInfoSuccess(qRCodeInfo);
            this.mQrCodeString = qRCodeInfo.LJJLJ().getUrlList().get(0);
        }
        hideLoading();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void lambda$clickShare$1(InterfaceC1094210eTI interfaceC1094210eTI, Task task) {
        if (((Boolean) task.getResult()).booleanValue()) {
            gotoOtherApp(interfaceC1094210eTI.key(), interfaceC1094210eTI.label());
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Void lambda$clickShare$0(InterfaceC1094210eTI interfaceC1094210eTI, Task task) {
        Uri localUri;
        if (((Boolean) task.getResult()).booleanValue()) {
            if (this.mDialogType == 1) {
                gotoOtherApp(interfaceC1094210eTI.key(), interfaceC1094210eTI.label());
            } else {
                dismiss();
                Context context = getContext();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("file://");
                sb.append(this.mLastSavedFilePath);
                String strRelease = StringBuilderCache.release(sb);
                if (TextUtils.isEmpty(strRelease)) {
                    localUri = null;
                } else {
                    localUri = C530400KkN.LIZ(context, new File(strRelease));
                }
                String localPath = this.mLastSavedFilePath;
                Intrinsics.checkNotNullParameter(localUri, "localUri");
                Intrinsics.checkNotNullParameter(localPath, "localPath");
                interfaceC1094210eTI.LJIILIIL(new C20693015rR(localUri, localPath), getContext());
                return null;
            }
        }
        return null;
    }

    public void saveShareImg(InterfaceC1094210eTI interfaceC1094210eTI, Continuation<Boolean, Void> continuation) {
        if (canNotSave()) {
            DmtToast.makeNeutralToast(this.mContext, R.string.__res_0x7f1172f8, 1).show();
            return;
        }
        String strKey = interfaceC1094210eTI.key();
        if ("save_local".equals(interfaceC1094210eTI.key())) {
            strKey = LiveAudienceAvatarConfig.DEFAULT;
        }
        QrCodeSaveEvent qrCodeSaveEvent = new QrCodeSaveEvent();
        qrCodeSaveEvent.LJIJJ = "webview";
        qrCodeSaveEvent.LJIJJLI = strKey;
        qrCodeSaveEvent.LJIL = "general";
        qrCodeSaveEvent.LJJI = this.mActivityName;
        qrCodeSaveEvent.post();
        Task.callInBackground(new ACallableS429S0100000_42(this, 17)).continueWith(continuation, Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void clickShare(View view, final InterfaceC1094210eTI interfaceC1094210eTI) {
        if (showSingleShare()) {
            if (interfaceC1094210eTI.isInstalled(getContext())) {
                InterfaceC20696715s2 interfaceC20696715s2 = this.mQRChannelShareListener;
                if (interfaceC20696715s2 != null) {
                    interfaceC20696715s2.LIZ();
                }
                final AContinuationS320S0200000_42 aContinuationS320S0200000_42 = new AContinuationS320S0200000_42(this, interfaceC1094210eTI, 4);
                if (Build.VERSION.SDK_INT >= 33 && SearchTarget15CompatExp.LIZ()) {
                    if (!EzPermission.isGranted(this.mContext, "android.permission.READ_MEDIA_IMAGES")) {
                        Activity activity = this.mContext;
                        if (activity instanceof FragmentActivity) {
                            EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, TokenCert.with("bpea-external_storage_qrcode_save_share_img"));
                            ezPermissionRequestBuilderWith.permissions("android.permission.READ_MEDIA_IMAGES");
                            ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.15sa
                                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                                public final void onResult(boolean z, List<String> list, List<String> list2) {
                                    if (z) {
                                        this.c.saveShareImg(interfaceC1094210eTI, aContinuationS320S0200000_42);
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!EzPermission.isGranted(this.mContext, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                    Activity activity2 = this.mContext;
                    if (activity2 instanceof FragmentActivity) {
                        EzPermissionRequestBuilder ezPermissionRequestBuilderWith2 = EzPermission.with(activity2, TokenCert.with("bpea-external_storage_qrcode_save_share_img"));
                        ezPermissionRequestBuilderWith2.permissions("android.permission.WRITE_EXTERNAL_STORAGE");
                        ezPermissionRequestBuilderWith2.request(new PermissionResultListener() { // from class: X.15sb
                            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                            public final void onResult(boolean z, List<String> list, List<String> list2) {
                                if (z) {
                                    this.c.saveShareImg(interfaceC1094210eTI, aContinuationS320S0200000_42);
                                }
                            }
                        });
                        return;
                    }
                }
                saveShareImg(interfaceC1094210eTI, aContinuationS320S0200000_42);
                return;
            }
            DmtToast.makeNeutralToast(getContext(), interfaceC1094210eTI.LJIIIZ(getContext()), 0).show();
            return;
        }
        if (interfaceC1094210eTI.isInstalled(getContext())) {
            InterfaceC20696715s2 interfaceC20696715s22 = this.mQRChannelShareListener;
            if (interfaceC20696715s22 != null) {
                interfaceC20696715s22.LIZ();
            }
            final AContinuationS320S0200000_42 aContinuationS320S0200000_422 = new AContinuationS320S0200000_42(this, interfaceC1094210eTI, 5);
            if (!EzPermission.isGranted(this.mContext, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                Activity activity3 = this.mContext;
                if (activity3 instanceof FragmentActivity) {
                    EzPermissionRequestBuilder ezPermissionRequestBuilderWith3 = EzPermission.with(activity3, TokenCert.with("bpea-external_storage_qrcode_save_share_img"));
                    ezPermissionRequestBuilderWith3.permissions("android.permission.WRITE_EXTERNAL_STORAGE");
                    ezPermissionRequestBuilderWith3.request(new PermissionResultListener() { // from class: X.15sc
                        @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                        public final void onResult(boolean z, List<String> list, List<String> list2) {
                            if (z) {
                                this.c.saveShareImg(interfaceC1094210eTI, aContinuationS320S0200000_422);
                            }
                        }
                    });
                    return;
                }
            }
            saveShareImg(interfaceC1094210eTI, aContinuationS320S0200000_422);
            return;
        }
        DmtToast.makeNeutralToast(getContext(), interfaceC1094210eTI.LJIIIZ(getContext()), 0).show();
    }

    public void layoutView(View view, int i, int i2) {
        view.layout(0, 0, i, i2);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public QRCodeWebViewDialog(Activity activity, int i, String str, String str2, String str3, String str4) {
        super(activity);
        this.imageViewRatio = 1.0f;
        this.u1 = "https://i.loli.net/2020/02/13/pg3vRytz2uGVnhi.png";
        this.u2 = "https://i.loli.net/2020/02/13/qIDiY4O8LMJopeX.png";
        this.mDialogType = i;
        this.mThumbUrl = str2;
        this.mShareType = str4;
        this.mShareDescString = str3;
        this.mQrcodeUrl = str;
        this.mContext = activity;
        if (i == 0) {
            this.mShareType = null;
        }
    }

    public QRCodeWebViewDialog(Activity activity, int i, String str, String str2, String str3, String str4, InterfaceC20696715s2 interfaceC20696715s2) {
        super(activity);
        this.imageViewRatio = 1.0f;
        this.u1 = "https://i.loli.net/2020/02/13/pg3vRytz2uGVnhi.png";
        this.u2 = "https://i.loli.net/2020/02/13/qIDiY4O8LMJopeX.png";
        this.mDialogType = i;
        this.mThumbUrl = str2;
        this.mShareType = str4;
        this.mShareDescString = str3;
        this.mQrcodeUrl = str;
        this.mContext = activity;
        this.mQRChannelShareListener = interfaceC20696715s2;
        if (i == 0) {
            this.mShareType = null;
        }
    }
}
