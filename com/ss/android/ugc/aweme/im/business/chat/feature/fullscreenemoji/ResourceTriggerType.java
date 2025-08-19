package com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class ResourceTriggerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ResourceTriggerType[] $VALUES;
    public static final ResourceTriggerType CONVERSATION;
    public static final ResourceTriggerType FIRE_GO;
    public static final ResourceTriggerType INCENTIVECHAT;
    public static final ResourceTriggerType MESSAGE;
    public static final ResourceTriggerType TICKLE_MANUAL;
    public final int value;

    public static EnumEntries<ResourceTriggerType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ResourceTriggerType[] values() {
        return (ResourceTriggerType[]) $VALUES.clone();
    }

    static {
        ResourceTriggerType resourceTriggerType = new ResourceTriggerType("MESSAGE", 0, 0);
        MESSAGE = resourceTriggerType;
        ResourceTriggerType resourceTriggerType2 = new ResourceTriggerType("CONVERSATION", 1, 1);
        CONVERSATION = resourceTriggerType2;
        ResourceTriggerType resourceTriggerType3 = new ResourceTriggerType("INCENTIVECHAT", 2, 2);
        INCENTIVECHAT = resourceTriggerType3;
        ResourceTriggerType resourceTriggerType4 = new ResourceTriggerType("FIRE_GO", 3, 3);
        FIRE_GO = resourceTriggerType4;
        ResourceTriggerType resourceTriggerType5 = new ResourceTriggerType("TICKLE_MANUAL", 4, 4);
        TICKLE_MANUAL = resourceTriggerType5;
        ResourceTriggerType[] resourceTriggerTypeArr = {resourceTriggerType, resourceTriggerType2, resourceTriggerType3, resourceTriggerType4, resourceTriggerType5};
        $VALUES = resourceTriggerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(resourceTriggerTypeArr);
    }

    public static ResourceTriggerType valueOf(String str) {
        return (ResourceTriggerType) Enum.valueOf(ResourceTriggerType.class, str);
    }

    public ResourceTriggerType(String str, int i, int i2) {
        this.value = i2;
    }
}
