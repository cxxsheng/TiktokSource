package com.ss.android.ugc.aweme.im.abtest;

import X.C1728830uys;
import android.view.ViewConfiguration;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_chat_long_click_opt")
/* loaded from: classes29.dex */
public final class ABIMChatLongClickOptSetting {

    @Group(isDefault = true, value = "默认打开")
    public static final C1728830uys LIZ = new C1728830uys(true, ViewConfiguration.getLongPressTimeout(), ViewConfiguration.getDoubleTapTimeout());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(115));
}
