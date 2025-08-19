package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_template_tag_reverse_enable")
/* loaded from: classes.dex */
public final class FeedTemplateTagReverseEnable {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedTemplateTagReverseEnable$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.ab.FeedTemplateTagReverseEnable$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (!ABManager.getInstance().getBooleanValue(true, "feed_template_tag_reverse_enable", 31744, false)) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
}
