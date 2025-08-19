package com.ss.android.ugc.aweme.share.config;

import X.AbstractC20650415kZ;
import X.C20648215kD;
import X.C20650515ka;
import X.C20650815kd;
import X.C20651215kh;
import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Bundle;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ShareQrcodeConfig {
    public final Activity LIZ;
    public final int LIZIZ;
    public final QrCodeMessage LIZJ;
    public final QrShowInfo LIZLLL;
    public final AbstractC20650415kZ LJ;
    public final Map<C20650815kd, Integer> LJFF;
    public QRCodeInfo LJI;
    public final Map<String, Object> LJII;
    public final List<String> LJIIIIZZ;
    public final C20650515ka LJIIIZ;
    public final QrCodeDynamicModel LJIIJ;
    public final int LJIIJJI;
    public final C20648215kD LJIIL;
    public final Bitmap.CompressFormat LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;

    public final Activity getContext() {
        return this.LIZ;
    }

    public final QrCodeDynamicModel getDymModel() {
        return this.LJIIJ;
    }

    public final QrShowInfo getQrShowInfo() {
        return this.LIZLLL;
    }

    public ShareQrcodeConfig(C20651215kh builder) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LJII = new LinkedHashMap();
        this.LJIIIZ = new C20650515ka();
        QrCodeDynamicModel qrCodeDynamicModel = new QrCodeDynamicModel();
        this.LJIIJ = qrCodeDynamicModel;
        C20648215kD c20648215kD = new C20648215kD(-1);
        this.LJIIL = c20648215kD;
        Activity activity = builder.LJFF;
        Map<C20650815kd, Integer> map = null;
        if (activity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            activity = null;
        }
        this.LIZ = activity;
        int i = builder.LIZIZ;
        this.LIZIZ = i;
        QrCodeMessage qrCodeMessage = builder.LIZJ;
        if (qrCodeMessage == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrMassage");
            qrCodeMessage = null;
        }
        this.LIZJ = qrCodeMessage;
        qrCodeMessage.setSchemaType(builder.LIZIZ);
        QrShowInfo qrShowInfo = builder.LIZLLL;
        if (qrShowInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrShowInfo");
            qrShowInfo = null;
        }
        this.LIZLLL = qrShowInfo;
        this.LJ = builder.LIZ;
        Map<C20650815kd, Integer> map2 = builder.LJ;
        if (map2 != null) {
            map = map2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("imageMap");
        }
        this.LJFF = map;
        Integer num = builder.LJI;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 1;
        }
        this.LJIIJJI = iIntValue;
        this.LJIIIIZZ = builder.LJII;
        Bundle bundle = builder.LJIIIIZZ;
        if (bundle != null) {
            qrCodeDynamicModel.LJ = bundle;
        }
        c20648215kD.LIZ = i;
        this.LJIILIIL = builder.LJIIIZ;
        this.LJIILJJIL = builder.LJIIJ;
        this.LJIILL = builder.LJIIJJI;
    }
}
