package com.ss.android.ugc.aweme.feed.alien_card.template.component;

import X.C1674220tYn;
import X.C1675550taw;
import X.C1675600tb1;
import X.C1678330tfQ;
import X.InterfaceC1659530tB6;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.aliencard.AlienCardViewHolder;
import com.ss.android.ugc.aweme.feed.alien_card.real_time.AlienCardTemplateRealTimeApi;
import com.ss.android.ugc.aweme.feed.alien_card.real_time.AlienCardTemplateRefreshMessage;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.alien_card.template.component.AlienCardTemplateComponent$onReceiveLongConnectMsg$1", f = "AlienCardTemplateComponent.kt", i = {}, l = {885, 887}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes28.dex */
public final class AlienCardTemplateComponent$onReceiveLongConnectMsg$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ AlienCardTemplateRefreshMessage $msg;
    public int label;
    public final /* synthetic */ AlienCardTemplateComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlienCardTemplateComponent$onReceiveLongConnectMsg$1(AlienCardTemplateComponent alienCardTemplateComponent, AlienCardTemplateRefreshMessage alienCardTemplateRefreshMessage, Aweme aweme, Continuation<? super AlienCardTemplateComponent$onReceiveLongConnectMsg$1> continuation) {
        super(2, continuation);
        this.this$0 = alienCardTemplateComponent;
        this.$msg = alienCardTemplateRefreshMessage;
        this.$aweme = aweme;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AlienCardTemplateComponent$onReceiveLongConnectMsg$1(this.this$0, this.$msg, this.$aweme, continuation);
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
            AlienCardTemplateRealTimeApi alienCardTemplateRealTimeApi = AlienCardTemplateRealTimeApi.LIZ;
            String eventType = this.this$0.getEventType();
            AlienCardTemplateRefreshMessage alienCardTemplateRefreshMessage = this.$msg;
            Aweme aweme = this.$aweme;
            this.label = 1;
            obj = alienCardTemplateRealTimeApi.LIZ(eventType, alienCardTemplateRefreshMessage, aweme, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Aweme aweme2 = (Aweme) obj;
        if (aweme2 != null) {
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$msg, aweme2, null);
            this.label = 2;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            C1678330tfQ.LIZ(this.this$0.getEventType(), this.$aweme, this.$msg, "response_null");
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.alien_card.template.component.AlienCardTemplateComponent$onReceiveLongConnectMsg$1$1", f = "AlienCardTemplateComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.alien_card.template.component.AlienCardTemplateComponent$onReceiveLongConnectMsg$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Aweme $card;
        public final /* synthetic */ AlienCardTemplateRefreshMessage $msg;
        public int label;
        public final /* synthetic */ AlienCardTemplateComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AlienCardTemplateComponent alienCardTemplateComponent, AlienCardTemplateRefreshMessage alienCardTemplateRefreshMessage, Aweme aweme, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = alienCardTemplateComponent;
            this.$msg = alienCardTemplateRefreshMessage;
            this.$card = aweme;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$msg, this.$card, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                C1674220tYn c1674220tYn = C1674220tYn.LIZ;
                InterfaceC1659530tB6 feedContext = this.this$0.a;
                AlienCardTemplateRefreshMessage msg = this.$msg;
                Aweme card = this.$card;
                c1674220tYn.getClass();
                Intrinsics.checkNotNullParameter(feedContext, "feedContext");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(card, "card");
                String aid = card.getAid();
                if (aid != null && aid.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                String eventType = null;
                if (z) {
                    C1675600tb1.LJIILJJIL(null, "onGetUpdatedCard but cardId is null", "homepage_hot");
                } else {
                    int awemePosition = feedContext.feedDataContext().getAwemePosition(aid);
                    if (awemePosition < 0) {
                        Set<String> set = C1675600tb1.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onGetUpdatedCard but cardIdx: ");
                        sb.append(awemePosition);
                        sb.append(" < 0, cardId: ");
                        sb.append(aid);
                        C1675600tb1.LJIILJJIL(null, StringBuilderCache.release(sb), "homepage_hot");
                    } else {
                        int currentPosition = feedContext.feedDataContext().getCurrentPosition();
                        IFeedViewHolder viewHolderByAwemeId = feedContext.getViewHolderByAwemeId(aid);
                        if (viewHolderByAwemeId instanceof AlienCardViewHolder) {
                            Set<String> set2 = C1675600tb1.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onGetUpdatedCard ");
                            sb2.append(card.getAid());
                            sb2.append(" send serverDataDidUpdate event to Fe, curPosition: ");
                            sb2.append(currentPosition);
                            C1675600tb1.LJIILJJIL(null, StringBuilderCache.release(sb2), "homepage_hot");
                            ((AlienCardViewHolder) viewHolderByAwemeId).LJLLI("serverDataDidUpdate", null);
                            FeedParam paramP = feedContext.getParamP();
                            if (paramP != null) {
                                eventType = paramP.getEventType();
                            }
                            C1678330tfQ.LIZ(eventType, card, msg, "update_on_screen");
                        } else {
                            feedContext.feedDataContext().LJIILJJIL("none", card, awemePosition);
                            C1675550taw.LIZ.getClass();
                            C1675550taw.LIZIZ = card;
                            Set<String> set3 = C1675600tb1.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("onGetUpdatedCard ");
                            sb3.append(card.getAid());
                            sb3.append(" replace it, curPosition: ");
                            sb3.append(currentPosition);
                            sb3.append(", cardIdx: ");
                            sb3.append(awemePosition);
                            C1675600tb1.LJIILJJIL(null, StringBuilderCache.release(sb3), "homepage_hot");
                            FeedParam paramP2 = feedContext.getParamP();
                            if (paramP2 != null) {
                                eventType = paramP2.getEventType();
                            }
                            C1678330tfQ.LIZ(eventType, card, msg, "replace_off_screen");
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
