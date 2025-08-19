package com.ss.android.ugc.aweme.search.visualsearch.ecom.bubble;

import X.C1195280h6J;
import X.C1195300h6L;
import X.C2235411CUm;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;

/* loaded from: classes20.dex */
public final class SearchEcomBubbleHelper {
    public final DmtTabLayout LIZ;
    public boolean LIZLLL;
    public boolean LJ;
    public final C1195300h6L LIZIZ = new C1195300h6L();
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1034));
    public boolean LJFF = true;
    public boolean LJI = true;

    public final TextView LIZ() {
        C2235411CUm c2235411CUm;
        DmtTabLayout.Tab tabAt;
        DmtTabLayout dmtTabLayout = this.LIZ;
        DuxBadgeView duxBadgeView = null;
        if (dmtTabLayout != null && (tabAt = dmtTabLayout.getTabAt(1)) != null) {
            c2235411CUm = tabAt.LJII;
        } else {
            c2235411CUm = null;
        }
        if (C1195280h6J.LIZ() && c2235411CUm != null) {
            c2235411CUm.setClipChildren(false);
            c2235411CUm.setClipToPadding(false);
        }
        if (C1195280h6J.LIZIZ()) {
            if (c2235411CUm != null && (duxBadgeView = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2235411CUm, R.id._0ll_res_0x7f0aad39)) != null) {
                duxBadgeView.setMode(3);
            }
        } else if (c2235411CUm != null) {
            return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2235411CUm, R.id._0lx_res_0x7f0aad45);
        }
        return duxBadgeView;
    }

    public SearchEcomBubbleHelper(DmtTabLayout dmtTabLayout) {
        this.LIZ = dmtTabLayout;
    }
}
