package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("im_group_manager_see_history_msg_setting")
/* loaded from: classes13.dex */
public final class ImGroupMangerCanSeeHisMsgSetting {
    public static final ImGroupMangerCanSeeHisMsgSetting INSTANCE = new ImGroupMangerCanSeeHisMsgSetting();
    public static final Lazy IS_OPEN$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(697));

    @Group(isDefault = true, value = "默认打开")
    public static final int OPEN = 1;

    @JvmStatic
    public static /* synthetic */ void getIS_OPEN$annotations() {
    }

    public static final boolean getIS_OPEN() {
        return ((Boolean) IS_OPEN$delegate.getValue()).booleanValue();
    }
}
