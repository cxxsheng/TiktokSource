package com.ss.android.ugc.effectmanager.effect.model;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class EffectQRCode implements Serializable {
    public String qrCodeText;

    public final String getQrCodeText() {
        return this.qrCodeText;
    }

    public EffectQRCode() {
        this("");
    }

    public final void setQrCodeText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.qrCodeText = str;
    }

    public EffectQRCode(String qrCodeText) {
        Intrinsics.checkNotNullParameter(qrCodeText, "qrCodeText");
        this.qrCodeText = qrCodeText;
    }
}
