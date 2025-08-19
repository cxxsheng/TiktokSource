package com.ss.android.ugc.aweme.feed.foldfeed;

import X.AnonymousClass1164;
import X.C1023690cdY;
import X.C1023860cdp;
import X.C1023970ce0;
import X.C1682400tlz;
import X.C3257018a;
import X.InterfaceC1023300ccv;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.api.FamiliarFeedApi;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.exp.FTFeedOptExp;
import com.ss.android.ugc.aweme.feed.exp.FamiliarFeedDeteriorationDuplicateVideo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedModelUtils;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS33S0010000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;

/* loaded from: classes17.dex */
public final class FamiliarFoldFeedFetcher {
    public final InterfaceC1659530tB6 LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public volatile long LJFF;
    public final AtomicBoolean LIZLLL = new AtomicBoolean(true);
    public final AtomicInteger LJ = new AtomicInteger(0);
    public volatile int LJI = 5;
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(529));

    public final List<Aweme> LIZ() {
        return LIZIZ(new C1023860cdp(2, this.LJFF, this.LJI, null, null, null, this.LJ.get(), null, 0, null, null, null, false, null, null, 1048312));
    }

    public final List LIZIZ(C1023860cdp c1023860cdp) {
        FamiliarFeedList familiarFeedListLIZLLL;
        boolean z;
        Aweme aweme;
        List<Aweme> arrayList;
        boolean z2;
        IFeedDataContext iFeedDataContextFeedDataContext;
        if (FTFeedOptExp.LIZ()) {
            familiarFeedListLIZLLL = FamiliarFeedApi.LJ(c1023860cdp);
        } else {
            familiarFeedListLIZLLL = FamiliarFeedApi.LIZLLL(c1023860cdp);
        }
        ArrayList arrayList2 = new ArrayList();
        if (familiarFeedListLIZLLL.status_code != 0) {
            return arrayList2;
        }
        this.LJFF = familiarFeedListLIZLLL.getCursor();
        this.LJI = familiarFeedListLIZLLL.getLevel();
        AtomicBoolean atomicBoolean = this.LIZLLL;
        if (familiarFeedListLIZLLL.getHasMore() == 1) {
            z = true;
        } else {
            z = false;
        }
        atomicBoolean.set(z);
        List<FamiliarFeed> items = familiarFeedListLIZLLL.getItems();
        if (items != null && !items.isEmpty()) {
            List<FamiliarFeed> items2 = familiarFeedListLIZLLL.getItems();
            if (items2 != null) {
                Iterator<FamiliarFeed> it = items2.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1023300ccv) this.LJII.getValue()).LIZ(new C1023970ce0(null, "homepage_familiar", true), it.next().getAweme());
                }
            }
            FamiliarFeedModelUtils.INSTANCE.getClass();
            FamiliarFeedModelUtils.LIZIZ(familiarFeedListLIZLLL);
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.LIZ;
            if (interfaceC1659530tB6 == null || (iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext()) == null || (arrayList = iFeedDataContextFeedDataContext.v3()) == null) {
                arrayList = new ArrayList<>();
            }
            List<FamiliarFeed> items3 = familiarFeedListLIZLLL.getItems();
            if (items3 != null) {
                CollectionsKt__MutableCollectionsKt.removeAll((List) items3, (Function1) new ALambdaS907S0100000_23((List) arrayList, (List<String>) 373));
            }
            if (((Number) FamiliarFeedDeteriorationDuplicateVideo.LIZ.getValue()).intValue() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            familiarFeedListLIZLLL.LJLIIL(new ALambdaS33S0010000_23(z2, 3));
            FamiliarFeedModelUtils.LJIILIIL(familiarFeedListLIZLLL);
            FamiliarFeedModelUtils.LJIIL(familiarFeedListLIZLLL);
            AnonymousClass1164.LIZIZ.LJIIIIZZ().LIZJ(familiarFeedListLIZLLL);
            List<FamiliarFeed> items4 = familiarFeedListLIZLLL.getItems();
            if (items4 != null) {
                for (FamiliarFeed familiarFeed : items4) {
                    Aweme aweme2 = familiarFeed.getAweme();
                    if (aweme2 != null) {
                        aweme2.appendMobParam("familiar_source", String.valueOf(familiarFeed.getSource()));
                    }
                }
                FamiliarFeedModelUtils.INSTANCE.getClass();
                FamiliarFeedModelUtils.LJIILLIIL(familiarFeedListLIZLLL, items4);
            }
        }
        if (familiarFeedListLIZLLL.getItems() != null && (!r0.isEmpty())) {
            this.LJ.set(0);
        } else if (this.LIZLLL.get()) {
            if (this.LJ.get() < C3257018a.LIZ) {
                this.LJ.getAndIncrement();
                return LIZ();
            }
            this.LIZLLL.set(false);
        }
        List<FamiliarFeed> items5 = familiarFeedListLIZLLL.getItems();
        ArrayList arrayList3 = new ArrayList();
        if (items5 != null) {
            for (FamiliarFeed familiarFeed2 : items5) {
                if (familiarFeed2.getFeedType() == 65280) {
                    Aweme aweme3 = familiarFeed2.getAweme();
                    if (aweme3 != null) {
                        arrayList3.add(aweme3);
                    }
                } else if (familiarFeed2.getFeedType() != 65297) {
                    if (familiarFeed2.getFeedType() == 65298) {
                        Aweme awemeLJJIIZI = LiveOuterService.LLLLLLIL().LJJIIZI(new C1023690cdY(familiarFeed2));
                        if (awemeLJJIIZI != null) {
                            arrayList3.add(awemeLJJIIZI);
                        }
                    } else {
                        C1682400tlz.LIZ.getClass();
                        if (C1682400tlz.LJIIIZ(familiarFeed2) && (aweme = familiarFeed2.getAweme()) != null) {
                            arrayList3.add(aweme);
                        }
                    }
                }
            }
        }
        arrayList2.addAll(arrayList3);
        return arrayList2;
    }

    public FamiliarFoldFeedFetcher(InterfaceC1659530tB6 interfaceC1659530tB6, long j, int i) {
        this.LIZ = interfaceC1659530tB6;
        this.LIZIZ = j;
        this.LIZJ = i;
    }
}
