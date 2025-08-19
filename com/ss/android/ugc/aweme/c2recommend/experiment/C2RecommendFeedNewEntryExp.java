package com.ss.android.ugc.aweme.c2recommend.experiment;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.c2recommend.experiment.NewEntryConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.NumberOperationKt;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("c2_recommend_feed_entry_style")
/* loaded from: classes33.dex */
public final class C2RecommendFeedNewEntryExp {

    @Group(isDefault = true, value = "线上")
    public static final NewEntryConfig LIZ = new NewEntryConfig(0, 1, 1, 1, 0, MapsKt__MapsKt.mapOf(TuplesKt.to("icon", ""), TuplesKt.to("text", "双列"), TuplesKt.to("background", "#26161823"), TuplesKt.to("radius", Float.valueOf(10.0f)), TuplesKt.to("type", Integer.valueOf(NewEntryConfig.Companion.EntryType.ICON_AND_TEXT.ordinal()))), MapsKt__MapsKt.mapOf(TuplesKt.to("icon_mid", ""), TuplesKt.to("icon_right", ""), TuplesKt.to("text", "切换模式"), TuplesKt.to("disable_fold", ProfileManager.VERSION)));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(123));

    public static boolean LIZIZ() {
        if (LIZLLL().LIZJ() > 0) {
            return true;
        }
        return false;
    }

    public static NewEntryConfig LIZLLL() {
        return (NewEntryConfig) LIZIZ.getValue();
    }

    public static boolean LIZ() {
        String str = (String) LIZJ().get("disable_fold");
        if (str == null) {
            return false;
        }
        return TextUtils.equals(str, ProfileManager.VERSION);
    }

    public static Map LIZJ() {
        if (LIZIZ()) {
            Map<String, String> mapLIZIZ = LIZLLL().LIZIZ();
            if (mapLIZIZ == null) {
                return MapsKt__MapsKt.emptyMap();
            }
            return mapLIZIZ;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public static Map LJ() {
        if (LIZIZ()) {
            Map<String, Object> mapLIZLLL = LIZLLL().LIZLLL();
            if (mapLIZLLL == null) {
                return MapsKt__MapsKt.emptyMap();
            }
            return mapLIZLLL;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public static boolean LJFF() {
        if (LIZIZ() && LIZLLL().LJFF() > 0) {
            return true;
        }
        return false;
    }

    public static boolean LJIIIIZZ() {
        if (!C2EnterAnimationExp.LIZ()) {
            if (LIZIZ() && LIZLLL().LJI() > 0) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean LJI() {
        if (!LJII() && LJIIIIZZ() && LIZLLL().LJ() > 0 && LIZLLL().LIZ() == 0) {
            return true;
        }
        return false;
    }

    public static boolean LJII() {
        if (LJIIIIZZ()) {
            if (C2EnterAnimationExp.LIZ() || (LIZLLL().LJ() > 0 && LIZLLL().LIZ() == 1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIIIZ() {
        Integer num;
        Object obj = LJ().get("type");
        if (obj != null && (num = NumberOperationKt.toInt(obj)) != null && num.intValue() == NewEntryConfig.Companion.EntryType.ONLY_ICON.ordinal()) {
            return true;
        }
        return false;
    }
}
