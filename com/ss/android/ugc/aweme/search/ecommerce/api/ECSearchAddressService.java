package com.ss.android.ugc.aweme.search.ecommerce.api;

import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes20.dex */
public final class ECSearchAddressService implements IECSearchAddressService {
    public static final ECSearchAddressService INSTANCE = new ECSearchAddressService();
    public final /* synthetic */ IECSearchAddressService LIZ = (IECSearchAddressService) ServiceManagerExt.LIZ(Reflection.getOrCreateKotlinClass(IECSearchAddressService.class), new IECSearchAddressService() { // from class: X.0ggn
        @Override // com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchAddressService
        public final String buildAddress(String id, int i) {
            Intrinsics.checkNotNullParameter(id, "id");
            return "";
        }

        @Override // com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchAddressService
        public final String getAddress(Object obj, String str, String str2) {
            return "";
        }

        @Override // com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchAddressService
        public final void setAddress(String str, int i, boolean z) {
        }

        @Override // com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchAddressService
        public final void showAddressDialog(String str) {
        }
    });

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchAddressService
    public String buildAddress(String id, int i) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.LIZ.buildAddress(id, i);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchAddressService
    public String getAddress(Object obj, String str, String str2) {
        return this.LIZ.getAddress(obj, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchAddressService
    public final void setAddress(String str, int i, boolean z) {
        this.LIZ.setAddress(str, i, z);
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchAddressService
    public void showAddressDialog(String str) {
        this.LIZ.showAddressDialog(str);
    }
}
