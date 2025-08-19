package com.bytedance.bdp.appbase.address.conetextservice;

import android.app.Activity;
import com.bytedance.bdp.appbase.address.conetextservice.entity.ChooseAddressEntity;
import com.bytedance.bdp.appbase.address.conetextservice.entity.ChooseAddressError;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService;
import com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpGetAddressCallback;
import com.bytedance.bdp.serviceapi.hostimpl.router.model.BdpAddress;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class AddressService extends ContextService<BdpAppContext> {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void chooseAddress(final String addressId, final ExtendDataFetchListener<ChooseAddressEntity, ChooseAddressError> listener) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        final Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            listener.onCompleted(ExtendDataFetchResult.Companion.createInternalError("Activity is null, can't get current activity", null));
            return;
        }
        final BdpRouterService bdpRouterService = (BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class);
        if (bdpRouterService == null) {
            listener.onCompleted(ExtendDataFetchResult.Companion.createInternalError("fetch bdp service error:BdpRouterService", null));
            return;
        }
        BdpAccountService bdpAccountService = (BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class);
        if (bdpAccountService == null) {
            listener.onCompleted(ExtendDataFetchResult.Companion.createInternalError("fetch bdp service error:BdpAccountService", null));
            return;
        }
        if (bdpAccountService == null) {
            return;
        }
        BdpUserInfo userInfo = bdpAccountService.getUserInfo(getAppContext().getAppInfo().getAppId());
        if (userInfo != null && userInfo.isLogin) {
            openChooseAddress(currentActivity, addressId, bdpRouterService, listener);
        } else {
            bdpAccountService.login(currentActivity, new HashMap<>(), new BdpLoginCallback() { // from class: X.1HMv
                @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
                public final void onSuccess(BdpUserInfo bdpUserInfo) {
                    if (bdpUserInfo != null && bdpUserInfo.isLogin) {
                        this.LIZ.openChooseAddress(currentActivity, addressId, bdpRouterService, listener);
                    } else {
                        listener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) ChooseAddressError.NOT_LOGIN, (ChooseAddressError) null));
                    }
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
                public final void onCancel(String str, String str2) {
                    listener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) ChooseAddressError.NOT_LOGIN, (ChooseAddressError) null));
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
                public final void onFail(String str, String str2) {
                    listener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) ChooseAddressError.NOT_LOGIN, (ChooseAddressError) null));
                }
            }, getAppContext().getAppInfo().getAppId());
        }
    }

    public void openChooseAddress(Activity activity, String addressId, BdpRouterService routerService, final ExtendDataFetchListener<ChooseAddressEntity, ChooseAddressError> callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(routerService, "routerService");
        Intrinsics.checkNotNullParameter(callback, "callback");
        routerService.openChooseAddress(activity, addressId, new BdpGetAddressCallback() { // from class: X.1HMw
            @Override // com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpGetAddressCallback
            public final void onCancel() {
                callback.onCompleted(ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_USER_CANCEL, null));
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpGetAddressCallback
            public final void isSupport(boolean z) {
                if (!z) {
                    callback.onCompleted(ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_FEATURE_NOT_SUPPORTED, null));
                }
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpGetAddressCallback
            public final void onFail(String str) {
                ExtendDataFetchListener<ChooseAddressEntity, ChooseAddressError> extendDataFetchListener = callback;
                ExtendDataFetchResult.Companion companion = ExtendDataFetchResult.Companion;
                if (str == null) {
                    str = "";
                }
                extendDataFetchListener.onCompleted(companion.createInternalError(str, null));
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpGetAddressCallback
            public final void onSuccess(BdpAddress bdpAddress) {
                if (bdpAddress == null) {
                    callback.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) ChooseAddressError.EMPTY_ADDRESS_INFO, "", (String) null));
                } else {
                    callback.onCompleted(ExtendDataFetchResult.Companion.createOK(new ChooseAddressEntity(bdpAddress.getUserName(), bdpAddress.getPostalCode(), bdpAddress.getProvinceName(), bdpAddress.getCityName(), bdpAddress.getCountyName(), bdpAddress.getDetailInfo(), bdpAddress.getNationalCode(), bdpAddress.getTelNumber())));
                }
            }
        });
    }
}
