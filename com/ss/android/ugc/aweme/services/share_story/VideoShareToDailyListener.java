package com.ss.android.ugc.aweme.services.share_story;

/* loaded from: classes5.dex */
public interface VideoShareToDailyListener {

    public static final class DefaultImpls {
        public static void onBeforeCompose(VideoShareToDailyListener videoShareToDailyListener, Object obj) {
        }
    }

    boolean onAllReady();

    void onAnyFail();

    void onBeforeCompose(Object obj);

    void onProgress(int i);

    void onStart();
}
