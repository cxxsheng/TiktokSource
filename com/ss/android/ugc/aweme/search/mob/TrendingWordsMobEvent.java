package com.ss.android.ugc.aweme.search.mob;

import X.C1167910gOA;
import X.C1IUN;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class TrendingWordsMobEvent<T extends TrendingWordsMobEvent<T>> extends BaseSearchMobEvent<T> {
    public static final /* synthetic */ int LJJIFFI = 0;

    public final void LJLJLJ() {
        LJLJLLL();
        LIZLLL("search_session_id", C1IUN.LIZJ.getSearchSessionId());
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final void LJLJLLL() {
        String strValueOf;
        SearchEnterParam searchEnterParamLLIIIILZ = C1IUN.LIZJ.LLIIIILZ();
        if (searchEnterParamLLIIIILZ != null) {
            LJJLIIIIJ(searchEnterParamLLIIIILZ.getHomepageMallSearchStyle());
            if (searchEnterParamLLIIIILZ.getHomepageMallSearchButton() == null) {
                strValueOf = null;
            } else {
                strValueOf = String.valueOf(searchEnterParamLLIIIILZ.getHomepageMallSearchButton());
            }
            LJJLI(strValueOf);
            LJJLIIIJJI(searchEnterParamLLIIIILZ.getSpuId());
            LJJJLL(searchEnterParamLLIIIILZ.getEnterFromSecond());
            LJJIJIIJI(searchEnterParamLLIIIILZ.getEnterSearchFrom());
            String enterSearchFrom = searchEnterParamLLIIIILZ.getEnterSearchFrom();
            String searchStyle = searchEnterParamLLIIIILZ.getSearchStyle();
            if (enterSearchFrom != null && (Intrinsics.areEqual(enterSearchFrom, "life_mall_channel") || Intrinsics.areEqual(enterSearchFrom, "life_mall_channel_search") || Intrinsics.areEqual(enterSearchFrom, "poi_page") || Intrinsics.areEqual(searchStyle, "life_mall_search"))) {
                try {
                    Map<String, String> mapLIZIZ = C1167910gOA.LIZIZ(searchEnterParamLLIIIILZ);
                    if (mapLIZIZ != null) {
                        for (Map.Entry entry : ((LinkedHashMap) mapLIZIZ).entrySet()) {
                            LIZLLL((String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mob.TrendingWordsMobEvent", "appendCommParamsAsync", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrendingWordsMobEvent(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public final void LJLL(String str) {
        if (str != null) {
            LIZLLL(MiPushCommandMessage.KEY_REASON, str);
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LJLLI(String str) {
        LJJI("is_coin", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LJLLILLLL(Integer num) {
        LJJI("is_ecom_recom_word", String.valueOf(num));
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LJLLJ(String str) {
        LJJI("page_type", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LJLLL(String str) {
        LJJI("pre_search_query", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LJLLLL(String str) {
        LJJI("query", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LJLLLLLL(String str) {
        LJJI("query_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LJLZ(String str) {
        LJJI("query_tab", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LJZ(String str) {
        LJJI("raw_query", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LJZI(String str) {
        LJJI("search_position", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LJZL(String str) {
        LJJI("sub_words_source", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LL(String str) {
        LJJI("sug_click_area", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LLF(String str) {
        LJJI("sug_type", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LLFF(String str) {
        LJJI("tab_content", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LLFFF(String str) {
        LJJI("tab_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LLFII(Integer num) {
        LJJI("tab_position", String.valueOf(num));
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LLFZ(String str) {
        LJJI("tag_type", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LLI(String str) {
        LJJI("tag_virtual_type", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LLIFFJFJJ(String str) {
        LJJI("target_tab", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LLII(String str) {
        LJJI("target_tab_type", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LLIIII(String str) {
        LJJI("task_type", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LLIIIJ(String str) {
        LJJI("use_cache", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LLIIIL(String str) {
        LJJI("user_tag", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LLIIIZ(String str) {
        LJJI("words_content", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LLIIJI(Integer num) {
        LJJI("words_num", String.valueOf(num));
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LLIIJLIL(Integer num) {
        LJJI("words_position", String.valueOf(num));
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LLIIL(String str) {
        LJJI("words_source", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LLIILII(String str) {
        LJJI("words_type", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LJLJL(String str) {
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            LJJI("after_feed_params", str);
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LLD(Integer num) {
        if (num != null) {
            LJJI("sug_enter_type", String.valueOf(num.intValue()));
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }

    public final void LLIIIILZ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
            return;
        }
        try {
            LJIL((Map) JsonParseUtils.LIZJ(str, Map.class), false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mob.TrendingWordsMobEvent", "transEventExtra", "java/lang/Exception", ProfileManager.VERSION);
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
    }
}
