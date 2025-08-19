package com.bytedance.caijing.sdk.infra.base.api.env;

import com.android.ttcjpaysdk.base.service.ICJPayService;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes35.dex */
public interface ICJPayToutiaoHostService extends ICJPayService, ICJService {
    String getSaasAccessToken();
}
