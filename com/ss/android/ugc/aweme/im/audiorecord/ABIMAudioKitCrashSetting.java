package com.ss.android.ugc.aweme.im.audiorecord;

import X.C14QF;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@SettingsKey("im_audiokit_crash_fix")
/* loaded from: classes37.dex */
public final class ABIMAudioKitCrashSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final C14QF LIZ = new C14QF(true, true, true, true, true, true, 2);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(351));

    public static C14QF LIZ() {
        return (C14QF) LIZIZ.getValue();
    }
}
