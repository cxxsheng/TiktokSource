package com.ss.android.ugc.aweme.fund.redpacket.panel;

import X.C23435090c;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.caijing.sdk.biz.redpacket.CJRedPacketAPI;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.fund.redpacket.panel.RedPacketDetailPanel$showAllCover$1", f = "RedPacketDetailPanel.kt", i = {}, l = {360}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes42.dex */
public final class RedPacketDetailPanel$showAllCover$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ RedPacketDetailPanel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketDetailPanel$showAllCover$1(RedPacketDetailPanel redPacketDetailPanel, Continuation<? super RedPacketDetailPanel$showAllCover$1> continuation) {
        super(2, continuation);
        this.this$0 = redPacketDetailPanel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RedPacketDetailPanel$showAllCover$1(this.this$0, continuation);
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
            ValueAnimator valueAnimatorLJJIIZI = RedPacketDetailPanel.LJJIIZI(540, this.this$0.LJJI());
            if (valueAnimatorLJJIIZI != null) {
                valueAnimatorLJJIIZI.start();
            }
            ValueAnimator valueAnimatorLJJIIZI2 = RedPacketDetailPanel.LJJIIZI(80, (View) this.this$0.g.getValue());
            if (valueAnimatorLJJIIZI2 != null) {
                valueAnimatorLJJIIZI2.start();
            }
            ValueAnimator valueAnimatorLJJIIZI3 = RedPacketDetailPanel.LJJIIZI(LivePhotoEditExperiments.DEFAULT, this.this$0.LJJII());
            if (valueAnimatorLJJIIZI3 != null) {
                valueAnimatorLJJIIZI3.start();
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.this$0.r.getValue(), "translationY", 0.0f, TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
            this.label = 1;
            if (C23435090c.LJ(objectAnimatorOfFloat, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        RedPacketDetailPanel redPacketDetailPanel = this.this$0;
        if (redPacketDetailPanel.W) {
            CJRedPacketAPI.b.fadeInOrOutAnimation((View) redPacketDetailPanel.x.getValue(), true, this.this$0.a, null, 300L);
        }
        return Unit.INSTANCE;
    }
}
