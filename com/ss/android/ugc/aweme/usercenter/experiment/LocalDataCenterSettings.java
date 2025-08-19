package com.ss.android.ugc.aweme.usercenter.experiment;

import X.C379050Emq;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;

@SettingsKey("local_data_center_config")
/* loaded from: classes54.dex */
public final class LocalDataCenterSettings {

    @Group
    public static final C379050Emq LIZ = new C379050Emq();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS304S0000000_8.get$arr$(351));

    public static C379050Emq LIZ() {
        return (C379050Emq) LIZIZ.getValue();
    }
}
