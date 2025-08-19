package com.ss.android.ugc.aweme.poi.anchor;

import X.AnonymousClass1681;
import X.AnonymousClass1688;
import X.AnonymousClass1689;
import X.C017A;
import X.C1002310c54;
import X.C1025120cfr;
import X.C1340550ksc;
import X.C16AX;
import X.C16B1;
import X.C16B6;
import X.C16CL;
import X.C16EY;
import X.C16EZ;
import X.C1903680zWt;
import X.C20033313Jw;
import X.C207707169m;
import X.C20774216Av;
import X.C2401111IsM;
import X.InterfaceC1030230co6;
import X.InterfaceC1659530tB6;
import X.InterfaceC1914010znY;
import X.InterfaceC21598119Xs;
import Y.ACallableS429S0100000_42;
import Y.AObjectS179S0100000_42;
import android.view.View;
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
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.anchor.AnchorIconInjectSupport;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.poi.anchor.IEvent;
import com.ss.android.ugc.aweme.poi.anchor.poi.PoiAnchor;
import com.ss.android.ugc.aweme.virgo.tasker.TaskManagerImpl;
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
public abstract class PoiBaseAnchor<V extends AnonymousClass1689<? extends AnonymousClass1688>, M extends C16B1, E extends IEvent> implements C16CL, InterfaceC21598119Xs, LifecycleOwner {
    public static String A;
    public static WeakReference<PoiAnchor<?, ?>> B;
    public static final Function1<? super Map<String, ? extends Object>, Unit> C = AFLambdaS398S0000000_40.get$arr$(112);
    public final ViewGroup a;
    public final String b;
    public VideoItemParams c;
    public String d;
    public QUIModuleBusinessScene e;
    public String f;
    public AnonymousClass1681 g;
    public InterfaceC1914010znY h;
    public boolean i;
    public boolean j;
    public boolean k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11659m;
    public Aweme n;
    public LifecycleRegistry o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final AObjectS179S0100000_42 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS179S0100000_42 f11660t;
    public final AObjectS179S0100000_42 u;
    public final AObjectS179S0100000_42 v;
    public final AObjectS179S0100000_42 w;
    public final AObjectS179S0100000_42 x;
    public final AObjectS179S0100000_42 y;
    public final AObjectS179S0100000_42 z;

    @Override // X.InterfaceC21598119Xs
    public final void LJFF(String str) {
    }

    @Override // X.InterfaceC21598119Xs
    public final void LJII() {
    }

    @Override // X.InterfaceC21598119Xs
    public final void LJIIIIZZ(int i) {
    }

    @Override // X.InterfaceC21598119Xs
    public final void LJIIJJI() {
    }

    @Override // X.InterfaceC21598119Xs
    public final void LJIIL() {
    }

    @Override // X.InterfaceC21598119Xs
    public final void LJIILIIL() {
    }

    public abstract E LJIIZILJ();

    public void LJIJI() {
    }

    public void LJJII(int i) {
    }

    public void LJJIII(C16AX event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public void LJJIIJ(float f) {
    }

    public abstract void LJJIIZ();

    public abstract void LJJIJ();

    public void LJJIJIIJIL() {
    }

    public void LJJIJIL() {
    }

    public void LJJIJL() {
    }

    public void LJJIL() {
    }

    public abstract V LJJIZ();

    public abstract M LJJJ();

    public final void LJJIJIIJI() {
        this.k = true;
        LJJIIZI();
    }

    public final E LJIJJ() {
        return (E) this.r.getValue();
    }

    public final V LJJI() {
        return (V) this.q.getValue();
    }

    public final M LJJIFFI() {
        return (M) this.p.getValue();
    }

    public final String LJJ() {
        FeedParam feedParamLJJ;
        String mentionedUserId;
        VideoItemParams videoItemParams = this.c;
        if (videoItemParams == null || (feedParamLJJ = videoItemParams.LJJ()) == null || (mentionedUserId = feedParamLJJ.getMentionedUserId()) == null) {
            return "";
        }
        return mentionedUserId;
    }

    public final boolean LJJIIJZLJL() {
        if (Intrinsics.areEqual(this.f, "sky_light") && Intrinsics.areEqual(this.b, "homepage_fresh")) {
            return true;
        }
        return false;
    }

    public final FeedItemFragmentVM LJIJJLI() {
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
        LifecycleRegistry lifecycleRegistry = this.o;
        if (lifecycleRegistry == null) {
            lifecycleRegistry = new LifecycleRegistry(this);
            lifecycleRegistry.setCurrentState(Lifecycle.State.INITIALIZED);
        }
        this.o = lifecycleRegistry;
        return lifecycleRegistry;
    }

    @Override // X.InterfaceC21598119Xs
    public void onDestroyView() {
        Object objCreateFailure;
        try {
            LifecycleRegistry lifecycleRegistry = this.o;
            if (lifecycleRegistry != null) {
                lifecycleRegistry.setCurrentState(Lifecycle.State.DESTROYED);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.an.poi201", "odesv", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        LJIJ();
        TaskManagerImpl.LIZ.LJ("life_video_poi_detail_preload");
    }

    private final void LJIJ() {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedViewHolder currentViewHolderP;
        FeedItemFragmentVM feedVM;
        VideoItemParams videoItemParams = this.c;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null && (feedVM = currentViewHolderP.getFeedVM()) != null) {
            feedVM.u2.removeObserver(this.s);
            feedVM.n.removeObserver(this.f11660t);
            feedVM.o.removeObserver(this.u);
            feedVM.y2.removeObserver(this.w);
            feedVM.P2.removeObserver(this.x);
            feedVM.H4.removeObserver(this.v);
            feedVM.f10067t.removeObserver(this.y);
            feedVM.L4.removeObserver(this.z);
        }
    }

    @Override // X.InterfaceC21598119Xs
    public void LJ() {
        boolean z;
        String aid;
        if (this.a.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoViewHolderPageUnSelected,aweme:");
        Aweme aweme = this.n;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", isAnchorShow:");
        sb.append(z);
        ALog.d("PoiAnchor", StringBuilderCache.release(sb));
        this.i = false;
        this.j = false;
        LJIJ();
        C20033313Jw c20033313Jw = C20033313Jw.LIZ;
        C20033313Jw.LJFF("life_feed_poi_anchor_dealloc");
        String str = A;
        if (str != null) {
            int i = C1903680zWt.LIZ;
            C1903680zWt.LIZ(str);
        }
        A = null;
        TaskManagerImpl.LIZ.LJ("life_video_poi_detail_preload");
    }

    private final void LJJIIZI() {
        boolean z;
        String aid;
        Integer type;
        String aid2;
        AnchorInfo anchorInfo;
        if (this.a.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobAnchorShow aweme:");
        Aweme aweme = this.n;
        String strLIZIZ = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", isShow:");
        sb.append(z);
        sb.append(", isRendered:");
        sb.append(this.k);
        sb.append(", isSelected:");
        sb.append(this.j);
        sb.append(", isSend:");
        sb.append(this.i);
        ALog.d("PoiAnchor", StringBuilderCache.release(sb));
        if (this.i || !z || !this.j || !this.k || this.e == QUIModuleBusinessScene.FEED_PLAYER_CTRL) {
            return;
        }
        this.i = true;
        C16B1 vm = LJJIFFI();
        Intrinsics.checkNotNullParameter(vm, "vm");
        Aweme aweme2 = vm.getAweme();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", vm.me());
        eventMapBuilderNewBuilder.appendParam("session", this.l);
        if (aweme2 != null && (anchorInfo = aweme2.getAnchorInfo()) != null) {
            type = anchorInfo.getType();
        } else {
            type = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_type", type);
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid2);
        eventMapBuilderNewBuilder.appendParam("step", "show");
        AnchorType anchorTypeLIZLLL = C20774216Av.LIZLLL(this);
        if (anchorTypeLIZLLL != null) {
            strLIZIZ = C20774216Av.LIZIZ(anchorTypeLIZLLL);
        }
        eventMapBuilderNewBuilder.appendParam("life_anchor_type", strLIZIZ);
        eventMapBuilderNewBuilder.appendParam("is_comment", vm.aM() ? 1 : 0);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C20774216Av.LIZ(eventMapBuilderNewBuilder, vm.getLogExtra());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("life_anchor_build", mapBuilder);
        if (LJJIIJZLJL()) {
            return;
        }
        if (!C017A.LIZ()) {
            if (this instanceof PoiAnchor) {
                B = new WeakReference<>(this);
            }
            TaskManagerImpl.LIZ.LIZ("life_video_poi_detail_preload", C);
        }
        C20033313Jw c20033313Jw = C20033313Jw.LIZ;
        C20033313Jw.LJFF("life_feed_poi_anchor_show");
        Task.call(new ACallableS429S0100000_42(this, 13), MobClickHelper.getExecutorService());
    }

    @Override // X.InterfaceC21598119Xs
    public void LIZLLL() {
        boolean z;
        Integer type;
        String aid;
        String str;
        String strLIZIZ;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedViewHolder currentViewHolderP;
        FeedItemFragmentVM feedVM;
        AnchorInfo anchorInfo;
        if (this.a.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        C16B1 vm = LJJIFFI();
        Intrinsics.checkNotNullParameter(vm, "vm");
        Aweme aweme = vm.getAweme();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", vm.me());
        eventMapBuilderNewBuilder.appendParam("session", this.l);
        String aid2 = null;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
            type = anchorInfo.getType();
        } else {
            type = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_type", type);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("step", "render");
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("show", str);
        AnchorType anchorTypeLIZLLL = C20774216Av.LIZLLL(this);
        if (anchorTypeLIZLLL != null) {
            strLIZIZ = C20774216Av.LIZIZ(anchorTypeLIZLLL);
        } else {
            strLIZIZ = null;
        }
        eventMapBuilderNewBuilder.appendParam("life_anchor_type", strLIZIZ);
        eventMapBuilderNewBuilder.appendParam("is_comment", vm.aM() ? 1 : 0);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C20774216Av.LIZ(eventMapBuilderNewBuilder, vm.getLogExtra());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("life_anchor_build", mapBuilder);
        this.j = true;
        this.f11659m = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoViewHolderPageSelected,aweme:");
        Aweme aweme2 = this.n;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        }
        sb.append(aid2);
        sb.append(",  isAnchorShow:");
        sb.append(z);
        ALog.d("PoiAnchor", StringBuilderCache.release(sb));
        LJJIIZI();
        VideoItemParams videoItemParams = this.c;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null && (feedVM = currentViewHolderP.getFeedVM()) != null) {
            feedVM.u2.observe(this, this.s);
            feedVM.n.observe(this, this.f11660t);
            feedVM.o.observe(this, this.u);
            feedVM.y2.observe(this, this.w);
            feedVM.P2.observe(this, this.x);
            feedVM.H4.observe(this, this.v);
            feedVM.f10067t.observe(this, this.y);
            feedVM.L4.observe(this, this.z);
        }
    }

    @Override // X.C16CL
    public final void LJIIJ(C16EZ c16ez) {
        this.h = c16ez;
    }

    @Override // X.C16CL
    public final void LJIIIZ(C16EY listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g = listener;
    }

    @Override // X.InterfaceC21598119Xs
    public final void LJIILJJIL(C16B6 c16b6) {
        LJIJJ().LIZ = c16b6;
    }

    public final void LJJIJLIJ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.l = id;
    }

    @Override // X.C16CL
    public final void LJIILL(String str) {
        this.d = str;
        LJIJJ().LIZLLL = str;
    }

    @Override // X.InterfaceC21598119Xs
    public final void LIZ(QUIModuleBusinessScene scene) {
        C207707169m c207707169m;
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.e = scene;
        C16B1 c16b1LJJIFFI = LJJIFFI();
        if ((c16b1LJJIFFI instanceof C207707169m) && (c207707169m = (C207707169m) c16b1LJJIFFI) != null) {
            c207707169m.a = scene;
        }
    }

    @Override // X.C16CL
    public final void LJI(String pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.f = pageType;
        IEvent iEventLJIJJ = LJIJJ();
        iEventLJIJJ.getClass();
        iEventLJIJJ.LJFF = pageType;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.AnchorIconInjectSupport
    public final void setAnchorIconInjector(InterfaceC1030230co6 interfaceC1030230co6) {
        AnchorIconInjectSupport anchorIconInjectSupport;
        AnonymousClass1689 anonymousClass1689LJJI = LJJI();
        if ((anonymousClass1689LJJI instanceof AnchorIconInjectSupport) && (anchorIconInjectSupport = (AnchorIconInjectSupport) anonymousClass1689LJJI) != null) {
            anchorIconInjectSupport.setAnchorIconInjector(interfaceC1030230co6);
        }
    }

    @Override // X.C16CL
    public void LIZIZ(Object obj) {
        if (!(obj instanceof VideoItemParams)) {
            return;
        }
        C16B1 c16b1LJJIFFI = LJJIFFI();
        VideoItemParams videoItemParams = (VideoItemParams) obj;
        videoItemParams.getClass();
        c16b1LJJIFFI.qi0(videoItemParams.LJIILL());
        LJJIFFI().NL(videoItemParams.LJJJJLI());
        LJJIFFI().al0(videoItemParams.nearbySubEnterFrom);
        this.c = videoItemParams;
    }

    @Override // X.InterfaceC21598119Xs
    public void onClick(View view) {
        if (view == null || !Intrinsics.areEqual(view.getTag(R.id.t6__res_0x7f0a8450), Boolean.TRUE)) {
            Task.call(new ACallableS429S0100000_42(this, 14), MobClickHelper.getExecutorService());
            C20033313Jw c20033313Jw = C20033313Jw.LIZ;
            C20033313Jw.LJFF("life_anchor_entrance_click");
        }
        C1340550ksc c1340550ksc = C1340550ksc.LIZ;
        Aweme aweme = this.n;
        c1340550ksc.getClass();
        C1340550ksc.LIZIZ = aweme;
        if (Intrinsics.areEqual(this.b, "homepage_fresh")) {
            C2401111IsM.LIZIZ.LJJIFFI(this.n, "click_anchor");
        }
    }

    public PoiBaseAnchor(ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a = parent;
        this.b = str;
        this.e = QUIModuleBusinessScene.FEED;
        this.l = "";
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42((PoiBaseAnchor) this, 447));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42((PoiBaseAnchor) this, 446));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42((PoiBaseAnchor) this, 444));
        this.s = new AObjectS179S0100000_42(this, 106);
        this.f11660t = new AObjectS179S0100000_42(this, 105);
        this.u = new AObjectS179S0100000_42(this, 101);
        this.v = new AObjectS179S0100000_42(this, 104);
        this.w = new AObjectS179S0100000_42(this, 103);
        this.x = new AObjectS179S0100000_42(this, 102);
        this.y = new AObjectS179S0100000_42(this, 100);
        this.z = new AObjectS179S0100000_42(this, 99);
    }

    @Override // X.InterfaceC21598119Xs
    public void LJIILLIIL(JSONObject jSONObject, Aweme aweme) {
        boolean z;
        String aid;
        Integer type;
        String aid2;
        String str;
        AnchorInfo anchorInfo;
        this.n = aweme;
        if (this.a.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind anchor, aweme:");
        String strLIZIZ = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", isAnchorShow:");
        sb.append(z);
        ALog.d("PoiAnchor", StringBuilderCache.release(sb));
        String str2 = this.b;
        C16B1 vm = LJJIFFI();
        Intrinsics.checkNotNullParameter(vm, "vm");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("session", this.l);
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
            type = anchorInfo.getType();
        } else {
            type = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_type", type);
        if (aweme != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid2);
        eventMapBuilderNewBuilder.appendParam("step", "bind");
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("show", str);
        AnchorType anchorTypeLIZLLL = C20774216Av.LIZLLL(this);
        if (anchorTypeLIZLLL != null) {
            strLIZIZ = C20774216Av.LIZIZ(anchorTypeLIZLLL);
        }
        eventMapBuilderNewBuilder.appendParam("life_anchor_type", strLIZIZ);
        eventMapBuilderNewBuilder.appendParam("is_comment", vm.aM() ? 1 : 0);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C20774216Av.LIZ(eventMapBuilderNewBuilder, vm.getLogExtra());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("life_anchor_build", mapBuilder);
        this.k = false;
    }
}
