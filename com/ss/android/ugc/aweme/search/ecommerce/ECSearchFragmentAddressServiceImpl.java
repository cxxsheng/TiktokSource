package com.ss.android.ugc.aweme.search.ecommerce;

import X.C319390CXe;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.search.abtest.experiment.ECSearchAddressOpt;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchAddressService;
import com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchAddressService;
import com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchFragmentAddressService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ECSearchFragmentAddressServiceImpl implements IECSearchFragmentAddressService {
    public static volatile ECSearchFragmentAddressServiceImpl LIZ;

    public static ECSearchFragmentAddressServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (ECSearchFragmentAddressServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ECSearchFragmentAddressServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchFragmentAddressService
    public final void setInstantAddress(String str) {
        C319390CXe.LIZ.put(Integer.valueOf(C319390CXe.LIZIZ), str);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchFragmentAddressService
    public final void remove(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C319390CXe.LIZ.remove(Integer.valueOf(fragment.hashCode()));
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchFragmentAddressService
    public final String getInstantAddress(Fragment fragment) {
        if (fragment != null) {
            int iHashCode = fragment.hashCode();
            Map<Integer, String> map = C319390CXe.LIZ;
            if (map.containsKey(Integer.valueOf(iHashCode))) {
                return (String) ((LinkedHashMap) map).get(Integer.valueOf(iHashCode));
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchFragmentAddressService
    public final void setCurPage(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        int iHashCode = fragment.hashCode();
        C319390CXe.LIZIZ = iHashCode;
        Map<Integer, String> map = C319390CXe.LIZ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        CharSequence charSequence = (CharSequence) linkedHashMap.get(Integer.valueOf(iHashCode));
        if (charSequence != null && charSequence.length() != 0) {
            if (((Number) ECSearchAddressOpt.LIZ.getValue()).intValue() == 0) {
                IECSearchAddressService.DefaultImpls.setAddress$default(ECSearchAddressService.INSTANCE, (String) linkedHashMap.get(Integer.valueOf(C319390CXe.LIZIZ)), 0, false, 6, null);
                return;
            }
            return;
        }
        map.put(Integer.valueOf(C319390CXe.LIZIZ), IECSearchAddressService.DefaultImpls.getAddress$default(ECSearchAddressService.INSTANCE, fragment, null, "xiaodian.supermarket_pop", 2, null));
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchFragmentAddressService
    public final void setInstantAddress(Fragment fragment, String str) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C319390CXe.LIZ.put(Integer.valueOf(fragment.hashCode()), str);
    }
}
