package com.ss.android.ugc.aweme.hotspot.xtab.skylight.component;

import X.C1009330cGO;
import X.C2202071B0g;
import X.C2202281B1b;
import X.C2202311B1e;
import X.C2202441B1r;
import X.C320300CaH;
import X.InterfaceC2202321B1f;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelOptReverse;
import com.ss.android.ugc.aweme.hotspot.ab.HotspotMemoryLeakFixAb;
import com.ss.android.ugc.aweme.hotspot.ab.skylight.HotSpotSkylightCacheOpt;
import com.ss.android.ugc.aweme.hotspot.ab.skylight.HotSpotSkylightPrefetchEventAB;
import com.ss.android.ugc.aweme.hotspot.xtab.skylight.component.SkyLightPreloadComponent;
import com.ss.android.ugc.aweme.hotspot.xtab.skylight.optimize.SkyLightCacheManager;
import com.ss.android.ugc.aweme.hotspot.xtab.view.HotSpotXTabSkyLightView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class SkyLightPreloadComponent implements InterfaceC2202321B1f {
    public final WeakReference<C1009330cGO> LIZ;
    public HunterDynamicData LIZLLL;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 819));
    public final C2202311B1e LIZJ = new JsEventSubscriber() { // from class: X.1B1e
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            SkyLightPreloadComponent skyLightPreloadComponent;
            HunterDynamicData hunterDynamicData;
            HotSpotXTabSkyLightView hotSpotXTabSkyLightView;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            if (((Boolean) HotSpotSkylightPrefetchEventAB.LIZ.getValue()).booleanValue() && (hunterDynamicData = (skyLightPreloadComponent = this.a).LIZLLL) != null && (hotSpotXTabSkyLightView = (HotSpotXTabSkyLightView) skyLightPreloadComponent.LIZIZ.getValue()) != null) {
                hotSpotXTabSkyLightView.LIZIZ(hunterDynamicData);
            }
        }
    };
    public final C2202281B1b LJ = new C2202281B1b(this);

    @Override // X.InterfaceC2202321B1f
    public final void LIZ(boolean z) {
    }

    @Override // X.InterfaceC2202321B1f
    public final void LIZIZ(int i, boolean z) {
    }

    @Override // X.InterfaceC2202321B1f
    public final void LIZLLL(int i, boolean z) {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onCreate() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onPause() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onResume() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onStart() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onStop() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onDestroy() {
        if (HotspotMemoryLeakFixAb.LIZ()) {
            C2202281B1b listener = this.LJ;
            Intrinsics.checkNotNullParameter(listener, "listener");
            ArrayList arrayList = (ArrayList) C2202071B0g.LIZ;
            if (arrayList.contains(listener)) {
                arrayList.remove(listener);
            }
        }
        EventCenter.unregisterJsEventSubscriber("hotspot_tab_request_prefetch_data", this.LIZJ);
    }

    @Override // X.InterfaceC2202321B1f
    public final void LIZJ() {
        Object objCreateFailure;
        C2202441B1r.LIZIZ = System.currentTimeMillis();
        try {
            LJ();
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.xt.sky.com3.SkyLightPreloadComponent", "onSkyLightInit", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SkyLightPreloadError: ");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        }
        EventCenter.registerJsEventSubscriber("hotspot_tab_request_prefetch_data", this.LIZJ);
    }

    public final void LJ() {
        Object objCreateFailure;
        HotSpotXTabSkyLightView hotSpotXTabSkyLightView;
        Lazy lazy = HotSpotSkylightCacheOpt.LIZ;
        if (!HotSpotChannelOptReverse.LIZ() && ((Number) HotSpotSkylightCacheOpt.LIZ.getValue()).intValue() == 1) {
            SkyLightCacheManager.LIZ.getClass();
            String string = ((Keva) SkyLightCacheManager.LIZIZ.getValue()).getString("hotspot_skylight_cache_data", "");
            if (string != null && string.length() != 0) {
                Object obj = null;
                if (0 == 0) {
                    try {
                        objCreateFailure = new JSONObject(string);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.xt.sky.opt.SkyLightCacheManager", "gca", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure)) {
                        obj = objCreateFailure;
                    }
                    JSONObject jSONObject = (JSONObject) obj;
                    if (jSONObject != null && (hotSpotXTabSkyLightView = (HotSpotXTabSkyLightView) this.LIZIZ.getValue()) != null) {
                        HunterDynamicData hunterDynamicData = new HunterDynamicData(null, null, null, null, null, null, null, null, 1023);
                        hunterDynamicData.LIZIZ = jSONObject;
                        hotSpotXTabSkyLightView.LIZIZ(hunterDynamicData);
                    }
                }
            }
        }
        C2202281B1b listener = this.LJ;
        Intrinsics.checkNotNullParameter(listener, "listener");
        ArrayList arrayList = (ArrayList) C2202071B0g.LIZ;
        if (!arrayList.contains(listener)) {
            List<C320300CaH> list = C2202071B0g.LIZIZ;
            if (list != null) {
                listener.LIZ(C2202071B0g.LIZLLL, C2202071B0g.LJ, list);
            }
            Throwable th2 = C2202071B0g.LIZJ;
            if (th2 != null) {
                listener.onError(th2);
            }
            arrayList.add(listener);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1B1e] */
    public SkyLightPreloadComponent(WeakReference<C1009330cGO> weakReference) {
        this.LIZ = weakReference;
    }
}
