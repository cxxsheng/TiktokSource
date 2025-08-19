package com.ss.android.ugc.aweme.search.absettings;

import X.C1218920hiR;
import X.C896080Yyp;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("search_bullet_surl_conf")
/* loaded from: classes20.dex */
public final class SearchBulletSurlConf {

    @Group(isDefault = true, value = "默认配置")
    public static final C1218920hiR LIZ = new C1218920hiR(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"fe_lynx_main_search_card_v1", "fe_lynx_main_search_card_v2", "fe_lynx_main_v2_normal", "fe_lynx_main_v2_high", "fe_lynx_main_v2_activity", "morphling_normal", "morphling_high", "morphling_activity", "morphling_lego"}), MapsKt__MapsKt.mapOf(TuplesKt.to("general", new C896080Yyp(1, 0, 0, null)), TuplesKt.to("music", new C896080Yyp(1, 0, 0, null))));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(463));

    public static C896080Yyp LIZ(String str) {
        Map<String, C896080Yyp> mapLIZ;
        if (str != null && (mapLIZ = ((C1218920hiR) LIZIZ.getValue()).LIZ()) != null) {
            return mapLIZ.get(str);
        }
        return null;
    }
}
