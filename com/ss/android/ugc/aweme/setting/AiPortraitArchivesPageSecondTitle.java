package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

@ABKey("tools_aigc_library_second_title")
/* loaded from: classes2.dex */
public final class AiPortraitArchivesPageSecondTitle {
    public static final AiPortraitArchivesPageSecondTitle INSTANCE = new AiPortraitArchivesPageSecondTitle();

    @Group(isDefault = true, value = "默认")
    public static final String DEFAULT = "";
    public static final Lazy text$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(531));

    public final String getText() {
        Object value = text$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }
}
