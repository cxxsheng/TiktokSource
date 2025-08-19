package com.ss.android.ugc.aweme.playlet.cinema;

import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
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
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.cinema.PlayletCinemaFragment$initRefreshView$1$3", f = "PlayletCinemaFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PlayletCinemaFragment$initRefreshView$1$3 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DoubleBallSwipeRefreshLayout $this_run;
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ PlayletCinemaFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletCinemaFragment$initRefreshView$1$3(PlayletCinemaFragment playletCinemaFragment, DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout, Continuation<? super PlayletCinemaFragment$initRefreshView$1$3> continuation) {
        super(2, continuation);
        this.this$0 = playletCinemaFragment;
        this.$this_run = doubleBallSwipeRefreshLayout;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PlayletCinemaFragment$initRefreshView$1$3 playletCinemaFragment$initRefreshView$1$3 = new PlayletCinemaFragment$initRefreshView$1$3(this.this$0, this.$this_run, continuation);
        playletCinemaFragment$initRefreshView$1$3.Z$0 = ((Boolean) obj).booleanValue();
        return playletCinemaFragment$initRefreshView$1$3;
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
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z = this.Z$0;
            if (Intrinsics.areEqual(this.this$0.CV().e.getValue(), Boxing.boxBoolean(true))) {
                this.$this_run.setRefreshing(z);
            }
            if (!z && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null) {
                bottomTabAbility.p40("HOME", false);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
