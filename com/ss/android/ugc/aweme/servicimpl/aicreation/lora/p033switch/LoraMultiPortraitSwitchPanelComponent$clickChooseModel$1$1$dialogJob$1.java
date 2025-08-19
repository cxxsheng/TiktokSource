package com.ss.android.ugc.aweme.servicimpl.aicreation.lora.p033switch;

import X.C1883160yzn;
import X.C2274291DtI;
import X.InterfaceC679930Qey;
import Y.ACListenerS31S1100000_4;
import android.app.Activity;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.lora.switch.LoraMultiPortraitSwitchPanelComponent$clickChooseModel$1$1$dialogJob$1", f = "LoraMultiPortraitSwitchPanelComponent.kt", i = {}, l = {199, CameraPositionSearchWaitTime.DEFAULT}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LoraMultiPortraitSwitchPanelComponent$clickChooseModel$1$1$dialogJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $callbackKey;
    public int label;
    public final /* synthetic */ LoraMultiPortraitSwitchPanelComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoraMultiPortraitSwitchPanelComponent$clickChooseModel$1$1$dialogJob$1(LoraMultiPortraitSwitchPanelComponent loraMultiPortraitSwitchPanelComponent, String str, Continuation<? super LoraMultiPortraitSwitchPanelComponent$clickChooseModel$1$1$dialogJob$1> continuation) {
        super(2, continuation);
        this.this$0 = loraMultiPortraitSwitchPanelComponent;
        this.$callbackKey = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoraMultiPortraitSwitchPanelComponent$clickChooseModel$1$1$dialogJob$1(this.this$0, this.$callbackKey, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.lora.switch.LoraMultiPortraitSwitchPanelComponent$clickChooseModel$1$1$dialogJob$1$1", f = "LoraMultiPortraitSwitchPanelComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.lora.switch.LoraMultiPortraitSwitchPanelComponent$clickChooseModel$1$1$dialogJob$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $callbackKey;
        public int label;
        public final /* synthetic */ LoraMultiPortraitSwitchPanelComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LoraMultiPortraitSwitchPanelComponent loraMultiPortraitSwitchPanelComponent, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = loraMultiPortraitSwitchPanelComponent;
            this.$callbackKey = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$callbackKey, continuation);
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
                LoraMultiPortraitSwitchPanelComponent loraMultiPortraitSwitchPanelComponent = this.this$0;
                Activity activityLJ = C2274291DtI.LJ(loraMultiPortraitSwitchPanelComponent);
                CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                String str = this.$callbackKey;
                LoraMultiPortraitSwitchPanelComponent loraMultiPortraitSwitchPanelComponent2 = this.this$0;
                creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
                C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
                c1883160yzn.LIZJ = "加载中";
                c1883160yzn.LJII = new ACListenerS31S1100000_4(loraMultiPortraitSwitchPanelComponent2, str, 11);
                loraMultiPortraitSwitchPanelComponent.h = CreativeStyleProgressFactory.LIZ(activityLJ, 1804, creativeStyleProgressBuilder);
                InterfaceC679930Qey interfaceC679930Qey = this.this$0.h;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.show();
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
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(500L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$callbackKey, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
