package com.bytedance.bdp.app.miniapp.bdpservice;

import X.C1800850wr2;
import X.InterfaceC1803480wvH;
import android.app.Activity;
import android.content.Context;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.module.AppBaseModule;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpRegionPickerCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.PickerStyleConfig;
import com.bytedance.bdp.serviceapi.hostimpl.helo.BdpHeloFeedBackAppInfo;
import com.tt.miniapp.component.nativeview.picker.wheel.RegionOptions;
import com.tt.miniapp.titlemenu.BdpMenuItem;
import com.tt.miniapphost.entity.AppLaunchInfo;
import com.tt.miniapphost.entity.DisableStateEntity;
import java.io.File;
import java.util.List;

/* loaded from: classes4.dex */
public interface BdpMiniAppService extends IBdpService {

    /* loaded from: classes30.dex */
    public interface InitCompleteListener {
        void onComplete();
    }

    void adaptHostWindowResume();

    DisableStateEntity checkExtraAppbrandDisableState(int i);

    BdpResult<Boolean> checkJsbInvoke(String str, String str2, String str3);

    boolean checkUpdateOfflineZip();

    boolean chooseLocationActivity(Activity activity, String str, Double d, Double d2, boolean z, InterfaceC1803480wvH interfaceC1803480wvH);

    List<BdpMenuItem> createMenuItems(BdpAppContext bdpAppContext, List<BdpMenuItem> list);

    void dismissLiveWindowView(Activity activity, String str, boolean z);

    boolean feedbackIntercept(Activity activity, BdpHeloFeedBackAppInfo bdpHeloFeedBackAppInfo);

    boolean forceLoginBeforeOpenMiniApp();

    AppContextConfig getAppContextConfig();

    List<AppLaunchInfo> getAppLaunchInfo();

    IClipManager getClipManager();

    List<AppBaseModule> getDefaultAppBaseModuleList();

    List<AppBaseModule> getExpandAppBaseModuleList();

    List<String> getJsbCheckBlockList();

    List<String> getJsbCheckWhiteList();

    LoadSoError getLoadSoError();

    File getMiniGameUserDir(Context context, String str);

    boolean getPayEnable();

    C1800850wr2 getPermissionCustomDialogMsgEntity();

    List<AppLaunchInfo> getRecommendList();

    StartModeConfig getStartModeConfig(SchemaInfo schemaInfo);

    boolean handleAppDisablePage(BdpAppContext bdpAppContext, Context context, String str);

    boolean ignoreWhiteListApiPermissionCheck();

    void initMiniApp(InitCompleteListener initCompleteListener);

    boolean interceptOpenWebUrl(Context context, String str);

    boolean isHideTitleMenuAboutItem();

    boolean isSlideActivity(String str);

    boolean isTitleBarMoreMenuVisible();

    boolean openLocation(Activity activity, String str, String str2, String str3, double d, double d2, int i, String str4);

    void pauseFeedPlayerAndCancelPlayTiming();

    boolean preloadEmptyProcessOnInit();

    boolean reportAppStartUpInfoForSafeCheck(String str, String str2);

    void showLiveWindowView(Activity activity, String str);

    boolean showReenterDialog(BdpAppContext bdpAppContext, Activity activity, String str, Runnable runnable);

    void showRegionPickerView(Activity activity, RegionOptions regionOptions, String[] strArr, PickerStyleConfig pickerStyleConfig, BdpRegionPickerCallback bdpRegionPickerCallback);

    boolean supportRequestCommonParamsInChildProcess();

    void watchAppContext(BdpAppContext bdpAppContext, String str);

    /* loaded from: classes30.dex */
    public static class LoadSoError {
        public LoadSoError(Throwable th, boolean z) {
        }
    }
}
