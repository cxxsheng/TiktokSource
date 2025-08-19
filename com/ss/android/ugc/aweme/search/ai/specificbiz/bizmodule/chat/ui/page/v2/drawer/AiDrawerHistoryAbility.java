package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.drawer;

import X.AbstractC892640YtH;
import X.C03BU;
import X.C1200530hEm;
import X.C1202560hI3;
import X.C1203740hJx;
import X.C1203850hK8;
import X.C1205010hM0;
import X.C1205020hM1;
import X.C893960YvP;
import X.InterfaceC1205040hM3;
import Y.AObserverS256S0100000_26;
import android.net.Uri;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiTTSViewModel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class AiDrawerHistoryAbility extends AbstractC892640YtH {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 561));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 565));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 562));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 564));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 563));
    public final AObserverS256S0100000_26 h = new AObserverS256S0100000_26(this, 46);
    public final AObserverS256S0100000_26 i = new AObserverS256S0100000_26(this, 47);

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return "AiDrawerHistoryAbility";
    }

    public final C1205020hM1 LJIILLIIL() {
        return (C1205020hM1) this.f.getValue();
    }

    public final Map<String, String> LJIILL() {
        String str;
        String str2;
        InterfaceC1205040hM3 interfaceC1205040hM3;
        C1205020hM1 c1205020hM1LJIILLIIL = LJIILLIIL();
        C1205010hM0 c1205010hM0LJJJLZIJ = null;
        if (c1205020hM1LJIILLIIL != null && (interfaceC1205040hM3 = c1205020hM1LJIILLIIL.a) != null) {
            c1205010hM0LJJJLZIJ = interfaceC1205040hM3.LJJJLZIJ();
        }
        Pair[] pairArr = new Pair[2];
        String str3 = "";
        if (c1205010hM0LJJJLZIJ == null || (str = c1205010hM0LJJJLZIJ.LIZ) == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("conversation_id", str);
        if (c1205010hM0LJJJLZIJ != null && (str2 = c1205010hM0LJJJLZIJ.LIZIZ) != null) {
            str3 = str2;
        }
        pairArr[1] = TuplesKt.to("search_id", str3);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public final void LJIJ(C03BU c03bu) {
        DefaultXReadableMapImpl defaultXReadableMapImpl;
        String str = c03bu.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObjectMap2Json = Json.INSTANCE.map2Json(c03bu.LIZIZ);
        if (jSONObjectMap2Json != null) {
            defaultXReadableMapImpl = new DefaultXReadableMapImpl(jSONObjectMap2Json);
        } else {
            defaultXReadableMapImpl = null;
        }
        EventCenter.enqueueEvent(new Event(str, jCurrentTimeMillis, defaultXReadableMapImpl));
        C1205020hM1 c1205020hM1LJIILLIIL = LJIILLIIL();
        if (c1205020hM1LJIILLIIL != null) {
            c1205020hM1LJIILLIIL.b.setValue(null);
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewAttachedToWindow(View v) {
        MutableLiveData<C03BU> mutableLiveData;
        NextLiveData<C1203850hK8> nextLiveData;
        Intrinsics.checkNotNullParameter(v, "v");
        ComponentActivity componentActivity = (ComponentActivity) this.c.getValue();
        if (componentActivity != null) {
            C1203740hJx c1203740hJx = (C1203740hJx) this.d.getValue();
            if (c1203740hJx != null && (nextLiveData = c1203740hJx.c) != null) {
                nextLiveData.observe(componentActivity, this.h);
            }
            C1205020hM1 c1205020hM1LJIILLIIL = LJIILLIIL();
            if (c1205020hM1LJIILLIIL != null && (mutableLiveData = c1205020hM1LJIILLIIL.b) != null) {
                mutableLiveData.observe(componentActivity, this.i);
            }
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewDetachedFromWindow(View v) {
        MutableLiveData<C03BU> mutableLiveData;
        NextLiveData<C1203850hK8> nextLiveData;
        Intrinsics.checkNotNullParameter(v, "v");
        C1203740hJx c1203740hJx = (C1203740hJx) this.d.getValue();
        if (c1203740hJx != null && (nextLiveData = c1203740hJx.c) != null) {
            nextLiveData.removeObserver(this.h);
        }
        C1205020hM1 c1205020hM1LJIILLIIL = LJIILLIIL();
        if (c1205020hM1LJIILLIIL != null && (mutableLiveData = c1205020hM1LJIILLIIL.b) != null) {
            mutableLiveData.removeObserver(this.i);
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJ(C893960YvP cardData) {
        TemplateData templateData;
        Boolean value;
        C1202560hI3 c1202560hI3Yk1;
        EnterMobParams enterMobParams;
        NextLiveData<Boolean> nextLiveDataYk1;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        this.b = cardData;
        AnnieXLynxModel annieXLynxModel = cardData.LIZ;
        if (annieXLynxModel != null && (templateData = annieXLynxModel.getTemplateData()) != null) {
            AiTTSViewModel aiTTSViewModel = (AiTTSViewModel) this.g.getValue();
            if (aiTTSViewModel != null && (nextLiveDataYk1 = aiTTSViewModel.Yk1()) != null) {
                value = nextLiveDataYk1.getValue();
            } else {
                value = null;
            }
            templateData.put("is_global_voice_broadcast_enabled", Integer.valueOf(Intrinsics.areEqual(value, Boolean.TRUE) ? 1 : 0));
            templateData.put("current_select", LJIILL());
            C1200530hEm c1200530hEm = (C1200530hEm) this.e.getValue();
            if (c1200530hEm != null && (c1202560hI3Yk1 = c1200530hEm.Yk1()) != null && (enterMobParams = c1202560hI3Yk1.LIZ) != null) {
                templateData.put("enter_from", enterMobParams.getEnterFrom());
                templateData.put("enter_from_second", enterMobParams.getEnterFromSecond());
            }
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
        MutableLiveData<C03BU> mutableLiveData;
        C03BU value;
        C1205020hM1 c1205020hM1LJIILLIIL = LJIILLIIL();
        if (c1205020hM1LJIILLIIL != null && (mutableLiveData = c1205020hM1LJIILLIIL.b) != null && (value = mutableLiveData.getValue()) != null) {
            LJIJ(value);
        }
    }
}
