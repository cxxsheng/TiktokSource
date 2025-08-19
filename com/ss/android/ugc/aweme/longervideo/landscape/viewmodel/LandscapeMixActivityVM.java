package com.ss.android.ugc.aweme.longervideo.landscape.viewmodel;

import X.C09B0;
import X.C1694890u68;
import X.C21629519e6;
import X.C2315108vS;
import Y.AObjectS107S1100000_4;
import androidx.collection.RenamedLruCache;
import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.aweme.mix.service.IMixDataService;
import com.ss.android.ugc.aweme.mix.service.MixDataService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeMixActivityVM extends QViewModel {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(705));
    public final QArchLiveData<Pair<String, Boolean>> b = new QArchLiveData<>();
    public final C09B0<Aweme> c = new C09B0<>();
    public LandscapeFeedItem d;
    public boolean e;

    public final CompilationFlow al1(LandscapeFeedItem landscapeFeedItem) {
        Aweme aweme;
        String mixId;
        if (landscapeFeedItem == null || (aweme = landscapeFeedItem.getAweme()) == null || !C2315108vS.LJFF(aweme) || (mixId = aweme.getMixId()) == null || mixId.length() <= 0) {
            return null;
        }
        return (CompilationFlow) ((RenamedLruCache) this.a.getValue()).get(mixId);
    }

    public final LandscapeFeedItem bl1(LandscapeFeedItem landscapeFeedItem) {
        Aweme aweme;
        CompilationFlow compilationFlowAl1 = al1(landscapeFeedItem);
        if (compilationFlowAl1 == null) {
            return null;
        }
        if (landscapeFeedItem != null) {
            aweme = landscapeFeedItem.getAweme();
        } else {
            aweme = null;
        }
        long jLJFF = C1694890u68.LJFF(aweme);
        while (true) {
            jLJFF++;
            if (!compilationFlowAl1.Ql1(jLJFF)) {
                return null;
            }
            Aweme awemeKl1 = compilationFlowAl1.Kl1(jLJFF);
            if (awemeKl1 != null) {
                if (!C21629519e6.LJJJIL(awemeKl1)) {
                    return Yk1(awemeKl1, landscapeFeedItem);
                }
                this.c.postValue(awemeKl1);
            }
        }
    }

    public final CompilationFlow Zk1(LandscapeFeedItem landscapeFeedItem) {
        Aweme aweme;
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null && C2315108vS.LJFF(aweme) && (mixInfo = aweme.getMixInfo()) != null && (mixStatisStruct = mixInfo.statis) != null) {
            long j = mixStatisStruct.currentEpisode;
            String mixId = aweme.getMixId();
            if (mixId != null && mixId.length() > 0) {
                IMixDataService iMixDataServiceLIZJ = MixDataService.LIZJ();
                String mixId2 = aweme.getMixId();
                Intrinsics.checkNotNullExpressionValue(mixId2, "getMixId(...)");
                CompilationFlow compilationFlowLIZIZ = iMixDataServiceLIZJ.LIZIZ(mixId2, aweme.getMixInfo(), j, CollectionsKt__CollectionsJVMKt.listOf(aweme), null);
                if (compilationFlowLIZIZ == null) {
                    return null;
                }
                AObjectS107S1100000_4 aObjectS107S1100000_4 = new AObjectS107S1100000_4(this, mixId, 1);
                AObjectS107S1100000_4 aObjectS107S1100000_42 = new AObjectS107S1100000_4(this, mixId, 0);
                BaseDataFlowViewModel.this.o.observeForever(aObjectS107S1100000_4, false);
                BaseDataFlowViewModel.this.n.observeForever(aObjectS107S1100000_4, false);
                BaseDataFlowViewModel.this.j.observeForever(aObjectS107S1100000_4, false);
                BaseDataFlowViewModel.this.p.observeForever(aObjectS107S1100000_42, false);
                BaseDataFlowViewModel.this.f10125m.observeForever(aObjectS107S1100000_42, false);
                BaseDataFlowViewModel.this.i.observeForever(aObjectS107S1100000_42, false);
                ((RenamedLruCache) this.a.getValue()).put(mixId, compilationFlowLIZIZ);
                return compilationFlowLIZIZ;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem Yk1(com.ss.android.ugc.aweme.feed.model.Aweme r3, com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r4) {
        /*
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r2 = new com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem
            r2.<init>()
            r2.setAweme(r3)
            r1 = 0
            if (r4 == 0) goto L56
            java.lang.String r0 = r4.getFromPage()
        Lf:
            r2.setFromPage(r0)
            if (r4 == 0) goto L54
            java.lang.String r0 = r4.getAncestorPage()
        L18:
            r2.setAncestorPage(r0)
            if (r4 == 0) goto L52
            java.lang.String r0 = r4.getFeedGroupId()
            if (r0 != 0) goto L2d
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.getAweme()
            if (r0 == 0) goto L52
            java.lang.String r0 = r0.getAid()
        L2d:
            r2.setFeedGroupId(r0)
            if (r4 == 0) goto L42
            java.lang.String r0 = r4.getFeedAuthorId()
            if (r0 != 0) goto L50
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.getAweme()
            if (r0 == 0) goto L42
            java.lang.String r1 = r0.getAuthorUid()
        L42:
            r2.setFeedAuthorId(r1)
            java.lang.String r0 = "compilation_play_out"
            r2.setCompilationPlayScene(r0)
            java.lang.String r0 = "click"
            r2.setCompilationPlayMethod(r0)
            return r2
        L50:
            r1 = r0
            goto L42
        L52:
            r0 = r1
            goto L2d
        L54:
            r0 = r1
            goto L18
        L56:
            r0 = r1
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeMixActivityVM.Yk1(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem):com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
    }

    public final boolean cl1(LandscapeFeedItem landscapeFeedItem, boolean z) {
        CompilationFlow compilationFlowAl1 = al1(landscapeFeedItem);
        if (compilationFlowAl1 == null) {
            Log.INSTANCE.d("LandscapeMixActivityVM", "loadMixNext, flow = null");
            CompilationFlow compilationFlowZk1 = Zk1(landscapeFeedItem);
            if (compilationFlowZk1 != null) {
                compilationFlowZk1.qU(null);
            }
            return true;
        }
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMixNext, flow != null, cancelLast = ");
        sb.append(z);
        sb.append(", loadMoreDownwards");
        log.d("LandscapeMixActivityVM", StringBuilderCache.release(sb));
        if (z) {
            compilationFlowAl1.bl1();
        }
        if (compilationFlowAl1.Yk1()) {
            compilationFlowAl1.rl1(null);
            return true;
        }
        return false;
    }
}
