package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("top_one_tips_prefix_text")
/* loaded from: classes.dex */
public final class TopOneTipsPrefixText {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((TopOneTipsPrefixText$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.TopOneTipsPrefixText$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "top_one_tips_prefix_text", 31744, "AI抖音");
        }
    });
}
