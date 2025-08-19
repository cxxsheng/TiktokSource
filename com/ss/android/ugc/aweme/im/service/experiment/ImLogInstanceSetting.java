package com.ss.android.ugc.aweme.im.service.experiment;

import X.C2382181I6z;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;

@SettingsKey("im_log_instance_config")
/* loaded from: classes49.dex */
public final class ImLogInstanceSetting {

    @Group(isDefault = true, value = "默认关闭")
    public static final C2382181I6z LIZ = new C2382181I6z();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(369));

    public static boolean LIZ() {
        if (((C2382181I6z) LIZIZ.getValue()).LIZ() == 1) {
            return true;
        }
        return false;
    }
}
