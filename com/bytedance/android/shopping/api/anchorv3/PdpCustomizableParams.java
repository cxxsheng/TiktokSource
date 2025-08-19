package com.bytedance.android.shopping.api.anchorv3;

import X.InterfaceC336030Cze;
import com.bytedance.android.shopping.api.IPdpTransitionDepend;
import com.bytedance.android.shopping.api.IVideoZoomController;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class PdpCustomizableParams {
    public static final Companion Companion = new Companion();
    public final boolean activityWillFinish;
    public Boolean clientCacheDisable;
    public String covImageUri;
    public String coverImgUrl;
    public String enterFrom;
    public JSONObject entranceInfo;
    public String followStatus;
    public String fractionListenerId;
    public Integer fullMode;
    public Integer heightPercent;
    public final InterfaceC336030Cze interceptor;
    public boolean isPreload;
    public String liveWindowRoomId;
    public WeakReference<Object> multiPdManager;
    public IPdpTransitionDepend pdpTransitionDepend;
    public String sceneTransitionData;
    public String sourceBtmToken;
    public JSONObject v3EventAdditions;
    public final IVideoZoomController videoZoomController;

    public final InterfaceC336030Cze component19() {
        return null;
    }

    public final PdpCustomizableParams copy(boolean z, IVideoZoomController iVideoZoomController, Integer num, boolean z2, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, Integer num2, String str3, IPdpTransitionDepend iPdpTransitionDepend, String str4, String str5, String str6, String str7, Boolean bool, String str8, WeakReference<Object> weakReference, InterfaceC336030Cze interfaceC336030Cze) {
        return new PdpCustomizableParams(z, iVideoZoomController, num, z2, str, str2, jSONObject, jSONObject2, num2, str3, iPdpTransitionDepend, str4, str5, str6, str7, bool, str8, weakReference, interfaceC336030Cze);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PdpCustomizableParams)) {
            return false;
        }
        PdpCustomizableParams pdpCustomizableParams = (PdpCustomizableParams) obj;
        return this.activityWillFinish == pdpCustomizableParams.activityWillFinish && Intrinsics.areEqual(this.videoZoomController, pdpCustomizableParams.videoZoomController) && Intrinsics.areEqual(this.fullMode, pdpCustomizableParams.fullMode) && this.isPreload == pdpCustomizableParams.isPreload && Intrinsics.areEqual(this.liveWindowRoomId, pdpCustomizableParams.liveWindowRoomId) && Intrinsics.areEqual(this.followStatus, pdpCustomizableParams.followStatus) && Intrinsics.areEqual(this.entranceInfo, pdpCustomizableParams.entranceInfo) && Intrinsics.areEqual(this.v3EventAdditions, pdpCustomizableParams.v3EventAdditions) && Intrinsics.areEqual(this.heightPercent, pdpCustomizableParams.heightPercent) && Intrinsics.areEqual(this.enterFrom, pdpCustomizableParams.enterFrom) && Intrinsics.areEqual(this.pdpTransitionDepend, pdpCustomizableParams.pdpTransitionDepend) && Intrinsics.areEqual(this.coverImgUrl, pdpCustomizableParams.coverImgUrl) && Intrinsics.areEqual(this.covImageUri, pdpCustomizableParams.covImageUri) && Intrinsics.areEqual(this.fractionListenerId, pdpCustomizableParams.fractionListenerId) && Intrinsics.areEqual(this.sceneTransitionData, pdpCustomizableParams.sceneTransitionData) && Intrinsics.areEqual(this.clientCacheDisable, pdpCustomizableParams.clientCacheDisable) && Intrinsics.areEqual(this.sourceBtmToken, pdpCustomizableParams.sourceBtmToken) && Intrinsics.areEqual(this.multiPdManager, pdpCustomizableParams.multiPdManager) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final InterfaceC336030Cze getInterceptor() {
        return null;
    }

    public int hashCode() {
        int i = (this.activityWillFinish ? 1231 : 1237) * 31;
        IVideoZoomController iVideoZoomController = this.videoZoomController;
        int iHashCode = (i + (iVideoZoomController == null ? 0 : iVideoZoomController.hashCode())) * 31;
        Integer num = this.fullMode;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + (this.isPreload ? 1231 : 1237)) * 31;
        String str = this.liveWindowRoomId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.followStatus;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        JSONObject jSONObject = this.entranceInfo;
        int iHashCode5 = (iHashCode4 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONObject jSONObject2 = this.v3EventAdditions;
        int iHashCode6 = (iHashCode5 + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31;
        Integer num2 = this.heightPercent;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.enterFrom;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        IPdpTransitionDepend iPdpTransitionDepend = this.pdpTransitionDepend;
        int iHashCode9 = (iHashCode8 + (iPdpTransitionDepend == null ? 0 : iPdpTransitionDepend.hashCode())) * 31;
        String str4 = this.coverImgUrl;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.covImageUri;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.fractionListenerId;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.sceneTransitionData;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool = this.clientCacheDisable;
        int iHashCode14 = (iHashCode13 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str8 = this.sourceBtmToken;
        int iHashCode15 = (iHashCode14 + (str8 == null ? 0 : str8.hashCode())) * 31;
        WeakReference<Object> weakReference = this.multiPdManager;
        return (iHashCode15 + (weakReference == null ? 0 : weakReference.hashCode())) * 31;
    }

    public String toString() {
        return "PdpCustomizableParams(activityWillFinish=" + this.activityWillFinish + ", videoZoomController=" + this.videoZoomController + ", fullMode=" + this.fullMode + ", isPreload=" + this.isPreload + ", liveWindowRoomId=" + this.liveWindowRoomId + ", followStatus=" + this.followStatus + ", entranceInfo=" + this.entranceInfo + ", v3EventAdditions=" + this.v3EventAdditions + ", heightPercent=" + this.heightPercent + ", enterFrom=" + this.enterFrom + ", pdpTransitionDepend=" + this.pdpTransitionDepend + ", coverImgUrl=" + this.coverImgUrl + ", covImageUri=" + this.covImageUri + ", fractionListenerId=" + this.fractionListenerId + ", sceneTransitionData=" + this.sceneTransitionData + ", clientCacheDisable=" + this.clientCacheDisable + ", sourceBtmToken=" + this.sourceBtmToken + ", multiPdManager=" + this.multiPdManager + ", interceptor=null)";
    }

    public final boolean getActivityWillFinish() {
        return this.activityWillFinish;
    }

    public final Boolean getClientCacheDisable() {
        return this.clientCacheDisable;
    }

    public final String getCovImageUri() {
        return this.covImageUri;
    }

    public final String getCoverImgUrl() {
        return this.coverImgUrl;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final JSONObject getEntranceInfo() {
        return this.entranceInfo;
    }

    public final String getFollowStatus() {
        return this.followStatus;
    }

    public final String getFractionListenerId() {
        return this.fractionListenerId;
    }

    public final Integer getFullMode() {
        return this.fullMode;
    }

    public final Integer getHeightPercent() {
        return this.heightPercent;
    }

    public final String getLiveWindowRoomId() {
        return this.liveWindowRoomId;
    }

    public final WeakReference<Object> getMultiPdManager() {
        return this.multiPdManager;
    }

    public final IPdpTransitionDepend getPdpTransitionDepend() {
        return this.pdpTransitionDepend;
    }

    public final String getSceneTransitionData() {
        return this.sceneTransitionData;
    }

    public final String getSourceBtmToken() {
        return this.sourceBtmToken;
    }

    public final JSONObject getV3EventAdditions() {
        return this.v3EventAdditions;
    }

    public final IVideoZoomController getVideoZoomController() {
        return this.videoZoomController;
    }

    public final boolean isPreload() {
        return this.isPreload;
    }

    public final void setClientCacheDisable(Boolean bool) {
        this.clientCacheDisable = bool;
    }

    public final void setCovImageUri(String str) {
        this.covImageUri = str;
    }

    public final void setCoverImgUrl(String str) {
        this.coverImgUrl = str;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEntranceInfo(JSONObject jSONObject) {
        this.entranceInfo = jSONObject;
    }

    public final void setFollowStatus(String str) {
        this.followStatus = str;
    }

    public final void setFractionListenerId(String str) {
        this.fractionListenerId = str;
    }

    public final void setFullMode(Integer num) {
        this.fullMode = num;
    }

    public final void setHeightPercent(Integer num) {
        this.heightPercent = num;
    }

    public final void setLiveWindowRoomId(String str) {
        this.liveWindowRoomId = str;
    }

    public final void setMultiPdManager(WeakReference<Object> weakReference) {
        this.multiPdManager = weakReference;
    }

    public final void setPdpTransitionDepend(IPdpTransitionDepend iPdpTransitionDepend) {
        this.pdpTransitionDepend = iPdpTransitionDepend;
    }

    public final void setPreload(boolean z) {
        this.isPreload = z;
    }

    public final void setSceneTransitionData(String str) {
        this.sceneTransitionData = str;
    }

    public final void setSourceBtmToken(String str) {
        this.sourceBtmToken = str;
    }

    public final void setV3EventAdditions(JSONObject jSONObject) {
        this.v3EventAdditions = jSONObject;
    }

    public static final class Companion {
        public final PdpCustomizableParams buildFromFullInflow(boolean z, String followStatus, JSONObject v3EventAdditions, JSONObject entranceInfo) {
            Intrinsics.checkNotNullParameter(followStatus, "followStatus");
            Intrinsics.checkNotNullParameter(v3EventAdditions, "v3EventAdditions");
            Intrinsics.checkNotNullParameter(entranceInfo, "entranceInfo");
            return new PdpCustomizableParams(z, null, null, false, null, followStatus, entranceInfo, v3EventAdditions, null, null, null, null, null, null, null, null, null, null, null);
        }

        public final PdpCustomizableParams buildFromStore(boolean z, String followStatus, JSONObject entranceInfo, JSONObject v3EventAdditions, String str, Integer num) {
            Intrinsics.checkNotNullParameter(followStatus, "followStatus");
            Intrinsics.checkNotNullParameter(entranceInfo, "entranceInfo");
            Intrinsics.checkNotNullParameter(v3EventAdditions, "v3EventAdditions");
            return new PdpCustomizableParams(z, null, null, false, str, followStatus, entranceInfo, v3EventAdditions, num, null, null, null, null, null, null, null, null, null, null);
        }
    }

    public PdpCustomizableParams(boolean z, IVideoZoomController iVideoZoomController, Integer num, boolean z2, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, Integer num2, String str3, IPdpTransitionDepend iPdpTransitionDepend, String str4, String str5, String str6, String str7, Boolean bool, String str8, WeakReference<Object> weakReference, InterfaceC336030Cze interfaceC336030Cze) {
        this.activityWillFinish = z;
        this.videoZoomController = iVideoZoomController;
        this.fullMode = num;
        this.isPreload = z2;
        this.liveWindowRoomId = str;
        this.followStatus = str2;
        this.entranceInfo = jSONObject;
        this.v3EventAdditions = jSONObject2;
        this.heightPercent = num2;
        this.enterFrom = str3;
        this.pdpTransitionDepend = iPdpTransitionDepend;
        this.coverImgUrl = str4;
        this.covImageUri = str5;
        this.fractionListenerId = str6;
        this.sceneTransitionData = str7;
        this.clientCacheDisable = bool;
        this.sourceBtmToken = str8;
        this.multiPdManager = weakReference;
    }
}
