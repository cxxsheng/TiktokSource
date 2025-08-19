package com.bytedance.android.livesdkapi.depend.message.wrds;

import com.bytedance.android.live.liveinteract.wrds.RoomLinkmicMicDisplayInfoSyncData;
import com.bytedance.android.livesdk.chatroom.model.interact.RoomLinkMicAnchorSettings;
import com.bytedance.android.livesdk.ktvimpl.multichorus.model.KtvMultiChorusSyncData;
import com.bytedance.android.livesdk.message.model.IRoomLinkMicProfitEggSyncData;
import com.bytedance.android.livesdk.message.model.KtvChorusMessage;
import com.bytedance.android.livesdkapi.depend.message.IOrderSingSyncData;
import com.bytedance.android.livesdkapi.depend.message.KtvDressSyncData;
import com.bytedance.android.livesdkapi.depend.message.KtvStreamSingSyncData;
import com.bytedance.android.livesdkapi.depend.message.RoomLinkMicSyncData;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class MultiPreviewSyncDataType implements IPreviewSyncDataType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MultiPreviewSyncDataType[] $VALUES;
    public static final MultiPreviewSyncDataType KTV_CHORUS_MESSAGE_SYNC_DATA;
    public static final MultiPreviewSyncDataType KTV_DRESS_SYNC_DATA;
    public static final MultiPreviewSyncDataType KTV_MULTI_CHORUS_SYNC_DATA;
    public static final MultiPreviewSyncDataType KTV_STREAM_SING_SYNC_DATA;
    public static final MultiPreviewSyncDataType ORDER_SING_SYNC_DATA;
    public static final MultiPreviewSyncDataType ROOM_LINK_MIC_ANCHOR_SETTINGS_SYNC_DATA;
    public static final MultiPreviewSyncDataType ROOM_LINK_MIC_MIC_DISPLAY_INFO_SYNC_DATA;
    public static final MultiPreviewSyncDataType ROOM_LINK_MIC_PROFIT_EGG_SYNC_DATA;
    public static final MultiPreviewSyncDataType ROOM_LINK_MIC_SYNC_DATA;
    public final Class<?> dataClass;
    public final String syncKey;

    public static EnumEntries<MultiPreviewSyncDataType> getEntries() {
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

    public static MultiPreviewSyncDataType[] values() {
        return (MultiPreviewSyncDataType[]) $VALUES.clone();
    }

    static {
        MultiPreviewSyncDataType multiPreviewSyncDataType = new MultiPreviewSyncDataType("ROOM_LINK_MIC_SYNC_DATA", 0, "RoomLinkMicSyncData", RoomLinkMicSyncData.class);
        ROOM_LINK_MIC_SYNC_DATA = multiPreviewSyncDataType;
        MultiPreviewSyncDataType multiPreviewSyncDataType2 = new MultiPreviewSyncDataType("KTV_STREAM_SING_SYNC_DATA", 1, "KtvStreamSingSyncData", KtvStreamSingSyncData.class);
        KTV_STREAM_SING_SYNC_DATA = multiPreviewSyncDataType2;
        MultiPreviewSyncDataType multiPreviewSyncDataType3 = new MultiPreviewSyncDataType("KTV_MULTI_CHORUS_SYNC_DATA", 2, "KtvMultiChorusSyncData", KtvMultiChorusSyncData.class);
        KTV_MULTI_CHORUS_SYNC_DATA = multiPreviewSyncDataType3;
        MultiPreviewSyncDataType multiPreviewSyncDataType4 = new MultiPreviewSyncDataType("KTV_CHORUS_MESSAGE_SYNC_DATA", 3, "WebcastKtvChorusMessage", KtvChorusMessage.class);
        KTV_CHORUS_MESSAGE_SYNC_DATA = multiPreviewSyncDataType4;
        MultiPreviewSyncDataType multiPreviewSyncDataType5 = new MultiPreviewSyncDataType("KTV_DRESS_SYNC_DATA", 4, "KtvDressSyncData", KtvDressSyncData.class);
        KTV_DRESS_SYNC_DATA = multiPreviewSyncDataType5;
        MultiPreviewSyncDataType multiPreviewSyncDataType6 = new MultiPreviewSyncDataType("ORDER_SING_SYNC_DATA", 5, "OrderSingSyncData", IOrderSingSyncData.class);
        ORDER_SING_SYNC_DATA = multiPreviewSyncDataType6;
        MultiPreviewSyncDataType multiPreviewSyncDataType7 = new MultiPreviewSyncDataType("ROOM_LINK_MIC_MIC_DISPLAY_INFO_SYNC_DATA", 6, "RoomLinkmicMicDisplayInfoSyncData", RoomLinkmicMicDisplayInfoSyncData.class);
        ROOM_LINK_MIC_MIC_DISPLAY_INFO_SYNC_DATA = multiPreviewSyncDataType7;
        MultiPreviewSyncDataType multiPreviewSyncDataType8 = new MultiPreviewSyncDataType("ROOM_LINK_MIC_ANCHOR_SETTINGS_SYNC_DATA", 7, "RoomLinkMicAnchorSettingsSyncData", RoomLinkMicAnchorSettings.class);
        ROOM_LINK_MIC_ANCHOR_SETTINGS_SYNC_DATA = multiPreviewSyncDataType8;
        MultiPreviewSyncDataType multiPreviewSyncDataType9 = new MultiPreviewSyncDataType("ROOM_LINK_MIC_PROFIT_EGG_SYNC_DATA", 8, "RoomLinkMicProfitEggSyncData", IRoomLinkMicProfitEggSyncData.class);
        ROOM_LINK_MIC_PROFIT_EGG_SYNC_DATA = multiPreviewSyncDataType9;
        MultiPreviewSyncDataType[] multiPreviewSyncDataTypeArr = {multiPreviewSyncDataType, multiPreviewSyncDataType2, multiPreviewSyncDataType3, multiPreviewSyncDataType4, multiPreviewSyncDataType5, multiPreviewSyncDataType6, multiPreviewSyncDataType7, multiPreviewSyncDataType8, multiPreviewSyncDataType9};
        $VALUES = multiPreviewSyncDataTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(multiPreviewSyncDataTypeArr);
    }

    public static MultiPreviewSyncDataType valueOf(String str) {
        return (MultiPreviewSyncDataType) Enum.valueOf(MultiPreviewSyncDataType.class, str);
    }

    public MultiPreviewSyncDataType(String str, int i, String str2, Class cls) {
        this.syncKey = str2;
        this.dataClass = cls;
    }
}
