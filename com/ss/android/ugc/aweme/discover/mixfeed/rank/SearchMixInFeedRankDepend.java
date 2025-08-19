package com.ss.android.ugc.aweme.discover.mixfeed.rank;

import X.C0LN6;
import X.C877420YNl;
import X.C890590Ypy;
import X.InterfaceC890540Ypt;
import X.InterfaceC890620Yq1;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.detail.DetailFeedCommerceService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.rank.api.IRankDepend;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchMixInFeedRankDepend implements IRankDepend<C890590Ypy, double[]> {
    public static final SearchMixInFeedRankDepend a = new SearchMixInFeedRankDepend();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(261));

    @Override // com.ss.android.ugc.aweme.rank.api.IRankDepend
    public final int LLLLLLIL() {
        return IRankDepend.DefaultImpls.getMultiColumnExp(this);
    }

    @Override // com.ss.android.ugc.aweme.rank.api.IRankDepend
    public final double[] LJJIJ() {
        DetailFeedCommerceService.LIZIZ().LIZ();
        return C0LN6.LIZ.LJJIJ();
    }

    @Override // com.ss.android.ugc.aweme.rank.api.IRankDepend
    public final List<C890590Ypy> LJLLLL(int i) throws JSONException {
        Object next;
        String str;
        Iterator<String> itKeys;
        Iterator<String> itKeys2;
        List<C890590Ypy> listLJLLLL = SearchMixOutFeedRankDepend.a.LJLLLL(UserPublishActiveness.INVALID_VALUE);
        if (listLJLLLL == null) {
            listLJLLLL = CollectionsKt__CollectionsKt.emptyList();
        }
        List<Aweme> items = ((InterfaceC890620Yq1) b.getValue()).getItems();
        ArrayList arrayList = null;
        if (items != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
            for (Aweme aweme : items) {
                if (aweme == null) {
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                Iterator<T> it = listLJLLLL.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((C890590Ypy) next).LIZIZ.hashCode() == aweme.hashCode()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C890590Ypy c890590Ypy = (C890590Ypy) next;
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                if (c890590Ypy != null) {
                    JSONObject jSONObject3 = c890590Ypy.LIZLLL;
                    if (jSONObject3 != null && (itKeys2 = jSONObject3.keys()) != null) {
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            jSONObject.put(next2, c890590Ypy.LIZLLL.get(next2));
                        }
                    }
                    JSONObject jSONObject4 = c890590Ypy.LJ;
                    if (jSONObject4 != null && (itKeys = jSONObject4.keys()) != null) {
                        while (itKeys.hasNext()) {
                            String next3 = itKeys.next();
                            jSONObject2.put(next3, c890590Ypy.LJ.get(next3));
                        }
                    }
                }
                jSONObject.put("aweme_id", String.valueOf(aweme.hashCode()));
                jSONObject.put("is_single_range", C877420YNl.LIZ(aweme).isSingleRange());
                int iHashCode = aweme.hashCode();
                if (c890590Ypy == null || (str = c890590Ypy.LIZIZ) == null) {
                    str = "0";
                }
                arrayList2.add(new C890590Ypy(iHashCode, str, 3, jSONObject, jSONObject2, aweme.getDesc(), 32));
            }
            arrayList = arrayList2;
        }
        DetailFeedCommerceService.LIZIZ().LIZ();
        double[] dArrLJJIJ = C0LN6.LIZ.LJJIJ();
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                Object next4 = it2.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C890590Ypy c890590Ypy2 = (C890590Ypy) next4;
                if (i2 < dArrLJJIJ.length) {
                    double d = dArrLJJIJ[i2];
                    if (!c890590Ypy2.LJ.has("show_time") || JSONObjectProtectorUtils.getDouble(c890590Ypy2.LJ, "show_time") == 0.0d) {
                        c890590Ypy2.LJ.put("show_time", Math.abs(d));
                    }
                    if (JSONObjectProtectorUtils.getDouble(c890590Ypy2.LJ, "show_time") == 0.0d) {
                        c890590Ypy2.LIZJ = 3;
                    } else {
                        c890590Ypy2.LIZJ = 1;
                    }
                }
                i2 = i3;
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.rank.api.IRankDepend
    public final void LLLIIIL(final List<? extends C890590Ypy> items, final InterfaceC890540Ypt<C890590Ypy> callback) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0Ypw
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:38:0x00ad  */
            /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r18 = this;
                    com.ss.android.ugc.aweme.discover.mixfeed.rank.SearchMixInFeedRankDepend r0 = com.ss.android.ugc.aweme.discover.mixfeed.rank.SearchMixInFeedRankDepend.a
                    r3 = r18
                    java.util.List<X.0Ypy> r6 = r1
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.discover.mixfeed.rank.SearchMixInFeedRankDepend.b
                    java.lang.Object r0 = r0.getValue()
                    X.0Yq1 r0 = (X.InterfaceC890620Yq1) r0
                    java.util.List r1 = r0.getItems()
                    r11 = 0
                    r5 = 10
                    if (r1 == 0) goto L44
                    java.util.ArrayList r4 = new java.util.ArrayList
                    int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r5)
                    r4.<init>(r0)
                    java.util.Iterator r2 = r1.iterator()
                L24:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L46
                    java.lang.Object r1 = r2.next()
                    com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
                    if (r1 == 0) goto L42
                    int r0 = r1.hashCode()
                L36:
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
                    r4.add(r0)
                    goto L24
                L42:
                    r0 = 0
                    goto L36
                L44:
                    r7 = r11
                    goto L4a
                L46:
                    java.util.Map r7 = kotlin.collections.MapsKt.toMap(r4)
                L4a:
                    java.util.ArrayList r2 = new java.util.ArrayList
                    r2.<init>()
                    java.util.Iterator r10 = r6.iterator()
                    r1 = 0
                L54:
                    boolean r0 = r10.hasNext()
                    r6 = 1
                    if (r0 == 0) goto La5
                    java.lang.Object r9 = r10.next()
                    int r8 = r1 + 1
                    if (r1 >= 0) goto L66
                    kotlin.collections.CollectionsKt.throwIndexOverflow()
                L66:
                    X.0Ypy r9 = (X.C890590Ypy) r9
                    if (r7 == 0) goto L76
                    int r0 = r9.LIZ
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    java.lang.Object r4 = r7.get(r0)
                    if (r4 != 0) goto La0
                L76:
                    int r0 = r9.LIZ
                    com.ss.android.ugc.aweme.discover.mixfeed.rank.SearchAsyncAdCacheManager$cacheAdInfo$1 r1 = com.ss.android.ugc.aweme.discover.mixfeed.rank.SearchAsyncAdCacheManager.LIZ
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    java.lang.Object r0 = r1.get(r0)
                    X.0Ypv r0 = (X.C890560Ypv) r0
                    if (r0 == 0) goto La3
                    com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed r0 = r0.LIZLLL
                    if (r0 == 0) goto La3
                    com.ss.android.ugc.aweme.feed.model.Aweme r4 = r0.getAweme()
                    if (r4 == 0) goto La3
                    int r0 = r9.LIZ
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    java.lang.Object r0 = r1.get(r0)
                    X.0Ypv r0 = (X.C890560Ypv) r0
                    if (r0 == 0) goto La0
                    r0.LIZ = r6
                La0:
                    r2.add(r4)
                La3:
                    r1 = r8
                    goto L54
                La5:
                    if (r7 == 0) goto Lad
                    boolean r0 = r7.isEmpty()
                    if (r0 == 0) goto Lb1
                Lad:
                    java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
                Lb1:
                    java.util.ArrayList r9 = new java.util.ArrayList
                    int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r2, r5)
                    r9.<init>(r0)
                    java.util.Iterator r1 = r2.iterator()
                Lbe:
                    boolean r0 = r1.hasNext()
                    if (r0 == 0) goto Ld6
                    java.lang.Object r0 = r1.next()
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
                    int r0 = r0.getSearchPosition()
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    r9.add(r0)
                    goto Lbe
                Ld6:
                    java.lang.String r10 = ","
                    r13 = 0
                    r16 = 62
                    r12 = r11
                    r14 = r11
                    r15 = r11
                    r17 = r11
                    kotlin.collections.CollectionsKt.joinToString$default(r9, r10, r11, r12, r13, r14, r15, r16, r17)
                    com.ss.android.ugc.aweme.discover.mixfeed.rank.SearchMixInFeedRankDepend r0 = com.ss.android.ugc.aweme.discover.mixfeed.rank.SearchMixInFeedRankDepend.a
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.discover.mixfeed.rank.SearchMixInFeedRankDepend.b
                    java.lang.Object r0 = r0.getValue()
                    X.0Yq1 r0 = (X.InterfaceC890620Yq1) r0
                    r0.LIZ(r2)
                    X.0Ypt<X.0Ypy> r1 = r2
                    java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
                    r1.onSuccess(r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC890570Ypw.run():void");
            }
        });
    }
}
