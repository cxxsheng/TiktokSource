package com.bytedance.ies.popviewmanager.force;

import X.C19527511Li;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.popviewmanager.MobHelper;
import java.lang.reflect.Method;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

@DebugMetadata(c = "com.bytedance.ies.popviewmanager.force.CForcePopViewManagerTask$showPopView$2", f = "CForcePopViewManagerTask.kt", i = {}, l = {179}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class CForcePopViewManagerTask$showPopView$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Object $popView;
    public int label;
    public final /* synthetic */ CForcePopViewManagerTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CForcePopViewManagerTask$showPopView$2(CForcePopViewManagerTask cForcePopViewManagerTask, Object obj, Continuation<? super CForcePopViewManagerTask$showPopView$2> continuation) {
        super(2, continuation);
        this.this$0 = cForcePopViewManagerTask;
        this.$popView = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CForcePopViewManagerTask$showPopView$2(this.this$0, this.$popView, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.ies.popviewmanager.force.CForcePopViewManagerTask$showPopView$2$1", f = "CForcePopViewManagerTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.popviewmanager.force.CForcePopViewManagerTask$showPopView$2$1, reason: invalid class name */
    /* loaded from: classes35.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Object $popView;
        public int label;
        public final /* synthetic */ CForcePopViewManagerTask this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CForcePopViewManagerTask cForcePopViewManagerTask, Object obj, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = cForcePopViewManagerTask;
            this.$popView = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$popView, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            View view;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Method method = CForcePopViewManagerTask.k;
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
                if (method != null) {
                    objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.this$0.g, new Object[]{this.$popView});
                }
                if ((objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof View) && (view = (View) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke) != null) {
                    CForcePopViewManagerTask cForcePopViewManagerTask = this.this$0;
                    CForcePopViewManagerTask.LIZ(cForcePopViewManagerTask.b, cForcePopViewManagerTask.i, this.$popView);
                    this.this$0.LIZIZ(view);
                } else {
                    C19527511Li.LIZ(new ALambdaS870S0100000_39(this.this$0, 434));
                    MobHelper mobHelper = MobHelper.LIZ;
                    CForcePopViewManagerTask cForcePopViewManagerTask2 = this.this$0;
                    String str = cForcePopViewManagerTask2.i;
                    String str2 = cForcePopViewManagerTask2.h;
                    mobHelper.getClass();
                    MobHelper.LJFF(0, str, str2);
                    this.this$0.g.getStateWrapper().LIZJ();
                }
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
            long millis = TimeUnit.MILLISECONDS.toMillis(50L);
            this.label = 1;
            if (DelayKt.delay(millis, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        BuildersKt__Builders_commonKt.launch$default(this.this$0.e, Dispatchers.getMain(), null, new AnonymousClass1(this.this$0, this.$popView, null), 2, null);
        return Unit.INSTANCE;
    }
}
