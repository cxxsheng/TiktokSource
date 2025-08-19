package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("c2_interactive_entry_touch_opt")
/* loaded from: classes42.dex */
public final class C2InteractiveEntryTouchOpt {

    @Group(isDefault = true, value = "线上对照")
    public static final TouchOptConfig LIZ = new TouchOptConfig(false, -1, -1, true, true, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(280));

    public static TouchOptConfig LIZ() {
        return (TouchOptConfig) LIZIZ.getValue();
    }
}
