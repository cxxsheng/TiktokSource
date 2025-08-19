package com.ss.android.ugc.aweme.im.group.impl.business.collect.exp;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.im.abtest.MessageTypeData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("im_group_collect_msg_whitelist")
/* loaded from: classes6.dex */
public final class GroupCollectMsgWhiteListSetting {

    @Group(isDefault = true)
    public static final MessageTypeData[] LIZ = {new MessageTypeData(27, null), new MessageTypeData(30, null), new MessageTypeData(150, null)};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(278));
}
