package com.ss.android.ugc.aweme.im.sdk.setting;

import X.C1856770yJE;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("duoshan_notice_push_guide_config")
/* loaded from: classes31.dex */
public final class DuoshanNoticePushGuideSettings {

    @Group(isDefault = true)
    public static final C1856770yJE LIZ = new C1856770yJE("当前无法接收新消息通知", "打开提醒", "开启后, 抖音聊天消息优先在多闪发送", null, 30, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(703));

    public static C1856770yJE LIZ() {
        return (C1856770yJE) LIZIZ.getValue();
    }
}
