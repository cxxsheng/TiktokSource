package com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene;

import X.AbstractC21352718aY;
import X.AbstractC21365618cd;
import X.C1554520qRj;
import X.C1555220qSr;
import X.C18Y5;
import X.C18ZZ;
import X.C19818112Zc;
import Y.AObjectS181S0100000_44;
import android.animation.Animator;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewSdkStyleWrapper;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class GoodsDisplayTransitAnime extends AbstractC21352718aY {
    public final TopViewSdkStyleWrapper LIZLLL;
    public final List<Animator> LJ;
    public final List<Animator> LJFF;
    public boolean LJI;
    public final AObjectS181S0100000_44 LJII;

    @Override // X.AbstractC21352718aY
    public final long LIZIZ() {
        return 0L;
    }

    @Override // X.AbstractC21352718aY
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.AbstractC21352718aY
    public final String LJ() {
        return "GoodsDisplayTransitAnime";
    }

    public final void LJIIJ() {
        AbstractC21365618cd abstractC21365618cd;
        Iterator<Animator> it = this.LJ.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
        ((ArrayList) this.LJ).clear();
        SplashAdLogger.TRANSIT.i("GoodsDisplayTransitAnime", "feed release");
        C18ZZ c18zzLIZJ = this.LIZLLL.LIZJ();
        ViewGroup viewGroupLIZIZ = null;
        if (c18zzLIZJ != null) {
            viewGroupLIZIZ = c18zzLIZJ.LIZIZ();
        }
        if ((viewGroupLIZIZ instanceof AbstractC21365618cd) && (abstractC21365618cd = (AbstractC21365618cd) viewGroupLIZIZ) != null) {
            abstractC21365618cd.LJIILL();
        }
    }

    public static void LJIIJJI(Aweme aweme) {
        LJIIL(aweme, "click");
        SplashAdServices.getSplashAdService().LJIIJ(aweme, "draw_ad", "topview_splash_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("refer", "fancy_material")), null);
    }

    public GoodsDisplayTransitAnime(TopViewSdkStyleWrapper wrapper) {
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        this.LIZLLL = wrapper;
        this.LJ = new ArrayList();
        this.LJFF = new ArrayList();
        this.LJII = new AObjectS181S0100000_44(this, 3);
    }

    @Override // X.AbstractC21352718aY
    public final boolean LJFF(C18Y5 styleContext) {
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        if (!this.LIZLLL.LIZLLL()) {
            C18ZZ c18zzLIZJ = this.LIZLLL.LIZJ();
            ViewGroup viewGroupLIZIZ = null;
            if (c18zzLIZJ != null) {
                viewGroupLIZIZ = c18zzLIZJ.LIZIZ();
            }
            if ((viewGroupLIZIZ instanceof AbstractC21365618cd) && viewGroupLIZIZ != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractC21352718aY
    public final void LJII(C18Y5 styleContext) {
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        Iterator<Animator> it = this.LJFF.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
        ((ArrayList) this.LJFF).clear();
        SplashAdLogger.TRANSIT.i("GoodsDisplayTransitAnime", "transit release");
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x01e4 A[PHI: r2
      0x01e4: PHI (r2v4 long) = (r2v3 long), (r2v7 long) binds: [B:85:0x01e0, B:62:0x0117] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC21352718aY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIIZZ(final X.C18Y5 r32) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.GoodsDisplayTransitAnime.LJIIIIZZ(X.18Y5):boolean");
    }

    public final void LJIILIIL(Context context, Aweme aweme) {
        if (aweme != null && context != null) {
            LJIIJ();
            IAdRouterTaskFactoryService iAdRouterTaskFactoryService = C1555220qSr.LIZ;
            C1554520qRj c1554520qRjLJIIIIZZ = iAdRouterTaskFactoryService.LJIIIIZZ(aweme, "draw_ad");
            c1554520qRjLJIIIIZZ.LIZ.LJI = 82;
            iAdRouterTaskFactoryService.LJ(c1554520qRjLJIIIIZZ, context).execute();
        }
    }

    public static void LJIIL(Aweme aweme, String str) {
        String string;
        String string2;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ == null) {
            return;
        }
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        Long creativeId = awemeRawAdLIZIZ.getCreativeId();
        if (creativeId == null || (string = creativeId.toString()) == null) {
            string = "";
        }
        String logExtra = awemeRawAdLIZIZ.getLogExtra();
        Long groupId = awemeRawAdLIZIZ.getGroupId();
        if (groupId == null || (string2 = groupId.toString()) == null) {
            string2 = "";
        }
        C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ("draw_ad", str, string, logExtra, string2, null);
        c19818112ZcLIZ.LIZLLL("fancy_material", "refer");
        c19818112ZcLIZ.LJIIIZ();
    }

    @Override // X.AbstractC21352718aY
    public final void LIZ(C18Y5 styleContext, int i, String str, boolean z) {
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        super.LIZ(styleContext, i, str, false);
        AbstractC21352718aY.LJI(styleContext, false);
    }
}
