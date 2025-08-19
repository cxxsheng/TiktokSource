package com.ss.android.ugc.aweme.feed.danmaku.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

@ABKey("danmaku_use_new_icon")
/* loaded from: classes.dex */
public final class DanmakuUseNewIcon {
    public static final Lazy LIZ = FeedDescExternalKt.LIZLLL((DanmakuUseNewIcon$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuUseNewIcon$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (!ABManager.getInstance().getBooleanValue(true, "danmaku_use_new_icon", 31744, false) && !IPadCommonServiceDelegate.INSTANCE.isPad()) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
}
