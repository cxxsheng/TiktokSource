package com.ss.android.ugc.aweme.search.ecommerce.api;

/* loaded from: classes20.dex */
public interface IECSearchAddressService {
    String buildAddress(String str, int i);

    String getAddress(Object obj, String str, String str2);

    void setAddress(String str, int i, boolean z);

    void showAddressDialog(String str);

    public static final class DefaultImpls {
        public static /* synthetic */ String getAddress$default(IECSearchAddressService iECSearchAddressService, Object obj, String str, String str2, int i, Object obj2) {
            if (obj2 == null) {
                if ((i & 1) != 0) {
                    obj = null;
                }
                if ((i & 2) != 0) {
                    str = null;
                }
                if ((i & 4) != 0) {
                    str2 = null;
                }
                return iECSearchAddressService.getAddress(obj, str, str2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAddress");
        }

        public static /* synthetic */ void setAddress$default(IECSearchAddressService iECSearchAddressService, String str, int i, boolean z, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 2) != 0) {
                    i = 1;
                }
                if ((i2 & 4) != 0) {
                    z = false;
                }
                iECSearchAddressService.setAddress(str, i, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setAddress");
        }
    }
}
