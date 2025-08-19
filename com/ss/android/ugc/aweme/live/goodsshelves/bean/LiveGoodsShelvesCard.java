package com.ss.android.ugc.aweme.live.goodsshelves.bean;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.live.model.CardAtmosphere;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class LiveGoodsShelvesCard implements Serializable, Cloneable {
    public final int TransformType;

    @SerializedName("auth_type")
    public Integer authType;

    @SerializedName("card_atmosphere")
    public CardAtmosphere cardAtmosphere;

    @SerializedName("card_dynamic_type")
    public int cardDynamicType;

    @SerializedName("card_id")
    public final String cardId;

    @SerializedName("card_url")
    public String cardUrl;

    @SerializedName("card_data")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public LiveLocalLifeCardData card_data;
    public String cli_extra;

    @SerializedName("clone_flag")
    public int cloneFlag;
    public final String component_id;
    public final int component_sub_type;
    public final int component_type;
    public final int create_time;

    @SerializedName("enter_type")
    public Integer enterType;

    @SerializedName("extra_log")
    public Map<String, ? extends Object> extraLog;
    public Map<String, String> extraMap;
    public Map<String, String> extraSession;

    @SerializedName("group_info")
    public Groupinfo groupInfo;
    public boolean isExplainingBar;
    public boolean isTriggerImagePreload;
    public final boolean is_agg_card;
    public final boolean is_selected;
    public boolean is_showing;
    public final int live_card_type;
    public int localOrder;
    public final String lynx_url;
    public final MiniCardExtra mini_card_extra;
    public final String place_order_url;

    @SerializedName("product_reward_task_info")
    public RewardTaskInfo product_reward_task_info;
    public String request_id;
    public RecommendCardData single_recommend_card;
    public final int source;
    public final String web_url;

    public final LiveGoodsShelvesCard copy(int i, LiveLocalLifeCardData liveLocalLifeCardData, RewardTaskInfo rewardTaskInfo, String cardId, String cardUrl, String component_id, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, int i5, String lynx_url, int i6, String web_url, String place_order_url, MiniCardExtra miniCardExtra, RecommendCardData recommendCardData, String cli_extra, boolean z4, Map<String, ? extends Object> map, int i7, Groupinfo groupinfo, int i8, String str, CardAtmosphere cardAtmosphere, Map<String, String> extraMap, Map<String, String> extraSession, Integer num, Integer num2, int i9) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        Intrinsics.checkNotNullParameter(cardUrl, "cardUrl");
        Intrinsics.checkNotNullParameter(component_id, "component_id");
        Intrinsics.checkNotNullParameter(lynx_url, "lynx_url");
        Intrinsics.checkNotNullParameter(web_url, "web_url");
        Intrinsics.checkNotNullParameter(place_order_url, "place_order_url");
        Intrinsics.checkNotNullParameter(cli_extra, "cli_extra");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        Intrinsics.checkNotNullParameter(extraSession, "extraSession");
        return new LiveGoodsShelvesCard(i, liveLocalLifeCardData, rewardTaskInfo, cardId, cardUrl, component_id, i2, i3, i4, z, z2, z3, i5, lynx_url, i6, web_url, place_order_url, miniCardExtra, recommendCardData, cli_extra, z4, map, i7, groupinfo, i8, str, cardAtmosphere, extraMap, extraSession, num, num2, i9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveGoodsShelvesCard)) {
            return false;
        }
        LiveGoodsShelvesCard liveGoodsShelvesCard = (LiveGoodsShelvesCard) obj;
        return this.TransformType == liveGoodsShelvesCard.TransformType && Intrinsics.areEqual(this.card_data, liveGoodsShelvesCard.card_data) && Intrinsics.areEqual(this.product_reward_task_info, liveGoodsShelvesCard.product_reward_task_info) && Intrinsics.areEqual(this.cardId, liveGoodsShelvesCard.cardId) && Intrinsics.areEqual(this.cardUrl, liveGoodsShelvesCard.cardUrl) && Intrinsics.areEqual(this.component_id, liveGoodsShelvesCard.component_id) && this.component_sub_type == liveGoodsShelvesCard.component_sub_type && this.component_type == liveGoodsShelvesCard.component_type && this.create_time == liveGoodsShelvesCard.create_time && this.is_agg_card == liveGoodsShelvesCard.is_agg_card && this.is_selected == liveGoodsShelvesCard.is_selected && this.is_showing == liveGoodsShelvesCard.is_showing && this.live_card_type == liveGoodsShelvesCard.live_card_type && Intrinsics.areEqual(this.lynx_url, liveGoodsShelvesCard.lynx_url) && this.source == liveGoodsShelvesCard.source && Intrinsics.areEqual(this.web_url, liveGoodsShelvesCard.web_url) && Intrinsics.areEqual(this.place_order_url, liveGoodsShelvesCard.place_order_url) && Intrinsics.areEqual(this.mini_card_extra, liveGoodsShelvesCard.mini_card_extra) && Intrinsics.areEqual(this.single_recommend_card, liveGoodsShelvesCard.single_recommend_card) && Intrinsics.areEqual(this.cli_extra, liveGoodsShelvesCard.cli_extra) && this.isExplainingBar == liveGoodsShelvesCard.isExplainingBar && Intrinsics.areEqual(this.extraLog, liveGoodsShelvesCard.extraLog) && this.cardDynamicType == liveGoodsShelvesCard.cardDynamicType && Intrinsics.areEqual(this.groupInfo, liveGoodsShelvesCard.groupInfo) && this.localOrder == liveGoodsShelvesCard.localOrder && Intrinsics.areEqual(this.request_id, liveGoodsShelvesCard.request_id) && Intrinsics.areEqual(this.cardAtmosphere, liveGoodsShelvesCard.cardAtmosphere) && Intrinsics.areEqual(this.extraMap, liveGoodsShelvesCard.extraMap) && Intrinsics.areEqual(this.extraSession, liveGoodsShelvesCard.extraSession) && Intrinsics.areEqual(this.enterType, liveGoodsShelvesCard.enterType) && Intrinsics.areEqual(this.authType, liveGoodsShelvesCard.authType) && this.cloneFlag == liveGoodsShelvesCard.cloneFlag;
    }

    public int hashCode() {
        int i = this.TransformType * 31;
        LiveLocalLifeCardData liveLocalLifeCardData = this.card_data;
        int iHashCode = (i + (liveLocalLifeCardData == null ? 0 : liveLocalLifeCardData.hashCode())) * 31;
        RewardTaskInfo rewardTaskInfo = this.product_reward_task_info;
        int iHashCode2 = (((((((((((((((((((((((((((((iHashCode + (rewardTaskInfo == null ? 0 : rewardTaskInfo.hashCode())) * 31) + this.cardId.hashCode()) * 31) + this.cardUrl.hashCode()) * 31) + this.component_id.hashCode()) * 31) + this.component_sub_type) * 31) + this.component_type) * 31) + this.create_time) * 31) + (this.is_agg_card ? 1231 : 1237)) * 31) + (this.is_selected ? 1231 : 1237)) * 31) + (this.is_showing ? 1231 : 1237)) * 31) + this.live_card_type) * 31) + this.lynx_url.hashCode()) * 31) + this.source) * 31) + this.web_url.hashCode()) * 31) + this.place_order_url.hashCode()) * 31;
        MiniCardExtra miniCardExtra = this.mini_card_extra;
        int iHashCode3 = (iHashCode2 + (miniCardExtra == null ? 0 : miniCardExtra.hashCode())) * 31;
        RecommendCardData recommendCardData = this.single_recommend_card;
        int iHashCode4 = (((((iHashCode3 + (recommendCardData == null ? 0 : recommendCardData.hashCode())) * 31) + this.cli_extra.hashCode()) * 31) + (this.isExplainingBar ? 1231 : 1237)) * 31;
        Map<String, ? extends Object> map = this.extraLog;
        int iHashCode5 = (((iHashCode4 + (map == null ? 0 : map.hashCode())) * 31) + this.cardDynamicType) * 31;
        Groupinfo groupinfo = this.groupInfo;
        int iHashCode6 = (((iHashCode5 + (groupinfo == null ? 0 : groupinfo.hashCode())) * 31) + this.localOrder) * 31;
        String str = this.request_id;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        CardAtmosphere cardAtmosphere = this.cardAtmosphere;
        int iHashCode8 = (((((iHashCode7 + (cardAtmosphere == null ? 0 : cardAtmosphere.hashCode())) * 31) + this.extraMap.hashCode()) * 31) + this.extraSession.hashCode()) * 31;
        Integer num = this.enterType;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.authType;
        return ((iHashCode9 + (num2 != null ? num2.hashCode() : 0)) * 31) + this.cloneFlag;
    }

    public String toString() {
        return "LiveGoodsShelvesCard(TransformType=" + this.TransformType + ", card_data=" + this.card_data + ", product_reward_task_info=" + this.product_reward_task_info + ", cardId=" + this.cardId + ", cardUrl=" + this.cardUrl + ", component_id=" + this.component_id + ", component_sub_type=" + this.component_sub_type + ", component_type=" + this.component_type + ", create_time=" + this.create_time + ", is_agg_card=" + this.is_agg_card + ", is_selected=" + this.is_selected + ", is_showing=" + this.is_showing + ", live_card_type=" + this.live_card_type + ", lynx_url=" + this.lynx_url + ", source=" + this.source + ", web_url=" + this.web_url + ", place_order_url=" + this.place_order_url + ", mini_card_extra=" + this.mini_card_extra + ", single_recommend_card=" + this.single_recommend_card + ", cli_extra=" + this.cli_extra + ", isExplainingBar=" + this.isExplainingBar + ", extraLog=" + this.extraLog + ", cardDynamicType=" + this.cardDynamicType + ", groupInfo=" + this.groupInfo + ", localOrder=" + this.localOrder + ", request_id=" + this.request_id + ", cardAtmosphere=" + this.cardAtmosphere + ", extraMap=" + this.extraMap + ", extraSession=" + this.extraSession + ", enterType=" + this.enterType + ", authType=" + this.authType + ", cloneFlag=" + this.cloneFlag + ')';
    }

    public final Integer getAuthType() {
        return this.authType;
    }

    public final CardAtmosphere getCardAtmosphere() {
        return this.cardAtmosphere;
    }

    public final int getCardDynamicType() {
        return this.cardDynamicType;
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final String getCardUrl() {
        return this.cardUrl;
    }

    public final LiveLocalLifeCardData getCard_data() {
        return this.card_data;
    }

    public final String getCli_extra() {
        return this.cli_extra;
    }

    public final int getCloneFlag() {
        return this.cloneFlag;
    }

    public final String getComponent_id() {
        return this.component_id;
    }

    public final int getComponent_sub_type() {
        return this.component_sub_type;
    }

    public final int getComponent_type() {
        return this.component_type;
    }

    public final int getCreate_time() {
        return this.create_time;
    }

    public final Integer getEnterType() {
        return this.enterType;
    }

    public final Map<String, Object> getExtraLog() {
        return this.extraLog;
    }

    public final Map<String, String> getExtraMap() {
        return this.extraMap;
    }

    public final Map<String, String> getExtraSession() {
        return this.extraSession;
    }

    public final Groupinfo getGroupInfo() {
        return this.groupInfo;
    }

    public final int getLive_card_type() {
        return this.live_card_type;
    }

    public final int getLocalOrder() {
        return this.localOrder;
    }

    public final String getLynx_url() {
        return this.lynx_url;
    }

    public final MiniCardExtra getMini_card_extra() {
        return this.mini_card_extra;
    }

    public final String getPlace_order_url() {
        return this.place_order_url;
    }

    public final RewardTaskInfo getProduct_reward_task_info() {
        return this.product_reward_task_info;
    }

    public final String getRequest_id() {
        return this.request_id;
    }

    public final RecommendCardData getSingle_recommend_card() {
        return this.single_recommend_card;
    }

    public final int getSource() {
        return this.source;
    }

    public final int getTransformType() {
        return this.TransformType;
    }

    public final String getWeb_url() {
        return this.web_url;
    }

    public final boolean isExplainingBar() {
        return this.isExplainingBar;
    }

    public final boolean isTriggerImagePreload() {
        return this.isTriggerImagePreload;
    }

    public final boolean is_agg_card() {
        return this.is_agg_card;
    }

    public final boolean is_selected() {
        return this.is_selected;
    }

    public final boolean is_showing() {
        return this.is_showing;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public LiveGoodsShelvesCard m935clone() throws CloneNotSupportedException {
        LiveLocalLifeCardData liveLocalLifeCardDataM936clone;
        Object objClone = super.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard");
        LiveGoodsShelvesCard liveGoodsShelvesCard = (LiveGoodsShelvesCard) objClone;
        LiveLocalLifeCardData liveLocalLifeCardData = this.card_data;
        if (liveLocalLifeCardData != null) {
            liveLocalLifeCardDataM936clone = liveLocalLifeCardData.m936clone();
        } else {
            liveLocalLifeCardDataM936clone = null;
        }
        liveGoodsShelvesCard.card_data = liveLocalLifeCardDataM936clone;
        liveGoodsShelvesCard.cloneFlag = -1;
        return liveGoodsShelvesCard;
    }

    public LiveGoodsShelvesCard() {
        this(0, null, null, "", "", "", 0, 0, 0, false, false, false, 0, "", 0, "", "", null, null, "", false, null, 0, null, 1, null, null, new LinkedHashMap(), new LinkedHashMap(), 1, 0, 1);
    }

    public final void setAuthType(Integer num) {
        this.authType = num;
    }

    public final void setCardAtmosphere(CardAtmosphere cardAtmosphere) {
        this.cardAtmosphere = cardAtmosphere;
    }

    public final void setCardDynamicType(int i) {
        this.cardDynamicType = i;
    }

    public final void setCard_data(LiveLocalLifeCardData liveLocalLifeCardData) {
        this.card_data = liveLocalLifeCardData;
    }

    public final void setCloneFlag(int i) {
        this.cloneFlag = i;
    }

    public final void setEnterType(Integer num) {
        this.enterType = num;
    }

    public final void setExplainingBar(boolean z) {
        this.isExplainingBar = z;
    }

    public final void setExtraLog(Map<String, ? extends Object> map) {
        this.extraLog = map;
    }

    public final void setGroupInfo(Groupinfo groupinfo) {
        this.groupInfo = groupinfo;
    }

    public final void setLocalOrder(int i) {
        this.localOrder = i;
    }

    public final void setProduct_reward_task_info(RewardTaskInfo rewardTaskInfo) {
        this.product_reward_task_info = rewardTaskInfo;
    }

    public final void setRequest_id(String str) {
        this.request_id = str;
    }

    public final void setSingle_recommend_card(RecommendCardData recommendCardData) {
        this.single_recommend_card = recommendCardData;
    }

    public final void setTriggerImagePreload(boolean z) {
        this.isTriggerImagePreload = z;
    }

    public final void set_showing(boolean z) {
        this.is_showing = z;
    }

    public final void setCardUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cardUrl = str;
    }

    public final void setCli_extra(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cli_extra = str;
    }

    public final void setExtraMap(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.extraMap = map;
    }

    public final void setExtraSession(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.extraSession = map;
    }

    public LiveGoodsShelvesCard(int i, LiveLocalLifeCardData liveLocalLifeCardData, RewardTaskInfo rewardTaskInfo, String cardId, String cardUrl, String component_id, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, int i5, String lynx_url, int i6, String web_url, String place_order_url, MiniCardExtra miniCardExtra, RecommendCardData recommendCardData, String cli_extra, boolean z4, Map<String, ? extends Object> map, int i7, Groupinfo groupinfo, int i8, String str, CardAtmosphere cardAtmosphere, Map<String, String> extraMap, Map<String, String> extraSession, Integer num, Integer num2, int i9) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        Intrinsics.checkNotNullParameter(cardUrl, "cardUrl");
        Intrinsics.checkNotNullParameter(component_id, "component_id");
        Intrinsics.checkNotNullParameter(lynx_url, "lynx_url");
        Intrinsics.checkNotNullParameter(web_url, "web_url");
        Intrinsics.checkNotNullParameter(place_order_url, "place_order_url");
        Intrinsics.checkNotNullParameter(cli_extra, "cli_extra");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        Intrinsics.checkNotNullParameter(extraSession, "extraSession");
        this.TransformType = i;
        this.card_data = liveLocalLifeCardData;
        this.product_reward_task_info = rewardTaskInfo;
        this.cardId = cardId;
        this.cardUrl = cardUrl;
        this.component_id = component_id;
        this.component_sub_type = i2;
        this.component_type = i3;
        this.create_time = i4;
        this.is_agg_card = z;
        this.is_selected = z2;
        this.is_showing = z3;
        this.live_card_type = i5;
        this.lynx_url = lynx_url;
        this.source = i6;
        this.web_url = web_url;
        this.place_order_url = place_order_url;
        this.mini_card_extra = miniCardExtra;
        this.single_recommend_card = recommendCardData;
        this.cli_extra = cli_extra;
        this.isExplainingBar = z4;
        this.extraLog = map;
        this.cardDynamicType = i7;
        this.groupInfo = groupinfo;
        this.localOrder = i8;
        this.request_id = str;
        this.cardAtmosphere = cardAtmosphere;
        this.extraMap = extraMap;
        this.extraSession = extraSession;
        this.enterType = num;
        this.authType = num2;
        this.cloneFlag = i9;
    }
}
