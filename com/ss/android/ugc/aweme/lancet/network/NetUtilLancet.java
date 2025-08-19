package com.ss.android.ugc.aweme.lancet.network;

import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.common.AppContext;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.commerce.sdk.mall.service.ECMallBootService;
import com.ss.android.ugc.aweme.commerce.service.mall.IECMallBootService;
import me.ele.lancet.base.Origin;

/* loaded from: classes3.dex */
public class NetUtilLancet {
    public static void setAppContext(AppContext appContext) {
        IECMallBootService iECMallBootServiceLJI;
        Origin.callVoid();
        if (ToolUtils.isMainProcess(ApplicationHolder.getApplication()) && (iECMallBootServiceLJI = ECMallBootService.LJI()) != null) {
            iECMallBootServiceLJI.LJ(appContext);
        }
    }
}
