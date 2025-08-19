package com.ss.android.ugc.aweme.legoImp.configservice;

import X.C443520HKp;
import X.C464010I1k;
import X.InterfaceC444190HNe;
import X.InterfaceC464020I1l;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.common.util.INetworkUtilsConfigService;
import com.ss.android.ugc.aweme.app.CommandDispatcher;

/* loaded from: classes3.dex */
public class NetworkUtilsConfigServiceImpl implements INetworkUtilsConfigService {
    public static volatile NetworkUtilsConfigServiceImpl LIZ;

    public static NetworkUtilsConfigServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (NetworkUtilsConfigServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new NetworkUtilsConfigServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.common.util.INetworkUtilsConfigService
    public final InterfaceC464020I1l LIZ() {
        return new C464010I1k();
    }

    @Override // com.ss.android.common.util.INetworkUtilsConfigService
    public final InterfaceC444190HNe LIZIZ() {
        String str = CommandDispatcher.LIZLLL;
        return C443520HKp.LIZ;
    }

    @Override // com.ss.android.common.util.INetworkUtilsConfigService
    public final String LIZJ() {
        return System.getProperty("http.agent");
    }

    @Override // com.ss.android.common.util.INetworkUtilsConfigService
    public final Context getAppContext() {
        return ApplicationHolder.getApplication();
    }
}
