package com.ss.android.ugc.aweme.im.streak.settings;

import X.C1740710vI2;
import X.C1750660vY5;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.streak.constant.StreakLevel;
import com.ss.android.ugc.aweme.im.streak.constant.StreakState;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_streak_icon_config")
/* loaded from: classes36.dex */
public final class StreakIconSetting {
    public static final Map<String, Integer> LIZ;

    @Group(isDefault = true, value = "默认配置")
    public static final Map<String, String> LIZIZ;
    public static final Lazy LIZJ;

    static {
        StreakLevel streakLevel = StreakLevel.LEVEL_GRAY;
        String level = streakLevel.getLevel();
        Integer numValueOf = Integer.valueOf(R.drawable.im_streak_gray_fire_icon);
        StreakLevel streakLevel2 = StreakLevel.LEVEL_NORMAL;
        String level2 = streakLevel2.getLevel();
        Integer numValueOf2 = Integer.valueOf(R.drawable.im_streak_normal_fire_icon);
        StreakLevel streakLevel3 = StreakLevel.LEVEL_PURPLE;
        StreakLevel streakLevel4 = StreakLevel.LEVEL_BLUE;
        StreakLevel streakLevel5 = StreakLevel.LEVEL_GREEN;
        StreakLevel streakLevel6 = StreakLevel.LEVEL_CLOSE_FRIEND;
        StreakLevel streakLevel7 = StreakLevel.LEVEL_NEW_FRIEND;
        StreakLevel streakLevel8 = StreakLevel.LEVEL_RECOVER_NORMAL;
        StreakLevel streakLevel9 = StreakLevel.LEVEL_TO_RECOVER;
        LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(level, numValueOf), TuplesKt.to(level2, numValueOf2), TuplesKt.to(streakLevel3.getLevel(), Integer.valueOf(R.drawable.im_streak_purple_fire_icon)), TuplesKt.to(streakLevel4.getLevel(), Integer.valueOf(R.drawable.im_streak_blue_fire_icon)), TuplesKt.to(streakLevel5.getLevel(), Integer.valueOf(R.drawable.im_streak_green_fire_icon)), TuplesKt.to(streakLevel6.getLevel(), Integer.valueOf(R.drawable.im_streak_close_friend_fire_icon)), TuplesKt.to(streakLevel7.getLevel(), Integer.valueOf(R.drawable.im_streak_new_friend_icon)), TuplesKt.to(streakLevel8.getLevel(), numValueOf2), TuplesKt.to(streakLevel9.getLevel(), numValueOf));
        LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(streakLevel.getLevel(), "https://p3.douyinpic.com/aweme-client-static-resource/chat_days_disable_3140%403x.png~tplv-obj.image"), TuplesKt.to(streakLevel2.getLevel(), "https://p3.douyinpic.com/aweme-client-static-resource/chat_days_normal_3140%403x.png~tplv-obj.image"), TuplesKt.to(streakLevel5.getLevel(), "https://p3.douyinpic.com/aweme-client-static-resource/chat_days_green_3140%403x.png~tplv-obj.image"), TuplesKt.to(streakLevel3.getLevel(), "https://p3.douyinpic.com/aweme-client-static-resource/chat_days_purple_3140%403x.png~tplv-obj.image"), TuplesKt.to(streakLevel4.getLevel(), "https://p3.douyinpic.com/aweme-client-static-resource/chat_days_blue_3140%403x.png~tplv-obj.image"), TuplesKt.to(streakLevel6.getLevel(), "https://p3.douyinpic.com/aweme-client-static-resource/chat_days_closeFriend_3140%403x.png~tplv-obj.image"), TuplesKt.to(streakLevel7.getLevel(), "https://p3.douyinpic.com/aweme-client-static-resource/new_friend%403x.png~tplv-obj.image"), TuplesKt.to(streakLevel8.getLevel(), "https://p3.douyinpic.com/aweme-client-static-resource/chat_days_normal_3140%403x.png~tplv-obj.image"), TuplesKt.to(streakLevel9.getLevel(), "https://p3.douyinpic.com/aweme-client-static-resource/chat_days_disable_3140%403x.png~tplv-obj.image"));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(580));
    }

    public static Drawable LIZIZ(String level, StreakState streakState) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(streakState, "streakState");
        Integer num = LIZ.get(level);
        if (num != null) {
            return ContextCompat.getDrawable(C1740710vI2.LIZJ(), num.intValue());
        }
        if (streakState == StreakState.LIGHT) {
            return ContextCompat.getDrawable(C1740710vI2.LIZJ(), R.drawable.im_streak_normal_fire_icon);
        }
        return ContextCompat.getDrawable(C1740710vI2.LIZJ(), R.drawable.im_streak_gray_fire_icon);
    }

    public static String LIZ(String level, StreakState streakState) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(streakState, "streakState");
        Lazy lazy = LIZJ;
        String str = (String) ((Map) lazy.getValue()).get(level);
        if (str == null || str.length() == 0) {
            int i = C1750660vY5.LIZ[streakState.ordinal()];
            if (i != 1 && i != 2) {
                if (i != 3) {
                    return null;
                }
                return (String) ((Map) lazy.getValue()).get(StreakLevel.LEVEL_NORMAL.getLevel());
            }
            return (String) ((Map) lazy.getValue()).get(StreakLevel.LEVEL_GRAY.getLevel());
        }
        return str;
    }
}
