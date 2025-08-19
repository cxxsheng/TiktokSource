package com.bytedance.minigame.merge.app.miniapp.bdpservice.impl;

import X.AbstractC1806040wzP;
import X.AsyncTaskC1803800wvn;
import X.C1800870wr4;
import X.C1800880wr5;
import X.C1801400wrv;
import X.C1808400x3D;
import X.C1808430x3G;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.model.BdpLatLng;
import com.byted.mgl.merge.service.model.BdpPoiInfo;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpRegionPickerCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.AddressInfo;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnCancelListener;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnWheelListener;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.onConfirmListener;
import com.bytedance.bdp.serviceapi.hostimpl.helo.BdpHeloFeedBackAppInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService;
import com.minigame.merge.miniapp.map.AppbrandChooseLocationActivity;
import com.minigame.merge.miniapp.map.AppbrandMapActivity;
import com.minigame.merge.miniapp.titlemenu.BdpMenuItem;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import com.tt.miniapp.offlinezip.OfflineZipManager;
import com.tt.miniapp.offlinezip.OnOfflineResourceCheckAvailableListener;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.entity.AppLaunchInfo;
import com.tt.miniapphost.entity.DisableStateEntity;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes30.dex */
public class BdpMiniAppServiceImpl implements BdpMiniAppService {
    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public DisableStateEntity checkExtraAppbrandDisableState(int i) {
        return null;
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public List<BdpMenuItem> createMenuItems(BdpAppContext bdpAppContext, List<BdpMenuItem> list) {
        return list;
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public void destroyLiveWindowView() {
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public void dismissLiveWindowView(String str, boolean z) {
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public boolean feedbackIntercept(Activity activity, BdpHeloFeedBackAppInfo bdpHeloFeedBackAppInfo) {
        return false;
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public boolean forceLoginBeforeOpenMiniApp() {
        return false;
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public List<AppLaunchInfo> getAppLaunchInfo() {
        return null;
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public AbstractC1806040wzP getClipManager() {
        return null;
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public boolean getPayEnable() {
        return true;
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public List<AppLaunchInfo> getRecommendList() {
        return null;
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public boolean handleAppDisablePage(Context context, String str) {
        return false;
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public void initMiniApp(BdpMiniAppService.InitCompleteListener initCompleteListener) {
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public void initVmSdkIfNeed() {
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public boolean interceptOpenWebUrl(Context context, String str) {
        return false;
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public boolean isHideTitleMenuAboutItem() {
        return false;
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public boolean isSlideActivity(String str) {
        return false;
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public boolean isTitleBarMoreMenuVisible() {
        return true;
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public void joinGroup(Activity activity, String str, boolean z, String str2) {
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public void onFirstFramePaint() {
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public boolean preloadEmptyProcessOnInit() {
        return true;
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public void showIncentiveCard(BdpAppContext bdpAppContext, FragmentActivity fragmentActivity, int i, BdpMiniAppService.BdpIncentiveCardResultListener bdpIncentiveCardResultListener) {
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public void showLiveWindowView(BdpAppContext bdpAppContext, String str) {
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public boolean showReenterDialog(BdpAppContext bdpAppContext, Activity activity, String str, Runnable runnable) {
        return false;
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public boolean supportRequestCommonParamsInChildProcess() {
        return false;
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public C1800870wr4 getPermissionCustomDialogMsgEntity() {
        return new C1800870wr4(new C1800880wr5());
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public void showRegionPickerView(Activity activity, String str, String[] strArr, final BdpRegionPickerCallback bdpRegionPickerCallback) {
        final C1808430x3G c1808430x3G = new C1808430x3G(activity);
        c1808430x3G.c = new String[3];
        for (int i = 0; i < strArr.length; i++) {
            String[] strArr2 = c1808430x3G.c;
            if (i >= strArr2.length) {
                break;
            }
            strArr2[i] = strArr[i];
        }
        if (str != null) {
            c1808430x3G.b = new AddressInfo(str, "", "");
            c1808430x3G.e = new AddressInfo(str, "", "");
            c1808430x3G.f = new AddressInfo(str, "", "");
        }
        final AsyncTaskC1803800wvn asyncTaskC1803800wvn = new AsyncTaskC1803800wvn(c1808430x3G.a, new C1808400x3D(c1808430x3G));
        OfflineZipManager.INSTANCE.loadOfflineResource(c1808430x3G.a, "address", "micro_game", new OnOfflineResourceCheckAvailableListener() { // from class: X.0wvp
            @Override // com.tt.miniapp.offlinezip.OnOfflineResourceCheckAvailableListener
            public final void onComplete(boolean z) {
                AsyncTaskHook.execute(asyncTaskC1803800wvn, "province");
            }
        });
        c1808430x3G.show();
        c1808430x3G.setOnCancelListener(new OnCancelListener() { // from class: com.bytedance.minigame.merge.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl.1
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnCancelListener
            public void onCancel() {
                bdpRegionPickerCallback.onCancel();
            }
        });
        c1808430x3G.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bytedance.minigame.merge.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl.2
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                bdpRegionPickerCallback.onCancel();
            }
        });
        c1808430x3G.setOnConfirmListener(new onConfirmListener() { // from class: com.bytedance.minigame.merge.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl.3
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.onConfirmListener
            public void onConfirm(int[] iArr) {
                C1808430x3G c1808430x3G2 = c1808430x3G;
                AddressInfo[] addressInfoArr = {c1808430x3G2.d, c1808430x3G2.e, c1808430x3G2.f};
                StringBuilder sb = StringBuilderCache.get();
                sb.append(addressInfoArr[0]);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(addressInfoArr[1]);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(addressInfoArr[1]);
                AppBrandLogger.d("showRegionPickerView", StringBuilderCache.release(sb));
                bdpRegionPickerCallback.onConfirm(new String[]{addressInfoArr[0].name, addressInfoArr[1].name, addressInfoArr[2].name}, new String[]{addressInfoArr[0].code, addressInfoArr[1].code, addressInfoArr[2].code});
            }
        });
        c1808430x3G.setOnWheelListener(new OnWheelListener() { // from class: com.bytedance.minigame.merge.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl.4
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnWheelListener
            public void onWheeled(int i2, int i3, Object obj) {
                bdpRegionPickerCallback.onWheeled(i2, i3, obj);
            }
        });
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public boolean chooseLocationActivity(Activity activity, String str, Double d, Double d2, final BdpMiniAppService.ChooseLocationCallback chooseLocationCallback) {
        Intent intent = new Intent(activity, (Class<?>) AppbrandChooseLocationActivity.class);
        intent.putExtra("latitude", d);
        intent.putExtra("longitude", d2);
        intent.putExtra("uniqueId", str);
        new BdpActivityResultRequest(activity).startForResult(intent, new BdpActivityResultRequest.Callback() { // from class: com.bytedance.minigame.merge.app.miniapp.bdpservice.impl.BdpMiniAppServiceImpl.5
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public void onActivityResult(int i, int i2, Intent intent2) {
                if (i2 == 0) {
                    chooseLocationCallback.onCancel();
                    return;
                }
                if (intent2 == null) {
                    chooseLocationCallback.onCancel();
                    return;
                }
                if (i2 == -1) {
                    Serializable serializableExtra = intent2.getSerializableExtra("poi");
                    if (serializableExtra instanceof BdpPoiInfo) {
                        BdpPoiInfo bdpPoiInfo = (BdpPoiInfo) serializableExtra;
                        BdpMiniAppService.ChooseLocationCallback chooseLocationCallback2 = chooseLocationCallback;
                        BdpLatLng bdpLatLng = bdpPoiInfo.latLng;
                        chooseLocationCallback2.onResult(new C1801400wrv(bdpLatLng.latitude, bdpLatLng.longitude, bdpPoiInfo.poiName, bdpPoiInfo.poiAddress));
                        return;
                    }
                }
                chooseLocationCallback.onFailed("unknown");
            }
        });
        return true;
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService
    public boolean openLocation(Activity activity, String str, String str2, String str3, double d, double d2, int i, String str4) {
        Intent intent = new Intent(activity, (Class<?>) AppbrandMapActivity.class);
        intent.putExtra("name", str2);
        intent.putExtra("address", str3);
        intent.putExtra("latitude", d);
        intent.putExtra("longitude", d2);
        intent.putExtra("scale", i);
        intent.putExtra("uniqueId", str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        return true;
    }
}
