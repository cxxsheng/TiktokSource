package com.ss.android.ugc.aweme.services.effect;

import android.view.View;

/* loaded from: classes5.dex */
public interface IEffectSdkService {
    View createBefView(BefViewParams befViewParams);

    String getEffectSDKVersion();

    void postBefViewMsg(View view, long j, long j2, long j3, String str);
}
