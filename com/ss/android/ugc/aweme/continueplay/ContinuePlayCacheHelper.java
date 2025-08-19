package com.ss.android.ugc.aweme.continueplay;

import X.C0KKE;
import X.C1693320u3b;
import X.C1693350u3e;
import X.C526070KdO;
import X.C526080KdP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.service.MLVideoChannelImpl;
import com.ss.ugc.aweme.PlayProgressStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes5.dex */
public final class ContinuePlayCacheHelper {
    public static volatile boolean LIZLLL;
    public static Pair<String, Long> LJFF;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(104));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(105));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(102));
    public static final AtomicBoolean LJ = new AtomicBoolean(false);
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(103));

    public static C526080KdP LIZJ() {
        return (C526080KdP) LJI.getValue();
    }

    public static void LJ() {
        if (LIZLLL) {
            return;
        }
        LIZLLL = true;
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) LIZ.getValue(), null, null, new ContinuePlayCacheHelper$init$1(null), 3, null);
    }

    public static PlayProgressStruct LIZLLL(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (!LJFF(aid)) {
            return null;
        }
        LJ();
        if (!LJ.get()) {
            LJII(aid);
        }
        C526070KdO c526070KdO = LIZJ().get(LJI(aid));
        if (c526070KdO == null) {
            return null;
        }
        PlayProgressStruct playProgressStruct = new PlayProgressStruct();
        playProgressStruct.playProgress = c526070KdO.LIZ;
        playProgressStruct.lastModifiedTime = c526070KdO.LIZIZ;
        return playProgressStruct;
    }

    public static boolean LJFF(String str) {
        Lazy lazy = ContinuePlayLocalCacheExp.LIZIZ;
        if (((C0KKE) lazy.getValue()).LIZ() != 1 && !ContinuePlayDiskCacheExp.LIZ() && (((C0KKE) lazy.getValue()).LIZ() != 2 || !MLVideoChannelImpl.LJJIL().LJJ(str))) {
            return false;
        }
        return true;
    }

    public static String LJI(String str) {
        if (ContinuePlayDiskCacheExp.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((String) LIZIZ.getValue());
            sb.append(',');
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public static void LJII(String str) {
        String strLJI = LJI(str);
        String string = ((Keva) LIZJ.getValue()).getString(strLJI, "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C526070KdO c526070KdOLJIIIIZZ = LJIIIIZZ(string);
        if (c526070KdOLJIIIIZZ != null) {
            LIZJ().put(strLJI, c526070KdOLJIIIIZZ);
        }
    }

    public static boolean LIZ(String str) {
        int iLIZIZ;
        Pair<String, Long> pair = LJFF;
        if (pair != null) {
            C0KKE c0kke = ContinuePlayLocalCacheExp.LIZ;
            if (ContinuePlayDiskCacheExp.LIZ()) {
                iLIZIZ = ContinuePlayDiskCacheExp.LIZIZ().LIZIZ() * 1000;
            } else {
                iLIZIZ = ((C0KKE) ContinuePlayLocalCacheExp.LIZIZ.getValue()).LIZIZ();
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - pair.getSecond().longValue();
            if (Intrinsics.areEqual(pair.getFirst(), str) && jCurrentTimeMillis < iLIZIZ) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void LIZIZ(Aweme aweme) {
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        if (LJFF(aid)) {
            LJ();
            String aid2 = aweme.getAid();
            if (aid2 != null) {
                if (!LJ.get()) {
                    LJII(aid2);
                }
                C526070KdO c526070KdO = LIZJ().get(LJI(aid2));
                if (c526070KdO != null) {
                    PlayProgressStruct playProgressStruct = aweme.playProgress;
                    if (playProgressStruct == null) {
                        playProgressStruct = new PlayProgressStruct();
                    }
                    aweme.playProgress = playProgressStruct;
                    long j = playProgressStruct.lastModifiedTime;
                    long j2 = c526070KdO.LIZIZ;
                    if (j >= j2) {
                        c526070KdO.LIZIZ = j;
                        c526070KdO.LIZ = playProgressStruct.playProgress;
                        return;
                    }
                    long j3 = playProgressStruct.playProgress;
                    long j4 = c526070KdO.LIZ;
                    if (j3 == j4) {
                        return;
                    }
                    playProgressStruct.playProgress = j4;
                    playProgressStruct.lastModifiedTime = j2;
                    aweme.progressFrom = 2;
                }
            }
        }
    }

    public static C526070KdO LJIIIIZZ(String str) {
        Object objCreateFailure;
        Object obj = null;
        try {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull((String) listSplit$default.get(0));
            Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull((String) listSplit$default.get(1));
            if (longOrNull == null || longOrNull2 == null) {
                objCreateFailure = null;
            } else {
                objCreateFailure = new C526070KdO(longOrNull.longValue(), longOrNull2.longValue());
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.con77.con78", "pafstr", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (C526070KdO) obj;
    }

    public static void LJIIJ(String str, C526070KdO c526070KdO) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c526070KdO.LIZ);
        sb.append(',');
        sb.append(c526070KdO.LIZIZ);
        ((Keva) LIZJ.getValue()).storeString(str, StringBuilderCache.release(sb));
    }

    public static void LJIIIZ(long j, Aweme aweme, boolean z) {
        String aid;
        String aid2;
        String first;
        String strLJI;
        C526070KdO c526070KdO;
        long jIntValue;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        if (!LJFF(aid)) {
            return;
        }
        LJ();
        if (aweme != null && (aid2 = aweme.getAid()) != null) {
            String strLJI2 = LJI(aid2);
            C526070KdO c526070KdO2 = LIZJ().get(strLJI2);
            if (!z && c526070KdO2 == null && ContinuePlayDiskCacheExp.LIZ()) {
                C1693350u3e c1693350u3eLIZJ = C1693320u3b.LIZ.LIZJ();
                Integer num = aweme.duration;
                if (num != null) {
                    jIntValue = num.intValue();
                } else {
                    jIntValue = 0;
                }
                if (jIntValue < c1693350u3eLIZJ.LIZIZ || j < c1693350u3eLIZJ.LIZJ) {
                    return;
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            if (c526070KdO2 == null) {
                c526070KdO2 = new C526070KdO(j, jCurrentTimeMillis);
            }
            if (c526070KdO2.LIZ != j) {
                c526070KdO2.LIZ = j;
                c526070KdO2.LIZIZ = jCurrentTimeMillis;
            }
            LIZJ().put(strLJI2, c526070KdO2);
            if (!LIZ(aid2)) {
                return;
            }
            Pair<String, Long> pair = LJFF;
            if (pair != null && (first = pair.getFirst()) != null && !Intrinsics.areEqual(first, aid2) && (c526070KdO = LIZJ().get((strLJI = LJI(first)))) != null) {
                LJIIJ(strLJI, c526070KdO);
            }
            if (LIZ(aid2)) {
                LJIIJ(strLJI2, c526070KdO2);
                LJFF = TuplesKt.to(aid2, Long.valueOf(System.currentTimeMillis()));
            }
        }
    }
}
