package com.bytedance.android.livesdkapi.brightness;

import android.app.Activity;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.chatroom.brightness.LiveBrightnessService")
/* loaded from: classes34.dex */
public interface ILiveBrightnessService extends IService {
    Float adjustWindowBright(Activity activity, float f);

    void autoBrightnessSet(Activity activity, boolean z);

    int getAutoBrightnessStatus();

    int getEnvBrightnessValue();

    int getSystemValue(Activity activity);

    void reset();

    void resetSystemBright(Activity activity);

    void setBright(Activity activity, float f);
}
