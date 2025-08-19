package com.ss.android.ugc.aweme.experiment;

import X.C2248281CsR;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("aweme_notice_issue_fix_setting")
/* loaded from: classes44.dex */
public final class AwemeNoticeIssueFixSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final C2248281CsR LIZ = new C2248281CsR(Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(98));

    @JvmStatic
    public static final boolean LIZ() {
        return Intrinsics.areEqual(((C2248281CsR) LIZIZ.getValue()).LIZIZ(), Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        return Intrinsics.areEqual(((C2248281CsR) LIZIZ.getValue()).LIZJ(), Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean LIZJ() {
        return Intrinsics.areEqual(((C2248281CsR) LIZIZ.getValue()).LIZLLL(), Boolean.TRUE);
    }
}
