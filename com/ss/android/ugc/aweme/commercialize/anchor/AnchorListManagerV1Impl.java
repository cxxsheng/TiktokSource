package com.ss.android.ugc.aweme.commercialize.anchor;

import X.C1765930vwi;
import X.C20846516b6;
import X.C765490Ttg;
import Y.AConsumerS129S0100000_42;
import Y.AFunctionS474S0100000_42;
import Y.AOSubscribeS780S0100000_42;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListApi;
import com.ss.android.ugc.aweme.feed.service.ICommonFeedService;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.ALambdaS93S1000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AnchorListManagerV1Impl extends BaseAnchorListManager {
    public final AtomicBoolean LJFF = new AtomicBoolean(false);
    public final C20846516b6 LJI = new C20846516b6();
    public final AtomicBoolean LJII = new AtomicBoolean(false);
    public final C20846516b6 LJIIIIZZ = new C20846516b6();

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final AnchorListTip LIZ(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final void LJFF() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x009a, code lost:
    
        r5.add(r4);
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("merge anchor list step 3 add ");
        r1.append(r4.getType());
        com.bytedance.memoryx.StringBuilderCache.release(r1);
     */
    @Override // com.ss.android.ugc.aweme.commercialize.anchor.BaseAnchorListManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct> LJIIL(java.util.List<com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct> r8) {
        /*
            r7 = this;
            java.lang.String r0 = "initAnchorList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>(r8)
            kotlin.sequences.Sequence r1 = kotlin.collections.CollectionsKt.asSequence(r5)
            r0 = 25
            kotlin.jvm.internal.AFLambdaS401S0000000_42 r0 = kotlin.jvm.internal.AFLambdaS401S0000000_42.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS401S0000000_42 r0 = (kotlin.jvm.internal.AFLambdaS401S0000000_42) r0
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.map(r1, r0)
            java.util.HashSet r3 = kotlin.sequences.SequencesKt.toHashSet(r0)
            X.16b6 r1 = r7.LJI
            java.lang.String r0 = com.ss.android.ugc.aweme.commercialize.anchor.BaseAnchorListManager.LJIIJJI()
            java.util.List r0 = r1.LIZ(r0)
            kotlin.sequences.Sequence r2 = kotlin.collections.CollectionsKt.asSequence(r0)
            kotlin.jvm.internal.ALambdaS908S0100000_24 r1 = new kotlin.jvm.internal.ALambdaS908S0100000_24
            r0 = 368(0x170, float:5.16E-43)
            r1.<init>(r3, r0)
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.filter(r2, r1)
            java.util.Iterator r1 = r0.iterator()
        L3b:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L49
            java.lang.Object r0 = r1.next()
            r5.add(r0)
            goto L3b
        L49:
            X.16b6 r1 = r7.LJIIIIZZ
            java.lang.String r0 = com.ss.android.ugc.aweme.commercialize.anchor.BaseAnchorListManager.LJIIJJI()
            java.util.List r0 = r1.LIZ(r0)
            java.util.Iterator r6 = r0.iterator()
        L57:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Lb1
            java.lang.Object r4 = r6.next()
            com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct r4 = (com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct) r4
            java.util.Iterator r3 = r5.iterator()
            r2 = 0
        L68:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L9a
            java.lang.Object r0 = r3.next()
            com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct r0 = (com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct) r0
            int r1 = r4.getType()
            int r0 = r0.getType()
            if (r1 != r0) goto L97
            if (r2 < 0) goto L9a
            r5.set(r2, r4)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "merge anchor list step 3 update "
            r1.append(r0)
            int r0 = r4.getType()
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L57
        L97:
            int r2 = r2 + 1
            goto L68
        L9a:
            r5.add(r4)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "merge anchor list step 3 add "
            r1.append(r0)
            int r0 = r4.getType()
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L57
        Lb1:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.anchor.AnchorListManagerV1Impl.LJIIL(java.util.List):java.util.List");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final void LJII(ICommonFeedService.ItemSignature itemSignature, C765490Ttg c765490Ttg) {
        Intrinsics.checkNotNullParameter(itemSignature, "itemSignature");
        if (!this.LJFF.compareAndSet(false, true)) {
            return;
        }
        LJIILLIIL(null, null, c765490Ttg, new ALambdaS926S0100000_42(this, 191));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchor.IAnchorListManager
    public final void LIZJ(ICommonFeedService.ItemSignature itemSignature, String zipUri, C765490Ttg c765490Ttg) {
        Intrinsics.checkNotNullParameter(itemSignature, "itemSignature");
        Intrinsics.checkNotNullParameter(zipUri, "zipUri");
        if (!this.LJII.compareAndSet(false, true)) {
            return;
        }
        LJIILLIIL("recommend", zipUri, c765490Ttg, new ALambdaS926S0100000_42(this, 192));
    }

    public final void LJIILLIIL(final String str, final String str2, final C765490Ttg c765490Ttg, final Function1<? super List<AnchorPublishStruct>, Unit> function1) {
        Observable.create(new AOSubscribeS780S0100000_42(this, 2)).flatMap(new Function() { // from class: X.16b5
            @Override // io.reactivex.functions.Function
            public final Object apply(Object it) {
                String strLIZIZ;
                Intrinsics.checkNotNullParameter(it, "it");
                AnchorListApi anchorListApi = this.a.LIZ;
                Object second = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.commercialize.anchor.AnchorListManagerV1Impl$requestRealTimeList$2$1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 1;
                    }
                }).second;
                Intrinsics.checkNotNullExpressionValue(second, "second");
                String str3 = (String) second;
                String str4 = str;
                String str5 = str2;
                C765490Ttg c765490Ttg2 = c765490Ttg;
                String strLIZLLL = null;
                if (c765490Ttg2 != null) {
                    strLIZIZ = c765490Ttg2.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                C765490Ttg c765490Ttg3 = c765490Ttg;
                if (c765490Ttg3 != null) {
                    strLIZLLL = c765490Ttg3.LIZLLL();
                }
                return anchorListApi.getRealTimeAnchorList(str3, str4, str5, strLIZIZ, strLIZLLL);
            }
        }).map(new AFunctionS474S0100000_42(new ALambdaS93S1000000_42(str, 2), 21)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS919S0100000_35(function1, (Function1<? super C1765930vwi, Unit>) 137), 42), new AConsumerS129S0100000_42((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.commercialize.anchor.AnchorListManagerV1Impl$requestRealTimeList$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                function1.invoke(null);
                return Unit.INSTANCE;
            }
        }, 42));
    }
}
