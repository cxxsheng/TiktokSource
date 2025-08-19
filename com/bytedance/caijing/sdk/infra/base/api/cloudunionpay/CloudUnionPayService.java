package com.bytedance.caijing.sdk.infra.base.api.cloudunionpay;

import android.app.Activity;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes3.dex */
public interface CloudUnionPayService extends ICJService {
    String getVersion();

    void pay(Activity activity, String str, CloudUnionPayResultCallback cloudUnionPayResultCallback);
}
