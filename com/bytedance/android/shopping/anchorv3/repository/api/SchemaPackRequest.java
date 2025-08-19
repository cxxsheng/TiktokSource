package com.bytedance.android.shopping.anchorv3.repository.api;

import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.android.shopping.anchorv3.utils.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SchemaPackRequest extends PdpPackRequestParam {

    @SerializedName("ab_params")
    public JSONObject abParams;

    @SerializedName("bff_type")
    public final String bffType;

    @SerializedName("biz_context")
    public final JSONObject bizContext;

    @SerializedName("chain_info")
    public final JSONObject chainInfo;

    @SerializedName("client_params")
    public JSONObject clientParams;

    @SerializedName("custom_params")
    public JSONObject customParams;

    @SerializedName("extra_params")
    public JSONObject extraParams;
    public final List<String> identifiers;

    @SerializedName("pass_through")
    public JSONArray passThrough;

    @SerializedName("platform_params")
    public JSONObject platformParams;

    @SerializedName("product_info")
    public final JSONObject productInfo;

    @SerializedName("slice_sdk_version")
    public final String sliceSdkVersion;

    @SerializedName("source_btm_token")
    public final String sourceBtmToken;

    @SerializedName("user_info")
    public JSONObject userInfo;

    public final SchemaPackRequest copy(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, JSONObject jSONObject5, JSONObject jSONObject6, JSONObject jSONObject7, JSONObject jSONObject8, JSONArray jSONArray, JSONObject jSONObject9, String str2, String str3, List<String> list) {
        return new SchemaPackRequest(str, jSONObject, jSONObject2, jSONObject3, jSONObject4, jSONObject5, jSONObject6, jSONObject7, jSONObject8, jSONArray, jSONObject9, str2, str3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SchemaPackRequest)) {
            return false;
        }
        SchemaPackRequest schemaPackRequest = (SchemaPackRequest) obj;
        return Intrinsics.areEqual(this.bffType, schemaPackRequest.bffType) && Intrinsics.areEqual(this.productInfo, schemaPackRequest.productInfo) && Intrinsics.areEqual(this.bizContext, schemaPackRequest.bizContext) && Intrinsics.areEqual(this.chainInfo, schemaPackRequest.chainInfo) && Intrinsics.areEqual(this.userInfo, schemaPackRequest.userInfo) && Intrinsics.areEqual(this.abParams, schemaPackRequest.abParams) && Intrinsics.areEqual(this.customParams, schemaPackRequest.customParams) && Intrinsics.areEqual(this.clientParams, schemaPackRequest.clientParams) && Intrinsics.areEqual(this.platformParams, schemaPackRequest.platformParams) && Intrinsics.areEqual(this.passThrough, schemaPackRequest.passThrough) && Intrinsics.areEqual(this.extraParams, schemaPackRequest.extraParams) && Intrinsics.areEqual(this.sliceSdkVersion, schemaPackRequest.sliceSdkVersion) && Intrinsics.areEqual(this.sourceBtmToken, schemaPackRequest.sourceBtmToken) && Intrinsics.areEqual(this.identifiers, schemaPackRequest.identifiers);
    }

    public int hashCode() {
        String str = this.bffType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        JSONObject jSONObject = this.productInfo;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONObject jSONObject2 = this.bizContext;
        int iHashCode3 = (iHashCode2 + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31;
        JSONObject jSONObject3 = this.chainInfo;
        int iHashCode4 = (iHashCode3 + (jSONObject3 == null ? 0 : jSONObject3.hashCode())) * 31;
        JSONObject jSONObject4 = this.userInfo;
        int iHashCode5 = (iHashCode4 + (jSONObject4 == null ? 0 : jSONObject4.hashCode())) * 31;
        JSONObject jSONObject5 = this.abParams;
        int iHashCode6 = (iHashCode5 + (jSONObject5 == null ? 0 : jSONObject5.hashCode())) * 31;
        JSONObject jSONObject6 = this.customParams;
        int iHashCode7 = (iHashCode6 + (jSONObject6 == null ? 0 : jSONObject6.hashCode())) * 31;
        JSONObject jSONObject7 = this.clientParams;
        int iHashCode8 = (iHashCode7 + (jSONObject7 == null ? 0 : jSONObject7.hashCode())) * 31;
        JSONObject jSONObject8 = this.platformParams;
        int iHashCode9 = (iHashCode8 + (jSONObject8 == null ? 0 : jSONObject8.hashCode())) * 31;
        JSONArray jSONArray = this.passThrough;
        int iHashCode10 = (iHashCode9 + (jSONArray == null ? 0 : jSONArray.hashCode())) * 31;
        JSONObject jSONObject9 = this.extraParams;
        int iHashCode11 = (iHashCode10 + (jSONObject9 == null ? 0 : jSONObject9.hashCode())) * 31;
        String str2 = this.sliceSdkVersion;
        int iHashCode12 = (iHashCode11 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sourceBtmToken;
        int iHashCode13 = (iHashCode12 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.identifiers;
        return iHashCode13 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "SchemaPackRequest(bffType=" + this.bffType + ", productInfo=" + this.productInfo + ", bizContext=" + this.bizContext + ", chainInfo=" + this.chainInfo + ", userInfo=" + this.userInfo + ", abParams=" + this.abParams + ", customParams=" + this.customParams + ", clientParams=" + this.clientParams + ", platformParams=" + this.platformParams + ", passThrough=" + this.passThrough + ", extraParams=" + this.extraParams + ", sliceSdkVersion=" + this.sliceSdkVersion + ", sourceBtmToken=" + this.sourceBtmToken + ", identifiers=" + this.identifiers + ')';
    }

    public final JSONObject getAbParams() {
        return this.abParams;
    }

    public final String getBffType() {
        return this.bffType;
    }

    public final JSONObject getBizContext() {
        return this.bizContext;
    }

    public final JSONObject getChainInfo() {
        return this.chainInfo;
    }

    public final JSONObject getClientParams() {
        return this.clientParams;
    }

    public final JSONObject getCustomParams() {
        return this.customParams;
    }

    public final JSONObject getExtraParams() {
        return this.extraParams;
    }

    public final List<String> getIdentifiers() {
        return this.identifiers;
    }

    public final JSONArray getPassThrough() {
        return this.passThrough;
    }

    public final JSONObject getPlatformParams() {
        return this.platformParams;
    }

    public final JSONObject getProductInfo() {
        return this.productInfo;
    }

    public final String getSliceSdkVersion() {
        return this.sliceSdkVersion;
    }

    public final String getSourceBtmToken() {
        return this.sourceBtmToken;
    }

    public final JSONObject getUserInfo() {
        return this.userInfo;
    }

    @Override // com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam
    public String getEcomSceneId() {
        String strOptString;
        JSONObject jSONObject = this.chainInfo;
        if (jSONObject == null || (strOptString = jSONObject.optString("ecom_scene_id")) == null) {
            return "";
        }
        return strOptString;
    }

    @Override // com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam
    /* renamed from: isPreload */
    public boolean mo332isPreload() {
        JSONObject jSONObject = this.clientParams;
        if (jSONObject == null || jSONObject.optInt("is_preload_req") != 1) {
            return false;
        }
        return true;
    }

    public SchemaPackRequest() {
        this(ProfileManager.VERSION, null, null, null, null, null, null, null, null, null, null, "", "", null);
    }

    @Override // com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam
    public JSONObject asJsonDescription() {
        try {
            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(GsonHelper.get(), this);
            Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject, "anyToJSONObject(...)");
            return jSONObjectAnyToJSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.rep.api.sch2", "asJsonDescription", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    @Override // com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam
    public PdpPackRequestParam getSimplifiedCacheKey() {
        String strOptString;
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObject = this.productInfo;
        String strOptString2 = null;
        if (jSONObject != null) {
            strOptString2 = jSONObject.optString("promotion_id");
        }
        String str = "";
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        arrayList.add(strOptString2);
        JSONObject jSONObject2 = this.bizContext;
        if (jSONObject2 != null && (strOptString = jSONObject2.optString("ecom_scene_id")) != null) {
            str = strOptString;
        }
        arrayList.add(str);
        return new SchemaPackRequest(ProfileManager.VERSION, null, null, null, null, null, null, null, null, null, null, "", "", arrayList);
    }

    public final void setAbParams(JSONObject jSONObject) {
        this.abParams = jSONObject;
    }

    public final void setClientParams(JSONObject jSONObject) {
        this.clientParams = jSONObject;
    }

    public final void setCustomParams(JSONObject jSONObject) {
        this.customParams = jSONObject;
    }

    public final void setExtraParams(JSONObject jSONObject) {
        this.extraParams = jSONObject;
    }

    public final void setPassThrough(JSONArray jSONArray) {
        this.passThrough = jSONArray;
    }

    public final void setPlatformParams(JSONObject jSONObject) {
        this.platformParams = jSONObject;
    }

    public final void setUserInfo(JSONObject jSONObject) {
        this.userInfo = jSONObject;
    }

    @Override // com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam
    public void updateAddressDetail(String addressList) throws JSONException {
        Intrinsics.checkNotNullParameter(addressList, "addressList");
        JSONObject jSONObject = this.userInfo;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        jSONObject.put("address_detail", addressList);
        this.userInfo = jSONObject;
    }

    @Override // com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam
    public void updateClientStorage(String str) throws JSONException {
        if (str == null) {
            return;
        }
        JSONObject jSONObject = this.clientParams;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        jSONObject.put("client_storage", str);
        this.clientParams = jSONObject;
    }

    @Override // com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam
    public void updateFullResp(boolean z) throws JSONException {
        JSONObject jSONObject = this.clientParams;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("full_resp", z);
            this.clientParams = jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.rep.api.sch2", "ufures11", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam
    public void updateIsAuth(boolean z) throws JSONException {
        String str;
        JSONObject jSONObject = this.clientParams;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jSONObject.put("is_auth", str);
        this.clientParams = jSONObject;
    }

    @Override // com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam
    public void updateNormalSkuId(String str) throws JSONException {
        JSONObject jSONObject = this.productInfo;
        if (jSONObject != null) {
            try {
                jSONObject.put("normal_sku_id", str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.rep.api.sch2", "unorskuid", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam
    public void updateShopRecommendTabIndex(Integer num) throws JSONException {
        JSONObject jSONObject = this.clientParams;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("shop_recommend_tab_index", num);
            this.clientParams = jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.rep.api.sch2", "usho1rec2tabind", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam
    public void updateSelectedIds(List<String> list) throws JSONException {
        if (list != null && !list.isEmpty()) {
            JSONObject jSONObject = this.clientParams;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                jSONObject.put("default_spec_id", new JSONArray((Collection) list));
                this.clientParams = jSONObject;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.rep.api.sch2", "usel1ids", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam
    public void updateSkuSwitch(String str) throws JSONException {
        String str2;
        JSONObject jSONObject = this.productInfo;
        if (jSONObject != null) {
            try {
                if (AnchorV3ParamKt.isNotNullOrEmpty(str)) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                jSONObject.put("sku_switch", str2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.rep.api.sch2", "uskusw", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam
    public void updateAddressId(String str, Integer num) throws JSONException {
        JSONObject jSONObject = this.userInfo;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        jSONObject.put("user_addr_id", str);
        jSONObject.put("receive_address_id", str);
        jSONObject.put("address_type", num);
        this.userInfo = jSONObject;
    }

    public SchemaPackRequest(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, JSONObject jSONObject5, JSONObject jSONObject6, JSONObject jSONObject7, JSONObject jSONObject8, JSONArray jSONArray, JSONObject jSONObject9, String str2, String str3, List<String> list) {
        this.bffType = str;
        this.productInfo = jSONObject;
        this.bizContext = jSONObject2;
        this.chainInfo = jSONObject3;
        this.userInfo = jSONObject4;
        this.abParams = jSONObject5;
        this.customParams = jSONObject6;
        this.clientParams = jSONObject7;
        this.platformParams = jSONObject8;
        this.passThrough = jSONArray;
        this.extraParams = jSONObject9;
        this.sliceSdkVersion = str2;
        this.sourceBtmToken = str3;
        this.identifiers = list;
    }
}
