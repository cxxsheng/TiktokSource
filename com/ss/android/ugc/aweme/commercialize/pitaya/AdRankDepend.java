package com.ss.android.ugc.aweme.commercialize.pitaya;

import X.C0X6O;
import X.C13F5;
import X.C13S7;
import X.C938320aPr;
import X.InterfaceC1234380i7N;
import X.InterfaceC1659530tB6;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commercialize.rank.AdPitayaReRankClientAb;
import com.ss.android.ugc.aweme.commercialize.rank.AdPitayaRerankAbLite;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class AdRankDepend implements C13F5 {
    public final InterfaceC1659530tB6 LIZ;
    public final IFeedDataContext LIZIZ;

    @Override // X.C13F5
    public final Boolean isScrollDragging() {
        return Boolean.FALSE;
    }

    @Override // X.C13F5
    public final List<Aweme> LIZ() {
        return this.LIZIZ.v3();
    }

    @Override // X.C13F5
    public final int LIZJ() {
        return this.LIZIZ.LIZLLL();
    }

    @Override // X.C13F5
    public final Integer getCurIndex() {
        return Integer.valueOf(this.LIZIZ.getCurrentPosition());
    }

    @Override // X.C13F5
    public final Integer getItemCount() {
        return Integer.valueOf(this.LIZIZ.getItemCount());
    }

    @Override // X.C13F5
    public final Aweme LIZIZ(int i) {
        return this.LIZIZ.LIZIZ(i);
    }

    public AdRankDepend(InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.LIZ = feedContext;
        this.LIZIZ = feedContext.feedDataContext();
    }

    @Override // X.C13F5
    public final boolean LIZLLL(int i, List<Aweme> awemeList) {
        boolean z;
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        int i2 = 0;
        if (this.LIZIZ.LJ(i, "ad_rank", awemeList) != null) {
            z = true;
        } else {
            z = false;
        }
        for (Object obj : awemeList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ((Aweme) obj).awemePosition = i2 + i;
            i2 = i3;
        }
        return z;
    }

    @Override // X.C13F5
    public final boolean LJ(int i, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (this.LIZIZ.LJIILL("ad_rank", aweme, i) != null) {
            aweme.awemePosition = i;
            if (AdPitayaReRankClientAb.LIZ().LIZ().LJFF()) {
                C13S7.LJIIJ(AdPitayaReRankClientAb.LIZ().LIZ().LIZ(), aweme);
            }
            return true;
        }
        return false;
    }

    @Override // X.C13F5
    public final void LJFF(String eventName, List<? extends Aweme> newItemList, int i, int i2, InterfaceC1234380i7N interfaceC1234380i7N) {
        String name;
        Iterable iterableTakeLast;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(newItemList, "newItemList");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) newItemList);
        if (newItemList.size() - ((i2 - i) + 1) > 0) {
            interfaceC1234380i7N.LIZ(null, "changeCount > 0, 增加item请使用insert接口");
            EnsureManager.ensureNotReachHere("changeCount > 0, 增加item请使用insert接口");
            int iLIZIZ = AdPitayaRerankAbLite.LIZ().LIZIZ();
            try {
                iterableTakeLast = new ArrayList(CollectionsKt___CollectionsKt.takeLast(this.LIZIZ.v3(), iLIZIZ));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.pit.adr5", "repite", "java/lang/Exception", ProfileManager.VERSION);
                iterableTakeLast = CollectionsKt___CollectionsKt.takeLast(new ArrayList(this.LIZIZ.v3()), iLIZIZ);
            }
            AdALogHelper.LIZJ("AdRankDepend", "b: " + i + " e: " + i2 + " o: " + CollectionsKt___CollectionsKt.joinToString$default(iterableTakeLast, null, null, null, 0, null, (AdRankDepend$replaceItems$1) new Function1<Aweme, CharSequence>() { // from class: com.ss.android.ugc.aweme.commercialize.pitaya.AdRankDepend$replaceItems$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ CharSequence invoke(Aweme aweme) {
                    Aweme it = aweme;
                    Intrinsics.checkNotNullParameter(it, "it");
                    String aid = it.getAid();
                    if (aid == null) {
                        return "null";
                    }
                    return aid;
                }
            }, 31, null) + " \n n: " + CollectionsKt___CollectionsKt.joinToString$default(newItemList, null, null, null, 0, null, (AdRankDepend$replaceItems$2) new Function1<Aweme, CharSequence>() { // from class: com.ss.android.ugc.aweme.commercialize.pitaya.AdRankDepend$replaceItems$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ CharSequence invoke(Aweme aweme) {
                    Aweme it = aweme;
                    Intrinsics.checkNotNullParameter(it, "it");
                    String aid = it.getAid();
                    if (aid == null) {
                        return "null";
                    }
                    return aid;
                }
            }, 31, null));
            return;
        }
        ReplaceResult replaceResultLJIIIZ = this.LIZIZ.LJIIIZ(i, i2, "ad_rank", mutableList);
        if (replaceResultLJIIIZ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ReplaceResult is null ");
            Fragment fragmentP = this.LIZ.getFragmentP();
            if (fragmentP != null) {
                name = fragmentP.getClass().getName();
            } else {
                name = null;
            }
            sb.append(name);
            interfaceC1234380i7N.LIZ(null, StringBuilderCache.release(sb));
            return;
        }
        if (replaceResultLJIIIZ.LIZ == 0) {
            List<Aweme> list = replaceResultLJIIIZ.LIZLLL;
            int currentPosition = this.LIZIZ.getCurrentPosition() + 1;
            ArrayList arrayList = new ArrayList();
            List listLIZ = C0X6O.LIZ(list.subList(currentPosition, list.size()), arrayList);
            int i3 = 0;
            if (arrayList.size() != 0 && listLIZ != null) {
                ReplaceResult replaceResultLJIIIZ2 = this.LIZIZ.LJIIIZ(currentPosition, list.size() - 1, "ad_rank", listLIZ);
                if (replaceResultLJIIIZ2 != null && replaceResultLJIIIZ2.LIZ == 0) {
                    C0X6O.LIZIZ(eventName, arrayList);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C938320aPr.LIZIZ.LIZJ(42, (Aweme) it.next());
                    }
                    List<Aweme> list2 = replaceResultLJIIIZ2.LIZLLL;
                    Intrinsics.checkNotNullExpressionValue(list2, "getItems(...)");
                    for (Object obj : list2) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        ((Aweme) obj).awemePosition = i3 + i;
                        i3 = i4;
                    }
                    List<Aweme> list3 = replaceResultLJIIIZ2.LIZLLL;
                    Intrinsics.checkNotNullExpressionValue(list3, "getItems(...)");
                    interfaceC1234380i7N.onSuccess(list3);
                    return;
                }
                interfaceC1234380i7N.LIZ(replaceResultLJIIIZ.LIZJ, replaceResultLJIIIZ.LIZIZ);
                return;
            }
            for (Object obj2 : newItemList) {
                int i5 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ((Aweme) obj2).awemePosition = i3 + i;
                i3 = i5;
            }
            Intrinsics.checkNotNull(list);
            interfaceC1234380i7N.onSuccess(list);
            return;
        }
        interfaceC1234380i7N.LIZ(replaceResultLJIIIZ.LIZJ, replaceResultLJIIIZ.LIZIZ);
    }
}
