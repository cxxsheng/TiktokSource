package com.ss.android.ugc.aweme.face2face.v2;

import X.C2331308y4;
import android.content.Context;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel;
import com.ss.android.ugc.aweme.face2face.v2.api.InstantShareRepo;
import com.ss.android.ugc.aweme.face2face.v2.api.model.InstantShareResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel$shareVideo$1", f = "F2FUserViewModel.kt", i = {}, l = {498}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class F2FUserViewModel$shareVideo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $aid;
    public final /* synthetic */ String $uid;
    public int label;
    public final /* synthetic */ F2FUserViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F2FUserViewModel$shareVideo$1(String str, String str2, F2FUserViewModel f2FUserViewModel, Continuation<? super F2FUserViewModel$shareVideo$1> continuation) {
        super(2, continuation);
        this.$aid = str;
        this.$uid = str2;
        this.this$0 = f2FUserViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new F2FUserViewModel$shareVideo$1(this.$aid, this.$uid, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel$shareVideo$1$1", f = "F2FUserViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel$shareVideo$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function3<FlowCollector<? super InstantShareResponse>, Throwable, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $uid;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ F2FUserViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(F2FUserViewModel f2FUserViewModel, String str, Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
            this.this$0 = f2FUserViewModel;
            this.$uid = str;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super InstantShareResponse> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$uid, continuation);
            anonymousClass1.L$0 = th;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String string;
            ApiServerException apiServerException;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Throwable th = (Throwable) this.L$0;
                this.this$0.s.remove(this.$uid);
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                if (!(th instanceof ApiServerException) || (apiServerException = (ApiServerException) th) == null || (string = apiServerException.getErrorMsg()) == null || string.length() <= 0) {
                    string = applicationContext.getString(R.string.__res_0x7f116223);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, applicationContext, string, null, null, 0, false, null, false, 252, null);
                this.this$0.ll1(VideoShareState.SEND_FAILED, this.$uid);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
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
            InstantShareRepo instantShareRepo = InstantShareRepo.LIZ;
            C2331308y4 c2331308y4 = new C2331308y4(this.$aid, this.$uid);
            instantShareRepo.getClass();
            Flow flowM3542catch = FlowKt.m3542catch(InstantShareRepo.LIZIZ(c2331308y4), new AnonymousClass1(this.this$0, this.$uid, null));
            final F2FUserViewModel f2FUserViewModel = this.this$0;
            final String str = this.$uid;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.08y5
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    f2FUserViewModel.s.remove(str);
                    String shareId = ((InstantShareResponse) obj2).getShareId();
                    if (shareId != null) {
                        F2FUserViewModel f2FUserViewModel2 = f2FUserViewModel;
                        f2FUserViewModel2.r.put(str, shareId);
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowM3542catch.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
