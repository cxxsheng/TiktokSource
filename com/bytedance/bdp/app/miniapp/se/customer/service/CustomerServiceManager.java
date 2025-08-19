package com.bytedance.bdp.app.miniapp.se.customer.service;

import X.C476820Ig9;
import X.InterfaceC476850IgC;
import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.se.customer.service.CustomerServiceManager;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.appbase.service.protocol.host.HostAppUserInfo;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.netapi.apt.miniappSe.service.AbsCustomerServiceRequester;
import com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class CustomerServiceManager extends ContextService<BdpAppContext> {
    public InterfaceC476850IgC a;
    public final boolean b;
    public String mCachedUrl;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public CustomerServiceManager(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.b = true;
    }

    public void openCustomerService(InterfaceC476850IgC interfaceC476850IgC) {
        this.a = interfaceC476850IgC;
        if (this.b && !TextUtils.isEmpty(this.mCachedUrl)) {
            openCustomerServicePage(this.mCachedUrl);
        } else {
            final BdpAppContext appContext = getAppContext();
            new AbsCustomerServiceRequester(appContext) { // from class: X.0Ig8
                @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
                public final String getHostSessionParam() throws ReqParamError {
                    HostInfoService hostInfoService;
                    HostAppUserInfo hostAppUserInfo;
                    String sessionId;
                    BdpAppContext bdpAppContext = this.LIZ;
                    if (bdpAppContext != null && (hostInfoService = (HostInfoService) bdpAppContext.getService(HostInfoService.class)) != null && (hostAppUserInfo = hostInfoService.getHostAppUserInfo()) != null && (sessionId = hostAppUserInfo.getSessionId()) != null && sessionId.length() > 0) {
                        return sessionId;
                    }
                    throw new ReqParamError("sessionId is empty!");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(appContext);
                    Intrinsics.checkNotNullParameter(appContext, "appContext");
                }
            }.requestGenerateUrl().map((ICnCall<NetResult<C476820Ig9>, N>) new ICnCall<NetResult<C476820Ig9>, Object>() { // from class: X.0IgB
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final Object call(NetResult<C476820Ig9> netResult, Flow flow) {
                    NetResult<C476820Ig9> netResult2 = netResult;
                    C476820Ig9 c476820Ig9 = netResult2.data;
                    if (c476820Ig9 != null) {
                        CustomerServiceManager customerServiceManager = this.LIZ;
                        String str = c476820Ig9.LIZ;
                        customerServiceManager.mCachedUrl = str;
                        customerServiceManager.openCustomerServicePage(str);
                        return null;
                    }
                    ErrorInfo errorInfo = netResult2.errInfo;
                    if (errorInfo.isServerErrCode) {
                        this.LIZ.callbackFail(21105, String.format("%s errorCode = %s", errorInfo.msg, Integer.valueOf(errorInfo.errCode)));
                        return null;
                    }
                    this.LIZ.callbackFail(21105, errorInfo.msg);
                    return null;
                }
            }).start(null);
        }
    }

    public void openCustomerServicePage(String str) {
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            callbackFail(21104, "activity is null");
            return;
        }
        if (((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openCustomerService(currentActivity, str)) {
            InterfaceC476850IgC interfaceC476850IgC = this.a;
            if (interfaceC476850IgC != null) {
                interfaceC476850IgC.LIZ();
                return;
            }
            return;
        }
        callbackFail(21106, "feature is not supported in app");
    }

    public void callbackFail(int i, String str) {
        InterfaceC476850IgC interfaceC476850IgC = this.a;
        if (interfaceC476850IgC != null) {
            interfaceC476850IgC.LIZIZ(i, str);
        }
    }
}
