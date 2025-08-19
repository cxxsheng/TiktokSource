package com.bytedance.kmp.live.ug.livetab.skylight;

import X.C384370EvQ;
import com.bytedance.kmp.live.bean.base.LiveResponse;
import com.bytedance.kmp.live.bean.live_tab.LiveTabData;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightViewModel$doSkyLightPreLoad$1", f = "LiveTabSkylightViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LiveTabSkylightViewModel$doSkyLightPreLoad$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Map<String, String> $extra;
    public final /* synthetic */ C384370EvQ $refreshInfo;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LiveTabSkylightViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveTabSkylightViewModel$doSkyLightPreLoad$1(LiveTabSkylightViewModel liveTabSkylightViewModel, C384370EvQ c384370EvQ, Map<String, String> map, Continuation<? super LiveTabSkylightViewModel$doSkyLightPreLoad$1> continuation) {
        super(2, continuation);
        this.this$0 = liveTabSkylightViewModel;
        this.$refreshInfo = c384370EvQ;
        this.$extra = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LiveTabSkylightViewModel$doSkyLightPreLoad$1 liveTabSkylightViewModel$doSkyLightPreLoad$1 = new LiveTabSkylightViewModel$doSkyLightPreLoad$1(this.this$0, this.$refreshInfo, this.$extra, continuation);
        liveTabSkylightViewModel$doSkyLightPreLoad$1.L$0 = obj;
        return liveTabSkylightViewModel$doSkyLightPreLoad$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightViewModel$doSkyLightPreLoad$1$1", f = "LiveTabSkylightViewModel.kt", i = {}, l = {410}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightViewModel$doSkyLightPreLoad$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveResponse<LiveTabData>>, Object> {
        public final /* synthetic */ Map<String, String> $extra;
        public final /* synthetic */ C384370EvQ $refreshInfo;
        public int label;
        public final /* synthetic */ LiveTabSkylightViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LiveTabSkylightViewModel liveTabSkylightViewModel, C384370EvQ c384370EvQ, Map<String, String> map, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = liveTabSkylightViewModel;
            this.$refreshInfo = c384370EvQ;
            this.$extra = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$refreshInfo, this.$extra, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveResponse<LiveTabData>> continuation) {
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
                LiveTabSkylightViewModel liveTabSkylightViewModel = this.this$0;
                C384370EvQ c384370EvQ = this.$refreshInfo;
                Map<String, String> map = this.$extra;
                this.label = 1;
                obj = liveTabSkylightViewModel.LJIIZILJ(c384370EvQ, map, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            LiveTabSkylightViewModel liveTabSkylightViewModel = this.this$0;
            liveTabSkylightViewModel.LJIIL = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new AnonymousClass1(liveTabSkylightViewModel, this.$refreshInfo, this.$extra, null), 3, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
