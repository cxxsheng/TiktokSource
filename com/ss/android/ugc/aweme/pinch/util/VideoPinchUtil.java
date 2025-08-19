package com.ss.android.ugc.aweme.pinch.util;

import X.C1020003s3;
import X.C1028470clG;
import X.C1655760t51;
import X.C1658270t94;
import X.C1658310t98;
import X.C1658820t9x;
import X.C1659430tAw;
import X.C1670730tTA;
import X.C1674120tYd;
import X.C21629519e6;
import X.C2355051H0q;
import X.InterfaceC1657760t8F;
import X.InterfaceC1658360t9D;
import X.InterfaceC1658860tA1;
import X.InterfaceC1659530tB6;
import X.InterfaceC1665970tLU;
import X.InterfaceC1670710tT8;
import X.InterfaceC1670780tTF;
import Y.AObjectS162S0100000_24;
import Y.AObjectS170S0100000_33;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble.AssembleScaleView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.api.FeedC2RecommendService;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pinch.ui.ImageCanvasView;
import com.ss.android.ugc.aweme.pinch.ui.VideoPinchView;
import com.ss.android.ugc.aweme.player.base.IFeedPlayerAbility;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.Arrays;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class VideoPinchUtil implements InterfaceC1670710tT8, InterfaceC1657760t8F<C1658310t98>, InterfaceC1658860tA1, InterfaceC1665970tLU {
    public boolean A;
    public final Lazy B;
    public int C;
    public final int D;
    public final int E;
    public boolean a;
    public View b;
    public C1658270t94 c;
    public Aweme d;
    public VideoPinchView e;
    public IPinchViewModel f;
    public InterfaceC1658360t9D g;
    public boolean h;
    public long i;
    public String j;
    public final C1670730tTA k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Bitmap f11583m;
    public Bitmap n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public final AObjectS170S0100000_33 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS170S0100000_33 f11584t;
    public final AObjectS170S0100000_33 u;
    public float v;
    public final AObjectS170S0100000_33 w;
    public final AObjectS162S0100000_24 x;
    public float y;
    public float z;

    @Override // X.InterfaceC1665970tLU
    public final void LJIIL(float f, float f2, float f3, float f4) {
    }

    @Override // X.InterfaceC1665970tLU
    public final void LJIILJJIL(MotionEvent motionEvent, float f, float f2) {
    }

    public final void LJJIJL() {
        View viewLJIJJ = LJIJJ();
        if (viewLJIJJ != null || (viewLJIJJ = this.b) != null) {
            viewLJIJJ.performHapticFeedback(0, 1);
        }
    }

    public final View LJIJJ() {
        Function0<? extends View> function0;
        C1658270t94 c1658270t94 = this.c;
        if (c1658270t94 != null && (function0 = c1658270t94.LJIIIIZZ) != null) {
            return function0.invoke();
        }
        return null;
    }

    @Override // X.InterfaceC1670710tT8
    public final void LIZIZ() {
        IPinchViewModel iPinchViewModel;
        int iHashCode;
        if ((LJIJJ() instanceof InterfaceC1670780tTF) && C1655760t51.LIZIZ.LIZIZ(this.d) && (iPinchViewModel = this.f) != null) {
            View viewLJIJJ = LJIJJ();
            if (viewLJIJJ != null) {
                iHashCode = viewLJIJJ.hashCode();
            } else {
                iHashCode = 0;
            }
            iPinchViewModel.tF0(TuplesKt.to(Integer.valueOf(iHashCode), 0));
        }
    }

    @Override // X.InterfaceC1665970tLU
    public final void LJIILLIIL() {
        int iHashCode;
        LJJIJL();
        IPinchViewModel iPinchViewModel = this.f;
        if (iPinchViewModel != null) {
            View viewLJIJJ = LJIJJ();
            if (viewLJIJJ != null) {
                iHashCode = viewLJIJJ.hashCode();
            } else {
                iHashCode = 0;
            }
            iPinchViewModel.tF0(TuplesKt.to(Integer.valueOf(iHashCode), 4));
        }
    }

    @Deprecated(message = "播控标准化重构后，不要直接访问BaseFeedPlayerView，推荐通过videoItemParams#feedPlayerAbility操作播放器")
    public final C1674120tYd LJIJ() {
        BaseFeedPlayerView baseFeedPlayerView;
        BaseFeedPlayerView baseFeedPlayerView2;
        IFeedViewHolder iFeedViewHolderLIZJ;
        VideoItemParams videoItemParams;
        C1658270t94 c1658270t94 = this.c;
        if (c1658270t94 != null) {
            baseFeedPlayerView = c1658270t94.LJIILIIL;
        } else {
            baseFeedPlayerView = null;
        }
        if (baseFeedPlayerView instanceof C1674120tYd) {
            return (C1674120tYd) baseFeedPlayerView;
        }
        if (baseFeedPlayerView != null && (iFeedViewHolderLIZJ = baseFeedPlayerView.LIZJ()) != null && (videoItemParams = iFeedViewHolderLIZJ.getVideoItemParams()) != null) {
            baseFeedPlayerView2 = videoItemParams.mBaseFeedPlayerView;
        } else {
            baseFeedPlayerView2 = null;
        }
        if (!(baseFeedPlayerView2 instanceof C1674120tYd)) {
            return null;
        }
        return (C1674120tYd) baseFeedPlayerView2;
    }

    public VideoPinchUtil() {
        C1670730tTA c1670730tTA;
        if (IPadCommonServiceDelegate.INSTANCE.LJII()) {
            c1670730tTA = new C1659430tAw(this);
        } else {
            c1670730tTA = new C1670730tTA(this);
        }
        this.k = c1670730tTA;
        this.s = new AObjectS170S0100000_33(this, 364);
        this.f11584t = new AObjectS170S0100000_33(this, 366);
        this.u = new AObjectS170S0100000_33(this, 367);
        this.v = 1.0f;
        this.w = new AObjectS170S0100000_33(this, 365);
        this.x = new AObjectS162S0100000_24(this, 124);
        this.y = 1.0f;
        this.z = 1.0f;
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 668));
        this.D = 1;
        this.E = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIJI() {
        /*
            r5 = this;
            com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService r2 = com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService.INSTANCE
            X.0t94 r0 = r5.c
            r4 = 0
            if (r0 == 0) goto L59
            kotlin.jvm.functions.Function0<java.lang.Integer> r0 = r0.LJJIJIIJI
            if (r0 == 0) goto L59
            java.lang.Object r1 = r0.invoke()
            java.lang.Integer r1 = (java.lang.Integer) r1
        L11:
            X.0t94 r0 = r5.c
            if (r0 == 0) goto L57
            java.lang.String r0 = r0.LJ
        L17:
            boolean r0 = r2.LJIILIIL(r1, r0)
            r3 = 1
            if (r0 == 0) goto L49
            X.0t94 r0 = r5.c
            if (r0 == 0) goto L47
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LJII
        L24:
            boolean r0 = r2.LIZ(r0)
            if (r0 == 0) goto L49
            com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService r2 = com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService.INSTANCE
            X.0t94 r0 = r5.c
            if (r0 == 0) goto L45
            java.lang.String r1 = r0.LJ
        L32:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.d
            boolean r0 = r2.isFeedMixAggregatedEnabled(r1, r0)
            if (r0 != 0) goto L49
            com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r0 = r5.f
            if (r0 == 0) goto L49
            boolean r0 = r0.GJ0()
            if (r0 != r3) goto L49
        L44:
            return r3
        L45:
            r1 = r4
            goto L32
        L47:
            r0 = r4
            goto L24
        L49:
            X.0t94 r0 = r5.c
            if (r0 == 0) goto L4f
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r0.LJII
        L4f:
            boolean r0 = X.C21629519e6.LJJIFFI(r4)
            if (r0 != 0) goto L44
            r3 = 0
            return r3
        L57:
            r0 = r4
            goto L17
        L59:
            r1 = r4
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.util.VideoPinchUtil.LJIJI():boolean");
    }

    public final void LJJI() {
        String str;
        Comment comment;
        Comment comment2;
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        float f = this.k.LJIJ;
        if (f <= 1.0f) {
            str = "shrink";
        } else {
            str = "enlarge";
        }
        String str2 = null;
        if (f < 1.0f && this.l) {
            Aweme aweme = this.d;
            if (aweme != null) {
                comment2 = aweme.commentFeedOuterComment;
            } else {
                comment2 = null;
            }
            commentServiceLLLL.LJLILLLLZI(comment2, "pinch_comment");
        }
        CommentService commentServiceLLLL2 = CommentServiceImpl.LLLL();
        Aweme aweme2 = this.d;
        if (aweme2 != null) {
            comment = aweme2.commentFeedOuterComment;
        } else {
            comment = null;
        }
        C1658270t94 c1658270t94 = this.c;
        if (c1658270t94 != null) {
            str2 = c1658270t94.LJJIJL;
        }
        commentServiceLLLL2.LJZ(comment, aweme2, str, str2);
    }

    @Override // X.InterfaceC1670710tT8
    public final void LIZJ() {
        int iHashCode;
        View viewLJIJJ = LJIJJ();
        C1655760t51 c1655760t51 = C1655760t51.LIZIZ;
        if (c1655760t51.LIZIZ(this.d) && (viewLJIJJ instanceof InterfaceC1670780tTF)) {
            this.v = viewLJIJJ.getScaleX();
            IPinchViewModel iPinchViewModel = this.f;
            int iHashCode2 = 0;
            if (iPinchViewModel != null) {
                View viewLJIJJ2 = LJIJJ();
                if (viewLJIJJ2 != null) {
                    iHashCode = viewLJIJJ2.hashCode();
                } else {
                    iHashCode = 0;
                }
                iPinchViewModel.tF0(TuplesKt.to(Integer.valueOf(iHashCode), 2));
            }
            if (this.v > 8.0f) {
                View viewLJIJJ3 = LJIJJ();
                if (c1655760t51.LIZIZ(this.d) && (viewLJIJJ3 instanceof InterfaceC1670780tTF)) {
                    LJJIJL();
                    C1670730tTA c1670730tTA = this.k;
                    c1670730tTA.LJIJI = 8.0f;
                    c1670730tTA.LJIJ = 8.0f;
                    View view = c1670730tTA.LIZJ;
                    if (view != null) {
                        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat("scaleX", 8.0f), PropertyValuesHolder.ofFloat("scaleY", 8.0f));
                        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
                        objectAnimatorOfPropertyValuesHolder.setDuration(100L);
                        objectAnimatorOfPropertyValuesHolder.start();
                    }
                    View view2 = c1670730tTA.LIZLLL;
                    if (view2 != null) {
                        ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(view2, PropertyValuesHolder.ofFloat("scaleX", 8.0f), PropertyValuesHolder.ofFloat("scaleY", 8.0f));
                        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder2, "ofPropertyValuesHolder(...)");
                        objectAnimatorOfPropertyValuesHolder2.setDuration(100L);
                        objectAnimatorOfPropertyValuesHolder2.start();
                    }
                    IPinchViewModel iPinchViewModel2 = this.f;
                    if (iPinchViewModel2 != null) {
                        View viewLJIJJ4 = LJIJJ();
                        if (viewLJIJJ4 != null) {
                            iHashCode2 = viewLJIJJ4.hashCode();
                        }
                        iPinchViewModel2.tF0(TuplesKt.to(Integer.valueOf(iHashCode2), 4));
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1670710tT8
    public final void LJ() {
        boolean z;
        IPinchViewModel iPinchViewModel;
        Integer numValueOf;
        IPinchViewModel iPinchViewModel2;
        C1658270t94 c1658270t94;
        int iHashCode = 0;
        if (!C21629519e6.LJJLIIIJLLLLLLLZ(this.d) && (this.k.LJIJ > 1.0f || !FeedC2RecommendService.INSTANCE.pinchToC2FeedEnable())) {
            z = true;
        } else {
            z = false;
        }
        if (!this.q && !this.l && !this.o && (c1658270t94 = this.c) != null && Intrinsics.areEqual(c1658270t94.LJIJJ, Boolean.TRUE) && z) {
            LJJIJL();
            this.q = true;
        }
        float f = this.k.LJIJ;
        if (f > 1.0f) {
            this.C |= this.D;
        } else if (f < 1.0f) {
            this.C |= this.E;
        }
        int i = this.C;
        if ((this.D & i) != 0 && (i & this.E) != 0 && (iPinchViewModel2 = this.f) != null) {
            iPinchViewModel2.t20(true);
        }
        IPinchViewModel iPinchViewModel3 = this.f;
        if (iPinchViewModel3 != null) {
            View viewLJIJJ = LJIJJ();
            if (viewLJIJJ != null) {
                numValueOf = Integer.valueOf(viewLJIJJ.hashCode());
            } else {
                numValueOf = null;
            }
            iPinchViewModel3.EX0(this.k.LJIJ, numValueOf);
        }
        if ((LJIJJ() instanceof InterfaceC1670780tTF) && C1655760t51.LIZIZ.LIZIZ(this.d) && (iPinchViewModel = this.f) != null) {
            View viewLJIJJ2 = LJIJJ();
            if (viewLJIJJ2 != null) {
                iHashCode = viewLJIJJ2.hashCode();
            }
            iPinchViewModel.tF0(TuplesKt.to(Integer.valueOf(iHashCode), 1));
        }
    }

    @Override // X.InterfaceC1665970tLU
    public final void LJIIJ() {
        int iHashCode;
        Integer numValueOf;
        ViewParent parent;
        Aweme aweme;
        Aweme aweme2;
        Integer numValueOf2;
        IPinchViewModel iPinchViewModel = this.f;
        Aweme aweme3 = null;
        if (iPinchViewModel != null) {
            View viewLJIJJ = LJIJJ();
            if (viewLJIJJ != null) {
                numValueOf2 = Integer.valueOf(viewLJIJJ.hashCode());
            } else {
                numValueOf2 = null;
            }
            iPinchViewModel.r00(numValueOf2);
        }
        InterfaceC1658360t9D interfaceC1658360t9D = this.g;
        if (interfaceC1658360t9D != null) {
            interfaceC1658360t9D.uX0();
        }
        C1658270t94 c1658270t94 = this.c;
        if (c1658270t94 != null && c1658270t94.LJJIJIL && (((aweme = this.d) != null && aweme.getAwemeType() == 133) || ((aweme2 = this.d) != null && aweme2.getAwemeType() == 136))) {
            LJJI();
        }
        View viewLJIJJ2 = LJIJJ();
        if (viewLJIJJ2 != null && (parent = viewLJIJJ2.getParent()) != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        IPinchViewModel iPinchViewModel2 = this.f;
        if (iPinchViewModel2 != null) {
            iPinchViewModel2.hW(true);
        }
        this.a = false;
        IPinchViewModel iPinchViewModel3 = this.f;
        if (iPinchViewModel3 != null) {
            View viewLJIJJ3 = LJIJJ();
            if (viewLJIJJ3 != null) {
                numValueOf = Integer.valueOf(viewLJIJJ3.hashCode());
            } else {
                numValueOf = null;
            }
            iPinchViewModel3.Vy(0.0f, numValueOf, false);
        }
        C1658270t94 c1658270t942 = this.c;
        if (c1658270t942 != null) {
            aweme3 = c1658270t942.LJII;
        }
        if (C21629519e6.LJJLI(aweme3)) {
            FamiliarFeedService.INSTANCE.getFamiliarStoryService().LIZLLL(false);
        }
        LJJIJIIJI(this.b, true);
        LJJIII(false);
        IPinchViewModel iPinchViewModel4 = this.f;
        if (iPinchViewModel4 != null) {
            View viewLJIJJ4 = LJIJJ();
            if (viewLJIJJ4 != null) {
                iHashCode = viewLJIJJ4.hashCode();
            } else {
                iHashCode = 0;
            }
            iPinchViewModel4.tF0(TuplesKt.to(Integer.valueOf(iHashCode), 3));
        }
        if (!this.A) {
            LJJIFFI(false);
        }
    }

    @Override // X.InterfaceC1665970tLU
    public final void onTap() {
        boolean zEg1;
        Aweme aweme;
        C1658270t94 c1658270t94;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTap called:isPinching:");
        sb.append(this.a);
        LJJIIJ(StringBuilderCache.release(sb));
        IPinchViewModel iPinchViewModel = this.f;
        int iHashCode = 0;
        if (iPinchViewModel != null) {
            zEg1 = iPinchViewModel.Eg1();
        } else {
            zEg1 = false;
        }
        this.A = zEg1;
        C1658270t94 c1658270t942 = this.c;
        if (c1658270t942 != null) {
            aweme = c1658270t942.LJII;
        } else {
            aweme = null;
        }
        if (C21629519e6.LJJIFFI(aweme) && (c1658270t94 = this.c) != null && c1658270t94.LJJIJIL) {
            IPinchViewModel iPinchViewModel2 = this.f;
            if (iPinchViewModel2 != null) {
                View viewLJIJJ = LJIJJ();
                if (viewLJIJJ != null) {
                    iHashCode = viewLJIJJ.hashCode();
                }
                iPinchViewModel2.tF0(TuplesKt.to(Integer.valueOf(iHashCode), 5));
                return;
            }
            return;
        }
        View viewLJIJJ2 = LJIJJ();
        if ((viewLJIJJ2 instanceof AssembleScaleView) && ((AssembleScaleView) viewLJIJJ2).LJIILIIL()) {
            LJJIIZ(true);
            LJJIII(true);
            IPinchViewModel iPinchViewModel3 = this.f;
            if (iPinchViewModel3 != null) {
                View viewLJIJJ3 = LJIJJ();
                if (viewLJIJJ3 != null) {
                    iHashCode = viewLJIJJ3.hashCode();
                }
                iPinchViewModel3.tF0(TuplesKt.to(Integer.valueOf(iHashCode), 5));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0141  */
    @Override // X.InterfaceC1670710tT8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ() {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.util.VideoPinchUtil.LIZ():boolean");
    }

    @Override // X.InterfaceC1670710tT8
    public final void LJIIIZ() {
        Context context;
        String aid;
        String aid2;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedDataContext iFeedDataContextFeedDataContext;
        Aweme currentItem;
        IPinchViewModel iPinchViewModel;
        Aweme aweme;
        Aweme aweme2;
        IPinchViewModel iPinchViewModel2;
        Integer numValueOf;
        String aid3;
        String aid4;
        IPinchViewModel iPinchViewModel3;
        IPinchViewModel iPinchViewModel4;
        IPinchViewModel iPinchViewModel5;
        IPinchViewModel iPinchViewModel6;
        InterfaceC1659530tB6 interfaceC1659530tB62;
        IFeedDataContext iFeedDataContextFeedDataContext2;
        Aweme currentItem2;
        this.r = false;
        C1655760t51 c1655760t51 = C1655760t51.LIZIZ;
        Context context2 = null;
        Aweme aweme3 = null;
        if (c1655760t51.LIZIZ(this.d) && (this.b instanceof InterfaceC1670780tTF)) {
            Aweme aweme4 = this.d;
            if (aweme4 != null) {
                aid3 = aweme4.getAid();
            } else {
                aid3 = null;
            }
            C1658270t94 c1658270t94 = this.c;
            if (c1658270t94 != null && (interfaceC1659530tB62 = c1658270t94.LJIIZILJ) != null && (iFeedDataContextFeedDataContext2 = interfaceC1659530tB62.feedDataContext()) != null && (currentItem2 = iFeedDataContextFeedDataContext2.getCurrentItem()) != null) {
                aid4 = currentItem2.getAid();
            } else {
                aid4 = null;
            }
            if (Intrinsics.areEqual(aid3, aid4) && (iPinchViewModel3 = this.f) != null && iPinchViewModel3.uC()) {
                if (this.k.LJIJ > 1.0f && (iPinchViewModel6 = this.f) != null && !iPinchViewModel6.Sf0()) {
                    IPinchViewModel iPinchViewModel7 = this.f;
                    if (iPinchViewModel7 != null) {
                        iPinchViewModel7.vq(TuplesKt.to(Boolean.TRUE, "pinch_zoom_in"));
                    }
                } else if (this.k.LJIJ <= 1.0f && (iPinchViewModel4 = this.f) != null && iPinchViewModel4.Sf0() && (iPinchViewModel5 = this.f) != null) {
                    iPinchViewModel5.vq(TuplesKt.to(Boolean.FALSE, "back_zoom_in"));
                }
            }
        }
        IPinchViewModel iPinchViewModel8 = this.f;
        if (iPinchViewModel8 != null) {
            View viewLJIJJ = LJIJJ();
            if (viewLJIJJ != null) {
                numValueOf = Integer.valueOf(viewLJIJJ.hashCode());
            } else {
                numValueOf = null;
            }
            iPinchViewModel8.Vy(0.0f, numValueOf, false);
        }
        IPinchViewModel iPinchViewModel9 = this.f;
        if (iPinchViewModel9 != null) {
            iPinchViewModel9.iw0();
        }
        View view = this.b;
        if (view != null && (context = view.getContext()) != null) {
            View view2 = this.b;
            if ((view2 instanceof ViewGroup) && view2 != null) {
                view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.transparent));
            }
            C1658270t94 c1658270t942 = this.c;
            if (c1658270t942 == null || !Intrinsics.areEqual(c1658270t942.LJJ, Boolean.FALSE)) {
                if (c1655760t51.LIZJ()) {
                    if (!c1655760t51.LIZ(this.d) || (iPinchViewModel = this.f) == null || !iPinchViewModel.Sf0()) {
                        Aweme aweme5 = this.d;
                        if (aweme5 != null) {
                            aid = aweme5.getAid();
                        } else {
                            aid = null;
                        }
                        C1658270t94 c1658270t943 = this.c;
                        if (c1658270t943 != null && (interfaceC1659530tB6 = c1658270t943.LJIIZILJ) != null && (iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext()) != null && (currentItem = iFeedDataContextFeedDataContext.getCurrentItem()) != null) {
                            aid2 = currentItem.getAid();
                        } else {
                            aid2 = null;
                        }
                        if (Intrinsics.areEqual(aid, aid2)) {
                            LJJIJ(this.b, true);
                        }
                    }
                } else {
                    LJJIJ(this.b, true);
                }
            }
            C1658270t94 c1658270t944 = this.c;
            if (c1658270t944 != null) {
                aweme = c1658270t944.LJII;
            } else {
                aweme = null;
            }
            if (C21629519e6.LJJLI(aweme)) {
                FamiliarFeedService.INSTANCE.getFamiliarStoryService().LIZLLL(false);
            }
            C1658270t94 c1658270t945 = this.c;
            if (c1658270t945 != null) {
                aweme2 = c1658270t945.LJII;
            } else {
                aweme2 = null;
            }
            if (!C21629519e6.LJJIFFI(aweme2)) {
                C1658270t94 c1658270t946 = this.c;
                if (c1658270t946 != null) {
                    aweme3 = c1658270t946.LJII;
                }
                if (C21629519e6.LJJJIL(aweme3)) {
                    IPinchViewModel iPinchViewModel10 = this.f;
                    if (((iPinchViewModel10 != null && iPinchViewModel10.Eg1()) || this.o) && (iPinchViewModel2 = this.f) != null) {
                        iPinchViewModel2.QM(true);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPinchAnimationEnd mPinchView:");
        sb.append(this.b);
        sb.append(" mPinchView?.context:");
        View view3 = this.b;
        if (view3 != null) {
            context2 = view3.getContext();
        }
        sb.append(context2);
        StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1658860tA1
    public final void LJIILL(boolean z) {
        this.o = z;
    }

    public static boolean LJJ(View view) {
        if (!(view instanceof TextureView) && !(view instanceof SurfaceView)) {
            return false;
        }
        return true;
    }

    public final void LJJIJIIJIL(View view) {
        BaseFeedPlayerView baseFeedPlayerView;
        IFeedViewHolder iFeedViewHolderLIZJ;
        this.b = view;
        C1670730tTA c1670730tTA = this.k;
        C1658270t94 c1658270t94 = this.c;
        if (c1658270t94 != null && (baseFeedPlayerView = c1658270t94.LJIILIIL) != null && (iFeedViewHolderLIZJ = baseFeedPlayerView.LIZJ()) != null) {
            iFeedViewHolderLIZJ.getVideoItemParams();
        }
        c1670730tTA.getClass();
        this.k.LJIIIZ(view);
    }

    public final ViewGroup LJIJJLI(Context context) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Activity activity;
        Window window;
        C1658270t94 c1658270t94 = this.c;
        if (c1658270t94 != null && c1658270t94.LJIIIZ != null) {
            if (c1658270t94 == null) {
                return null;
            }
            return c1658270t94.LJIIIZ;
        }
        if ((context instanceof FragmentActivity) && (activity = (Activity) context) != null && (window = activity.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        if (!(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
    }

    public final Surface LJIL(View view) {
        IFeedPlayerAbility iFeedPlayerAbility;
        if (view instanceof KeepSurfaceTextureView) {
            return ((KeepSurfaceTextureView) view).getSurface();
        }
        if (view instanceof SurfaceView) {
            return ((SurfaceView) view).getHolder().getSurface();
        }
        if (!AggregatedPlayerRefactorExperiment.LJFF()) {
            C1674120tYd c1674120tYdLJIJ = LJIJ();
            if (c1674120tYdLJIJ == null) {
                return null;
            }
            return c1674120tYdLJIJ.getSurface();
        }
        C1658270t94 c1658270t94 = this.c;
        if (c1658270t94 == null || (iFeedPlayerAbility = c1658270t94.LJIILJJIL) == null) {
            return null;
        }
        return iFeedPlayerAbility.getSurface();
    }

    public final void LJJIIZ(boolean z) {
        AssembleScaleView assembleScaleView;
        if (!LJIJI()) {
            return;
        }
        View viewLJIJJ = LJIJJ();
        LJJIJIIJI(viewLJIJJ, true);
        Integer numValueOf = null;
        if ((viewLJIJJ instanceof AssembleScaleView) && (assembleScaleView = (AssembleScaleView) viewLJIJJ) != null) {
            assembleScaleView.LJIIL(z);
        }
        this.a = false;
        IPinchViewModel iPinchViewModel = this.f;
        if (iPinchViewModel != null) {
            if (viewLJIJJ != null) {
                numValueOf = Integer.valueOf(viewLJIJJ.hashCode());
            }
            iPinchViewModel.Vy(0.0f, numValueOf, false);
        }
    }

    @Override // X.InterfaceC1665970tLU
    public final void LJFF(C2355051H0q c2355051H0q) {
        int iHashCode;
        int iHashCode2;
        View viewLJIJJ = LJIJJ();
        if (viewLJIJJ instanceof AssembleScaleView) {
            this.z = ((AssembleScaleView) viewLJIJJ).getScale();
        }
        IPinchViewModel iPinchViewModel = this.f;
        if (iPinchViewModel != null) {
            View viewLJIJJ2 = LJIJJ();
            if (viewLJIJJ2 != null) {
                iHashCode2 = viewLJIJJ2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            iPinchViewModel.tF0(TuplesKt.to(Integer.valueOf(iHashCode2), 2));
        }
        IPinchViewModel iPinchViewModel2 = this.f;
        if (iPinchViewModel2 != null) {
            View viewLJIJJ3 = LJIJJ();
            if (viewLJIJJ3 != null) {
                iHashCode = viewLJIJJ3.hashCode();
            } else {
                iHashCode = 0;
            }
            iPinchViewModel2.EX0(this.z, Integer.valueOf(iHashCode));
        }
        if (this.z > 1.0f) {
            LJJIFFI(false);
        }
    }

    @Override // X.InterfaceC1665970tLU
    public final void LJI(C2355051H0q c2355051H0q) {
        boolean zEg1;
        Aweme aweme;
        int iHashCode;
        IPinchViewModel iPinchViewModel = this.f;
        if (iPinchViewModel != null) {
            zEg1 = iPinchViewModel.Eg1();
        } else {
            zEg1 = false;
        }
        this.A = zEg1;
        View viewLJIJJ = LJIJJ();
        if (viewLJIJJ instanceof AssembleScaleView) {
            String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(((AssembleScaleView) viewLJIJJ).getScale())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            this.y = Float.parseFloat(str);
        }
        LJIIJJI(0.0f);
        IPinchViewModel iPinchViewModel2 = this.f;
        if (iPinchViewModel2 != null) {
            View viewLJIJJ2 = LJIJJ();
            if (viewLJIJJ2 != null) {
                iHashCode = viewLJIJJ2.hashCode();
            } else {
                iHashCode = 0;
            }
            iPinchViewModel2.tF0(TuplesKt.to(Integer.valueOf(iHashCode), 0));
        }
        C1658270t94 c1658270t94 = this.c;
        if (c1658270t94 != null) {
            aweme = c1658270t94.LJII;
        } else {
            aweme = null;
        }
        if (!C21629519e6.LJJIFFI(aweme)) {
            PhotosScaleService.INSTANCE.LJIILJJIL().LIZJ();
        }
    }

    public final void LJJIII(boolean z) {
        if (C21629519e6.LJJIFFI(this.d)) {
            if (!this.A) {
                return;
            }
            IPinchViewModel iPinchViewModel = this.f;
            if (iPinchViewModel != null) {
                iPinchViewModel.nE(Boolean.TRUE);
            }
            if (!z) {
                LJJIFFI(true);
                return;
            }
            return;
        }
        if (this.y == 1.0f && this.z < 1.0f) {
            IPinchViewModel iPinchViewModel2 = this.f;
            if (iPinchViewModel2 != null) {
                iPinchViewModel2.nE(Boolean.TRUE);
            }
            IPinchViewModel iPinchViewModel3 = this.f;
            if (iPinchViewModel3 != null) {
                iPinchViewModel3.QM(false);
            }
            if (!z) {
                LJJIFFI(true);
            }
        }
    }

    public final void LJJIIJ(String str) {
        Integer numValueOf;
        String aid;
        boolean z;
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Aweme aweme = this.d;
        Boolean boolValueOf = null;
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf = null;
        }
        linkedHashMap.put("aweme_type", numValueOf);
        Aweme aweme2 = this.d;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        linkedHashMap.put("aid", aid);
        linkedHashMap.put("message", str);
        boolean z2 = true;
        if (LJIJJ() == null) {
            z = true;
        } else {
            z = false;
        }
        linkedHashMap.put("originView", Boolean.valueOf(z));
        if (this.b != null) {
            z2 = false;
        }
        linkedHashMap.put("pinchView", Boolean.valueOf(z2));
        linkedHashMap.put("isEndAnimating", Boolean.valueOf(this.r));
        IPinchViewModel iPinchViewModel = this.f;
        if (iPinchViewModel != null) {
            boolValueOf = Boolean.valueOf(iPinchViewModel.Eg1());
        }
        linkedHashMap.put("in_stable", boolValueOf);
        C1658270t94 c1658270t94 = this.c;
        if (c1658270t94 == null || (str2 = c1658270t94.LJ) == null) {
            str2 = "";
        }
        linkedHashMap.put("enter_from", str2);
        PhotosScaleService.INSTANCE.LIZLLL(linkedHashMap);
    }

    public final void LJJIJIL(ImageCanvasView imageCanvasView) {
        Object parent;
        View view;
        int width;
        Object parent2;
        int height;
        int iMin;
        int iMin2;
        FragmentActivity fragmentActivity;
        View view2;
        this.b = imageCanvasView;
        Float fValueOf = null;
        if (LJIJJ() instanceof ImageView) {
            View viewLJIJJ = LJIJJ();
            if (viewLJIJJ != null) {
                parent = viewLJIJJ.getParent();
            } else {
                parent = null;
            }
            if (parent instanceof ViewGroup) {
                view = (View) parent;
            } else {
                view = null;
            }
            int iMin3 = 0;
            if (view != null) {
                width = view.getWidth();
            } else {
                width = 0;
            }
            View viewLJIJJ2 = LJIJJ();
            if (viewLJIJJ2 != null) {
                parent2 = viewLJIJJ2.getParent();
            } else {
                parent2 = null;
            }
            if ((parent2 instanceof ViewGroup) && (view2 = (View) parent2) != null) {
                height = view2.getHeight();
            } else {
                height = 0;
            }
            View viewLJIJJ3 = LJIJJ();
            if (viewLJIJJ3 != null) {
                iMin = viewLJIJJ3.getWidth();
            } else {
                iMin = 0;
            }
            View viewLJIJJ4 = LJIJJ();
            if (viewLJIJJ4 != null) {
                iMin3 = viewLJIJJ4.getHeight();
            }
            if (width > 0) {
                iMin = Math.min(iMin, width);
            }
            if (!this.o && height > 0) {
                iMin2 = Math.min(iMin3, height);
            } else {
                iMin2 = iMin3;
            }
            C1658270t94 c1658270t94 = this.c;
            if (c1658270t94 != null && (fragmentActivity = c1658270t94.LIZ) != null && C1020003s3.LIZ(c1658270t94.LJIIL, "graphic_detail")) {
                PhotosService photosService = PhotosService.LIZIZ;
                fValueOf = Float.valueOf(photosService.LJ(fragmentActivity, this.d, LJIJJ(), this.o));
                if (!this.o) {
                    iMin3 = Math.min((int) photosService.LJJJJLI(fragmentActivity, this.d), iMin2);
                }
                C1670730tTA c1670730tTA = this.k;
                if (c1670730tTA instanceof C1659430tAw) {
                    Intrinsics.checkNotNull(c1670730tTA, "null cannot be cast to non-null type com.ss.android.ugc.aweme.pinch.util.PadPinchScalePresenter");
                    ((C1659430tAw) c1670730tTA).LJJIJ = true;
                }
                iMin2 = iMin3;
            }
            this.k.LJIIJ(imageCanvasView, Integer.valueOf(iMin), Integer.valueOf(iMin2), fValueOf);
            return;
        }
        this.k.LJIIJ(imageCanvasView, null, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0079  */
    @Override // X.InterfaceC1670710tT8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(float r15) {
        /*
            Method dump skipped, instructions count: 904
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.util.VideoPinchUtil.LJIIJJI(float):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0288  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(X.C1658270t94 r8) {
        /*
            Method dump skipped, instructions count: 715
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.util.VideoPinchUtil.LJIIZILJ(X.0t94):void");
    }

    public final void LJJIFFI(boolean z) {
        Function0<Integer> function0;
        String str;
        String str2;
        long millis;
        String aid;
        int followStatus;
        int iIntValue;
        int iIntValue2;
        int awemeType;
        String str3;
        String string;
        String string2;
        String str4;
        int length;
        String desc;
        Function0<Integer> function02;
        Integer numInvoke;
        List<ImageUrlStruct> list;
        Integer num;
        Integer num2;
        User author;
        User author2;
        String uid;
        C1658270t94 c1658270t94 = this.c;
        if (c1658270t94 != null && (function0 = c1658270t94.LJJIJIIJI) != null && function0.invoke().intValue() == 0) {
            View viewLJIJJ = LJIJJ();
            if (viewLJIJJ instanceof AssembleScaleView) {
                float scale = ((AssembleScaleView) viewLJIJJ).getScale();
                if (!this.A && !this.o) {
                    str = "constant";
                } else if (z) {
                    str = "clean_mode";
                } else {
                    str = "fix_mode";
                }
                Aweme aweme = this.d;
                C1658270t94 c1658270t942 = this.c;
                String str5 = "";
                if (c1658270t942 == null || (str2 = c1658270t942.LJ) == null) {
                    str2 = "";
                }
                C1670730tTA c1670730tTA = this.k;
                boolean z2 = c1670730tTA.LJIIZILJ;
                float f = c1670730tTA.LJIJJLI;
                if (Intrinsics.areEqual("pinch", "pinch")) {
                    millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - C1658820t9x.LIZ);
                } else {
                    millis = 0;
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                if (aweme == null || (aid = aweme.getAid()) == null) {
                    aid = "";
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                if (aweme != null && (author2 = aweme.getAuthor()) != null && (uid = author2.getUid()) != null) {
                    str5 = uid;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", str5);
                eventMapBuilderNewBuilder.appendParam("enter_method", "pinch");
                if (aweme != null && (author = aweme.getAuthor()) != null) {
                    followStatus = author.getFollowStatus();
                } else {
                    followStatus = -2;
                }
                eventMapBuilderNewBuilder.appendParam("relation_tag", followStatus);
                eventMapBuilderNewBuilder.appendParam("duration", millis);
                eventMapBuilderNewBuilder.appendParam("has_zoom_out", z2 ? 1 : 0);
                if (aweme != null && (num2 = aweme.isMultiContent) != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = 0;
                }
                eventMapBuilderNewBuilder.appendParam("is_multi_content", iIntValue);
                if (aweme != null && (num = aweme.categoryDa) != null) {
                    iIntValue2 = num.intValue();
                } else {
                    iIntValue2 = 0;
                }
                eventMapBuilderNewBuilder.appendParam("category_da", iIntValue2);
                if (aweme != null) {
                    awemeType = aweme.getAwemeType();
                } else {
                    awemeType = 0;
                }
                eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
                eventMapBuilderNewBuilder.appendParam("max_scale", Float.valueOf(scale));
                eventMapBuilderNewBuilder.appendParam("min_scale", Float.valueOf(f));
                eventMapBuilderNewBuilder.appendParam("content_type", C1658820t9x.LIZIZ(aweme, c1658270t942));
                String str6 = null;
                if (c1658270t942 != null) {
                    str3 = c1658270t942.LJIIL;
                } else {
                    str3 = null;
                }
                eventMapBuilderNewBuilder.appendParamIfNotNull("from_page", str3);
                if (aweme != null && (list = aweme.images) != null) {
                    string = Integer.valueOf(list.size()).toString();
                } else {
                    string = null;
                }
                eventMapBuilderNewBuilder.appendParamIfNotNull("pic_cnt", string);
                if (c1658270t942 != null && (function02 = c1658270t942.LJJII) != null && (numInvoke = function02.invoke()) != null) {
                    string2 = numInvoke.toString();
                } else {
                    string2 = null;
                }
                eventMapBuilderNewBuilder.appendParamIfNotNull("pic_location", string2);
                if (c1658270t942 != null) {
                    str4 = c1658270t942.LJIIL;
                } else {
                    str4 = null;
                }
                boolean zLIZ = C1020003s3.LIZ(str4, "graphic_detail");
                if (c1658270t942 != null) {
                    str6 = c1658270t942.LJIIL;
                }
                boolean zLIZ2 = C1020003s3.LIZ(str6, "graphic_minidetail");
                if (!C1020003s3.LIZIZ(str)) {
                    eventMapBuilderNewBuilder.appendParam("zoom_type", str);
                }
                if (C21629519e6.LJJJIL(aweme) && (c1658270t942 == null || !c1658270t942.LJJIIJ)) {
                    eventMapBuilderNewBuilder.appendParam("is_full_page", 0);
                    if (aweme != null && (desc = aweme.getDesc()) != null) {
                        length = desc.length();
                    } else {
                        length = 0;
                    }
                    eventMapBuilderNewBuilder.appendParam("text_length", String.valueOf(length));
                }
                if (zLIZ) {
                    eventMapBuilderNewBuilder.appendParam("previous_page", "graphic_detail");
                } else if (zLIZ2) {
                    eventMapBuilderNewBuilder.appendParam("previous_page", "graphic_minidetail");
                } else {
                    eventMapBuilderNewBuilder.appendParam("previous_page", "feed");
                }
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                C1028470clG.LIZ(eventMapBuilderNewBuilder, aweme, "pinch_zoom", str2, true);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("pinch_zoom", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pinch.statistic.PinchStatistic", "com.ss.android.ugc.aweme.pinch.statistic.PinchStatistic", "mobFixPinchZoom", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Lcom/ss/android/ugc/aweme/pinch/model/VideoPinchParams;ZFFLjava/lang/String;Ljava/lang/String;)V", "0");
                if (System.nanoTime() < C1658820t9x.LIZ) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(C1658820t9x.LIZJ);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pinch duration error: now: ");
                    sb.append(Calendar.getInstance().getTime());
                    sb.append(", old: ");
                    sb.append(calendar.getTime());
                    sb.append(' ');
                    EnsureManager.ensureNotReachHere(Log.getStackTraceString(new Throwable(StringBuilderCache.release(sb))));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x01a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJZLJL(java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.util.VideoPinchUtil.LJJIIJZLJL(java.lang.String):void");
    }

    public static void LJJIJ(View view, boolean z) {
        ViewParent parent;
        do {
            if (view != null) {
                parent = view.getParent();
            } else {
                parent = null;
            }
            if (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                view = viewGroup;
                if (viewGroup != null) {
                    viewGroup.setClipChildren(z);
                    viewGroup.setClipToPadding(z);
                    view = viewGroup;
                }
            } else {
                view = null;
            }
            if (view instanceof LoadMoreFrameLayout) {
                return;
            }
        } while (view != null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5 */
    public static void LJJIJIIJI(View view, boolean z) {
        ViewParent parent;
        if (view == 0) {
            return;
        }
        while (true) {
            if (view != 0) {
                parent = view.getParent();
            } else {
                parent = null;
            }
            if (!(parent instanceof ViewPager) && view != 0 && view.getParent() != null) {
                ViewParent parent2 = view.getParent();
                if (parent2 instanceof ViewGroup) {
                    view = (ViewGroup) parent2;
                    if (view != 0) {
                        view.setClipChildren(z);
                        view.setClipToPadding(z);
                    }
                } else {
                    view = 0;
                }
            } else {
                return;
            }
        }
    }

    @Override // X.InterfaceC1665970tLU
    public final void LJII(float f, MotionEvent motionEvent) {
        Aweme aweme;
        C1658270t94 c1658270t94;
        IPinchViewModel iPinchViewModel;
        View viewLJIJJ = LJIJJ();
        if (viewLJIJJ instanceof AssembleScaleView) {
            C1658270t94 c1658270t942 = this.c;
            if (c1658270t942 != null) {
                aweme = c1658270t942.LJII;
            } else {
                aweme = null;
            }
            if (C21629519e6.LJJIFFI(aweme) && (c1658270t94 = this.c) != null && c1658270t94.LJJIJIL) {
                if (motionEvent != null && (iPinchViewModel = this.f) != null) {
                    iPinchViewModel.cx(motionEvent);
                    return;
                }
                return;
            }
            if (((AssembleScaleView) viewLJIJJ).LJIILIIL()) {
                onTap();
            }
        }
    }

    public final void LJJII(String str, String str2) {
        String str3;
        String aid;
        int followStatus;
        float fLJII;
        Aweme aweme;
        FeedPlayerContext feedPlayerContext;
        Aweme aweme2;
        User author;
        Aweme aweme3;
        User author2;
        String uid;
        Aweme aweme4;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C1658270t94 c1658270t94 = this.c;
        String str4 = "";
        if (c1658270t94 == null || (str3 = c1658270t94.LJ) == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        C1658270t94 c1658270t942 = this.c;
        if (c1658270t942 == null || (aweme4 = c1658270t942.LJII) == null || (aid = aweme4.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        C1658270t94 c1658270t943 = this.c;
        if (c1658270t943 != null && (aweme3 = c1658270t943.LJII) != null && (author2 = aweme3.getAuthor()) != null && (uid = author2.getUid()) != null) {
            str4 = uid;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str4);
        C1658270t94 c1658270t944 = this.c;
        if (c1658270t944 != null && (aweme2 = c1658270t944.LJII) != null && (author = aweme2.getAuthor()) != null) {
            followStatus = author.getFollowStatus();
        } else {
            followStatus = -2;
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", followStatus);
        if (str2 != null) {
            eventMapBuilderNewBuilder.appendParam("duration", TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.i));
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        eventMapBuilderNewBuilder.appendParam("exit_method", str2);
        C1658270t94 c1658270t945 = this.c;
        if (c1658270t945 != null && (feedPlayerContext = c1658270t945.LJIILLIIL) != null) {
            fLJII = feedPlayerContext.LJII();
        } else {
            fLJII = 1.0f;
        }
        eventMapBuilderNewBuilder.appendParam("to_status", Float.valueOf(fLJII));
        eventMapBuilderNewBuilder.appendParam("zoom_size", Float.valueOf(this.v));
        C1658270t94 c1658270t946 = this.c;
        if (c1658270t946 != null) {
            aweme = c1658270t946.LJII;
        } else {
            aweme = null;
        }
        eventMapBuilderNewBuilder.appendParam("content_type", C1658820t9x.LIZIZ(aweme, c1658270t946));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pure_clear_screen_mode", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pinch.util.VideoPinchUtil", "com.ss.android.ugc.aweme.pinch.util.VideoPinchUtil", "mobPureClearScreenMode", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final void LJJIIZI(ImageCanvasView imageCanvasView, View rootView) {
        Object parent;
        Object parent2;
        int width;
        Object parent3;
        int height;
        int width2;
        View view;
        View view2;
        View view3;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.td5);
        int[] iArr = new int[2];
        View viewLJIJJ = LJIJJ();
        FrameLayout.LayoutParams layoutParams = null;
        if (viewLJIJJ != null) {
            parent = viewLJIJJ.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof ViewGroup) && (view3 = (View) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view3, iArr);
        }
        int height2 = 0;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setX(iArr[0]);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setY(iArr[1]);
        ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        View viewLJIJJ2 = LJIJJ();
        if (viewLJIJJ2 != null) {
            parent2 = viewLJIJJ2.getParent();
        } else {
            parent2 = null;
        }
        if ((parent2 instanceof ViewGroup) && (view2 = (View) parent2) != null) {
            width = view2.getWidth();
        } else {
            width = 0;
        }
        layoutParams2.width = width;
        View viewLJIJJ3 = LJIJJ();
        if (viewLJIJJ3 != null) {
            parent3 = viewLJIJJ3.getParent();
        } else {
            parent3 = null;
        }
        if ((parent3 instanceof ViewGroup) && (view = (View) parent3) != null) {
            height = view.getHeight();
        } else {
            height = 0;
        }
        layoutParams2.height = height;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
        ViewGroup.LayoutParams layoutParams3 = imageCanvasView.getLayoutParams();
        if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams3) != null) {
            View viewLJIJJ4 = LJIJJ();
            if (viewLJIJJ4 != null) {
                width2 = viewLJIJJ4.getWidth();
            } else {
                width2 = 0;
            }
            layoutParams.width = width2;
            View viewLJIJJ5 = LJIJJ();
            if (viewLJIJJ5 != null) {
                height2 = viewLJIJJ5.getHeight();
            }
            layoutParams.height = height2;
            layoutParams.gravity = 17;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageCanvasView, layoutParams);
    }

    @Override // X.InterfaceC1665970tLU
    public final void LIZLLL(float f, float f2, float f3) {
        int iHashCode;
        IPinchViewModel iPinchViewModel = this.f;
        if (iPinchViewModel != null) {
            View viewLJIJJ = LJIJJ();
            if (viewLJIJJ != null) {
                iHashCode = viewLJIJJ.hashCode();
            } else {
                iHashCode = 0;
            }
            iPinchViewModel.tF0(TuplesKt.to(Integer.valueOf(iHashCode), 1));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x011a, code lost:
    
        if (r3.intValue() == r1) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0067  */
    @Override // X.InterfaceC1670710tT8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILIIL(android.view.MotionEvent r14, android.view.MotionEvent r15, float r16) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.util.VideoPinchUtil.LJIILIIL(android.view.MotionEvent, android.view.MotionEvent, float):boolean");
    }

    @Override // X.InterfaceC1665970tLU
    public final void LJIIIIZZ(float f, float f2, float f3, float f4, float f5) {
        int iHashCode;
        IPinchViewModel iPinchViewModel = this.f;
        if (iPinchViewModel != null) {
            View viewLJIJJ = LJIJJ();
            if (viewLJIJJ != null) {
                iHashCode = viewLJIJJ.hashCode();
            } else {
                iHashCode = 0;
            }
            iPinchViewModel.tF0(TuplesKt.to(Integer.valueOf(iHashCode), 1));
        }
    }
}
