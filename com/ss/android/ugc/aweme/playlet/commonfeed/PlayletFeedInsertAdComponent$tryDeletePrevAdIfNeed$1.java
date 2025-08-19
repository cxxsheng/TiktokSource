package com.ss.android.ugc.aweme.playlet.commonfeed;

import X.C0LMC;
import X.C0LO7;
import X.C1697690uAe;
import X.C1697700uAf;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.playlet.FeedAdPlayletExtraInfo;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.commonfeed.PlayletFeedInsertAdComponent$tryDeletePrevAdIfNeed$1", f = "PlayletFeedInsertAdComponent.kt", i = {}, l = {538, 540}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PlayletFeedInsertAdComponent$tryDeletePrevAdIfNeed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ PlayletFeedInsertAdComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletFeedInsertAdComponent$tryDeletePrevAdIfNeed$1(PlayletFeedInsertAdComponent playletFeedInsertAdComponent, Continuation<? super PlayletFeedInsertAdComponent$tryDeletePrevAdIfNeed$1> continuation) {
        super(2, continuation);
        this.this$0 = playletFeedInsertAdComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayletFeedInsertAdComponent$tryDeletePrevAdIfNeed$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Integer numBoxInt = Boxing.boxInt(this.this$0.LJJLIL() - 1);
        if (numBoxInt.intValue() >= 0 && 1 != 0) {
            int iIntValue = numBoxInt.intValue();
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, iIntValue, null);
            this.label = 2;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.commonfeed.PlayletFeedInsertAdComponent$tryDeletePrevAdIfNeed$1$1", f = "PlayletFeedInsertAdComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.playlet.commonfeed.PlayletFeedInsertAdComponent$tryDeletePrevAdIfNeed$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ int $prevIndex;
        public int label;
        public final /* synthetic */ PlayletFeedInsertAdComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PlayletFeedInsertAdComponent playletFeedInsertAdComponent, int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = playletFeedInsertAdComponent;
            this.$prevIndex = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$prevIndex, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String seriesId;
            String seriesId2;
            Long nextEpisodeRank;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Aweme item = this.this$0.a.feedDataContext().getItem(this.$prevIndex);
                if (item != null && item.isSeriesContinueAdAweme()) {
                    FeedAdPlayletExtraInfo feedAdPlayletExtraInfo = item.getFeedAdPlayletExtraInfo();
                    Long lBoxLong = null;
                    if (feedAdPlayletExtraInfo != null) {
                        seriesId = feedAdPlayletExtraInfo.getSeriesId();
                    } else {
                        seriesId = null;
                    }
                    Aweme currentAweme = this.this$0.getCurrentAweme();
                    if (currentAweme != null) {
                        seriesId2 = currentAweme.getSeriesId();
                    } else {
                        seriesId2 = null;
                    }
                    if (Intrinsics.areEqual(seriesId, seriesId2)) {
                        FeedAdPlayletExtraInfo feedAdPlayletExtraInfo2 = item.getFeedAdPlayletExtraInfo();
                        if (feedAdPlayletExtraInfo2 != null) {
                            nextEpisodeRank = feedAdPlayletExtraInfo2.getNextEpisodeRank();
                        } else {
                            nextEpisodeRank = null;
                        }
                        Aweme currentAweme2 = this.this$0.getCurrentAweme();
                        if (currentAweme2 != null) {
                            lBoxLong = Boxing.boxLong(currentAweme2.getSeriesCurrentEpisode());
                        }
                        if (Intrinsics.areEqual(nextEpisodeRank, lBoxLong)) {
                            InterfaceC1659530tB6 interfaceC1659530tB6 = this.this$0.a;
                            if (interfaceC1659530tB6 instanceof C0LMC) {
                                C0LMC c0lmc = (C0LMC) interfaceC1659530tB6;
                                if (c0lmc != null) {
                                    String aid = item.getAid();
                                    if (aid == null) {
                                        aid = "";
                                    }
                                    Boxing.boxBoolean(c0lmc.E71(new C0LO7(CollectionsKt__CollectionsJVMKt.listOf(aid))));
                                }
                            } else {
                                interfaceC1659530tB6.feedDataContext().LJIIJ(item.getAid(), "none");
                            }
                            Map<String, C1697700uAf> map = C1697690uAe.LIZ;
                            C1697690uAe.LIZJ(this.this$0.getEventType(), this.this$0.getCurrentAweme(), this.$prevIndex);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
