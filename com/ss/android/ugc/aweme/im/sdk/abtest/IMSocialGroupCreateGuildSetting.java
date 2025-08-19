package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C0MF2;
import X.C569420MEv;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("im_social_group_create_guild_settings")
/* loaded from: classes6.dex */
public final class IMSocialGroupCreateGuildSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final C0MF2 LIZ;
    public static final Lazy LIZIZ;

    static {
        C0MF2 c0mf2 = new C0MF2();
        c0mf2.LJII();
        c0mf2.LJI();
        c0mf2.LJFF();
        c0mf2.LJ(CollectionsKt__CollectionsKt.listOf((Object[]) new C569420MEv[]{new C569420MEv("设置群名称", 6, null, null, null, null), new C569420MEv("添加朋友", 0, null, null, null, null), new C569420MEv("打招呼", 7, null, null, null, null)}));
        LIZ = c0mf2;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(294));
    }
}
