package com.ss.android.ugc.aweme.ml.video.channel.component.refresh;

import X.C1686390tsQ;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.component.refresh.RefreshComponent$initRefreshView$1$3", f = "RefreshComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes36.dex */
public final class RefreshComponent$initRefreshView$1$3 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DoubleBallSwipeRefreshLayout $this_run;
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ RefreshComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefreshComponent$initRefreshView$1$3(RefreshComponent refreshComponent, DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout, Continuation<? super RefreshComponent$initRefreshView$1$3> continuation) {
        super(2, continuation);
        this.this$0 = refreshComponent;
        this.$this_run = doubleBallSwipeRefreshLayout;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RefreshComponent$initRefreshView$1$3 refreshComponent$initRefreshView$1$3 = new RefreshComponent$initRefreshView$1$3(this.this$0, this.$this_run, continuation);
        refreshComponent$initRefreshView$1$3.Z$0 = ((Boolean) obj).booleanValue();
        return refreshComponent$initRefreshView$1$3;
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
        RecyclerView recyclerView;
        SmartRefreshLayout smartRefreshLayout;
        RecyclerView recyclerView2;
        SmartRefreshLayout smartRefreshLayout2;
        QArchLiveData<Boolean> qArchLiveData;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z = this.Z$0;
            C1686390tsQ c1686390tsQLIZJ = this.this$0.LIZJ();
            if (c1686390tsQLIZJ != null && (qArchLiveData = c1686390tsQLIZJ.k) != null) {
                qArchLiveData.setValue(Boxing.boxBoolean(z));
            }
            RefreshState state = null;
            if (this.this$0.LJIIIIZZ().bl1() == MLVideoChannelType.ORIGIN) {
                this.$this_run.setRefreshing(z);
                if (!z) {
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null) {
                        bottomTabAbility.p40("HOME", false);
                    }
                } else {
                    C2Feed c2FeedLIZLLL = this.this$0.LIZLLL();
                    if (c2FeedLIZLLL != null && (smartRefreshLayout2 = c2FeedLIZLLL.f) != null) {
                        state = smartRefreshLayout2.getState();
                    }
                    if (state != RefreshState.None) {
                        this.this$0.c = true;
                    } else {
                        C2Feed c2FeedLIZLLL2 = this.this$0.LIZLLL();
                        if (c2FeedLIZLLL2 != null && (recyclerView2 = c2FeedLIZLLL2.getRecyclerView()) != null) {
                            recyclerView2.scrollToPosition(0);
                        }
                    }
                }
            } else if (this.this$0.LJIIIIZZ().bl1() == MLVideoChannelType.PAD_LONG_VIDEO_MAIN_PAGE) {
                this.$this_run.setRefreshing(z);
                if (!z) {
                    IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility2 != null) {
                        bottomTabAbility2.p40("HOME", false);
                    }
                } else {
                    C2Feed c2FeedLIZLLL3 = this.this$0.LIZLLL();
                    if (c2FeedLIZLLL3 != null && (smartRefreshLayout = c2FeedLIZLLL3.f) != null) {
                        state = smartRefreshLayout.getState();
                    }
                    if (state != RefreshState.None) {
                        this.this$0.c = true;
                    } else {
                        C2Feed c2FeedLIZLLL4 = this.this$0.LIZLLL();
                        if (c2FeedLIZLLL4 != null && (recyclerView = c2FeedLIZLLL4.getRecyclerView()) != null) {
                            recyclerView.scrollToPosition(0);
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
