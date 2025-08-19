package com.ss.android.ugc.aweme.bizmodule.guide.bubble.base;

import X.C1005080c9X;
import X.C1021840caZ;
import X.C972480bIx;
import X.InterfaceC1021830caY;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyDotCacheManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBubbleStructBaseTask$showNearbyDot$2", f = "NearbyBubbleStructBaseTask.kt", i = {}, l = {270}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class NearbyBubbleStructBaseTask$showNearbyDot$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ NearbyTabDotInfo $dotInfo;
    public int label;
    public final /* synthetic */ NearbyBubbleStructBaseTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyBubbleStructBaseTask$showNearbyDot$2(NearbyTabDotInfo nearbyTabDotInfo, NearbyBubbleStructBaseTask nearbyBubbleStructBaseTask, Continuation<? super NearbyBubbleStructBaseTask$showNearbyDot$2> continuation) {
        super(2, continuation);
        this.$dotInfo = nearbyTabDotInfo;
        this.this$0 = nearbyBubbleStructBaseTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyBubbleStructBaseTask$showNearbyDot$2(this.$dotInfo, this.this$0, continuation);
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
            InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
            NearbyTabDotInfo nearbyTabDotInfo = this.$dotInfo;
            NearbyPageType nearbyPageTypeLJIIIZ = this.this$0.LJIIIZ();
            C1005080c9X c1005080c9X = new C1005080c9X(this.this$0);
            this.label = 1;
            obj = C1021840caZ.LIZ.pj(nearbyTabDotInfo, nearbyPageTypeLJIIIZ, c1005080c9X, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue == 3) {
            NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = NearbyDotCacheManager.LIZ;
            NearbyDotCacheManager.LIZJ(this.$dotInfo.getNearbyGeneralBubble());
        }
        if (iIntValue != 2 && iIntValue != 3) {
            if (iIntValue != 4) {
                if (iIntValue == 1) {
                    this.$dotInfo.setDotType(0);
                }
                this.this$0.LJIIZILJ();
                NearbyBubbleStructBaseTask nearbyBubbleStructBaseTask = this.this$0;
                NearbyBubbleStruct nearbyBubbleStruct = nearbyBubbleStructBaseTask.d;
                if (nearbyBubbleStruct != null) {
                    nearbyBubbleStruct.nearbyDotInfo = this.$dotInfo;
                }
                C972480bIx c972480bIx = NewNearbyUndertakeManager.Companion;
                NearbyPageType nearbyPageTypeLJIIIZ2 = nearbyBubbleStructBaseTask.LJIIIZ();
                c972480bIx.getClass();
                NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageTypeLJIIIZ2);
                if (newNearbyUndertakeManagerLIZ != null) {
                    newNearbyUndertakeManagerLIZ.setUndertakeParams(this.this$0.d);
                }
                this.this$0.LJIILIIL();
                this.this$0.LJIIJJI(null, true);
            } else {
                return Unit.INSTANCE;
            }
        } else {
            this.this$0.LJIIJJI("reason_dot_not_show_for_frame", false);
        }
        return Unit.INSTANCE;
    }
}
