package com.bytedance.caijing.sdk.infra.base.api.phone;

import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes48.dex */
public interface PhoneCarrierService extends ICJService {
    void getAuthToken(OnAuthTokenResult onAuthTokenResult);

    String getCurrentPhoneCarrier();

    void getMaskedPhoneInfo(OnMaskedPhoneResult onMaskedPhoneResult);
}
