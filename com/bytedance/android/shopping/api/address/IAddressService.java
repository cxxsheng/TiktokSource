package com.bytedance.android.shopping.api.address;

import X.C1175440gaJ;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public interface IAddressService {
    AddressResult getAddress(Object obj, String str, int i);

    AddressUpdateDialogConfig getAddressUpdateDialogConfig();

    String getBtmCodeInSaas(String str);

    void setAddress(JSONObject jSONObject, int i, boolean z, IResultCallback iResultCallback, C1175440gaJ c1175440gaJ);

    void showAddressUpdateDialog(String str);

    public static final class DefaultImpls {
        public static /* synthetic */ AddressResult getAddress$default(IAddressService iAddressService, Object obj, String str, int i, int i2, Object obj2) {
            if (obj2 == null) {
                if ((i2 & 1) != 0) {
                    obj = null;
                }
                if ((i2 & 2) != 0) {
                    str = null;
                }
                if ((i2 & 4) != 0) {
                    i = -1;
                }
                return iAddressService.getAddress(obj, str, i);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAddress");
        }
    }
}
