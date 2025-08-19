package com.ss.android.ugc.aweme.feed.alien_card.real_time;

import com.ss.android.ugc.aweme.feed.alien_card.real_time.AlienCardTemplateRefreshMessage;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.alien_card.real_time.AlienCardTemplateLongConnector$onAppEnterForeground$1", f = "AlienCardTemplateLongConnector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes28.dex */
public final class AlienCardTemplateLongConnector$onAppEnterForeground$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ AlienCardTemplateLongConnector this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlienCardTemplateLongConnector$onAppEnterForeground$1(AlienCardTemplateLongConnector alienCardTemplateLongConnector, Continuation<? super AlienCardTemplateLongConnector$onAppEnterForeground$1> continuation) {
        super(2, continuation);
        this.this$0 = alienCardTemplateLongConnector;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AlienCardTemplateLongConnector$onAppEnterForeground$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List<Aweme> listLJFF = this.this$0.LJFF();
            this.this$0.LJI("enter_front", listLJFF);
            AlienCardTemplateLongConnector alienCardTemplateLongConnector = this.this$0;
            for (Aweme aweme : listLJFF) {
                Function2<? super AlienCardTemplateRefreshMessage, ? super Aweme, Unit> function2 = alienCardTemplateLongConnector.LIZIZ;
                AlienCardTemplateRefreshMessage alienCardTemplateRefreshMessage = new AlienCardTemplateRefreshMessage();
                FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
                if (feedEventCardInfo != null) {
                    str = feedEventCardInfo.businessId;
                } else {
                    str = null;
                }
                alienCardTemplateRefreshMessage.LIZJ = str;
                AlienCardTemplateRefreshMessage.NotifyType notifyType = AlienCardTemplateRefreshMessage.NotifyType.REFRESH;
                Intrinsics.checkNotNullParameter(notifyType, "<set-?>");
                alienCardTemplateRefreshMessage.LIZIZ = notifyType;
                alienCardTemplateRefreshMessage.LJFF = true;
                function2.invoke(alienCardTemplateRefreshMessage, aweme);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
