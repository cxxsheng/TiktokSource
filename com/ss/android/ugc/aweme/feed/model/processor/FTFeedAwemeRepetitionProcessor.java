package com.ss.android.ugc.aweme.feed.model.processor;

import X.C1023310ccw;
import X.C1023350cd0;
import X.C1023360cd1;
import X.InterfaceC1023320ccx;
import com.ss.android.ugc.aweme.familiar.story.exp.StoryExpService;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.data.processor.FTFeedProcessorEnum;
import com.ss.android.ugc.aweme.feed.data.processor.FTFeedRequestInsertAidPriority;
import com.ss.android.ugc.aweme.feed.exp.FamiliarFeedDeteriorationDuplicateVideo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedFilterMobber;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS49S0210000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FTFeedAwemeRepetitionProcessor implements InterfaceC1023320ccx {
    public static volatile FTFeedAwemeRepetitionProcessor singletonServiceImplInstanceOfSPI;

    public static FTFeedAwemeRepetitionProcessor LJIIIZ() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (FTFeedAwemeRepetitionProcessor.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new FTFeedAwemeRepetitionProcessor();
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
    public final Object LJ(C1023310ccw c1023310ccw, Continuation<? super Pair<? extends List<C1023360cd1>, ? extends Function1<? super Aweme, Boolean>>> continuation) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final FTFeedProcessorEnum LJII() {
        return FTFeedProcessorEnum.FT_FEED_AWEME_REPETITION_PROCESSOR;
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final void LIZJ(C1023310ccw context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1023320ccx
    public final void LIZLLL(C1023310ccw context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final void LJFF(C1023310ccw context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final Map<String, String> LJI(C1023350cd0 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final void LJIIIIZZ(C1023350cd0 context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1023320ccx
    public final void LIZIZ(C1023310ccw context) {
        FamiliarFeedList familiarFeedList;
        List<FamiliarFeed> items;
        boolean z;
        String aid;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!StoryExpService.INSTANCE.isNewStoryListEnable() && (familiarFeedList = context.LJ) != null && (items = familiarFeedList.getItems()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                Aweme aweme = ((BaseFlowFeed) it.next()).getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                arrayList.add(aid);
            }
            if (((Number) FamiliarFeedDeteriorationDuplicateVideo.LIZ.getValue()).intValue() != 0) {
                z = true;
            } else {
                z = false;
            }
            familiarFeedList.LJLIIL(new ALambdaS49S0210000_23(this, context, z, 3));
            FamiliarFeedFilterMobber.INSTANCE.getClass();
            FamiliarFeedFilterMobber.LIZ(arrayList, items);
        }
    }
}
