package com.ss.android.ugc.aweme.feed.danmaku;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public interface IDanmakuConfigInit {

    public static final class DanmakuConfigInitDefault implements IDanmakuConfigInit {
        @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuConfigInit
        public final String LIZ() {
            return "downgrade";
        }

        @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuConfigInit
        public final void LIZLLL(DanmakuConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
        }
    }

    String LIZ();

    void LIZLLL(DanmakuConfig danmakuConfig);
}
