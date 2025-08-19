package com.bytedance.android.livesdkapi.room.handler.viewinterface;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes16.dex */
public interface IWidgetType {
    ExternalWidgetType LIZLLL();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes7.dex */
    public static final class ExternalWidgetType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ExternalWidgetType[] $VALUES;
        public static final ExternalWidgetType ECOMMERCE_POP_CARD;
        public static final ExternalWidgetType ECOMMERCE_PROPERTY_COMPONENTS;
        public static final ExternalWidgetType ECOMMERCE_SIZE_COMPONENTS;
        public static final ExternalWidgetType GAME_PROMPT_POP_CARD;
        public static final ExternalWidgetType LOCAL_LIFE_POP_CARD;
        public static final ExternalWidgetType LOCAL_LIFE_PROPERTY_COMPONENTS;
        public static final ExternalWidgetType MINI_APP_POP_CARD;
        public static final ExternalWidgetType OPEN_COMMON_COMPONENT;
        public static final ExternalWidgetType UNKNOWN;
        public final int value;

        public static EnumEntries<ExternalWidgetType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static ExternalWidgetType[] values() {
            return (ExternalWidgetType[]) $VALUES.clone();
        }

        static {
            ExternalWidgetType externalWidgetType = new ExternalWidgetType("UNKNOWN", 0, 0);
            UNKNOWN = externalWidgetType;
            ExternalWidgetType externalWidgetType2 = new ExternalWidgetType("ECOMMERCE_SIZE_COMPONENTS", 1, 1);
            ECOMMERCE_SIZE_COMPONENTS = externalWidgetType2;
            ExternalWidgetType externalWidgetType3 = new ExternalWidgetType("ECOMMERCE_PROPERTY_COMPONENTS", 2, 2);
            ECOMMERCE_PROPERTY_COMPONENTS = externalWidgetType3;
            ExternalWidgetType externalWidgetType4 = new ExternalWidgetType("LOCAL_LIFE_PROPERTY_COMPONENTS", 3, 10);
            LOCAL_LIFE_PROPERTY_COMPONENTS = externalWidgetType4;
            ExternalWidgetType externalWidgetType5 = new ExternalWidgetType("OPEN_COMMON_COMPONENT", 4, 50);
            OPEN_COMMON_COMPONENT = externalWidgetType5;
            ExternalWidgetType externalWidgetType6 = new ExternalWidgetType("ECOMMERCE_POP_CARD", 5, 101);
            ECOMMERCE_POP_CARD = externalWidgetType6;
            ExternalWidgetType externalWidgetType7 = new ExternalWidgetType("MINI_APP_POP_CARD", 6, 102);
            MINI_APP_POP_CARD = externalWidgetType7;
            ExternalWidgetType externalWidgetType8 = new ExternalWidgetType("LOCAL_LIFE_POP_CARD", 7, 103);
            LOCAL_LIFE_POP_CARD = externalWidgetType8;
            ExternalWidgetType externalWidgetType9 = new ExternalWidgetType("GAME_PROMPT_POP_CARD", 8, 104);
            GAME_PROMPT_POP_CARD = externalWidgetType9;
            ExternalWidgetType[] externalWidgetTypeArr = {externalWidgetType, externalWidgetType2, externalWidgetType3, externalWidgetType4, externalWidgetType5, externalWidgetType6, externalWidgetType7, externalWidgetType8, externalWidgetType9};
            $VALUES = externalWidgetTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(externalWidgetTypeArr);
        }

        public static ExternalWidgetType valueOf(String str) {
            return (ExternalWidgetType) Enum.valueOf(ExternalWidgetType.class, str);
        }

        public ExternalWidgetType(String str, int i, int i2) {
            this.value = i2;
        }
    }
}
