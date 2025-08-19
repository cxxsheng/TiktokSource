package com.bytedance.android.window.shop.repository.tab.entity;

import X.C0NPE;
import X.C611000Nr5;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowProductCategoryVODeprecated extends C0NPE {
    public static final /* synthetic */ int k = 0;
    public final List<C611000Nr5> j;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CategoryType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CategoryType[] $VALUES;
        public static final CategoryType IMAGE;
        public static final CategoryType TEXT;
        public final int typeInt;

        public static EnumEntries<CategoryType> getEntries() {
            return $ENTRIES;
        }

        public final int getTypeInt() {
            return this.typeInt;
        }

        public static CategoryType[] values() {
            return (CategoryType[]) $VALUES.clone();
        }

        static {
            CategoryType categoryType = new CategoryType("TEXT", 0, 1);
            TEXT = categoryType;
            CategoryType categoryType2 = new CategoryType("IMAGE", 1, 2);
            IMAGE = categoryType2;
            CategoryType[] categoryTypeArr = {categoryType, categoryType2};
            $VALUES = categoryTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(categoryTypeArr);
        }

        public static CategoryType valueOf(String str) {
            return (CategoryType) Enum.valueOf(CategoryType.class, str);
        }

        public CategoryType(String str, int i, int i2) {
            this.typeInt = i2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WindowProductCategoryVODeprecated(List<? extends C611000Nr5> categoryTypes) {
        super(2511);
        Intrinsics.checkNotNullParameter(categoryTypes, "categoryTypes");
        this.j = categoryTypes;
    }
}
