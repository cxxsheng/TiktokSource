package com.ss.android.ugc.aweme.live.livehostimpl;

import X.C0ZU1;
import X.C2329561G0p;
import X.C917670ZsY;
import X.InterfaceC925600a5L;
import X.InterfaceC925620a5N;
import X.InterfaceC925640a5P;
import X.InterfaceC937240aO7;
import android.content.Context;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.base.common.CallResult;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.feed.experiments.LiveInitLegoTaskOpt;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncResult;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.live.ILivePluginContext;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveMiddleLayerInit;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.experiments.LiveSettingGetNullOpt;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveSDKProxyHostImpl implements InterfaceC937240aO7 {
    @Override // X.InterfaceC937240aO7
    public boolean isLiveLegoTaskOpt() {
        return LiveInitLegoTaskOpt.LIZ();
    }

    @Override // X.InterfaceC937240aO7
    public boolean hasPluginInstalled() {
        LiveOuterService.LLLLLLIL().LLIILZL();
        return C2329561G0p.LIZ.hasPluginInstalled();
    }

    @Override // X.InterfaceC937240aO7
    public void initMidLayerIfNeed() {
        if (((Boolean) LiveSettingGetNullOpt.LIZ.getValue()).booleanValue()) {
            LiveMiddleLayerInit.LIZ();
        }
    }

    @Override // X.InterfaceC937240aO7
    public boolean initLive(String trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        if (ABManager.getInstance().getBooleanValue(true, "live_init_valid_filter", 31744, false)) {
            Lazy lazy = ServiceCache.LIZ;
            if (((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).isLiveValid()) {
                return true;
            }
        }
        return Live.initLive(new C917670ZsY(trigger));
    }

    @Override // X.InterfaceC937240aO7
    public <T extends InterfaceC925640a5P, R> CallResult<R> downLoadLivePlugin(Context context, T service, Function1<? super T, ? extends R> action) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC925620a5N aLogService = ((InterfaceC925600a5L) C0ZU1.LIZ(InterfaceC925600a5L.class)).getALogService();
        if (aLogService != null) {
            aLogService.i("LiveSDKProxyHostImpl", "downLoadLivePlugin");
        }
        CallResult<R> callResult = new CallResult<>();
        AsyncService asyncServiceFrom = AsyncService.Companion.from(ILivePluginContext.class);
        asyncServiceFrom.withDialog(context);
        AsyncResult<R> asyncResultExecute = asyncServiceFrom.execute(new ALambdaS495S0200000_22(service, action, (Function1<? super Function1<? super T, ? extends R>, ? extends R>) 112));
        asyncResultExecute.onSuccess(new ALambdaS906S0100000_22((CallResult) callResult, 600));
        asyncResultExecute.onFailure(new ALambdaS906S0100000_22((CallResult) callResult, 601));
        return callResult;
    }
}
