package com.minigame.merge.miniapp.customer.service;

import X.InterfaceC476630Ifq;
import android.app.Activity;
import android.text.TextUtils;
import com.byted.mgl.merge.service.api.router.BdpRouterService;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsCustomerServiceRequester;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.GenerateUrlModel;
import com.minigame.merge.miniapp.customer.service.CustomerServiceManager;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class CustomerServiceManager extends ContextService<BdpAppContext> {
    public InterfaceC476630Ifq a;
    public final boolean b;
    public String mCachedUrl;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public CustomerServiceManager(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.b = true;
    }

    public void callbackFail(String str) {
        InterfaceC476630Ifq interfaceC476630Ifq = this.a;
        if (interfaceC476630Ifq != null) {
            interfaceC476630Ifq.LIZIZ(str);
        }
    }

    public void openCustomerService(InterfaceC476630Ifq interfaceC476630Ifq) {
        this.a = interfaceC476630Ifq;
        if (this.b && !TextUtils.isEmpty(this.mCachedUrl)) {
            openCustomerServicePage(this.mCachedUrl);
        } else {
            final BdpAppContext appContext = getAppContext();
            new AbsCustomerServiceRequester(appContext) { // from class: X.0IfR
                @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsCustomerServiceRequester
                public final String getUidParam() throws ReqParamError {
                    String str = ((UserInfoManager) ((AbsCustomerServiceRequester) this).appContext.getService(UserInfoManager.class)).getHostClientUserInfo().LJI;
                    if (str != null) {
                        return str;
                    }
                    throw new ReqParamError("uid is null");
                }

                @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
                public final String getHostSessionParam() throws ReqParamError {
                    String str = ((UserInfoManager) ((AbsCustomerServiceRequester) this).appContext.getService(UserInfoManager.class)).getHostClientUserInfo().LJIIIIZZ;
                    if (str != null && str.length() > 0) {
                        return str;
                    }
                    throw new ReqParamError("host session is empty");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(appContext);
                    Intrinsics.checkNotNullParameter(appContext, "appContext");
                }
            }.requestGenerateUrl().map((ICnCall<NetResult<GenerateUrlModel>, N>) new ICnCall<NetResult<GenerateUrlModel>, Object>() { // from class: X.0Ifp
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final Object call(NetResult<GenerateUrlModel> netResult, Flow flow) {
                    NetResult<GenerateUrlModel> netResult2 = netResult;
                    GenerateUrlModel generateUrlModel = netResult2.data;
                    if (generateUrlModel != null) {
                        CustomerServiceManager customerServiceManager = this.LIZ;
                        String str = generateUrlModel.data;
                        customerServiceManager.mCachedUrl = str;
                        customerServiceManager.openCustomerServicePage(str);
                        return null;
                    }
                    ErrorInfo errorInfo = netResult2.errInfo;
                    if (errorInfo.isServerErrCode) {
                        this.LIZ.callbackFail(String.format("%s errorCode = %s", errorInfo.msg, Integer.valueOf(errorInfo.errCode)));
                        return null;
                    }
                    this.LIZ.callbackFail(errorInfo.msg);
                    return null;
                }
            }).start();
        }
    }

    public void openCustomerServicePage(String str) {
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            callbackFail("activity is null");
            return;
        }
        if (((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openCustomerService(currentActivity, str)) {
            InterfaceC476630Ifq interfaceC476630Ifq = this.a;
            if (interfaceC476630Ifq != null) {
                interfaceC476630Ifq.LIZ();
                return;
            }
            return;
        }
        callbackFail("feature is not supported in app");
    }
}
