package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C1DDX;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

@SettingsKey("im_social_effect_setting")
/* loaded from: classes44.dex */
public final class ImSocialEffectSetting {

    @Group(isDefault = true)
    public static final C1DDX LIZ = new C1DDX("和朋友玩特效", "玩一玩", true, "合拍", "玩一玩", "待合拍", Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, "im_private", "私聊", "im_group", "群聊", "im_effect", "101", true, 5, true, true, 0, false, 60, "最近玩过", "精选特效", true, 3, 99, "位朋友玩过", "立即玩", 6, true, 0.9f, 100, 22, -123321, true, 0.8f, 1.76f, "99.9.9");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(236));

    public static C1DDX LIZ() {
        return (C1DDX) LIZIZ.getValue();
    }
}
