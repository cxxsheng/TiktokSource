package com.ss.android.ugc.aweme.bizmodule.diamond.cache.experiment;

import X.C966490b9I;
import X.C990360bln;
import X.C990380blp;
import X.C990390blq;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("nearby_diamond_perf_opt_config_v3")
/* loaded from: classes17.dex */
public final class NearbyDiamondPreloadConfig {

    @Group(isDefault = true, value = "默认值")
    public static final C990360bln LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;

    public static C990360bln LIZ() {
        return (C990360bln) LIZIZ.getValue();
    }

    static {
        C990360bln c990360bln = new C990360bln(null, null, null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C990380blp(6, "aweme://lynxview/?bundle=top_life_service_entrance%2Ftemplate.js&font_scale=1&channel=nearby_lynx&dynamic=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fnearby%2Fclient%2Flynx%2Fnearby_lynx%2Ftop_life_service_entrance%2Ftemplate.js&enable_fluency_collection=1"));
        arrayList.add(new C990380blp(12, "aweme://lynxview/?bundle=top_util_card%2Ftemplate.js&enable_fluency_collection=1&channel=nearby_lynx&dynamic=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fnearby%2Fclient%2Flynx%2Fnearby_lynx%2Ftop_util_card%2Ftemplate.js"));
        arrayList.add(new C990380blp(14, "aweme://lynxview/?channel=nearby_lynx&bundle=nearby_diamond_banner/template.js&dynamic=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fnearby%2Fclient%2Flynx%2Fnearby_lynx%2Fnearby_diamond_banner%2Ftemplate.js"));
        arrayList.add(new C990380blp(17, "aweme://lynxview/?channel=nearby_lynx&bundle=nearby_diamond_extension_card/template.js&dynamic=1&enable_font_scale=0&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fnearby%2Fclient%2Flynx%2Fnearby_lynx%2Fnearby_diamond_extension_card%2Ftemplate.js"));
        c990360bln.LJFF(arrayList);
        Boolean bool = Boolean.FALSE;
        c990360bln.LJ(new C990390blq(bool, bool));
        c990360bln.LIZLLL(new C966490b9I(604800000L, C966490b9I.LIZJ));
        LIZ = c990360bln;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(334));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(332));
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(333));
    }
}
