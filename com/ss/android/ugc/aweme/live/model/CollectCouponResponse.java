package com.ss.android.ugc.aweme.live.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class CollectCouponResponse implements Serializable {

    @SerializedName("can_use_now")
    public final Boolean canUseNow;

    @SerializedName("coupon_info")
    public final Map<String, Object> couponInfo;

    @SerializedName("coupon_pop_window")
    public final CouponPopWindow couponPopWindow;

    @SerializedName("extra_log")
    public final Map<String, String> extraLog;
    public HashMap<String, Object> lynxData;
    public Boolean noMoreRequest;

    @SerializedName("result_code")
    public final Integer resultCode;

    @SerializedName("result_msg")
    public final String resultMsg;

    @SerializedName("shelf_pop_window")
    public final ShelfPopWindow shelfPopWindow;

    @SerializedName("status_code")
    public final Integer statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    @SerializedName("user_info")
    public final Map<String, Object> userInfo;

    public final CollectCouponResponse copy(Integer num, Map<String, ? extends Object> map, Boolean bool, Map<String, ? extends Object> map2, CouponPopWindow couponPopWindow, ShelfPopWindow shelfPopWindow, Integer num2, String str, HashMap<String, Object> map3, Boolean bool2, String str2, Map<String, String> map4) {
        return new CollectCouponResponse(num, map, bool, map2, couponPopWindow, shelfPopWindow, num2, str, map3, bool2, str2, map4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectCouponResponse)) {
            return false;
        }
        CollectCouponResponse collectCouponResponse = (CollectCouponResponse) obj;
        return Intrinsics.areEqual(this.resultCode, collectCouponResponse.resultCode) && Intrinsics.areEqual(this.couponInfo, collectCouponResponse.couponInfo) && Intrinsics.areEqual(this.canUseNow, collectCouponResponse.canUseNow) && Intrinsics.areEqual(this.userInfo, collectCouponResponse.userInfo) && Intrinsics.areEqual(this.couponPopWindow, collectCouponResponse.couponPopWindow) && Intrinsics.areEqual(this.shelfPopWindow, collectCouponResponse.shelfPopWindow) && Intrinsics.areEqual(this.statusCode, collectCouponResponse.statusCode) && Intrinsics.areEqual(this.statusMsg, collectCouponResponse.statusMsg) && Intrinsics.areEqual(this.lynxData, collectCouponResponse.lynxData) && Intrinsics.areEqual(this.noMoreRequest, collectCouponResponse.noMoreRequest) && Intrinsics.areEqual(this.resultMsg, collectCouponResponse.resultMsg) && Intrinsics.areEqual(this.extraLog, collectCouponResponse.extraLog);
    }

    public int hashCode() {
        Integer num = this.resultCode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Map<String, Object> map = this.couponInfo;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool = this.canUseNow;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Map<String, Object> map2 = this.userInfo;
        int iHashCode4 = (iHashCode3 + (map2 == null ? 0 : map2.hashCode())) * 31;
        CouponPopWindow couponPopWindow = this.couponPopWindow;
        int iHashCode5 = (iHashCode4 + (couponPopWindow == null ? 0 : couponPopWindow.hashCode())) * 31;
        ShelfPopWindow shelfPopWindow = this.shelfPopWindow;
        int iHashCode6 = (iHashCode5 + (shelfPopWindow == null ? 0 : shelfPopWindow.hashCode())) * 31;
        Integer num2 = this.statusCode;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.statusMsg;
        int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
        HashMap<String, Object> map3 = this.lynxData;
        int iHashCode9 = (iHashCode8 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Boolean bool2 = this.noMoreRequest;
        int iHashCode10 = (iHashCode9 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str2 = this.resultMsg;
        int iHashCode11 = (iHashCode10 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map4 = this.extraLog;
        return iHashCode11 + (map4 != null ? map4.hashCode() : 0);
    }

    public String toString() {
        return "CollectCouponResponse(resultCode=" + this.resultCode + ", couponInfo=" + this.couponInfo + ", canUseNow=" + this.canUseNow + ", userInfo=" + this.userInfo + ", couponPopWindow=" + this.couponPopWindow + ", shelfPopWindow=" + this.shelfPopWindow + ", statusCode=" + this.statusCode + ", statusMsg=" + this.statusMsg + ", lynxData=" + this.lynxData + ", noMoreRequest=" + this.noMoreRequest + ", resultMsg=" + this.resultMsg + ", extraLog=" + this.extraLog + ')';
    }

    public final Boolean getCanUseNow() {
        return this.canUseNow;
    }

    public final Map<String, Object> getCouponInfo() {
        return this.couponInfo;
    }

    public final CouponPopWindow getCouponPopWindow() {
        return this.couponPopWindow;
    }

    public final Map<String, String> getExtraLog() {
        return this.extraLog;
    }

    public final HashMap<String, Object> getLynxData() {
        return this.lynxData;
    }

    public final Boolean getNoMoreRequest() {
        return this.noMoreRequest;
    }

    public final Integer getResultCode() {
        return this.resultCode;
    }

    public final String getResultMsg() {
        return this.resultMsg;
    }

    public final ShelfPopWindow getShelfPopWindow() {
        return this.shelfPopWindow;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final Map<String, Object> getUserInfo() {
        return this.userInfo;
    }

    public CollectCouponResponse() {
        this(null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, null);
    }

    public final void setLynxData(HashMap<String, Object> map) {
        this.lynxData = map;
    }

    public final void setNoMoreRequest(Boolean bool) {
        this.noMoreRequest = bool;
    }

    public CollectCouponResponse(Integer num, Map<String, ? extends Object> map, Boolean bool, Map<String, ? extends Object> map2, CouponPopWindow couponPopWindow, ShelfPopWindow shelfPopWindow, Integer num2, String str, HashMap<String, Object> map3, Boolean bool2, String str2, Map<String, String> map4) {
        this.resultCode = num;
        this.couponInfo = map;
        this.canUseNow = bool;
        this.userInfo = map2;
        this.couponPopWindow = couponPopWindow;
        this.shelfPopWindow = shelfPopWindow;
        this.statusCode = num2;
        this.statusMsg = str;
        this.lynxData = map3;
        this.noMoreRequest = bool2;
        this.resultMsg = str2;
        this.extraLog = map4;
    }
}
