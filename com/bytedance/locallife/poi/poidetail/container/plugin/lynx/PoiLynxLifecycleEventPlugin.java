package com.bytedance.locallife.poi.poidetail.container.plugin.lynx;

import X.C1906380zbF;
import X.C1913900znN;
import X.ViewTreeObserverOnWindowFocusChangeListenerC1914450zoG;
import Y.AObserverS261S0100000_31;
import Y.AObserverS267S0100000_37;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.ReadableMapImpl;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.lynx.PoiLynxLifecycleEventPlugin;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class PoiLynxLifecycleEventPlugin extends PoiDetailBizContainerPlugin {
    public String d = "half_page";
    public final ViewTreeObserverOnWindowFocusChangeListenerC1914450zoG e = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: X.0zoG
        @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
        public final void onWindowFocusChanged(boolean z) throws JSONException {
            String str;
            PoiLynxLifecycleEventPlugin poiLynxLifecycleEventPlugin = this.a;
            if (z) {
                str = "onAppear";
            } else {
                str = "onDisappear";
            }
            poiLynxLifecycleEventPlugin.LJJIIJZLJL(str, "window_focus");
        }
    };

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILJJIL(C1906380zbF lifeData) throws JSONException {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJJIIJZLJL("onDisappear", "page_lifecycle");
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILL(C1906380zbF lifeData) throws JSONException {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJJIIJZLJL("onAppear", "page_lifecycle");
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        View view;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF != null && (view = ditoFragmentLJFF.getView()) != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnWindowFocusChangeListener(this.e);
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIJ(C1906380zbF lifeData) {
        View view;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF != null && (view = ditoFragmentLJFF.getView()) != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnWindowFocusChangeListener(this.e);
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        C1913900znN c1913900znN;
        DitoFragment ditoFragmentLJFF;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        Object obj = LJI().A.get("PoiDetailNewPageParams");
        if ((obj instanceof C1913900znN) && (c1913900znN = (C1913900znN) obj) != null && 1 == c1913900znN.LIZ && (ditoFragmentLJFF = LJFF()) != null) {
            LJI().g.LJJJJI().observe(ditoFragmentLJFF, new AObserverS267S0100000_37(this, 150));
            LJI().g.LJJJJ().observe(ditoFragmentLJFF, new AObserverS267S0100000_37(this, 151));
            LJI().g.LJJJJIZL().observe(ditoFragmentLJFF, new AObserverS261S0100000_31(this, 19));
        }
    }

    public final void LJJIIZ(String str) {
        String str2;
        if (!Intrinsics.areEqual(str, this.d)) {
            this.d = str;
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            PoiBundle poiBundleLJIJJLI = LJIJJLI();
            String str3 = null;
            if (poiBundleLJIJJLI != null) {
                str3 = poiBundleLJIJJLI.sessionId;
            }
            String str4 = "";
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("session_id", str3);
            jSONObject.put("type", str);
            EventCenter.enqueueEvent(new Event("poi_detail_ng_page_state_change", jCurrentTimeMillis, new ReadableMapImpl(jSONObject)));
            MutableLiveData mutableLiveDataLJJJJZI = LJ().LJJJJZI(1, "poi_detail_ng_page_state_change");
            JSONObject jSONObject2 = new JSONObject();
            try {
                PoiBundle poiBundleLJIJJLI2 = LJIJJLI();
                if (poiBundleLJIJJLI2 != null && (str2 = poiBundleLJIJJLI2.sessionId) != null) {
                    str4 = str2;
                }
                jSONObject2.put("session_id", str4);
                Result.m1866constructorimpl(jSONObject2.put("type", str));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.p.poi.con.plu.ly.poi80", "senquipage", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            mutableLiveDataLJJJJZI.setValue(jSONObject2);
        }
    }

    public final void LJJIIJZLJL(String str, String str2) throws JSONException {
        String str3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        PoiBundle poiBundleLJIJJLI = LJIJJLI();
        String str4 = null;
        if (poiBundleLJIJJLI != null) {
            str4 = poiBundleLJIJJLI.sessionId;
        }
        String str5 = "";
        if (str4 == null) {
            str4 = "";
        }
        jSONObject.put("session_id", str4);
        jSONObject.put("event", str);
        jSONObject.put("type", str2);
        EventCenter.enqueueEvent(new Event("poi_lifecycle_event", jCurrentTimeMillis, new ReadableMapImpl(jSONObject)));
        MutableLiveData mutableLiveDataLJJJJZI = LJ().LJJJJZI(1, "poi_lifecycle_event");
        JSONObject jSONObject2 = new JSONObject();
        try {
            PoiBundle poiBundleLJIJJLI2 = LJIJJLI();
            if (poiBundleLJIJJLI2 != null && (str3 = poiBundleLJIJJLI2.sessionId) != null) {
                str5 = str3;
            }
            jSONObject2.put("session_id", str5);
            jSONObject2.put("event", str);
            Result.m1866constructorimpl(jSONObject2.put("type", str2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.p.poi.con.plu.ly.poi80", "senlif1e", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        mutableLiveDataLJJJJZI.setValue(jSONObject2);
    }
}
