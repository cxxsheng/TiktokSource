package com.ss.android.ugc.aweme.commercialize.utils;

import X.AnonymousClass1938;
import X.C1570200qr1;
import X.C1572920qvP;
import X.C1572940qvR;
import X.C195P;
import X.C195Q;
import X.C215237195c;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdCardTraceLogger {
    public static C195P LIZIZ;
    public static C195Q LIZJ;
    public static long LIZLLL;
    public static final AdCardTraceLogger LIZ = new AdCardTraceLogger();
    public static final AtomicLong LJ = new AtomicLong(0);
    public static final Map<String, Object> LJFF = new LinkedHashMap();

    public static int LIZLLL(AwemeRawAd awemeRawAd) {
        if (awemeRawAd.getAdType() != 1 && awemeRawAd.getSystemOrigin() != 1) {
            if (awemeRawAd.pricingType != 2) {
                return 1;
            }
            return 2;
        }
        return 3;
    }

    @JvmStatic
    public static final boolean LJIIIIZZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (AnonymousClass1938.LIZIZ(aweme) == null || (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.canShowLynxBtn2CardAnim())) {
            return false;
        }
        return true;
    }

    public static HashMap LIZJ(CardStruct cardStruct) {
        HashMap map = new HashMap();
        if (cardStruct != null && AnonymousClass1938.LJI(cardStruct)) {
            map.put("card_type", Integer.valueOf(cardStruct.getCardType()));
            if (AnonymousClass1938.LJII(cardStruct.getCardUrl())) {
                map.put("sub_refer", "feed_lynx_card");
            } else {
                map.put("sub_refer", "feed_web_card");
            }
        }
        map.putAll(LJFF);
        return map;
    }

    public static void LJII(Aweme aweme) {
        if (!LJIIIIZZ(aweme)) {
            return;
        }
        C195Q c195q = LIZJ;
        if (c195q != null) {
            c195q.run();
        }
        LIZJ = null;
        C195P c195p = LIZIZ;
        if (c195p != null) {
            c195p.run();
        }
        LIZIZ = null;
        LJ.set(0L);
        ((LinkedHashMap) LJFF).clear();
    }

    public final void LJ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (LJIIIIZZ(aweme) && aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            LJ.set(0L);
            C1572920qvP c1572920qvPLIZIZ = LIZIZ(this, awemeRawAdLIZIZ, "adtrace_bind");
            CardStruct cardStructLIZIZ = AnonymousClass1938.LIZIZ(aweme);
            C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(c1572920qvPLIZIZ);
            c1570200qr1LIZ.LJFF = Integer.valueOf(LIZLLL(awemeRawAdLIZIZ));
            c1570200qr1LIZ.LJIILIIL.LIZ(LIZJ(cardStructLIZIZ));
            c1570200qr1LIZ.LIZIZ();
        }
    }

    public static void LIZ(Object value, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        LJFF.put(name, value);
    }

    public final void LJI(Aweme aweme, C215237195c result) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(result, "result");
        LIZJ = null;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return;
        }
        C1572920qvP c1572920qvPLIZIZ = LIZIZ(this, awemeRawAdLIZIZ, "show_result");
        AtomicLong atomicLong = LJ;
        long jCurrentTimeMillis = 0;
        if (atomicLong.get() > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - atomicLong.get();
        }
        CardStruct cardStructLIZIZ = AnonymousClass1938.LIZIZ(aweme);
        C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(c1572920qvPLIZIZ);
        c1570200qr1LIZ.LJII = Integer.valueOf(result.LIZ);
        c1570200qr1LIZ.LJIIIIZZ = result.LIZIZ;
        c1570200qr1LIZ.LJIIIZ = result.LIZJ;
        c1570200qr1LIZ.LJIIJ = Long.valueOf(jCurrentTimeMillis);
        c1570200qr1LIZ.LJFF = Integer.valueOf(LIZLLL(awemeRawAdLIZIZ));
        c1570200qr1LIZ.LJIILIIL.LIZ(LIZJ(cardStructLIZIZ));
        c1570200qr1LIZ.LIZIZ();
        if (result.LIZ == 0) {
            Lazy lazy = ComponentTraceHelper.LIZ;
            ComponentTraceHelper.LJFF(aweme, AdFeedComponentEnum.AD_V1_CARD, 8, null);
        } else {
            Lazy lazy2 = ComponentTraceHelper.LIZ;
            ComponentTraceHelper.LJFF(aweme, AdFeedComponentEnum.AD_V1_CARD, 9, new ALambdaS928S0100000_44(result, 82));
        }
    }

    public final void LJFF(Aweme aweme, C215237195c result) {
        long jCurrentTimeMillis;
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(result, "result");
        LIZIZ = null;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - LIZLLL;
        if (LJIIIIZZ(aweme) && LIZLLL != 0) {
            LIZLLL = 0L;
            AtomicLong atomicLong = LJ;
            long j = atomicLong.get();
            if (j > 0) {
                jCurrentTimeMillis = System.currentTimeMillis() - j;
            } else {
                jCurrentTimeMillis = 0;
            }
            atomicLong.set(0L);
            if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
                return;
            }
            CardStruct cardStructLIZIZ = AnonymousClass1938.LIZIZ(aweme);
            C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(LIZIZ(this, awemeRawAdLIZIZ, "preload_result"));
            c1570200qr1LIZ.LJII = Integer.valueOf(result.LIZ);
            c1570200qr1LIZ.LJIIIIZZ = result.LIZIZ;
            c1570200qr1LIZ.LJIIIZ = result.LIZJ;
            c1570200qr1LIZ.LJIIJ = Long.valueOf(jCurrentTimeMillis2);
            c1570200qr1LIZ.LJFF = Integer.valueOf(LIZLLL(awemeRawAdLIZIZ));
            c1570200qr1LIZ.LJIILIIL.LIZ(LIZJ(cardStructLIZIZ));
            if (jCurrentTimeMillis > 0) {
                c1570200qr1LIZ.LJIIJJI = Long.valueOf(jCurrentTimeMillis);
            }
            c1570200qr1LIZ.LIZIZ();
            if (result.LIZ == 0) {
                Lazy lazy = ComponentTraceHelper.LIZ;
                ComponentTraceHelper.LJII(aweme, AdFeedComponentEnum.AD_V1_CARD, ComponentTraceHelper.CommonProcess.LOAD_SUCCESS, null);
            } else {
                Lazy lazy2 = ComponentTraceHelper.LIZ;
                ComponentTraceHelper.LJII(aweme, AdFeedComponentEnum.AD_V1_CARD, ComponentTraceHelper.CommonProcess.LOAD_FAILED, new ALambdaS928S0100000_44(result, 81));
            }
        }
    }

    public static C1572920qvP LIZIZ(AdCardTraceLogger adCardTraceLogger, AwemeRawAd awemeRawAd, String str) {
        String string;
        adCardTraceLogger.getClass();
        Long creativeId = awemeRawAd.getCreativeId();
        String string2 = null;
        if (creativeId != null) {
            string = creativeId.toString();
        } else {
            string = null;
        }
        String logExtra = awemeRawAd.getLogExtra();
        Long groupId = awemeRawAd.getGroupId();
        if (groupId != null) {
            string2 = groupId.toString();
        }
        return new C1572920qvP("draw_ad", str, string, logExtra, string2, null, "card_web", 32);
    }
}
