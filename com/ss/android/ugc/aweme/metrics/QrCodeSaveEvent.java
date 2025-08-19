package com.ss.android.ugc.aweme.metrics;

import X.AbstractC20793016Ib;
import X.C8398039t;
import X.InterfaceC1992507kW;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;

/* loaded from: classes38.dex */
public class QrCodeSaveEvent extends AbstractC20793016Ib {
    public String LJIJJ;
    public String LJIJJLI;
    public String LJIL;
    public String LJJ;
    public String LJJI;
    public String LJJIFFI;
    public String LJJII;
    public String LJJIII;
    public final HashMap<String, String> LJJIIJ;
    public String LJJIIJZLJL;

    public QrCodeSaveEvent() {
        super("qr_code_save");
        this.LJJIIJ = new HashMap<>();
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
        String str;
        String str2 = this.LJIJJ;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        LJ("previous_page", str2, c8398039t);
        LJ("platform", this.LJIJJLI, c8398039t);
        LJ("qr_code_type", this.LJIL, c8398039t);
        LJ("enter_method", this.LJJ, c8398039t);
        String str3 = this.LJJIFFI;
        if (str3 != null) {
            LIZLLL("content_type", str3);
        }
        if (TextUtils.isEmpty(this.LJJI)) {
            str = "";
        } else {
            str = this.LJJI;
        }
        LIZLLL("activity_name", str);
        LJ("enter_from", this.LJJII, c8398039t);
        LJ("qr_code_style", this.LJJIII, c8398039t);
        LIZLLL("share_id", this.LJJIIJZLJL);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis() / 1000);
        sb.append("");
        LIZLLL("share_time", StringBuilderCache.release(sb));
        ((HashMap) this.LJIILIIL).putAll(this.LJJIIJ);
    }
}
