package com.ss.android.ugc.aweme.feed.model.processor;

import X.C1023310ccw;
import X.C1023350cd0;
import X.C1023360cd1;
import X.InterfaceC1023320ccx;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.data.processor.FTFeedProcessorEnum;
import com.ss.android.ugc.aweme.feed.data.processor.FTFeedRequestInsertAidPriority;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedFilterMobber;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedModelUtils;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FTFeedPersonalProcessor implements InterfaceC1023320ccx {
    public static volatile FTFeedPersonalProcessor singletonServiceImplInstanceOfSPI;

    public static FTFeedPersonalProcessor LJIIIZ() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (FTFeedPersonalProcessor.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new FTFeedPersonalProcessor();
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
        return FTFeedProcessorEnum.FT_FEED_PERSONAL_PROCESSOR;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    @Override // X.InterfaceC1023320ccx
    public final void LIZIZ(C1023310ccw context) {
        ?? EmptyList;
        List<FamiliarFeed> items;
        String aid;
        Intrinsics.checkNotNullParameter(context, "context");
        FamiliarFeedList familiarFeedList = context.LJ;
        if (familiarFeedList != null && (items = familiarFeedList.getItems()) != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
            Iterator it = items.iterator();
            while (it.hasNext()) {
                Aweme aweme = ((BaseFlowFeed) it.next()).getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                EmptyList.add(aid);
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        FamiliarFeedModelUtils.INSTANCE.getClass();
        FamiliarFeedModelUtils.LJIIL(familiarFeedList);
        FamiliarFeedFilterMobber.INSTANCE.getClass();
        FamiliarFeedFilterMobber.LJ(familiarFeedList, EmptyList);
    }
}
