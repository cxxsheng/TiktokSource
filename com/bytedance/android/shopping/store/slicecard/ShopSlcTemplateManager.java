package com.bytedance.android.shopping.store.slicecard;

import X.C597930NQm;
import X.C599220NVl;
import com.bytedance.android.shopping.store.slicecard.dto.ShopSliceItemConfig;
import com.bytedance.android.shopping.store.slicecard.dto.SliceTemplate;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ShopSlcTemplateManager {
    public static final C597930NQm LIZ = new C597930NQm(CollectionsKt__CollectionsKt.listOf((Object[]) new C599220NVl[]{new C599220NVl("shop_product_col2", 4, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_shop_slice_template/shop_product_col2/main.json"), new C599220NVl("shop_product_col1", 4, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_shop_slice_template/shop_product_col1/main.json"), new C599220NVl("shop_profile_ordinary", 1, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_shop_slice_template/shop_profile_ordinary/main.json"), new C599220NVl("shop_profile_flagship", 1, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_shop_slice_template/shop_profile_flagship/main.json"), new C599220NVl("shop_profile_brand", 1, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_shop_slice_template/shop_profile_brand/main.json"), new C599220NVl("shop_profile_abnormal", 1, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_shop_slice_template/shop_profile_abnormal/main.json"), new C599220NVl("shop_profile_brand_concise", 1, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_shop_slice_template/shop_profile_brand_concise/main.json"), new C599220NVl("card_pack_shop_product_col1", 4, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_shop_slice_template/shop_product_col1_v2/main.json"), new C599220NVl("card_pack_shop_product_col2", 4, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_shop_slice_template/shop_product_col2_v2/main.json"), new C599220NVl("shop_product_clothing", 5, "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/ecom_shop_slice_template/shop_product_clothing/main.json")}));
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"shop_product_col1", "shop_product_col2"});
    public static final List<String> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"card_pack_shop_product_col1", "card_pack_shop_product_col2", "shop_product_clothing"});
    public static final List<String> LIZLLL = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"shop_profile_flagship", "shop_profile_ordinary", "shop_profile_brand", "shop_profile_abnormal"});
    public static final List<String> LJ = CollectionsKt__CollectionsJVMKt.listOf("shop_profile_brand_concise");
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(435));
    public static final ConcurrentHashMap<String, ShopSliceItemConfig> LJI = new ConcurrentHashMap<>();

    public static SliceTemplate LIZ(SliceItemType itemType, int i) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        ShopSliceItemConfig shopSliceItemConfig = LJI.get(itemType.getType());
        Object obj = null;
        if (shopSliceItemConfig == null) {
            return null;
        }
        Iterator<T> it = shopSliceItemConfig.getTemplates().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Integer spanSize = ((SliceTemplate) next).getSpanSize();
            if (spanSize != null && spanSize.intValue() == i) {
                obj = next;
                break;
            }
        }
        return (SliceTemplate) obj;
    }
}
