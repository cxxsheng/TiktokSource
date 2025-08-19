package com.bytedance.android.livesdk.livecommerce.room.controller;

import X.C0D40;
import X.C0OTZ;
import X.C0OUN;
import X.C0OV6;
import X.C0OVZ;
import X.C0OWP;
import X.C0OXK;
import X.C0OXR;
import X.C0ZNH;
import X.C0ZNI;
import X.C20601615ch;
import X.C2271271DoQ;
import X.C2271281DoR;
import X.C2335031GLq;
import X.C2344251Giq;
import X.C2345771GlI;
import X.C2346411GmK;
import X.C2346431GmM;
import X.C2346451GmO;
import X.C624240OTr;
import X.C624480OUp;
import X.C624810OVw;
import X.InterfaceC1702306eo;
import X.InterfaceC20601415cf;
import X.InterfaceC2344301Giv;
import X.InterfaceC2344321Gix;
import X.InterfaceC2344371Gj2;
import X.InterfaceC2346611Gme;
import X.InterfaceC625350OXy;
import Y.AObjectS184S0100000_49;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.adapter.api.message.wrapper.LiveShoppingMessageWrapper;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.adapter.api.state.ECRoomStateKt;
import com.bytedance.android.ec.common.api.jump.model.BaseParams;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ECLiveEntranceMonitor;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.eventcenter.LiveEventCenter;
import com.bytedance.android.livesdk.livecommerce.messagev2.MessageV2Controller;
import com.bytedance.android.livesdk.livecommerce.room.LiveRoomProvider;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.ExtraController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.FlashController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.PreviewClickEntryController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.PromotionListController;
import com.bytedance.android.livesdk.livecommerce.room.store.ECContextContainer;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.shopping.api.ligo.strategy.ILigoEventSource;
import com.bytedance.android.shopping.api.ligo.strategy.ILigoStrategyService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.ALambdaS100S1000000_51;
import kotlin.jvm.internal.ALambdaS523S0200000_51;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class RealRoomController extends C2346431GmM {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public C2346411GmK E;
    public final Lazy F;
    public final List<InterfaceC20601415cf> G;
    public final boolean H;
    public final String g;
    public final String h;
    public final LiveRoomProvider.ECProviderSource i;
    public boolean j;
    public boolean k;
    public LiveRoomParams l;

    /* renamed from: m, reason: collision with root package name */
    public final RealRoomController$roomResources$1 f6852m;
    public final LinkedList<InterfaceC2346611Gme> n;
    public final C0OV6 o;
    public final C2344251Giq p;
    public final MessageV2Controller q;
    public final C2345771GlI r;
    public final FlashController s;

    /* renamed from: t, reason: collision with root package name */
    public final C0OUN f6853t;
    public final PromotionListController u;
    public final C624240OTr v;
    public final EntryController w;
    public final ExtraController x;
    public final C0OVZ y;
    public final PreviewClickEntryController z;

    @Override // X.C2346431GmM
    public String LIZ() {
        return "ECRealRoomController";
    }

    public final C0OV6 LJJII() {
        return this.o;
    }

    public final C2345771GlI LJJIII() {
        return this.r;
    }

    public final EntryController LJJIIJZLJL() {
        return this.w;
    }

    public final C0OUN LJJIIZ() {
        return this.f6853t;
    }

    public final ExtraController LJJIIZI() {
        return this.x;
    }

    public final FlashController LJJIJ() {
        return this.s;
    }

    public final C2344251Giq LJJIJIIJI() {
        return this.p;
    }

    public final MessageV2Controller LJJIJIIJIL() {
        return this.q;
    }

    public final PreviewClickEntryController LJJIJIL() {
        return this.z;
    }

    public final PromotionListController LJJIJL() {
        return this.u;
    }

    public final C0OVZ LJJIJLIJ() {
        return this.y;
    }

    public final String LJJIL() {
        return this.g;
    }

    public final boolean LJJIZ() {
        return this.A;
    }

    public final C624240OTr LJJJ() {
        return this.v;
    }

    public final String LJJJI() {
        return this.h;
    }

    public final boolean LJJJJJ() {
        return this.A;
    }

    private final ECContextContainer LJJIIJ() {
        return (ECContextContainer) this.F.getValue();
    }

    public final InterfaceC2344371Gj2 LJJJIL() {
        if (!LJIILL()) {
            return null;
        }
        return LJIIIZ();
    }

    public final boolean LJJJJIZL() {
        if (this.i == LiveRoomProvider.ECProviderSource.PREVIEW) {
            return true;
        }
        return false;
    }

    @Override // X.C2346431GmM, X.InterfaceC2346611Gme
    public void onPause() {
        LJJJJLI(AFLambdaS411S0000000_51.get$arr$(29));
    }

    private final void LJJIFFI() {
        if (LJIIL()) {
            ShoppingAsyncInflater.Companion.destroy(LIZIZ());
            ShoppingAsyncCacheInflater.Companion.destroy(LIZIZ());
        }
    }

    private final void LJJJJL() {
        Iterator<InterfaceC20601415cf> it = this.G.iterator();
        while (it.hasNext()) {
            it.next().onLiveEnd();
        }
        ((ArrayList) this.G).clear();
    }

    @Override // X.C2346431GmM, X.InterfaceC2346611Gme
    public void onDestroyView() {
        super.onDestroyView();
        LJJJLIIL("onDestroyView");
        LJJJJLI(AFLambdaS411S0000000_51.get$arr$(26));
        C0D40.LIZ(this.g, "onDestroyView", new JSONObject());
    }

    @Override // X.C2346431GmM, X.InterfaceC2346611Gme
    public void onEnterRoomPrepared() {
        super.onEnterRoomPrepared();
        LJJJLIIL("onEnterRoomPrepared");
        LJJJJLI(AFLambdaS411S0000000_51.get$arr$(27));
        C0D40.LIZ(this.g, "onEnterRoomPrepared", new JSONObject());
    }

    @Override // X.C2346431GmM, X.InterfaceC2346611Gme
    public void onResume() {
        if (ECLiveABUtils.INSTANCE.getFIX_CONTROLLER_STATE()) {
            C2271271DoQ c2271271DoQ = ControllerCenter.LIZ;
            String uniqueKey = this.h;
            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            ControllerCenter.LIZLLL = uniqueKey;
        }
        LJJJJLI(AFLambdaS411S0000000_51.get$arr$(30));
    }

    @Override // X.C2346431GmM, X.InterfaceC2346611Gme
    public void onActivityCreated() {
        super.onActivityCreated();
        this.C = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityCreated roomId: ");
        sb.append(this.g);
        ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "RealRoomController", false);
        LJJJLIIL("onActivityCreated");
        LJJJJLI(AFLambdaS411S0000000_51.get$arr$(23));
        C0D40.LIZ(this.g, "onActivityCreated", new JSONObject());
    }

    @Override // X.C2346431GmM, X.InterfaceC2346611Gme
    public void onWidgetLoadFinished() {
        super.onWidgetLoadFinished();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWidgetLoadFinished roomId: ");
        sb.append(this.g);
        ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "RealRoomController", false);
        if (!LJJI()) {
            return;
        }
        LJJJLIIL("onWidgetLoadFinished");
        LJJJJLI(AFLambdaS411S0000000_51.get$arr$(33));
        C0D40.LIZ(this.g, "onWidgetLoadFinished", new JSONObject());
    }

    private final boolean LJJI() {
        boolean z = this.B;
        if (z && this.C && this.D) {
            return true;
        }
        new C20601615ch(MapsKt__MapsKt.mapOf(TuplesKt.to("contextAttached", String.valueOf(z)), TuplesKt.to("activityCreated", String.valueOf(this.C)), TuplesKt.to("dataContextAvailable", String.valueOf(this.D))), this.g).LJII();
        return false;
    }

    @Override // X.C2346431GmM, X.InterfaceC2346611Gme
    public void onExitRoom() {
        InterfaceC1702306eo<C624810OVw> interfaceC1702306eoCl1;
        C624810OVw value;
        super.onExitRoom();
        if (this.j) {
            return;
        }
        this.j = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onExitRoom roomId: ");
        sb.append(this.g);
        ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "RealRoomController", false);
        LJJJLIIL("onExitRoom");
        LJJJJLI(AFLambdaS411S0000000_51.get$arr$(28));
        C0D40.LIZ(this.g, "onExitRoom", new JSONObject());
        LJJIFFI();
        CoreRequests.LIZ.clear();
        LJJJJL();
        WeakReference<C0OWP> weakReference = C2346451GmO.LIZ;
        if (weakReference != null) {
            weakReference.clear();
        }
        C2346411GmK c2346411GmK = this.E;
        if (c2346411GmK != null && (interfaceC1702306eoCl1 = c2346411GmK.cl1()) != null && (value = interfaceC1702306eoCl1.getValue()) != null) {
            value.clearDisposable();
        }
    }

    @Override // X.C2346431GmM, X.InterfaceC2346611Gme
    public void onStart() {
        super.onStart();
        LJJJLIIL("onStart");
        C2335031GLq value = this.f6852m.LJII().ml1().getValue();
        value.getClass();
        try {
            value.a.handleLifecycleEvent(Lifecycle.Event.ON_START);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.q.liv126", "ost", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        LJJJJLI(AFLambdaS411S0000000_51.get$arr$(31));
        C0D40.LIZ(this.g, "onStart", new JSONObject());
        if (LJIILJJIL() && !Intrinsics.areEqual(ControllerCenter.LIZJ, this.g)) {
            onRoomStatusChanged(LJII());
        }
    }

    @Override // X.C2346431GmM, X.InterfaceC2346611Gme
    public void onStop() {
        super.onStop();
        LJJJLIIL("onStop");
        C2335031GLq value = this.f6852m.LJII().ml1().getValue();
        value.getClass();
        try {
            value.a.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.q.liv126", "osto", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        LJJJJLI(AFLambdaS411S0000000_51.get$arr$(32));
        C0D40.LIZ(this.g, "onStop", new JSONObject());
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x002b  */
    @Override // X.C2346431GmM, X.InterfaceC2346611Gme
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate() {
        /*
            r7 = this;
            super.onCreate()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onCreate roomId: "
            r1.append(r0)
            java.lang.String r0 = r7.g
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "RealRoomController"
            r6 = 0
            com.bytedance.android.ec.core.utils.ECLiveEntranceMonitor.trace(r1, r0, r6)
            r0 = 1
            r7.D = r0
            X.1GmK r0 = r7.E
            if (r0 == 0) goto L2b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isCleared()
            if (r0 == 0) goto L36
        L2b:
            X.1GmK r1 = new X.1GmK
            boolean r0 = r7.LJJJJIZL()
            r1.<init>(r0)
            r7.E = r1
        L36:
            com.bytedance.android.livesdk.livecommerce.room.store.ECContextContainer r1 = r7.LJJIIJ()
            X.1GmK r0 = r7.E
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1.LIZ(r0)
            boolean r0 = r7.A
            if (r0 == 0) goto L51
            com.bytedance.android.livesdk.livecommerce.room.store.ECContextContainer r1 = r7.LJJIIJ()
            com.bytedance.android.ec.adapter.api.state.ECRoomState r0 = r7.LJII()
            r1.LIZIZ(r0)
        L51:
            java.lang.String r5 = "onCreate"
            r7.LJJJLIIL(r5)
            com.bytedance.android.livesdk.livecommerce.room.controller.RealRoomController$roomResources$1 r0 = r7.f6852m
            X.1GmK r0 = r0.LJII()
            X.06eo r0 = r0.ml1()
            java.lang.Object r0 = r0.getValue()
            X.1GLq r0 = (X.C2335031GLq) r0
            r0.getClass()
            androidx.lifecycle.LifecycleRegistry r1 = r0.a     // Catch: java.lang.Exception -> L71
            androidx.lifecycle.Lifecycle$Event r0 = androidx.lifecycle.Lifecycle.Event.ON_CREATE     // Catch: java.lang.Exception -> L71
            r1.handleLifecycleEvent(r0)     // Catch: java.lang.Exception -> L71
            goto L80
        L71:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.liv.r.q.liv126"
            java.lang.String r0 = "oc"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r4)
        L80:
            r0 = 24
            kotlin.jvm.internal.AFLambdaS411S0000000_51 r0 = kotlin.jvm.internal.AFLambdaS411S0000000_51.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS411S0000000_51 r0 = (kotlin.jvm.internal.AFLambdaS411S0000000_51) r0
            r7.LJJJJLI(r0)
            java.lang.String r1 = r7.g
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            X.C0D40.LIZ(r1, r5, r0)
            r7.j = r6
            r7.k = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.room.controller.RealRoomController.onCreate():void");
    }

    @Override // X.C2346431GmM, X.InterfaceC2346611Gme
    public void onDestroy() {
        Disposable second;
        InterfaceC1702306eo<C624810OVw> interfaceC1702306eoCl1;
        C624810OVw value;
        super.onDestroy();
        if (this.k) {
            return;
        }
        this.k = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy roomId: ");
        sb.append(this.g);
        ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "RealRoomController", false);
        LJJJLIIL("onDestroy");
        C2335031GLq value2 = this.f6852m.LJII().ml1().getValue();
        value2.getClass();
        try {
            value2.a.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.q.liv126", "odes", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        LJJIFFI();
        LJJJJLI(AFLambdaS411S0000000_51.get$arr$(25));
        C0D40.LIZ(this.g, "onDestroy", new JSONObject());
        C2346411GmK c2346411GmK = this.E;
        if (c2346411GmK != null && (interfaceC1702306eoCl1 = c2346411GmK.cl1()) != null && (value = interfaceC1702306eoCl1.getValue()) != null) {
            value.clearDisposable();
        }
        ECContextContainer eCContextContainerLJJIIJ = LJJIIJ();
        Pair<C2346411GmK, ? extends Disposable> pair = eCContextContainerLJJIIJ.LIZ;
        if (pair != null && (second = pair.getSecond()) != null) {
            second.dispose();
            eCContextContainerLJJIIJ.LIZ = null;
        }
        this.D = false;
        this.B = false;
        this.C = false;
        if (LJJJJIZL()) {
            LiveRoomProvider.INSTANCE.clearPreviewSpecificController(this.g, this.h);
        }
    }

    public final boolean LJJJJ(LiveShoppingMessageWrapper message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return this.p.LJJJ(message);
    }

    public final void LJJJJZ(InterfaceC20601415cf listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.G).add(listener);
    }

    private final void LJJJJLI(Function1<? super InterfaceC2346611Gme, Unit> function1) {
        Iterator<InterfaceC2346611Gme> it = this.n.iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }

    private final boolean LJJJJZI(ECRoomState eCRoomState) {
        Bundle extra;
        if (eCRoomState == null || (extra = eCRoomState.getExtra()) == null || extra.getInt("EXTRA_INT_SHOW_CART") != 1) {
            return false;
        }
        return true;
    }

    private final void LJJJLIIL(String str) {
        if (!this.H && !ControllerCenter.LIZ()) {
            LJJJJJL(str);
        } else {
            if (!ECAppInfoService.INSTANCE.isDebug()) {
                return;
            }
            LJJJJJL(str);
        }
    }

    public final void LJJJLZIJ(InterfaceC20601415cf listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (EComABUtils.isLiveListMemoryLeakSwitch()) {
            ((ArrayList) this.G).remove(listener);
        }
    }

    @Override // X.C2346431GmM, X.InterfaceC2346611Gme
    public void LIZLLL(InterfaceC2344301Giv messageHandler) {
        Intrinsics.checkNotNullParameter(messageHandler, "messageHandler");
        super.LIZLLL(messageHandler);
        LJJJLIIL("onMessageHandlerAttached");
        LJJJJLI(new ALambdaS935S0100000_51(messageHandler, 110));
        C0D40.LIZ(this.g, "onMessageHandlerAttached", new JSONObject());
    }

    @Override // X.C2346431GmM, X.InterfaceC2346611Gme
    public void LJ(C0OWP functionHandler) {
        Intrinsics.checkNotNullParameter(functionHandler, "functionHandler");
        super.LJ(functionHandler);
        WeakReference<C0OWP> weakReference = C2346451GmO.LIZ;
        if (weakReference != null) {
            weakReference.clear();
        }
        C2346451GmO.LIZ = new WeakReference<>(functionHandler);
        LJJJLIIL("onFunctionHandlerAttached");
        LJJJJLI(new ALambdaS935S0100000_51(functionHandler, 109));
        C0D40.LIZ(this.g, "onFunctionHandlerAttached", new JSONObject());
    }

    @Override // X.C2346431GmM, X.InterfaceC2346611Gme
    public void LJI(InterfaceC2344371Gj2 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        super.LJI(handler);
        LJJJLIIL("onViewHandlerAttached");
        LJJJJLI(new ALambdaS935S0100000_51(handler, 114));
        C0D40.LIZ(this.g, "onViewHandlerAttached", new JSONObject());
    }

    @Override // X.C2346431GmM, X.InterfaceC2346611Gme
    public void onContextAttached(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onContextAttached(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onContextAttached roomId: ");
        sb.append(this.g);
        ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "RealRoomController", false);
        this.B = true;
        LJJJLIIL("onContextAttached");
        LJJJJLI(new ALambdaS935S0100000_51(context, 108));
        C0D40.LIZ(this.g, "onContextAttached", new JSONObject());
    }

    @Override // X.C2346431GmM, X.InterfaceC2346611Gme
    public void onRoomStatusChanged(ECRoomState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        super.onRoomStatusChanged(state);
        LJJJJI(state);
        LJJJLIIL("onRoomStatusChanged");
        LJJJJLI(new ALambdaS935S0100000_51(state, 112));
        if (LJJJJZI(state)) {
            C0D40.LIZ(this.g, "onRoomStatusChanged", ECRoomStateKt.toJSONObject(state));
        }
    }

    @Override // X.C2346431GmM, X.InterfaceC2346611Gme
    public void onSpecificViewAttached(String viewClassName) throws JSONException {
        Intrinsics.checkNotNullParameter(viewClassName, "viewClassName");
        super.onSpecificViewAttached(viewClassName);
        LJJJLIIL("onSpecificViewAttached");
        LJJJJLI(new ALambdaS100S1000000_51(viewClassName, 0));
        String str = this.g;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("viewClassName", viewClassName);
        C0D40.LIZ(str, "onSpecificViewAttached", jSONObject);
    }

    @Override // X.C2346431GmM, X.InterfaceC2346611Gme
    public void onSpecificWidgetLoadFinished(String widgetClassName) throws JSONException {
        Intrinsics.checkNotNullParameter(widgetClassName, "widgetClassName");
        super.onSpecificWidgetLoadFinished(widgetClassName);
        LJJJLIIL("onSpecificWidgetLoadFinished");
        LJJJJLI(new ALambdaS100S1000000_51(widgetClassName, 1));
        String str = this.g;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("widgetClassName", widgetClassName);
        C0D40.LIZ(str, "onSpecificWidgetLoadFinished", jSONObject);
    }

    @Override // X.C2346431GmM, X.InterfaceC2346611Gme
    public void LIZJ(C0ZNH eventHub) {
        Intrinsics.checkNotNullParameter(eventHub, "eventHub");
        super.LIZJ(eventHub);
        if (this.f6852m.LIZ.isInitialized()) {
            if (!Intrinsics.areEqual(eventHub.getPlaying().getValue(), this.f6852m.LIZ.getValue().getValue())) {
                this.f6852m.LIZ.getValue().setValue(eventHub.getPlaying().getValue());
            }
            if (LIZIZ() instanceof LifecycleOwner) {
                MutableLiveData<Boolean> playing = eventHub.getPlaying();
                Object objLIZIZ = LIZIZ();
                Intrinsics.checkNotNull(objLIZIZ, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                playing.observe((LifecycleOwner) objLIZIZ, new AObjectS184S0100000_49(this, 9));
            }
        }
        LJJJLIIL("onRoomEventHubAttached");
        LJJJJLI(new ALambdaS935S0100000_51(eventHub, 111));
        C0D40.LIZ(this.g, "onRoomEventHubAttached", new JSONObject());
    }

    @Override // X.C2346431GmM, X.InterfaceC2346611Gme
    public void LJFF(C0ZNI eventHub) {
        Intrinsics.checkNotNullParameter(eventHub, "eventHub");
        super.LJFF(eventHub);
        if (this.f6852m.LIZ.isInitialized()) {
            if (!Intrinsics.areEqual(eventHub.getPlaying().getValue(), this.f6852m.LIZ.getValue().getValue())) {
                this.f6852m.LIZ.getValue().setValue(eventHub.getPlaying().getValue());
            }
            if (LIZIZ() instanceof LifecycleOwner) {
                MutableLiveData<Boolean> playing = eventHub.getPlaying();
                Object objLIZIZ = LIZIZ();
                Intrinsics.checkNotNull(objLIZIZ, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                playing.observe((LifecycleOwner) objLIZIZ, new AObjectS184S0100000_49(this, 10));
            }
        }
        LJJJLIIL("onVideoEventHubAttached");
        LJJJJLI(new ALambdaS935S0100000_51(eventHub, 113));
        C0D40.LIZ(this.g, "onVideoEventHubAttached", new JSONObject());
    }

    private final void LJJJJI(ECRoomState roomState) {
        Context contextLIZIZ;
        C0OXK c0oxk;
        C2271271DoQ c2271271DoQ = ControllerCenter.LIZ;
        if (LJIIL()) {
            contextLIZIZ = LIZIZ();
        } else {
            contextLIZIZ = null;
        }
        Intrinsics.checkNotNullParameter(roomState, "roomState");
        ControllerCenter.LIZJ = roomState.getRoomId();
        if (ECAppInfoService.INSTANCE.isSaas() || !ECLiveABUtils.INSTANCE.getFIX_CONTROLLER_STATE()) {
            String uniqueKey = roomState.getRoomUniqueKey();
            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            ControllerCenter.LIZLLL = uniqueKey;
        }
        if (contextLIZIZ != null) {
            C2271281DoR c2271281DoR = (C2271281DoR) ((LinkedHashMap) ControllerCenter.LIZIZ).get(Integer.valueOf(contextLIZIZ.hashCode()));
            if (c2271281DoR != null && (c0oxk = c2271281DoR.LIZLLL) != null && !Intrinsics.areEqual(c0oxk.LJ, roomState.getRoomId())) {
                c0oxk.LJ = roomState.getRoomId();
                if (C624480OUp.LIZ(roomState)) {
                    String str = c0oxk.LJFF;
                    if (str != null) {
                        if (!Intrinsics.areEqual(str, roomState.getRoomId())) {
                            c0oxk.LJI = false;
                            c0oxk.LIZ = roomState.getEnterRoomParams();
                            c0oxk.LIZJ = null;
                            c0oxk.LIZLLL = null;
                        } else {
                            c0oxk.LJI = true;
                            c0oxk.LIZ = c0oxk.LIZIZ;
                            c0oxk.LIZJ = null;
                            c0oxk.LIZLLL = null;
                        }
                    } else {
                        c0oxk.LJI = true;
                        c0oxk.LIZ = roomState.getEnterRoomParams();
                        c0oxk.LIZJ = null;
                        c0oxk.LIZLLL = null;
                    }
                    if (c0oxk.LIZIZ == null) {
                        c0oxk.LIZIZ = roomState.getEnterRoomParams();
                    }
                }
                if (c0oxk.LJI) {
                    c0oxk.LJFF = roomState.getRoomId();
                }
            }
        }
        LJIIZILJ(roomState);
        this.A = true;
        LJJIIJ().LIZIZ(roomState);
        this.l = LJIL(this, roomState);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void LJJJJJL(java.lang.String r10) {
        /*
            r9 = this;
            int r8 = r9.hashCode()
            r0 = 0
            java.lang.Thread r1 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.currentThread()     // Catch: java.lang.Exception -> L6f
            java.lang.StackTraceElement[] r2 = r1.getStackTrace()     // Catch: java.lang.Exception -> L6f
            r1 = 9
            r3 = r2[r1]     // Catch: java.lang.Exception -> L6f
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L6f
            r2.<init>()     // Catch: java.lang.Exception -> L6f
            java.lang.String r1 = r3.getClassName()     // Catch: java.lang.Exception -> L6f
            r2.append(r1)     // Catch: java.lang.Exception -> L6f
            r1 = 35
            r2.append(r1)     // Catch: java.lang.Exception -> L6f
            java.lang.String r1 = r3.getMethodName()     // Catch: java.lang.Exception -> L6f
            r2.append(r1)     // Catch: java.lang.Exception -> L6f
            java.lang.String r7 = r2.toString()     // Catch: java.lang.Exception -> L6f
            com.bytedance.android.ec.adapter.api.state.ECRoomState r1 = r9.LJII()     // Catch: java.lang.Exception -> L6b
            java.lang.String r5 = r1.getRoomId()     // Catch: java.lang.Exception -> L6b
            com.bytedance.android.ec.adapter.api.state.ECRoomState r1 = r9.LJII()     // Catch: java.lang.Exception -> L68
            long r1 = r1.getEpisodeId()     // Catch: java.lang.Exception -> L68
            java.lang.String r4 = java.lang.String.valueOf(r1)     // Catch: java.lang.Exception -> L68
            X.1GmK r1 = r9.E     // Catch: java.lang.Exception -> L74
            if (r1 == 0) goto L51
            X.06eo r1 = r1.pl1()     // Catch: java.lang.Exception -> L74
            if (r1 == 0) goto L51
            java.lang.Object r0 = r1.getValue()     // Catch: java.lang.Exception -> L74
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L74
        L51:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)     // Catch: java.lang.Exception -> L74
            if (r0 != 0) goto L80
            X.1GmK r0 = r9.E     // Catch: java.lang.Exception -> L74
            if (r0 == 0) goto L80
            X.06eo r0 = r0.pl1()     // Catch: java.lang.Exception -> L74
            if (r0 == 0) goto L80
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> L74
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L74
            goto L80
        L68:
            r6 = move-exception
            r4 = r0
            goto L75
        L6b:
            r6 = move-exception
            r4 = r0
            r5 = r4
            goto L75
        L6f:
            r6 = move-exception
            r5 = r0
            r4 = r0
            r7 = r5
            goto L75
        L74:
            r6 = move-exception
        L75:
            java.lang.String r3 = "c.b.a.li.liv.r.con2.rea46"
            java.lang.String r2 = "ldei"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r3, r2, r1, r0)
        L80:
            java.lang.String r0 = "onDestroy"
            kotlin.jvm.internal.Intrinsics.areEqual(r0, r10)
            X.1E82 r3 = new X.1E82
            r3.<init>()
            java.lang.String r2 = "null"
            if (r7 != 0) goto L8f
            r7 = r2
        L8f:
            java.lang.String r0 = "c_where"
            r3.LIZLLL(r0, r7)
            java.lang.String r0 = "method"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "c_method"
            r3.LIZLLL(r0, r10)
            java.lang.String r1 = java.lang.String.valueOf(r8)
            java.lang.String r0 = "hashCode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "c_hash_code"
            r3.LIZLLL(r0, r1)
            if (r5 != 0) goto Laf
            r5 = r2
        Laf:
            java.lang.String r0 = "c_room_id"
            r3.LIZLLL(r0, r5)
            if (r4 != 0) goto Lb7
            r4 = r2
        Lb7:
            java.lang.String r0 = "c_episode_id"
            r3.LIZLLL(r0, r4)
            r3.LJII()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.room.controller.RealRoomController.LJJJJJL(java.lang.String):void");
    }

    public final void LJJJJLL(String contentType, InterfaceC2344321Gix observer) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.q.LJJJJJ(contentType, observer);
    }

    public final void LJJJLL(String contentType, InterfaceC2344321Gix observer) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.q.LJJJJLI(contentType, observer);
    }

    @Override // X.C2346431GmM, X.InterfaceC2346611Gme
    public void onLiveFinished(Context context, ECRoomState eCRoomState) {
        super.onLiveFinished(context, eCRoomState);
        if (eCRoomState != null) {
            LJJJJI(eCRoomState);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLiveFinished roomId: ");
        sb.append(this.g);
        ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "RealRoomController", false);
        LJJJLIIL("onLiveFinished");
        LJJJJLI(new ALambdaS523S0200000_51(context, eCRoomState, 10));
        if (LJJJJZI(eCRoomState)) {
            C0D40.LIZ(this.g, "onLiveFinished", ECRoomStateKt.toJSONObject(eCRoomState));
        }
        LJJIFFI();
        LJJJJL();
    }

    public static final LiveRoomParams LJIL(RealRoomController realRoomController, ECRoomState eCRoomState) {
        ECRoomState eCRoomStateLJII = eCRoomState;
        if (eCRoomStateLJII == null && (!realRoomController.LJIILJJIL() || (eCRoomStateLJII = realRoomController.LJII()) == null)) {
            return null;
        }
        BaseParams baseParams = BaseParams.INSTANCE;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(LiveRoomParams.class);
        String str = realRoomController.h;
        ALambdaS880S0100000_49 aLambdaS880S0100000_49 = new ALambdaS880S0100000_49(realRoomController, 91);
        C0OV6 roomContextController = realRoomController.o;
        Intrinsics.checkNotNullParameter(roomContextController, "roomContextController");
        return (LiveRoomParams) baseParams.buildParams(orCreateKotlinClass, new LiveRoomParamsFactory(str, eCRoomStateLJII, aLambdaS880S0100000_49, ControllerCenter.LIZIZ(roomContextController).LIZ(), realRoomController.x.LJJIL(), new ALambdaS882S0100000_51(realRoomController, BuildConfig.VERSION_CODE), new ALambdaS882S0100000_51(realRoomController, 122), new ALambdaS882S0100000_51(realRoomController, 123), new ALambdaS882S0100000_51(realRoomController, 124), new ALambdaS882S0100000_51(realRoomController, 125), new ALambdaS845S0100000_14(realRoomController, 188), C0OTZ.LIZ(realRoomController.o), new ALambdaS882S0100000_51(realRoomController, 126)));
    }

    @Override // X.C2346431GmM, X.InterfaceC2346611Gme
    public void onSpecificBehaviorUnload(final String behaviorClassName, final boolean z, final boolean z2) throws JSONException {
        Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
        super.onSpecificBehaviorUnload(behaviorClassName, z, z2);
        LJJJLIIL("onSpecificBehaviorUnload");
        LJJJJLI(new Function1<InterfaceC2346611Gme, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.room.controller.RealRoomController.onSpecificBehaviorUnload.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2346611Gme interfaceC2346611Gme) {
                InterfaceC2346611Gme performSubControllers = interfaceC2346611Gme;
                Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
                performSubControllers.onSpecificBehaviorUnload(behaviorClassName, z, z2);
                return Unit.INSTANCE;
            }
        });
        String str = this.g;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("behaviorClassName", behaviorClassName);
        jSONObject.put("isFold", z);
        jSONObject.put("isFromMsg", z2);
        C0D40.LIZ(str, "onSpecificBehaviorUnload", jSONObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0OVZ, java.lang.Object] */
    public RealRoomController(String roomId, String uniqueKey, LiveRoomProvider.ECProviderSource env) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(env, "env");
        this.g = roomId;
        this.h = uniqueKey;
        this.i = env;
        final RealRoomController$roomResources$1 realRoomController$roomResources$1 = new RealRoomController$roomResources$1(this);
        this.f6852m = realRoomController$roomResources$1;
        InterfaceC625350OXy interfaceC625350OXy = new InterfaceC625350OXy() { // from class: X.0OY0
            @Override // X.InterfaceC625350OXy
            public final C0OV6 LIZIZ() {
                return this.LIZ.LJJII();
            }

            @Override // X.InterfaceC625350OXy
            public final EntryController LIZJ() {
                return this.LIZ.LJJIIJZLJL();
            }

            @Override // X.InterfaceC625350OXy
            public final EntryController LIZLLL() {
                return this.LIZ.LJJIIJZLJL();
            }

            @Override // X.InterfaceC625350OXy
            public final C623400OQl LJIIJJI() {
                C623400OQl c623400OQl = C623480OQt.LIZ;
                Intrinsics.checkNotNullExpressionValue(c623400OQl, "getInstance(...)");
                return c623400OQl;
            }

            @Override // X.InterfaceC625350OXy
            public final EntryController LJIIL() {
                return this.LIZ.LJJIIJZLJL();
            }

            @Override // X.InterfaceC625350OXy
            public final String LIZ() {
                return this.LIZ.LJJII().LJJIIZI();
            }

            @Override // X.InterfaceC625350OXy
            public final InterfaceC624380OUf LJIIJ() {
                return this.LIZ.LJJIJIIJIL().LJJJI();
            }

            @Override // X.InterfaceC625350OXy
            public final boolean LJIILIIL() {
                return this.LIZ.LJJIIJZLJL().LJLJLLL();
            }

            @Override // X.InterfaceC625350OXy
            public final Context getContext() {
                return this.LIZ.f6852m.context();
            }

            @Override // X.InterfaceC625350OXy
            public final boolean isAnchor() {
                return this.LIZ.LJJII().LJJL();
            }

            @Override // X.InterfaceC625350OXy
            public final String roomId() {
                return this.LIZ.LJJII().LJJJJJL();
            }

            @Override // X.InterfaceC625350OXy
            public final C0OWP LJI() {
                if (!this.LIZ.LJIILIIL()) {
                    return null;
                }
                return this.LIZ.f6852m.LJFF();
            }

            @Override // X.InterfaceC625350OXy
            public final C624550OUw getLiveRoomInfo() {
                return new C624550OUw(this.LIZ.f6852m.LJII(), LIZIZ());
            }

            @Override // X.InterfaceC625350OXy
            public final ECRoomState getRoomState() {
                if (!this.LIZ.LJIILJJIL()) {
                    return null;
                }
                return this.LIZ.f6852m.LJ();
            }

            @Override // X.InterfaceC625350OXy
            public final InterfaceC624410OUi LJ(String str) {
                if (str != null && str.length() != 0 && !Intrinsics.areEqual(str, roomId())) {
                    return null;
                }
                return this.LIZ.LJJIIZ().LJJJJI();
            }

            @Override // X.InterfaceC625350OXy
            public final C0OUZ LJFF(String str) {
                if (str != null && str.length() != 0 && !Intrinsics.areEqual(str, roomId())) {
                    return null;
                }
                return this.LIZ.LJJIIZ().LJJJIL();
            }

            @Override // X.InterfaceC625350OXy
            public final C0OUY LJIIIIZZ(String str) {
                if (str != null && str.length() != 0 && !Intrinsics.areEqual(str, roomId())) {
                    return null;
                }
                return this.LIZ.LJJIIZ().LJJJJ();
            }

            @Override // X.InterfaceC625350OXy
            public final C0OWG LJIIIZ(String str) {
                if (str != null && str.length() != 0 && !Intrinsics.areEqual(str, roomId())) {
                    return null;
                }
                return this.LIZ.LJJIJL().LJLIIIL();
            }

            @Override // X.InterfaceC625350OXy
            public final InterfaceC2346371GmG LJII(String str) {
                Object next;
                Iterator<T> it = this.LIZ.LJJIJL().LJJLIL().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        C0OY4 c0oy4 = (C0OY4) next;
                        if (str == null || str.length() == 0) {
                            if (c0oy4.LIZLLL) {
                                break;
                            }
                            if (str == null) {
                                continue;
                            }
                        }
                        if (str.length() != 0 && Intrinsics.areEqual(str, c0oy4.LIZJ)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C0OY4 c0oy42 = (C0OY4) next;
                if (c0oy42 == null) {
                    return null;
                }
                return c0oy42.LIZIZ;
            }

            @Override // X.InterfaceC625350OXy
            public final C0OV4 LJIILJJIL(String str) {
                Object next;
                Iterator<T> it = this.LIZ.LJJIJL().LJJLIL().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        C0OY4 c0oy4 = (C0OY4) next;
                        if (str == null || str.length() == 0) {
                            if (c0oy4.LIZLLL) {
                                break;
                            }
                            if (str == null) {
                                continue;
                            }
                        }
                        if (str.length() != 0 && Intrinsics.areEqual(str, c0oy4.LIZJ)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C0OY4 c0oy42 = (C0OY4) next;
                if (c0oy42 == null) {
                    return null;
                }
                return c0oy42.LIZ;
            }
        };
        LinkedList<InterfaceC2346611Gme> linkedList = new LinkedList<>();
        this.n = linkedList;
        C0OV6 c0ov6 = new C0OV6(realRoomController$roomResources$1);
        linkedList.add(c0ov6);
        this.o = c0ov6;
        C2344251Giq c2344251Giq = new C2344251Giq(realRoomController$roomResources$1, interfaceC625350OXy);
        linkedList.add(c2344251Giq);
        this.p = c2344251Giq;
        MessageV2Controller messageV2Controller = new MessageV2Controller(realRoomController$roomResources$1, interfaceC625350OXy);
        linkedList.add(messageV2Controller);
        this.q = messageV2Controller;
        C2345771GlI c2345771GlI = new C2345771GlI(realRoomController$roomResources$1);
        if (!c2345771GlI.LJIL()) {
            linkedList.add(c2345771GlI);
        }
        this.r = c2345771GlI;
        FlashController flashController = new FlashController(realRoomController$roomResources$1);
        linkedList.add(flashController);
        this.s = flashController;
        C0OUN c0oun = new C0OUN(realRoomController$roomResources$1);
        linkedList.add(c0oun);
        this.f6853t = c0oun;
        PromotionListController promotionListController = new PromotionListController(realRoomController$roomResources$1);
        if (!promotionListController.LJIL()) {
            linkedList.add(promotionListController);
        }
        this.u = promotionListController;
        C624240OTr c624240OTr = new C624240OTr(realRoomController$roomResources$1);
        if (!c624240OTr.LJIL()) {
            linkedList.add(c624240OTr);
        }
        this.v = c624240OTr;
        EntryController entryController = new EntryController(realRoomController$roomResources$1);
        linkedList.add(entryController);
        this.w = entryController;
        ExtraController extraController = new ExtraController(realRoomController$roomResources$1);
        linkedList.add(extraController);
        this.x = extraController;
        ?? r0 = new C0OXR(realRoomController$roomResources$1) { // from class: X.0OVZ
            @Override // X.C0OXR, X.InterfaceC2346611Gme
            public void onEnterRoomPrepared() throws JSONException {
                ILigoEventSource iLigoEventSourceWithCustomEventSource;
                super.onEnterRoomPrepared();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("anchorId", LJJII());
                jSONObject.put("roomId", LJJIIJZLJL());
                Lazy<C0OTT> lazy = LiveEventCenter.LIZIZ;
                C0OOI.LIZ().sendEvent("enter_room", jSONObject);
                ILigoStrategyService iLigoStrategyService = (ILigoStrategyService) ECSdk.INSTANCE.getService(ILigoStrategyService.class);
                if (iLigoStrategyService != null && (iLigoEventSourceWithCustomEventSource = iLigoStrategyService.withCustomEventSource("live")) != null) {
                    iLigoEventSourceWithCustomEventSource.sendEvent("enter_room", jSONObject);
                }
            }

            @Override // X.C0OXR, X.InterfaceC2346611Gme
            public void onExitRoom() throws JSONException {
                ILigoEventSource iLigoEventSourceWithCustomEventSource;
                super.onExitRoom();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("anchorId", LJJII());
                jSONObject.put("roomId", LJJIIJZLJL());
                Lazy<C0OTT> lazy = LiveEventCenter.LIZIZ;
                C0OOI.LIZ().sendEvent("exit_room", jSONObject);
                ILigoStrategyService iLigoStrategyService = (ILigoStrategyService) ECSdk.INSTANCE.getService(ILigoStrategyService.class);
                if (iLigoStrategyService != null && (iLigoEventSourceWithCustomEventSource = iLigoStrategyService.withCustomEventSource("live")) != null) {
                    iLigoEventSourceWithCustomEventSource.sendEvent("exit_room", jSONObject);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(realRoomController$roomResources$1);
                Intrinsics.checkNotNullParameter(realRoomController$roomResources$1, "roomResources");
            }
        };
        linkedList.add(r0);
        this.y = r0;
        PreviewClickEntryController previewClickEntryController = new PreviewClickEntryController(realRoomController$roomResources$1);
        linkedList.add(previewClickEntryController);
        this.z = previewClickEntryController;
        this.F = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(28));
        this.G = new ArrayList();
        Object liveSettingValue = EComABUtils.getLiveSettingValue("live_tool_bar_load_opt", Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(liveSettingValue, "getLiveSettingValue(...)");
        this.H = ((Boolean) liveSettingValue).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init roomId=");
        sb.append(roomId);
        ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "RealRoomController", false);
    }

    @Override // X.C2346431GmM, X.InterfaceC2346611Gme
    public void onSpecificBehaviorLoad(final String behaviorClassName, final boolean z, final boolean z2, final String extraData) throws JSONException {
        Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        super.onSpecificBehaviorLoad(behaviorClassName, z, z2, extraData);
        LJJJLIIL("onSpecificBehaviorLoad");
        LJJJJLI(new Function1<InterfaceC2346611Gme, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.room.controller.RealRoomController.onSpecificBehaviorLoad.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2346611Gme interfaceC2346611Gme) {
                InterfaceC2346611Gme performSubControllers = interfaceC2346611Gme;
                Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
                performSubControllers.onSpecificBehaviorLoad(behaviorClassName, z, z2, extraData);
                return Unit.INSTANCE;
            }
        });
        String str = this.g;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("behaviorClassName", behaviorClassName);
        jSONObject.put("isFold", z);
        jSONObject.put("isFromMsg", z2);
        jSONObject.put("extraData", extraData);
        C0D40.LIZ(str, "onSpecificBehaviorLoad", jSONObject);
    }
}
