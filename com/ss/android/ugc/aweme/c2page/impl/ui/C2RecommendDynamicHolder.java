package com.ss.android.ugc.aweme.c2page.impl.ui;

import X.C1030450coS;
import X.C1B93;
import X.C1B9A;
import X.C1BBS;
import X.C1BCK;
import X.C1BFO;
import X.C2204401B9f;
import X.C2204931BBg;
import X.InterfaceC2205021BBp;
import X.InterpolatorC836940Wld;
import Y.AObjectS182S0100000_46;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2page.common.mob.dispatcher.C2MobEventName;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2RecommendDynamicHolder extends C2204401B9f implements C1B93 {
    public static final InterpolatorC836940Wld P = new InterpolatorC836940Wld(0.46f, 0.0f, 0.18f, 1.0f);
    public static final Set<Long> Q = new LinkedHashSet();
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public long F;
    public final FrameLayout G;
    public final View H;
    public final View I;

    /* renamed from: J, reason: collision with root package name */
    public final View f8821J;
    public final View K;
    public final LottieAnimationView L;
    public final View M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final AObjectS182S0100000_46 f8822O;
    public String y;
    public Aweme z;

    @Override // X.C1B93
    public final float LJLLLL() {
        return 1.0f;
    }

    @Override // X.C1B93
    public final float LJZ() {
        return 0.0f;
    }

    @Override // X.C1B93
    public final float LJZI() {
        return 0.0f;
    }

    @Override // X.C1B93
    public final float LJZL() {
        return 1.0f;
    }

    @Override // X.C1B93
    public final void LLLIZZ(int i) {
    }

    @Override // X.C1B93
    public final boolean LLLLLZ() {
        return false;
    }

    @Override // X.C1B93
    public final String LJJIJIIJI() {
        return this.y;
    }

    @Override // X.C1B93
    public final View LJIJJLI() {
        View view = this.f8821J;
        if (view == null) {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            return itemView;
        }
        return view;
    }

    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendHolder, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder
    public final void i2() {
        super.i2();
        m2().d.removeObserver(this.f8822O);
    }

    public final C1BFO w2() {
        return (C1BFO) this.N.getValue();
    }

    @Override // X.C1B93
    public final boolean LJJIII() {
        Room roomLIZ;
        if (this.C || this.D) {
            return false;
        }
        Aweme aweme = this.z;
        if (aweme != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null && roomLIZ.isFinish()) {
            return false;
        }
        return true;
    }

    public final void play() {
        ILivePlayerClient playerClient;
        IRoomEventHub eventHub;
        C1BFO c1bfoW2;
        ILivePlayerClient playerClient2;
        LifecycleOwner lifecycleOwner;
        this.F = -1L;
        if (!Intrinsics.areEqual(m2().d.getValue(), Boolean.TRUE)) {
            this.E = true;
            return;
        }
        C1BFO c1bfoW22 = w2();
        if (c1bfoW22 != null) {
            c1bfoW22.LIZIZ(true);
        }
        C1BFO c1bfoW23 = w2();
        if (c1bfoW23 != null) {
            c1bfoW23.LIZLLL();
        }
        C1BFO c1bfoW24 = w2();
        if (c1bfoW24 != null && (playerClient = c1bfoW24.getPlayerClient()) != null && (eventHub = playerClient.getEventHub()) != null && (c1bfoW2 = w2()) != null && (playerClient2 = c1bfoW2.getPlayerClient()) != null && (lifecycleOwner = playerClient2.getLifecycleOwner()) != null) {
            eventHub.getPlayerMediaError().observe(lifecycleOwner, new C1030450coS(new ALambdaS930S0100000_46(this, 124)));
            eventHub.getPlaying().observe(lifecycleOwner, new C1030450coS(new ALambdaS930S0100000_46(this, 125)));
        }
    }

    @Override // X.C1B93
    public final void LJJZZI(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        if (this.A) {
            this.A = false;
            C1BFO c1bfoW2 = w2();
            if (c1bfoW2 != null) {
                c1bfoW2.LIZ(false);
            }
            x2(false, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendHolder
    public final void o2(boolean z) {
        OScrollStateHelper oScrollStateHelper;
        OScrollStateHelper oScrollStateHelper2;
        super.o2(z);
        this.D = z;
        if (z) {
            if (this.A) {
                C1BFO c1bfoW2 = w2();
                if (c1bfoW2 != null) {
                    c1bfoW2.LIZ(false);
                }
                x2(false, false);
                C2Feed c2FeedLIZIZ = this.i.LIZIZ();
                if (c2FeedLIZIZ != null && (oScrollStateHelper2 = c2FeedLIZIZ.o) != null) {
                    oScrollStateHelper2.LJ(CardContextState.TriggerReason.DATA_CHANGE);
                    return;
                }
                return;
            }
            return;
        }
        C2Feed c2FeedLIZIZ2 = this.i.LIZIZ();
        if (c2FeedLIZIZ2 == null || (oScrollStateHelper = c2FeedLIZIZ2.o) == null) {
            return;
        }
        oScrollStateHelper.LJ(CardContextState.TriggerReason.DATA_CHANGE);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d0  */
    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p2(com.ss.android.ugc.aweme.feed.model.Aweme r22) {
        /*
            r21 = this;
            r4 = r22
            r2 = r21
            super.p2(r4)
            if (r4 != 0) goto La
            return
        La:
            r2.z = r4
            java.lang.String r0 = r4.getAid()
            if (r0 != 0) goto L14
            java.lang.String r0 = r2.y
        L14:
            r2.y = r0
            com.bytedance.android.livesdkapi.depend.model.live.Room r16 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(r4)
            X.1BFO r15 = r2.w2()
            if (r15 == 0) goto L84
            X.0ZQs r5 = new X.0ZQs
            X.0ZP5 r0 = X.C0ZP4.LIZ
            java.lang.String r0 = "c2_recommend_feed"
            X.0ZP5 r6 = X.C0ZP6.LIZ(r0)
            if (r16 == 0) goto L32
            java.lang.String r7 = r16.getIdStr()
            if (r7 != 0) goto L34
        L32:
            java.lang.String r7 = ""
        L34:
            r8 = 0
            r9 = 0
            r14 = 2044(0x7fc, float:2.864E-42)
            r10 = r9
            r11 = r9
            r12 = r8
            r13 = r9
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14)
            com.ss.android.ugc.aweme.base.model.UrlModel r3 = new com.ss.android.ugc.aweme.base.model.UrlModel
            r3.<init>()
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(r4)
            if (r0 == 0) goto L50
            com.bytedance.android.live.base.model.ImageModel r1 = r0.getCover()
            if (r1 != 0) goto L62
        L50:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(r4)
            if (r0 == 0) goto L6c
            com.bytedance.android.live.base.model.user.User r0 = r0.getOwner()
            if (r0 == 0) goto L6c
            com.bytedance.android.live.base.model.ImageModel r1 = r0.getAvatarLarge()
            if (r1 == 0) goto L6c
        L62:
            java.lang.String r0 = r1.mUri
            r3.setUri(r0)
            java.util.List<java.lang.String> r0 = r1.mUrls
            r3.setUrlList(r0)
        L6c:
            X.0ZT9 r1 = new X.0ZT9
            r1.<init>(r3)
            r0 = 144(0x90, float:2.02E-43)
            kotlin.jvm.internal.AFLambdaS344S0000000_46 r0 = kotlin.jvm.internal.AFLambdaS344S0000000_46.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS344S0000000_46 r0 = (kotlin.jvm.internal.AFLambdaS344S0000000_46) r0
            r20 = 1
            r17 = r5
            r18 = r1
            r19 = r0
            r15.LIZJ(r16, r17, r18, r19, r20)
        L84:
            X.0MEN r0 = r2.m2()
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<java.lang.Boolean> r1 = r0.d
            Y.AObjectS182S0100000_46 r0 = r2.f8822O
            r1.observe(r2, r0)
            java.util.Set<java.lang.Long> r3 = com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendDynamicHolder.Q
            if (r16 == 0) goto Ld4
            long r0 = r16.getId()
        L97:
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            boolean r1 = r3.contains(r0)
            r3 = 0
            if (r16 == 0) goto Ld2
            boolean r0 = r16.isFinish()
        La6:
            r0 = r0 | r1
            r2.C = r0
            com.ss.android.ugc.aweme.c2page.impl.viewmodel.DislikeVM r0 = r2.k2()
            if (r0 == 0) goto Ld0
            java.util.HashMap<java.lang.String, com.ss.android.ugc.aweme.c2page.common.model.FeedDislikeParam> r0 = r0.c
            if (r0 == 0) goto Ld0
            java.util.Set r1 = r0.keySet()
            if (r1 == 0) goto Ld0
            java.lang.String r0 = r4.getAid()
            if (r0 != 0) goto Lc1
            java.lang.String r0 = "undefine"
        Lc1:
            boolean r1 = r1.contains(r0)
            r0 = 1
            if (r1 != r0) goto Ld0
        Lc8:
            r2.D = r0
            boolean r0 = r2.C
            r2.z2(r3, r0, r3)
            return
        Ld0:
            r0 = 0
            goto Lc8
        Ld2:
            r0 = 0
            goto La6
        Ld4:
            r0 = -1
            goto L97
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendDynamicHolder.p2(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // X.C1B93
    public final void LLZZLLIL(CardContextState contextState, C1B9A actionCallback) {
        OScrollStateHelper oScrollStateHelper;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        if (this.A) {
            return;
        }
        this.A = true;
        if (LJJIII()) {
            play();
            return;
        }
        C2Feed c2FeedLIZIZ = this.i.LIZIZ();
        if (c2FeedLIZIZ == null || (oScrollStateHelper = c2FeedLIZIZ.o) == null) {
            return;
        }
        oScrollStateHelper.LJ(CardContextState.TriggerReason.DATA_CHANGE);
    }

    public final void x2(boolean z, boolean z2) {
        z2(z, z2, true);
        if (this.B == z && this.C == z2) {
            return;
        }
        this.C = z2;
        this.B = z;
        if (z) {
            this.F = System.currentTimeMillis();
            return;
        }
        if (this.F < 0) {
            this.F = System.currentTimeMillis();
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.F;
        if (jCurrentTimeMillis < 300) {
            this.F = -1L;
            return;
        }
        Aweme aweme = getAweme();
        if (aweme != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", this.i.getEventType());
            eventMapBuilderNewBuilder.appendParam("enter_method", "double_cover");
            eventMapBuilderNewBuilder.appendParam("action_type", "click");
            eventMapBuilderNewBuilder.appendParam("request_id", aweme.getRequestId());
            eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
            eventMapBuilderNewBuilder.appendParam("client_rank", x() + 1);
            eventMapBuilderNewBuilder.appendParam("entrance_video_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("is_live_end", Boolean.valueOf(z2));
            C1BBS.LIZIZ(eventMapBuilderNewBuilder, this.i);
            C1BCK.LIZJ(eventMapBuilderNewBuilder, this);
            eventMapBuilderNewBuilder.appendParam(this.i.LIZ().LIZ(C2MobEventName.LIVE_SDK_LIVE_WINDOW_DURATION_V2, null));
            Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
            if (roomLIZ != null) {
                eventMapBuilderNewBuilder.appendParam("room_id", roomLIZ.getRoomId());
                eventMapBuilderNewBuilder.appendParam("anchor_id", roomLIZ.getAnchorId());
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_window_duration_v2", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.mob.C2RecommendMobExtKt", "com.ss.android.ugc.aweme.c2page.impl.mob.C2RecommendMobExtKt", "c2MobLiveWindowDuration", "(Lcom/ss/android/ugc/aweme/c2page/common/context/IC2AwemeVHContext;JZ)V", ProfileManager.VERSION);
        }
        this.F = -1L;
    }

    public final void z2(boolean z, boolean z2, boolean z3) {
        View view;
        final View view2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        View view3;
        View view4;
        LottieAnimationView lottieAnimationView;
        if (z) {
            view = this.L;
        } else if (z2) {
            view = this.M;
        } else {
            view = this.K;
        }
        View view5 = this.K;
        if (view5 != null && ViewExtensionsKt.isVisibile(view5)) {
            view2 = this.K;
        } else {
            LottieAnimationView lottieAnimationView2 = this.L;
            if (lottieAnimationView2 != null && ViewExtensionsKt.isVisibile(lottieAnimationView2)) {
                view2 = this.L;
            } else {
                view2 = this.M;
            }
        }
        if (Intrinsics.areEqual(view, view2)) {
            if (view != null) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate3 = view.animate();
                if (viewPropertyAnimatorAnimate3 != null) {
                    viewPropertyAnimatorAnimate3.cancel();
                }
                view.setAlpha(1.0f);
                view.setVisibility(0);
            }
            if (!Intrinsics.areEqual(this.L, view) && (lottieAnimationView = this.L) != null) {
                lottieAnimationView.setVisibility(8);
            }
            if (!Intrinsics.areEqual(this.M, view) && (view4 = this.M) != null) {
                view4.setVisibility(8);
            }
            if (!Intrinsics.areEqual(this.K, view) && (view3 = this.K) != null) {
                view3.setVisibility(8);
                return;
            }
            return;
        }
        if (z3) {
            if (view != null) {
                view.setAlpha(0.0f);
                view.setVisibility(0);
            }
            if (view2 != null && (viewPropertyAnimatorAnimate2 = view2.animate()) != null) {
                viewPropertyAnimatorAnimate2.alpha(0.0f);
                viewPropertyAnimatorAnimate2.setDuration(340L);
                viewPropertyAnimatorAnimate2.setInterpolator(P);
                viewPropertyAnimatorAnimate2.withEndAction(new Runnable() { // from class: X.0lBd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        view2.setVisibility(8);
                    }
                });
                viewPropertyAnimatorAnimate2.start();
            }
            if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null) {
                viewPropertyAnimatorAnimate.alpha(1.0f);
                viewPropertyAnimatorAnimate.setDuration(340L);
                viewPropertyAnimatorAnimate.setInterpolator(P);
                viewPropertyAnimatorAnimate.start();
                return;
            }
            return;
        }
        if (view2 != null) {
            view2.setVisibility(8);
        }
        if (view == null) {
            return;
        }
        view.setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2RecommendDynamicHolder(View itemView, IC2DisplayListener mDisplayListener, C2204931BBg c2CardConfiguration, InterfaceC2205021BBp c2Context) {
        super(itemView, mDisplayListener, c2CardConfiguration, c2Context);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        Intrinsics.checkNotNullParameter(c2CardConfiguration, "c2CardConfiguration");
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        this.y = String.valueOf(hashCode());
        this.F = -1L;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cxl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.G = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cw__res_0x7f0a1738);
        this.H = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cxa);
        this.I = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.f8821J = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cw__res_0x7f0a1739);
        this.K = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cyq);
        this.L = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cyo);
        this.M = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cyp);
        this.N = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 628));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(4);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
        }
        if (!this.h.LJIILL) {
            frameLayout.getLayoutParams().height = -1;
        } else {
            frameLayout.getLayoutParams().height = -1;
        }
        itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0a9W
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate;
                ViewPropertyAnimator viewPropertyAnimatorAnimate2;
                ViewPropertyAnimator viewPropertyAnimatorAnimate3;
                Intrinsics.checkNotNullParameter(v, "v");
                LottieAnimationView lottieAnimationView = this.a.L;
                if (lottieAnimationView != null && (viewPropertyAnimatorAnimate3 = lottieAnimationView.animate()) != null) {
                    viewPropertyAnimatorAnimate3.cancel();
                }
                View view = this.a.M;
                if (view != null && (viewPropertyAnimatorAnimate2 = view.animate()) != null) {
                    viewPropertyAnimatorAnimate2.cancel();
                }
                View view2 = this.a.K;
                if (view2 != null && (viewPropertyAnimatorAnimate = view2.animate()) != null) {
                    viewPropertyAnimatorAnimate.cancel();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Long lValueOf;
                Intrinsics.checkNotNullParameter(v, "v");
                Aweme aweme = this.a.z;
                if (aweme != null && aweme.isLive() && aweme.getLiveRoom() != null) {
                    Long lValueOf2 = null;
                    if (1 != 0) {
                        C928170a9U c928170a9U = C928170a9U.LJFF;
                        LiveOuterService.LLLLLLIL().LLJIJIL();
                        C928130a9Q c928130a9Q = C928130a9Q.LIZ;
                        IRoom liveRoom = aweme.getLiveRoom();
                        if (liveRoom != null) {
                            lValueOf = Long.valueOf(liveRoom.getId());
                        } else {
                            lValueOf = null;
                        }
                        c928130a9Q.LJIILIIL(c928170a9U, String.valueOf(lValueOf));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("markLiveRead: ");
                        IRoom liveRoom2 = aweme.getLiveRoom();
                        if (liveRoom2 != null) {
                            lValueOf2 = Long.valueOf(liveRoom2.getId());
                        }
                        sb.append(lValueOf2);
                        sb.append(", scene: ");
                        sb.append("homepage_hot_video_outer");
                        StringBuilderCache.release(sb);
                    }
                }
            }
        });
        this.f8822O = new AObjectS182S0100000_46(this, 26);
    }
}
