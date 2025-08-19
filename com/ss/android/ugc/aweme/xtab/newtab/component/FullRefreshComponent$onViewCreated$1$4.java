package com.ss.android.ugc.aweme.xtab.newtab.component;

import X.C932210aG0;
import X.C933140aHV;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptSetting;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPreviewPlayerStallFixSetting;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshMethod;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xtab.newtab.component.FullRefreshComponent$onViewCreated$1$4", f = "FullRefreshComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes16.dex */
public final class FullRefreshComponent$onViewCreated$1$4 extends SuspendLambda implements Function3<Boolean, C933140aHV, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ FullRefreshComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullRefreshComponent$onViewCreated$1$4(FullRefreshComponent fullRefreshComponent, Continuation<? super FullRefreshComponent$onViewCreated$1$4> continuation) {
        super(3, continuation);
        this.this$0 = fullRefreshComponent;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, C933140aHV c933140aHV, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), c933140aHV, continuation);
    }

    public final Object invoke(boolean z, C933140aHV c933140aHV, Continuation<? super Unit> continuation) {
        FullRefreshComponent$onViewCreated$1$4 fullRefreshComponent$onViewCreated$1$4 = new FullRefreshComponent$onViewCreated$1$4(this.this$0, continuation);
        fullRefreshComponent$onViewCreated$1$4.Z$0 = z;
        fullRefreshComponent$onViewCreated$1$4.L$0 = c933140aHV;
        return fullRefreshComponent$onViewCreated$1$4.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strName;
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout;
        MutableLiveData<Boolean> mutableLiveData;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z = this.Z$0;
            C933140aHV c933140aHV = (C933140aHV) this.L$0;
            String str = this.this$0.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isRefreshing: ");
            sb.append(z);
            sb.append(", refreshMethod: ");
            RefreshMethod refreshMethod = c933140aHV.LIZ;
            if (refreshMethod != null) {
                strName = refreshMethod.name();
            } else {
                strName = null;
            }
            sb.append(strName);
            ALogger.d(str, StringBuilderCache.release(sb));
            if (c933140aHV.LIZIZ != RefreshType.FULL) {
                return Unit.INSTANCE;
            }
            LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = this.this$0.LIZLLL();
            if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.o) != null) {
                mutableLiveData.setValue(Boxing.boxBoolean(z));
            }
            if (!LiveTabPreviewPlayerStallFixSetting.LIZ() || C932210aG0.LIZLLL()) {
                if (LiveTabPerformanceOptSetting.LIZ(8)) {
                    if (c933140aHV.LIZ != RefreshMethod.REFRESH_AUTO && (doubleBallSwipeRefreshLayout = this.this$0.d) != null) {
                        doubleBallSwipeRefreshLayout.setRefreshing(z);
                    }
                } else {
                    DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2 = this.this$0.d;
                    if (doubleBallSwipeRefreshLayout2 != null) {
                        doubleBallSwipeRefreshLayout2.setRefreshing(z);
                    }
                }
            }
            if (!z) {
                DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout3 = this.this$0.d;
                if (doubleBallSwipeRefreshLayout3 != null) {
                    doubleBallSwipeRefreshLayout3.setRefreshing(z);
                }
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility != null) {
                    bottomTabAbility.p40("HOME", false);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
