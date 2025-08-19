package com.ss.android.ugc.aweme.payment.experiment;

import X.C1695540u7B;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@SettingsKey("longvideo_iaa_config")
/* loaded from: classes28.dex */
public final class LongVideoAdUISetting {

    @Group(isDefault = true, value = "默认值")
    public static final C1695540u7B LIZ = new C1695540u7B();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(629));

    public static C1695540u7B LIZ() {
        return (C1695540u7B) LIZIZ.getValue();
    }
}
