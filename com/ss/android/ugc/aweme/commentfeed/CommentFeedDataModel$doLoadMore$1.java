package com.ss.android.ugc.aweme.commentfeed;

import X.C0BE3;
import X.C0FDI;
import X.C1036530cyG;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commentfeed.CommentFeedDataModel$doLoadMore$1", f = "CommentFeedDataModel.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class CommentFeedDataModel$doLoadMore$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ CommentFeedDataModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentFeedDataModel$doLoadMore$1(CommentFeedDataModel commentFeedDataModel, Continuation<? super CommentFeedDataModel$doLoadMore$1> continuation) {
        super(2, continuation);
        this.this$0 = commentFeedDataModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommentFeedDataModel$doLoadMore$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C0FDI<Aweme> c0fdi;
        List list;
        Integer numBoxInt;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            CommentFeedDataModel$doLoadMore$1$result$1 commentFeedDataModel$doLoadMore$1$result$1 = new CommentFeedDataModel$doLoadMore$1$result$1(this.this$0, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, commentFeedDataModel$doLoadMore$1$result$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        final List result = (List) obj;
        CommentFeedDataModel commentFeedDataModel = this.this$0;
        commentFeedDataModel.getClass();
        C1036530cyG c1036530cyGLIZ = C0BE3.LIZ(commentFeedDataModel.LIZIZ);
        if (c1036530cyGLIZ != null && (c0fdi = c1036530cyGLIZ.p) != null && (list = (List) c0fdi.getValue()) != null && (numBoxInt = Boxing.boxInt(list.size())) != null) {
            numBoxInt.intValue();
            CommentFeedDataModel commentFeedDataModel2 = this.this$0;
            commentFeedDataModel2.getClass();
            final C1036530cyG c1036530cyGLIZ2 = C0BE3.LIZ(commentFeedDataModel2.LIZIZ);
            if (c1036530cyGLIZ2 != null) {
                final int iIntValue = numBoxInt.intValue();
                Intrinsics.checkNotNullParameter(result, "result");
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "CommentFeedViewModel_insertedData");
                transmitHandler.post(new Runnable() { // from class: X.0FDH
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0FDI<Aweme> c0fdi2 = c1036530cyGLIZ2.p;
                        List<Aweme> data = result;
                        c0fdi2.getClass();
                        Intrinsics.checkNotNullParameter(data, "data");
                        c0fdi2.a.addAll(data);
                        c0fdi2.postValue(c0fdi2.a);
                        C1035890cxE c1035890cxE = c1036530cyGLIZ2.a;
                        if (c1035890cxE != null) {
                            c1035890cxE.notifyItemInserted(iIntValue);
                        }
                    }
                });
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
