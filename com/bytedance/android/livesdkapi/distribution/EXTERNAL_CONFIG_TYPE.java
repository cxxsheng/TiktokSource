package com.bytedance.android.livesdkapi.distribution;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class EXTERNAL_CONFIG_TYPE {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EXTERNAL_CONFIG_TYPE[] $VALUES;
    public static final EXTERNAL_CONFIG_TYPE Component;
    public static final EXTERNAL_CONFIG_TYPE Gesture;
    public static final EXTERNAL_CONFIG_TYPE Guide;
    public static final EXTERNAL_CONFIG_TYPE LivePage;
    public static final EXTERNAL_CONFIG_TYPE LongPressPanel;
    public static final EXTERNAL_CONFIG_TYPE OrientationChange;
    public static final EXTERNAL_CONFIG_TYPE Service;

    public static EnumEntries<EXTERNAL_CONFIG_TYPE> getEntries() {
        return $ENTRIES;
    }

    public static EXTERNAL_CONFIG_TYPE[] values() {
        return (EXTERNAL_CONFIG_TYPE[]) $VALUES.clone();
    }

    static {
        EXTERNAL_CONFIG_TYPE external_config_type = new EXTERNAL_CONFIG_TYPE("LivePage", 0);
        LivePage = external_config_type;
        EXTERNAL_CONFIG_TYPE external_config_type2 = new EXTERNAL_CONFIG_TYPE("OrientationChange", 1);
        OrientationChange = external_config_type2;
        EXTERNAL_CONFIG_TYPE external_config_type3 = new EXTERNAL_CONFIG_TYPE("Gesture", 2);
        Gesture = external_config_type3;
        EXTERNAL_CONFIG_TYPE external_config_type4 = new EXTERNAL_CONFIG_TYPE("Guide", 3);
        Guide = external_config_type4;
        EXTERNAL_CONFIG_TYPE external_config_type5 = new EXTERNAL_CONFIG_TYPE("LongPressPanel", 4);
        LongPressPanel = external_config_type5;
        EXTERNAL_CONFIG_TYPE external_config_type6 = new EXTERNAL_CONFIG_TYPE("Component", 5);
        Component = external_config_type6;
        EXTERNAL_CONFIG_TYPE external_config_type7 = new EXTERNAL_CONFIG_TYPE("Service", 6);
        Service = external_config_type7;
        EXTERNAL_CONFIG_TYPE[] external_config_typeArr = {external_config_type, external_config_type2, external_config_type3, external_config_type4, external_config_type5, external_config_type6, external_config_type7};
        $VALUES = external_config_typeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(external_config_typeArr);
    }

    public static EXTERNAL_CONFIG_TYPE valueOf(String str) {
        return (EXTERNAL_CONFIG_TYPE) Enum.valueOf(EXTERNAL_CONFIG_TYPE.class, str);
    }

    public EXTERNAL_CONFIG_TYPE(String str, int i) {
    }
}
