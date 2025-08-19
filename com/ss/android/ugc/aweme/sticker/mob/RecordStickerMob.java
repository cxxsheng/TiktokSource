package com.ss.android.ugc.aweme.sticker.mob;

import X.C0T61;
import X.C1825410xUe;
import X.C1825780xVF;
import X.C1825810xVI;
import X.C1825820xVJ;
import X.C1825970xVY;
import X.C1826940xX7;
import X.C1827010xXE;
import X.C1827200xXX;
import X.C703310Rba;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchPropMobEvent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class RecordStickerMob {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(ShortVideoContext shortVideoContext, Effect effect) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(effect, "effect");
        CreativeMonitorExperiment.LJII("light_warn_notice_show", new ALambdaS482S0200000_9(shortVideoContext, effect, 134));
    }

    public static void LIZ(SearchPropMobEvent searchPropMobEvent, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if (searchPropMobEvent instanceof C1825780xVF) {
            LIZLLL("prop_search_button_show", shortVideoContext, new ALambdaS867S0100000_36(searchPropMobEvent, 866));
            return;
        }
        if (searchPropMobEvent instanceof C1825410xUe) {
            LIZLLL("click_prop_search_icon", shortVideoContext, new ALambdaS867S0100000_36(searchPropMobEvent, 867));
            return;
        }
        if (searchPropMobEvent instanceof SearchPropMobEvent.GuessTagTrendingWordsShow) {
            LIZLLL("prop_trending_words_show", shortVideoContext, new ALambdaS867S0100000_36(searchPropMobEvent, 868));
            return;
        }
        if (searchPropMobEvent instanceof SearchPropMobEvent.GuessTagTrendingWordsClick) {
            LIZLLL("prop_trending_words_click", shortVideoContext, new ALambdaS867S0100000_36(searchPropMobEvent, 869));
            return;
        }
        if (searchPropMobEvent instanceof C1826940xX7) {
            LIZLLL("prop_search", shortVideoContext, new ALambdaS867S0100000_36(searchPropMobEvent, 870));
            return;
        }
        if (searchPropMobEvent instanceof C703310Rba) {
            LIZLLL("prop_show", shortVideoContext, new ALambdaS541S0200000_16(searchPropMobEvent, shortVideoContext, 91));
            return;
        }
        if (searchPropMobEvent instanceof C1825810xVI) {
            LIZLLL("clear_prop_search_text", shortVideoContext, new ALambdaS867S0100000_36(searchPropMobEvent, 871));
            return;
        }
        if (searchPropMobEvent instanceof C1825820xVJ) {
            LIZLLL("prop_search_cancel", shortVideoContext, new ALambdaS867S0100000_36(searchPropMobEvent, 872));
            return;
        }
        if (searchPropMobEvent instanceof C1825970xVY) {
            LIZLLL("click_prop_search_button", shortVideoContext, new ALambdaS867S0100000_36(searchPropMobEvent, 873));
            return;
        }
        if (searchPropMobEvent instanceof SearchPropMobEvent.TrendingShow) {
            LIZLLL("trending_show", shortVideoContext, new ALambdaS879S0100000_48(searchPropMobEvent, 557));
            return;
        }
        if (searchPropMobEvent instanceof SearchPropMobEvent.TrendingWordsShow) {
            LIZLLL("trending_words_show", shortVideoContext, new ALambdaS879S0100000_48(searchPropMobEvent, 558));
            return;
        }
        if (searchPropMobEvent instanceof SearchPropMobEvent.TrendingWordsClick) {
            LIZLLL("trending_words_click", shortVideoContext, new ALambdaS879S0100000_48(searchPropMobEvent, 559));
            return;
        }
        if (searchPropMobEvent instanceof C1827200xXX) {
            LIZLLL("search_prop_success_rate", shortVideoContext, new ALambdaS867S0100000_36(searchPropMobEvent, 863));
        } else if (searchPropMobEvent instanceof C1827010xXE) {
            LIZLLL("search_prop_recommendation_list_shown_success_rate", shortVideoContext, new ALambdaS867S0100000_36(searchPropMobEvent, 864));
        } else {
            if (!(searchPropMobEvent instanceof SearchPropMobEvent.PropSearchSugSuccess)) {
                return;
            }
            LIZLLL("search_prop_sug_success_rate", shortVideoContext, new ALambdaS867S0100000_36(searchPropMobEvent, 865));
        }
    }

    public static void LIZLLL(String eventName, ShortVideoContext shortVideoContext, Function0 function0) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        CreativeMonitorExperiment.LJFF(eventName, C0T61.LIZIZ(shortVideoContext), new ALambdaS482S0200000_9(shortVideoContext, (ShortVideoContext) function0, (Function0<? extends HashMap<String, String>>) 135));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0091 A[PHI: r5
      0x0091: PHI (r5v2 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String) binds: [B:13:0x0030, B:11:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(androidx.appcompat.app.AppCompatActivity r9, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r10, X.C0R8K r11) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.mob.RecordStickerMob.LIZIZ(androidx.appcompat.app.AppCompatActivity, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext, X.0R8K):void");
    }
}
