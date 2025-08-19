package com.ss.android.ugc.aweme.discover.model.suggest;

import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class GoodsType {
    public static final GoodsType INSTANCE = new GoodsType();

    @JvmStatic
    public static final String LIZ(SearchSugEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        if (SugGoodsKt.LIZ(entity)) {
            return "jump_general";
        }
        return "other";
    }

    @JvmStatic
    public static final String LIZIZ(SearchSugEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        if (SugGoodsKt.LIZJ(entity)) {
            return "enrich_ecom_sug_text";
        }
        if (SugGoodsKt.LIZIZ(entity)) {
            return "enrich_ecom_sug_cap";
        }
        return "normal_sug";
    }
}
