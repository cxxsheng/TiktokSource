package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class XrGameInfo {
    public XrGamingData game_data;
    public long game_unique_id;
    public XrGamePrepareData page_data;
    public long room_id;
    public long stage;
    public XrGameTerminateData terminateData;
    public long version;

    public final XrGameInfo copy(long j, long j2, long j3, long j4, XrGamePrepareData xrGamePrepareData, XrGamingData xrGamingData, XrGameTerminateData xrGameTerminateData) {
        return new XrGameInfo(j, j2, j3, j4, xrGamePrepareData, xrGamingData, xrGameTerminateData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XrGameInfo)) {
            return false;
        }
        XrGameInfo xrGameInfo = (XrGameInfo) obj;
        return this.stage == xrGameInfo.stage && this.version == xrGameInfo.version && this.room_id == xrGameInfo.room_id && this.game_unique_id == xrGameInfo.game_unique_id && Intrinsics.areEqual(this.page_data, xrGameInfo.page_data) && Intrinsics.areEqual(this.game_data, xrGameInfo.game_data) && Intrinsics.areEqual(this.terminateData, xrGameInfo.terminateData);
    }

    public int hashCode() {
        long j = this.stage;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.version;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.room_id;
        long j4 = this.game_unique_id;
        int i3 = (((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + ((int) ((j4 >>> 32) ^ j4))) * 31;
        XrGamePrepareData xrGamePrepareData = this.page_data;
        int iHashCode = (i3 + (xrGamePrepareData == null ? 0 : xrGamePrepareData.hashCode())) * 31;
        XrGamingData xrGamingData = this.game_data;
        int iHashCode2 = (iHashCode + (xrGamingData == null ? 0 : xrGamingData.hashCode())) * 31;
        XrGameTerminateData xrGameTerminateData = this.terminateData;
        return iHashCode2 + (xrGameTerminateData != null ? xrGameTerminateData.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrGameInfo(stage=");
        sb.append(this.stage);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(", room_id=");
        sb.append(this.room_id);
        sb.append(", game_unique_id=");
        sb.append(this.game_unique_id);
        sb.append(", page_data=");
        sb.append(this.page_data);
        sb.append(", game_data=");
        sb.append(this.game_data);
        sb.append(", terminateData=");
        sb.append(this.terminateData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class XrGameStage {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ XrGameStage[] $VALUES;
        public static final XrGameStage GAMING;
        public static final XrGameStage NOT_USED;
        public static final XrGameStage PREPARE;
        public static final XrGameStage QUIT;
        public final long value;

        public static EnumEntries<XrGameStage> getEntries() {
            return $ENTRIES;
        }

        public final long getValue() {
            return this.value;
        }

        public static XrGameStage[] values() {
            return (XrGameStage[]) $VALUES.clone();
        }

        static {
            XrGameStage xrGameStage = new XrGameStage("NOT_USED", 0, -1L);
            NOT_USED = xrGameStage;
            XrGameStage xrGameStage2 = new XrGameStage("PREPARE", 1, 1L);
            PREPARE = xrGameStage2;
            XrGameStage xrGameStage3 = new XrGameStage("GAMING", 2, 2L);
            GAMING = xrGameStage3;
            XrGameStage xrGameStage4 = new XrGameStage("QUIT", 3, 3L);
            QUIT = xrGameStage4;
            XrGameStage[] xrGameStageArr = {xrGameStage, xrGameStage2, xrGameStage3, xrGameStage4};
            $VALUES = xrGameStageArr;
            $ENTRIES = EnumEntriesKt.enumEntries(xrGameStageArr);
        }

        public static XrGameStage valueOf(String str) {
            return (XrGameStage) Enum.valueOf(XrGameStage.class, str);
        }

        public XrGameStage(String str, int i, long j) {
            this.value = j;
        }
    }

    public final XrGamingData getGame_data() {
        return this.game_data;
    }

    public final long getGame_unique_id() {
        return this.game_unique_id;
    }

    public final XrGamePrepareData getPage_data() {
        return this.page_data;
    }

    public final long getRoom_id() {
        return this.room_id;
    }

    public final long getStage() {
        return this.stage;
    }

    public final XrGameTerminateData getTerminateData() {
        return this.terminateData;
    }

    public final long getVersion() {
        return this.version;
    }

    public XrGameInfo() {
        this(XrGameStage.NOT_USED.getValue(), -1L, -1L, -1L, null, null, null);
    }

    public final Long getGameId() {
        XrGamingData xrGamingData;
        long j = this.stage;
        if (j == XrGameStage.PREPARE.getValue() || j != XrGameStage.GAMING.getValue() || (xrGamingData = this.game_data) == null) {
            return null;
        }
        return Long.valueOf(xrGamingData.getGame_id());
    }

    public final Long getGameSceneOwner() {
        XrGamingData xrGamingData;
        long j = this.stage;
        if (j == XrGameStage.PREPARE.getValue()) {
            XrGamePrepareData xrGamePrepareData = this.page_data;
            if (xrGamePrepareData == null) {
                return null;
            }
            return Long.valueOf(xrGamePrepareData.getOwner());
        }
        if (j != XrGameStage.GAMING.getValue() || (xrGamingData = this.game_data) == null) {
            return null;
        }
        return Long.valueOf(xrGamingData.getFrom_user_id());
    }

    public final void setGame_data(XrGamingData xrGamingData) {
        this.game_data = xrGamingData;
    }

    public final void setGame_unique_id(long j) {
        this.game_unique_id = j;
    }

    public final void setPage_data(XrGamePrepareData xrGamePrepareData) {
        this.page_data = xrGamePrepareData;
    }

    public final void setRoom_id(long j) {
        this.room_id = j;
    }

    public final void setStage(long j) {
        this.stage = j;
    }

    public final void setTerminateData(XrGameTerminateData xrGameTerminateData) {
        this.terminateData = xrGameTerminateData;
    }

    public final void setVersion(long j) {
        this.version = j;
    }

    public final void updateInfo(XrGameInfo gameInfo) {
        Intrinsics.checkNotNullParameter(gameInfo, "gameInfo");
        long j = gameInfo.stage;
        if (j == XrGameStage.PREPARE.getValue()) {
            this.stage = gameInfo.stage;
            this.version = gameInfo.version;
            this.room_id = gameInfo.room_id;
            this.game_unique_id = gameInfo.game_unique_id;
            this.page_data = gameInfo.page_data;
            return;
        }
        if (j == XrGameStage.GAMING.getValue()) {
            this.stage = gameInfo.stage;
            this.version = gameInfo.version;
            this.room_id = gameInfo.room_id;
            this.game_unique_id = gameInfo.game_unique_id;
            XrGamingData xrGamingData = this.game_data;
            if (xrGamingData == null) {
                this.game_data = gameInfo.game_data;
                return;
            }
            XrGamingData xrGamingData2 = gameInfo.game_data;
            Intrinsics.checkNotNull(xrGamingData2);
            xrGamingData.update(xrGamingData2);
            return;
        }
        if (j != XrGameStage.QUIT.getValue()) {
            return;
        }
        this.stage = gameInfo.stage;
        this.version = gameInfo.version;
        this.room_id = gameInfo.room_id;
        this.game_unique_id = gameInfo.game_unique_id;
        this.terminateData = gameInfo.terminateData;
    }

    public XrGameInfo(long j, long j2, long j3, long j4, XrGamePrepareData xrGamePrepareData, XrGamingData xrGamingData, XrGameTerminateData xrGameTerminateData) {
        this.stage = j;
        this.version = j2;
        this.room_id = j3;
        this.game_unique_id = j4;
        this.page_data = xrGamePrepareData;
        this.game_data = xrGamingData;
        this.terminateData = xrGameTerminateData;
    }
}
