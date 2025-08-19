package com.ss.android.ugc.aweme.feed.model.processor;

import X.C1023310ccw;
import X.C1023340ccz;
import X.C1023350cd0;
import X.C1023670cdW;
import X.C1023680cdX;
import X.C118W;
import X.C2247371Cqy;
import X.C3207016c;
import X.C399680Ff1;
import X.C786302vS;
import X.C818920Vxf;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.data.processor.FTFeedProcessorEnum;
import com.ss.android.ugc.aweme.feed.data.processor.FTFeedRequestInsertAidPriority;
import com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.service.RelationService;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FTFeedRecommendBigCardProcessor implements IFTFeedProcessor {
    public static volatile FTFeedRecommendBigCardProcessor singletonServiceImplInstanceOfSPI;

    public static FTFeedRecommendBigCardProcessor LJIIIZ() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (FTFeedRecommendBigCardProcessor.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new FTFeedRecommendBigCardProcessor();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final Pair<String, FTFeedRequestInsertAidPriority> LIZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final FTFeedProcessorEnum LJII() {
        return FTFeedProcessorEnum.FT_FEED_RECOMMEND_BIG_CARD_PROCESSOR;
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final void LIZJ(C1023310ccw context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final void LJFF(C1023310ccw context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final Map<String, String> LJI(C1023350cd0 context) {
        Integer numValueOf;
        int size;
        List<FamiliarFeed> list;
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZIZ = C399680Ff1.LIZIZ(C1023670cdW.LIZ);
        boolean zLIZ = C786302vS.LIZ();
        if (zLIZ) {
            C1023680cdX c1023680cdX = context.LIZIZ;
            if (c1023680cdX != null && (list = c1023680cdX.LIZ) != null) {
                size = list.size();
            } else {
                size = 0;
            }
            numValueOf = Integer.valueOf(size);
        } else {
            numValueOf = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("feed_card_enable", String.valueOf(zLIZ));
        RelationService.INSTANCE.recUserLegacyService().LIZ();
        linkedHashMap.put("rec_impr_users", C818920Vxf.LIZ.LIZJ());
        if (strLIZIZ != null) {
            linkedHashMap.put("card_biz_location", strLIZIZ);
        }
        if (numValueOf != null) {
            linkedHashMap.put("previous_aweme_count", String.valueOf(numValueOf.intValue()));
        }
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final void LJIIIIZZ(C1023350cd0 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.LIZ == 1 && C3207016c.LIZ) {
            C1023340ccz.LJI(this, "non video card fetch other api when refresh");
            RelationService relationService = RelationService.INSTANCE;
            relationService.familiarFeedInsertRecommendUserCardManager().LIZ();
            relationService.familiarFeedMateCardProvider().LIZIZ();
            relationService.familiarFeedMateListProvider().LIZIZ();
            relationService.recUserService().LIZJ();
            C118W.LIZIZ.LIZIZ();
            IMProxy.get().getFeedService().LJIIJ();
            C2247371Cqy.LIZ.LJIJJLI();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0220  */
    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(X.C1023310ccw r16, kotlin.coroutines.Continuation<? super kotlin.Pair<? extends java.util.List<X.C1023360cd1>, ? extends kotlin.jvm.functions.Function1<? super com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Boolean>>> r17) {
        /*
            Method dump skipped, instructions count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.model.processor.FTFeedRecommendBigCardProcessor.LJ(X.0ccw, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIJ(X.C1023310ccw r12, java.util.List<com.ss.android.ugc.aweme.feed.bean.FamiliarFeed> r13, java.util.List<X.C1023360cd1> r14, kotlin.coroutines.Continuation<? super java.util.List<X.C1023360cd1>> r15) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.model.processor.FTFeedRecommendBigCardProcessor.LJIIJ(X.0ccw, java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
