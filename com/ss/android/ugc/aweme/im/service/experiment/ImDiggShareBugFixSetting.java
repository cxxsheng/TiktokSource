package com.ss.android.ugc.aweme.im.service.experiment;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@SettingsKey("im_digg_share_bug_fix_setting")
/* loaded from: classes40.dex */
public final class ImDiggShareBugFixSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(685));

    @JvmStatic
    public static final boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
