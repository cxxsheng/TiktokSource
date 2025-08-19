package com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.goodsposter;

import X.C11HE;
import X.C20652515ku;
import android.app.Activity;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.AnchorV3GoodSharePackage;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes38.dex */
public final class GoodQrCodeView {
    public static WeakReference<GoodShareQrTemplateView> LIZ;

    public static void LIZ(SharePackage sharePackage) {
        GoodShareQrTemplateView goodShareQrTemplateView;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        WeakReference<GoodShareQrTemplateView> weakReference = LIZ;
        if (weakReference != null && (goodShareQrTemplateView = weakReference.get()) != null) {
            EventCenter.unregisterJsEventSubscriber("goodsShareQRClose", goodShareQrTemplateView);
            EventCenter.unregisterJsEventSubscriber("goodsShareQRImageLoadFail", goodShareQrTemplateView);
            EventCenter.unregisterJsEventSubscriber("goodsShareQRImageLoadFinish", goodShareQrTemplateView);
            EventCenter.unregisterJsEventSubscriber("goodsShareUpdateQRCode", goodShareQrTemplateView);
            EventCenter.unregisterJsEventSubscriber("goodsShareQRImageDownload", goodShareQrTemplateView);
        }
        WeakReference<GoodShareQrTemplateView> weakReference2 = LIZ;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
    }

    public static ViewGroup LIZIZ(ShareQrcodeConfig config, SharePackage sharePackage) throws JSONException {
        String strLIZIZ;
        String strLIZ;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Activity context = config.getContext();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d074c, new ConstraintLayout(context));
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        GoodShareQrTemplateView goodShareQrTemplateView = (GoodShareQrTemplateView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.j66);
        if (goodShareQrTemplateView != null && (sharePackage instanceof AnchorV3GoodSharePackage)) {
            if (ABManager.getInstance().getIntValue(true, "ec_community_share_panel_config_opt", 31744, 1) == 1) {
                strLIZIZ = sharePackage.getExtras().getString("goods_lynx_qr_url");
            } else {
                strLIZIZ = C20652515ku.LIZIZ();
            }
            if (ABManager.getInstance().getIntValue(true, "ec_community_share_panel_config_opt", 31744, 1) == 1) {
                strLIZ = sharePackage.getExtras().getString("goods_lynx_qr_json_data", "");
            } else {
                strLIZ = C20652515ku.LIZ(context, sharePackage);
            }
            goodShareQrTemplateView.LJJ(sharePackage, new C11HE(strLIZIZ, strLIZ), config);
            goodShareQrTemplateView.setCloseCallBack(new ALambdaS873S0100000_42(config, 139));
            LIZ = new WeakReference<>(goodShareQrTemplateView);
        }
        return viewGroup;
    }

    public static void LIZJ(ShareQrcodeConfig config, SharePackage sharePackage) {
        GoodShareQrTemplateView goodShareQrTemplateView;
        String str;
        Object objCreateFailure;
        UrlModel urlModelLJJLJ;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        WeakReference<GoodShareQrTemplateView> weakReference = LIZ;
        if (weakReference != null && (goodShareQrTemplateView = weakReference.get()) != null) {
            QRCodeInfo qRCodeInfo = config.LJI;
            Object obj = null;
            if (qRCodeInfo != null && (urlModelLJJLJ = qRCodeInfo.LJJLJ()) != null && (urlList = urlModelLJJLJ.getUrlList()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                goodShareQrTemplateView.LJJIFFI(str, "");
            } else {
                Bitmap bitmap = (Bitmap) ((LinkedHashMap) config.getDymModel().LIZ).get(0);
                if (bitmap == null) {
                    return;
                }
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    objCreateFailure = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.anc.sha.goo7.bit12", "bittbas2", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                String str2 = (String) obj;
                if (str2 == null) {
                    str2 = "";
                }
                goodShareQrTemplateView.LJJIFFI("", str2);
            }
            ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(config, 140);
            if (goodShareQrTemplateView.a) {
                aLambdaS873S0100000_42.invoke();
            }
            goodShareQrTemplateView.b = aLambdaS873S0100000_42;
        }
    }
}
