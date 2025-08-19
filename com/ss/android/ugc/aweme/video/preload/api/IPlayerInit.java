package com.ss.android.ugc.aweme.video.preload.api;

/* loaded from: classes50.dex */
public interface IPlayerInit {
    public static final IPlayerInit DEF = new IPlayerInit() { // from class: com.ss.android.ugc.aweme.video.preload.api.IPlayerInit.1
        @Override // com.ss.android.ugc.aweme.video.preload.api.IPlayerInit
        public final /* synthetic */ void afterInit() {
            CC.$default$afterInit(this);
        }

        @Override // com.ss.android.ugc.aweme.video.preload.api.IPlayerInit
        public final /* synthetic */ void beforeInit() {
            CC.$default$beforeInit(this);
        }
    };

    /* renamed from: com.ss.android.ugc.aweme.video.preload.api.IPlayerInit$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$afterInit(IPlayerInit iPlayerInit) {
        }

        public static void $default$beforeInit(IPlayerInit iPlayerInit) {
        }
    }

    void afterInit();

    void beforeInit();
}
