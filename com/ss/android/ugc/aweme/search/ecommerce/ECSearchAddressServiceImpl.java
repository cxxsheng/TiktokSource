package com.ss.android.ugc.aweme.search.ecommerce;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.address.AddressResult;
import com.bytedance.android.shopping.api.address.AddressResultItem;
import com.bytedance.android.shopping.api.address.IAddressService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchAddressService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class ECSearchAddressServiceImpl implements IECSearchAddressService {
    public static volatile ECSearchAddressServiceImpl LIZ;

    public static ECSearchAddressServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (ECSearchAddressServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ECSearchAddressServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchAddressService
    public final void showAddressDialog(String str) {
        IAddressService iAddressService;
        if (str != null && (iAddressService = (IAddressService) ECSdk.INSTANCE.getService(IAddressService.class)) != null) {
            iAddressService.showAddressUpdateDialog(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchAddressService
    public final String buildAddress(String id, int i) throws JSONException {
        Intrinsics.checkNotNullParameter(id, "id");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", id);
        jSONObject.put("address_type", i);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchAddressService
    public final void setAddress(String str, int i, boolean z) {
        IAddressService iAddressService;
        if (str != null && (iAddressService = (IAddressService) ECSdk.INSTANCE.getService(IAddressService.class)) != null) {
            iAddressService.setAddress(new JSONObject(str), i, z, null, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchAddressService
    public final String getAddress(Object obj, String str, String str2) throws JSONException {
        AddressResult address$default;
        List<AddressResultItem> addressList;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        String string;
        IAddressService iAddressService = (IAddressService) ECSdk.INSTANCE.getService(IAddressService.class);
        String string2 = null;
        if (iAddressService != null && (address$default = IAddressService.DefaultImpls.getAddress$default(iAddressService, obj, str, 0, 4, null)) != null && (addressList = address$default.getAddressList()) != null && str2 != null) {
            for (AddressResultItem addressResultItem : addressList) {
                if (Intrinsics.areEqual(str2, addressResultItem.getBizCode())) {
                    boolean z = false;
                    JSONObject jSONObjectSimplifyAddress = AddressResultItem.Companion.simplifyAddress(addressResultItem.getAddress(), false);
                    try {
                        if (ABManager.getInstance().getIntValue(true, "ec_search_request_with_poi_info", 31744, 1) == 1) {
                            z = true;
                        }
                        if (z && jSONObjectSimplifyAddress != null) {
                            JSONObject address = addressResultItem.getAddress();
                            if (address != null) {
                                jSONObjectOptJSONObject = address.optJSONObject("poi_info");
                            } else {
                                jSONObjectOptJSONObject = null;
                            }
                            if (jSONObjectOptJSONObject != null) {
                                jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("coordinate");
                            } else {
                                jSONObjectOptJSONObject2 = null;
                            }
                            if (jSONObjectOptJSONObject2 == null) {
                                string = null;
                            } else {
                                string = Double.valueOf(jSONObjectOptJSONObject2.optDouble("latitude")).toString();
                            }
                            jSONObjectSimplifyAddress.put("latitude", string);
                            if (jSONObjectOptJSONObject2 != null) {
                                string2 = Double.valueOf(jSONObjectOptJSONObject2.optDouble("longitude")).toString();
                            }
                            jSONObjectSimplifyAddress.put("longitude", string2);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.eco1.ECSearchAddressServiceImpl", "getAddress", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return String.valueOf(jSONObjectSimplifyAddress);
                }
            }
        }
        return null;
    }
}
