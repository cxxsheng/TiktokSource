package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.vivo.push.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("im_platformation_backup")
/* loaded from: classes31.dex */
public final class MessageConfBackupSettings {

    @Group(isDefault = true, value = "默认兜底内容")
    public static final MessageConfBackup LIZ = new MessageConfBackup();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS334S0000000_36.get$arr$(BuildConfig.VERSION_CODE));
}
