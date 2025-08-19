package com.ss.android.ugc.aweme.qrcode.data;

import X.AbstractC20793016Ib;
import X.C8398039t;
import X.InterfaceC1992507kW;
import android.text.TextUtils;

/* loaded from: classes38.dex */
public class QRCodeGenerateEvent extends AbstractC20793016Ib {
    public String LJIJJ;
    public String LJIJJLI;
    public String LJIL;
    public String LJJ;
    public String LJJI;

    public QRCodeGenerateEvent() {
        super("qr_code_generate");
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
        String str = this.LJIJJ;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        LJ("enter_from", str, c8398039t);
        LJ("enter_method", this.LJJ, c8398039t);
        LJ("qr_code_type", this.LJIJJLI, c8398039t);
        if (!TextUtils.isEmpty(this.LJIL)) {
            LIZLLL("qr_code_style", this.LJIL);
        }
        if (!TextUtils.isEmpty(this.LJJI)) {
            LIZLLL("tab_name", this.LJJI);
        }
    }
}
