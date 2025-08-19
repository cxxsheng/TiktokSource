package com.ss.android.ugc.aweme.im.sdk.iescore;

import X.AbstractC20438914rY;
import X.C20439014rZ;
import com.bytedance.ies.im.core.api.exp.IMAccountChangeOptExperiment;
import com.bytedance.ies.im.core.api.proxy.IIMCoreDependProxyService;
import com.bytedance.im.core.abtest.AllExprCollection;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.iescore.client.ClientBridgeImpl;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.AccountDependImpl;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.AccountDependImplV2;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.NetworkDependImpl;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.WsDependImpl;

/* loaded from: classes37.dex */
public class IMCoreDependProxyService implements IIMCoreDependProxyService {
    public static volatile IMCoreDependProxyService LIZIZ;
    public final C20439014rZ LIZ = new AllExprCollection() { // from class: X.14rZ
        @Override // com.bytedance.im.core.abtest.AllExprCollection
        public final boolean isSupportImEnterpriseMode() {
            return IMInternalProxy.get().getB2CService().isSupportImEnterpriseMode();
        }
    };

    public static IMCoreDependProxyService LJII() {
        if (LIZIZ == null) {
            synchronized (IMCoreDependProxyService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new IMCoreDependProxyService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ies.im.core.api.proxy.IIMCoreDependProxyService
    public final void LIZ() {
    }

    @Override // com.bytedance.ies.im.core.api.proxy.IIMCoreDependProxyService
    public final void LIZIZ() {
        ClientBridgeImpl clientBridgeImpl = ClientBridgeImpl.LIZ;
    }

    @Override // com.bytedance.ies.im.core.api.proxy.IIMCoreDependProxyService
    public final void LIZLLL() {
    }

    @Override // com.bytedance.ies.im.core.api.proxy.IIMCoreDependProxyService
    public final void LJ() {
    }

    @Override // com.bytedance.ies.im.core.api.proxy.IIMCoreDependProxyService
    public final void LJFF() {
        WsDependImpl wsDependImpl = WsDependImpl.a;
    }

    @Override // com.bytedance.ies.im.core.api.proxy.IIMCoreDependProxyService
    public final void LJI() {
    }

    @Override // com.bytedance.ies.im.core.api.proxy.IIMCoreDependProxyService
    public final C20439014rZ getAllExprCollection() {
        return this.LIZ;
    }

    @Override // com.bytedance.ies.im.core.api.proxy.IIMCoreDependProxyService
    public final void getHostUtils() {
    }

    @Override // com.bytedance.ies.im.core.api.proxy.IIMCoreDependProxyService
    public final void getNetworkDepend() {
        NetworkDependImpl networkDependImpl = NetworkDependImpl.LIZ;
    }

    @Override // com.bytedance.ies.im.core.api.proxy.IIMCoreDependProxyService
    public final void getSearchBridge() {
    }

    @Override // com.bytedance.ies.im.core.api.proxy.IIMCoreDependProxyService
    public final AbstractC20438914rY LIZJ() {
        if (IMAccountChangeOptExperiment.LIZ()) {
            return AccountDependImplV2.a;
        }
        return AccountDependImpl.a;
    }
}
