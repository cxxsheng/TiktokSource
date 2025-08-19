package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.multipoicard;

import X.C08Q5;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.math.BigDecimal;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MultiPoiDetailViewHolder {
    public final View LIZ;
    public final C08Q5 LIZIZ;
    public final SmartImageView LIZJ;
    public final SmartImageView LIZLLL;
    public final DmtTextView LJ;
    public final DmtTextView LJFF;
    public final DmtTextView LJI;
    public final DmtTextView LJII;
    public final DmtTextView LJIIIIZZ;
    public final DmtTextView LJIIIZ;
    public final DmtTextView LJIIJ;
    public final DmtTextView LJIIJJI;
    public final View LJIIL;
    public final View LJIILIIL;
    public final View LJIILJJIL;
    public final DmtTextView LJIILL;
    public final DmtTextView LJIILLIIL;
    public final View LJIIZILJ;
    public final View LJIJ;
    public final DmtTextView LJIJI;
    public final View LJIJJ;
    public final Lazy LJIJJLI;
    public Aweme LJIL;

    public static void LIZIZ(DmtTextView dmtTextView, String str) {
        if (dmtTextView != null) {
            if (str != null && str.length() != 0) {
                dmtTextView.setVisibility(0);
                dmtTextView.setText(str);
            } else {
                dmtTextView.setVisibility(8);
            }
        }
    }

    public static double LIZ(double d, int i) {
        if (i >= 0) {
            return new BigDecimal(String.valueOf(d)).divide(new BigDecimal(String.valueOf(100.0d)), i, 4).doubleValue();
        }
        "The scale must be a positive integer or zero".toString();
        throw new IllegalArgumentException("The scale must be a positive integer or zero");
    }

    public MultiPoiDetailViewHolder(View view, C08Q5 c08q5) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = c08q5;
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(356));
        this.LIZJ = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b3);
        this.LIZLLL = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nh_);
        this.LJ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3f__res_0x7f0abf54);
        this.LJFF = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1u2_res_0x7f0ab511);
        this.LJI = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2mz_res_0x7f0aba16);
        this.LJII = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._11d_res_0x7f0ab610);
        this.LJIIIIZZ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._154_res_0x7f0ab6cb);
        this.LJIIJ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1yr_res_0x7f0ab5a6);
        this.LJIIJJI = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._15v_res_0x7f0ab6c2);
        this.LJIILL = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._23__res_0x7f0abcce);
        this.LJIILLIIL = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._23__res_0x7f0abccf);
        this.LJIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._23__res_0x7f0abcd0);
        this.LJIIZILJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t9j);
        this.LJIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t9k);
        this.LJIJI = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._15r_res_0x7f0ab6be);
        this.LJIILIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ir3);
        this.LJIILJJIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xki);
        this.LJIIIZ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._239_res_0x7f0abccd);
        this.LJIJJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pfu);
    }
}
