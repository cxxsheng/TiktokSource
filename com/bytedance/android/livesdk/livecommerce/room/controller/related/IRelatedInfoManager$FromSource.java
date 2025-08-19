package com.bytedance.android.livesdk.livecommerce.room.controller.related;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class IRelatedInfoManager$FromSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IRelatedInfoManager$FromSource[] $VALUES;
    public static final IRelatedInfoManager$FromSource CLIENT_AI_PRODUCT_INFO;
    public static final IRelatedInfoManager$FromSource ECOM_LIVE_PARAMS;
    public static final IRelatedInfoManager$FromSource ENTER_ECOM_LIVE_PARAMS;
    public static final IRelatedInfoManager$FromSource ENTER_ROOM_API;
    public static final IRelatedInfoManager$FromSource JUMP_SCHEMA;
    public static final IRelatedInfoManager$FromSource LIVE_LIST_TAB_RESORT_ABILITY;
    public static final IRelatedInfoManager$FromSource RELATED_CARD;
    public final int priority;

    public static EnumEntries<IRelatedInfoManager$FromSource> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public static IRelatedInfoManager$FromSource[] values() {
        return (IRelatedInfoManager$FromSource[]) $VALUES.clone();
    }

    static {
        IRelatedInfoManager$FromSource iRelatedInfoManager$FromSource = new IRelatedInfoManager$FromSource("CLIENT_AI_PRODUCT_INFO", 0, 0);
        CLIENT_AI_PRODUCT_INFO = iRelatedInfoManager$FromSource;
        IRelatedInfoManager$FromSource iRelatedInfoManager$FromSource2 = new IRelatedInfoManager$FromSource("ENTER_ECOM_LIVE_PARAMS", 1, 1);
        ENTER_ECOM_LIVE_PARAMS = iRelatedInfoManager$FromSource2;
        IRelatedInfoManager$FromSource iRelatedInfoManager$FromSource3 = new IRelatedInfoManager$FromSource("ECOM_LIVE_PARAMS", 2, 2);
        ECOM_LIVE_PARAMS = iRelatedInfoManager$FromSource3;
        IRelatedInfoManager$FromSource iRelatedInfoManager$FromSource4 = new IRelatedInfoManager$FromSource("ENTER_ROOM_API", 3, 3);
        ENTER_ROOM_API = iRelatedInfoManager$FromSource4;
        IRelatedInfoManager$FromSource iRelatedInfoManager$FromSource5 = new IRelatedInfoManager$FromSource("RELATED_CARD", 4, 4);
        RELATED_CARD = iRelatedInfoManager$FromSource5;
        IRelatedInfoManager$FromSource iRelatedInfoManager$FromSource6 = new IRelatedInfoManager$FromSource("JUMP_SCHEMA", 5, 100);
        JUMP_SCHEMA = iRelatedInfoManager$FromSource6;
        IRelatedInfoManager$FromSource iRelatedInfoManager$FromSource7 = new IRelatedInfoManager$FromSource("LIVE_LIST_TAB_RESORT_ABILITY", 6, CameraPositionSearchWaitTime.DEFAULT);
        LIVE_LIST_TAB_RESORT_ABILITY = iRelatedInfoManager$FromSource7;
        IRelatedInfoManager$FromSource[] iRelatedInfoManager$FromSourceArr = {iRelatedInfoManager$FromSource, iRelatedInfoManager$FromSource2, iRelatedInfoManager$FromSource3, iRelatedInfoManager$FromSource4, iRelatedInfoManager$FromSource5, iRelatedInfoManager$FromSource6, iRelatedInfoManager$FromSource7};
        $VALUES = iRelatedInfoManager$FromSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iRelatedInfoManager$FromSourceArr);
    }

    public static IRelatedInfoManager$FromSource valueOf(String str) {
        return (IRelatedInfoManager$FromSource) Enum.valueOf(IRelatedInfoManager$FromSource.class, str);
    }

    public IRelatedInfoManager$FromSource(String str, int i, int i2) {
        this.priority = i2;
    }
}
