package com.ss.android.ugc.gamora.recorder.aicreation.portrait;

import X.C0GIJ;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C474801mJ;
import X.C676260QXt;
import X.C677850Qbc;
import X.InterfaceC683340QkT;
import android.app.Activity;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi;
import com.ss.android.ugc.aweme.aigc.LoraPortraitChangeEvent;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.gamora.recorder.aicreation.queue.AICreationLoraPreUpload;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.greenrobot.eventbus.EventBus;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitManagerUIComponent$deleteAIPortraitModel$1", f = "LoraPortraitManagerUIPanelComponent.kt", i = {0}, l = {155, 157, 166, 171}, m = "invokeSuspend", n = {"startTime"}, s = {"J$0"})
/* loaded from: classes2.dex */
public final class LoraPortraitManagerUIComponent$deleteAIPortraitModel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public long J$0;
    public int label;
    public final /* synthetic */ LoraPortraitManagerUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoraPortraitManagerUIComponent$deleteAIPortraitModel$1(LoraPortraitManagerUIComponent loraPortraitManagerUIComponent, Continuation<? super LoraPortraitManagerUIComponent$deleteAIPortraitModel$1> continuation) {
        super(2, continuation);
        this.this$0 = loraPortraitManagerUIComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoraPortraitManagerUIComponent$deleteAIPortraitModel$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitManagerUIComponent$deleteAIPortraitModel$1$1", f = "LoraPortraitManagerUIPanelComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitManagerUIComponent$deleteAIPortraitModel$1$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InterfaceC683340QkT>, Object> {
        public int label;
        public final /* synthetic */ LoraPortraitManagerUIComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LoraPortraitManagerUIComponent loraPortraitManagerUIComponent, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = loraPortraitManagerUIComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InterfaceC683340QkT> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, C2274291DtI.LJ(this.this$0));
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitManagerUIComponent$deleteAIPortraitModel$1$2", f = "LoraPortraitManagerUIPanelComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitManagerUIComponent$deleteAIPortraitModel$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ LoraPortraitManagerUIComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(LoraPortraitManagerUIComponent loraPortraitManagerUIComponent, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = loraPortraitManagerUIComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.setState(AFLambdaS362S0000000_9.get$arr$(606));
                LoraPortraitManagerUIComponent loraPortraitManagerUIComponent = this.this$0;
                loraPortraitManagerUIComponent.getClass();
                LoraPortraitChangeEvent.PortraitDeleteEvent portraitDeleteEvent = new LoraPortraitChangeEvent.PortraitDeleteEvent("");
                loraPortraitManagerUIComponent.e.LJI(portraitDeleteEvent);
                EventBus.getDefault().post(portraitDeleteEvent);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitManagerUIComponent$deleteAIPortraitModel$1$3", f = "LoraPortraitManagerUIPanelComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitManagerUIComponent$deleteAIPortraitModel$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ LoraPortraitManagerUIComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(LoraPortraitManagerUIComponent loraPortraitManagerUIComponent, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = loraPortraitManagerUIComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Activity activityLJ = C2274291DtI.LJ(this.this$0);
                C677850Qbc c677850Qbc = new C677850Qbc();
                c677850Qbc.LIZ.LIZ = "删除失败,请重试";
                c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                CreativeStyleToastFactory.LIZ(activityLJ, c677850Qbc).show();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final long jCurrentTimeMillis;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3 && i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            jCurrentTimeMillis = this.J$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            jCurrentTimeMillis = System.currentTimeMillis();
            AICreationLoraRequestApi.Companion companion = AICreationLoraRequestApi.LIZ;
            this.J$0 = jCurrentTimeMillis;
            this.label = 1;
            obj = companion.LIZ(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C474801mJ c474801mJ = (C474801mJ) obj;
        if (c474801mJ == null) {
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 2;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        LoraPortraitManagerUIComponent loraPortraitManagerUIComponent = this.this$0;
        final int iLIZ = c474801mJ.LIZ();
        loraPortraitManagerUIComponent.getClass();
        CreativeMonitorExperiment.LJII("aweme_aigc_lora_delete_model", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitManagerUIComponent$monitorDeleteProfileMode$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                creativeMobEvent.appendParam("status_code", iLIZ);
                creativeMobEvent.appendParam("duration", jCurrentTimeMillis2);
                return Unit.INSTANCE;
            }
        });
        if (c474801mJ.LIZ() == 0) {
            Keva keva = C0GIJ.LIZ;
            String uid = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
            Intrinsics.checkNotNullParameter(uid, "uid");
            C0GIJ.LIZ.erase(uid);
            AICreationLoraPreUpload.LIZ.getClass();
            AICreationLoraPreUpload.LIZ();
            MainCoroutineDispatcher main2 = Dispatchers.getMain();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, null);
            this.label = 3;
            if (BuildersKt.withContext(main2, anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            MainCoroutineDispatcher main3 = Dispatchers.getMain();
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, null);
            this.label = 4;
            if (BuildersKt.withContext(main3, anonymousClass3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
