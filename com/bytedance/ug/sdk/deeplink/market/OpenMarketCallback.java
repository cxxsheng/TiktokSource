package com.bytedance.ug.sdk.deeplink.market;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes3.dex */
public interface OpenMarketCallback {
    void openMarketFail(String str);

    void startActivity(Context context, Intent intent);
}
