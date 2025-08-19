package com.ss.android.ugc.aweme.local_test.services.comment;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public interface IDanmakuTestService {
    public static final Companion Companion = Companion.$$INSTANCE;

    boolean isDanmakuDebugLogOutput();

    boolean isDanmakuExpectShowTimeShow();

    boolean isDanmakuShowBounds();

    boolean isDanmakuShowDebugInfoInBubble();

    boolean isDanmakuShowSpeed();

    boolean isMaskDebugOpen();

    boolean needDanmakuDebugPanel();

    void onDanmakuPositionChange(long j);

    void onDanmakuShow();

    void onSwitchAweme(Aweme aweme);

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final IDanmakuTestService getInstance() {
            Object service = ServiceManager.get().getService(IDanmakuTestService.class);
            Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
            return (IDanmakuTestService) service;
        }
    }
}
