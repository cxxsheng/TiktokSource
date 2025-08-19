package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("im_external_thread_message_block_list")
/* loaded from: classes6.dex */
public final class ImExternalThreadMessageBlockListSetting {

    @Group(isDefault = true)
    public static final MessageTypeData[] LIZ = {new MessageTypeData(1, null), new MessageTypeData(1001, null), new MessageTypeData(1006, null)};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(180));
}
