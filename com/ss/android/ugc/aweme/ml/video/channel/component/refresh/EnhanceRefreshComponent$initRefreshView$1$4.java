package com.ss.android.ugc.aweme.ml.video.channel.component.refresh;

import X.C1686390tsQ;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.component.refresh.EnhanceRefreshComponent$initRefreshView$1$4", f = "EnhanceRefreshComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes36.dex */
public final class EnhanceRefreshComponent$initRefreshView$1$4 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DoubleBallSwipeRefreshLayout $this_run;
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ EnhanceRefreshComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnhanceRefreshComponent$initRefreshView$1$4(EnhanceRefreshComponent enhanceRefreshComponent, DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout, Continuation<? super EnhanceRefreshComponent$initRefreshView$1$4> continuation) {
        super(2, continuation);
        this.this$0 = enhanceRefreshComponent;
        this.$this_run = doubleBallSwipeRefreshLayout;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EnhanceRefreshComponent$initRefreshView$1$4 enhanceRefreshComponent$initRefreshView$1$4 = new EnhanceRefreshComponent$initRefreshView$1$4(this.this$0, this.$this_run, continuation);
        enhanceRefreshComponent$initRefreshView$1$4.Z$0 = ((Boolean) obj).booleanValue();
        return enhanceRefreshComponent$initRefreshView$1$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IHomeBottomTabAbility bottomTabAbility;
        IHomeBottomTabAbility bottomTabAbility2;
        QArchLiveData<Boolean> qArchLiveData;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z = this.Z$0;
            C1686390tsQ c1686390tsQLIZJ = this.this$0.LIZJ();
            if (c1686390tsQLIZJ != null && (qArchLiveData = c1686390tsQLIZJ.k) != null) {
                qArchLiveData.setValue(Boxing.boxBoolean(z));
            }
            if (this.this$0.LJIIIIZZ().bl1() == MLVideoChannelType.ORIGIN) {
                if (!z && (bottomTabAbility2 = EzHomePage.getBottomTabAbility()) != null) {
                    bottomTabAbility2.p40("HOME", false);
                }
            } else if (this.this$0.LJIIIIZZ().bl1() == MLVideoChannelType.PAD_LONG_VIDEO_MAIN_PAGE) {
                this.$this_run.setRefreshing(z);
                if (!z && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null) {
                    bottomTabAbility.p40("HOME", false);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
