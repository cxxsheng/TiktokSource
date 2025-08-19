package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C575420Man;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("im_long_cover_size")
/* loaded from: classes6.dex */
public final class IMLongCoverSizeSetting {

    @Group(isDefault = true, value = "默认")
    public static final C575420Man LIZ = new C575420Man(600, 1200, 300, 600);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(292));

    public static C575420Man LIZ() {
        return (C575420Man) LIZIZ.getValue();
    }
}
