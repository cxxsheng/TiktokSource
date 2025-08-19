package com.ss.android.ugc.aweme.emoji.experiment;

import X.C1731130v2a;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_xmoji_block_enable_status")
/* loaded from: classes29.dex */
public final class EmojiXEmojiSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final C1731130v2a LIZ = new C1731130v2a(1, "https://p6.douyinpic.com/aweme-client-static-resource/img_xmoji_float.png~tplv-obj.image", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https://p6.douyinpic.com/aweme-client-static-resource/xmoji_heart.webp~tplv-obj.image", "https://p6.douyinpic.com/aweme-client-static-resource/xmoji_red_packet.webp~tplv-obj.image", "https://p6.douyinpic.com/aweme-client-static-resource/xmoji_really.webp~tplv-obj.image", "https://p6.douyinpic.com/aweme-client-static-resource/xmoji_yo.webp~tplv-obj.image"}), 0, 0, 600, "https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/douyin/2369454e-7abe-4c72-ad96-eb073c8e0332.html", 5.0f, 10, 5);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(31));

    public static C1731130v2a LIZ() {
        return (C1731130v2a) LIZIZ.getValue();
    }
}
