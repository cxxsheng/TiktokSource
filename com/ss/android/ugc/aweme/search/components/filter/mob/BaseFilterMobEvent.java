package com.ss.android.ugc.aweme.search.components.filter.mob;

import X.AbstractC20793016Ib;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class BaseFilterMobEvent<T extends BaseFilterMobEvent<T>> extends AbstractC20793016Ib<T> {
    public final HashMap<String, String> LJIJJ;

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIJ() {
        super.LJIJ();
        ((HashMap) this.LJIILIIL).putAll(this.LJIJJ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFilterMobEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LJIJJ = new HashMap<>();
    }

    public final void LJJ(String str) {
        LJIJJLI("enter_from", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
    }

    public final void LJJI(String str) {
        LJIJJLI("filter_option_rank", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
    }

    public final void LJJIFFI(String str) {
        LJIJJLI("filter_option_row", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
    }

    public final void LJJII(String str) {
        LJIJJLI("filter_origin_search_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
    }

    public final void LJJIII(String str) {
        LJIJJLI("impr_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
    }

    public final void LJJIIJ(String str) {
        LJIJJLI("is_hidden", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
    }

    public final void LJJIIJZLJL(String str) {
        LJIJJLI("pre_search_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
    }

    public final void LJJIIZ(String str) {
        LJIJJLI("search_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
    }

    public final void LJJIIZI(String str) {
        LJIJJLI("search_keyword", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
    }

    public void LJJIJ(String str) {
        LJIJJLI("word_position", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
    }

    public final void LJIL(RenderItem.FilterLogParams filterLogParams) throws JSONException {
        Intrinsics.checkNotNullParameter(filterLogParams, "filterLogParams");
        LJIJJLI("filter_option", filterLogParams.LIZ());
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
        LJIJJLI("filter_option_id", filterLogParams.LIZIZ());
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
        LJIJJLI("filter_option_type", filterLogParams.getFilterOptionType());
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
        LJIJJLI("position", filterLogParams.LJI());
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
        LJJIIJ(filterLogParams.LJIIJ());
        LJIJJLI("sec_filter_option", filterLogParams.LJII());
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
        LJIJJLI("filter_option_word_name", filterLogParams.LIZLLL());
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
        LJIJJLI("filter_option_word_id", filterLogParams.LIZJ());
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
        LJJIJ(filterLogParams.LJIIIIZZ());
        LJIJJLI("filter_option_word_position", filterLogParams.LJIIIIZZ());
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
        Long lLJFF = filterLogParams.LJFF();
        Long lLJ = filterLogParams.LJ();
        if (lLJFF == null && lLJ == null) {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
        } else {
            JSONObject jSONObject = new JSONObject();
            if (lLJFF != null) {
                jSONObject.put("min", lLJFF.longValue());
            }
            if (lLJ != null) {
                jSONObject.put("max", lLJ.longValue());
            }
            LJIJJLI("range", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
    }

    public final void LJIJJLI(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null && str.length() != 0) {
            this.LJIJJ.put(key, str);
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
    }
}
