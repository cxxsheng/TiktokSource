package com.ss.android.ugc.aweme.plugin.xground.player.api.function.media;

/* loaded from: classes4.dex */
public interface CGUploadStatusListener {
    void onFailed(String str);

    void onProgress(long j, long j2, float f);

    void onStart();

    void onSucceed();
}
