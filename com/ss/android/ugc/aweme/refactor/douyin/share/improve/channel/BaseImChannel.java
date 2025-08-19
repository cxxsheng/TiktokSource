package com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel;

import X.AbstractC20673315oG;
import X.C10ZF;
import X.C2401341Isj;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelTextConfigExp;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.share.improve.channel.PureLogicChannel;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class BaseImChannel extends PureLogicChannel {
    public static final String a = ChannelKey.chat_merge.getValue();

    @Override // X.InterfaceC1094210eTI
    public boolean LJI(Context context, AbstractC20673315oG content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC1094210eTI
    public final String key() {
        return a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Integer] */
    @Override // X.InterfaceC1094210eTI
    public final int LJIIJ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Integer.valueOf(R.drawable.__res_0x7f083365);
        }
        return ((Number) callScope.getCallResult().value).intValue();
    }

    @Override // X.InterfaceC1094210eTI
    public final String label() {
        boolean z;
        String strLIZLLL;
        String strLIZIZ;
        C2401341Isj c2401341IsjLJJJJLL;
        C10ZF xPlanService;
        IIMService iIMServiceLJIILLIIL = ShareDependServiceImpl.LJJLIIIJ().LJIILLIIL();
        if (iIMServiceLJIILLIIL != null && (xPlanService = iIMServiceLJIILLIIL.getXPlanService()) != null && xPlanService.LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (!z || (c2401341IsjLJJJJLL = ShareDependServiceImpl.LJJLIIIJ().LJJJJLL()) == null) {
            strLIZLLL = "";
        } else {
            strLIZLLL = c2401341IsjLJJJJLL.LIZLLL();
            if (strLIZLLL != null) {
            }
            strLIZIZ = ImSharePanelTextConfigExp.LIZIZ(str, ImSharePanelTextConfigExp.LIZ().LIZ());
            if (strLIZIZ != null || strLIZIZ.length() == 0) {
                return AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1180f9);
            }
            return strLIZIZ;
        }
        str = strLIZLLL;
        strLIZIZ = ImSharePanelTextConfigExp.LIZIZ(str, ImSharePanelTextConfigExp.LIZ().LIZ());
        if (strLIZIZ != null) {
        }
        return AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1180f9);
    }
}
