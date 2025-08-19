package com.ss.android.ugc.aweme.ad.indicationlink;

import X.C1674810tZk;
import X.C193P;
import X.C193Z;
import X.C21427218mZ;
import X.C215196193n;
import X.C501040Je7;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BoxData;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ad.indicationlink.AdIndicationLinkComponent$requestData$1$1$1", f = "AdIndicationLinkComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes40.dex */
public final class AdIndicationLinkComponent$requestData$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C21427218mZ $trackInfo;
    public int label;
    public final /* synthetic */ AdIndicationLinkComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdIndicationLinkComponent$requestData$1$1$1(AdIndicationLinkComponent adIndicationLinkComponent, C21427218mZ c21427218mZ, Continuation<? super AdIndicationLinkComponent$requestData$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = adIndicationLinkComponent;
        this.$trackInfo = c21427218mZ;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdIndicationLinkComponent$requestData$1$1$1(this.this$0, this.$trackInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String aid;
        final long j;
        String str;
        C1674810tZk c1674810tZkZk1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            final AdIndicationLinkComponent adIndicationLinkComponent = this.this$0;
            C21427218mZ c21427218mZ = this.$trackInfo;
            adIndicationLinkComponent.getClass();
            if (c21427218mZ != null) {
                final int timestampMS = c21427218mZ.LIZIZ.getTimestampMS();
                BoxData startPoint = c21427218mZ.LIZIZ;
                List<BoxData> boxs = c21427218mZ.LIZ;
                Intrinsics.checkNotNullParameter(startPoint, "startPoint");
                Intrinsics.checkNotNullParameter(boxs, "boxs");
                Iterator it = CollectionsKt___CollectionsKt.reversed(CollectionsKt___CollectionsKt.filterNotNull(boxs)).iterator();
                while (true) {
                    aid = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    BoxData boxData = (BoxData) it.next();
                    if (boxData.getTimestampMS() != 0) {
                        if (boxData == null || (timestampMS = boxData.getTimestampMS() - startPoint.getTimestampMS()) <= 3000) {
                            break;
                        }
                    }
                }
                final int timestampMS2 = 3000;
                final int i = timestampMS2 / 40;
                Aweme aweme = adIndicationLinkComponent.a.getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                AdFeedPlayerVM adFeedPlayerVM = adIndicationLinkComponent.d;
                if (adFeedPlayerVM != null && (c1674810tZkZk1 = adFeedPlayerVM.Zk1(aid)) != null) {
                    j = c1674810tZkZk1.LIZJ;
                } else {
                    j = 0;
                }
                if (j <= timestampMS && i >= 0) {
                    final int i2 = 0;
                    while (true) {
                        AdFeedPlayerVM adFeedPlayerVM2 = adIndicationLinkComponent.d;
                        if (adFeedPlayerVM2 != null) {
                            str = aid;
                            adFeedPlayerVM2.Yk1(new C501040Je7(aid, (i2 * 40) + timestampMS, 0, new Function2<String, Long, Unit>() { // from class: com.ss.android.ugc.aweme.ad.indicationlink.AdIndicationLinkComponent$initIndicationLinkTrack$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(String str2, Long l) {
                                    boolean z;
                                    AdIndicationStateContext stateContext;
                                    C193Z c193z;
                                    l.longValue();
                                    AdIndicationLinkComponent adIndicationLinkComponent2 = adIndicationLinkComponent;
                                    long j2 = j;
                                    if (i2 == i) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    C215196193n c215196193n = new C215196193n(j2, z);
                                    C193P c193p = adIndicationLinkComponent2.A;
                                    if (c193p != null && (stateContext = c193p.getStateContext()) != null && (c193z = stateContext.LJJIJ.get(stateContext.LJ)) != null) {
                                        c193z.LIZLLL(c215196193n);
                                    }
                                    return Unit.INSTANCE;
                                }
                            }, null, 20), true);
                        } else {
                            str = aid;
                        }
                        if (i2 == i) {
                            break;
                        }
                        i2++;
                        aid = str;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
