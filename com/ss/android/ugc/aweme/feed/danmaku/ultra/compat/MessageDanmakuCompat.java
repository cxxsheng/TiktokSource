package com.ss.android.ugc.aweme.feed.danmaku.ultra.compat;

import X.C0XAI;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuSource;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.DanmakuParam;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes14.dex */
public final class MessageDanmakuCompat {
    public static final /* synthetic */ int LIZ = 0;

    public static Object LIZIZ(String str, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new MessageDanmakuCompat$showText$2(str, null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }

    public static void LIZ(DanmakuSource danmakuSource, C0XAI model, DanmakuConfig danmakuConfig) {
        String aid;
        Intrinsics.checkNotNullParameter(danmakuSource, "danmakuSource");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(danmakuConfig, "danmakuConfig");
        DanmakuParam danmakuParamX71 = model.x71();
        if (danmakuParamX71 == null) {
            return;
        }
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        String str = danmakuConfig.LIZ;
        Aweme aweme = model.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!iDanmakuServiceLIZ.T(str, aid)) {
            IDanmakuService iDanmakuServiceLIZ2 = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ2, "getService(...)");
            iDanmakuServiceLIZ2.X(model.getAweme(), danmakuConfig.LIZ, model.getEventType(), "liked_notification", null, true, true);
        }
        danmakuSource.k = new MessageDanmakuCompat$handleMessageDanmakus$1(danmakuParamX71, model, danmakuConfig, null);
    }
}
