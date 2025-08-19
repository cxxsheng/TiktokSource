package com.bytedance.locallife.live.goodsshelves.bean;

import X.C2342731GgO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class LiveGoodsShelvesResponse implements Serializable {
    public static final C2342731GgO Companion = new Object() { // from class: X.1GgO
    };
    public final String agg_card_id;
    public final String agg_web_url;
    public final LiveLocalLifeCardBanner card_banner;
    public final List<LiveGoodsShelvesCard> card_list;
    public final List<Object> card_tab_info;

    @SerializedName("client_style_config")
    public final ClientStyleConfig clientStyleConfig;

    @SerializedName("common_session")
    public Map<String, ? extends Object> commonSession;
    public final LiveGoodsShelvesController controller;
    public int dataType;
    public final boolean degrade_switch;
    public final ServerTimeExtra extra;

    @SerializedName("extra_log")
    public Map<String, ? extends Object> extraLog;
    public final Boolean hide_consult_btn;
    public Boolean isTalentShowcase;
    public final int live_room_type;

    @SerializedName("lynx_bottom_bar_data")
    public Map<String, ? extends Object> lynxBottomBarData;

    @SerializedName("lynx_common_data")
    public Map<String, ? extends Object> lynxCommonData;
    public LynxTopbarData lynxTopbarData;
    public Map<String, ? extends Object> lynx_topbar_data;
    public final MemberSchema member_schema;

    @SerializedName("next_offset")
    public int nextOffset;

    @SerializedName("offset")
    public final int offset;

    @SerializedName("perf_log")
    public Map<String, Object> perfLog;

    @SerializedName("refresh_config")
    public final RefreshConfig refreshConfig;
    public final String request_id;

    @SerializedName("selected_tab_id")
    public final int selectedTabId;

    @SerializedName("selling_point_data")
    public Map<String, ? extends Object> selling_point_data;

    @SerializedName("server_extra_info")
    public final String serverExtraInfo;
    public final long server_time;
    public final int status_code;
    public final String status_msg;
    public final int total;
    public final LiveLocalLifeUserLocation user_location;

    @SerializedName("version")
    public final String version;

    public final LiveGoodsShelvesResponse copy(String agg_card_id, int i, LiveLocalLifeCardBanner liveLocalLifeCardBanner, String agg_web_url, List<LiveGoodsShelvesCard> list, List<Object> list2, LiveGoodsShelvesController liveGoodsShelvesController, LiveLocalLifeUserLocation liveLocalLifeUserLocation, boolean z, long j, int i2, String status_msg, Boolean bool, int i3, String str, MemberSchema memberSchema, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, Map<String, ? extends Object> map3, ClientStyleConfig clientStyleConfig, Map<String, ? extends Object> map4, Map<String, ? extends Object> map5, String str2, String str3, ServerTimeExtra serverTimeExtra, Map<String, Object> map6, RefreshConfig refreshConfig, Map<String, ? extends Object> map7, int i4, int i5, int i6) {
        Intrinsics.checkNotNullParameter(agg_card_id, "agg_card_id");
        Intrinsics.checkNotNullParameter(agg_web_url, "agg_web_url");
        Intrinsics.checkNotNullParameter(status_msg, "status_msg");
        return new LiveGoodsShelvesResponse(agg_card_id, i, liveLocalLifeCardBanner, agg_web_url, list, list2, liveGoodsShelvesController, liveLocalLifeUserLocation, z, j, i2, status_msg, bool, i3, str, memberSchema, map, map2, map3, clientStyleConfig, map4, map5, str2, str3, serverTimeExtra, map6, refreshConfig, map7, i4, i5, i6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveGoodsShelvesResponse)) {
            return false;
        }
        LiveGoodsShelvesResponse liveGoodsShelvesResponse = (LiveGoodsShelvesResponse) obj;
        return Intrinsics.areEqual(this.agg_card_id, liveGoodsShelvesResponse.agg_card_id) && this.live_room_type == liveGoodsShelvesResponse.live_room_type && Intrinsics.areEqual(this.card_banner, liveGoodsShelvesResponse.card_banner) && Intrinsics.areEqual(this.agg_web_url, liveGoodsShelvesResponse.agg_web_url) && Intrinsics.areEqual(this.card_list, liveGoodsShelvesResponse.card_list) && Intrinsics.areEqual(this.card_tab_info, liveGoodsShelvesResponse.card_tab_info) && Intrinsics.areEqual(this.controller, liveGoodsShelvesResponse.controller) && Intrinsics.areEqual(this.user_location, liveGoodsShelvesResponse.user_location) && this.degrade_switch == liveGoodsShelvesResponse.degrade_switch && this.server_time == liveGoodsShelvesResponse.server_time && this.status_code == liveGoodsShelvesResponse.status_code && Intrinsics.areEqual(this.status_msg, liveGoodsShelvesResponse.status_msg) && Intrinsics.areEqual(this.hide_consult_btn, liveGoodsShelvesResponse.hide_consult_btn) && this.total == liveGoodsShelvesResponse.total && Intrinsics.areEqual(this.request_id, liveGoodsShelvesResponse.request_id) && Intrinsics.areEqual(this.member_schema, liveGoodsShelvesResponse.member_schema) && Intrinsics.areEqual(this.lynx_topbar_data, liveGoodsShelvesResponse.lynx_topbar_data) && Intrinsics.areEqual(this.extraLog, liveGoodsShelvesResponse.extraLog) && Intrinsics.areEqual(this.commonSession, liveGoodsShelvesResponse.commonSession) && Intrinsics.areEqual(this.clientStyleConfig, liveGoodsShelvesResponse.clientStyleConfig) && Intrinsics.areEqual(this.lynxCommonData, liveGoodsShelvesResponse.lynxCommonData) && Intrinsics.areEqual(this.lynxBottomBarData, liveGoodsShelvesResponse.lynxBottomBarData) && Intrinsics.areEqual(this.serverExtraInfo, liveGoodsShelvesResponse.serverExtraInfo) && Intrinsics.areEqual(this.version, liveGoodsShelvesResponse.version) && Intrinsics.areEqual(this.extra, liveGoodsShelvesResponse.extra) && Intrinsics.areEqual(this.perfLog, liveGoodsShelvesResponse.perfLog) && Intrinsics.areEqual(this.refreshConfig, liveGoodsShelvesResponse.refreshConfig) && Intrinsics.areEqual(this.selling_point_data, liveGoodsShelvesResponse.selling_point_data) && this.nextOffset == liveGoodsShelvesResponse.nextOffset && this.offset == liveGoodsShelvesResponse.offset && this.selectedTabId == liveGoodsShelvesResponse.selectedTabId;
    }

    public int hashCode() {
        int iHashCode = ((this.agg_card_id.hashCode() * 31) + this.live_room_type) * 31;
        LiveLocalLifeCardBanner liveLocalLifeCardBanner = this.card_banner;
        int iHashCode2 = (((iHashCode + (liveLocalLifeCardBanner == null ? 0 : liveLocalLifeCardBanner.hashCode())) * 31) + this.agg_web_url.hashCode()) * 31;
        List<LiveGoodsShelvesCard> list = this.card_list;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<Object> list2 = this.card_tab_info;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        LiveGoodsShelvesController liveGoodsShelvesController = this.controller;
        int iHashCode5 = (iHashCode4 + (liveGoodsShelvesController == null ? 0 : liveGoodsShelvesController.hashCode())) * 31;
        LiveLocalLifeUserLocation liveLocalLifeUserLocation = this.user_location;
        int iHashCode6 = (iHashCode5 + (liveLocalLifeUserLocation == null ? 0 : liveLocalLifeUserLocation.hashCode())) * 31;
        int i = this.degrade_switch ? 1231 : 1237;
        long j = this.server_time;
        int iHashCode7 = (((((((iHashCode6 + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.status_code) * 31) + this.status_msg.hashCode()) * 31;
        Boolean bool = this.hide_consult_btn;
        int iHashCode8 = (((iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31) + this.total) * 31;
        String str = this.request_id;
        int iHashCode9 = (iHashCode8 + (str == null ? 0 : str.hashCode())) * 31;
        MemberSchema memberSchema = this.member_schema;
        int iHashCode10 = (iHashCode9 + (memberSchema == null ? 0 : memberSchema.hashCode())) * 31;
        Map<String, ? extends Object> map = this.lynx_topbar_data;
        int iHashCode11 = (iHashCode10 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, ? extends Object> map2 = this.extraLog;
        int iHashCode12 = (iHashCode11 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, ? extends Object> map3 = this.commonSession;
        int iHashCode13 = (iHashCode12 + (map3 == null ? 0 : map3.hashCode())) * 31;
        ClientStyleConfig clientStyleConfig = this.clientStyleConfig;
        int iHashCode14 = (iHashCode13 + (clientStyleConfig == null ? 0 : clientStyleConfig.hashCode())) * 31;
        Map<String, ? extends Object> map4 = this.lynxCommonData;
        int iHashCode15 = (iHashCode14 + (map4 == null ? 0 : map4.hashCode())) * 31;
        Map<String, ? extends Object> map5 = this.lynxBottomBarData;
        int iHashCode16 = (iHashCode15 + (map5 == null ? 0 : map5.hashCode())) * 31;
        String str2 = this.serverExtraInfo;
        int iHashCode17 = (iHashCode16 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.version;
        int iHashCode18 = (iHashCode17 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ServerTimeExtra serverTimeExtra = this.extra;
        int iHashCode19 = (iHashCode18 + (serverTimeExtra == null ? 0 : serverTimeExtra.hashCode())) * 31;
        Map<String, Object> map6 = this.perfLog;
        int iHashCode20 = (iHashCode19 + (map6 == null ? 0 : map6.hashCode())) * 31;
        RefreshConfig refreshConfig = this.refreshConfig;
        int iHashCode21 = (iHashCode20 + (refreshConfig == null ? 0 : refreshConfig.hashCode())) * 31;
        Map<String, ? extends Object> map7 = this.selling_point_data;
        return ((((((iHashCode21 + (map7 != null ? map7.hashCode() : 0)) * 31) + this.nextOffset) * 31) + this.offset) * 31) + this.selectedTabId;
    }

    public String toString() {
        return "LiveGoodsShelvesResponse(agg_card_id=" + this.agg_card_id + ", live_room_type=" + this.live_room_type + ", card_banner=" + this.card_banner + ", agg_web_url=" + this.agg_web_url + ", card_list=" + this.card_list + ", card_tab_info=" + this.card_tab_info + ", controller=" + this.controller + ", user_location=" + this.user_location + ", degrade_switch=" + this.degrade_switch + ", server_time=" + this.server_time + ", status_code=" + this.status_code + ", status_msg=" + this.status_msg + ", hide_consult_btn=" + this.hide_consult_btn + ", total=" + this.total + ", request_id=" + this.request_id + ", member_schema=" + this.member_schema + ", lynx_topbar_data=" + this.lynx_topbar_data + ", extraLog=" + this.extraLog + ", commonSession=" + this.commonSession + ", clientStyleConfig=" + this.clientStyleConfig + ", lynxCommonData=" + this.lynxCommonData + ", lynxBottomBarData=" + this.lynxBottomBarData + ", serverExtraInfo=" + this.serverExtraInfo + ", version=" + this.version + ", extra=" + this.extra + ", perfLog=" + this.perfLog + ", refreshConfig=" + this.refreshConfig + ", selling_point_data=" + this.selling_point_data + ", nextOffset=" + this.nextOffset + ", offset=" + this.offset + ", selectedTabId=" + this.selectedTabId + ')';
    }

    public final String getAgg_card_id() {
        return this.agg_card_id;
    }

    public final String getAgg_web_url() {
        return this.agg_web_url;
    }

    public final LiveLocalLifeCardBanner getCard_banner() {
        return this.card_banner;
    }

    public final List<LiveGoodsShelvesCard> getCard_list() {
        return this.card_list;
    }

    public final List<Object> getCard_tab_info() {
        return this.card_tab_info;
    }

    public final ClientStyleConfig getClientStyleConfig() {
        return this.clientStyleConfig;
    }

    public final Map<String, Object> getCommonSession() {
        return this.commonSession;
    }

    public final LiveGoodsShelvesController getController() {
        return this.controller;
    }

    public final int getDataType() {
        return this.dataType;
    }

    public final boolean getDegrade_switch() {
        return this.degrade_switch;
    }

    public final ServerTimeExtra getExtra() {
        return this.extra;
    }

    public final Map<String, Object> getExtraLog() {
        return this.extraLog;
    }

    public final Boolean getHide_consult_btn() {
        return this.hide_consult_btn;
    }

    public final int getLive_room_type() {
        return this.live_room_type;
    }

    public final Map<String, Object> getLynxBottomBarData() {
        return this.lynxBottomBarData;
    }

    public final Map<String, Object> getLynxCommonData() {
        return this.lynxCommonData;
    }

    public final Map<String, Object> getLynx_topbar_data() {
        return this.lynx_topbar_data;
    }

    public final MemberSchema getMember_schema() {
        return this.member_schema;
    }

    public final int getNextOffset() {
        return this.nextOffset;
    }

    public final Map<String, Object> getPerfLog() {
        return this.perfLog;
    }

    public final RefreshConfig getRefreshConfig() {
        return this.refreshConfig;
    }

    public final String getRequest_id() {
        return this.request_id;
    }

    public final int getSelectedTabId() {
        return this.selectedTabId;
    }

    public final Map<String, Object> getSelling_point_data() {
        return this.selling_point_data;
    }

    public final String getServerExtraInfo() {
        return this.serverExtraInfo;
    }

    public final long getServer_time() {
        return this.server_time;
    }

    public final int getStatus_code() {
        return this.status_code;
    }

    public final String getStatus_msg() {
        return this.status_msg;
    }

    public final int getTotal() {
        return this.total;
    }

    public final LiveLocalLifeUserLocation getUser_location() {
        return this.user_location;
    }

    public final String getVersion() {
        return this.version;
    }

    public final Boolean isTalentShowcase() {
        return this.isTalentShowcase;
    }

    public final int getOffset() {
        int i = this.offset;
        if (i < 0) {
            return 0;
        }
        return i;
    }

    public final boolean hasCardData() {
        if (this.card_list == null || !(!r0.isEmpty())) {
            return false;
        }
        return true;
    }

    public LiveGoodsShelvesResponse() {
        this("", 0, null, "", null, null, null, null, false, 0L, 0, "", null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0);
    }

    public final LynxTopbarData getLynxTopbarData() {
        if (this.lynxTopbarData == null && this.lynx_topbar_data != null) {
            Gson gsonLIZJ = LiveLifeSaaSUtil.LIZJ();
            try {
                this.lynxTopbarData = (LynxTopbarData) gsonLIZJ.fromJson(gsonLIZJ.toJsonTree(this.lynx_topbar_data), LynxTopbarData.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.l.goo1.be.liv456", "glytop3d", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return this.lynxTopbarData;
    }

    public final void setCommonSession(Map<String, ? extends Object> map) {
        this.commonSession = map;
    }

    public final void setExtraLog(Map<String, ? extends Object> map) {
        this.extraLog = map;
    }

    public final void setLynxBottomBarData(Map<String, ? extends Object> map) {
        this.lynxBottomBarData = map;
    }

    public final void setLynxCommonData(Map<String, ? extends Object> map) {
        this.lynxCommonData = map;
    }

    public final void setLynxTopbarData(LynxTopbarData lynxTopbarData) {
        this.lynxTopbarData = lynxTopbarData;
    }

    public final void setLynx_topbar_data(Map<String, ? extends Object> map) {
        this.lynx_topbar_data = map;
    }

    public final void setNextOffset(int i) {
        this.nextOffset = i;
    }

    public final void setPerfLog(Map<String, Object> map) {
        this.perfLog = map;
    }

    public final void setSelling_point_data(Map<String, ? extends Object> map) {
        this.selling_point_data = map;
    }

    public final void setTalentShowcase(Boolean bool) {
        this.isTalentShowcase = bool;
    }

    public final void setDataType(int i) {
        if (i == 1 || i == 3 || i == 4) {
            i = 1;
        }
        this.dataType = i;
    }

    public final LiveGoodsShelvesCard getLiveGoodsShelvesCardByCardId(String cardId) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        List<LiveGoodsShelvesCard> list = this.card_list;
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((LiveGoodsShelvesCard) next).getCardId(), cardId)) {
                obj = next;
                break;
            }
        }
        return (LiveGoodsShelvesCard) obj;
    }

    public LiveGoodsShelvesResponse(String agg_card_id, int i, LiveLocalLifeCardBanner liveLocalLifeCardBanner, String agg_web_url, List<LiveGoodsShelvesCard> list, List<Object> list2, LiveGoodsShelvesController liveGoodsShelvesController, LiveLocalLifeUserLocation liveLocalLifeUserLocation, boolean z, long j, int i2, String status_msg, Boolean bool, int i3, String str, MemberSchema memberSchema, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, Map<String, ? extends Object> map3, ClientStyleConfig clientStyleConfig, Map<String, ? extends Object> map4, Map<String, ? extends Object> map5, String str2, String str3, ServerTimeExtra serverTimeExtra, Map<String, Object> map6, RefreshConfig refreshConfig, Map<String, ? extends Object> map7, int i4, int i5, int i6) {
        Intrinsics.checkNotNullParameter(agg_card_id, "agg_card_id");
        Intrinsics.checkNotNullParameter(agg_web_url, "agg_web_url");
        Intrinsics.checkNotNullParameter(status_msg, "status_msg");
        this.agg_card_id = agg_card_id;
        this.live_room_type = i;
        this.card_banner = liveLocalLifeCardBanner;
        this.agg_web_url = agg_web_url;
        this.card_list = list;
        this.card_tab_info = list2;
        this.controller = liveGoodsShelvesController;
        this.user_location = liveLocalLifeUserLocation;
        this.degrade_switch = z;
        this.server_time = j;
        this.status_code = i2;
        this.status_msg = status_msg;
        this.hide_consult_btn = bool;
        this.total = i3;
        this.request_id = str;
        this.member_schema = memberSchema;
        this.lynx_topbar_data = map;
        this.extraLog = map2;
        this.commonSession = map3;
        this.clientStyleConfig = clientStyleConfig;
        this.lynxCommonData = map4;
        this.lynxBottomBarData = map5;
        this.serverExtraInfo = str2;
        this.version = str3;
        this.extra = serverTimeExtra;
        this.perfLog = map6;
        this.refreshConfig = refreshConfig;
        this.selling_point_data = map7;
        this.nextOffset = i4;
        this.offset = i5;
        this.selectedTabId = i6;
        this.dataType = -1;
        this.isTalentShowcase = Boolean.FALSE;
    }
}
