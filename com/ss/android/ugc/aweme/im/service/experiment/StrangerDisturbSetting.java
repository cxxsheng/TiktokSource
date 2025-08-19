package com.ss.android.ugc.aweme.im.service.experiment;

import X.C1IVM;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;

@SettingsKey("im_stranger_anti_disturb_config")
/* loaded from: classes50.dex */
public final class StrangerDisturbSetting {

    @Group(isDefault = true)
    public static final C1IVM LIZ = new C1IVM("全部", "我关注的人", "互相关注的人", "关闭私信", "我的朋友", "确认聊天", "关闭私信", "选择关闭后，将无法收到任何人的私信", "确认关闭", "再想想", "已设置永久关闭陌生人私信", "已设置永久关闭陌生人私信", "已设置永久关闭私信", "🔔 私信接收范围有更新", "当前设置不适用，切换为互相关注可私信 查看", "查看");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(296));

    public static C1IVM LIZ() {
        return (C1IVM) LIZIZ.getValue();
    }
}
