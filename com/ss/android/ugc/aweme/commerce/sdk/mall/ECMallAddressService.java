package com.ss.android.ugc.aweme.commerce.sdk.mall;

import X.C586340MsP;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.address.AddressResult;
import com.bytedance.android.shopping.api.address.AddressResultItem;
import com.bytedance.android.shopping.api.address.IAddressService;
import com.bytedance.android.shopping.api.address.IResultCallback;
import com.bytedance.android.shopping.api.mall.IECMallAddressService;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECMallAddressService implements IECMallAddressService {
    public static volatile ECMallAddressService LIZ;

    public static ECMallAddressService LJ() {
        if (LIZ == null) {
            synchronized (ECMallAddressService.class) {
                if (LIZ == null) {
                    LIZ = new ECMallAddressService();
                }
            }
        }
        return LIZ;
    }

    public static IECMallAddressService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IECMallAddressService.class, false);
        if (serviceFromMap != null) {
            return (IECMallAddressService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.bytedance.android.shopping.api.mall.IECMallAddressService
    public final JSONObject LIZIZ(Object obj, boolean z) {
        AddressResult address$default;
        IAddressService iAddressService = (IAddressService) ECSdk.INSTANCE.getService(IAddressService.class);
        if (iAddressService == null || (address$default = IAddressService.DefaultImpls.getAddress$default(iAddressService, obj, null, 0, 4, null)) == null) {
            return null;
        }
        return address$default.toJSONObject(z, null, null);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECMallAddressService
    public final String LIZ(Object obj, String str) {
        AddressResult address$default;
        List<AddressResultItem> addressList;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        IAddressService iAddressService = (IAddressService) ECSdk.INSTANCE.getService(IAddressService.class);
        if (iAddressService == null || (address$default = IAddressService.DefaultImpls.getAddress$default(iAddressService, obj, str, 0, 4, null)) == null || (addressList = address$default.getAddressList()) == null || !(!addressList.isEmpty()) || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(address$default.toJSONObject(true, null, null))) == null) {
            return "";
        }
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECMallAddressService
    public final void LIZJ(JSONObject address, int i, boolean z, final C586340MsP c586340MsP) {
        Intrinsics.checkNotNullParameter(address, "address");
        IAddressService iAddressService = (IAddressService) ECSdk.INSTANCE.getService(IAddressService.class);
        if (iAddressService != null) {
            iAddressService.setAddress(address, i, z, new IResultCallback() { // from class: X.1GbN
                @Override // com.bytedance.android.shopping.api.address.IResultCallback
                public final void onSuccess(JSONObject jSONObject) {
                    InterfaceC2339631GbO interfaceC2339631GbO = c586340MsP;
                    if (interfaceC2339631GbO != null) {
                        interfaceC2339631GbO.onSuccess(jSONObject);
                    }
                }

                @Override // com.bytedance.android.shopping.api.address.IResultCallback
                public final void onFailed(int i2, String str) {
                    InterfaceC2339631GbO interfaceC2339631GbO = c586340MsP;
                    if (interfaceC2339631GbO != null) {
                        interfaceC2339631GbO.onFailed(i2, str);
                    }
                }
            }, null);
        }
    }
}
