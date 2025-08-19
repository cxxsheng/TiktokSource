package com.bytedance.android.shopping.anchorv4.voavhs.logistics;

import X.C337620D5h;
import com.bytedance.android.shopping.anchorv4.dto.adapter.JsonToStringAdapter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class AnchorV4LogisticsAndCouponBusinessMeta implements Serializable {

    @SerializedName("car_model_link")
    public final String carModelLink;

    @SerializedName("coupon_meta")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String couponMeta;

    @SerializedName("delivery_status")
    public final Long deliveryStatus;

    @SerializedName("guarantee_header_url")
    public final String guaranteeHeaderUrl;

    @SerializedName("has_add_car")
    public final String hasAddCar;

    @SerializedName("has_logistics")
    public final boolean hasLogistics;

    @SerializedName("log_data")
    public final String logData;

    @SerializedName("logistics_jump_urls")
    public final List<String> logisticsJumpUrls;

    @SerializedName("logistics_text_types")
    public final List<Integer> logisticsTextType;

    @SerializedName("logistics_types")
    public final List<Integer> logisticsType;

    @SerializedName("newbie_service_url")
    public final String newbieServiceUrl;

    @SerializedName("open_info")
    public final OpenInfoMeta openInfoMeta;

    @SerializedName("raw_data")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String rawData;

    @SerializedName("new_services_panel_url")
    public final String servicePanelUrl;

    @SerializedName("services")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String services;

    @SerializedName("special_services")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String specialService;

    public final AnchorV4LogisticsAndCouponBusinessMeta copy(String str, String str2, String str3, OpenInfoMeta openInfoMeta, List<String> list, List<Integer> list2, List<Integer> list3, Long l, String str4, String str5, boolean z, String str6, String str7, String str8, String str9, String str10) {
        return new AnchorV4LogisticsAndCouponBusinessMeta(str, str2, str3, openInfoMeta, list, list2, list3, l, str4, str5, z, str6, str7, str8, str9, str10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4LogisticsAndCouponBusinessMeta)) {
            return false;
        }
        AnchorV4LogisticsAndCouponBusinessMeta anchorV4LogisticsAndCouponBusinessMeta = (AnchorV4LogisticsAndCouponBusinessMeta) obj;
        return Intrinsics.areEqual(this.services, anchorV4LogisticsAndCouponBusinessMeta.services) && Intrinsics.areEqual(this.specialService, anchorV4LogisticsAndCouponBusinessMeta.specialService) && Intrinsics.areEqual(this.couponMeta, anchorV4LogisticsAndCouponBusinessMeta.couponMeta) && Intrinsics.areEqual(this.openInfoMeta, anchorV4LogisticsAndCouponBusinessMeta.openInfoMeta) && Intrinsics.areEqual(this.logisticsJumpUrls, anchorV4LogisticsAndCouponBusinessMeta.logisticsJumpUrls) && Intrinsics.areEqual(this.logisticsTextType, anchorV4LogisticsAndCouponBusinessMeta.logisticsTextType) && Intrinsics.areEqual(this.logisticsType, anchorV4LogisticsAndCouponBusinessMeta.logisticsType) && Intrinsics.areEqual(this.deliveryStatus, anchorV4LogisticsAndCouponBusinessMeta.deliveryStatus) && Intrinsics.areEqual(this.rawData, anchorV4LogisticsAndCouponBusinessMeta.rawData) && Intrinsics.areEqual(this.logData, anchorV4LogisticsAndCouponBusinessMeta.logData) && this.hasLogistics == anchorV4LogisticsAndCouponBusinessMeta.hasLogistics && Intrinsics.areEqual(this.newbieServiceUrl, anchorV4LogisticsAndCouponBusinessMeta.newbieServiceUrl) && Intrinsics.areEqual(this.carModelLink, anchorV4LogisticsAndCouponBusinessMeta.carModelLink) && Intrinsics.areEqual(this.hasAddCar, anchorV4LogisticsAndCouponBusinessMeta.hasAddCar) && Intrinsics.areEqual(this.guaranteeHeaderUrl, anchorV4LogisticsAndCouponBusinessMeta.guaranteeHeaderUrl) && Intrinsics.areEqual(this.servicePanelUrl, anchorV4LogisticsAndCouponBusinessMeta.servicePanelUrl);
    }

    public int hashCode() {
        String str = this.services;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.specialService;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.couponMeta;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        OpenInfoMeta openInfoMeta = this.openInfoMeta;
        int iHashCode4 = (iHashCode3 + (openInfoMeta == null ? 0 : openInfoMeta.hashCode())) * 31;
        List<String> list = this.logisticsJumpUrls;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<Integer> list2 = this.logisticsTextType;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Integer> list3 = this.logisticsType;
        int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Long l = this.deliveryStatus;
        int iHashCode8 = (iHashCode7 + (l == null ? 0 : l.hashCode())) * 31;
        String str4 = this.rawData;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.logData;
        int iHashCode10 = (((iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31) + (this.hasLogistics ? 1231 : 1237)) * 31;
        String str6 = this.newbieServiceUrl;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.carModelLink;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.hasAddCar;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.guaranteeHeaderUrl;
        int iHashCode14 = (iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.servicePanelUrl;
        return iHashCode14 + (str10 != null ? str10.hashCode() : 0);
    }

    public String toString() {
        return "AnchorV4LogisticsAndCouponBusinessMeta(services=" + this.services + ", specialService=" + this.specialService + ", couponMeta=" + this.couponMeta + ", openInfoMeta=" + this.openInfoMeta + ", logisticsJumpUrls=" + this.logisticsJumpUrls + ", logisticsTextType=" + this.logisticsTextType + ", logisticsType=" + this.logisticsType + ", deliveryStatus=" + this.deliveryStatus + ", rawData=" + this.rawData + ", logData=" + this.logData + ", hasLogistics=" + this.hasLogistics + ", newbieServiceUrl=" + this.newbieServiceUrl + ", carModelLink=" + this.carModelLink + ", hasAddCar=" + this.hasAddCar + ", guaranteeHeaderUrl=" + this.guaranteeHeaderUrl + ", servicePanelUrl=" + this.servicePanelUrl + ')';
    }

    public final String getCarModelLink() {
        return this.carModelLink;
    }

    public final String getCouponMeta() {
        return this.couponMeta;
    }

    public final Long getDeliveryStatus() {
        return this.deliveryStatus;
    }

    public final String getGuaranteeHeaderUrl() {
        return this.guaranteeHeaderUrl;
    }

    public final String getHasAddCar() {
        return this.hasAddCar;
    }

    public final boolean getHasLogistics() {
        return this.hasLogistics;
    }

    public final String getLogData() {
        return this.logData;
    }

    public final List<String> getLogisticsJumpUrls() {
        return this.logisticsJumpUrls;
    }

    public final List<Integer> getLogisticsTextType() {
        return this.logisticsTextType;
    }

    public final List<Integer> getLogisticsType() {
        return this.logisticsType;
    }

    public final String getNewbieServiceUrl() {
        return this.newbieServiceUrl;
    }

    public final OpenInfoMeta getOpenInfoMeta() {
        return this.openInfoMeta;
    }

    public final String getRawData() {
        return this.rawData;
    }

    public final String getServicePanelUrl() {
        return this.servicePanelUrl;
    }

    public final String getServices() {
        return this.services;
    }

    public final String getSpecialService() {
        return this.specialService;
    }

    public AnchorV4LogisticsAndCouponBusinessMeta() {
        this(null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null);
    }

    public final String getTextTypes() {
        List<Integer> list = this.logisticsTextType;
        if (list != null) {
            return CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        return null;
    }

    public final String getTypes() {
        List<Integer> list = this.logisticsType;
        if (list != null) {
            return CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        return null;
    }

    public final String getServiceTypes() {
        JSONArray jSONArrayLJIILLIIL;
        int length;
        int length2;
        JSONObject jSONObjectOptJSONObject;
        String str = this.services;
        if (str != null) {
            jSONArrayLJIILLIIL = C337620D5h.LJIILLIIL(str);
        } else {
            jSONArrayLJIILLIIL = null;
        }
        if (jSONArrayLJIILLIIL != null) {
            length = jSONArrayLJIILLIIL.length();
        } else {
            length = 0;
        }
        if (length <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (jSONArrayLJIILLIIL != null) {
            try {
                length2 = jSONArrayLJIILLIIL.length();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.vo.log11.anc61", "gsertyp3", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            length2 = 0;
        }
        for (int i = 0; i < length2; i++) {
            if (jSONArrayLJIILLIIL != null && (jSONObjectOptJSONObject = jSONArrayLJIILLIIL.optJSONObject(i)) != null) {
                arrayList.add(Integer.valueOf(jSONObjectOptJSONObject.optInt("service_type")));
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null);
    }

    public AnchorV4LogisticsAndCouponBusinessMeta(String str, String str2, String str3, OpenInfoMeta openInfoMeta, List<String> list, List<Integer> list2, List<Integer> list3, Long l, String str4, String str5, boolean z, String str6, String str7, String str8, String str9, String str10) {
        this.services = str;
        this.specialService = str2;
        this.couponMeta = str3;
        this.openInfoMeta = openInfoMeta;
        this.logisticsJumpUrls = list;
        this.logisticsTextType = list2;
        this.logisticsType = list3;
        this.deliveryStatus = l;
        this.rawData = str4;
        this.logData = str5;
        this.hasLogistics = z;
        this.newbieServiceUrl = str6;
        this.carModelLink = str7;
        this.hasAddCar = str8;
        this.guaranteeHeaderUrl = str9;
        this.servicePanelUrl = str10;
    }
}
