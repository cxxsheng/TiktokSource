package com.bytedance.android.shopping.model.sku;

import X.C0D1K;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class SkuSchemaCategory {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SkuSchemaCategory[] $VALUES;
    public static final C0D1K Companion;
    public static final SkuSchemaCategory KEY_BIZ_CONTEXT;
    public static final SkuSchemaCategory KEY_CHAIN_INFO;
    public static final SkuSchemaCategory KEY_CLIENT_PARAMS;
    public static final SkuSchemaCategory KEY_CUSTOM_PARAMS;
    public static final SkuSchemaCategory KEY_EXTRA_PARAMS;
    public static final SkuSchemaCategory KEY_PASS_THROUGH;
    public static final SkuSchemaCategory KEY_PLATFORM_PARAMS;
    public static final SkuSchemaCategory KEY_PRODUCT_INFO;
    public static final SkuSchemaCategory KEY_USER_INFO;
    public static final HashSet<String> keysSet;
    public final String value;

    public static EnumEntries<SkuSchemaCategory> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static SkuSchemaCategory[] values() {
        return (SkuSchemaCategory[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0D1K] */
    static {
        SkuSchemaCategory skuSchemaCategory = new SkuSchemaCategory("KEY_PRODUCT_INFO", 0, "product_info");
        KEY_PRODUCT_INFO = skuSchemaCategory;
        SkuSchemaCategory skuSchemaCategory2 = new SkuSchemaCategory("KEY_BIZ_CONTEXT", 1, "biz_context");
        KEY_BIZ_CONTEXT = skuSchemaCategory2;
        SkuSchemaCategory skuSchemaCategory3 = new SkuSchemaCategory("KEY_CHAIN_INFO", 2, "chain_info");
        KEY_CHAIN_INFO = skuSchemaCategory3;
        SkuSchemaCategory skuSchemaCategory4 = new SkuSchemaCategory("KEY_USER_INFO", 3, "user_info");
        KEY_USER_INFO = skuSchemaCategory4;
        SkuSchemaCategory skuSchemaCategory5 = new SkuSchemaCategory("KEY_CUSTOM_PARAMS", 4, "custom_params");
        KEY_CUSTOM_PARAMS = skuSchemaCategory5;
        SkuSchemaCategory skuSchemaCategory6 = new SkuSchemaCategory("KEY_CLIENT_PARAMS", 5, "client_params");
        KEY_CLIENT_PARAMS = skuSchemaCategory6;
        SkuSchemaCategory skuSchemaCategory7 = new SkuSchemaCategory("KEY_PLATFORM_PARAMS", 6, "platform_params");
        KEY_PLATFORM_PARAMS = skuSchemaCategory7;
        SkuSchemaCategory skuSchemaCategory8 = new SkuSchemaCategory("KEY_PASS_THROUGH", 7, "pass_through");
        KEY_PASS_THROUGH = skuSchemaCategory8;
        SkuSchemaCategory skuSchemaCategory9 = new SkuSchemaCategory("KEY_EXTRA_PARAMS", 8, "extra_params");
        KEY_EXTRA_PARAMS = skuSchemaCategory9;
        SkuSchemaCategory[] skuSchemaCategoryArr = {skuSchemaCategory, skuSchemaCategory2, skuSchemaCategory3, skuSchemaCategory4, skuSchemaCategory5, skuSchemaCategory6, skuSchemaCategory7, skuSchemaCategory8, skuSchemaCategory9};
        $VALUES = skuSchemaCategoryArr;
        $ENTRIES = EnumEntriesKt.enumEntries(skuSchemaCategoryArr);
        Companion = new Object() { // from class: X.0D1K
        };
        SkuSchemaCategory[] skuSchemaCategoryArrValues = values();
        ArrayList arrayList = new ArrayList(skuSchemaCategoryArrValues.length);
        for (SkuSchemaCategory skuSchemaCategory10 : skuSchemaCategoryArrValues) {
            arrayList.add(skuSchemaCategory10.value);
        }
        keysSet = CollectionsKt___CollectionsKt.toHashSet(arrayList);
    }

    public static SkuSchemaCategory valueOf(String str) {
        return (SkuSchemaCategory) Enum.valueOf(SkuSchemaCategory.class, str);
    }

    public SkuSchemaCategory(String str, int i, String str2) {
        this.value = str2;
    }
}
