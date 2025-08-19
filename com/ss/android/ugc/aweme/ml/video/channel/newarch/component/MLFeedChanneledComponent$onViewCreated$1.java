package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C21331418Td;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.data.DataProcessManager;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.component.MLFeedChanneledComponent$onViewCreated$1", f = "MLFeedChanneledComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MLFeedChanneledComponent$onViewCreated$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MLFeedChanneledComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLFeedChanneledComponent$onViewCreated$1(MLFeedChanneledComponent mLFeedChanneledComponent, Continuation<? super MLFeedChanneledComponent$onViewCreated$1> continuation) {
        super(2, continuation);
        this.this$0 = mLFeedChanneledComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MLFeedChanneledComponent$onViewCreated$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Unit unit;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            MLFeedChanneledComponent mLFeedChanneledComponent = this.this$0;
            try {
                List<Aweme> listLJJIIJZLJL = mLFeedChanneledComponent.LJJIIJZLJL();
                if (listLJJIIJZLJL != null) {
                    C21331418Td.LIZ("1009FeedChanneled 3.channeledData 上屏: ", listLJJIIJZLJL);
                    DataProcessManager.LIZIZ(listLJJIIJZLJL);
                    mLFeedChanneledComponent.LJIILIIL().getDataContext().LJIILIIL(CollectionsKt___CollectionsKt.toMutableList((Collection) listLJJIIJZLJL), true, false);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.new9.com3.MLFeedChanneledComponent$onViewCreated$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
