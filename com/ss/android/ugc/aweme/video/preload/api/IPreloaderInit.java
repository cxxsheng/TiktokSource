package com.ss.android.ugc.aweme.video.preload.api;

/* loaded from: classes21.dex */
public interface IPreloaderInit {
    public static final IPreloaderInit DEF = new IPreloaderInit() { // from class: com.ss.android.ugc.aweme.video.preload.api.IPreloaderInit.1
        @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderInit
        public final /* synthetic */ void afterInitAsync() {
            CC.$default$afterInitAsync(this);
        }

        @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderInit
        public final /* synthetic */ void afterInitSync() {
            CC.$default$afterInitSync(this);
        }

        @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderInit
        public final /* synthetic */ void beforeInitAsync() {
            CC.$default$beforeInitAsync(this);
        }

        @Override // com.ss.android.ugc.aweme.video.preload.api.IPreloaderInit
        public final /* synthetic */ void beforeInitSync() {
            CC.$default$beforeInitSync(this);
        }
    };

    /* renamed from: com.ss.android.ugc.aweme.video.preload.api.IPreloaderInit$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$afterInitAsync(IPreloaderInit iPreloaderInit) {
        }

        public static void $default$afterInitSync(IPreloaderInit iPreloaderInit) {
        }

        public static void $default$beforeInitAsync(IPreloaderInit iPreloaderInit) {
        }

        public static void $default$beforeInitSync(IPreloaderInit iPreloaderInit) {
        }
    }

    void afterInitAsync();

    void afterInitSync();

    void beforeInitAsync();

    void beforeInitSync();
}
