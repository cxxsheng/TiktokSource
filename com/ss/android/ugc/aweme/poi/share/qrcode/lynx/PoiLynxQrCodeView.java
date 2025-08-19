package com.ss.android.ugc.aweme.poi.share.qrcode.lynx;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.lynx.tasm.utils.BitmapUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiLynxQrCodeView {
    public static WeakReference<ShareTemplateView> LIZ;

    public static void LIZ(ShareQrcodeConfig config, SharePackage sharePackage) {
        ShareTemplateView shareTemplateView;
        String str;
        UrlModel urlModelLJJLJ;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        WeakReference<ShareTemplateView> weakReference = LIZ;
        if (weakReference != null && (shareTemplateView = weakReference.get()) != null) {
            QRCodeInfo qRCodeInfo = config.LJI;
            if (qRCodeInfo != null && (urlModelLJJLJ = qRCodeInfo.LJJLJ()) != null && (urlList = urlModelLJJLJ.getUrlList()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                shareTemplateView.LJJI(str, "");
            } else {
                Bitmap bitmap = (Bitmap) ((LinkedHashMap) config.getDymModel().LIZ).get(0);
                if (bitmap == null) {
                    return;
                } else {
                    shareTemplateView.LJJI("", BitmapUtils.bitmapToBase64(bitmap, Bitmap.CompressFormat.PNG, 100, 0));
                }
            }
            ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(config, 487);
            if (shareTemplateView.b) {
                aLambdaS873S0100000_42.invoke();
            }
            shareTemplateView.a = aLambdaS873S0100000_42;
        }
    }
}
