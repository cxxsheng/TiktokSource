package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("im_platformation_backup_control")
/* loaded from: classes31.dex */
public final class PlatformationBackupControlSettings {

    @Group(isDefault = true, value = "默认不兜底")
    public static final PlatformationBackup LIZ = new PlatformationBackup();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS334S0000000_36.get$arr$(506));
}
