package com.ss.android.ugc.aweme.privacy.experminent;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("show_relation_bar_switch_text")
/* loaded from: classes.dex */
public final class RelatedBarTextAb {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((RelatedBarTextAb$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.privacy.experminent.RelatedBarTextAb$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "show_relation_bar_switch_text", 31744, "允许平台关联相关内容");
        }
    });
}
