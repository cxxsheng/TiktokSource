package com.ss.ugc.aweme;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class ImSocialRequestType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ImSocialRequestType[] $VALUES;
    public static final ImSocialRequestType BurningMan;
    public static final ImSocialRequestType ConversationId;
    public static final ImSocialRequestType EffectUGCData;
    public static final ImSocialRequestType GroupInfo;
    public static final ImSocialRequestType GroupSpark;
    public static final ImSocialRequestType PrivateSpark;
    public static final ImSocialRequestType RandomGroupMember;
    public static final ImSocialRequestType RelationshipInfo;
    public static final ImSocialRequestType UserInfo;
    public final int value;

    public static EnumEntries<ImSocialRequestType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ImSocialRequestType[] values() {
        return (ImSocialRequestType[]) $VALUES.clone();
    }

    static {
        ImSocialRequestType imSocialRequestType = new ImSocialRequestType("UserInfo", 0, 1);
        UserInfo = imSocialRequestType;
        ImSocialRequestType imSocialRequestType2 = new ImSocialRequestType("RelationshipInfo", 1, 2);
        RelationshipInfo = imSocialRequestType2;
        ImSocialRequestType imSocialRequestType3 = new ImSocialRequestType("PrivateSpark", 2, 4);
        PrivateSpark = imSocialRequestType3;
        ImSocialRequestType imSocialRequestType4 = new ImSocialRequestType("GroupSpark", 3, 5);
        GroupSpark = imSocialRequestType4;
        ImSocialRequestType imSocialRequestType5 = new ImSocialRequestType("BurningMan", 4, 6);
        BurningMan = imSocialRequestType5;
        ImSocialRequestType imSocialRequestType6 = new ImSocialRequestType("EffectUGCData", 5, 7);
        EffectUGCData = imSocialRequestType6;
        ImSocialRequestType imSocialRequestType7 = new ImSocialRequestType("RandomGroupMember", 6, 9);
        RandomGroupMember = imSocialRequestType7;
        ImSocialRequestType imSocialRequestType8 = new ImSocialRequestType("GroupInfo", 7, 10);
        GroupInfo = imSocialRequestType8;
        ImSocialRequestType imSocialRequestType9 = new ImSocialRequestType("ConversationId", 8, 11);
        ConversationId = imSocialRequestType9;
        ImSocialRequestType[] imSocialRequestTypeArr = {imSocialRequestType, imSocialRequestType2, imSocialRequestType3, imSocialRequestType4, imSocialRequestType5, imSocialRequestType6, imSocialRequestType7, imSocialRequestType8, imSocialRequestType9};
        $VALUES = imSocialRequestTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(imSocialRequestTypeArr);
    }

    public static ImSocialRequestType valueOf(String str) {
        return (ImSocialRequestType) Enum.valueOf(ImSocialRequestType.class, str);
    }

    public ImSocialRequestType(String str, int i, int i2) {
        this.value = i2;
    }
}
