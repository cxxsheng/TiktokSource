package com.ss.android.ugc.aweme.feed.model.processor;

import X.C1023310ccw;
import X.C1023350cd0;
import X.C1023360cd1;
import X.C1023970ce0;
import X.C1ISK;
import X.InterfaceC1023300ccv;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.data.processor.FTFeedProcessorEnum;
import com.ss.android.ugc.aweme.feed.data.processor.FTFeedRequestInsertAidPriority;
import com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FTFeedCloseFriendsProcessor implements IFTFeedProcessor {
    public static volatile FTFeedCloseFriendsProcessor singletonServiceImplInstanceOfSPI;

    public static FTFeedCloseFriendsProcessor LJIIIZ() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (FTFeedCloseFriendsProcessor.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new FTFeedCloseFriendsProcessor();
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
        return FTFeedProcessorEnum.FT_FEED_CLOSE_FRIENDS_PROCESSOR;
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

    @Override // com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor
    public final void LIZJ(C1023310ccw context) {
        InterfaceC1023300ccv interfaceC1023300ccv;
        List<FamiliarFeed> items;
        Intrinsics.checkNotNullParameter(context, "context");
        Object objLJIIIZ = C1ISK.LIZIZ.LJIIIZ();
        if (objLJIIIZ instanceof InterfaceC1023300ccv) {
            interfaceC1023300ccv = (InterfaceC1023300ccv) objLJIIIZ;
        } else {
            interfaceC1023300ccv = null;
        }
        FamiliarFeedList familiarFeedList = context.LJ;
        if (familiarFeedList != null && (items = familiarFeedList.getItems()) != null) {
            for (FamiliarFeed familiarFeed : items) {
                if (interfaceC1023300ccv != null) {
                    interfaceC1023300ccv.LIZ(new C1023970ce0(null, null, true), familiarFeed.getAweme());
                }
            }
        }
    }
}
