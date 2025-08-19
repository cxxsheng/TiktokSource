package com.tt.miniapp.livecast;

import X.C0XNL;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.devtool.BdpDevToolService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.mmkv.KVUtil;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.permission.ui.view.CheckItemView;
import com.tt.miniapp.process.bdpipc.BdpHostSupportService;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.view.popover.Popover;
import defpackage.v2;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS180S1200000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppLiveCastService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final void toastText(Context context, String str) {
        Companion.toastText(context, str);
    }

    @JvmStatic
    public static final void toastText(BdpAppContext bdpAppContext, int i) {
        Companion.toastText(bdpAppContext, i);
    }

    @JvmStatic
    public static final void toastText(BdpAppContext bdpAppContext, String str) {
        Companion.toastText(bdpAppContext, str);
    }

    public final void onViewResume() {
    }

    public final String getAudienceEnterPage() {
        return LiveCastStateManager.INSTANCE.getAudienceEnterPage();
    }

    public final boolean is1v6LiveCategory() {
        return TextUtils.equals(getLiveCategory(), "1v6");
    }

    public final boolean isPartyLiveCategory() {
        return TextUtils.equals(getLiveCategory(), "party");
    }

    public final boolean isSingleLiveCategory() {
        return TextUtils.equals(getLiveCategory(), "single");
    }

    public final void resumeLiveCastIfNeeded() {
        LiveCastController.INSTANCE.resumeLiveCastIfNeeded(getAppContext());
    }

    public final boolean isLiveAudience() {
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo == null) {
            return false;
        }
        return TextUtils.equals(schemeInfo.getScene(), "023010");
    }

    public final void preStartCast() {
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        if (isNotNeedCastSafeTip(currentActivity)) {
            realStartCast();
        } else {
            showCastingSafeTip();
        }
    }

    public final String getLiveCategory() {
        JSONObject bdpLog;
        String strOptString;
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo == null || (bdpLog = schemeInfo.getBdpLog()) == null || (strOptString = bdpLog.optString("live_category", "single")) == null) {
            return "";
        }
        return strOptString;
    }

    public final boolean isAuthorCasting() {
        if (isCastEnable()) {
            LiveCastController liveCastController = LiveCastController.INSTANCE;
            String appId = getAppContext().getAppInfo().getAppId();
            if (appId == null) {
                appId = "";
            }
            if (liveCastController.isLiveCasting(appId)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void tryStartCast() {
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        if (isSingleLiveCategory()) {
            if (isSingleLiveCastGuideNotRemind(currentActivity)) {
                realStartCast();
                return;
            } else {
                showSingleLiveCastGuildDialog(getAppContext());
                return;
            }
        }
        if (isCastConfirmNotRemind(currentActivity)) {
            preStartCast();
        } else {
            showCastConfirmDialog(getAppContext());
        }
    }

    public final void realStartCast() {
        showReturnToLiveGuideTip();
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity != null && !currentActivity.isFinishing()) {
            String appId = getAppContext().getAppInfo().getAppId();
            Chain<Throwable> chainStartLiveCast = LiveCastController.INSTANCE.startLiveCast(getAppContext(), true, 2);
            chainStartLiveCast.runOnMain();
            chainStartLiveCast.map(new ALambdaS180S1200000_11(this, appId, currentActivity, 45)).start();
            return;
        }
        BdpLogger.e("LiveCast_Service", "activity is finishing");
        Companion.toastText(getAppContext(), R.string.__res_0x7f1159ee);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [android.app.Dialog, com.tt.miniapp.livecast.MiniAppLiveCastService$showCastingSafeTip$dialog$1] */
    private final void showCastingSafeTip() {
        WindowManager.LayoutParams attributes;
        final Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        final int i = R.style.__res_0x7f12097e;
        final ?? r4 = new WindowAdapterDialog(currentActivity, i) { // from class: com.tt.miniapp.livecast.MiniAppLiveCastService$showCastingSafeTip$dialog$1
        };
        View viewInflate = LayoutInflater.from(currentActivity).inflate(R.layout.__res_0x7f0d24ef, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q3__res_0x7f0a711b);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q39);
        final CheckItemView checkItemView = (CheckItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q3__res_0x7f0a711a);
        checkItemView.setChecked(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: com.tt.miniapp.livecast.MiniAppLiveCastService.showCastingSafeTip.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_livecast_MiniAppLiveCastService$showCastingSafeTip$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_livecast_MiniAppLiveCastService$showCastingSafeTip$1__onClick$___twin___(View view) {
                MiniAppLiveCastService.this.realStartCast();
                dismiss();
            }

            public static void com_tt_miniapp_livecast_MiniAppLiveCastService$showCastingSafeTip$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2435911 viewOnClickListenerC2435911, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_livecast_MiniAppLiveCastService$showCastingSafeTip$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2435911, view);
                } else {
                    OperateMonitor.onClick(view, viewOnClickListenerC2435911.getClass().getName());
                    com_tt_miniapp_livecast_MiniAppLiveCastService$showCastingSafeTip$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2435911, view);
                }
            }

            public static void com_tt_miniapp_livecast_MiniAppLiveCastService$showCastingSafeTip$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2435911 viewOnClickListenerC2435911, View view) {
                String simpleName;
                viewOnClickListenerC2435911.com_tt_miniapp_livecast_MiniAppLiveCastService$showCastingSafeTip$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2435911.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.liv7.MiniAppLiveCastService$showCastingSafeTip$1", "com_tt_miniapp_livecast_MiniAppLiveCastService$showCastingSafeTip$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: com.tt.miniapp.livecast.MiniAppLiveCastService.showCastingSafeTip.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_livecast_MiniAppLiveCastService$showCastingSafeTip$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_livecast_MiniAppLiveCastService$showCastingSafeTip$2__onClick$___twin___(View view) {
                BdpLogger.i("LiveCast_Service", "click to notification settings");
                LiveCastUtil.openNotificationPolicySetting(currentActivity);
                dismiss();
            }

            public static void com_tt_miniapp_livecast_MiniAppLiveCastService$showCastingSafeTip$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2435922 viewOnClickListenerC2435922, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_livecast_MiniAppLiveCastService$showCastingSafeTip$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2435922, view);
                } else {
                    OperateMonitor.onClick(view, viewOnClickListenerC2435922.getClass().getName());
                    com_tt_miniapp_livecast_MiniAppLiveCastService$showCastingSafeTip$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2435922, view);
                }
            }

            public static void com_tt_miniapp_livecast_MiniAppLiveCastService$showCastingSafeTip$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2435922 viewOnClickListenerC2435922, View view) {
                String simpleName;
                viewOnClickListenerC2435922.com_tt_miniapp_livecast_MiniAppLiveCastService$showCastingSafeTip$2__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2435922.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.liv7.MiniAppLiveCastService$showCastingSafeTip$2", "com_tt_miniapp_livecast_MiniAppLiveCastService$showCastingSafeTip$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(r4, new DialogInterface.OnDismissListener() { // from class: com.tt.miniapp.livecast.MiniAppLiveCastService.showCastingSafeTip.3
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                if (checkItemView.isChecked()) {
                    this.recordNotNeedCastSafeTip(currentActivity);
                }
            }
        });
        r4.setContentView(viewInflate);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(r4);
        Window window = r4.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new BitmapDrawable());
        }
        Window window2 = r4.getWindow();
        if (window2 != null && (attributes = window2.getAttributes()) != null) {
            attributes.gravity = 17;
        }
        Window window3 = r4.getWindow();
        if (window3 != null) {
            window3.setLayout(WindowAdapterUtil.getScreenAvailableWidth(currentActivity), -2);
        }
    }

    public final boolean isCastEnable() {
        boolean z;
        if (DebugUtil.isLocalTest() && ((BdpDevToolService) BdpManager.getInst().getService(BdpDevToolService.class)).skipLiveCastWhiteCheck()) {
            return true;
        }
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo == null) {
            return false;
        }
        boolean zEquals = TextUtils.equals(schemeInfo.getScene(), "023009");
        boolean zAreEqual = Intrinsics.areEqual(schemeInfo.getCustomField("enable_recorder_ability", "0"), ProfileManager.VERSION);
        MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
        if (metaInfo != null) {
            z = metaInfo.enableLiveCast;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isCastEnable, isLiveAuthor = ");
        sb.append(zEquals);
        sb.append(" isHostEnable = ");
        sb.append(zAreEqual);
        sb.append(" isInnerEnable = ");
        sb.append(z);
        BdpLogger.i("LiveCast_Service", StringBuilderCache.release(sb));
        if (zEquals && zAreEqual && z) {
            return true;
        }
        return false;
    }

    public final void showReturnToLiveGuideTip() {
        String string;
        AppbrandSinglePage currentPage;
        recordFirstLiveCasting(getAppContext().getApplicationContext());
        Popover.Builder builder = new Popover.Builder(getAppContext());
        builder.mAdjustWithinScreen(true);
        builder.setOutSideTouchable(true);
        builder.setNeedOverShoot(true);
        builder.setNeedInAnimation(true);
        builder.setNeedOutAnimation(true);
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null || (string = currentActivity.getString(R.string.__res_0x7f1159f1)) == null) {
            string = "";
        }
        builder.setBubbleText(string);
        Typeface typefaceCreate = Typeface.create("sans-serif", 1);
        Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(\"sans-serif\", Typeface.BOLD)");
        builder.setTypeface(typefaceCreate);
        builder.setYOffset(4);
        builder.setOnShowListener(new Popover.OnBubbleShowListener() { // from class: com.tt.miniapp.livecast.MiniAppLiveCastService$showReturnToLiveGuideTip$popOver$1
            @Override // com.tt.miniapp.view.popover.Popover.OnBubbleShowListener
            public void bubbleShow() {
            }
        });
        builder.setOnClickListener(new Popover.OnBubbleClickListener() { // from class: com.tt.miniapp.livecast.MiniAppLiveCastService$showReturnToLiveGuideTip$popOver$2
            @Override // com.tt.miniapp.view.popover.Popover.OnBubbleClickListener
            public void clickBubble() {
            }
        });
        builder.setOnDismissListener(new Popover.OnBubbleDismissListener() { // from class: com.tt.miniapp.livecast.MiniAppLiveCastService$showReturnToLiveGuideTip$popOver$3
            @Override // com.tt.miniapp.view.popover.Popover.OnBubbleDismissListener
            public void bubbleDismiss() {
            }
        });
        final Popover popoverBuild = builder.build();
        if (popoverBuild != null) {
            AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
            if (topNormalViewWindow != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null && currentPage.getTitleBar() != null) {
                popoverBuild.show(currentPage.getTitleBar().getCloseIcon(), 80, true);
            }
        } else {
            popoverBuild = null;
        }
        BdpPool.postMain(PageSessionHandleDelay.DEFAULT, new Runnable() { // from class: com.tt.miniapp.livecast.MiniAppLiveCastService.showReturnToLiveGuideTip.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Popover popover = popoverBuild;
                if (popover != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(popover);
                }
            }
        });
    }

    public final void setAudienceEnterPage(String str) {
        LiveCastStateManager.INSTANCE.setAudienceEnterPage(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppLiveCastService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    private final boolean isCastConfirmNotRemind(Context context) {
        return KVUtil.getSharedPreferences(context, "miniapp_live_cast").getBoolean("not_need_cast_confirm", false);
    }

    private final boolean isNotNeedCastSafeTip(Context context) {
        return KVUtil.getSharedPreferences(context, "miniapp_live_cast").getBoolean("not_need_cast_safe_tip", false);
    }

    private final boolean isSingleLiveCastGuideNotRemind(Context context) {
        return KVUtil.getSharedPreferences(context, "miniapp_live_cast").getBoolean("not_need_single_cast_guide", false);
    }

    public final boolean isFirstLiveCasting(Context context) {
        return KVUtil.getSharedPreferences(context, "miniapp_live_cast").getBoolean("is_first_casting", true);
    }

    private final void recordFirstLiveCasting(Context context) {
        KVUtil.getSharedPreferences(context, "miniapp_live_cast").edit().putBoolean("is_first_casting", false).apply();
    }

    public final void prefetchCastGuideImage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).prefetchImage(context, new BdpLoadImageOptions(getCastGuideImage(context)));
    }

    public final void recordCastConfirmNotRemind(Context context) {
        KVUtil.getSharedPreferences(context, "miniapp_live_cast").edit().putBoolean("not_need_cast_confirm", true).apply();
    }

    public final void recordNotNeedCastSafeTip(Context context) {
        KVUtil.getSharedPreferences(context, "miniapp_live_cast").edit().putBoolean("not_need_cast_safe_tip", true).apply();
    }

    public final void recordSingleLiveCastGuideNotRemind(Context context) {
        KVUtil.getSharedPreferences(context, "miniapp_live_cast").edit().putBoolean("not_need_single_cast_guide", true).apply();
    }

    public final void tryStopCast(String endSource) {
        Intrinsics.checkNotNullParameter(endSource, "endSource");
        showCastStopConfirmDialog(endSource, null);
    }

    public final void sendOnAppRoute(String pageUrl) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendOnAppRoute, pageUrl: ");
        sb.append(pageUrl);
        BdpLogger.i("LiveCast_Service", StringBuilderCache.release(sb));
        ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).sendAuthorLiveCastingPageChanged(getAppContext().getAppInfo().getAppId(), pageUrl);
    }

    private final String getCastGuideImage(Context context) {
        JSONObject jSONObject = SettingsDAO.getJSONObject(context, Settings.BDP_SCREEN_RECORD);
        String strOptString = "";
        if (jSONObject != null) {
            String liveCategory = getLiveCategory();
            int iHashCode = liveCategory.hashCode();
            if (iHashCode != -902265784) {
                if (iHashCode != 50801) {
                    if (iHashCode == 106437350 && liveCategory.equals("party")) {
                        strOptString = jSONObject.optString("gudie_image_url_for_1v8");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "json.optString(\"gudie_image_url_for_1v8\")");
                    }
                } else if (liveCategory.equals("1v6")) {
                    strOptString = jSONObject.optString("gudie_image_url_for_1v6");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "json.optString(\"gudie_image_url_for_1v6\")");
                }
            } else if (liveCategory.equals("single")) {
                strOptString = jSONObject.optString("gudie_image_url_for_single");
                Intrinsics.checkNotNullExpressionValue(strOptString, "json.optString(\"gudie_image_url_for_single\")");
            }
        }
        if (TextUtils.isEmpty(strOptString)) {
            String liveCategory2 = getLiveCategory();
            int iHashCode2 = liveCategory2.hashCode();
            if (iHashCode2 != -902265784) {
                if (iHashCode2 != 50801) {
                    if (iHashCode2 == 106437350 && liveCategory2.equals("party")) {
                        return "https://lf3-static.bytednsdoc.com/obj/eden-cn/wllkeh7nuptvhfnuvog/timor_screen_record_guide/screen_record_guide_1v8.png";
                    }
                    return strOptString;
                }
                if (!liveCategory2.equals("1v6")) {
                    return strOptString;
                }
                return "https://lf3-static.bytednsdoc.com/obj/eden-cn/wllkeh7nuptvhfnuvog/timor_screen_record_guide/screen_record_guide_1v6.png";
            }
            if (!liveCategory2.equals("single")) {
                return strOptString;
            }
            return "https://lf3-static.bytednsdoc.com/obj/eden-cn/nuvjphovhps/single_live_cast_guide_v2.png";
        }
        return strOptString;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [android.app.Dialog, com.tt.miniapp.livecast.MiniAppLiveCastService$showCastConfirmDialog$dialog$1] */
    private final void showCastConfirmDialog(final BdpAppContext bdpAppContext) {
        final Activity currentActivity = bdpAppContext.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        final int i = R.style.__res_0x7f12097e;
        final ?? r3 = new WindowAdapterDialog(currentActivity, i) { // from class: com.tt.miniapp.livecast.MiniAppLiveCastService$showCastConfirmDialog$dialog$1
        };
        View viewInflate = LayoutInflater.from(currentActivity).inflate(R.layout.__res_0x7f0d24ed, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q75);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q78);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q3q);
        final CheckItemView checkItemView = (CheckItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q2g);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q3r);
        checkItemView.setChecked(false);
        checkItemView.setOnCheckedChangeListener(new CheckItemView.OnCheckedChangedListener() { // from class: com.tt.miniapp.livecast.MiniAppLiveCastService.showCastConfirmDialog.1
            @Override // com.tt.miniapp.permission.ui.view.CheckItemView.OnCheckedChangedListener
            public final void onCheckedChanged(CheckItemView checkItemView2, boolean z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCheckedChange, isChecked = ");
                sb.append(z);
                BdpLogger.i("LiveCast_Service", StringBuilderCache.release(sb));
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: com.tt.miniapp.livecast.MiniAppLiveCastService.showCastConfirmDialog.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_livecast_MiniAppLiveCastService$showCastConfirmDialog$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_livecast_MiniAppLiveCastService$showCastConfirmDialog$2__onClick$___twin___(View view) {
                BdpLogger.d("LiveCast_Service", "onCancelClick");
                dismiss();
                BdpPool.runOnAsyncIfMain(new ALambdaS536S0200000_11(bdpAppContext, checkItemView, NitaOptAB.OPEN_ALL));
            }

            public static void com_tt_miniapp_livecast_MiniAppLiveCastService$showCastConfirmDialog$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_livecast_MiniAppLiveCastService$showCastConfirmDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass2.getClass().getName());
                    com_tt_miniapp_livecast_MiniAppLiveCastService$showCastConfirmDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                }
            }

            public static void com_tt_miniapp_livecast_MiniAppLiveCastService$showCastConfirmDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                String simpleName;
                anonymousClass2.com_tt_miniapp_livecast_MiniAppLiveCastService$showCastConfirmDialog$2__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.liv7.MiniAppLiveCastService$showCastConfirmDialog$2", "com_tt_miniapp_livecast_MiniAppLiveCastService$showCastConfirmDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: com.tt.miniapp.livecast.MiniAppLiveCastService.showCastConfirmDialog.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_livecast_MiniAppLiveCastService$showCastConfirmDialog$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_livecast_MiniAppLiveCastService$showCastConfirmDialog$3__onClick$___twin___(View view) {
                BdpLogger.d("LiveCast_Service", "onConfirm");
                MiniAppLiveCastService.this.preStartCast();
                dismiss();
                BdpPool.runOnAsyncIfMain(new ALambdaS536S0200000_11(bdpAppContext, checkItemView, 128));
            }

            public static void com_tt_miniapp_livecast_MiniAppLiveCastService$showCastConfirmDialog$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_livecast_MiniAppLiveCastService$showCastConfirmDialog$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass3.getClass().getName());
                    com_tt_miniapp_livecast_MiniAppLiveCastService$showCastConfirmDialog$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                }
            }

            public static void com_tt_miniapp_livecast_MiniAppLiveCastService$showCastConfirmDialog$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                String simpleName;
                anonymousClass3.com_tt_miniapp_livecast_MiniAppLiveCastService$showCastConfirmDialog$3__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass3.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.liv7.MiniAppLiveCastService$showCastConfirmDialog$3", "com_tt_miniapp_livecast_MiniAppLiveCastService$showCastConfirmDialog$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new View.OnClickListener() { // from class: com.tt.miniapp.livecast.MiniAppLiveCastService.showCastConfirmDialog.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_livecast_MiniAppLiveCastService$showCastConfirmDialog$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_livecast_MiniAppLiveCastService$showCastConfirmDialog$4__onClick$___twin___(View view) {
                BdpLogger.d("LiveCast_Service", "close click");
                dismiss();
            }

            public static void com_tt_miniapp_livecast_MiniAppLiveCastService$showCastConfirmDialog$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass4 anonymousClass4, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_livecast_MiniAppLiveCastService$showCastConfirmDialog$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass4.getClass().getName());
                    com_tt_miniapp_livecast_MiniAppLiveCastService$showCastConfirmDialog$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view);
                }
            }

            public static void com_tt_miniapp_livecast_MiniAppLiveCastService$showCastConfirmDialog$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass4 anonymousClass4, View view) {
                String simpleName;
                anonymousClass4.com_tt_miniapp_livecast_MiniAppLiveCastService$showCastConfirmDialog$4__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass4.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.liv7.MiniAppLiveCastService$showCastConfirmDialog$4", "com_tt_miniapp_livecast_MiniAppLiveCastService$showCastConfirmDialog$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        r3.setContentView(viewInflate);
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(r3, new DialogInterface.OnCancelListener() { // from class: com.tt.miniapp.livecast.MiniAppLiveCastService.showCastConfirmDialog.5
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                BdpLogger.d("LiveCast_Service", "onCancel");
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(r3, new DialogInterface.OnDismissListener() { // from class: com.tt.miniapp.livecast.MiniAppLiveCastService.showCastConfirmDialog.6
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                BdpLogger.i("LiveCast_Service", "onDismiss");
                if (checkItemView.isChecked()) {
                    this.recordCastConfirmNotRemind(currentActivity);
                }
            }
        });
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(getCastGuideImage(currentActivity));
        bdpLoadImageOptions.into(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(currentActivity, bdpLoadImageOptions);
        BdpPool.postMain(100L, new Runnable() { // from class: com.tt.miniapp.livecast.MiniAppLiveCastService.showCastConfirmDialog.7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                WindowManager.LayoutParams attributes;
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(r3);
                Window window = getWindow();
                if (window != null) {
                    window.setBackgroundDrawable(new BitmapDrawable());
                }
                Window window2 = getWindow();
                if (window2 != null && (attributes = window2.getAttributes()) != null) {
                    attributes.gravity = 80;
                }
                Window window3 = getWindow();
                if (window3 != null) {
                    window3.setLayout(WindowAdapterUtil.getScreenAvailableWidth(currentActivity), -2);
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [android.app.Dialog, com.tt.miniapp.livecast.MiniAppLiveCastService$showSingleLiveCastGuildDialog$dialog$1] */
    private final void showSingleLiveCastGuildDialog(final BdpAppContext bdpAppContext) {
        final Activity currentActivity = bdpAppContext.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        final int i = R.style.__res_0x7f12097e;
        final ?? r3 = new WindowAdapterDialog(currentActivity, i) { // from class: com.tt.miniapp.livecast.MiniAppLiveCastService$showSingleLiveCastGuildDialog$dialog$1
        };
        View viewInflate = LayoutInflater.from(currentActivity).inflate(R.layout.__res_0x7f0d251d, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q3v);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q8b);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q7__res_0x7f0a71ba);
        final CheckItemView checkItemView = (CheckItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q2h);
        checkItemView.setChecked(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: com.tt.miniapp.livecast.MiniAppLiveCastService.showSingleLiveCastGuildDialog.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_livecast_MiniAppLiveCastService$showSingleLiveCastGuildDialog$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_livecast_MiniAppLiveCastService$showSingleLiveCastGuildDialog$1__onClick$___twin___(View view) {
                BdpLogger.d("LiveCast_Service", "confirm to start single live cast");
                BdpPool.runOnAsyncIfMain(new ALambdaS536S0200000_11(bdpAppContext, checkItemView, 129));
                MiniAppLiveCastService.this.realStartCast();
                dismiss();
            }

            public static void com_tt_miniapp_livecast_MiniAppLiveCastService$showSingleLiveCastGuildDialog$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2435951 viewOnClickListenerC2435951, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_livecast_MiniAppLiveCastService$showSingleLiveCastGuildDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2435951, view);
                } else {
                    OperateMonitor.onClick(view, viewOnClickListenerC2435951.getClass().getName());
                    com_tt_miniapp_livecast_MiniAppLiveCastService$showSingleLiveCastGuildDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2435951, view);
                }
            }

            public static void com_tt_miniapp_livecast_MiniAppLiveCastService$showSingleLiveCastGuildDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2435951 viewOnClickListenerC2435951, View view) {
                String simpleName;
                viewOnClickListenerC2435951.com_tt_miniapp_livecast_MiniAppLiveCastService$showSingleLiveCastGuildDialog$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2435951.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.liv7.MiniAppLiveCastService$showSingleLiveCastGuildDialog$1", "com_tt_miniapp_livecast_MiniAppLiveCastService$showSingleLiveCastGuildDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new View.OnClickListener() { // from class: com.tt.miniapp.livecast.MiniAppLiveCastService.showSingleLiveCastGuildDialog.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_livecast_MiniAppLiveCastService$showSingleLiveCastGuildDialog$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_livecast_MiniAppLiveCastService$showSingleLiveCastGuildDialog$2__onClick$___twin___(View view) {
                BdpLogger.d("LiveCast_Service", "cancel to start single live cast");
                dismiss();
                BdpPool.runOnAsyncIfMain(new ALambdaS536S0200000_11(bdpAppContext, checkItemView, 130));
            }

            public static void com_tt_miniapp_livecast_MiniAppLiveCastService$showSingleLiveCastGuildDialog$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2435962 viewOnClickListenerC2435962, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_livecast_MiniAppLiveCastService$showSingleLiveCastGuildDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2435962, view);
                } else {
                    OperateMonitor.onClick(view, viewOnClickListenerC2435962.getClass().getName());
                    com_tt_miniapp_livecast_MiniAppLiveCastService$showSingleLiveCastGuildDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2435962, view);
                }
            }

            public static void com_tt_miniapp_livecast_MiniAppLiveCastService$showSingleLiveCastGuildDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2435962 viewOnClickListenerC2435962, View view) {
                String simpleName;
                viewOnClickListenerC2435962.com_tt_miniapp_livecast_MiniAppLiveCastService$showSingleLiveCastGuildDialog$2__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2435962.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.liv7.MiniAppLiveCastService$showSingleLiveCastGuildDialog$2", "com_tt_miniapp_livecast_MiniAppLiveCastService$showSingleLiveCastGuildDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        r3.setContentView(viewInflate);
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(r3, new DialogInterface.OnCancelListener() { // from class: com.tt.miniapp.livecast.MiniAppLiveCastService.showSingleLiveCastGuildDialog.3
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                BdpLogger.d("LiveCast_Service", "single live cast onCancel");
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(r3, new DialogInterface.OnDismissListener() { // from class: com.tt.miniapp.livecast.MiniAppLiveCastService.showSingleLiveCastGuildDialog.4
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                BdpLogger.i("LiveCast_Service", "single live cast onDismiss");
                if (checkItemView.isChecked()) {
                    this.recordSingleLiveCastGuideNotRemind(currentActivity);
                }
            }
        });
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(getCastGuideImage(currentActivity));
        bdpLoadImageOptions.into(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(currentActivity, bdpLoadImageOptions);
        BdpPool.postMain(100L, new Runnable() { // from class: com.tt.miniapp.livecast.MiniAppLiveCastService.showSingleLiveCastGuildDialog.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                WindowManager.LayoutParams attributes;
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(r3);
                Window window = getWindow();
                if (window != null) {
                    window.setBackgroundDrawable(new BitmapDrawable());
                }
                Window window2 = getWindow();
                if (window2 != null && (attributes = window2.getAttributes()) != null) {
                    attributes.gravity = 80;
                }
                Window window3 = getWindow();
                if (window3 != null) {
                    window3.setLayout(WindowAdapterUtil.getScreenAvailableWidth(currentActivity), -2);
                }
            }
        });
    }

    public static final class Companion {
        @JvmStatic
        public final void toastText(Context context, String errMsg) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            DuxToast.showText(context, errMsg, 17, 0, 0, 0, 0);
        }

        @JvmStatic
        public final void toastText(BdpAppContext appContext, String errMsg) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            toastText(appContext.getApplicationContext(), errMsg);
        }

        @JvmStatic
        public final void toastText(BdpAppContext appContext, int i) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            String string = appContext.getApplicationContext().getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "appContext.applicationContext.getString(resId)");
            toastText(appContext, string);
        }
    }

    private final void showCastStopConfirmDialog(final String str, final Runnable runnable) {
        WindowManager.LayoutParams attributes;
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        final Dialog dialog = new Dialog(currentActivity, R.style.__res_0x7f12097e);
        View viewInflate = LayoutInflater.from(currentActivity).inflate(R.layout.__res_0x7f0d24f0, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q4d);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q4f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: com.tt.miniapp.livecast.MiniAppLiveCastService.showCastStopConfirmDialog.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_livecast_MiniAppLiveCastService$showCastStopConfirmDialog$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_livecast_MiniAppLiveCastService$showCastStopConfirmDialog$1__onClick$___twin___(View view) {
                dialog.dismiss();
            }

            public static void com_tt_miniapp_livecast_MiniAppLiveCastService$showCastStopConfirmDialog$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2435891 viewOnClickListenerC2435891, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_livecast_MiniAppLiveCastService$showCastStopConfirmDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2435891, view);
                } else {
                    OperateMonitor.onClick(view, viewOnClickListenerC2435891.getClass().getName());
                    com_tt_miniapp_livecast_MiniAppLiveCastService$showCastStopConfirmDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2435891, view);
                }
            }

            public static void com_tt_miniapp_livecast_MiniAppLiveCastService$showCastStopConfirmDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2435891 viewOnClickListenerC2435891, View view) {
                String simpleName;
                viewOnClickListenerC2435891.com_tt_miniapp_livecast_MiniAppLiveCastService$showCastStopConfirmDialog$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2435891.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.liv7.MiniAppLiveCastService$showCastStopConfirmDialog$1", "com_tt_miniapp_livecast_MiniAppLiveCastService$showCastStopConfirmDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: com.tt.miniapp.livecast.MiniAppLiveCastService.showCastStopConfirmDialog.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_livecast_MiniAppLiveCastService$showCastStopConfirmDialog$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_livecast_MiniAppLiveCastService$showCastStopConfirmDialog$2__onClick$___twin___(View view) {
                MiniAppLiveCastService.this.realStopCast(dialog, str, runnable);
            }

            public static void com_tt_miniapp_livecast_MiniAppLiveCastService$showCastStopConfirmDialog$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2435902 viewOnClickListenerC2435902, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_livecast_MiniAppLiveCastService$showCastStopConfirmDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2435902, view);
                } else {
                    OperateMonitor.onClick(view, viewOnClickListenerC2435902.getClass().getName());
                    com_tt_miniapp_livecast_MiniAppLiveCastService$showCastStopConfirmDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2435902, view);
                }
            }

            public static void com_tt_miniapp_livecast_MiniAppLiveCastService$showCastStopConfirmDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2435902 viewOnClickListenerC2435902, View view) {
                String simpleName;
                viewOnClickListenerC2435902.com_tt_miniapp_livecast_MiniAppLiveCastService$showCastStopConfirmDialog$2__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2435902.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.liv7.MiniAppLiveCastService$showCastStopConfirmDialog$2", "com_tt_miniapp_livecast_MiniAppLiveCastService$showCastStopConfirmDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        dialog.setContentView(viewInflate);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new BitmapDrawable());
        }
        Window window2 = dialog.getWindow();
        if (window2 != null && (attributes = window2.getAttributes()) != null) {
            attributes.gravity = 17;
        }
        Window window3 = dialog.getWindow();
        if (window3 != null) {
            window3.setLayout(DensityUtil.dip2px(currentActivity, 280.0f), -2);
        }
    }

    public final void tryStopCast(String endSource, boolean z, Runnable runnable) {
        Intrinsics.checkNotNullParameter(endSource, "endSource");
        if (z) {
            realStopCast(null, endSource, runnable);
        } else {
            showCastStopConfirmDialog(endSource, runnable);
        }
    }

    public final void realStopCast(Dialog dialog, String str, Runnable runnable) {
        Chain<Throwable> chainStopLiveCast = LiveCastController.INSTANCE.stopLiveCast(getAppContext(), str);
        chainStopLiveCast.runOnMain();
        chainStopLiveCast.map(new ALambdaS180S1200000_11(dialog, str, runnable, 46)).start();
    }
}
