package com.tt.miniapp.webbridge.sync.map;

import X.C0JQ4;
import android.view.View;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.location.contextservice.LocationService;
import com.bytedance.bdp.appbase.location.contextservice.entity.LocationEntity;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.service.plug.map.model.BdpLatLng;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.map.Map;
import com.tt.miniapp.component.nativeview.map.MapUtil;
import com.tt.miniapp.component.nativeview.map.SettingsHelper;
import com.tt.miniapp.webbridge.sync.map.MapConstants;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MoveToLocationHandler extends C0JQ4 {
    @Override // X.C0JQ4
    public String act() {
        View componentView;
        if (this.mRender == null) {
            return buildInternalError("render is null");
        }
        try {
            NativeComponentService nativeComponentService = (NativeComponentService) getAppContext().getService(NativeComponentService.class);
            JSONObject jSONObject = new JSONObject(this.mArgs);
            if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.MAP)) {
                ExtendDataFetchResult<View, NativeComponentService.ComponentServiceError> componentViewV1 = nativeComponentService.getComponentViewV1(jSONObject.optString("mapId"));
                if (componentViewV1.isSuccess()) {
                    componentView = componentViewV1.getData();
                } else {
                    return buildInternalError(componentViewV1.getErrMsg());
                }
            } else {
                Integer numMapToViewId = nativeComponentService.mapToViewId(jSONObject.optString("mapId"));
                if (numMapToViewId == null) {
                    return MapMsgBuilder.buildInvalidError(getApiName(), MapConstants.MapParam.MAPID);
                }
                componentView = nativeComponentService.getComponentView(numMapToViewId.intValue());
            }
            final Map map = (Map) componentView;
            SettingsHelper settingsHelper = SettingsHelper.INSTANCE;
            if (!settingsHelper.shouldIgnoreShowLocation() && !map.getMapContext().isMyLocationShowing()) {
                return MapMsgBuilder.buildShowLocationFalse(getApiName());
            }
            BdpLatLng bdpLatLng = new BdpLatLng();
            if (!jSONObject.has("latitude") && !jSONObject.has("longitude")) {
                if (settingsHelper.shouldIgnoreShowLocation() && !map.getMapContext().isMyLocationShowing()) {
                    return MapMsgBuilder.buildShowLocationFalse(getApiName());
                }
                final AuthorizeManager authorizeManager = ((AuthorizationService) getAppContext().getService(AuthorizationService.class)).getAuthorizeManager();
                List listAsList = Arrays.asList(MiniAppPermissions.LOCATION);
                AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
                builder.setNeedAuthPrivacyScopes(Collections.singletonList(5));
                authorizeManager.requestBdpAppPermission(new AppPermissionRequest(listAsList, builder.build()), new AppAuthorizeCallback() { // from class: com.tt.miniapp.webbridge.sync.map.MoveToLocationHandler.1
                    @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                    public void onDenied(AppPermissionResult appPermissionResult) {
                        if (!authorizeManager.isGranted(MiniAppPermissions.LOCATION)) {
                            MoveToLocationHandler moveToLocationHandler = MoveToLocationHandler.this;
                            moveToLocationHandler.invokeHandler(moveToLocationHandler.buildUserAuthDeny());
                        } else {
                            MoveToLocationHandler moveToLocationHandler2 = MoveToLocationHandler.this;
                            moveToLocationHandler2.invokeHandler(moveToLocationHandler2.buildSystemAuthDeny());
                        }
                    }

                    @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                    public void onGranted(AppPermissionResult appPermissionResult) {
                        ((LocationService) map.getMiniAppContext().getService(LocationService.class)).getLocation("gcj02", true, new ExtendDataFetchListener<LocationEntity, LocationEntity.FailType>() { // from class: com.tt.miniapp.webbridge.sync.map.MoveToLocationHandler.1.1
                            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                            public void onCommonError(ExtendDataFetchResult<LocationEntity, LocationEntity.FailType> extendDataFetchResult) {
                                MoveToLocationHandler moveToLocationHandler = MoveToLocationHandler.this;
                                moveToLocationHandler.invokeHandler(CallbackDataHelper.buildCommonErrorResult(moveToLocationHandler.getApiName(), extendDataFetchResult).toString());
                            }

                            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                            public void onSuccess(LocationEntity locationEntity) {
                                map.getMapContext().moveCameraToLatLng(new BdpLatLng(locationEntity.latitude, locationEntity.longitude));
                                MoveToLocationHandler moveToLocationHandler = MoveToLocationHandler.this;
                                moveToLocationHandler.invokeHandler(moveToLocationHandler.makeOkMsg());
                            }

                            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                            public /* bridge */ /* synthetic */ void onBusinessError(Enum r1, ExtendDataFetchResult extendDataFetchResult) {
                                onBusinessError((LocationEntity.FailType) r1, (ExtendDataFetchResult<LocationEntity, LocationEntity.FailType>) extendDataFetchResult);
                            }

                            public void onBusinessError(LocationEntity.FailType failType, ExtendDataFetchResult<LocationEntity, LocationEntity.FailType> extendDataFetchResult) {
                                MoveToLocationHandler moveToLocationHandler = MoveToLocationHandler.this;
                                moveToLocationHandler.invokeHandler(MapMsgBuilder.buildLocateFail(moveToLocationHandler.getApiName()));
                            }
                        });
                    }

                    @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                    public void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> extendDataFetchResult) {
                        if (DebugUtil.DEBUGLOG) {
                            BdpLogger.d("AppAuthorizeCallback", extendDataFetchResult.getFailureDescription());
                        }
                        MoveToLocationHandler moveToLocationHandler = MoveToLocationHandler.this;
                        moveToLocationHandler.invokeHandler(moveToLocationHandler.buildInternalError(extendDataFetchResult.getFailureDescription()));
                    }
                }, "bpea-miniapp_MoveToLocationHandler_permission");
                return CharacterUtils.empty();
            }
            String strOptString = jSONObject.optString("latitude", null);
            String strOptString2 = jSONObject.optString("longitude", null);
            if (strOptString == null) {
                bdpLatLng.latitude = 0.0d;
            } else {
                try {
                    double d = Double.parseDouble(strOptString);
                    if (!MapUtil.isValidLat(d)) {
                        return MapMsgBuilder.buildInvalidError(getApiName(), MapConstants.MapParam.LATITUDE);
                    }
                    bdpLatLng.latitude = d;
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.map.mov", "act1", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    return MapMsgBuilder.buildInvalidError(getApiName(), MapConstants.MapParam.LATITUDE);
                }
            }
            if (strOptString2 != null) {
                try {
                    double d2 = Double.parseDouble(strOptString2);
                    if (!MapUtil.isValidLng(d2)) {
                        return MapMsgBuilder.buildInvalidError(getApiName(), MapConstants.MapParam.LONGITUDE);
                    }
                    bdpLatLng.longitude = d2;
                } catch (NumberFormatException e2) {
                    CatcherTrace.reportThrowable(e2, "c.tt.m.web1.sy.map.mov", "act1", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    return MapMsgBuilder.buildInvalidError(getApiName(), MapConstants.MapParam.LONGITUDE);
                }
            } else {
                bdpLatLng.longitude = 0.0d;
            }
            map.getMapContext().moveCameraToLatLng(bdpLatLng);
            return makeOkMsg();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.web1.sy.map.mov", "act1", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("tma_MoveToLocationHandler", th);
            return buildNativeException(th);
        }
    }
}
