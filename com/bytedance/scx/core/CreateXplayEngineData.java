package com.bytedance.scx.core;

import X.AbstractC19797012Qz;
import com.bytedance.scx.core.SCXMgr;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CreateXplayEngineData extends AbstractC19797012Qz {
    public final Map<String, String> abEnvMap;
    public final String channelId;
    public final Map<String, Object> extra2Game;
    public final Map<String, Object> extra2Sever;
    public final String gameId;
    public final int height;
    public final Map<String, Object> innerExtra;
    public final Integer llamaRecordQuality;
    public final List<String> middleWareAbList;
    public final List<String> rtcPodAbList;
    public final List<String> supportOrientationCoreList;
    public final String vendorCore;
    public final int width;

    public final CreateXplayEngineData copy(String gameId, String channelId, Map<String, ? extends Object> extra2Game, Map<String, ? extends Object> extra2Sever, String str, int i, int i2, Map<String, String> abEnvMap, List<String> list, List<String> list2, Map<String, ? extends Object> map, Integer num, List<String> list3) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(extra2Game, "extra2Game");
        Intrinsics.checkNotNullParameter(extra2Sever, "extra2Sever");
        Intrinsics.checkNotNullParameter(abEnvMap, "abEnvMap");
        return new CreateXplayEngineData(gameId, channelId, extra2Game, extra2Sever, str, i, i2, abEnvMap, list, list2, map, num, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CreateXplayEngineData)) {
            return false;
        }
        CreateXplayEngineData createXplayEngineData = (CreateXplayEngineData) obj;
        return Intrinsics.areEqual(this.gameId, createXplayEngineData.gameId) && Intrinsics.areEqual(this.channelId, createXplayEngineData.channelId) && Intrinsics.areEqual(this.extra2Game, createXplayEngineData.extra2Game) && Intrinsics.areEqual(this.extra2Sever, createXplayEngineData.extra2Sever) && Intrinsics.areEqual(this.vendorCore, createXplayEngineData.vendorCore) && this.height == createXplayEngineData.height && this.width == createXplayEngineData.width && Intrinsics.areEqual(this.abEnvMap, createXplayEngineData.abEnvMap) && Intrinsics.areEqual(this.rtcPodAbList, createXplayEngineData.rtcPodAbList) && Intrinsics.areEqual(this.middleWareAbList, createXplayEngineData.middleWareAbList) && Intrinsics.areEqual(this.innerExtra, createXplayEngineData.innerExtra) && Intrinsics.areEqual(this.llamaRecordQuality, createXplayEngineData.llamaRecordQuality) && Intrinsics.areEqual(this.supportOrientationCoreList, createXplayEngineData.supportOrientationCoreList);
    }

    public int hashCode() {
        int iHashCode = ((((((this.gameId.hashCode() * 31) + this.channelId.hashCode()) * 31) + this.extra2Game.hashCode()) * 31) + this.extra2Sever.hashCode()) * 31;
        String str = this.vendorCore;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.height) * 31) + this.width) * 31) + this.abEnvMap.hashCode()) * 31;
        List<String> list = this.rtcPodAbList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.middleWareAbList;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Map<String, Object> map = this.innerExtra;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        Integer num = this.llamaRecordQuality;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        List<String> list3 = this.supportOrientationCoreList;
        return iHashCode6 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        return "CreateXplayEngineData(gameId=" + this.gameId + ", channelId=" + this.channelId + ", extra2Game=" + this.extra2Game + ", extra2Sever=" + this.extra2Sever + ", vendorCore=" + this.vendorCore + ", height=" + this.height + ", width=" + this.width + ", abEnvMap=" + this.abEnvMap + ", rtcPodAbList=" + this.rtcPodAbList + ", middleWareAbList=" + this.middleWareAbList + ", innerExtra=" + this.innerExtra + ", llamaRecordQuality=" + this.llamaRecordQuality + ", supportOrientationCoreList=" + this.supportOrientationCoreList + ')';
    }

    public final Map<String, String> getAbEnvMap() {
        return this.abEnvMap;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final Map<String, Object> getExtra2Game() {
        return this.extra2Game;
    }

    public final Map<String, Object> getExtra2Sever() {
        return this.extra2Sever;
    }

    public final String getGameId() {
        return this.gameId;
    }

    public final int getHeight() {
        return this.height;
    }

    public final Map<String, Object> getInnerExtra() {
        return this.innerExtra;
    }

    public final Integer getLlamaRecordQuality() {
        return this.llamaRecordQuality;
    }

    public final List<String> getMiddleWareAbList() {
        return this.middleWareAbList;
    }

    public final List<String> getRtcPodAbList() {
        return this.rtcPodAbList;
    }

    public final List<String> getSupportOrientationCoreList() {
        return this.supportOrientationCoreList;
    }

    public final String getVendorCore() {
        return this.vendorCore;
    }

    public final int getWidth() {
        return this.width;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateXplayEngineData(String gameId, String channelId, Map<String, ? extends Object> extra2Game, Map<String, ? extends Object> extra2Sever, String str, int i, int i2, Map<String, String> abEnvMap, List<String> list, List<String> list2, Map<String, ? extends Object> map, Integer num, List<String> list3) {
        super(SCXMgr.EngineType.Xplay);
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(extra2Game, "extra2Game");
        Intrinsics.checkNotNullParameter(extra2Sever, "extra2Sever");
        Intrinsics.checkNotNullParameter(abEnvMap, "abEnvMap");
        this.gameId = gameId;
        this.channelId = channelId;
        this.extra2Game = extra2Game;
        this.extra2Sever = extra2Sever;
        this.vendorCore = str;
        this.height = i;
        this.width = i2;
        this.abEnvMap = abEnvMap;
        this.rtcPodAbList = list;
        this.middleWareAbList = list2;
        this.innerExtra = map;
        this.llamaRecordQuality = num;
        this.supportOrientationCoreList = list3;
    }
}
