package com.ss.android.ugc.aweme.search.intermediate.dynamic.ability;

import X.AbstractC892640YtH;
import X.C1167280gN9;
import X.C1167880gO7;
import X.C1168500gP7;
import X.C1168620gPJ;
import X.C1169150gQA;
import X.C1169230gQI;
import X.C1169240gQJ;
import X.C777110UTq;
import X.C893960YvP;
import X.InterfaceC889820Yoj;
import Y.ACallableS121S0200000_26;
import Y.AObjectS164S0100000_26;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchIntermediateComponentLoadedAbility extends AbstractC892640YtH {
    public boolean i;
    public final String c = "SearchIntermediateComponentLoadedAbility";
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 915));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 914));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 916));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 917));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 918));
    public final AObjectS164S0100000_26 j = new AObjectS164S0100000_26(this, 165);

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return this.c;
    }

    public final FragmentActivity LJIILL() {
        return (FragmentActivity) this.d.getValue();
    }

    public final SearchEnterParam LJIILLIIL() {
        return (SearchEnterParam) this.g.getValue();
    }

    @Override // X.AbstractC892640YtH
    public final void LJIILIIL() {
        super.LJIILIIL();
        EventBusWrapper.unregister(this);
        ((ArrayList) C1169150gQA.LIZ).remove(Long.valueOf(((Number) this.e.getValue()).longValue()));
        SearchAdvanceNetRequestPresenter.LIZ.removeObserver(this.j);
        C1167280gN9.LIZLLL.removeObserver(this.j);
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJ(C893960YvP cardData) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        this.b = cardData;
        EventBusWrapper.register(this);
        ((ArrayList) C1169150gQA.LIZ).add(Long.valueOf(((Number) this.e.getValue()).longValue()));
    }

    public final void LJIJ(C1167880gO7 c1167880gO7) {
        C1169230gQI c1169230gQILIZIZ;
        C1169230gQI c1169230gQILIZIZ2;
        C1169230gQI c1169230gQILIZIZ3;
        C1169230gQI c1169230gQILIZIZ4;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", c1167880gO7.LIZ);
        jSONObject.put("response", c1167880gO7.LIZIZ);
        int i = C777110UTq.LIZ[c1167880gO7.LIZLLL.ordinal()];
        if (i != 1) {
            if (i == 2) {
                C1169240gQJ c1169240gQJ = (C1169240gQJ) this.h.getValue();
                if (c1169240gQJ != null && (c1169230gQILIZIZ4 = c1169240gQJ.LIZIZ()) != null) {
                    c1169230gQILIZIZ4.LJIIJ(Long.valueOf(System.currentTimeMillis()));
                }
                InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
                if (interfaceC889820YojLJIIJ != null) {
                    interfaceC889820YojLJIIJ.sendEvent("postHistoryExtraInfo", jSONObject);
                }
                C1169240gQJ c1169240gQJ2 = (C1169240gQJ) this.h.getValue();
                if (c1169240gQJ2 != null && (c1169230gQILIZIZ3 = c1169240gQJ2.LIZIZ()) != null) {
                    c1169230gQILIZIZ3.LJIIJJI(Long.valueOf(System.currentTimeMillis()));
                    return;
                }
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!C1168620gPJ.LIZ(LJIILL())) {
            C1168500gP7.LJ(jSONObject, LJIILLIIL(), c1167880gO7);
            C1169240gQJ c1169240gQJ3 = (C1169240gQJ) this.h.getValue();
            if (c1169240gQJ3 != null && (c1169230gQILIZIZ2 = c1169240gQJ3.LIZIZ()) != null) {
                c1169230gQILIZIZ2.LJ(Long.valueOf(System.currentTimeMillis()));
            }
            InterfaceC889820Yoj interfaceC889820YojLJIIJ2 = LJIIJ();
            if (interfaceC889820YojLJIIJ2 != null) {
                interfaceC889820YojLJIIJ2.sendEvent("postGuessSearchData", jSONObject);
            }
            C1169240gQJ c1169240gQJ4 = (C1169240gQJ) this.h.getValue();
            if (c1169240gQJ4 != null && (c1169230gQILIZIZ = c1169240gQJ4.LIZIZ()) != null) {
                c1169230gQILIZIZ.LJFF(Long.valueOf(System.currentTimeMillis()));
            }
        }
        Task.callInBackground(new ACallableS121S0200000_26(c1167880gO7, this, 7));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c A[PHI: r1
      0x001c: PHI (r1v7 java.lang.String) = (r1v1 java.lang.String), (r1v8 java.lang.String) binds: [B:7:0x001a, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onComponentLoaded(X.C1169310gQQ r5) throws org.json.JSONException {
        /*
            r4 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            org.json.JSONObject r1 = r5.LIZ
            java.lang.String r0 = "data"
            org.json.JSONObject r3 = r1.optJSONObject(r0)
            java.lang.String r2 = ""
            if (r3 == 0) goto L19
            java.lang.String r0 = "containerID"
            java.lang.String r1 = r3.optString(r0)
            if (r1 != 0) goto L1c
        L19:
            r1 = r2
            if (r3 == 0) goto L25
        L1c:
            java.lang.String r0 = "compName"
            java.lang.String r0 = r3.optString(r0)
            if (r0 == 0) goto L25
            r2 = r0
        L25:
            X.0YvP r0 = r4.b
            if (r0 == 0) goto Lad
            com.bytedance.android.anniex.model.AnnieXLynxModel r0 = r0.LIZ
            if (r0 == 0) goto Lad
            java.lang.String r0 = r0.getSessionId()
        L31:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L66
            int r1 = r2.hashCode()
            r0 = 910705936(0x36484510, float:2.9842522E-6)
            if (r1 == r0) goto L8f
            r0 = 926934164(0x373fe494, float:1.1437707E-5)
            if (r1 == r0) goto L6f
            r0 = 1135889394(0x43b44bf2, float:360.59332)
            if (r1 != r0) goto L66
            java.lang.String r0 = "poi_toast"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L66
            r1 = 1
            r4.i = r1
            com.ss.android.ugc.aweme.helper.MiddlePageStatus r0 = X.C1178660gfV.LIZ
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r4.LJIILLIIL()
            boolean r0 = X.C1178660gfV.LIZ(r0)
            if (r0 == 0) goto L67
            com.ss.android.ugc.aweme.helper.MiddlePageStatus r0 = com.ss.android.ugc.aweme.helper.MiddlePageStatus.COMPONENT_LOADED
            X.C1178660gfV.LIZJ(r0)
        L66:
            return
        L67:
            java.lang.String r0 = X.C1169150gQA.LIZIZ
            if (r0 == 0) goto L66
            X.C1169150gQA.LIZ(r0, r1)
            return
        L6f:
            java.lang.String r0 = "history"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L66
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<X.0gO7> r0 = X.C1167280gN9.LIZLLL
            java.lang.Object r0 = r0.getValue()
            X.0gO7 r0 = (X.C1167880gO7) r0
            if (r0 != 0) goto Laf
            androidx.fragment.app.FragmentActivity r2 = r4.LJIILL()
            if (r2 == 0) goto L66
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<X.0gO7> r1 = X.C1167280gN9.LIZLLL
            Y.AObjectS164S0100000_26 r0 = r4.j
            r1.observe(r2, r0)
            return
        L8f:
            java.lang.String r0 = "guess_search"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L66
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<X.0gO7> r2 = com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter.LIZ
            java.lang.Object r0 = r2.getValue()
            X.0gO7 r0 = (X.C1167880gO7) r0
            if (r0 != 0) goto Lb3
            androidx.fragment.app.FragmentActivity r1 = r4.LJIILL()
            if (r1 == 0) goto L66
            Y.AObjectS164S0100000_26 r0 = r4.j
            r2.observe(r1, r0)
            return
        Lad:
            r0 = 0
            goto L31
        Laf:
            r4.LJIJ(r0)
            return
        Lb3:
            r4.LJIJ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.intermediate.dynamic.ability.SearchIntermediateComponentLoadedAbility.onComponentLoaded(X.0gQQ):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPushPoiToastEvent(com.ss.android.ugc.aweme.search.event.PushSearchPoiToastEvent r7) throws org.json.JSONException {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            kotlin.Lazy r0 = r6.f
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel r0 = (com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel) r0
            if (r0 == 0) goto L24
            boolean r0 = r0.Bl1()
            r1 = 1
            if (r0 != r1) goto L24
        L16:
            X.0Yoj r0 = r6.LJIIJ()
            if (r0 == 0) goto L7d
            boolean r0 = r6.i
            if (r0 == 0) goto L7d
            if (r1 == 0) goto L7d
            r5 = 0
            goto L26
        L24:
            r1 = 0
            goto L16
        L26:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L5b
            java.lang.String r0 = r7.LIZ     // Catch: java.lang.Exception -> L5b
            r1.<init>(r0)     // Catch: java.lang.Exception -> L5b
            X.0Yoj r3 = r6.LJIIJ()
            if (r3 == 0) goto L49
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r0 = "response"
            r2.put(r0, r1)
            boolean r1 = r7.LIZIZ
            java.lang.String r0 = "fromCache"
            r2.put(r0, r1)
            java.lang.String r0 = "postPoiToastData"
            r3.sendEvent(r0, r2)
        L49:
            com.ss.android.ugc.aweme.helper.MiddlePageStatus r0 = X.C1178660gfV.LIZ
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r6.LJIILLIIL()
            boolean r0 = X.C1178660gfV.LIZ(r0)
            if (r0 == 0) goto L58
            X.C1178660gfV.LIZJ = r5
            return
        L58:
            X.C1169150gQA.LIZIZ = r5
            return
        L5b:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sea.int7.dy.abi.sea316"
            java.lang.String r2 = "opuspoitoae"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            boolean r0 = r7.LIZIZ
            if (r0 == 0) goto L79
            com.ss.android.ugc.aweme.helper.MiddlePageStatus r0 = X.C1178660gfV.LIZ
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r6.LJIILLIIL()
            boolean r0 = X.C1178660gfV.LIZ(r0)
            if (r0 == 0) goto L7a
            X.C1178660gfV.LIZJ = r5
        L79:
            return
        L7a:
            X.C1169150gQA.LIZIZ = r5
            return
        L7d:
            com.ss.android.ugc.aweme.helper.MiddlePageStatus r0 = X.C1178660gfV.LIZ
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r6.LJIILLIIL()
            boolean r0 = X.C1178660gfV.LIZ(r0)
            if (r0 != 0) goto L8e
            java.lang.String r0 = r7.LIZ
            X.C1169150gQA.LIZIZ(r0)
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.intermediate.dynamic.ability.SearchIntermediateComponentLoadedAbility.onPushPoiToastEvent(com.ss.android.ugc.aweme.search.event.PushSearchPoiToastEvent):void");
    }
}
