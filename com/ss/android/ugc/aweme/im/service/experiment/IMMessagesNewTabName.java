package com.ss.android.ugc.aweme.im.service.experiment;

import X.C1863930yUm;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("im_multitab_tab_display_name_settings")
/* loaded from: classes31.dex */
public final class IMMessagesNewTabName {

    @Group(isDefault = true, value = "配置tab名称")
    public static final C1863930yUm LIZ = new C1863930yUm("聊天", "全部", "服务", "未读", "待跟进", "已留资", "无效消息");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(741));

    public static C1863930yUm LIZ() {
        return (C1863930yUm) LIZIZ.getValue();
    }
}
