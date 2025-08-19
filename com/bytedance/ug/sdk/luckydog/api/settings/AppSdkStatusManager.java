package com.bytedance.ug.sdk.luckydog.api.settings;

import X.C204966152b;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes37.dex */
public class AppSdkStatusManager {
    public final AtomicBoolean LIZ = new AtomicBoolean(false);

    public static AppSdkStatusManager getInstance() {
        return C204966152b.LIZ;
    }

    public boolean getLuckyDogSdkEnable() {
        return this.LIZ.get();
    }
}
