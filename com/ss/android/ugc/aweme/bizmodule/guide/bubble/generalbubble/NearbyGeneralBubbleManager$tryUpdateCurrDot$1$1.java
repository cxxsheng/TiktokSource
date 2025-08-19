package com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble;

import X.C1004750c90;
import X.C1005140c9d;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager$tryUpdateCurrDot$1$1", f = "NearbyGeneralBubbleManager.kt", i = {}, l = {249}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class NearbyGeneralBubbleManager$tryUpdateCurrDot$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ NearbyPageType $pageType;
    public final /* synthetic */ NearbyGeneralBubbleStruct $updateBubble;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyGeneralBubbleManager$tryUpdateCurrDot$1$1(NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct, NearbyPageType nearbyPageType, Continuation<? super NearbyGeneralBubbleManager$tryUpdateCurrDot$1$1> continuation) {
        super(2, continuation);
        this.$updateBubble = nearbyGeneralBubbleStruct;
        this.$pageType = nearbyPageType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyGeneralBubbleManager$tryUpdateCurrDot$1$1(this.$updateBubble, this.$pageType, continuation);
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
            NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
            NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = this.$updateBubble;
            NearbyPageType nearbyPageType = this.$pageType;
            C1005140c9d c1005140c9d = C1005140c9d.LIZIZ;
            this.label = 1;
            obj = nearbyGeneralBubbleManager.LJJ(nearbyGeneralBubbleStruct, nearbyPageType, c1005140c9d, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (((Boolean) obj).booleanValue()) {
            NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct2 = this.$updateBubble;
            if (nearbyGeneralBubbleStruct2 != null && nearbyGeneralBubbleStruct2.getRebootRecoverDot() == 1) {
                NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct3 = NearbyDotCacheManager.LIZ;
                NearbyDotCacheManager.LIZIZ(this.$pageType, this.$updateBubble);
            }
            C1004750c90.LIZ(true, this.$updateBubble, "");
            CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", "tryUpdateCurrDot true：updateCurrDotUI");
        } else {
            CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", "tryUpdateCurrDot false：updateCurrDotUI");
        }
        return Unit.INSTANCE;
    }
}
