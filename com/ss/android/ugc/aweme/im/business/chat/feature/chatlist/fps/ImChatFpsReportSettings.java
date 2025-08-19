package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.fps;

import X.C1738300vE9;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

@SettingsKey("im_chat_fps_report_settings")
/* loaded from: classes29.dex */
public final class ImChatFpsReportSettings {

    @Group("线上对照")
    public static final C1738300vE9 LIZ = new C1738300vE9(true, 20, 5);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(310));

    public static boolean LIZ() {
        Lazy lazy = LIZIZ;
        if (!((C1738300vE9) lazy.getValue()).LIZ() || RangesKt___RangesKt.random(new IntRange(1, 100), Random.Default) > ((C1738300vE9) lazy.getValue()).LIZJ()) {
            return false;
        }
        return true;
    }
}
