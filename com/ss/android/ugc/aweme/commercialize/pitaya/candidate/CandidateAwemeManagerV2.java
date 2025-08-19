package com.ss.android.ugc.aweme.commercialize.pitaya.candidate;

import X.C2028107qG;
import X.InterfaceC20022213Fp;
import android.text.TextUtils;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.commercialize.rank.AdPitayaReRankClientAbModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class CandidateAwemeManagerV2 implements InterfaceC20022213Fp {
    public static final CandidateAwemeManagerV2 LIZ = new CandidateAwemeManagerV2();
    public static final SimpleDateFormat LIZIZ = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final CandidateAwemeManagerV2$candidatePool$1 LJI;

    public static boolean LIZJ() {
        return ((Boolean) LJFF.getValue()).booleanValue();
    }

    public final boolean LIZLLL() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(195));
        LIZJ = lazy;
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(198));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(197));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(196));
        LJI = new CandidateAwemeManagerV2$candidatePool$1(((AdPitayaReRankClientAbModel) lazy.getValue()).LJJI());
    }

    public final List<Aweme> LIZIZ() {
        if (!LIZLLL()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Collection<C2028107qG> collectionValues = LJI.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            C2028107qG c2028107qG = (C2028107qG) obj;
            if (StringExtKt.isNotNullOrEmpty(c2028107qG.LIZ.getAid()) && jCurrentTimeMillis - c2028107qG.LIZIZ <= ((Number) LJ.getValue()).intValue() * 1000) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C2028107qG) it.next()).LIZ);
        }
        return arrayList2;
    }

    @Override // X.InterfaceC20022213Fp
    public final void LIZ(List<? extends Aweme> list) {
        LJI(CandidateResourceFrom.PROACTIVE_REQUEST.getSRC(), list);
    }

    public static void LJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZIZ.format(new Date(System.currentTimeMillis())));
        sb.append(" - ");
        sb.append(str);
        Log.d("CandidateAwemeManagerV2", StringBuilderCache.release(sb));
    }

    public final void LJI(String str, List list) {
        if (LIZLLL() && list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                String aid = aweme.getAid();
                if (aid != null) {
                    if (!TextUtils.isEmpty(aid)) {
                        aweme.setCandidateSrc(str);
                        LJI.put(aid, new C2028107qG(aweme, System.currentTimeMillis()));
                    } else {
                        EnsureManager.ensureNotReachHere("aid is empty");
                    }
                } else {
                    EnsureManager.ensureNotReachHere("aid is null");
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b7 A[PHI: r3
      0x00b7: PHI (r3v3 int) = (r3v2 int), (r3v2 int), (r3v4 int) binds: [B:23:0x0089, B:25:0x008d, B:27:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C13F4 LJFF(com.google.gson.JsonArray r32, com.google.gson.JsonObject r33, java.util.Map<java.lang.String, ? extends com.ss.android.ugc.aweme.feed.model.Aweme> r34) {
        /*
            Method dump skipped, instructions count: 714
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.pitaya.candidate.CandidateAwemeManagerV2.LJFF(com.google.gson.JsonArray, com.google.gson.JsonObject, java.util.Map):X.13F4");
    }
}
