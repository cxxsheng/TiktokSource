package com.ss.android.ugc.aweme.services.video;

import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;

/* loaded from: classes11.dex */
public interface IMiniGamePublishCallback {
    PublishCallback createPublishCallback();

    void onCancel(String str);

    void onError(String str);

    void onSuccess(String str, boolean z, boolean z2);
}
