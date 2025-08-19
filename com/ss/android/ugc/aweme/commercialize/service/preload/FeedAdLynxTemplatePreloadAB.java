package com.ss.android.ugc.aweme.commercialize.service.preload;

import X.C364501My;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_ad_lynx_template_preload_config")
/* loaded from: classes.dex */
public final class FeedAdLynxTemplatePreloadAB {

    @Group(isDefault = true, value = "不进行预加载")
    public static final C364501My LIZ = new C364501My(null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedAdLynxTemplatePreloadAB$config$2) new Function0<C364501My>() { // from class: com.ss.android.ugc.aweme.commercialize.service.preload.FeedAdLynxTemplatePreloadAB$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C364501My invoke() {
            return (C364501My) ABManager.getInstance().getValueSafely(true, "feed_ad_lynx_template_preload_config", 31744, C364501My.class, FeedAdLynxTemplatePreloadAB.LIZ);
        }
    });
}
