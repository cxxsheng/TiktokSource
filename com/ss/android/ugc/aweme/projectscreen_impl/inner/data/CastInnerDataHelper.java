package com.ss.android.ugc.aweme.projectscreen_impl.inner.data;

import X.C1220830hlW;
import X.C2264801Ddz;
import X.C2264891De8;
import X.InterfaceC1659530tB6;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastInnerEnableExperiment;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class CastInnerDataHelper {
    public static InterfaceC1659530tB6 LIZIZ;
    public static int LJ;
    public static int LJFF;
    public static C1220830hlW LJI;
    public static String LJII;
    public static final int LJIIJJI;
    public static final CastInnerDataHelper LIZ = new CastInnerDataHelper();
    public static final List<Aweme> LIZJ = new ArrayList();
    public static final List<Aweme> LIZLLL = new ArrayList();
    public static int LJIIIIZZ = 109;
    public static HashMap<String, String> LJIIIZ = new HashMap<>();
    public static String LJIIJ = "close_normal";

    public static boolean LIZIZ() {
        String str = LJIIIZ.get("has_more");
        if ((str == null || !Boolean.parseBoolean(str)) && (TextUtils.equals(LJII, "others_homepage") || TextUtils.equals(LJII, "personal_homepage"))) {
            return true;
        }
        return false;
    }

    static {
        Lazy lazy = CastInnerEnableExperiment.LIZ;
        int iOptInt = 20;
        try {
            iOptInt = new JSONObject((String) CastInnerEnableExperiment.LIZ.getValue()).optInt("cast_inner_feed_cache_strategy", 20);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro11.ex.CastInnerEnableExperiment", "castInnerFeedCacheStrategy", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LJIIJJI = iOptInt;
    }

    public static boolean LJ(Aweme aweme) {
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        Integer numValueOf;
        Integer numValueOf2;
        AlbumInfoStruct albumInfoStruct;
        if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && (numValueOf = Integer.valueOf(episodeInfoStructNew.rank)) != null) {
            LVideoBriefStruct lVideoBriefStruct2 = aweme.lvideoBrief;
            if (lVideoBriefStruct2 != null && (albumInfoStruct = lVideoBriefStruct2.albumInfo) != null) {
                numValueOf2 = Integer.valueOf(albumInfoStruct.episodeUpdateAt);
            } else {
                numValueOf2 = null;
            }
            if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                C2264801Ddz.LJIIIZ.setValue(Boolean.FALSE);
                ((ArrayList) LIZLLL).clear();
                ICastInnerService.LIZ.getInstance().LJ(aweme, null, false);
                return true;
            }
        }
        return false;
    }

    public final Object LIZJ(Continuation continuation) {
        String strLIZ;
        if (LIZIZ()) {
            return Unit.INSTANCE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMoreCastInnerAwemeList：path=");
        C1220830hlW c1220830hlW = LJI;
        if (c1220830hlW != null) {
            strLIZ = c1220830hlW.LIZ();
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        sb.append("  ,pullType=");
        sb.append(2);
        StringBuilderCache.release(sb);
        if (Intrinsics.areEqual(C2264801Ddz.LJIIIZ.getValue(), Boxing.boxBoolean(true))) {
            C2264891De8.LIZ(2, (Aweme) CollectionsKt___CollectionsKt.lastOrNull((List) LIZLLL));
            return Unit.INSTANCE;
        }
        Object objLIZLLL = LIZLLL(2, continuation);
        if (objLIZLLL == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZLLL;
        }
        return Unit.INSTANCE;
    }

    public static void LIZ(int i, Aweme curAweme) {
        Intrinsics.checkNotNullParameter(curAweme, "curAweme");
        if (i >= 0) {
            ArrayList arrayList = (ArrayList) LIZJ;
            if (i <= arrayList.size() - 1) {
                arrayList.subList(0, i).clear();
                arrayList.set(0, curAweme);
                if (Intrinsics.areEqual(C2264801Ddz.LIZIZ.getValue(), Boolean.TRUE)) {
                    C2264801Ddz.LJI.setValue(new Pair<>(0, Integer.valueOf(i)));
                }
                ArrayList arrayList2 = (ArrayList) CastInnerPlayInfoHelper.LIZ;
                if (i <= arrayList2.size() - 1) {
                    arrayList2.subList(0, i).clear();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(int r11, kotlin.coroutines.Continuation<? super java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme>> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper$loadMoreCastInnerFeedAwemeList$1
            if (r0 == 0) goto L9b
            r7 = r12
            com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper$loadMoreCastInnerFeedAwemeList$1 r7 = (com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper$loadMoreCastInnerFeedAwemeList$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L9b
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r9 = r7.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r6 = 1
            r5 = 0
            if (r0 == 0) goto L52
            if (r0 != r6) goto La2
            long r2 = r7.J$0
            kotlin.ResultKt.throwOnFailure(r9)
        L25:
            X.1DeA r9 = (X.C2264911DeA) r9
            java.lang.String r6 = r9.LIZ
            java.lang.String r4 = r9.LJI
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r2
            java.lang.Long r2 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)
            java.lang.Integer r1 = r9.LJII
            java.lang.String r0 = r9.LJIIIIZZ
            X.C2264761Ddv.LJ(r1, r6, r4, r0, r2)
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r9.LIZIZ
            if (r0 == 0) goto Laa
            java.util.List r1 = kotlin.collections.CollectionsKt.toMutableList(r0)
            if (r1 == 0) goto Laa
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper.LIZJ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.addAll(r1)
            int r0 = com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper.LJIIIIZZ
            com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerPlayInfoHelper.LIZ(r0)
            return r1
        L52:
            kotlin.ResultKt.throwOnFailure(r9)
            boolean r0 = LIZIZ()
            if (r0 == 0) goto L5c
            return r5
        L5c:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "loadMoreFeedCastInnerAwemeList：path="
            r1.append(r0)
            X.0hlW r0 = com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper.LJI
            if (r0 == 0) goto L99
            java.lang.String r0 = r0.LIZ()
        L6d:
            r1.append(r0)
            java.lang.String r0 = " ,pullType="
            r1.append(r0)
            r1.append(r11)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.0hlW r4 = com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper.LJI
            if (r4 == 0) goto Laa
            long r2 = java.lang.System.currentTimeMillis()
            java.lang.String r1 = r4.LIZ()
            java.lang.String r0 = "start"
            X.C2264761Ddv.LJ(r5, r1, r0, r5, r5)
            java.util.HashMap<java.lang.String, java.lang.String> r0 = com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper.LJIIIZ
            r7.J$0 = r2
            r7.label = r6
            java.lang.Object r9 = r4.LIZJ(r0, r11, r7)
            if (r9 != r8) goto L25
            return r8
        L99:
            r0 = r5
            goto L6d
        L9b:
            com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper$loadMoreCastInnerFeedAwemeList$1 r7 = new com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper$loadMoreCastInnerFeedAwemeList$1
            r7.<init>(r10, r12)
            goto L12
        La2:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Laa:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper.LIZLLL(int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
