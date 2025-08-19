package com.ss.android.ugc.aweme.commercialize.anchor;

import X.C0GHI;
import X.C20838116Zk;
import X.C20838216Zl;
import X.C20846216b3;
import X.C765490Ttg;
import Y.AConsumerS129S0100000_42;
import Y.AFunctionS474S0100000_42;
import Y.AOSubscribeS780S0100000_42;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListApi;
import com.ss.android.ugc.aweme.feed.service.ICommonFeedService;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS646S0200000_42;
import kotlin.jvm.internal.ALambdaS93S1000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AnchorListManagerV2Impl extends BaseAnchorListManager {
    public final AtomicBoolean LJFF = new AtomicBoolean(false);
    public final C20846216b3 LJI = new C20846216b3();
    public final ConcurrentHashMap<ICommonFeedService.ItemTypeForAnchor, List<AnchorPublishStruct>> LJII = new ConcurrentHashMap<>();
    public final AtomicBoolean LJIIIIZZ = new AtomicBoolean(false);
    public final C20846216b3 LJIIIZ = new C20846216b3();

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final void LJFF() {
        C20846216b3 c20846216b3 = this.LJIIIZ;
        Set set = (Set) AnchorListByOnceRecommendRequest.LIZIZ.getValue();
        synchronized (c20846216b3) {
            Intrinsics.checkNotNullParameter(set, "set");
            if (!set.isEmpty() && !c20846216b3.LIZLLL.isEmpty()) {
                List<AnchorPublishStruct> list = c20846216b3.LIZLLL;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!set.contains(Integer.valueOf(((AnchorPublishStruct) obj).getType()))) {
                        arrayList.add(obj);
                    }
                }
                c20846216b3.LIZLLL = arrayList;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove catch recommend list: ");
        sb.append(AnchorListByOnceRecommendRequest.LIZIZ.getValue());
        sb.append(", rest list: ");
        sb.append(this.LJIIIZ.LIZ(BaseAnchorListManager.LJIIJJI()));
        LJIILLIIL(StringBuilderCache.release(sb));
    }

    public static void LJIILLIIL(String str) {
        ToolsLogUtil.i(C0GHI.LIZIZ, "AnchorListManagerV2Impl", str);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final AnchorListTip LIZ(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        AnchorListTip anchorListTipLIZLLL = this.LJIIIZ.LIZLLL(userId);
        if (anchorListTipLIZLLL == null) {
            return this.LJI.LIZLLL(userId);
        }
        return anchorListTipLIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.BaseAnchorListManager
    public final List<AnchorPublishStruct> LJIIL(List<AnchorPublishStruct> initAnchorList) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(initAnchorList, "initAnchorList");
        C20846216b3 c20846216b3 = this.LJI;
        synchronized (c20846216b3) {
            z = c20846216b3.LIZ;
        }
        if (!z) {
            return initAnchorList;
        }
        String strLJIIJJI = BaseAnchorListManager.LJIIJJI();
        ArrayList arrayList = new ArrayList(this.LJI.LIZ(strLJIIJJI));
        for (AnchorPublishStruct anchorPublishStruct : this.LJIIIZ.LIZIZ(strLJIIJJI, this.LJI.LIZJ())) {
            Iterator it = arrayList.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    if (anchorPublishStruct.getType() == ((AnchorPublishStruct) it.next()).getType()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                arrayList.set(i, anchorPublishStruct);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("merge anchor list step 3 update ");
                sb.append(anchorPublishStruct.getType());
                LJIILLIIL(StringBuilderCache.release(sb));
            } else {
                arrayList.add(anchorPublishStruct);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("merge anchor list step 3 add ");
                sb2.append(anchorPublishStruct.getType());
                LJIILLIIL(StringBuilderCache.release(sb2));
            }
        }
        return arrayList;
    }

    public static void LJIJ(List list, ICommonFeedService.ItemSignature itemSignature) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AnchorPublishStruct anchorPublishStruct = (AnchorPublishStruct) it.next();
            if (((Set) AnchorListByOnceRecommendRequest.LIZIZ.getValue()).contains(Integer.valueOf(anchorPublishStruct.getType()))) {
                anchorPublishStruct.LJIJJ = new C20838216Zl(itemSignature.LIZ);
            } else {
                C20838116Zk c20838116Zk = C20838116Zk.LIZ;
                Intrinsics.checkNotNullParameter(c20838116Zk, "<set-?>");
                anchorPublishStruct.LJIJJ = c20838116Zk;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final void LJII(ICommonFeedService.ItemSignature itemSignature, C765490Ttg c765490Ttg) {
        Intrinsics.checkNotNullParameter(itemSignature, "itemSignature");
        if (!this.LJFF.compareAndSet(false, true)) {
            LJIILLIIL("real time anchors already fetching");
            return;
        }
        LJIILLIIL("real time anchors fetch start");
        List<AnchorPublishStruct> list = this.LJII.get(itemSignature.LIZIZ);
        if (list == null) {
            LJIILLIIL("real time anchors reset null");
            this.LJI.LJFF();
        } else {
            LJIILLIIL("real time anchors reset by cache");
            this.LJI.LJI(BaseAnchorListManager.LJIIJJI(), itemSignature, list);
        }
        LJIIZILJ(null, null, itemSignature.LIZIZ, c765490Ttg, new ALambdaS646S0200000_42(this, itemSignature, 2));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final void LIZJ(ICommonFeedService.ItemSignature itemSignature, String zipUri, C765490Ttg c765490Ttg) {
        Intrinsics.checkNotNullParameter(itemSignature, "itemSignature");
        Intrinsics.checkNotNullParameter(zipUri, "zipUri");
        if (!this.LJIIIIZZ.compareAndSet(false, true)) {
            LJIILLIIL("recommend anchors already fetching");
            return;
        }
        LJIILLIIL("recommend anchors fetch start");
        this.LJIIIZ.LJFF();
        LJIIZILJ("recommend", zipUri, itemSignature.LIZIZ, c765490Ttg, new ALambdaS646S0200000_42(this, itemSignature, 3));
    }

    public final void LJIIZILJ(final String str, final String str2, final ICommonFeedService.ItemTypeForAnchor itemTypeForAnchor, final C765490Ttg c765490Ttg, final Function3<? super Boolean, ? super List<AnchorPublishStruct>, ? super AnchorListTip, Unit> function3) {
        Observable.create(new AOSubscribeS780S0100000_42(this, 3)).flatMap(new Function() { // from class: X.16b4
            @Override // io.reactivex.functions.Function
            public final Object apply(Object it) {
                String strLIZIZ;
                String strLIZLLL;
                Intrinsics.checkNotNullParameter(it, "it");
                AnchorListApi anchorListApi = this.a.LIZ;
                Object second = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.commercialize.anchor.AnchorListManagerV2Impl$requestRealTimeList$2$1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 1;
                    }
                }).second;
                Intrinsics.checkNotNullExpressionValue(second, "second");
                String str3 = (String) second;
                String str4 = str;
                String str5 = str2;
                Integer numValueOf = Integer.valueOf(itemTypeForAnchor.getRpcValue());
                C765490Ttg c765490Ttg2 = c765490Ttg;
                String strLIZJ = null;
                if (c765490Ttg2 != null) {
                    strLIZIZ = c765490Ttg2.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                C765490Ttg c765490Ttg3 = c765490Ttg;
                if (c765490Ttg3 != null) {
                    strLIZLLL = c765490Ttg3.LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                C765490Ttg c765490Ttg4 = c765490Ttg;
                if (c765490Ttg4 != null) {
                    strLIZJ = c765490Ttg4.LIZJ();
                }
                return anchorListApi.getAllAnchorList(str3, str4, str5, numValueOf, null, strLIZIZ, strLIZLLL, strLIZJ);
            }
        }).map(new AFunctionS474S0100000_42(new ALambdaS93S1000000_42(str, 3), 22)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS129S0100000_42((Function1) new Function1<Pair<? extends List<AnchorPublishStruct>, ? extends AnchorListTip>, Unit>() { // from class: com.ss.android.ugc.aweme.commercialize.anchor.AnchorListManagerV2Impl$requestRealTimeList$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends List<AnchorPublishStruct>, ? extends AnchorListTip> pair) {
                Pair<? extends List<AnchorPublishStruct>, ? extends AnchorListTip> pair2 = pair;
                function3.invoke(Boolean.TRUE, pair2.getFirst(), pair2.getSecond());
                return Unit.INSTANCE;
            }
        }, 43), new AConsumerS129S0100000_42((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.commercialize.anchor.AnchorListManagerV2Impl$requestRealTimeList$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                function3.invoke(Boolean.FALSE, new ArrayList(), null);
                return Unit.INSTANCE;
            }
        }, 43));
    }
}
