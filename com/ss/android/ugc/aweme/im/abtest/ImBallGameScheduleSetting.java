package com.ss.android.ugc.aweme.im.abtest;

import X.C1730050v0q;
import X.C20433714qi;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

@SettingsKey("im_ball_game_schedule")
/* loaded from: classes5.dex */
public final class ImBallGameScheduleSetting {

    @Group(isDefault = true, value = "默认")
    public static final HashMap<String, String> LIZ = new HashMap<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(171));

    @JvmStatic
    public static final boolean LIZ() throws NumberFormatException {
        long jLongValue;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = 0;
        }
        long j = (jCurrentTimeMillis + jLongValue) / 1000;
        for (Map.Entry entry : ((Map) LIZIZ.getValue()).entrySet()) {
            long j2 = Long.parseLong((String) entry.getKey());
            long j3 = Long.parseLong((String) entry.getValue());
            if (j2 <= j && j <= j3) {
                return true;
            }
        }
        return false;
    }
}
