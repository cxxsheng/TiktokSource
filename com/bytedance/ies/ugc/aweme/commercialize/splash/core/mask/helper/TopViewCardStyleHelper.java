package com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper;

import X.AbstractC21338218Vt;
import X.AnonymousClass0425;
import X.C14F7;
import X.C18Y5;
import X.C1CIH;
import X.C20070413Yd;
import X.C20071313Ym;
import X.C20263014Af;
import X.C20279914Gs;
import X.C21544219Cz;
import X.C927850a8y;
import X.InterfaceC1659530tB6;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.AwemeSplashMask;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewCardStyleHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class TopViewCardStyleHelper extends AbstractC21338218Vt {
    public final Aweme LIZLLL;
    public final Lazy LJ;
    public IPlayerManager LJFF;
    public Surface LJI;
    public View LJII;
    public AnonymousClass0425 LJIIIIZZ;
    public final TopViewSdkStyleWrapper LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public C20263014Af LJIIL;
    public View LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;

    @Override // X.AbstractC21338218Vt
    public final String LIZJ() {
        return "TopViewCardStyleHelper";
    }

    @Override // X.AbstractC21338218Vt
    public final int LIZLLL() {
        return CommonAdDataBaseUtils.LJIJI(this.LIZLLL);
    }

    @Override // X.AbstractC21338218Vt
    public final void LJFF() {
        View view;
        if (!this.LIZJ && (view = this.LJIILIIL) != null) {
            ((C21544219Cz) this.LJIILJJIL.getValue()).LIZJ(view, false);
        }
    }

    @Override // X.AbstractC21338218Vt
    public final void LJI(C18Y5 styleContext) {
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        C20263014Af c20263014Af = new C20263014Af();
        this.LJIIL = c20263014Af;
        c20263014Af.LJIIIZ(styleContext);
    }

    public TopViewCardStyleHelper(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZLLL = aweme;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(29));
        this.LJIIIZ = new TopViewSdkStyleWrapper(aweme);
        this.LJIIJ = 1;
        this.LJIIJJI = 2;
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(27));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(28));
    }

    @Override // X.AbstractC21338218Vt
    public final void LJ(C18Y5 styleContext) {
        BaseFeedViewHolder baseFeedViewHolder;
        Rect rect;
        View videoView;
        ViewParent parent;
        ViewGroup viewGroup;
        TextureView textureView;
        BaseFeedViewHolder baseFeedViewHolder2;
        final VideoItemParams videoItemParams;
        VideoViewHolder videoViewHolder;
        C927850a8y c927850a8y;
        VideoItemParams videoItemParams2;
        int i;
        int i2;
        int height;
        int width;
        FeedViewPagerContext feedViewPagerContext;
        VerticalViewPager verticalViewPagerLJFF;
        FeedViewPagerContext feedViewPagerContext2;
        VerticalViewPager verticalViewPagerLJFF2;
        View viewFindViewById;
        ViewGroup.LayoutParams layoutParams;
        View viewFindViewById2;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        AwemeSplashMask awemeSplashMask = styleContext.LIZ;
        View viewLIZ = this.LJIIIZ.LIZ(styleContext);
        if (viewLIZ == null) {
            super.LIZIZ(styleContext, 21513);
            return;
        }
        AnonymousClass0425 anonymousClass0425 = null;
        if (viewLIZ.getParent() != null) {
            ViewParent parent2 = viewLIZ.getParent();
            if ((parent2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, viewLIZ);
            }
        }
        awemeSplashMask.addView(viewLIZ, 0);
        if (this.LJIIIZ.LIZLLL()) {
            styleContext.LJFF.LJI = 21501;
        }
        IFeedViewHolder iFeedViewHolder = styleContext.LIZJ;
        if (iFeedViewHolder instanceof VideoViewHolder) {
            baseFeedViewHolder = (BaseFeedViewHolder) iFeedViewHolder;
        } else {
            baseFeedViewHolder = null;
        }
        if (baseFeedViewHolder != null && (videoItemParams2 = baseFeedViewHolder.getVideoItemParams()) != null) {
            FragmentActivity activity = styleContext.LJ.getActivity();
            if (activity != null && (viewFindViewById2 = activity.findViewById(R.id.bottom_space)) != null && (layoutParams2 = viewFindViewById2.getLayoutParams()) != null) {
                i = layoutParams2.height;
            } else {
                i = 0;
            }
            FragmentActivity activity2 = styleContext.LJ.getActivity();
            if (activity2 != null && (viewFindViewById = activity2.findViewById(R.id._00y_res_0x7f0aafb6)) != null && (layoutParams = viewFindViewById.getLayoutParams()) != null) {
                i2 = layoutParams.height;
            } else {
                i2 = 0;
            }
            InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams2.mFeedContext;
            if (interfaceC1659530tB6 != null && (feedViewPagerContext2 = interfaceC1659530tB6.feedViewPagerContext()) != null && (verticalViewPagerLJFF2 = feedViewPagerContext2.LJFF()) != null) {
                height = verticalViewPagerLJFF2.getHeight();
                if (height == 0) {
                    height = verticalViewPagerLJFF2.getMeasuredHeight();
                }
            } else {
                height = -1;
            }
            int i3 = height + i2 + i;
            InterfaceC1659530tB6 interfaceC1659530tB62 = videoItemParams2.mFeedContext;
            if (interfaceC1659530tB62 != null && (feedViewPagerContext = interfaceC1659530tB62.feedViewPagerContext()) != null && (verticalViewPagerLJFF = feedViewPagerContext.LJFF()) != null) {
                width = verticalViewPagerLJFF.getWidth();
                if (width == 0) {
                    width = verticalViewPagerLJFF.getMeasuredWidth();
                }
            } else {
                width = -1;
            }
            rect = new Rect(0, 0, width, i3);
        } else {
            rect = new Rect();
        }
        if (rect.width() > 0 && rect.height() > 0) {
            IFeedViewHolder iFeedViewHolder2 = styleContext.LIZJ;
            if ((iFeedViewHolder2 instanceof VideoViewHolder) && (videoViewHolder = (VideoViewHolder) iFeedViewHolder2) != null && (c927850a8y = videoViewHolder.H3) != null) {
                videoView = c927850a8y.getVideoView();
            } else {
                videoView = null;
            }
            this.LJIILIIL = videoView;
            if (videoView != null) {
                parent = videoView.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                IFeedViewHolder iFeedViewHolder3 = styleContext.LIZJ;
                if ((iFeedViewHolder3 instanceof VideoViewHolder) && (baseFeedViewHolder2 = (BaseFeedViewHolder) iFeedViewHolder3) != null && (videoItemParams = baseFeedViewHolder2.getVideoItemParams()) != null) {
                    textureView = new TextureView(styleContext.LIZ.getContext(), null);
                    textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.14Ae
                        @Override // android.view.TextureView.SurfaceTextureListener
                        public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                            Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
                            return true;
                        }

                        @Override // android.view.TextureView.SurfaceTextureListener
                        public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i4, int i5) {
                            Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
                        }

                        @Override // android.view.TextureView.SurfaceTextureListener
                        public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                            Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
                        }

                        @Override // android.view.TextureView.SurfaceTextureListener
                        public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i4, int i5) {
                            IPlayerManager iPlayerManagerLJIIJ;
                            FeedPlayerContext feedPlayerContext;
                            Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
                            TopViewCardStyleHelper topViewCardStyleHelper = this.a;
                            InterfaceC1659530tB6 interfaceC1659530tB63 = videoItemParams.mFeedContext;
                            if (interfaceC1659530tB63 != null && (feedPlayerContext = interfaceC1659530tB63.feedPlayerContext()) != null) {
                                iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ();
                            } else {
                                iPlayerManagerLJIIJ = null;
                            }
                            topViewCardStyleHelper.LJFF = iPlayerManagerLJIIJ;
                            this.a.LJI = new Surface(surfaceTexture);
                            TopViewCardStyleHelper topViewCardStyleHelper2 = this.a;
                            C20071313Ym c20071313Ym = new C20071313Ym(topViewCardStyleHelper2.LJI, topViewCardStyleHelper2.LJIIJ);
                            IPlayerManager iPlayerManager = topViewCardStyleHelper2.LJFF;
                            if (iPlayerManager != null) {
                                iPlayerManager.execCommand(new C20070413Yd(c20071313Ym));
                            }
                        }
                    });
                    viewGroup.addView(textureView, 0, new FrameLayout.LayoutParams(-1, -1, 17));
                    ((C20279914Gs) this.LJ.getValue()).LJIJJ(styleContext.LIZ.getContext(), styleContext.LIZIZ, textureView, null, rect.height(), rect.width(), videoItemParams.getEventType());
                } else {
                    textureView = null;
                }
                this.LJII = textureView;
                if (textureView != null && !((C1CIH) this.LJIILL.getValue()).LIZ(textureView)) {
                    AnonymousClass0425 anonymousClass0425LIZ = C14F7.LIZ(styleContext, rect.centerX(), rect.centerY());
                    if (anonymousClass0425LIZ != null) {
                        viewGroup.addView(anonymousClass0425LIZ, 1, new ViewGroup.LayoutParams(-1, -1));
                        anonymousClass0425 = anonymousClass0425LIZ;
                    }
                    this.LJIIIIZZ = anonymousClass0425;
                    return;
                }
                return;
            }
            return;
        }
        LIZIZ(styleContext, 21507);
    }

    @Override // X.AbstractC21338218Vt
    public final void LIZIZ(C18Y5 styleContext, int i) {
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        this.LIZJ = true;
        styleContext.LJFF.LJI = 21507;
    }

    @Override // X.AbstractC21338218Vt
    public final void LJII(C18Y5 styleContext, boolean z) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
        C20263014Af c20263014Af = this.LJIIL;
        this.LJIIIZ.LJ(z);
        ((C21544219Cz) this.LJIILJJIL.getValue()).LIZ();
        AnonymousClass0425 anonymousClass0425 = this.LJIIIIZZ;
        if (anonymousClass0425 != null) {
            ViewParent parent = anonymousClass0425.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, anonymousClass0425);
            }
        }
        this.LJIIIIZZ = null;
        View view = this.LJII;
        if (view != null) {
            ViewParent parent2 = view.getParent();
            if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
        }
        this.LJII = null;
        Surface surface = this.LJI;
        if (surface != null) {
            C20071313Ym c20071313Ym = new C20071313Ym(surface, this.LJIIJJI);
            IPlayerManager iPlayerManager = this.LJFF;
            if (iPlayerManager != null) {
                iPlayerManager.execCommand(new C20070413Yd(c20071313Ym));
            }
        }
        this.LJFF = null;
        this.LJI = null;
    }
}
