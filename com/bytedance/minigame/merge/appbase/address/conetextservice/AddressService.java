package com.bytedance.minigame.merge.appbase.address.conetextservice;

import android.app.Activity;
import com.byted.mgl.merge.service.api.host.BdpGameAccountService;
import com.byted.mgl.merge.service.api.router.BdpRouterService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpGetAddressCallback;
import com.bytedance.bdp.serviceapi.hostimpl.router.model.BdpAddress;
import com.bytedance.minigame.merge.appbase.address.conetextservice.entity.ChooseAddressEntity;
import com.bytedance.minigame.merge.appbase.address.conetextservice.entity.ChooseAddressError;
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
        BdpGameAccountService bdpGameAccountService = (BdpGameAccountService) BdpManager.getInst().getService(BdpGameAccountService.class);
        if (bdpGameAccountService == null) {
            listener.onCompleted(ExtendDataFetchResult.Companion.createInternalError("fetch bdp service error:BdpAccountService", null));
            return;
        }
        if (bdpGameAccountService == null) {
            return;
        }
        BdpUserInfo userInfo = bdpGameAccountService.getUserInfo(getAppContext().getAppInfo().getAppId());
        if (userInfo != null && userInfo.isLogin) {
            openChooseAddress(currentActivity, addressId, bdpRouterService, listener);
        } else {
            bdpGameAccountService.login(currentActivity, new HashMap<>(), new BdpLoginCallback() { // from class: com.bytedance.minigame.merge.appbase.address.conetextservice.AddressService.chooseAddress.1
                @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
                public void onSuccess(BdpUserInfo bdpUserInfo) {
                    if (bdpUserInfo != null && bdpUserInfo.isLogin) {
                        AddressService.this.openChooseAddress(currentActivity, addressId, bdpRouterService, listener);
                    } else {
                        listener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) ChooseAddressError.NOT_LOGIN, (ChooseAddressError) null));
                    }
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
                public void onCancel(String str, String str2) {
                    listener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) ChooseAddressError.NOT_LOGIN, (ChooseAddressError) null));
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
                public void onFail(String str, String str2) {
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
        routerService.openChooseAddress(activity, addressId, new BdpGetAddressCallback() { // from class: com.bytedance.minigame.merge.appbase.address.conetextservice.AddressService.openChooseAddress.1
            @Override // com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpGetAddressCallback
            public void onCancel() {
                callback.onCompleted(ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_USER_CANCEL, null));
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpGetAddressCallback
            public void isSupport(boolean z) {
                if (!z) {
                    callback.onCompleted(ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_FEATURE_NOT_SUPPORTED, null));
                }
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpGetAddressCallback
            public void onFail(String str) {
                ExtendDataFetchListener<ChooseAddressEntity, ChooseAddressError> extendDataFetchListener = callback;
                ExtendDataFetchResult.Companion companion = ExtendDataFetchResult.Companion;
                if (str == null) {
                    str = "";
                }
                extendDataFetchListener.onCompleted(companion.createInternalError(str, null));
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpGetAddressCallback
            public void onSuccess(BdpAddress bdpAddress) {
                if (bdpAddress == null) {
                    callback.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) ChooseAddressError.EMPTY_ADDRESS_INFO, "", (String) null));
                } else {
                    callback.onCompleted(ExtendDataFetchResult.Companion.createOK(new ChooseAddressEntity(bdpAddress.getUserName(), bdpAddress.getPostalCode(), bdpAddress.getProvinceName(), bdpAddress.getCityName(), bdpAddress.getCountyName(), bdpAddress.getDetailInfo(), bdpAddress.getNationalCode(), bdpAddress.getTelNumber())));
                }
            }
        });
    }
}
