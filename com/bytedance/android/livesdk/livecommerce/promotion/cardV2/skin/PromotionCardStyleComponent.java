package com.bytedance.android.livesdk.livecommerce.promotion.cardV2.skin;

import X.C0OON;
import com.bytedance.android.livesdk.livecommerce.skin.model.ECLiveSkinBtnUIConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class PromotionCardStyleComponent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PromotionCardStyleComponent[] $VALUES;
    public static final PromotionCardStyleComponent BUTTON;
    public static final C0OON Companion;
    public final KClass<?> dataClass;
    public final String value = "button";

    public static EnumEntries<PromotionCardStyleComponent> getEntries() {
        return $ENTRIES;
    }

    public final KClass<?> getDataClass() {
        return this.dataClass;
    }

    public final String getValue() {
        return this.value;
    }

    public static PromotionCardStyleComponent[] values() {
        return (PromotionCardStyleComponent[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0OON] */
    static {
        PromotionCardStyleComponent promotionCardStyleComponent = new PromotionCardStyleComponent(Reflection.getOrCreateKotlinClass(ECLiveSkinBtnUIConfig.class));
        BUTTON = promotionCardStyleComponent;
        PromotionCardStyleComponent[] promotionCardStyleComponentArr = {promotionCardStyleComponent};
        $VALUES = promotionCardStyleComponentArr;
        $ENTRIES = EnumEntriesKt.enumEntries(promotionCardStyleComponentArr);
        Companion = new Object() { // from class: X.0OON
        };
    }

    public PromotionCardStyleComponent(KClass kClass) {
        this.dataClass = kClass;
    }

    public static PromotionCardStyleComponent valueOf(String str) {
        return (PromotionCardStyleComponent) Enum.valueOf(PromotionCardStyleComponent.class, str);
    }
}
