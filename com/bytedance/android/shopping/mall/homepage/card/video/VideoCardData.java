package com.bytedance.android.shopping.mall.homepage.card.video;

import com.bytedance.android.ec.hybrid.list.entity.dto.ECParamsFromClientDTO;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonData;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.android.shopping.mall.homepage.card.live.LiveCardData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class VideoCardData {
    public static final Companion Companion = new Companion();

    @SerializedName("accessibility_label")
    public final String accessibilityLabel;

    @SerializedName("btm_cd")
    public final String btmCD;

    @SerializedName("card_common")
    public final CommonData.CardCommon cardCommon;

    @SerializedName("gold_coin_info")
    public final CommonData.CoinData coinData;

    @SerializedName("element_style")
    public final CommonData.ElementStyle elementStyle;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final CommonData.Extra extra;

    @SerializedName("ab_value")
    public final FavoriteVideoCardABValue favoriteVideoCardABValue;

    @SerializedName("ab_values")
    public final FavoriteVideoCardABValues favoriteVideoCardABValues;

    @SerializedName("impression")
    public final CommonData.Impression impression;

    @SerializedName("item_style")
    public final FavoriteItemStyle itemStyle;

    @SerializedName("live_header")
    public final Companion.LiveHeader liveHeader;

    @SerializedName("marketing_data")
    public final CommonData.MarketingData marketingData;

    @SerializedName("product")
    public final CommonData.Product product;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("show_just_now_ui")
    public final Boolean showJustNowUI;

    @SerializedName("type")
    public final Integer type;

    @SerializedName("user")
    public final CommonData.User user;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final Video video;

    @SerializedName("wind_vane_data")
    public final CommonData.WindVaneEventData windVaneData;
    public String windVaneHaveRcInfo;

    @SerializedName("wind_vane_params")
    public final Object windVaneParams;

    public static final class Companion {

        public static final class LiveHeader {

            @SerializedName("avatar")
            public final String avatar;

            @SerializedName("bcm_data")
            public final Map<String, String> bcmData;

            @SerializedName("btm_cd")
            public final String btmCD;

            @SerializedName("enter_live_icon")
            public final String enterLiveIcon;

            @SerializedName("event")
            public final LiveHeaderEvent event;

            @SerializedName("live_description")
            public final String liveDesc;

            @SerializedName("live_icon")
            public final String liveIcon;

            @SerializedName("nick_name")
            public final String nickName;

            @SerializedName("room_id")
            public final String roomID;

            @SerializedName("schema")
            public final String schema;

            @SerializedName("sec_uid")
            public final String secUid;

            public final LiveHeader copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, LiveHeaderEvent liveHeaderEvent, String str9, Map<String, String> map) {
                return new LiveHeader(str, str2, str3, str4, str5, str6, str7, str8, liveHeaderEvent, str9, map);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof LiveHeader)) {
                    return false;
                }
                LiveHeader liveHeader = (LiveHeader) obj;
                return Intrinsics.areEqual(this.roomID, liveHeader.roomID) && Intrinsics.areEqual(this.secUid, liveHeader.secUid) && Intrinsics.areEqual(this.avatar, liveHeader.avatar) && Intrinsics.areEqual(this.nickName, liveHeader.nickName) && Intrinsics.areEqual(this.liveDesc, liveHeader.liveDesc) && Intrinsics.areEqual(this.liveIcon, liveHeader.liveIcon) && Intrinsics.areEqual(this.enterLiveIcon, liveHeader.enterLiveIcon) && Intrinsics.areEqual(this.schema, liveHeader.schema) && Intrinsics.areEqual(this.event, liveHeader.event) && Intrinsics.areEqual(this.btmCD, liveHeader.btmCD) && Intrinsics.areEqual(this.bcmData, liveHeader.bcmData);
            }

            public int hashCode() {
                String str = this.roomID;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.secUid;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.avatar;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.nickName;
                int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.liveDesc;
                int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
                String str6 = this.liveIcon;
                int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
                String str7 = this.enterLiveIcon;
                int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
                String str8 = this.schema;
                int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
                LiveHeaderEvent liveHeaderEvent = this.event;
                int iHashCode9 = (iHashCode8 + (liveHeaderEvent == null ? 0 : liveHeaderEvent.hashCode())) * 31;
                String str9 = this.btmCD;
                int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
                Map<String, String> map = this.bcmData;
                return iHashCode10 + (map != null ? map.hashCode() : 0);
            }

            public String toString() {
                return "LiveHeader(roomID=" + this.roomID + ", secUid=" + this.secUid + ", avatar=" + this.avatar + ", nickName=" + this.nickName + ", liveDesc=" + this.liveDesc + ", liveIcon=" + this.liveIcon + ", enterLiveIcon=" + this.enterLiveIcon + ", schema=" + this.schema + ", event=" + this.event + ", btmCD=" + this.btmCD + ", bcmData=" + this.bcmData + ')';
            }

            public final String getAvatar() {
                return this.avatar;
            }

            public final Map<String, String> getBcmData() {
                return this.bcmData;
            }

            public final String getBtmCD() {
                return this.btmCD;
            }

            public final String getEnterLiveIcon() {
                return this.enterLiveIcon;
            }

            public final LiveHeaderEvent getEvent() {
                return this.event;
            }

            public final String getLiveDesc() {
                return this.liveDesc;
            }

            public final String getLiveIcon() {
                return this.liveIcon;
            }

            public final String getNickName() {
                return this.nickName;
            }

            public final String getRoomID() {
                return this.roomID;
            }

            public final String getSchema() {
                return this.schema;
            }

            public final String getSecUid() {
                return this.secUid;
            }

            public LiveHeader() {
                this(null, null, null, null, null, null, null, null, null, null, null);
            }

            public LiveHeader(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, LiveHeaderEvent liveHeaderEvent, String str9, Map<String, String> map) {
                this.roomID = str;
                this.secUid = str2;
                this.avatar = str3;
                this.nickName = str4;
                this.liveDesc = str5;
                this.liveIcon = str6;
                this.enterLiveIcon = str7;
                this.schema = str8;
                this.event = liveHeaderEvent;
                this.btmCD = str9;
                this.bcmData = map;
            }
        }

        /* loaded from: classes53.dex */
        public static final class LiveHeaderEvent {

            @SerializedName("video_live_header_click")
            public final LiveHeaderEventInner clickEvent;

            @SerializedName("video_live_header_show")
            public final LiveHeaderEventInner showEvent;

            public final LiveHeaderEvent copy(LiveHeaderEventInner liveHeaderEventInner, LiveHeaderEventInner liveHeaderEventInner2) {
                return new LiveHeaderEvent(liveHeaderEventInner, liveHeaderEventInner2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof LiveHeaderEvent)) {
                    return false;
                }
                LiveHeaderEvent liveHeaderEvent = (LiveHeaderEvent) obj;
                return Intrinsics.areEqual(this.showEvent, liveHeaderEvent.showEvent) && Intrinsics.areEqual(this.clickEvent, liveHeaderEvent.clickEvent);
            }

            public int hashCode() {
                LiveHeaderEventInner liveHeaderEventInner = this.showEvent;
                int iHashCode = (liveHeaderEventInner == null ? 0 : liveHeaderEventInner.hashCode()) * 31;
                LiveHeaderEventInner liveHeaderEventInner2 = this.clickEvent;
                return iHashCode + (liveHeaderEventInner2 != null ? liveHeaderEventInner2.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LiveHeaderEvent(showEvent=");
                sb.append(this.showEvent);
                sb.append(", clickEvent=");
                sb.append(this.clickEvent);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final LiveHeaderEventInner getClickEvent() {
                return this.clickEvent;
            }

            public final LiveHeaderEventInner getShowEvent() {
                return this.showEvent;
            }

            public LiveHeaderEvent() {
                this(null, null);
            }

            public LiveHeaderEvent(LiveHeaderEventInner liveHeaderEventInner, LiveHeaderEventInner liveHeaderEventInner2) {
                this.showEvent = liveHeaderEventInner;
                this.clickEvent = liveHeaderEventInner2;
            }
        }

        /* loaded from: classes53.dex */
        public static final class LiveHeaderEventInner {

            @SerializedName("params")
            public Map<String, Object> params;

            @SerializedName("params_from_client")
            public List<ECParamsFromClientDTO> paramsFromClient;

            public final LiveHeaderEventInner copy(Map<String, Object> map, List<ECParamsFromClientDTO> list) {
                return new LiveHeaderEventInner(map, list);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof LiveHeaderEventInner)) {
                    return false;
                }
                LiveHeaderEventInner liveHeaderEventInner = (LiveHeaderEventInner) obj;
                return Intrinsics.areEqual(this.params, liveHeaderEventInner.params) && Intrinsics.areEqual(this.paramsFromClient, liveHeaderEventInner.paramsFromClient);
            }

            public int hashCode() {
                Map<String, Object> map = this.params;
                int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
                List<ECParamsFromClientDTO> list = this.paramsFromClient;
                return iHashCode + (list != null ? list.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LiveHeaderEventInner(params=");
                sb.append(this.params);
                sb.append(", paramsFromClient=");
                sb.append(this.paramsFromClient);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final Map<String, Object> getParams() {
                return this.params;
            }

            public final List<ECParamsFromClientDTO> getParamsFromClient() {
                return this.paramsFromClient;
            }

            public LiveHeaderEventInner() {
                this(null, null);
            }

            public final void setParams(Map<String, Object> map) {
                this.params = map;
            }

            public final void setParamsFromClient(List<ECParamsFromClientDTO> list) {
                this.paramsFromClient = list;
            }

            public LiveHeaderEventInner(Map<String, Object> map, List<ECParamsFromClientDTO> list) {
                this.params = map;
                this.paramsFromClient = list;
            }
        }
    }

    public static final class Video {

        @SerializedName("addr")
        public final Addr addr;

        @SerializedName("addr_h265")
        public final AddrH265 addrH265;

        @SerializedName("cover")
        public final Cover cover;

        @SerializedName("desc")
        public final String desc;

        @SerializedName("id")
        public final String id;

        @SerializedName("item_id")
        public final String itemId;

        @SerializedName("seconds")
        public final Integer seconds;

        public final Video copy(String str, String str2, Integer num, Cover cover, Addr addr, AddrH265 addrH265, String str3) {
            return new Video(str, str2, num, cover, addr, addrH265, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Video)) {
                return false;
            }
            Video video = (Video) obj;
            return Intrinsics.areEqual(this.id, video.id) && Intrinsics.areEqual(this.itemId, video.itemId) && Intrinsics.areEqual(this.seconds, video.seconds) && Intrinsics.areEqual(this.cover, video.cover) && Intrinsics.areEqual(this.addr, video.addr) && Intrinsics.areEqual(this.addrH265, video.addrH265) && Intrinsics.areEqual(this.desc, video.desc);
        }

        public int hashCode() {
            String str = this.id;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.itemId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.seconds;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            Cover cover = this.cover;
            int iHashCode4 = (iHashCode3 + (cover == null ? 0 : cover.hashCode())) * 31;
            Addr addr = this.addr;
            int iHashCode5 = (iHashCode4 + (addr == null ? 0 : addr.hashCode())) * 31;
            AddrH265 addrH265 = this.addrH265;
            int iHashCode6 = (iHashCode5 + (addrH265 == null ? 0 : addrH265.hashCode())) * 31;
            String str3 = this.desc;
            return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Video(id=");
            sb.append(this.id);
            sb.append(", itemId=");
            sb.append(this.itemId);
            sb.append(", seconds=");
            sb.append(this.seconds);
            sb.append(", cover=");
            sb.append(this.cover);
            sb.append(", addr=");
            sb.append(this.addr);
            sb.append(", addrH265=");
            sb.append(this.addrH265);
            sb.append(", desc=");
            sb.append(this.desc);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public static final class Addr {

            @SerializedName("data_size")
            public final Integer dataSize;

            @SerializedName("file_cs")
            public final String fileCs;

            @SerializedName("file_hash")
            public final String fileHash;

            @SerializedName("height")
            public final Integer height;

            @SerializedName("uri")
            public final String uri;

            @SerializedName("url_key")
            public final String urlKey;

            @SerializedName("url_list")
            public final List<String> urlList;

            @SerializedName("width")
            public final Integer width;

            public final Addr copy(String str, List<String> list, Integer num, Integer num2, String str2, Integer num3, String str3, String str4) {
                return new Addr(str, list, num, num2, str2, num3, str3, str4);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Addr)) {
                    return false;
                }
                Addr addr = (Addr) obj;
                return Intrinsics.areEqual(this.uri, addr.uri) && Intrinsics.areEqual(this.urlList, addr.urlList) && Intrinsics.areEqual(this.width, addr.width) && Intrinsics.areEqual(this.height, addr.height) && Intrinsics.areEqual(this.urlKey, addr.urlKey) && Intrinsics.areEqual(this.dataSize, addr.dataSize) && Intrinsics.areEqual(this.fileHash, addr.fileHash) && Intrinsics.areEqual(this.fileCs, addr.fileCs);
            }

            public int hashCode() {
                String str = this.uri;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                List<String> list = this.urlList;
                int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
                Integer num = this.width;
                int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
                Integer num2 = this.height;
                int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
                String str2 = this.urlKey;
                int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
                Integer num3 = this.dataSize;
                int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
                String str3 = this.fileHash;
                int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.fileCs;
                return iHashCode7 + (str4 != null ? str4.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Addr(uri=");
                sb.append(this.uri);
                sb.append(", urlList=");
                sb.append(this.urlList);
                sb.append(", width=");
                sb.append(this.width);
                sb.append(", height=");
                sb.append(this.height);
                sb.append(", urlKey=");
                sb.append(this.urlKey);
                sb.append(", dataSize=");
                sb.append(this.dataSize);
                sb.append(", fileHash=");
                sb.append(this.fileHash);
                sb.append(", fileCs=");
                sb.append(this.fileCs);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final Integer getDataSize() {
                return this.dataSize;
            }

            public final String getFileCs() {
                return this.fileCs;
            }

            public final String getFileHash() {
                return this.fileHash;
            }

            public final Integer getHeight() {
                return this.height;
            }

            public final String getUri() {
                return this.uri;
            }

            public final String getUrlKey() {
                return this.urlKey;
            }

            public final List<String> getUrlList() {
                return this.urlList;
            }

            public final Integer getWidth() {
                return this.width;
            }

            public Addr() {
                this(null, null, null, null, null, null, null, null);
            }

            public Addr(String str, List<String> list, Integer num, Integer num2, String str2, Integer num3, String str3, String str4) {
                this.uri = str;
                this.urlList = list;
                this.width = num;
                this.height = num2;
                this.urlKey = str2;
                this.dataSize = num3;
                this.fileHash = str3;
                this.fileCs = str4;
            }
        }

        public static final class AddrH265 {

            @SerializedName("data_size")
            public final Integer dataSize;

            @SerializedName("file_cs")
            public final String fileCs;

            @SerializedName("file_hash")
            public final String fileHash;

            @SerializedName("height")
            public final Integer height;

            @SerializedName("uri")
            public final String uri;

            @SerializedName("url_key")
            public final String urlKey;

            @SerializedName("url_list")
            public final List<String> urlList;

            @SerializedName("width")
            public final Integer width;

            public final AddrH265 copy(String str, List<String> list, Integer num, Integer num2, String str2, Integer num3, String str3, String str4) {
                return new AddrH265(str, list, num, num2, str2, num3, str3, str4);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AddrH265)) {
                    return false;
                }
                AddrH265 addrH265 = (AddrH265) obj;
                return Intrinsics.areEqual(this.uri, addrH265.uri) && Intrinsics.areEqual(this.urlList, addrH265.urlList) && Intrinsics.areEqual(this.width, addrH265.width) && Intrinsics.areEqual(this.height, addrH265.height) && Intrinsics.areEqual(this.urlKey, addrH265.urlKey) && Intrinsics.areEqual(this.dataSize, addrH265.dataSize) && Intrinsics.areEqual(this.fileHash, addrH265.fileHash) && Intrinsics.areEqual(this.fileCs, addrH265.fileCs);
            }

            public int hashCode() {
                String str = this.uri;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                List<String> list = this.urlList;
                int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
                Integer num = this.width;
                int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
                Integer num2 = this.height;
                int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
                String str2 = this.urlKey;
                int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
                Integer num3 = this.dataSize;
                int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
                String str3 = this.fileHash;
                int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.fileCs;
                return iHashCode7 + (str4 != null ? str4.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AddrH265(uri=");
                sb.append(this.uri);
                sb.append(", urlList=");
                sb.append(this.urlList);
                sb.append(", width=");
                sb.append(this.width);
                sb.append(", height=");
                sb.append(this.height);
                sb.append(", urlKey=");
                sb.append(this.urlKey);
                sb.append(", dataSize=");
                sb.append(this.dataSize);
                sb.append(", fileHash=");
                sb.append(this.fileHash);
                sb.append(", fileCs=");
                sb.append(this.fileCs);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final Integer getDataSize() {
                return this.dataSize;
            }

            public final String getFileCs() {
                return this.fileCs;
            }

            public final String getFileHash() {
                return this.fileHash;
            }

            public final Integer getHeight() {
                return this.height;
            }

            public final String getUri() {
                return this.uri;
            }

            public final String getUrlKey() {
                return this.urlKey;
            }

            public final List<String> getUrlList() {
                return this.urlList;
            }

            public final Integer getWidth() {
                return this.width;
            }

            public AddrH265() {
                this(null, null, null, null, null, null, null, null);
            }

            public AddrH265(String str, List<String> list, Integer num, Integer num2, String str2, Integer num3, String str3, String str4) {
                this.uri = str;
                this.urlList = list;
                this.width = num;
                this.height = num2;
                this.urlKey = str2;
                this.dataSize = num3;
                this.fileHash = str3;
                this.fileCs = str4;
            }
        }

        /* loaded from: classes.dex */
        public static final class Cover {

            @SerializedName("height")
            public final Integer height;

            @SerializedName("uri")
            public final String uri;

            @SerializedName("url_list")
            public final List<String> urlList;

            @SerializedName("width")
            public final Integer width;

            public final Cover copy(String str, List<String> list, Integer num, Integer num2) {
                return new Cover(str, list, num, num2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Cover)) {
                    return false;
                }
                Cover cover = (Cover) obj;
                return Intrinsics.areEqual(this.uri, cover.uri) && Intrinsics.areEqual(this.urlList, cover.urlList) && Intrinsics.areEqual(this.width, cover.width) && Intrinsics.areEqual(this.height, cover.height);
            }

            public int hashCode() {
                String str = this.uri;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                List<String> list = this.urlList;
                int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
                Integer num = this.width;
                int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
                Integer num2 = this.height;
                return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Cover(uri=");
                sb.append(this.uri);
                sb.append(", urlList=");
                sb.append(this.urlList);
                sb.append(", width=");
                sb.append(this.width);
                sb.append(", height=");
                sb.append(this.height);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final Integer getHeight() {
                return this.height;
            }

            public final String getUri() {
                return this.uri;
            }

            public final List<String> getUrlList() {
                return this.urlList;
            }

            public final Integer getWidth() {
                return this.width;
            }

            public Cover() {
                this(null, null, null, null);
            }

            public Cover(String str, List<String> list, Integer num, Integer num2) {
                this.uri = str;
                this.urlList = list;
                this.width = num;
                this.height = num2;
            }
        }

        public final Addr getAddr() {
            return this.addr;
        }

        public final AddrH265 getAddrH265() {
            return this.addrH265;
        }

        public final Cover getCover() {
            return this.cover;
        }

        public final String getDesc() {
            return this.desc;
        }

        public final String getId() {
            return this.id;
        }

        public final String getItemId() {
            return this.itemId;
        }

        public final Integer getSeconds() {
            return this.seconds;
        }

        public Video() {
            this(null, null, null, null, null, null, null);
        }

        public Video(String str, String str2, Integer num, Cover cover, Addr addr, AddrH265 addrH265, String str3) {
            this.id = str;
            this.itemId = str2;
            this.seconds = num;
            this.cover = cover;
            this.addr = addr;
            this.addrH265 = addrH265;
            this.desc = str3;
        }
    }

    public static final class FavoriteItemStyle {

        @SerializedName("item_corner_radius")
        public Double itemCornerRadius;

        @SerializedName("item_theme_color")
        public String itemThemeColor;

        public final FavoriteItemStyle copy(Double d, String str) {
            return new FavoriteItemStyle(d, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FavoriteItemStyle)) {
                return false;
            }
            FavoriteItemStyle favoriteItemStyle = (FavoriteItemStyle) obj;
            return Intrinsics.areEqual((Object) this.itemCornerRadius, (Object) favoriteItemStyle.itemCornerRadius) && Intrinsics.areEqual(this.itemThemeColor, favoriteItemStyle.itemThemeColor);
        }

        public int hashCode() {
            Double d = this.itemCornerRadius;
            int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
            String str = this.itemThemeColor;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FavoriteItemStyle(itemCornerRadius=");
            sb.append(this.itemCornerRadius);
            sb.append(", itemThemeColor=");
            sb.append(this.itemThemeColor);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Double getItemCornerRadius() {
            return this.itemCornerRadius;
        }

        public final String getItemThemeColor() {
            return this.itemThemeColor;
        }

        public FavoriteItemStyle() {
            this(null, null);
        }

        public final void setItemCornerRadius(Double d) {
            this.itemCornerRadius = d;
        }

        public final void setItemThemeColor(String str) {
            this.itemThemeColor = str;
        }

        public FavoriteItemStyle(Double d, String str) {
            this.itemCornerRadius = d;
            this.itemThemeColor = str;
        }
    }

    public static final class FavoriteVideoCardABValue {

        @SerializedName("feed_card_scale")
        public final Float feedCardScale;

        @SerializedName("feed_ui_style")
        public final Integer feedUIStyle;

        public final FavoriteVideoCardABValue copy(Integer num, Float f) {
            return new FavoriteVideoCardABValue(num, f);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FavoriteVideoCardABValue)) {
                return false;
            }
            FavoriteVideoCardABValue favoriteVideoCardABValue = (FavoriteVideoCardABValue) obj;
            return Intrinsics.areEqual(this.feedUIStyle, favoriteVideoCardABValue.feedUIStyle) && Intrinsics.areEqual((Object) this.feedCardScale, (Object) favoriteVideoCardABValue.feedCardScale);
        }

        public int hashCode() {
            Integer num = this.feedUIStyle;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Float f = this.feedCardScale;
            return iHashCode + (f != null ? f.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FavoriteVideoCardABValue(feedUIStyle=");
            sb.append(this.feedUIStyle);
            sb.append(", feedCardScale=");
            sb.append(this.feedCardScale);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Float getFeedCardScale() {
            return this.feedCardScale;
        }

        public final Integer getFeedUIStyle() {
            return this.feedUIStyle;
        }

        public FavoriteVideoCardABValue() {
            this(null, null);
        }

        public FavoriteVideoCardABValue(Integer num, Float f) {
            this.feedUIStyle = num;
            this.feedCardScale = f;
        }
    }

    public static final class FavoriteVideoCardABValues {

        @SerializedName("coin_label_style")
        public final Integer coinLabelStyle;

        @SerializedName("hide_video_desc")
        public final Boolean hideVideoDesc;

        @SerializedName("hide_video_time")
        public final Boolean hideVideoTime;

        @SerializedName("new_padding")
        public final Boolean newPadding;

        @SerializedName("toutiao_ab_param")
        public final LiveCardData.TTFavoriteLiveCardABParam ttABParam;

        @SerializedName("is_ui_compact")
        public final Boolean uiCompact;

        @SerializedName("use_same_height")
        public final String useSameHeight;

        public final FavoriteVideoCardABValues copy(Boolean bool, Boolean bool2, Boolean bool3, String str, Boolean bool4, Integer num, LiveCardData.TTFavoriteLiveCardABParam tTFavoriteLiveCardABParam) {
            return new FavoriteVideoCardABValues(bool, bool2, bool3, str, bool4, num, tTFavoriteLiveCardABParam);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FavoriteVideoCardABValues)) {
                return false;
            }
            FavoriteVideoCardABValues favoriteVideoCardABValues = (FavoriteVideoCardABValues) obj;
            return Intrinsics.areEqual(this.newPadding, favoriteVideoCardABValues.newPadding) && Intrinsics.areEqual(this.hideVideoTime, favoriteVideoCardABValues.hideVideoTime) && Intrinsics.areEqual(this.hideVideoDesc, favoriteVideoCardABValues.hideVideoDesc) && Intrinsics.areEqual(this.useSameHeight, favoriteVideoCardABValues.useSameHeight) && Intrinsics.areEqual(this.uiCompact, favoriteVideoCardABValues.uiCompact) && Intrinsics.areEqual(this.coinLabelStyle, favoriteVideoCardABValues.coinLabelStyle) && Intrinsics.areEqual(this.ttABParam, favoriteVideoCardABValues.ttABParam);
        }

        public int hashCode() {
            Boolean bool = this.newPadding;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Boolean bool2 = this.hideVideoTime;
            int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            Boolean bool3 = this.hideVideoDesc;
            int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
            String str = this.useSameHeight;
            int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
            Boolean bool4 = this.uiCompact;
            int iHashCode5 = (iHashCode4 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
            Integer num = this.coinLabelStyle;
            int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
            LiveCardData.TTFavoriteLiveCardABParam tTFavoriteLiveCardABParam = this.ttABParam;
            return iHashCode6 + (tTFavoriteLiveCardABParam != null ? tTFavoriteLiveCardABParam.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FavoriteVideoCardABValues(newPadding=");
            sb.append(this.newPadding);
            sb.append(", hideVideoTime=");
            sb.append(this.hideVideoTime);
            sb.append(", hideVideoDesc=");
            sb.append(this.hideVideoDesc);
            sb.append(", useSameHeight=");
            sb.append(this.useSameHeight);
            sb.append(", uiCompact=");
            sb.append(this.uiCompact);
            sb.append(", coinLabelStyle=");
            sb.append(this.coinLabelStyle);
            sb.append(", ttABParam=");
            sb.append(this.ttABParam);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Integer getCoinLabelStyle() {
            return this.coinLabelStyle;
        }

        public final Boolean getHideVideoDesc() {
            return this.hideVideoDesc;
        }

        public final Boolean getHideVideoTime() {
            return this.hideVideoTime;
        }

        public final Boolean getNewPadding() {
            return this.newPadding;
        }

        public final LiveCardData.TTFavoriteLiveCardABParam getTtABParam() {
            return this.ttABParam;
        }

        public final Boolean getUiCompact() {
            return this.uiCompact;
        }

        public final String getUseSameHeight() {
            return this.useSameHeight;
        }

        public FavoriteVideoCardABValues() {
            this(Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, null, Boolean.FALSE, null, null);
        }

        public final Map<String, Object> toMap() {
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("new_padding", this.newPadding), TuplesKt.to("is_ui_compact", this.uiCompact), TuplesKt.to("use_same_height", this.useSameHeight));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mapMutableMapOf.entrySet()) {
                if (entry.getValue() != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return linkedHashMap;
        }

        public FavoriteVideoCardABValues(Boolean bool, Boolean bool2, Boolean bool3, String str, Boolean bool4, Integer num, LiveCardData.TTFavoriteLiveCardABParam tTFavoriteLiveCardABParam) {
            this.newPadding = bool;
            this.hideVideoTime = bool2;
            this.hideVideoDesc = bool3;
            this.useSameHeight = str;
            this.uiCompact = bool4;
            this.coinLabelStyle = num;
            this.ttABParam = tTFavoriteLiveCardABParam;
        }
    }

    public static final class TTFavoriteVideoCardABParam {

        @SerializedName("task_tab_show_exp_group")
        public final String taskExpGroup;

        public final TTFavoriteVideoCardABParam copy(String str) {
            return new TTFavoriteVideoCardABParam(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TTFavoriteVideoCardABParam) && Intrinsics.areEqual(this.taskExpGroup, ((TTFavoriteVideoCardABParam) obj).taskExpGroup);
        }

        public int hashCode() {
            String str = this.taskExpGroup;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TTFavoriteVideoCardABParam(taskExpGroup=");
            sb.append(this.taskExpGroup);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getTaskExpGroup() {
            return this.taskExpGroup;
        }

        public TTFavoriteVideoCardABParam() {
            this(null);
        }

        public TTFavoriteVideoCardABParam(String str) {
            this.taskExpGroup = str;
        }
    }

    public final String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    public final String getBtmCD() {
        return this.btmCD;
    }

    public final CommonData.CardCommon getCardCommon() {
        return this.cardCommon;
    }

    public final CommonData.CoinData getCoinData() {
        return this.coinData;
    }

    public final CommonData.ElementStyle getElementStyle() {
        return this.elementStyle;
    }

    public final CommonData.Extra getExtra() {
        return this.extra;
    }

    public final FavoriteVideoCardABValue getFavoriteVideoCardABValue() {
        return this.favoriteVideoCardABValue;
    }

    public final FavoriteVideoCardABValues getFavoriteVideoCardABValues() {
        return this.favoriteVideoCardABValues;
    }

    public final CommonData.Impression getImpression() {
        return this.impression;
    }

    public final FavoriteItemStyle getItemStyle() {
        return this.itemStyle;
    }

    public final Companion.LiveHeader getLiveHeader() {
        return this.liveHeader;
    }

    public final CommonData.MarketingData getMarketingData() {
        return this.marketingData;
    }

    public final CommonData.Product getProduct() {
        return this.product;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final Boolean getShowJustNowUI() {
        return this.showJustNowUI;
    }

    public final Integer getType() {
        return this.type;
    }

    public final CommonData.User getUser() {
        return this.user;
    }

    public final Video getVideo() {
        return this.video;
    }

    public final CommonData.WindVaneEventData getWindVaneData() {
        return this.windVaneData;
    }

    public final Object getWindVaneParams() {
        return this.windVaneParams;
    }

    public VideoCardData() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final String rcPriorityFromProduct() {
        String recommendInfo;
        String recommendInfo2;
        CommonData.Product product = this.product;
        if (product != null && (recommendInfo2 = product.getRecommendInfo()) != null && recommendInfo2.length() > 0) {
            return recommendInfo2;
        }
        CommonData.Extra extra = this.extra;
        if (extra != null && (recommendInfo = extra.getRecommendInfo()) != null) {
            return recommendInfo;
        }
        return null;
    }

    public final Object carryRCInfoWindVaneParams() {
        String recommendInfo;
        String str = this.windVaneHaveRcInfo;
        if (str != null) {
            return str;
        }
        CommonData.Extra extra = this.extra;
        if (extra != null && (recommendInfo = extra.getRecommendInfo()) != null) {
            String strLJJIJ = ToolsKt.LJJIJ(String.valueOf(this.windVaneParams), recommendInfo);
            this.windVaneHaveRcInfo = strLJJIJ;
            return strLJJIJ;
        }
        return String.valueOf(this.windVaneParams);
    }

    public VideoCardData(Integer num, CommonData.Product product, CommonData.User user, Video video, Companion.LiveHeader liveHeader, CommonData.Impression impression, CommonData.CardCommon cardCommon, CommonData.Extra extra, String str, CommonData.MarketingData marketingData, CommonData.CoinData coinData, FavoriteVideoCardABValue favoriteVideoCardABValue, FavoriteVideoCardABValues favoriteVideoCardABValues, FavoriteItemStyle favoriteItemStyle, Boolean bool, CommonData.WindVaneEventData windVaneEventData, Object obj, CommonData.ElementStyle elementStyle, String str2, String str3) {
        this.type = num;
        this.product = product;
        this.user = user;
        this.video = video;
        this.liveHeader = liveHeader;
        this.impression = impression;
        this.cardCommon = cardCommon;
        this.extra = extra;
        this.schema = str;
        this.marketingData = marketingData;
        this.coinData = coinData;
        this.favoriteVideoCardABValue = favoriteVideoCardABValue;
        this.favoriteVideoCardABValues = favoriteVideoCardABValues;
        this.itemStyle = favoriteItemStyle;
        this.showJustNowUI = bool;
        this.windVaneData = windVaneEventData;
        this.windVaneParams = obj;
        this.elementStyle = elementStyle;
        this.accessibilityLabel = str2;
        this.btmCD = str3;
    }
}
