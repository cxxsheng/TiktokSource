package com.ss.android.ugc.aweme.profile.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@SettingsKey("special_account_status_new_style_text")
/* loaded from: classes22.dex */
public final class SpecialAccountStatusNewStyleTextSetting {

    @Group
    public static final SpecialAccountStatusTextStruct LIZ = new SpecialAccountStatusTextStruct("对方已被你拉黑", "你已拉黑对方，无法查看其作品", "暂无内容", "由于对方的隐私设置，你无法看到 Ta 的作品", "私密账号", "关注账号即可查看内容和喜欢");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(480));

    public static SpecialAccountStatusTextStruct LIZ() {
        return (SpecialAccountStatusTextStruct) LIZIZ.getValue();
    }
}
