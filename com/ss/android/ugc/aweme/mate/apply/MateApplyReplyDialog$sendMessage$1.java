package com.ss.android.ugc.aweme.mate.apply;

import X.C376280EiN;
import X.C378130ElM;
import X.C378970Emi;
import X.C393700FOz;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.mate.apply.MateApplyReplyDialog$sendMessage$1$2$2;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.RelationLog;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.apply.MateApplyReplyDialog$sendMessage$1", f = "MateApplyReplyDialog.kt", i = {}, l = {168}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateApplyReplyDialog$sendMessage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $content;
    public final /* synthetic */ String $mateApplyId;
    public final /* synthetic */ C376280EiN $message;
    public int label;
    public final /* synthetic */ C393700FOz this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateApplyReplyDialog$sendMessage$1(String str, String str2, C393700FOz c393700FOz, C376280EiN c376280EiN, Continuation<? super MateApplyReplyDialog$sendMessage$1> continuation) {
        super(2, continuation);
        this.$mateApplyId = str;
        this.$content = str2;
        this.this$0 = c393700FOz;
        this.$message = c376280EiN;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateApplyReplyDialog$sendMessage$1(this.$mateApplyId, this.$content, this.this$0, this.$message, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.mate.apply.MateApplyReplyDialog$sendMessage$1$1", f = "MateApplyReplyDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.mate.apply.MateApplyReplyDialog$sendMessage$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function3<FlowCollector<? super BaseResponse>, Throwable, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C376280EiN $message;
        public /* synthetic */ Object L$0;
        public /* synthetic */ Object L$1;
        public int label;
        public final /* synthetic */ C393700FOz this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C393700FOz c393700FOz, C376280EiN c376280EiN, Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
            this.this$0 = c393700FOz;
            this.$message = c376280EiN;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super BaseResponse> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$message, continuation);
            anonymousClass1.L$0 = flowCollector;
            anonymousClass1.L$1 = th;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<C376280EiN> listLJI;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = this.L$0;
                Throwable th = (Throwable) this.L$1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("commitReplyMessage error: ");
                sb.append(th.getMessage());
                RelationLog.LIZ("Social_Friends_MateApplyReplyDialog", StringBuilderCache.release(sb));
                C378970Emi c378970Emi = this.this$0.LIZJ;
                if (c378970Emi != null && (listLJI = c378970Emi.LJI()) != null) {
                    Boxing.boxBoolean(listLJI.remove(this.$message));
                }
                MapModeKtxKt.runOnUiThread(obj2, 0L, AFLambdaS297S0000000_1.get$arr$(693));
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
            IMateApplyApi iMateApplyApi = C378130ElM.LIZ;
            String mateApplyId = this.$mateApplyId;
            String message = this.$content;
            Intrinsics.checkNotNullParameter(mateApplyId, "mateApplyId");
            Intrinsics.checkNotNullParameter(message, "message");
            Flow flowM3542catch = FlowKt.m3542catch(FlowKt.flowOn(FlowKt.flow(new MateApplyRepo$commitReplyMessage$1(mateApplyId, message, null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), new AnonymousClass1(this.this$0, this.$message, null));
            final C393700FOz c393700FOz = this.this$0;
            final String str = this.$mateApplyId;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0EZY
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    String uid;
                    RelationLog.i("Social_Friends_MateApplyReplyDialog", "commitReplyMessage success");
                    C378970Emi c378970Emi = c393700FOz.LIZJ;
                    if (c378970Emi != null) {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        User userLJIIIIZZ = c378970Emi.LJIIIIZZ();
                        if (userLJIIIIZZ != null) {
                            uid = userLJIIIIZZ.getUid();
                        } else {
                            uid = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
                        eventMapBuilderNewBuilder.appendParam("relation_tag", C382300Es5.LIZ(c378970Emi.LJIIIIZZ()));
                        eventMapBuilderNewBuilder.appendParam("to_status", C382300Es5.LIZIZ(c378970Emi.LJII()));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("send_request_reply", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mate.apply.MateApplyMobUtils", "com.ss.android.ugc.aweme.mate.apply.MateApplyMobUtils", "sendMateApplyReply", "(Lcom/ss/android/ugc/aweme/mate/apply/MateApplyInfo;)V", "0");
                    }
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new MateApplyReplyDialog$sendMessage$1$2$2(c393700FOz, str, null), continuation);
                    if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return Unit.INSTANCE;
                    }
                    return objWithContext;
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
