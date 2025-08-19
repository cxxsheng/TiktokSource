package com.bytedance.android.shopping.api.address;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class AddressResult {
    public final List<AddressResultItem> LIZ;
    public Integer LIZIZ;

    public AddressResult() {
        this(null, null, 3, null);
    }

    public final List<AddressResultItem> getAddressList() {
        return this.LIZ;
    }

    public final String toString() {
        List<AddressResultItem> list = this.LIZ;
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (AddressResultItem addressResultItem : list) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addressType=");
                sb.append(addressResultItem.getAddressType());
                sb.append(" bizcode=");
                sb.append(addressResultItem.getBizCode());
                arrayList.add(StringBuilderCache.release(sb));
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            if (strJoinToString$default != null) {
                return strJoinToString$default;
            }
        }
        return "";
    }

    public final void setErrorCode(Integer num) {
        this.LIZIZ = num;
    }

    public final JSONObject toJSONObject(boolean z, Set<String> set, Set<String> set2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (set2 == null || set2.contains("address_list")) {
            JSONArray jSONArray = new JSONArray();
            List<AddressResultItem> list = this.LIZ;
            if (list != null) {
                for (AddressResultItem addressResultItem : list) {
                    if (set == null || CollectionsKt___CollectionsKt.contains(set, addressResultItem.getBizCode())) {
                        addressResultItem.getClass();
                        JSONObject jSONObject2 = new JSONObject();
                        JSONObject jSONObjectSimplifyAddress = addressResultItem.LIZ;
                        if (jSONObjectSimplifyAddress != null) {
                            if (z) {
                                jSONObjectSimplifyAddress = AddressResultItem.Companion.simplifyAddress(jSONObjectSimplifyAddress, false);
                            }
                            jSONObject2.put("address", jSONObjectSimplifyAddress);
                        }
                        if (!z) {
                            JSONObject jSONObject3 = addressResultItem.LIZIZ;
                            if (jSONObject3 != null) {
                                jSONObject2.put("latest_address", jSONObject3);
                            }
                            jSONObject2.put("address_type", addressResultItem.LIZJ);
                            jSONObject2.put("is_main_page", addressResultItem.LIZLLL);
                        }
                        jSONObject2.put("biz_code", addressResultItem.LJ);
                        jSONArray.put(jSONObject2);
                    }
                }
            }
            jSONObject.put("address_list", jSONArray);
        }
        Integer num = this.LIZIZ;
        if (num != null) {
            int iIntValue = num.intValue();
            if (set2 == null || set2.contains("error_code")) {
                jSONObject.put("error_code", iIntValue);
            }
        }
        return jSONObject;
    }

    public AddressResult(List list, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        list = (i & 1) != 0 ? null : list;
        num = (i & 2) != 0 ? null : num;
        this.LIZ = list;
        this.LIZIZ = num;
    }
}
