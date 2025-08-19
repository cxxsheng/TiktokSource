package com.ss.android.ugc.aweme.services.composer;

import com.ss.android.ugc.aweme.services.composer.common.Callback;

/* loaded from: classes5.dex */
public interface ICallbackService {
    Callback getCallback(String str);

    void onStageUpdateV2(String str, float f);

    void removeCallback(String str);

    void setCallback(String str, Callback callback);
}
