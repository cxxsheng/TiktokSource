package com.ss.ugc.android.cachalot.core.model;

import X.C1215330hce;
import X.InterfaceC898080Z4x;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.ugc.android.cachalot.api.ICachalotInner;
import com.ss.ugc.android.cachalot.core.CachalotInnerImpl;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class FeedModel {
    public static final C1215330hce Companion = new C1215330hce();

    @SerializedName("business_config")
    public JsonObject businessConfigJson;

    @SerializedName("business_data")
    public CopyOnWriteArrayList<BusinessDataItem> businessData;
    public transient String businessName;
    public transient String containerName;

    @SerializedName("container_type")
    public Integer containerType;

    @SerializedName("error_code")
    public int errorCode;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public JsonObject extra;
    public final transient InterfaceC898080Z4x flatListHelper;

    @SerializedName("global_config")
    public JsonElement globalConfigJson;
    public transient Object globalDoodleConfigCache;

    @SerializedName("log")
    public JsonObject log;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("message")
    public String message;

    @SerializedName("render_info")
    public CopyOnWriteArrayList<RenderInfoItem> renderInfo;

    @SerializedName("resp_from")
    public String respFrom;

    @SerializedName("status_code")
    public Integer statusCode;

    @SerializedName("status_msg")
    public String statusMsg;

    @SerializedName("struct")
    public FeedStructModel struct;

    public final JsonObject getBusinessConfigJson() {
        return this.businessConfigJson;
    }

    public final CopyOnWriteArrayList<BusinessDataItem> getBusinessData() {
        return this.businessData;
    }

    public final String getBusinessName() {
        return this.businessName;
    }

    public final String getContainerName() {
        return this.containerName;
    }

    public final Integer getContainerType() {
        return this.containerType;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final JsonObject getExtra() {
        return this.extra;
    }

    public final InterfaceC898080Z4x getFlatListHelper() {
        return this.flatListHelper;
    }

    public final JsonElement getGlobalConfigJson() {
        return this.globalConfigJson;
    }

    public final Object getGlobalDoodleConfigCache() {
        return this.globalDoodleConfigCache;
    }

    public final JsonObject getLog() {
        return this.log;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final String getMessage() {
        return this.message;
    }

    public final CopyOnWriteArrayList<RenderInfoItem> getRenderInfo() {
        return this.renderInfo;
    }

    public final String getRespFrom() {
        return this.respFrom;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final FeedStructModel getStruct() {
        return this.struct;
    }

    public final List<FeedStructModel> getFlatList() {
        return this.flatListHelper.LJI();
    }

    public FeedModel copy() {
        FeedModel feedModel = new FeedModel();
        copyInto(feedModel);
        return feedModel;
    }

    public FeedModel() {
        ICachalotInner iCachalotInnerLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICachalotInner.class, false);
        if (serviceFromMap != null) {
            iCachalotInnerLIZIZ = (ICachalotInner) serviceFromMap;
        } else {
            iCachalotInnerLIZIZ = CachalotInnerImpl.LIZIZ();
        }
        this.flatListHelper = iCachalotInnerLIZIZ.LIZ(this);
    }

    public boolean hasMore() {
        JsonElement jsonElement;
        try {
            JsonObject jsonObject = this.businessConfigJson;
            if (jsonObject == null || (jsonElement = jsonObject.get("has_more")) == null || !jsonElement.isJsonPrimitive()) {
                return false;
            }
            JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
            if (asJsonPrimitive.isNumber()) {
                if (asJsonPrimitive.getAsInt() == 0) {
                    return false;
                }
                return true;
            }
            if (!asJsonPrimitive.isBoolean()) {
                return false;
            }
            return asJsonPrimitive.getAsBoolean();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.cac.co.mo.fee328", "hasMore", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final void setBusinessData(CopyOnWriteArrayList<BusinessDataItem> copyOnWriteArrayList) {
        this.businessData = copyOnWriteArrayList;
    }

    public final void setBusinessName(String str) {
        this.businessName = str;
    }

    public final void setContainerName(String str) {
        this.containerName = str;
    }

    public final void setContainerType(Integer num) {
        this.containerType = num;
    }

    public final void setErrorCode(int i) {
        this.errorCode = i;
    }

    public final void setExtra(JsonObject jsonObject) {
        this.extra = jsonObject;
    }

    public final void setGlobalConfigJson(JsonElement jsonElement) {
        this.globalConfigJson = jsonElement;
    }

    public final void setGlobalDoodleConfigCache(Object obj) {
        this.globalDoodleConfigCache = obj;
    }

    public final void setLog(JsonObject jsonObject) {
        this.log = jsonObject;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setRenderInfo(CopyOnWriteArrayList<RenderInfoItem> copyOnWriteArrayList) {
        this.renderInfo = copyOnWriteArrayList;
    }

    public final void setRespFrom(String str) {
        this.respFrom = str;
    }

    public final void setStatusCode(Integer num) {
        this.statusCode = num;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }

    public final void setStruct(FeedStructModel feedStructModel) {
        this.struct = feedStructModel;
    }

    public final void setBusinessConfigJson(JsonObject jsonObject) {
        this.globalDoodleConfigCache = null;
        this.businessConfigJson = jsonObject;
    }

    public final void merge(FeedModel nextPageModel) {
        Intrinsics.checkNotNullParameter(nextPageModel, "nextPageModel");
        this.flatListHelper.LIZIZ(nextPageModel);
    }

    public final FeedModel copyInto(FeedModel feedModel) {
        Intrinsics.checkNotNullParameter(feedModel, "feedModel");
        feedModel.statusCode = this.statusCode;
        feedModel.statusMsg = this.statusMsg;
        feedModel.errorCode = this.errorCode;
        feedModel.message = this.message;
        feedModel.businessData = this.businessData;
        feedModel.renderInfo = this.renderInfo;
        feedModel.struct = this.struct;
        feedModel.setBusinessConfigJson(this.businessConfigJson);
        feedModel.globalConfigJson = this.globalConfigJson;
        feedModel.extra = this.extra;
        feedModel.log = this.log;
        feedModel.containerType = this.containerType;
        feedModel.logPb = this.logPb;
        feedModel.respFrom = this.respFrom;
        feedModel.globalDoodleConfigCache = this.globalDoodleConfigCache;
        feedModel.containerName = this.containerName;
        feedModel.businessName = this.businessName;
        return feedModel;
    }
}
