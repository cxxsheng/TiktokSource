package com.ss.android.ugc.aweme.poi.anchor.v2;

import X.AnonymousClass1682;
import X.AnonymousClass1688;
import X.AnonymousClass1689;
import X.C017A;
import X.C1002310c54;
import X.C1025120cfr;
import X.C1653330t16;
import X.C16AX;
import X.C16B1;
import X.C16B6;
import X.C1903680zWt;
import X.C20033313Jw;
import X.C207707169m;
import X.C20773716Aq;
import X.C783410UhU;
import X.InterfaceC1030230co6;
import X.InterfaceC1659530tB6;
import X.InterfaceC21564619Kv;
import Y.ACallableS429S0100000_42;
import Y.AObjectS179S0100000_42;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.anchor.AnchorIconInjectSupport;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.poi.anchor.AnchorType;
import com.ss.android.ugc.aweme.poi.anchor.IEvent;
import com.ss.android.ugc.aweme.poi.anchor.ab.FeedPoiAnchorShowEventOnShowCall;
import com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2;
import com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiAnchorV2;
import com.ss.android.ugc.aweme.poi.virgo.IVirgoService;
import com.ss.android.ugc.aweme.virgo.VirgoServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import com.xiaomi.camera.sdk.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public abstract class BaseAnchorV2<V extends AnonymousClass1689<? extends AnonymousClass1688>, M extends C16B1, E extends IEvent> implements InterfaceC21564619Kv, AnchorIconInjectSupport, LifecycleOwner {
    public static String x;
    public static WeakReference<PoiAnchorV2<?, ?>> y;
    public static final Function1<? super Map<String, ? extends Object>, Unit> z = AFLambdaS398S0000000_40.get$arr$(113);
    public final ViewGroup a;
    public final String b;
    public VideoItemParams c;
    public QUIModuleBusinessScene d;
    public AnonymousClass1682 e;
    public boolean f;
    public boolean g;
    public boolean h;
    public String i;
    public boolean j;
    public Aweme k;
    public LifecycleRegistry l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11669m;
    public final Lazy n;
    public final Lazy o;
    public final AObjectS179S0100000_42 p;
    public final AObjectS179S0100000_42 q;
    public final AObjectS179S0100000_42 r;
    public final AObjectS179S0100000_42 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS179S0100000_42 f11670t;
    public final AObjectS179S0100000_42 u;
    public final AObjectS179S0100000_42 v;
    public final AObjectS179S0100000_42 w;

    public abstract E LJIILL();

    public void LJIJ() {
    }

    public void LJJIFFI(int i) {
    }

    public void LJJII(C16AX event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public void LJJIII(float f) {
    }

    public abstract void LJJIIJZLJL(Integer num);

    public abstract void LJJIIZI();

    public void LJJIJIIJI() {
    }

    public void LJJIJIIJIL() {
    }

    public void LJJIJIL() {
    }

    public void LJJIJL() {
    }

    public abstract V LJJIJLIJ();

    public abstract M LJJIL();

    public final void LJJIJ() {
        this.h = true;
        LJJIIZ();
    }

    public final E LJIJI() {
        return (E) this.o.getValue();
    }

    public final V LJJ() {
        return (V) this.n.getValue();
    }

    public final M LJJI() {
        return (M) this.f11669m.getValue();
    }

    public final String LJIJJLI() {
        FeedParam feedParamLJJ;
        String mentionedUserId;
        VideoItemParams videoItemParams = this.c;
        if (videoItemParams == null || (feedParamLJJ = videoItemParams.LJJ()) == null || (mentionedUserId = feedParamLJJ.getMentionedUserId()) == null) {
            return "";
        }
        return mentionedUserId;
    }

    public final boolean LJJIIJ() {
        if (Intrinsics.areEqual((Object) null, "sky_light") && Intrinsics.areEqual(this.b, "homepage_fresh")) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC21564619Kv
    public final void onShow() {
        if (((Boolean) FeedPoiAnchorShowEventOnShowCall.LIZ.getValue()).booleanValue()) {
            LJJIIZ();
        }
    }

    public final FeedItemFragmentVM LJIJJ() {
        C1025120cfr c1025120cfr;
        VideoItemParams videoItemParams = this.c;
        if (videoItemParams == null || (c1025120cfr = videoItemParams.feedItemFragment) == null || c1025120cfr.getActivity() == null || !c1025120cfr.isAdded()) {
            return null;
        }
        return (FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr).get(FeedItemFragmentVM.class);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        Object context = this.a.getContext();
        if (context instanceof LifecycleOwner) {
            return ((LifecycleOwner) context).getLifecycle();
        }
        LifecycleRegistry lifecycleRegistry = this.l;
        if (lifecycleRegistry == null) {
            lifecycleRegistry = new LifecycleRegistry(this);
            lifecycleRegistry.setCurrentState(Lifecycle.State.INITIALIZED);
        }
        this.l = lifecycleRegistry;
        return lifecycleRegistry;
    }

    @Override // X.InterfaceC21564619Kv
    public void onDestroyView() {
        Object objCreateFailure;
        try {
            LifecycleRegistry lifecycleRegistry = this.l;
            if (lifecycleRegistry != null) {
                lifecycleRegistry.setCurrentState(Lifecycle.State.DESTROYED);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.an.v2.bas181", "odesv", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        ThreadUtils.runOnUiThread(new Runnable(this) { // from class: X.16B3
            public CallbackRunnable _d_p;
            public final /* synthetic */ BaseAnchorV2<V, M, E> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIZILJ();
            }
        });
        IVirgoService iVirgoServiceLJIIIIZZ = VirgoServiceImpl.LJIIIIZZ();
        if (iVirgoServiceLJIIIIZZ != null) {
            iVirgoServiceLJIIIIZZ.LJFF("life_video_poi_detail_preload");
        }
    }

    @Override // X.InterfaceC21564619Kv
    public void LJ() {
        boolean z2;
        String aid;
        if (this.a.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoViewHolderPageUnSelected,aweme:");
        Aweme aweme = this.k;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", isAnchorShow:");
        sb.append(z2);
        ALog.d("PoiAnchorV2", StringBuilderCache.release(sb));
        this.f = false;
        this.g = false;
        ThreadUtils.runOnUiThread(new Runnable(this) { // from class: X.16B4
            public CallbackRunnable _d_p;
            public final /* synthetic */ BaseAnchorV2<V, M, E> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIZILJ();
            }
        });
        C20033313Jw c20033313Jw = C20033313Jw.LIZ;
        C20033313Jw.LJFF("life_feed_poi_anchor_dealloc");
        String str = x;
        if (str != null) {
            int i = C1903680zWt.LIZ;
            C1903680zWt.LIZ(str);
        }
        x = null;
        IVirgoService iVirgoServiceLJIIIIZZ = VirgoServiceImpl.LJIIIIZZ();
        if (iVirgoServiceLJIIIIZZ != null) {
            iVirgoServiceLJIIIIZZ.LJFF("life_video_poi_detail_preload");
        }
    }

    @Override // X.InterfaceC21564619Kv
    public void LIZLLL() {
        boolean z2;
        Integer numValueOf;
        String aid;
        String str;
        String strLIZIZ;
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        if (this.a.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        C16B1 vm = LJJI();
        Intrinsics.checkNotNullParameter(vm, "vm");
        Aweme aweme = vm.getAweme();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", vm.me());
        eventMapBuilderNewBuilder.appendParam("session", this.i);
        String aid2 = null;
        if (aweme != null && (commonAnchorStruct = aweme.commonAnchor) != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null) {
            numValueOf = Integer.valueOf(commonAnchorBasicInfoStruct.type);
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_type", numValueOf);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("step", "render");
        if (z2) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("show", str);
        AnchorType anchorTypeLIZJ = C20773716Aq.LIZJ(this);
        if (anchorTypeLIZJ != null) {
            strLIZIZ = C20773716Aq.LIZIZ(anchorTypeLIZJ);
        } else {
            strLIZIZ = null;
        }
        eventMapBuilderNewBuilder.appendParam("life_anchor_type", strLIZIZ);
        eventMapBuilderNewBuilder.appendParam("is_comment", vm.aM() ? 1 : 0);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C20773716Aq.LIZ(eventMapBuilderNewBuilder, vm.getLogExtra());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("life_anchor_build", mapBuilder);
        this.g = true;
        this.j = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoViewHolderPageSelected,aweme:");
        Aweme aweme2 = this.k;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        }
        sb.append(aid2);
        sb.append(",  isAnchorShow:");
        sb.append(z2);
        ALog.d("PoiAnchorV2", StringBuilderCache.release(sb));
        if (!((Boolean) FeedPoiAnchorShowEventOnShowCall.LIZ.getValue()).booleanValue()) {
            LJJIIZ();
        }
        ThreadUtils.runOnUiThread(new Runnable(this) { // from class: X.16Aw
            public CallbackRunnable _d_p;
            public final /* synthetic */ BaseAnchorV2<V, M, E> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1659530tB6 interfaceC1659530tB6;
                IFeedViewHolder currentViewHolderP;
                FeedItemFragmentVM feedVM;
                BaseAnchorV2<V, M, E> baseAnchorV2 = this.a;
                VideoItemParams videoItemParams = baseAnchorV2.c;
                if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null && (feedVM = currentViewHolderP.getFeedVM()) != null) {
                    feedVM.u2.observe(baseAnchorV2, baseAnchorV2.p);
                    feedVM.n.observe(baseAnchorV2, baseAnchorV2.q);
                    feedVM.o.observe(baseAnchorV2, baseAnchorV2.r);
                    feedVM.y2.observe(baseAnchorV2, baseAnchorV2.f11670t);
                    feedVM.P2.observe(baseAnchorV2, baseAnchorV2.u);
                    feedVM.H4.observe(baseAnchorV2, baseAnchorV2.s);
                    feedVM.f10067t.observe(baseAnchorV2, baseAnchorV2.v);
                    feedVM.L4.observe(baseAnchorV2, baseAnchorV2.w);
                }
            }
        });
    }

    public final void LJIIZILJ() {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedViewHolder currentViewHolderP;
        FeedItemFragmentVM feedVM;
        C1025120cfr c1025120cfr;
        FeedItemFragmentVM feedItemFragmentVMLIZ;
        if (ViewLeakFixV3.LIZ()) {
            VideoItemParams videoItemParams = this.c;
            if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && (feedItemFragmentVMLIZ = C783410UhU.LIZ(c1025120cfr)) != null) {
                feedItemFragmentVMLIZ.u2.removeObserver(this.p);
                feedItemFragmentVMLIZ.n.removeObserver(this.q);
                feedItemFragmentVMLIZ.o.removeObserver(this.r);
                feedItemFragmentVMLIZ.y2.removeObserver(this.f11670t);
                feedItemFragmentVMLIZ.P2.removeObserver(this.u);
                feedItemFragmentVMLIZ.H4.removeObserver(this.s);
                feedItemFragmentVMLIZ.f10067t.removeObserver(this.v);
                feedItemFragmentVMLIZ.L4.removeObserver(this.w);
                return;
            }
            return;
        }
        VideoItemParams videoItemParams2 = this.c;
        if (videoItemParams2 == null || (interfaceC1659530tB6 = videoItemParams2.mFeedContext) == null || (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) == null || (feedVM = currentViewHolderP.getFeedVM()) == null) {
            return;
        }
        feedVM.u2.removeObserver(this.p);
        feedVM.n.removeObserver(this.q);
        feedVM.o.removeObserver(this.r);
        feedVM.y2.removeObserver(this.f11670t);
        feedVM.P2.removeObserver(this.u);
        feedVM.H4.removeObserver(this.s);
        feedVM.f10067t.removeObserver(this.v);
        feedVM.L4.removeObserver(this.w);
    }

    private final void LJJIIZ() {
        boolean z2;
        String aid;
        Integer numValueOf;
        String aid2;
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        if (this.a.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobAnchorShow aweme:");
        Aweme aweme = this.k;
        String strLIZIZ = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", isShow:");
        sb.append(z2);
        sb.append(", isRendered:");
        sb.append(this.h);
        sb.append(", isSelected:");
        sb.append(this.g);
        sb.append(", isSend:");
        sb.append(this.f);
        ALog.d("PoiAnchorV2", StringBuilderCache.release(sb));
        if (this.f || !z2 || !this.g || !this.h || this.d == QUIModuleBusinessScene.FEED_PLAYER_CTRL) {
            return;
        }
        this.f = true;
        C16B1 vm = LJJI();
        Intrinsics.checkNotNullParameter(vm, "vm");
        Aweme aweme2 = vm.getAweme();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", vm.me());
        eventMapBuilderNewBuilder.appendParam("session", this.i);
        if (aweme2 != null && (commonAnchorStruct = aweme2.commonAnchor) != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null) {
            numValueOf = Integer.valueOf(commonAnchorBasicInfoStruct.type);
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_type", numValueOf);
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid2);
        eventMapBuilderNewBuilder.appendParam("step", "show");
        AnchorType anchorTypeLIZJ = C20773716Aq.LIZJ(this);
        if (anchorTypeLIZJ != null) {
            strLIZIZ = C20773716Aq.LIZIZ(anchorTypeLIZJ);
        }
        eventMapBuilderNewBuilder.appendParam("life_anchor_type", strLIZIZ);
        eventMapBuilderNewBuilder.appendParam("is_comment", vm.aM() ? 1 : 0);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C20773716Aq.LIZ(eventMapBuilderNewBuilder, vm.getLogExtra());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("life_anchor_build", mapBuilder);
        if (LJJIIJ()) {
            return;
        }
        if (!C017A.LIZ()) {
            if (this instanceof PoiAnchorV2) {
                y = new WeakReference<>(this);
            }
            IVirgoService iVirgoServiceLJIIIIZZ = VirgoServiceImpl.LJIIIIZZ();
            if (iVirgoServiceLJIIIIZZ != null) {
                iVirgoServiceLJIIIIZZ.LJII("life_video_poi_detail_preload", z);
            }
        }
        C20033313Jw c20033313Jw = C20033313Jw.LIZ;
        C20033313Jw.LJFF("life_feed_poi_anchor_show");
        Task.call(new ACallableS429S0100000_42(this, 15), MobClickHelper.getExecutorService());
    }

    @Override // X.InterfaceC21564619Kv
    public final void LJIIIZ(C1653330t16 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e = listener;
    }

    @Override // X.InterfaceC21564619Kv
    public final void setSessionId(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.i = id;
    }

    @Override // X.InterfaceC21564619Kv
    public final void LIZ(QUIModuleBusinessScene scene) {
        C207707169m c207707169m;
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.d = scene;
        C16B1 c16b1LJJI = LJJI();
        if ((c16b1LJJI instanceof C207707169m) && (c207707169m = (C207707169m) c16b1LJJI) != null) {
            c207707169m.a = scene;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.AnchorIconInjectSupport
    public final void setAnchorIconInjector(InterfaceC1030230co6 interfaceC1030230co6) {
        AnchorIconInjectSupport anchorIconInjectSupport;
        AnonymousClass1689 anonymousClass1689LJJ = LJJ();
        if ((anonymousClass1689LJJ instanceof AnchorIconInjectSupport) && (anchorIconInjectSupport = (AnchorIconInjectSupport) anonymousClass1689LJJ) != null) {
            anchorIconInjectSupport.setAnchorIconInjector(interfaceC1030230co6);
        }
    }

    @Override // X.InterfaceC21564619Kv
    public void LIZIZ(Object obj) {
        if (!(obj instanceof VideoItemParams)) {
            return;
        }
        C16B1 c16b1LJJI = LJJI();
        VideoItemParams videoItemParams = (VideoItemParams) obj;
        videoItemParams.getClass();
        c16b1LJJI.qi0(videoItemParams.LJIILL());
        LJJI().NL(videoItemParams.LJJJJLI());
        LJJI().al0(videoItemParams.nearbySubEnterFrom);
        this.c = videoItemParams;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    @Override // X.InterfaceC21564619Kv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onClick(android.view.View r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L4c
            r0 = 2131395664(0x7f0a8450, float:1.8412047E38)
            java.lang.Object r1 = r4.getTag(r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L2f
            if (r4 == 0) goto L4c
            int r0 = r4.getId()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L1b:
            Y.ACallableS135S0200000_42 r1 = new Y.ACallableS135S0200000_42
            r0 = 5
            r1.<init>(r3, r2, r0)
            java.util.concurrent.ExecutorService r0 = com.ss.android.ugc.aweme.common.MobClickHelper.getExecutorService()
            bolts.Task.call(r1, r0)
            X.13Jw r0 = X.C20033313Jw.LIZ
            java.lang.String r0 = "life_anchor_entrance_click"
            X.C20033313Jw.LJFF(r0)
        L2f:
            X.0ksc r1 = X.C1340550ksc.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.k
            r1.getClass()
            X.C1340550ksc.LIZIZ = r0
            java.lang.String r1 = r3.b
            java.lang.String r0 = "homepage_fresh"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4b
            X.1IsM r2 = X.C2401111IsM.LIZIZ
            java.lang.String r1 = "click_anchor"
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.k
            r2.LJJIFFI(r0, r1)
        L4b:
            return
        L4c:
            r2 = 0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2.onClick(android.view.View):void");
    }

    public BaseAnchorV2(ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a = parent;
        this.b = str;
        this.d = QUIModuleBusinessScene.FEED;
        this.i = "";
        this.f11669m = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42((BaseAnchorV2) this, 461));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42((BaseAnchorV2) this, 460));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42((BaseAnchorV2) this, 458));
        this.p = new AObjectS179S0100000_42(this, 125);
        this.q = new AObjectS179S0100000_42(this, 124);
        this.r = new AObjectS179S0100000_42(this, 120);
        this.s = new AObjectS179S0100000_42(this, 123);
        this.f11670t = new AObjectS179S0100000_42(this, 122);
        this.u = new AObjectS179S0100000_42(this, BuildConfig.VERSION_CODE);
        this.v = new AObjectS179S0100000_42(this, 119);
        this.w = new AObjectS179S0100000_42(this, 118);
    }

    @Override // X.InterfaceC21564619Kv
    public void LJIIJ(Aweme aweme, JSONObject jSONObject, C1025120cfr c1025120cfr) {
        boolean z2;
        String aid;
        Integer numValueOf;
        String aid2;
        String str;
        String strLIZIZ;
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        this.k = aweme;
        if (this.a.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind anchor, aweme:");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", isAnchorShow:");
        sb.append(z2);
        ALog.d("PoiAnchorV2", StringBuilderCache.release(sb));
        String str2 = this.b;
        C16B1 vm = LJJI();
        Intrinsics.checkNotNullParameter(vm, "vm");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("session", this.i);
        if (aweme != null && (commonAnchorStruct = aweme.commonAnchor) != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null) {
            numValueOf = Integer.valueOf(commonAnchorBasicInfoStruct.type);
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_type", numValueOf);
        if (aweme != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid2);
        eventMapBuilderNewBuilder.appendParam("step", "bind");
        if (z2) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("show", str);
        AnchorType anchorTypeLIZJ = C20773716Aq.LIZJ(this);
        if (anchorTypeLIZJ != null) {
            strLIZIZ = C20773716Aq.LIZIZ(anchorTypeLIZJ);
        } else {
            strLIZIZ = null;
        }
        eventMapBuilderNewBuilder.appendParam("life_anchor_type", strLIZIZ);
        eventMapBuilderNewBuilder.appendParam("is_comment", vm.aM() ? 1 : 0);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C20773716Aq.LIZ(eventMapBuilderNewBuilder, vm.getLogExtra());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("life_anchor_build", mapBuilder);
        this.h = false;
        LJIJI().LIZIZ = new C16B6(this.d, null);
    }
}
