package com.bytedance.bdp.app.miniapp.bdpservice.impl;

import X.C1800850wr2;
import X.C1800860wr3;
import X.InterfaceC1803480wvH;
import Y.ADListenerS717S0100000_35;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.bdpservice.AppContextConfig;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpResult;
import com.bytedance.bdp.app.miniapp.bdpservice.StartModeConfig;
import com.bytedance.bdp.app.miniapp.business.MiniAppModule;
import com.bytedance.bdp.app.miniapp.module.CommonBasicModule;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.module.AppBaseModule;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.module.BdpInfrastructureModule;
import com.bytedance.bdp.appbase.module.CommonCpApiModule;
import com.bytedance.bdp.appbase.module.EcoCoreMiscModule;
import com.bytedance.bdp.appbase.module.ExtModule;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.service.plug.map.model.BdpLatLng;
import com.bytedance.bdp.serviceapi.defaults.map.model.BdpPoiInfo;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpRegionPickerCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.AddressInfo;
import com.bytedance.bdp.serviceapi.defaults.ui.model.PickerStyleConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnCancelListener;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnWheelListener;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.onConfirmListener;
import com.bytedance.bdp.serviceapi.hostimpl.helo.BdpHeloFeedBackAppInfo;
import com.tt.miniapp.business.media.cut.AbsClipManager;
import com.tt.miniapp.component.nativeview.picker.wheel.RegionOptions;
import com.tt.miniapp.component.nativeview.picker.wheel.RegionPicker;
import com.tt.miniapp.map.AppbrandChooseLocationActivity;
import com.tt.miniapp.map.AppbrandMapActivity;
import com.tt.miniapp.titlemenu.BdpMenuItem;
import com.tt.miniapphost.entity.AppLaunchInfo;
import com.tt.miniapphost.entity.ChooseLocationResultEntity;
import com.tt.miniapphost.entity.DisableStateEntity;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes30.dex */
public class BdpMiniAppServiceImpl implements BdpMiniAppService {
    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public void adaptHostWindowResume() {
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final DisableStateEntity checkExtraAppbrandDisableState(int i) {
        return null;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final boolean checkUpdateOfflineZip() {
        return true;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final List<BdpMenuItem> createMenuItems(BdpAppContext bdpAppContext, List<BdpMenuItem> list) {
        return list;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public void dismissLiveWindowView(Activity activity, String str, boolean z) {
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final boolean feedbackIntercept(Activity activity, BdpHeloFeedBackAppInfo bdpHeloFeedBackAppInfo) {
        return false;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final boolean forceLoginBeforeOpenMiniApp() {
        return false;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final AppContextConfig getAppContextConfig() {
        return null;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final List<AppLaunchInfo> getAppLaunchInfo() {
        return null;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public AbsClipManager getClipManager() {
        return null;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public List<AppBaseModule> getExpandAppBaseModuleList() {
        return null;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public List<String> getJsbCheckBlockList() {
        return null;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public List<String> getJsbCheckWhiteList() {
        return null;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public BdpMiniAppService.LoadSoError getLoadSoError() {
        return null;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public File getMiniGameUserDir(Context context, String str) {
        return null;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final boolean getPayEnable() {
        return true;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final List<AppLaunchInfo> getRecommendList() {
        return null;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public StartModeConfig getStartModeConfig(SchemaInfo schemaInfo) {
        return null;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public boolean handleAppDisablePage(BdpAppContext bdpAppContext, Context context, String str) {
        return false;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final boolean ignoreWhiteListApiPermissionCheck() {
        return false;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public void initMiniApp(BdpMiniAppService.InitCompleteListener initCompleteListener) {
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final boolean interceptOpenWebUrl(Context context, String str) {
        return false;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final boolean isHideTitleMenuAboutItem() {
        return false;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final boolean isSlideActivity(String str) {
        return false;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final boolean isTitleBarMoreMenuVisible() {
        return true;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public void pauseFeedPlayerAndCancelPlayTiming() {
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final boolean preloadEmptyProcessOnInit() {
        return true;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public void showLiveWindowView(Activity activity, String str) {
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public boolean showReenterDialog(BdpAppContext bdpAppContext, Activity activity, String str, Runnable runnable) {
        return false;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final boolean supportRequestCommonParamsInChildProcess() {
        return false;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final void watchAppContext(BdpAppContext bdpAppContext, String str) {
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final C1800850wr2 getPermissionCustomDialogMsgEntity() {
        return new C1800850wr2(new C1800860wr3());
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final List<AppBaseModule> getDefaultAppBaseModuleList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MiniAppModule());
        arrayList.add(new CommonCpApiModule());
        arrayList.add(new ExtModule());
        arrayList.add(new EcoCoreMiscModule());
        arrayList.add(new BdpInfrastructureModule());
        arrayList.add(new CommonBasicModule());
        return arrayList;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public boolean reportAppStartUpInfoForSafeCheck(String str, String str2) {
        BdpLogger.i("BdpMiniAppServiceImpl", "reportAppStartUpInfoForSafeCheck", str, str2);
        return false;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public BdpResult<Boolean> checkJsbInvoke(String str, String str2, String str3) {
        BdpLogger.i("BdpMiniAppServiceImpl", "checkJsbInvoke", str, str2, str3);
        return new BdpResult<>(0, Boolean.TRUE);
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final void showRegionPickerView(Activity activity, RegionOptions regionOptions, String[] strArr, PickerStyleConfig pickerStyleConfig, final BdpRegionPickerCallback bdpRegionPickerCallback) {
        final RegionPicker regionPicker = new RegionPicker(activity, RegionOptions.getRegionLevel(regionOptions.getLevel()));
        regionPicker.setPickerStyle(pickerStyleConfig);
        regionPicker.setSelectedRegionItem(strArr);
        regionPicker.setWheelHead(regionOptions.getCustomItem());
        regionPicker.loadItems();
        regionPicker.show();
        regionPicker.setOnCancelListener(new OnCancelListener() { // from class: X.0x3I
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnCancelListener
            public final void onCancel() {
                bdpRegionPickerCallback.onCancel();
            }
        });
        regionPicker.setOnDismissListener(new ADListenerS717S0100000_35(bdpRegionPickerCallback, 0));
        regionPicker.setOnConfirmListener(new onConfirmListener() { // from class: X.0x3B
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.onConfirmListener
            public final void onConfirm(int[] iArr) {
                AddressInfo[] selectedRegionArray = regionPicker.getSelectedRegionArray();
                String[] strArr2 = new String[selectedRegionArray.length];
                String[] strArr3 = new String[selectedRegionArray.length];
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < selectedRegionArray.length; i++) {
                    strArr2[i] = selectedRegionArray[i].name;
                    strArr3[i] = selectedRegionArray[i].code;
                    sb.append(selectedRegionArray[i]);
                    sb.append(" ");
                }
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("showRegionPickerView", sb.toString());
                }
                bdpRegionPickerCallback.onConfirm(strArr2, strArr3);
            }
        });
        regionPicker.setOnWheelListener(new OnWheelListener() { // from class: X.0x3C
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnWheelListener
            public final void onWheeled(int i, int i2, Object obj) {
                bdpRegionPickerCallback.onWheeled(i, i2, obj);
            }
        });
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final boolean chooseLocationActivity(Activity activity, String str, Double d, Double d2, boolean z, final InterfaceC1803480wvH interfaceC1803480wvH) {
        Intent intent = new Intent(activity, (Class<?>) AppbrandChooseLocationActivity.class);
        intent.putExtra("latitude", d);
        intent.putExtra("longitude", d2);
        intent.putExtra("key_unique_id", str);
        intent.putExtra("poiOnly", z);
        new BdpActivityResultRequest(activity).startForResult(intent, new BdpActivityResultRequest.Callback() { // from class: X.0wvG
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public final void onActivityResult(int i, int i2, Intent intent2) {
                String stringExtra;
                if (i2 == 0) {
                    interfaceC1803480wvH.onCancel();
                    return;
                }
                if (intent2 == null) {
                    interfaceC1803480wvH.onFailed("result is null");
                    return;
                }
                if (i2 == -1) {
                    Serializable serializableExtra = intent2.getSerializableExtra("poi");
                    if (serializableExtra instanceof BdpPoiInfo) {
                        BdpPoiInfo bdpPoiInfo = (BdpPoiInfo) serializableExtra;
                        InterfaceC1803480wvH interfaceC1803480wvH2 = interfaceC1803480wvH;
                        BdpLatLng bdpLatLng = bdpPoiInfo.latLng;
                        interfaceC1803480wvH2.onResult(new ChooseLocationResultEntity(false, bdpLatLng.latitude, bdpLatLng.longitude, bdpPoiInfo.poiName, bdpPoiInfo.poiAddress));
                        return;
                    }
                } else if (i2 == 10 && (stringExtra = intent2.getStringExtra("emptyReason")) != null) {
                    interfaceC1803480wvH.onFailed(stringExtra);
                    return;
                }
                interfaceC1803480wvH.onFailed("unknown");
            }
        });
        return true;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService
    public final boolean openLocation(Activity activity, String str, String str2, String str3, double d, double d2, int i, String str4) {
        Intent intent = new Intent(activity, (Class<?>) AppbrandMapActivity.class);
        intent.putExtra("name", str2);
        intent.putExtra("address", str3);
        intent.putExtra("latitude", d);
        intent.putExtra("longitude", d2);
        intent.putExtra("scale", i);
        intent.putExtra("key_unique_id", str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        return true;
    }
}
