package com.ss.android.ugc.campaign.coin.pendant;

import X.AbstractC1019903s2;
import X.C04CE;
import X.C1035603uZ;
import X.C1035703ua;
import X.C21032085r;
import Y.AConsumerS89S0100000_1;
import android.content.Context;
import bolts.Task;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.campaign.coin.alienation.activate.ActivateExtendBusinessOwner;
import com.ss.android.ugc.campaign.coin.manager.CoinGlobalManager;
import com.ss.android.ugc.campaign.coin.manager.CoinRemoteServer;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS10S0000100_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CoinTempStateManager {
    public static volatile boolean LIZ;
    public static volatile String LIZIZ;

    public static void LIZIZ(final String reqFrom) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        Task.callInBackground(new Callable() { // from class: X.01xl
            @Override // java.util.concurrent.Callable
            public final Object call() {
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("active_from", reqFrom);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("read_progress_bar_active_event", eventMapBuilder.builder(), "com.ss.android.ugc.campaign.coin.pendant.CoinTempStateManager", "com.ss.android.ugc.campaign.coin.pendant.CoinTempStateManager$eventActive$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZ(final String str) {
        LIZIZ = null;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        CoinRemoteServer.LIZ(str).subscribe(new AConsumerS89S0100000_1(new Function1<C1035603uZ, Unit>() { // from class: com.ss.android.ugc.campaign.coin.pendant.CoinTempStateManager$activateActualFromJsb$dispose$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1035603uZ c1035603uZ) {
                String strLIZ;
                AbstractC1019903s2 abstractC1019903s2;
                C1035603uZ c1035603uZ2 = c1035603uZ;
                if (c1035603uZ2.LIZJ()) {
                    Object objFindOwnerByPriority = C04CE.LIZIZ.findOwnerByPriority(1000);
                    if (objFindOwnerByPriority instanceof ActivateExtendBusinessOwner) {
                        abstractC1019903s2 = (AbstractC1019903s2) objFindOwnerByPriority;
                    } else {
                        abstractC1019903s2 = null;
                    }
                    if (abstractC1019903s2 != null) {
                        abstractC1019903s2.LJIIJJI(true);
                    }
                    CoinGlobalManager.LIZ().restartCoinTask(100L, true);
                    CoinTempStateManager.LIZIZ(str);
                } else {
                    DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    C1035703ua c1035703uaLIZ = c1035603uZ2.LIZ();
                    if (c1035703uaLIZ == null || (strLIZ = c1035703uaLIZ.LIZ()) == null) {
                        strLIZ = "网络异常，请稍后重试";
                    }
                    IDuxToastOperation iDuxToastOperationMakeShowSystemToast$default = DuxToastV2.makeShowSystemToast$default(duxToastV2, applicationContext, strLIZ, null, null, 0, false, null, false, 252, null);
                    if (iDuxToastOperationMakeShowSystemToast$default != null) {
                        iDuxToastOperationMakeShowSystemToast$default.makeShow(3000, 17);
                    }
                }
                C21032085r.LIZ(c1035603uZ2.LIZIZ(), System.currentTimeMillis() - jCurrentTimeMillis, "/aweme/ughun/incentive/pendant_activate/_new_user", "");
                return Unit.INSTANCE;
            }
        }, 39), new AConsumerS89S0100000_1(new ALambdaS10S0000100_1(jCurrentTimeMillis, 13), 39));
    }
}
