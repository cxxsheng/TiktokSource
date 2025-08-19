package com.ss.android.ugc.aweme.im.service.experiment;

import X.C1709260uTJ;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_stranger_detail_opt_setting")
/* loaded from: classes29.dex */
public final class ImStrangerDetailOptSetting {

    @Group(isDefault = true, value = "默认")
    public static final C1709260uTJ LIZ = new C1709260uTJ("对方回复你或互关之前，可发送 1 条文字消息", "回复或互关之前，对方可发送一条文字消息", "互相关注后才能使用该功能");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(708));

    public static String LIZ() {
        return ((C1709260uTJ) LIZIZ.getValue()).LIZJ();
    }
}
