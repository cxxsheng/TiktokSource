package com.ss.android.ugc.aweme.commercialize.feed.loki.bridges;

import X.AbstractC1569050qpA;
import X.C1558740qYX;
import X.C1567810qnA;
import X.C1673830tYA;
import X.C951690alQ;
import X.InterfaceC1565110qio;
import X.InterfaceC21510018zv;
import Y.AObjectS168S0100000_31;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS968S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LokiSlidesPlayProgressMethod extends AbstractC1569050qpA {
    public boolean LIZIZ;
    public final AObjectS168S0100000_31 LIZJ = new AObjectS168S0100000_31(this, 43);
    public final Map<Integer, C1558740qYX> LIZLLL = new LinkedHashMap();

    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "slides_video_playback_time_add_observer";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        Fragment fragmentLIZLLL;
        ViewModelProvider viewModelProviderLIZ;
        AdFeedPlayerVM adFeedPlayerVM;
        C1673830tYA<Pair<Integer, Long>> c1673830tYA;
        Fragment fragmentLIZLLL2;
        ViewModelProvider viewModelProviderLIZ2;
        AdFeedPlayerVM adFeedPlayerVM2;
        C1673830tYA<Pair<Integer, Long>> c1673830tYA2;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        JSONArray jSONArrayOptJSONArray = params.optJSONArray("times");
        if (jSONArrayOptJSONArray == null) {
            return;
        }
        int iOptInt = params.optInt("index", -1);
        if (iOptInt >= 0) {
            if (!this.LIZIZ) {
                C1567810qnA c1567810qnA = this.LIZ;
                if (c1567810qnA != null && (fragmentLIZLLL2 = c1567810qnA.LIZLLL()) != null && (viewModelProviderLIZ2 = C951690alQ.LIZ(fragmentLIZLLL2, null, true)) != null && (adFeedPlayerVM2 = (AdFeedPlayerVM) viewModelProviderLIZ2.get(AdFeedPlayerVM.class)) != null && (c1673830tYA2 = adFeedPlayerVM2.w) != null) {
                    c1673830tYA2.observe(fragmentLIZLLL2, this.LIZJ, false);
                }
                this.LIZIZ = true;
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(Long.valueOf(jSONArrayOptJSONArray.optLong(i)));
            }
            if (!arrayList.isEmpty()) {
                this.LIZLLL.put(Integer.valueOf(iOptInt), new C1558740qYX(iOptInt, CollectionsKt___CollectionsKt.toLongArray(arrayList), new ALambdaS968S0100000_31(this, 11)));
                return;
            }
            return;
        }
        if (this.LIZIZ) {
            C1567810qnA c1567810qnA2 = this.LIZ;
            if (c1567810qnA2 != null && (fragmentLIZLLL = c1567810qnA2.LIZLLL()) != null && (viewModelProviderLIZ = C951690alQ.LIZ(fragmentLIZLLL, null, true)) != null && (adFeedPlayerVM = (AdFeedPlayerVM) viewModelProviderLIZ.get(AdFeedPlayerVM.class)) != null && (c1673830tYA = adFeedPlayerVM.w) != null) {
                c1673830tYA.removeObserver(this.LIZJ);
            }
            this.LIZIZ = false;
        }
    }
}
