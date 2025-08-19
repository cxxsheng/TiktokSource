package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C779780Ubd;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("im_chat_room_multi_instance_v2")
/* loaded from: classes13.dex */
public final class ImChatRoomMultiInstanceSetting {

    @Group(isDefault = true, value = "多实例")
    public static final C779780Ubd LIZ = new C779780Ubd(true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(695));

    public static boolean LIZ() {
        return ((C779780Ubd) LIZIZ.getValue()).LIZ();
    }
}
