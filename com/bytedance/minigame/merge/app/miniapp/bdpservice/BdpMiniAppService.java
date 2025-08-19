package com.bytedance.minigame.merge.app.miniapp.bdpservice;

import X.AbstractC1806040wzP;
import X.C1800870wr4;
import X.C1801400wrv;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpRegionPickerCallback;
import com.bytedance.bdp.serviceapi.hostimpl.helo.BdpHeloFeedBackAppInfo;
import com.minigame.merge.miniapp.titlemenu.BdpMenuItem;
import com.tt.miniapphost.entity.AppLaunchInfo;
import com.tt.miniapphost.entity.DisableStateEntity;
import java.util.List;

/* loaded from: classes4.dex */
public interface BdpMiniAppService extends IBdpService {

    /* loaded from: classes30.dex */
    public interface BdpIncentiveCardResultListener {
        void onResult(int i, int i2);
    }

    /* loaded from: classes30.dex */
    public interface ChooseLocationCallback {
        void onCancel();

        void onFailed(String str);

        void onResult(C1801400wrv c1801400wrv);
    }

    /* loaded from: classes30.dex */
    public interface InitCompleteListener {
        void onComplete();
    }

    DisableStateEntity checkExtraAppbrandDisableState(int i);

    boolean chooseLocationActivity(Activity activity, String str, Double d, Double d2, ChooseLocationCallback chooseLocationCallback);

    List<BdpMenuItem> createMenuItems(BdpAppContext bdpAppContext, List<BdpMenuItem> list);

    void destroyLiveWindowView();

    void dismissLiveWindowView(String str, boolean z);

    boolean feedbackIntercept(Activity activity, BdpHeloFeedBackAppInfo bdpHeloFeedBackAppInfo);

    boolean forceLoginBeforeOpenMiniApp();

    List<AppLaunchInfo> getAppLaunchInfo();

    AbstractC1806040wzP getClipManager();

    boolean getPayEnable();

    C1800870wr4 getPermissionCustomDialogMsgEntity();

    List<AppLaunchInfo> getRecommendList();

    boolean handleAppDisablePage(Context context, String str);

    void initMiniApp(InitCompleteListener initCompleteListener);

    void initVmSdkIfNeed();

    boolean interceptOpenWebUrl(Context context, String str);

    boolean isHideTitleMenuAboutItem();

    boolean isSlideActivity(String str);

    boolean isTitleBarMoreMenuVisible();

    void joinGroup(Activity activity, String str, boolean z, String str2);

    void onFirstFramePaint();

    boolean openLocation(Activity activity, String str, String str2, String str3, double d, double d2, int i, String str4);

    boolean preloadEmptyProcessOnInit();

    void showIncentiveCard(BdpAppContext bdpAppContext, FragmentActivity fragmentActivity, int i, BdpIncentiveCardResultListener bdpIncentiveCardResultListener);

    void showLiveWindowView(BdpAppContext bdpAppContext, String str);

    boolean showReenterDialog(BdpAppContext bdpAppContext, Activity activity, String str, Runnable runnable);

    void showRegionPickerView(Activity activity, String str, String[] strArr, BdpRegionPickerCallback bdpRegionPickerCallback);

    boolean supportRequestCommonParamsInChildProcess();
}
