package com.bytedance.locallife.aweme.groupon.container.impl.refresh.interceptors;

import X.AbstractC972300bIf;
import X.C370490EXs;
import X.C972280bId;
import X.C972460bIv;
import X.C973600bKl;
import X.C989900bl3;
import X.C993790brK;
import X.InterfaceC973680bKt;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.GrouponRefreshEngine;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class HideComponentsInterceptor extends AbstractC972300bIf {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HideComponentsInterceptor(InterfaceC973680bKt interfaceC973680bKt, C973600bKl event, C972280bId c972280bId) {
        super(interfaceC973680bKt, event, c972280bId);
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.AbstractC972300bIf
    public final Object LIZ(GrouponRefreshEngine grouponRefreshEngine, C972460bIv c972460bIv, Continuation<? super C370490EXs> continuation) {
        InterfaceC973680bKt interfaceC973680bKt;
        NearbyContainerViewModel nearbyContainerViewModelLJII;
        MutableLiveData<Integer> hideGuideUp;
        C993790brK c993790brKLJIIL;
        InterfaceC973680bKt interfaceC973680bKt2;
        NearbyContainerViewModel nearbyContainerViewModelLJII2;
        MutableLiveData<Boolean> hideLiveWindow;
        if (c972460bIv != null) {
            C972460bIv.LIZ(c972460bIv, "HideComponentsInterceptor");
        }
        if (this.LIZIZ.LIZIZ.scroll2Top() && (interfaceC973680bKt2 = this.LIZ) != null && (nearbyContainerViewModelLJII2 = interfaceC973680bKt2.LJII()) != null && (hideLiveWindow = nearbyContainerViewModelLJII2.getHideLiveWindow()) != null) {
            hideLiveWindow.postValue(Boxing.boxBoolean(true));
        }
        if (this.LIZIZ.LIZIZ.setLiveWindowConsumed() && (c993790brKLJIIL = C989900bl3.LJIIL(grouponRefreshEngine.LIZ)) != null) {
            c993790brKLJIIL.LJJJJJ = true;
        }
        if (this.LIZIZ.LIZIZ.hideGuideUp() && (interfaceC973680bKt = this.LIZ) != null && (nearbyContainerViewModelLJII = interfaceC973680bKt.LJII()) != null && (hideGuideUp = nearbyContainerViewModelLJII.getHideGuideUp()) != null) {
            hideGuideUp.postValue(Boxing.boxInt(5));
        }
        if (this.LIZIZ.LIZIZ.hideBackFloat()) {
            NoticeSessionUtilsKt.runOnMain(this, new ALambdaS854S0100000_23(this, NitaOptAB.OPEN_ALL));
            return null;
        }
        return null;
    }
}
