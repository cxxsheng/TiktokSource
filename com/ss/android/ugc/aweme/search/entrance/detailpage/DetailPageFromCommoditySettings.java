package com.ss.android.ugc.aweme.search.entrance.detailpage;

import X.C0CX9;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;

@SettingsKey("detail_page_source_from_commodity_center")
/* loaded from: classes53.dex */
public final class DetailPageFromCommoditySettings {
    public static final List<String> LIZ;

    @Group(isDefault = true, value = "默认配置")
    public static final C0CX9 LIZIZ;
    public static final Lazy LIZJ;

    static {
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"search_product_detail", "search_order_center_ecom_video_detail"});
        LIZ = listListOf;
        LIZIZ = new C0CX9(listListOf);
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(756));
    }
}
