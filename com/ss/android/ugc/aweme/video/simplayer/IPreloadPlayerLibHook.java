package com.ss.android.ugc.aweme.video.simplayer;

/* loaded from: classes36.dex */
public interface IPreloadPlayerLibHook {
    public static final IPreloadPlayerLibHook DEF = new IPreloadPlayerLibHook() { // from class: com.ss.android.ugc.aweme.video.simplayer.IPreloadPlayerLibHook.1
        @Override // com.ss.android.ugc.aweme.video.simplayer.IPreloadPlayerLibHook
        public final void afterLibLoad() {
        }

        @Override // com.ss.android.ugc.aweme.video.simplayer.IPreloadPlayerLibHook
        public final void beforeLibLoad() {
        }
    };

    void afterLibLoad();

    void beforeLibLoad();
}
