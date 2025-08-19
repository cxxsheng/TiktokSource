package com.ss.android.ugc.aweme.im.streak.fake.config;

import X.C395960FXr;
import X.C395990FXu;
import X.C396000FXv;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.im.core.client.IMEnum;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;

@SettingsKey("im_consecutive_chat_fake_chat_config")
/* loaded from: classes54.dex */
public final class ConsecutiveChatFakeChatConfig {

    @Group(isDefault = true, value = "默认配置")
    public static final C396000FXv LIZ = new C396000FXv(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(1, CollectionsKt__CollectionsJVMKt.listOf(193))), new C395990FXu(MapsKt__MapsKt.mapOf(TuplesKt.to(1, CollectionsKt__CollectionsJVMKt.listOf(-1)), TuplesKt.to(21, CollectionsKt__CollectionsJVMKt.listOf(2106)), TuplesKt.to(73, CollectionsKt__CollectionsJVMKt.listOf(-1)), TuplesKt.to(1001, CollectionsKt__CollectionsJVMKt.listOf(-1))), CollectionsKt__CollectionsKt.listOf((Object[]) new C395960FXr[]{new C395960FXr("a:is_from_robot", "contains", ""), new C395960FXr("s:is_recalled", "=", "true"), new C395960FXr("a:auto_msg", "contains", "")})), MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(IMEnum.ConversationType.SINGLE_CHAT), 2), TuplesKt.to(Integer.valueOf(IMEnum.ConversationType.GROUP_CHAT), 2)));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(243));
}
