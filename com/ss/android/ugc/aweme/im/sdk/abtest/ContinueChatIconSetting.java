package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_consecutive_chat_days_icon_config")
/* loaded from: classes13.dex */
public final class ContinueChatIconSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final Map<String, Object> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("disable_icon", "https://p3.douyinpic.com/aweme-client-static-resource/thin_consecutive_flame_btn_off@3x.png~tplv-obj.image"), TuplesKt.to("enable_icon", "https://p3.douyinpic.com/aweme-client-static-resource/thin_consecutive_flame_btn_on@3x.png~tplv-obj.image"), TuplesKt.to("chat_days_disable", "https://p3.douyinpic.com/aweme-client-static-resource/chat_days_disable%403x.png~tplv-obj.image"), TuplesKt.to("chat_days_normal", "https://p3.douyinpic.com/aweme-client-static-resource/chat_days_normal%403x.png~tplv-obj.image"), TuplesKt.to("chat_days_purple", "https://p3.douyinpic.com/aweme-client-static-resource/chat_days_purple%403x.png~tplv-obj.image"), TuplesKt.to("chat_days_blue", "https://p3.douyinpic.com/aweme-client-static-resource/chat_days_blue%403x.png~tplv-obj.image"), TuplesKt.to("chat_days_gold", "https://p3.douyinpic.com/aweme-client-static-resource/chat_days_gold%403x.png~tplv-obj.image"), TuplesKt.to("push_guide_config", "打开朋友通知，及时接收火苗不断"), TuplesKt.to("chat_days_closeFriend", "https://p3.douyinpic.com/aweme-client-static-resource/chat_days_closeFriend%403x.png~tplv-obj.image"), TuplesKt.to("chat_days_newFriend", "https://p3.douyinpic.com/aweme-client-static-resource/new_friend%403x.png~tplv-obj.image"), TuplesKt.to("chat_days_disable_closeFriend", "https://p3.douyinpic.com/aweme-client-static-resource/chat_days_disable_close_friend%403x.png~tplv-obj.image"));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(692));

    public static String LIZ(String level) {
        Intrinsics.checkNotNullParameter(level, "level");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("chat_days_");
        sb.append(level);
        Object obj = ((Map) LIZIZ.getValue()).get(StringBuilderCache.release(sb));
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }
}
