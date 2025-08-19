package com.bytedance.android.livesdkapi.service;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.floatview.FloatWindowService")
/* loaded from: classes16.dex */
public interface IFloatWindowService extends IService {
    void hideFloatWindow();

    boolean isAppBackground();

    boolean isFloatWindowOpen(Context context);

    boolean isInnerFloatPlay();

    boolean isPipModeOpen();

    boolean useSharePlayer();
}
