package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.grassparams.douyingrassparams;

import X.C1026570ciC;
import X.C1026610ciG;
import X.C1026620ciH;
import X.C1026630ciI;
import X.C1026650ciK;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum.GrassLevel;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum.GrassType;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum.GrassTypeForKind;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ConvertGrassCenter {
    public static final /* synthetic */ int LIZIZ = 0;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(246));

    public static String LIZIZ(String str, C1026570ciC c1026570ciC) {
        Integer numLJIIIIZZ;
        Map<String, C1026630ciI> mapLJI;
        C1026630ciI c1026630ciI;
        if (c1026570ciC != null && (mapLJI = c1026570ciC.LJI()) != null && (c1026630ciI = mapLJI.get(str)) != null) {
            numLJIIIIZZ = c1026630ciI.LJIIIIZZ();
        } else {
            numLJIIIIZZ = null;
        }
        GrassType grassType = GrassType.PLAYED_TIME;
        if (Intrinsics.areEqual(str, grassType.getGrassName()) && numLJIIIIZZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(grassType.getGrassName());
            sb.append('_');
            sb.append(numLJIIIIZZ);
            sb.append('s');
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006a A[PHI: r2
      0x006a: PHI (r2v59 java.lang.Integer) = (r2v13 java.lang.Integer), (r2v60 java.lang.Integer) binds: [B:113:0x022a, B:25:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(final X.C1026570ciC r24, final com.ss.android.ugc.aweme.feed.model.Aweme r25, final com.ss.android.ugc.aweme.feed.param.FeedParam r26, final kotlin.jvm.functions.Function1<? super X.C1026620ciH, kotlin.Unit> r27, final java.lang.String r28, com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.PitayaGrassInfo r29, int r30) {
        /*
            Method dump skipped, instructions count: 585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.grassparams.douyingrassparams.ConvertGrassCenter.LIZJ(X.0ciC, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.param.FeedParam, kotlin.jvm.functions.Function1, java.lang.String, com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.PitayaGrassInfo, int):void");
    }

    public static C1026620ciH LIZ(ConvertGrassCenter convertGrassCenter, C1026570ciC c1026570ciC, Aweme aweme, FeedParam feedParam, C1026630ciI c1026630ciI, C1026610ciG c1026610ciG, C1026650ciK c1026650ciK, boolean z, String str, int i) {
        String eventType;
        GrassLevel grassLevel;
        String eventType2;
        GrassLevel grassLevel2;
        String eventType3;
        GrassLevel grassLevel3;
        C1026650ciK c1026650ciK2 = c1026650ciK;
        C1026610ciG c1026610ciG2 = c1026610ciG;
        String eventType4 = null;
        if ((i & 16) != 0) {
            c1026610ciG2 = null;
        }
        if ((i & 32) != 0) {
            c1026650ciK2 = null;
        }
        boolean z2 = false;
        if ((i & 64) != 0) {
            z = false;
        }
        convertGrassCenter.getClass();
        if (c1026650ciK2 != null) {
            if (feedParam != null) {
                eventType4 = feedParam.getEventType();
                eventType3 = feedParam.getEventType();
            } else {
                eventType3 = null;
            }
            Integer numLIZJ = c1026630ciI.LIZJ();
            if (numLIZJ != null && numLIZJ.intValue() == 1) {
                grassLevel3 = GrassLevel.GRASS_STRONG;
            } else {
                grassLevel3 = GrassLevel.GRASS_NORMAL;
            }
            String level = grassLevel3.getLevel();
            String strLIZIZ = LIZIZ(str, c1026570ciC);
            boolean zAreEqual = Intrinsics.areEqual(c1026650ciK2.LJ(), Boolean.TRUE);
            return new C1026620ciH(aweme, aweme, c1026570ciC, c1026570ciC, eventType4, eventType3, c1026630ciI, null, c1026650ciK2, strLIZIZ, Boolean.valueOf(zAreEqual), level, null, c1026650ciK2.LIZLLL(), Long.valueOf(System.currentTimeMillis()), GrassTypeForKind.REQ_ACTION.getKind(), 4224);
        }
        if (c1026610ciG2 != null) {
            if (feedParam != null) {
                eventType2 = feedParam.getEventType();
                eventType4 = feedParam.getEventType();
            } else {
                eventType2 = null;
            }
            Integer numLIZJ2 = c1026630ciI.LIZJ();
            if (numLIZJ2 != null && numLIZJ2.intValue() == 1) {
                grassLevel2 = GrassLevel.GRASS_STRONG;
            } else {
                grassLevel2 = GrassLevel.GRASS_NORMAL;
            }
            String level2 = grassLevel2.getLevel();
            String strLIZIZ2 = LIZIZ(str, c1026570ciC);
            if (c1026570ciC != null && Intrinsics.areEqual(c1026570ciC.LJJIFFI(), Boolean.TRUE) && Intrinsics.areEqual(c1026610ciG2.LJ(), Boolean.TRUE) && z) {
                z2 = true;
            }
            return new C1026620ciH(aweme, aweme, c1026570ciC, c1026570ciC, eventType2, eventType4, c1026630ciI, c1026610ciG2, null, strLIZIZ2, Boolean.valueOf(z2), level2, c1026610ciG2.LIZLLL(), c1026610ciG2.LIZ(), Long.valueOf(System.currentTimeMillis()), GrassTypeForKind.IMPLICIT_ACTION.getKind(), 256);
        }
        if (feedParam != null) {
            eventType = feedParam.getEventType();
            eventType4 = feedParam.getEventType();
        } else {
            eventType = null;
        }
        Integer numLIZJ3 = c1026630ciI.LIZJ();
        if (numLIZJ3 != null && numLIZJ3.intValue() == 1) {
            grassLevel = GrassLevel.GRASS_STRONG;
        } else {
            grassLevel = GrassLevel.GRASS_NORMAL;
        }
        String level3 = grassLevel.getLevel();
        String strLIZIZ3 = LIZIZ(str, c1026570ciC);
        if (c1026570ciC != null && Intrinsics.areEqual(c1026570ciC.LJJIFFI(), Boolean.TRUE) && Intrinsics.areEqual(c1026630ciI.LJIIJJI(), Boolean.TRUE) && z) {
            z2 = true;
        }
        return new C1026620ciH(aweme, aweme, c1026570ciC, c1026570ciC, eventType, eventType4, c1026630ciI, null, null, strLIZIZ3, Boolean.valueOf(z2), level3, c1026630ciI.LJIIIZ(), c1026630ciI.LIZLLL(), Long.valueOf(System.currentTimeMillis()), GrassTypeForKind.INTEREST_ACTION.getKind(), 384);
    }
}
