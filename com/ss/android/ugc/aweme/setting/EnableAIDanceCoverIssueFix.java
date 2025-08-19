package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("tools_enable_ai_dance_cover_issue_bugfix")
/* loaded from: classes2.dex */
public final class EnableAIDanceCoverIssueFix {

    @Group("关闭")
    public static final boolean DEFAULT = false;

    @Group(isDefault = true, value = "开启")
    public static final boolean ENABLE = true;
    public static final EnableAIDanceCoverIssueFix INSTANCE = new EnableAIDanceCoverIssueFix();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(536));

    public final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
