package com.ss.android.ugc.aweme.search.ecommerce.api;

import androidx.fragment.app.Fragment;

/* loaded from: classes20.dex */
public interface IECSearchFragmentAddressService {
    String getInstantAddress(Fragment fragment);

    void remove(Fragment fragment);

    void setCurPage(Fragment fragment);

    void setInstantAddress(Fragment fragment, String str);

    void setInstantAddress(String str);
}
