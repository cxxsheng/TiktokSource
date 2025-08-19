package com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble;

import X.C1004420c8T;
import X.C1005130c9c;
import X.C112J;
import X.C112K;
import X.C983070ba2;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.trigger.NearbyGeneralBubbleTrigger;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleAction;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager$triggerBubble$2", f = "NearbyGeneralBubbleManager.kt", i = {}, l = {BuildConfig.VERSION_CODE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class NearbyGeneralBubbleManager$triggerBubble$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentActivity $activity;
    public final /* synthetic */ NearbyGeneralBubbleStruct $canTriggerBubble;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyGeneralBubbleManager$triggerBubble$2(NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct, FragmentActivity fragmentActivity, Continuation<? super NearbyGeneralBubbleManager$triggerBubble$2> continuation) {
        super(2, continuation);
        this.$canTriggerBubble = nearbyGeneralBubbleStruct;
        this.$activity = fragmentActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyGeneralBubbleManager$triggerBubble$2(this.$canTriggerBubble, this.$activity, continuation);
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
            Integer bubbleAction = this.$canTriggerBubble.getBubbleAction();
            int value = NearbyGeneralBubbleAction.ACTION_SHOW_DOT.getValue();
            if (bubbleAction != null && bubbleAction.intValue() == value) {
                NearbyGeneralDotManager nearbyGeneralDotManager = NearbyGeneralDotManager.a;
                NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = this.$canTriggerBubble;
                C1005130c9c c1005130c9c = C1005130c9c.LIZIZ;
                this.label = 1;
                obj = nearbyGeneralDotManager.LJFF(nearbyGeneralBubbleStruct, false, c1005130c9c, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                ((C1004420c8T) ViewModelProviders.of(this.$activity).get(C1004420c8T.class)).g = this.$canTriggerBubble;
                C112K c112k = C112J.LIZJ;
                FragmentActivity fragmentActivity = this.$activity;
                PopViewManager.LJIIJJI(C112K.LIZ(c112k, fragmentActivity, fragmentActivity), NearbyGeneralBubbleTrigger.LIZ);
                return Unit.INSTANCE;
            }
        }
        if (((Boolean) obj).booleanValue()) {
            Object obj2 = C983070ba2.LIZ;
            C983070ba2.LIZ(this.$canTriggerBubble.getFreqKeyArray());
            NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
            Context applicationContext = this.$activity.getApplicationContext();
            NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct2 = this.$canTriggerBubble;
            NearbyGeneralBubbleManager.LJJI(applicationContext, nearbyGeneralBubbleStruct2, nearbyGeneralBubbleStruct2.getExposeUploadType());
        }
        return Unit.INSTANCE;
    }
}
