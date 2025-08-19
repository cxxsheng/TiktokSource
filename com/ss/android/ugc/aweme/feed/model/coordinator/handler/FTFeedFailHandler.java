package com.ss.android.ugc.aweme.feed.model.coordinator.handler;

import X.C1020740cYn;
import X.C1020750cYo;
import X.C1023310ccw;
import X.C1023340ccz;
import X.C1024040ce7;
import X.C1024940cfZ;
import X.C1024980cfd;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import X.InterfaceC410620Fwf;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.performance.gson.FamiliarFeedCollectionTypeAdapterFactory;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.exp.FTTypeAdapterRefreshingStopOptSettings;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.feed.model.coordinator.FTFeedFlowCoordinator;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes17.dex */
public final class FTFeedFailHandler implements InterfaceC1020310cY6<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> {
    public final FTFeedFlowCoordinator feedFlowCoordinator;

    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    public FTFeedFailHandler(FTFeedFlowCoordinator feedFlowCoordinator) {
        Intrinsics.checkNotNullParameter(feedFlowCoordinator, "feedFlowCoordinator");
        this.feedFlowCoordinator = feedFlowCoordinator;
    }

    private final void handleBeforeResult(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9) {
        Long lValueOf = Long.valueOf(SystemClock.elapsedRealtime());
        if (C1024980cfd.LIZIZ || (!C1024980cfd.LIZ && C1024980cfd.LJFF == null)) {
            C1024980cfd.LJFF = lValueOf;
        }
        if (interfaceC1020340cY9.LIZIZ().getListQueryType() == 1) {
            C1024940cfZ.LIZIZ = -1;
        }
        BaseFamiliarModel<InterfaceC1020390cYE> baseFamiliarModelLIZIZ = interfaceC1020340cY9.LIZIZ();
        Set<String> set = C1024040ce7.LIZ;
        baseFamiliarModelLIZIZ.LJLI(C1024040ce7.LIZ(interfaceC1020340cY9.LIZIZ().getData()));
        if (!((Boolean) FTTypeAdapterRefreshingStopOptSettings.LIZ.getValue()).booleanValue()) {
            FamiliarFeedCollectionTypeAdapterFactory.a = false;
        }
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        Unit unit;
        C1023340ccz.LJFF(this, "handle fail");
        handleBeforeResult(interfaceC1020340cY9);
        C1020750cYo<FamiliarFeedList> c1020750cYoRequest = interfaceC1020340cY9.request();
        if (!C1020740cYn.LIZJ(c1020750cYoRequest)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request error: ");
            Exception exc = c1020750cYoRequest.LIZIZ;
            if (exc != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exc);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            sb.append(unit);
            C1023340ccz.LJ(this, StringBuilderCache.release(sb));
            this.feedFlowCoordinator.LIZIZ(new C1023310ccw(interfaceC1020340cY9.LIZIZ().getListQueryType(), false, interfaceC1020340cY9.LIZIZ().LJJJJJ(), interfaceC1020340cY9.LIZIZ().getData(), c1020750cYoRequest.LIZ));
            BaseFamiliarModel<InterfaceC1020390cYE> baseFamiliarModelLIZIZ = interfaceC1020340cY9.LIZIZ();
            Exception exc2 = c1020750cYoRequest.LIZIZ;
            baseFamiliarModelLIZIZ.mIsLoading = false;
            Iterator<InterfaceC410620Fwf> it = baseFamiliarModelLIZIZ.mNotifyListeners.iterator();
            while (it.hasNext()) {
                it.next().onFailed(exc2);
            }
            return Unit.INSTANCE;
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}
