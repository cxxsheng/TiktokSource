package com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper;

import X.AbstractC21338218Vt;
import X.AbstractC21352718aY;
import X.AnonymousClass0427;
import X.C1673740tY1;
import X.C18Y5;
import X.C20263014Af;
import X.C21356218b7;
import X.InterfaceC1659530tB6;
import Y.AObjectS177S0100000_40;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class TopViewFrameStyleFallbackHelper extends AbstractC21338218Vt {
    public final Aweme LIZLLL;
    public final Lazy LJ;
    public ISimPlayer LJFF;
    public View LJI;
    public AnonymousClass0427 LJII;
    public View LJIIIIZZ;
    public final TopViewSdkStyleWrapper LJIIIZ;
    public final float LJIIJ;
    public final float LJIIJJI;
    public final float LJIIL;
    public C1673740tY1 LJIILIIL;
    public AbstractC21352718aY LJIILJJIL;
    public final AObjectS177S0100000_40 LJIILL;

    @Override // X.AbstractC21338218Vt
    public final String LIZJ() {
        return "TopViewFrameStyleHelper";
    }

    @Override // X.AbstractC21338218Vt
    public final int LIZLLL() {
        return CommonAdDataBaseUtils.LJIJI(this.LIZLLL);
    }

    public final int LJIIJ(VideoItemParams videoItemParams) {
        FeedViewPagerContext feedViewPagerContext;
        VerticalViewPager verticalViewPagerLJFF;
        InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
        if (interfaceC1659530tB6 != null && (feedViewPagerContext = interfaceC1659530tB6.feedViewPagerContext()) != null && (verticalViewPagerLJFF = feedViewPagerContext.LJFF()) != null) {
            int height = verticalViewPagerLJFF.getHeight();
            if (height == 0) {
                return verticalViewPagerLJFF.getMeasuredHeight();
            }
            return height;
        }
        return -1;
    }

    public final int LJIIJJI(VideoItemParams videoItemParams) {
        FeedViewPagerContext feedViewPagerContext;
        VerticalViewPager verticalViewPagerLJFF;
        InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
        if (interfaceC1659530tB6 != null && (feedViewPagerContext = interfaceC1659530tB6.feedViewPagerContext()) != null && (verticalViewPagerLJFF = feedViewPagerContext.LJFF()) != null) {
            int width = verticalViewPagerLJFF.getWidth();
            if (width == 0) {
                return verticalViewPagerLJFF.getMeasuredWidth();
            }
            return width;
        }
        return -1;
    }

    public TopViewFrameStyleFallbackHelper(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZLLL = aweme;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(30));
        this.LJIIIZ = new TopViewSdkStyleWrapper(aweme);
        this.LJIIJ = 416.0f;
        this.LJIIJJI = 234.0f;
        this.LJIIL = 32.0f;
        this.LJIILL = new AObjectS177S0100000_40(this, 8);
    }

    @Override // X.AbstractC21338218Vt
    public final void LJI(C18Y5 styleContext) {
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        if (this.LIZJ) {
            C20263014Af c20263014Af = new C20263014Af();
            this.LJIILJJIL = c20263014Af;
            c20263014Af.LJIIIZ(styleContext);
        } else {
            C21356218b7 c21356218b7 = new C21356218b7(this.LJIIIZ, this.LJI, this.LJII);
            this.LJIILJJIL = c21356218b7;
            c21356218b7.LJIIIZ(styleContext);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c8  */
    @Override // X.AbstractC21338218Vt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.C18Y5 r19) {
        /*
            Method dump skipped, instructions count: 961
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewFrameStyleFallbackHelper.LJ(X.18Y5):void");
    }

    @Override // X.AbstractC21338218Vt
    public final void LIZIZ(C18Y5 styleContext, int i) {
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        this.LIZJ = true;
        styleContext.LJFF.LJI = i;
    }

    @Override // X.AbstractC21338218Vt
    public final void LJII(C18Y5 styleContext, boolean z) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        AbstractC21352718aY abstractC21352718aY = this.LJIILJJIL;
        if (abstractC21352718aY != null) {
            abstractC21352718aY.LJII(styleContext);
        }
        this.LJIIIZ.LJ(z);
        ISimPlayer iSimPlayer = this.LJFF;
        if (iSimPlayer != null) {
            iSimPlayer.stop();
            iSimPlayer.release();
        }
        this.LJFF = null;
        View view = this.LJIIIIZZ;
        if (view != null) {
            ViewParent parent = view.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view);
            }
        }
        this.LJIIIIZZ = null;
        AnonymousClass0427 anonymousClass0427 = this.LJII;
        if (anonymousClass0427 != null) {
            ViewParent parent2 = anonymousClass0427.getParent();
            if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, anonymousClass0427);
            }
        }
        this.LJII = null;
        View view2 = this.LJI;
        if (view2 != null) {
            view2.setScaleX(1.0f);
            view2.setScaleY(1.0f);
            view2.setOutlineProvider(null);
            view2.setClipToOutline(false);
        }
    }
}
