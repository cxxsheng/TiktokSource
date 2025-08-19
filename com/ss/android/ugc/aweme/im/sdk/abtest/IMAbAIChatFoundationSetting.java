package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C1709110uT4;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_silver_wing_base_func_config")
/* loaded from: classes29.dex */
public final class IMAbAIChatFoundationSetting {

    @Group(isDefault = true, value = "线上对照")
    public static final C1709110uT4 LIZ = new C1709110uT4(1, 0, 1, 1, 1, 1, 0, 1, 1, "所有对话由智能模型生成，内容仅供参考。开始聊天前，请阅读并同意$0$", "《Al 聊天使用须知》", "《抖音心晴AI 聊天使用须知》", "aweme://webview?url=https://lf9-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/im/ai-chat.html", "aweme://lynxview/?enable_prefetch=1&enable_canvas=1&enable_canvas_optimize=1&url=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Femotion_care_fe%2Femotion_care_fe%2Fpages%2Fxiaoan-psychological-area%2Fmood-agreement%2Ftemplate%2Ftemplate.js&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Femotion_care_fe%2Femotion_care_fe%2Fpages%2Fxiaoan-psychological-area%2Fmood-agreement%2Ftemplate%2Ftemplate.js&channel=emotion_care_fe&bundle=/pages/xiaoan-psychological-area/mood-agreement/template/template.js&hide_nav_bar=true&should_full_screen=1&use_gecko_first=1", "开始聊天", "https://p3.douyinpic.com/aweme-client-static-resource/ic_im_ai_chat_logo.png~tplv-obj.image", "所有对话由 AI 生成，输出信息仅作参考", true, false, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));

    public static boolean LIZ() {
        if (LIZJ().LJIIIZ() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        if (LIZJ().LJIILJJIL() == 1) {
            return true;
        }
        return false;
    }

    public static C1709110uT4 LIZJ() {
        return (C1709110uT4) LIZIZ.getValue();
    }
}
