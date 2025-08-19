package com.ss.android.ugc.aweme.utils;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("detail_launch_mob_name")
/* loaded from: classes.dex */
public final class DetailPageMobNameExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DetailPageMobNameExp$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.utils.DetailPageMobNameExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "detail_launch_mob_name", 31744, "detail_feed_launch_monitor");
        }
    });
}
