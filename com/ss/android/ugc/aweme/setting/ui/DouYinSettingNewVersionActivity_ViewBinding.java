package com.ss.android.ugc.aweme.setting.ui;

import O.O;
import X.C0FVR;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.FollowerDetail;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.SettingMainServiceImpl;
import com.ss.android.ugc.aweme.setting.theme.ThemeSwitchActivity;
import com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity;
import com.ss.android.ugc.aweme.setting.ui.widget.SelfInfoItemView;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class DouYinSettingNewVersionActivity_ViewBinding implements Unbinder {
    public DouYinSettingNewVersionActivity LIZ;
    public View LIZIZ;
    public View LIZJ;
    public View LIZLLL;
    public View LJ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        DouYinSettingNewVersionActivity douYinSettingNewVersionActivity = this.LIZ;
        if (douYinSettingNewVersionActivity != null) {
            this.LIZ = null;
            douYinSettingNewVersionActivity.x1 = null;
            douYinSettingNewVersionActivity.y1 = null;
            douYinSettingNewVersionActivity.C1 = null;
            douYinSettingNewVersionActivity.H1 = null;
            douYinSettingNewVersionActivity.L1 = null;
            douYinSettingNewVersionActivity.P1 = null;
            douYinSettingNewVersionActivity.T1 = null;
            douYinSettingNewVersionActivity.V1 = null;
            douYinSettingNewVersionActivity.b2 = null;
            douYinSettingNewVersionActivity.g2 = null;
            douYinSettingNewVersionActivity.p2 = null;
            douYinSettingNewVersionActivity.u2 = null;
            douYinSettingNewVersionActivity.x2 = null;
            douYinSettingNewVersionActivity.y2 = null;
            douYinSettingNewVersionActivity.C2 = null;
            douYinSettingNewVersionActivity.G2 = null;
            douYinSettingNewVersionActivity.H2 = null;
            douYinSettingNewVersionActivity.P2 = null;
            douYinSettingNewVersionActivity.T2 = null;
            douYinSettingNewVersionActivity.V2 = null;
            douYinSettingNewVersionActivity.o3 = null;
            douYinSettingNewVersionActivity.C3 = null;
            douYinSettingNewVersionActivity.G3 = null;
            douYinSettingNewVersionActivity.H3 = null;
            douYinSettingNewVersionActivity.P3 = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, null);
            this.LIZIZ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZJ, null);
            this.LIZJ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZLLL, null);
            this.LIZLLL = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJ, null);
            this.LJ = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public DouYinSettingNewVersionActivity_ViewBinding(final DouYinSettingNewVersionActivity douYinSettingNewVersionActivity, View view) {
        this.LIZ = douYinSettingNewVersionActivity;
        douYinSettingNewVersionActivity.x1 = (ViewGroup) Utils.findRequiredViewAsType(view, R.id.gcw, "field 'mSettingContainer'", ViewGroup.class);
        douYinSettingNewVersionActivity.y1 = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.rxv, "field 'mWalletItem'", CommonItemView.class);
        douYinSettingNewVersionActivity.C1 = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.qyx, "field 'mMicroApp'", CommonItemView.class);
        douYinSettingNewVersionActivity.H1 = (CommonItemView) Utils.findRequiredViewAsType(view, R.id._2r_res_0x7f0a04d2, "field 'mAdStarAtlasItem'", CommonItemView.class);
        douYinSettingNewVersionActivity.L1 = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.x_5_res_0x7f0a9e51, "field 'mShoppingGuideItem'", CommonItemView.class);
        douYinSettingNewVersionActivity.P1 = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.s6g, "field 'mPaySettings'", CommonItemView.class);
        douYinSettingNewVersionActivity.T1 = (SettingNestedScrollView) Utils.findRequiredViewAsType(view, R.id.sr_, "field 'mScrollView'", SettingNestedScrollView.class);
        douYinSettingNewVersionActivity.V1 = Utils.findRequiredView(view, R.id._0g9_res_0x7f0aac89, "field 'mThirdServiceDivider'");
        douYinSettingNewVersionActivity.b2 = Utils.findRequiredView(view, R.id._47__res_0x7f0aca12, "field 'mWalletDivider'");
        douYinSettingNewVersionActivity.g2 = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.y9__res_0x7f0aa47f, "field 'mStoryHistory'", CommonItemView.class);
        View viewFindRequiredView = Utils.findRequiredView(view, R.id.h_2_res_0x7f0a398a, "field 'mVgFansPlus' and method 'clickFansPlus'");
        douYinSettingNewVersionActivity.p2 = (ViewGroup) Utils.castView(viewFindRequiredView, R.id.h_2_res_0x7f0a398a, "field 'mVgFansPlus'", ViewGroup.class);
        this.LIZIZ = viewFindRequiredView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView, new DebouncingOnClickListener() { // from class: X.0Vhp
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                DouYinSettingNewVersionActivity douYinSettingNewVersionActivity2 = douYinSettingNewVersionActivity;
                if (!NoDoubleClickUtils.isDoubleClick(douYinSettingNewVersionActivity2.p2)) {
                    Integer cache = SharePrefCache.inst().getSyncTT().getCache();
                    String cache2 = SharePrefCache.inst().getSyncToTTUrl().getCache();
                    if (cache.intValue() == 1) {
                        Intent intent = new Intent();
                        MobClick mobClickObtain = MobClick.obtain();
                        mobClickObtain.setEventName("fans_power_click");
                        mobClickObtain.setLabelName("personal_homepage");
                        MobClickHelper.onEvent(mobClickObtain);
                        intent.putExtra("show_load_dialog", true);
                        intent.setData(Uri.parse(cache2));
                        intent.putExtra("hide_nav_bar", true);
                        intent.putExtra("hide_status_bar", true);
                        AppBaseUtils.LIZJ(douYinSettingNewVersionActivity2, intent);
                        douYinSettingNewVersionActivity2.overridePendingTransition(R.anim.__res_0x7f0102ad, R.anim.__res_0x7f0102ae);
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
                    eventMapBuilderNewBuilder.appendParam("enter_method", "click_navigation");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("fans_plus", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "clickFansPlus", "()V", "0");
                }
            }
        });
        View viewFindRequiredView2 = Utils.findRequiredView(view, R.id._03o_res_0x7f0ab024, "field 'mVgTouTiao' and method 'clickToutiao'");
        douYinSettingNewVersionActivity.u2 = (ViewGroup) Utils.castView(viewFindRequiredView2, R.id._03o_res_0x7f0ab024, "field 'mVgTouTiao'", ViewGroup.class);
        this.LIZJ = viewFindRequiredView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView2, new DebouncingOnClickListener() { // from class: X.108B
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                FollowerDetail next;
                DouYinSettingNewVersionActivity douYinSettingNewVersionActivity2 = douYinSettingNewVersionActivity;
                if (!NoDoubleClickUtils.isDoubleClick(douYinSettingNewVersionActivity2.u2)) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
                    eventMapBuilderNewBuilder.appendParam("enter_method", "click_navigation");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_toutiao_homepage", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "clickToutiao", "()V", "0");
                    if (douYinSettingNewVersionActivity2.m4 == null) {
                        douYinSettingNewVersionActivity2.m4 = C19270310Kk.LIZIZ.LJJIJIL();
                    }
                    User curUser = AccountProxyService.userService().getCurUser();
                    C108C c108c = douYinSettingNewVersionActivity2.m4;
                    if (curUser.getFollowerDetailList() != null) {
                        Iterator<FollowerDetail> it = curUser.getFollowerDetailList().iterator();
                        while (it.hasNext()) {
                            next = it.next();
                            if (TextUtils.equals(next.getPackageName(), "com.ss.android.article.news")) {
                                break;
                            }
                        }
                        next = null;
                    } else {
                        next = null;
                    }
                    c108c.LIZ(douYinSettingNewVersionActivity2, next, curUser);
                }
            }
        });
        douYinSettingNewVersionActivity.v2 = (ViewGroup) Utils.findRequiredViewAsType(view, R.id.r4, "field 'mVgAccountDivider'", ViewGroup.class);
        View viewFindRequiredView3 = Utils.findRequiredView(view, R.id._8__res_0x7f0a05d5, "field 'mAdvertisingCenter' and method 'clickAdvertisingCenter'");
        douYinSettingNewVersionActivity.x2 = (CommonItemView) Utils.castView(viewFindRequiredView3, R.id._8__res_0x7f0a05d5, "field 'mAdvertisingCenter'", CommonItemView.class);
        this.LIZLLL = viewFindRequiredView3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView3, new DebouncingOnClickListener() { // from class: X.108V
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) throws JSONException {
                DouYinSettingNewVersionActivity douYinSettingNewVersionActivity2 = douYinSettingNewVersionActivity;
                if (!NoDoubleClickUtils.isDoubleClick(douYinSettingNewVersionActivity2.x2)) {
                    if (douYinSettingNewVersionActivity2.x2.r) {
                        douYinSettingNewVersionActivity2.l4 = 1;
                        new StringBuilder();
                        douYinSettingNewVersionActivity2.k4 = O.C(douYinSettingNewVersionActivity2.k4, "&hasYellowSpot=true");
                        douYinSettingNewVersionActivity2.x2.LJFF();
                        if (!douYinSettingNewVersionActivity2.b4.getBoolean("has_entered_ad_center", false)) {
                            douYinSettingNewVersionActivity2.b4.storeBoolean("has_entered_ad_center", true);
                        }
                    } else {
                        douYinSettingNewVersionActivity2.l4 = 0;
                        new StringBuilder();
                        douYinSettingNewVersionActivity2.k4 = O.C(douYinSettingNewVersionActivity2.k4, "&hasYellowSpot=false");
                    }
                    new StringBuilder();
                    douYinSettingNewVersionActivity2.k4 = O.C(douYinSettingNewVersionActivity2.k4, "?enter_from=settings");
                    SettingMainServiceImpl.createSettingMainServicebyMonsterPlugin(false).openWebUrlWithBulletContainer(AppMonitor.INSTANCE.getCurrentActivity(), douYinSettingNewVersionActivity2.k4);
                    if (C784940Ujx.LIZ().LIZJ()) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            if (AccountProxyService.userService().isLogin()) {
                                jSONObject.put("login_status", ProfileManager.VERSION);
                            } else {
                                jSONObject.put("login_status", "0");
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.dou8", "cladv3ce", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", "settings");
                        eventMapBuilderNewBuilder.appendParam("yellow_dot", douYinSettingNewVersionActivity2.l4);
                        eventMapBuilderNewBuilder.appendParam("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("data_ads_recommendation", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "clickAdvertisingCenter", "()V", "0");
                        return;
                    }
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("enter_from", "settings");
                    eventMapBuilderNewBuilder2.appendParam("yellow_dot", douYinSettingNewVersionActivity2.l4);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_adcenter", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity", "clickAdvertisingCenter", "()V", "0");
                }
            }
        });
        douYinSettingNewVersionActivity.y2 = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.s_q, "field 'mPermissonList'", CommonItemView.class);
        douYinSettingNewVersionActivity.C2 = (CommonItemView) Utils.findRequiredViewAsType(view, R.id._0g8_res_0x7f0aac88, "field 'mThirdPartySDKList'", CommonItemView.class);
        douYinSettingNewVersionActivity.G2 = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.s_o_res_0x7f0a7ee9, "field 'mPersonalMessageCollectionList'", CommonItemView.class);
        View viewFindRequiredView4 = Utils.findRequiredView(view, R.id.ekd, "field 'mLightModeSwitch' and method 'switchAppearance'");
        douYinSettingNewVersionActivity.H2 = (CommonItemView) Utils.castView(viewFindRequiredView4, R.id.ekd, "field 'mLightModeSwitch'", CommonItemView.class);
        this.LJ = viewFindRequiredView4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView4, new DebouncingOnClickListener() { // from class: X.0X4e
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                DouYinSettingNewVersionActivity douYinSettingNewVersionActivity2 = douYinSettingNewVersionActivity;
                if (!NoDoubleClickUtils.isDoubleClick(douYinSettingNewVersionActivity2.H2)) {
                    Intent intent = new Intent(douYinSettingNewVersionActivity2, (Class<?>) ThemeSwitchActivity.class);
                    intent.putExtra("showTransition", true);
                    intent.putExtra("previousPage", "settings_page");
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(douYinSettingNewVersionActivity2.b.getWidth(), douYinSettingNewVersionActivity2.b.getHeight(), Bitmap.Config.ARGB_8888);
                    douYinSettingNewVersionActivity2.b.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                    ThemeSwitchActivity.s = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(douYinSettingNewVersionActivity2, intent);
                    douYinSettingNewVersionActivity2.overridePendingTransition(0, 0);
                }
            }
        });
        douYinSettingNewVersionActivity.P2 = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.gqd, "field 'mDyliteHomepageSetting'", CommonItemView.class);
        douYinSettingNewVersionActivity.T2 = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.zpp, "field 'largeFontModeSwitch'", CommonItemView.class);
        douYinSettingNewVersionActivity.V2 = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.zou, "field 'elderModeSwitch'", CommonItemView.class);
        douYinSettingNewVersionActivity.o3 = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.zo__res_0x7f0aa77c, "field 'higherPerformanceModeSwitch'", CommonItemView.class);
        douYinSettingNewVersionActivity.C3 = (SelfInfoItemView) Utils.findOptionalViewAsType(view, R.id.xra, "field 'selfInfoItemView'", SelfInfoItemView.class);
        douYinSettingNewVersionActivity.G3 = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.slb, "field 'mOpenSourceDeclare'", CommonItemView.class);
        douYinSettingNewVersionActivity.H3 = (CommonItemView) Utils.findOptionalViewAsType(view, R.id.tky, "field 'mPlayerManager'", CommonItemView.class);
        Utils.findOptionalViewAsType(view, R.id.xlu, "field 'sectionTitleAccount'", DmtTextView.class);
        Utils.findOptionalViewAsType(view, R.id.xlv, "field 'sectionTitleGeneral'", DmtTextView.class);
        Utils.findOptionalViewAsType(view, R.id.xlt, "field 'sectionTitleAbort'", DmtTextView.class);
        douYinSettingNewVersionActivity.P3 = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.ktf, "field 'mHotsoonDraftEntrance'", CommonItemView.class);
        if (C0FVR.LIZIZ.LIZIZ(true)) {
            douYinSettingNewVersionActivity.V3 = (CommonItemView) Utils.findRequiredViewAsType(view, R.id.etf, "field 'mCommonSubscribe'", CommonItemView.class);
        }
    }
}
