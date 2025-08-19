package com.ss.android.ugc.aweme.im.group.api.exp;

import X.C393560FOl;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;

@SettingsKey("im_public_group_agreement_config")
/* loaded from: classes54.dex */
public final class IMPublicGroupAgreementSetting {

    @Group(isDefault = true, value = "默认")
    public static final C393560FOl LIZ = new C393560FOl("请遵守群聊公约", "在公开群发言，需遵循法律法规以及《群聊公约》，如该群有风险可举报");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(202));
}
