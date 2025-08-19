package com.ss.android.ugc.aweme.fund.redpacket.panel;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.caijing.sdk.biz.redpacket.CJRedPacketAPI;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.fund.redpacket.panel.RedPacketDetailPanel$showPartCover$1", f = "RedPacketDetailPanel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes42.dex */
public final class RedPacketDetailPanel$showPartCover$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ RedPacketDetailPanel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketDetailPanel$showPartCover$1(RedPacketDetailPanel redPacketDetailPanel, Continuation<? super RedPacketDetailPanel$showPartCover$1> continuation) {
        super(2, continuation);
        this.this$0 = redPacketDetailPanel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RedPacketDetailPanel$showPartCover$1(this.this$0, continuation);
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
            ValueAnimator valueAnimatorLJJIIZI = RedPacketDetailPanel.LJJIIZI(this.this$0.f10279X, this.this$0.LJJI());
            if (valueAnimatorLJJIIZI != null) {
                valueAnimatorLJJIIZI.start();
            }
            ValueAnimator valueAnimatorLJJIIZI2 = RedPacketDetailPanel.LJJIIZI(24, (View) this.this$0.g.getValue());
            if (valueAnimatorLJJIIZI2 != null) {
                valueAnimatorLJJIIZI2.start();
            }
            ValueAnimator valueAnimatorLJJIIZI3 = RedPacketDetailPanel.LJJIIZI(this.this$0.f10279X, this.this$0.LJJII());
            if (valueAnimatorLJJIIZI3 != null) {
                valueAnimatorLJJIIZI3.start();
            }
            ObjectAnimator.ofFloat(this.this$0.r.getValue(), "translationY", TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), 0.0f).setDuration(300L).start();
            RedPacketDetailPanel redPacketDetailPanel = this.this$0;
            if (redPacketDetailPanel.W) {
                CJRedPacketAPI.b.fadeInOrOutAnimation((View) redPacketDetailPanel.x.getValue(), false, this.this$0.a, null, 300L);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
