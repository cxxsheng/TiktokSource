package com.ss.android.ugc.aweme.lvideo.videotask.common;

import X.C832390WeI;
import android.app.Activity;
import androidx.activity.ComponentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lvideo.videotask.down.LVTVideoTaskActivityVM;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.videotask.common.LVTVideoTaskDelegate$activityChange$1", f = "LVTVideoTaskDelegate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class LVTVideoTaskDelegate$activityChange$1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ComponentActivity $activity;
    public final /* synthetic */ LVTVideoTaskActivityVM $vm;
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ LVTVideoTaskDelegate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVTVideoTaskDelegate$activityChange$1(LVTVideoTaskDelegate lVTVideoTaskDelegate, ComponentActivity componentActivity, LVTVideoTaskActivityVM lVTVideoTaskActivityVM, Continuation<? super LVTVideoTaskDelegate$activityChange$1> continuation) {
        super(2, continuation);
        this.this$0 = lVTVideoTaskDelegate;
        this.$activity = componentActivity;
        this.$vm = lVTVideoTaskActivityVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LVTVideoTaskDelegate$activityChange$1 lVTVideoTaskDelegate$activityChange$1 = new LVTVideoTaskDelegate$activityChange$1(this.this$0, this.$activity, this.$vm, continuation);
        lVTVideoTaskDelegate$activityChange$1.Z$0 = ((Boolean) obj).booleanValue();
        return lVTVideoTaskDelegate$activityChange$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.videotask.common.LVTVideoTaskDelegate$activityChange$1$1", f = "LVTVideoTaskDelegate.kt", i = {}, l = {171}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.lvideo.videotask.common.LVTVideoTaskDelegate$activityChange$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ ComponentActivity $activity;
        public final /* synthetic */ boolean $it;
        public final /* synthetic */ LVTVideoTaskActivityVM $vm;
        public int label;
        public final /* synthetic */ LVTVideoTaskDelegate this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LVTVideoTaskDelegate lVTVideoTaskDelegate, LVTVideoTaskActivityVM lVTVideoTaskActivityVM, ComponentActivity componentActivity, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = lVTVideoTaskDelegate;
            this.$vm = lVTVideoTaskActivityVM;
            this.$activity = componentActivity;
            this.$it = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$vm, this.$activity, this.$it, continuation);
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
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                LVTVideoTaskDelegate lVTVideoTaskDelegate = this.this$0;
                lVTVideoTaskDelegate.d = this.$vm.d;
                MutableSharedFlow<Pair<Activity, Boolean>> mutableSharedFlow = lVTVideoTaskDelegate.g;
                Pair<Activity, Boolean> pair = TuplesKt.to(this.$activity, Boxing.boxBoolean(this.$it));
                this.label = 1;
                if (mutableSharedFlow.emit(pair, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C832390WeI c832390WeI = this.this$0.a.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append('(');
            sb.append(this.$activity);
            sb.append(")scene change ");
            sb.append(this.$it);
            sb.append(" emitted");
            c832390WeI.log(StringBuilderCache.release(sb), null);
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z = this.Z$0;
            C832390WeI c832390WeI = this.this$0.a.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append('(');
            sb.append(this.$activity);
            sb.append(")scene change ");
            sb.append(z);
            sb.append(", delegate=");
            sb.append(this.this$0);
            c832390WeI.log(StringBuilderCache.release(sb), null);
            LVTVideoTaskDelegate lVTVideoTaskDelegate = this.this$0;
            BuildersKt__Builders_commonKt.launch$default(lVTVideoTaskDelegate.c, null, null, new AnonymousClass1(lVTVideoTaskDelegate, this.$vm, this.$activity, z, null), 3, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
