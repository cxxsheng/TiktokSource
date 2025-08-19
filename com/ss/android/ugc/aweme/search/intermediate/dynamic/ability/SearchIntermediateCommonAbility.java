package com.ss.android.ugc.aweme.search.intermediate.dynamic.ability;

import X.AbstractC892640YtH;
import X.C1168380gOv;
import X.C1168440gP1;
import X.C1168460gP3;
import X.C1169060gQ1;
import X.C1169910gRO;
import X.C1170960gT5;
import X.C893960YvP;
import android.app.Activity;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeedList;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.search.dynamic.business.monitor.PerfMonitorAbility;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.SearchAbilityDispatcher;
import com.ss.android.ugc.aweme.search.model.SearchTimeParam;
import com.ss.android.ugc.aweme.search.performance.JatoSearchTool;
import com.ss.android.ugc.aweme.search.tasks.When;
import java.lang.reflect.Type;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchIntermediateCommonAbility extends AbstractC892640YtH {
    public final String c = "SearchIntermediateCommonAbility";
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 913));

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return this.c;
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJ(C893960YvP cardData) throws JSONException {
        PerfMonitorAbility perfMonitorAbility;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        this.b = cardData;
        C1168460gP3 c1168460gP3 = C1168440gP1.LIZ;
        C1168380gOv c1168380gOv = C1168440gP1.LIZIZ;
        if (c1168380gOv != null) {
            c1168380gOv.LIZLLL = System.currentTimeMillis();
        }
        SearchIntermediateViewModel.Companion companion = SearchIntermediateViewModel.Companion;
        FragmentActivity fragmentActivity = (FragmentActivity) this.d.getValue();
        companion.getClass();
        SearchTimeParam searchTimeParamWl1 = SearchIntermediateViewModel.Companion.LIZIZ(fragmentActivity).wl1();
        if (searchTimeParamWl1 != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - searchTimeParamWl1.getClickMagnifyingGlassTime();
            SearchAbilityDispatcher searchAbilityDispatcher = this.a;
            if (searchAbilityDispatcher != null && (perfMonitorAbility = (PerfMonitorAbility) searchAbilityDispatcher.LIZIZ("PerfMonitorAbility")) != null) {
                Long value = Long.valueOf(jCurrentTimeMillis);
                Intrinsics.checkNotNullParameter(value, "value");
                perfMonitorAbility.h.put("duration_before_bind", value);
            }
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
        JatoSearchTool.LIZIZ(8);
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) throws JSONException {
        C1170960gT5.LIZLLL("intermediate", null);
        C1168460gP3 c1168460gP3 = C1168440gP1.LIZ;
        C1168380gOv c1168380gOv = C1168440gP1.LIZIZ;
        if (c1168380gOv != null) {
            c1168380gOv.LIZ = System.currentTimeMillis();
        }
        C1168440gP1.LIZ();
        C1169060gQ1.LIZIZ("INTERMEDIATE_PAGE", new Type[]{SearchMixFeedList.class, SearchCommodityAggregateResponse.class});
        C1169910gRO.LIZ((Activity) this.d.getValue()).LIZJ(When.SEARCH_PAGE_BOOT_FINISH, null);
        JatoSearchTool.LIZIZ(8);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("container_type", "lynx");
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_middle_show", jSONObject, "com.ss.android.ugc.aweme.search.intermediate.dynamic.ability.SearchIntermediateCommonAbility", "com.ss.android.ugc.aweme.search.intermediate.dynamic.ability.SearchIntermediateCommonAbility", "onLoadUriSuccess", "(Landroid/net/Uri;Lcom/bytedance/android/anniex/ui/AnnieXLynxView;)V", "0");
    }
}
