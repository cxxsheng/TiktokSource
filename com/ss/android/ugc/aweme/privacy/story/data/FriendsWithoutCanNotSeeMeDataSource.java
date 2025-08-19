package com.ss.android.ugc.aweme.privacy.story.data;

import Y.AConsumerS92S0100000_4;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.privacy.commonpanel.CommonPanelApiManager;
import com.ss.android.ugc.aweme.privacy.model.DataSource;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes45.dex */
public final class FriendsWithoutCanNotSeeMeDataSource implements DataSource {
    @Override // com.ss.android.ugc.aweme.privacy.model.DataSource
    public final Object loadData(Continuation<? super List<? extends IMUser>> continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new AnonymousClass2(null), continuation);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.privacy.story.data.FriendsWithoutCanNotSeeMeDataSource$loadData$2", f = "FriendsWithoutCanNotSeeMeDataSource.kt", i = {0}, l = {53}, m = "invokeSuspend", n = {"friends"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.privacy.story.data.FriendsWithoutCanNotSeeMeDataSource$loadData$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends IMUser>>, Object> {
        public Object L$0;
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends IMUser>> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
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
                List<IMUser> listLJJLIIJ = IMProxy.get().getContactService().LJJLIIJ("FriendsWithoutCanNotSeeMeDataSource-loadData");
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listLJJLIIJ) {
                    if (!Intrinsics.areEqual(((IMUser) obj2).getUid(), AccountProxyService.userService().getCurUserId())) {
                        arrayList.add(obj2);
                    }
                }
                List<IMUser> listLIZ = FriendsDataSourceKt.LIZ(arrayList);
                this.L$0 = listLIZ;
                this.label = 1;
                final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                cancellableContinuationImpl.initCancellability();
                cancellableContinuationImpl.invokeOnCancellation(new ALambdaS888S0100000_4(CommonPanelApiManager.LIZLLL().subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS477S0200000_4((CancellableContinuation) cancellableContinuationImpl, (CancellableContinuation<? super List<? extends IMUser>>) listLIZ, (List<? extends IMUser>) 105), 37), new AConsumerS92S0100000_4((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.privacy.story.data.FriendsWithoutCanNotSeeMeDataSource$loadData$2$1$disposable$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        Throwable th2 = th;
                        CancellableContinuation<List<? extends IMUser>> cancellableContinuation = cancellableContinuationImpl;
                        Intrinsics.checkNotNull(th2);
                        Object objCreateFailure = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure);
                        cancellableContinuation.resumeWith(objCreateFailure);
                        return Unit.INSTANCE;
                    }
                }, 37)), 652));
                obj = cancellableContinuationImpl.getResult();
                if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }
}
