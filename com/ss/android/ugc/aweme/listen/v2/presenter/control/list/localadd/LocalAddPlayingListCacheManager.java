package com.ss.android.ugc.aweme.listen.v2.presenter.control.list.localadd;

import X.C1678810tgC;
import X.C20138913kG;
import X.C774060UHx;
import X.C789070Uqc;
import X.InterfaceC1351820lAn;
import X.InterfaceC20194413tD;
import X.InterfaceC20195613tP;
import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeKVUtils;
import com.ss.android.ugc.aweme.listen.v2.EntranceParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS91S1000000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes36.dex */
public final class LocalAddPlayingListCacheManager implements InterfaceC20194413tD {
    public static final LocalAddPlayingListCacheManager LIZ = new LocalAddPlayingListCacheManager();
    public static final List<C20138913kG> LIZIZ = new ArrayList();
    public static final List<InterfaceC20195613tP> LIZJ = new ArrayList();
    public static final List<InterfaceC1351820lAn> LIZLLL = new ArrayList();
    public static boolean LJ;
    public static boolean LJFF;
    public static int LJI;

    @Override // X.InterfaceC20194413tD
    public final void LJ() {
    }

    public static void LIZJ() {
        List<C20138913kG> list = LIZIZ;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!((C20138913kG) next).LIZIZ) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C20138913kG) it2.next()).LIZ);
        }
        Lazy lazy = ListenAwemeKVUtils.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add_playing_list_aweme");
        sb.append(AccountProxyService.get().userService().getCurUser().getUid());
        ListenAwemeKVUtils.LIZJ(arrayList2.subList(0, RangesKt___RangesKt.coerceAtMost(arrayList2.size(), 3)), StringBuilderCache.release(sb));
    }

    public static void LIZIZ(Aweme aweme) {
        String aid;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            List<C20138913kG> list = LIZIZ;
            if (Build.VERSION.SDK_INT >= 24) {
                ((ArrayList) list).removeIf(new C789070Uqc(new ALambdaS91S1000000_40(aid, 2)));
            } else {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(aid, ((C20138913kG) it.next()).LIZ)) {
                        it.remove();
                    }
                }
            }
            LIZJ();
            int i = C774060UHx.LIZ[DataChangeType.REMOVE.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    Iterator it2 = ((ArrayList) LIZJ).iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC20195613tP) it2.next()).LJL(aweme);
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                Iterator it3 = ((ArrayList) LIZJ).iterator();
                while (it3.hasNext()) {
                    ((InterfaceC20195613tP) it3.next()).LJLIIIL(aweme);
                }
            }
            Iterator it4 = ((ArrayList) LIZJ).iterator();
            while (it4.hasNext()) {
                InterfaceC20195613tP interfaceC20195613tP = (InterfaceC20195613tP) it4.next();
                List<C20138913kG> list2 = LIZIZ;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator it5 = ((ArrayList) list2).iterator();
                while (it5.hasNext()) {
                    arrayList.add(((C20138913kG) it5.next()).LIZ);
                }
                interfaceC20195613tP.p1(arrayList);
            }
        }
    }

    @Override // X.InterfaceC20194413tD
    public final void LIZ(Aweme aweme, EntranceParam entranceParam, C1678810tgC status) {
        Intrinsics.checkNotNullParameter(entranceParam, "entranceParam");
        Intrinsics.checkNotNullParameter(status, "status");
        List<C20138913kG> list = LIZIZ;
        if (Build.VERSION.SDK_INT >= 24) {
            ((ArrayList) list).removeIf(new C789070Uqc(new Function1<C20138913kG, Boolean>() { // from class: com.ss.android.ugc.aweme.listen.v2.presenter.control.list.localadd.LocalAddPlayingListCacheManager$clearCompleteAweme$$inlined$removeIfCompact$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C20138913kG c20138913kG) {
                    return Boolean.valueOf(c20138913kG.LIZIZ);
                }
            }));
        } else {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                if (((C20138913kG) it.next()).LIZIZ) {
                    it.remove();
                }
            }
        }
        ((ArrayList) LIZJ).clear();
        ((ArrayList) LIZLLL).clear();
    }
}
