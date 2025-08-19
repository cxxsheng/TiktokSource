package com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper;

import X.AbstractC21338218Vt;
import X.AbstractC21352718aY;
import X.AnonymousClass0427;
import X.C1673740tY1;
import X.C18Y5;
import X.C20070413Yd;
import X.C20071313Ym;
import X.C20263014Af;
import X.C20279914Gs;
import X.C21356218b7;
import X.InterfaceC1659530tB6;
import Y.AObjectS177S0100000_40;
import android.graphics.Rect;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class TopViewFrameStyleHelper extends AbstractC21338218Vt {
    public final Aweme LIZLLL;
    public final Lazy LJ;
    public IPlayerManager LJFF;
    public Surface LJI;
    public View LJII;
    public View LJIIIIZZ;
    public Rect LJIIIZ;
    public AnonymousClass0427 LJIIJ;
    public final TopViewSdkStyleWrapper LJIIJJI;
    public final float LJIIL;
    public final float LJIILIIL;
    public final float LJIILJJIL;
    public final int LJIILL;
    public final int LJIILLIIL;
    public C1673740tY1 LJIIZILJ;
    public AbstractC21352718aY LJIJ;
    public final AObjectS177S0100000_40 LJIJI;
    public final AObjectS177S0100000_40 LJIJJ;

    @Override // X.AbstractC21338218Vt
    public final String LIZJ() {
        return "TopViewFrameStyleNewHelper";
    }

    @Override // X.AbstractC21338218Vt
    public final int LIZLLL() {
        return CommonAdDataBaseUtils.LJIJI(this.LIZLLL);
    }

    public final void LJIIJJI() {
        ViewGroup viewGroup;
        View view = this.LJII;
        if (view != null) {
            ViewParent parent = view.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
        }
        this.LJII = null;
        Surface surface = this.LJI;
        if (surface != null) {
            C20071313Ym c20071313Ym = new C20071313Ym(surface, this.LJIILLIIL);
            IPlayerManager iPlayerManager = this.LJFF;
            if (iPlayerManager != null) {
                iPlayerManager.execCommand(new C20070413Yd(c20071313Ym));
            }
        }
        this.LJFF = null;
        this.LJI = null;
    }

    public final int LJIIL(VideoItemParams videoItemParams) {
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

    public final int LJIILIIL(VideoItemParams videoItemParams) {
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

    @Override // X.AbstractC21338218Vt
    public final void LJI(C18Y5 styleContext) {
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        if (this.LIZJ) {
            C20263014Af c20263014Af = new C20263014Af();
            this.LJIJ = c20263014Af;
            c20263014Af.LJIIIZ(styleContext);
        } else {
            C21356218b7 c21356218b7 = new C21356218b7(this.LJIIJJI, this.LJII, this.LJIIJ);
            this.LJIJ = c21356218b7;
            c21356218b7.LJIIIZ(styleContext);
        }
    }

    public TopViewFrameStyleHelper(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZLLL = aweme;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(31));
        this.LJIIJJI = new TopViewSdkStyleWrapper(aweme);
        this.LJIIL = 416.0f;
        this.LJIILIIL = 234.0f;
        this.LJIILJJIL = 32.0f;
        this.LJIILL = 1;
        this.LJIILLIIL = 2;
        this.LJIJI = new AObjectS177S0100000_40(this, 10);
        this.LJIJJ = new AObjectS177S0100000_40(this, 9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c2  */
    @Override // X.AbstractC21338218Vt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.C18Y5 r14) {
        /*
            Method dump skipped, instructions count: 784
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewFrameStyleHelper.LJ(X.18Y5):void");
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
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        AbstractC21352718aY abstractC21352718aY = this.LJIJ;
        if (abstractC21352718aY != null) {
            abstractC21352718aY.LJII(styleContext);
        }
        this.LJIIJJI.LJ(z);
        View view = this.LJII;
        if (view != null) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            view.setOutlineProvider(null);
            view.setClipToOutline(false);
        }
        AnonymousClass0427 anonymousClass0427 = this.LJIIJ;
        if (anonymousClass0427 != null) {
            ViewParent parent = anonymousClass0427.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, anonymousClass0427);
            }
        }
        this.LJIIJ = null;
        LJIIJ(styleContext, this.LJIIIZ);
    }

    public final void LJIIJ(C18Y5 c18y5, Rect rect) {
        BaseFeedViewHolder baseFeedViewHolder;
        VideoItemParams videoItemParams;
        View view;
        FrameLayout.LayoutParams layoutParams;
        AwemeSplashInfo splashInfo;
        if (c18y5 == null || rect == null) {
            return;
        }
        IFeedViewHolder iFeedViewHolder = c18y5.LIZJ;
        if (!(iFeedViewHolder instanceof VideoViewHolder) || (baseFeedViewHolder = (BaseFeedViewHolder) iFeedViewHolder) == null || (videoItemParams = baseFeedViewHolder.getVideoItemParams()) == null || (view = this.LJIIIIZZ) == null) {
            return;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LIZLLL);
        if (awemeRawAdLIZIZ != null && (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) != null) {
            splashInfo.setShouldResizeVideoView(true);
        }
        ((C20279914Gs) this.LJ.getValue()).LJIJJ(c18y5.LIZ.getContext(), c18y5.LIZIZ, view, null, rect.height(), rect.width(), videoItemParams.getEventType());
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.topMargin = rect.top;
            layoutParams.gravity = 49;
            view.requestLayout();
        }
    }
}
