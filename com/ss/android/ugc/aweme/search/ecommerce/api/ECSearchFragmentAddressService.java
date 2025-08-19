package com.ss.android.ugc.aweme.search.ecommerce.api;

import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes20.dex */
public final class ECSearchFragmentAddressService implements IECSearchFragmentAddressService {
    public static final ECSearchFragmentAddressService INSTANCE = new ECSearchFragmentAddressService();
    public final /* synthetic */ IECSearchFragmentAddressService LIZ = (IECSearchFragmentAddressService) ServiceManagerExt.LIZ(Reflection.getOrCreateKotlinClass(IECSearchFragmentAddressService.class), new IECSearchFragmentAddressService() { // from class: X.0gkT
        @Override // com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchFragmentAddressService
        public final String getInstantAddress(Fragment fragment) {
            return "";
        }

        @Override // com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchFragmentAddressService
        public final void remove(Fragment fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
        }

        @Override // com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchFragmentAddressService
        public final void setCurPage(Fragment fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
        }

        @Override // com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchFragmentAddressService
        public final void setInstantAddress(Fragment fragment, String str) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
        }

        @Override // com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchFragmentAddressService
        public final void setInstantAddress(String str) {
        }
    });

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchFragmentAddressService
    public String getInstantAddress(Fragment fragment) {
        return this.LIZ.getInstantAddress(fragment);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchFragmentAddressService
    public void remove(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ.remove(fragment);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchFragmentAddressService
    public void setCurPage(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ.setCurPage(fragment);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchFragmentAddressService
    public void setInstantAddress(Fragment fragment, String str) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ.setInstantAddress(fragment, str);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchFragmentAddressService
    public void setInstantAddress(String str) {
        this.LIZ.setInstantAddress(str);
    }
}
