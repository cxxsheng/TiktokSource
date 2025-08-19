package com.bytedance.android.livesdkapi.depend.message.wrds;

import X.C2459409dd;
import X.C2494809jL;
import com.bytedance.android.livesdkapi.depend.message.KtvDressSyncData;
import com.bytedance.android.livesdkapi.depend.message.KtvStreamSingSyncData;
import com.bytedance.android.livesdkapi.depend.message.OrderSingSyncData;
import com.bytedance.android.livesdkapi.depend.message.RoomLinkMicSyncData;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class PreviewSyncDataType implements IPreviewSyncDataType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreviewSyncDataType[] $VALUES;
    public static final PreviewSyncDataType HOT_COMMENT_SYNC_DATA;
    public static final PreviewSyncDataType KTV_DRESS_SYNC_DATA;
    public static final PreviewSyncDataType KTV_STREAM_SING_SYNC_DATA;
    public static final PreviewSyncDataType ORDER_SING_SYNC_DATA;
    public static final PreviewSyncDataType PREVIEW_CONTROL_SYNC_DATA;
    public static final PreviewSyncDataType PREVIEW_EXTEND_AREA_SYNC_DATA;
    public static final PreviewSyncDataType PREVIEW_FEATURED_CHAT_SYNC_DATA;
    public static final PreviewSyncDataType PREVIEW_PROMOTION_SYNC_DATA;
    public static final PreviewSyncDataType ROOM_LINKMIC_SYNC_DATA;
    public final Class<?> dataClass;
    public final String syncKey;

    public static EnumEntries<PreviewSyncDataType> getEntries() {
        return $ENTRIES;
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.wrds.IPreviewSyncDataType
    public Class<?> getDataClass() {
        return this.dataClass;
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.wrds.IPreviewSyncDataType
    public String getSyncKey() {
        return this.syncKey;
    }

    public static PreviewSyncDataType[] values() {
        return (PreviewSyncDataType[]) $VALUES.clone();
    }

    static {
        PreviewSyncDataType previewSyncDataType = new PreviewSyncDataType("PREVIEW_PROMOTION_SYNC_DATA", 0, "PreviewPromotionSyncData", PreviewPromotionSyncData.class);
        PREVIEW_PROMOTION_SYNC_DATA = previewSyncDataType;
        PreviewSyncDataType previewSyncDataType2 = new PreviewSyncDataType("PREVIEW_FEATURED_CHAT_SYNC_DATA", 1, "PreviewFeaturedChatSyncData", PreviewFeaturedChatSyncData.class);
        PREVIEW_FEATURED_CHAT_SYNC_DATA = previewSyncDataType2;
        PreviewSyncDataType previewSyncDataType3 = new PreviewSyncDataType("HOT_COMMENT_SYNC_DATA", 2, "PreviewCommentSyncData", C2459409dd.class);
        HOT_COMMENT_SYNC_DATA = previewSyncDataType3;
        PreviewSyncDataType previewSyncDataType4 = new PreviewSyncDataType("PREVIEW_EXTEND_AREA_SYNC_DATA", 3, "PreviewExtendAreaSyncData", PreviewExtendAreaSyncData.class);
        PREVIEW_EXTEND_AREA_SYNC_DATA = previewSyncDataType4;
        PreviewSyncDataType previewSyncDataType5 = new PreviewSyncDataType("PREVIEW_CONTROL_SYNC_DATA", 4, "PreviewControlSyncData", C2494809jL.class);
        PREVIEW_CONTROL_SYNC_DATA = previewSyncDataType5;
        PreviewSyncDataType previewSyncDataType6 = new PreviewSyncDataType("ROOM_LINKMIC_SYNC_DATA", 5, "RoomLinkMicSyncData", RoomLinkMicSyncData.class);
        ROOM_LINKMIC_SYNC_DATA = previewSyncDataType6;
        PreviewSyncDataType previewSyncDataType7 = new PreviewSyncDataType("KTV_DRESS_SYNC_DATA", 6, "KtvDressSyncData", KtvDressSyncData.class);
        KTV_DRESS_SYNC_DATA = previewSyncDataType7;
        PreviewSyncDataType previewSyncDataType8 = new PreviewSyncDataType("KTV_STREAM_SING_SYNC_DATA", 7, "KtvStreamSingSyncData", KtvStreamSingSyncData.class);
        KTV_STREAM_SING_SYNC_DATA = previewSyncDataType8;
        PreviewSyncDataType previewSyncDataType9 = new PreviewSyncDataType("ORDER_SING_SYNC_DATA", 8, "OrderSingSyncData", OrderSingSyncData.class);
        ORDER_SING_SYNC_DATA = previewSyncDataType9;
        PreviewSyncDataType[] previewSyncDataTypeArr = {previewSyncDataType, previewSyncDataType2, previewSyncDataType3, previewSyncDataType4, previewSyncDataType5, previewSyncDataType6, previewSyncDataType7, previewSyncDataType8, previewSyncDataType9};
        $VALUES = previewSyncDataTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(previewSyncDataTypeArr);
    }

    public static PreviewSyncDataType valueOf(String str) {
        return (PreviewSyncDataType) Enum.valueOf(PreviewSyncDataType.class, str);
    }

    public PreviewSyncDataType(String str, int i, String str2, Class cls) {
        this.syncKey = str2;
        this.dataClass = cls;
    }
}
