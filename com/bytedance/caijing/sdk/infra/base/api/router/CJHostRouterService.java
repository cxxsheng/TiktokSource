package com.bytedance.caijing.sdk.infra.base.api.router;

import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayOpenSchemeWithContextInterface;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes26.dex */
public interface CJHostRouterService extends ICJService {
    TTCJPayOpenSchemeWithContextInterface getOpenSchemeWithContextInterface();
}
