package com.ss.android.ugc.aweme.im.streak.fake.config;

import X.C780240UcN;
import X.C780250UcO;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.streak.fake.define.ContinueChatAction;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("im_consecutive_chat_fake_state_config")
/* loaded from: classes13.dex */
public final class ConsecutiveChatFakeStateConfig {

    @Group(isDefault = true, value = "默认配置")
    public static final C780240UcN[] LIZ = {new C780240UcN(1, new C780250UcO(LiveAudienceAvatarConfig.DEFAULT, "", 1, 0, 0), true, -1, null, 2), new C780240UcN(2, new C780250UcO("gray", "", 2, 0, 0), false, 1, ContinueChatAction.PLUS_DAYS.getValue(), -1), new C780240UcN(3, new C780250UcO("gray", "重燃中", 3, 1, 3), false, 4, null, -1), new C780240UcN(4, new C780250UcO("gray", "重燃中", 3, 1, 3), true, -1, null, 5), new C780240UcN(5, new C780250UcO("gray", "重燃中", 3, 2, 2), false, 6, null, -1), new C780240UcN(6, new C780250UcO("gray", "重燃中", 3, 2, 2), true, -1, null, 7), new C780240UcN(7, new C780250UcO("gray", "重燃中", 3, 3, 1), false, 1, null, -1)};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(723));
}
