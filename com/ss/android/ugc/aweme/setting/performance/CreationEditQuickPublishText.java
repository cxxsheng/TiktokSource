package com.ss.android.ugc.aweme.setting.performance;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("studio_create_friends_daily_publish_text")
/* loaded from: classes11.dex */
public final class CreationEditQuickPublishText {
    public static final CreationEditQuickPublishText INSTANCE = new CreationEditQuickPublishText();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(366));

    public final String value() {
        return (String) LIZ.getValue();
    }
}
