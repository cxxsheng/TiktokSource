package com.ss.android.ugc.aweme.services.composer.flow.result;

import com.ss.android.ugc.aweme.im.ShootTogetherResponse;

/* loaded from: classes5.dex */
public interface ResultHandler {
    void onApiError(Throwable th);

    void onNext(ShootTogetherResponse shootTogetherResponse);
}
