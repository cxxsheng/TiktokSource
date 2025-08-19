package com.ss.android.ugc.aweme.profile.ui;

import X.C018R;
import X.C0L1M;
import X.C0LPC;
import X.C0XIN;
import X.C10RI;
import X.C10VF;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1272600j71;
import X.C1296580jjh;
import X.C1296850jk8;
import X.C1320800kMl;
import X.C1381390lwU;
import X.C1697090u9g;
import X.C19348110g0;
import X.C19361010i5;
import X.C19X2;
import X.C800410VLg;
import X.InterfaceC714370RtQ;
import Y.AObjectS193S0200000_25;
import Y.AObjectS316S0100000_25;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.backflow.ShowCommandDialogParams;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.experiment.ProfileUserFragmentAddOptExp;
import com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomBarMobHelper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hotsoon.flame.IFlamePendant;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService;
import com.ss.android.ugc.aweme.national_task_impl.NationalTaskServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.panda.bean.LandingType;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment;
import com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.swipe.HpMainStructSwipeBackConfigExp;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.aweme.utils.permission.AwemePermissionUtils;
import com.ss.android.ugc.aweme.views.RoundedFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public class UserProfileActivity extends AmeSSActivity implements C0L1M, IVideoFloatManager.AutoFloatEnable, C0XIN {
    public static final /* synthetic */ int I = 0;
    public String B;
    public String C;
    public LifecycleObserver E;
    public ICommerceNationalTaskService F;
    public ActivityResultListener G;
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public Long j;
    public int k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f11903m;
    public String n;
    public String o;
    public String p;
    public String q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public int f11904t;
    public int u;
    public String v;
    public C1296850jk8 w;
    public String x;
    public String y;
    public String z = "";
    public int A = -1;
    public final List<InterfaceC714370RtQ> D = new ArrayList();
    public boolean H = true;

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity
    public final boolean enableAudioFocusIntercept() {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public final String getRequestPage() {
        return "personal_homepage";
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public final boolean isAutoFloatEnable() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparent(this);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        if (ProfileManager.VERSION.equals(getIntent().getStringExtra("show_quick_switch_account"))) {
            AccountProxyService.loginService().LJIJI(getIntent().getStringExtra("quick_switch_enter_from"));
        }
        super.finish();
        super.overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
        C1272600j71.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        String str;
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        Lifecycle lifecycle = getLifecycle();
        ICommerceNationalTaskService iCommerceNationalTaskService = this.F;
        if (iCommerceNationalTaskService != null) {
            iCommerceNationalTaskService.LJIILIIL(this.E);
            this.F.LJIIJJI(null);
            this.F.setPageType(null, null);
        }
        LifecycleObserver lifecycleObserver = this.E;
        if (lifecycleObserver != null) {
            lifecycle.removeObserver(lifecycleObserver);
            this.E = null;
        }
        if (C10RI.LJIIZILJ(this.y, this.C)) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        C1697090u9g.LJJII(str);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        if (!this.h.isEmpty() && !this.i.isEmpty()) {
            this.j = Long.valueOf(SystemClock.elapsedRealtime());
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (!FeedBottomBarMobHelper.INSTANCE.shouldFixBottomBarMob(this.i) && !this.h.isEmpty() && !this.i.isEmpty() && this.j.longValue() > 0) {
            C1320800kMl.LIZ.LIZ(this.j.longValue() - SystemClock.elapsedRealtime(), this.h, this.i);
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ui.use12", "com_ss_android_ugc_aweme_profile_ui_UserProfileActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pr.ui.use12", "com_ss_android_ugc_aweme_profile_ui_UserProfileActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Z3() throws JSONException {
        String str;
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("uid");
        this.y = stringExtra;
        if (TextUtils.isEmpty(stringExtra)) {
            this.y = intent.getStringExtra("id");
        }
        String stringExtra2 = intent.getStringExtra("sec_user_id");
        this.C = stringExtra2;
        if (TextUtils.isEmpty(stringExtra2)) {
            this.C = intent.getStringExtra("sec_uid");
        }
        this.B = intent.getStringExtra("unread_list");
        this.z = intent.getStringExtra("notice_id");
        this.A = intent.getIntExtra("notice_position", -1);
        intent.getStringExtra("unique_id");
        this.a = intent.getStringExtra("profile_from");
        this.b = intent.getStringExtra("video_id");
        this.c = intent.getStringExtra("type");
        this.o = intent.getStringExtra("enter_method");
        String stringExtra3 = intent.getStringExtra("click_user_position");
        if (stringExtra3 != null && "related_room".equals(stringExtra3)) {
            this.o = stringExtra3;
        }
        this.p = intent.getStringExtra("last_room_live_matrix_id");
        this.u = intent.getIntExtra("is_prop_creator", 0);
        this.d = intent.getStringExtra("request_id");
        this.e = intent.getStringExtra("room_id");
        this.f = intent.getStringExtra("room_owner_id");
        this.g = intent.getStringExtra("user_type");
        this.r = intent.getStringExtra("is_vs");
        this.s = intent.getStringExtra("vs_follow_from_component");
        this.f11904t = intent.getIntExtra("extra_aweme_type", 0);
        this.q = intent.getStringExtra("scene_id");
        this.n = intent.getStringExtra("poi_id");
        String stringExtra4 = intent.getStringExtra("enter_from");
        this.h = stringExtra4;
        if (stringExtra4 == null) {
            this.h = "";
        }
        String stringExtra5 = intent.getStringExtra("vs_follow_from_component");
        this.i = stringExtra5;
        if (stringExtra5 == null) {
            this.i = "";
        }
        this.v = intent.getStringExtra("from_stranger_box");
        String stringExtra6 = intent.getStringExtra("tracker");
        try {
            if (!TextUtils.isEmpty(stringExtra6)) {
                JSONObject jSONObject = new JSONObject(stringExtra6);
                if (jSONObject.has("second_tab")) {
                    this.x = JSONObjectProtectorUtils.getString(jSONObject, "second_tab");
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.use12", "inlebun", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.k = intent.getIntExtra("from_pre", -1);
        String stringExtra7 = intent.getStringExtra("extra_from_event_enter_from");
        String stringExtra8 = intent.getStringExtra("extra_from_event_type");
        this.l = intent.getStringExtra("extra_from_pre_page");
        this.f11903m = intent.getStringExtra("extra_previous_page");
        String stringExtra9 = intent.getStringExtra("extra_from_pre_relation_from");
        String stringExtra10 = intent.getStringExtra(Scene.SCENE_SERVICE);
        String stringExtra11 = intent.getStringExtra("enter_from");
        if (stringExtra11 != null && !stringExtra11.isEmpty() && stringExtra10 != null && !stringExtra10.isEmpty()) {
            C1296850jk8 c1296850jk8LIZ = C1296580jjh.LIZ(this);
            this.w = c1296850jk8LIZ;
            c1296850jk8LIZ.getClass();
            c1296850jk8LIZ.a = stringExtra10;
            this.w.getClass();
        }
        C1381390lwU c1381390lwU = (C1381390lwU) ViewModelProviders.of(this).get(C1381390lwU.class);
        c1381390lwU.a.put("extra_from_event_type", stringExtra8);
        c1381390lwU.a.put("extra_from_pre_page", this.l);
        c1381390lwU.a.put("extra_from_pre_relation_from", stringExtra9);
        c1381390lwU.a.put("extra_from_event_enter_from", stringExtra7);
        if (AwemeService.LJIJI().LJI(intent.getStringExtra("source_aid")) == null) {
            AwemeService.LJIJI().LJIIJJI(intent.getStringExtra("source_aid"));
        }
        if (TextUtils.isEmpty(getIntent().getStringExtra("from_micro_app")) && intent.getData() != null) {
            intent.getData().getQueryParameter("from");
        }
        if (TextUtils.equals(this.h, "open_screen_ad") && !TextUtils.isEmpty(this.y)) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("enter_from", "click_open_screen_ad");
                jSONObject2.put("enter_method", "open_screen_ad");
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.ui.use12", "re", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            if (TextUtils.equals(this.y, AccountProxyService.userService().getCurUserId())) {
                str = "personal_homepage";
            } else {
                str = "others_homepage";
            }
            MobClickHelper.onEvent(this, "enter_detail", str, "0", "0", jSONObject2);
        }
    }

    public final Bundle X3() {
        String str;
        boolean z;
        boolean z2;
        Bundle bundle = new Bundle();
        bundle.putString("ecom_extra_param", getIntent().getStringExtra("ecom_extra_param"));
        bundle.putString("uid", this.y);
        bundle.putString("sec_user_id", this.C);
        if (TextUtils.isEmpty(this.a)) {
            str = "other_user";
        } else {
            str = this.a;
        }
        bundle.putString("profile_from", str);
        bundle.putString("video_id", this.b);
        bundle.putString("type", this.c);
        bundle.putBoolean("enable_tab_filter", getIntent().getBooleanExtra("enable_tab_filter", false));
        bundle.putString("enter_method", this.o);
        bundle.putString("last_room_live_matrix_id", this.p);
        bundle.putString("enter_from", this.h);
        bundle.putInt("hide_format_entrance", getIntent().getIntExtra("hide_format_entrance", -1));
        bundle.putString("unread_list", this.B);
        bundle.putInt("is_now", getIntent().getIntExtra("is_now", 0));
        bundle.putInt("is_prop_creator", this.u);
        bundle.putString("extra_live_tag_name", getIntent().getStringExtra("extra_live_tag_name"));
        bundle.putString("extra_live_tag_id", getIntent().getStringExtra("extra_live_tag_id"));
        bundle.putString("extra_live_shoot_way", getIntent().getStringExtra("extra_live_shoot_way"));
        bundle.putString("extra_live_highlight_id", getIntent().getStringExtra("extra_live_highlight_id"));
        if (!TextUtils.isEmpty(this.l)) {
            bundle.putString("extra_previous_page", this.h);
        } else if (!TextUtils.isEmpty(this.f11903m)) {
            bundle.putString("extra_previous_page", this.f11903m);
        }
        if (getIntent().getBooleanExtra("is_from_co_create_panel", false)) {
            bundle.putBoolean("is_from_co_create_panel", true);
            bundle.putString("co_create_panel_page", getIntent().getStringExtra("co_create_panel_page"));
            bundle.putString("co_create_panel_page_pos", getIntent().getStringExtra("co_create_panel_page_pos"));
        }
        bundle.putString("from_stranger_box", this.v);
        IIMService iIMService = IMProxy.get();
        boolean zLJJIJIL = iIMService.getExperimentService().LJJIJIL();
        boolean zLJLILLLLZI = iIMService.getExperimentService().LJLILLLLZI();
        if (!TextUtils.equals(this.h, "chat_setting") && !TextUtils.equals(this.h, "chat_group_member") && !TextUtils.equals(this.h, "chat_half")) {
            z = false;
        } else {
            z = true;
        }
        if (zLJLILLLLZI && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (TextUtils.equals(this.h, "chat") || ((zLJJIJIL && TextUtils.equals(this.h, "chat_detail")) || z2)) {
            String stringExtra = getIntent().getStringExtra("chat_type");
            if (!TextUtils.isEmpty(stringExtra)) {
                bundle.putString("chat_type", stringExtra);
            }
            String stringExtra2 = getIntent().getStringExtra("group_type");
            if (!TextUtils.isEmpty(stringExtra2)) {
                bundle.putString("group_type", stringExtra2);
            }
            String stringExtra3 = getIntent().getStringExtra("conversation_id");
            if (!TextUtils.isEmpty(stringExtra3)) {
                bundle.putString("conversation_id", stringExtra3);
            }
            if (zLJJIJIL || z2) {
                String stringExtra4 = getIntent().getStringExtra("group_category");
                if (!TextUtils.isEmpty(stringExtra4)) {
                    bundle.putString("group_category", stringExtra4);
                }
            }
        }
        bundle.putString("request_id", this.d);
        bundle.putString("room_id", this.e);
        bundle.putString("room_owner_id", this.f);
        bundle.putString("user_type", this.g);
        bundle.putString("is_vs", this.r);
        bundle.putString("vs_follow_from_component", this.s);
        bundle.putInt("extra_aweme_type", this.f11904t);
        bundle.putBoolean("isFromFeed", false);
        bundle.putString("anchor_id", getIntent().getStringExtra("anchor_id"));
        bundle.putString("enter_from_merge", getIntent().getStringExtra("enter_from_merge"));
        bundle.putString("second_tab", this.x);
        bundle.putString("life_extra_info", getIntent().getStringExtra("life_extra_info"));
        bundle.putInt("from_pre", this.k);
        bundle.putString("poi_id", this.n);
        bundle.putString("extra_previous_page_position", getIntent().getStringExtra("extra_previous_page_position"));
        bundle.putString("last_previous_page", getIntent().getStringExtra("last_previous_page"));
        bundle.putInt("follow_from_type_pre", getIntent().getIntExtra("follow_from_type_pre", -1));
        bundle.putInt("follow_scene_from_type", getIntent().getIntExtra("follow_scene_from_type", -1));
        bundle.putString("enter_from_request_id", getIntent().getStringExtra("enter_from_request_id"));
        bundle.putString("scene_id", this.q);
        bundle.putInt("need_track_compare_recommend_reason", getIntent().getIntExtra("need_track_compare_recommend_reason", 0));
        bundle.putString("previous_recommend_reason", getIntent().getStringExtra("previous_recommend_reason"));
        bundle.putInt("is_from_phone_number", getIntent().getIntExtra("is_from_phone_number", 0));
        bundle.putString("recommend_from_type", getIntent().getStringExtra("recommend_from_type"));
        bundle.putInt("is_cold_launch", getIntent().getIntExtra("is_cold_launch", 0));
        bundle.putInt("from_recommend_card", getIntent().getIntExtra("from_recommend_card", 0));
        bundle.putString("mate_card_type", getIntent().getStringExtra("mate_card_type"));
        AwemePaasTargetUtilsKt.call(new AObjectS193S0200000_25(this, bundle, 1));
        bundle.putString("id", getIntent().getStringExtra("id"));
        bundle.putBoolean("need_fetch_aweme_by_aid", getIntent().getBooleanExtra("need_fetch_aweme_by_aid", false));
        bundle.putString("user_label_text", getIntent().getStringExtra("user_label_text"));
        bundle.putString("card_type", getIntent().getStringExtra("card_type"));
        bundle.putBoolean("is_next_card", getIntent().getBooleanExtra("is_next_card", false));
        bundle.putInt("strategy_from_recommend_card", getIntent().getIntExtra("strategy_from_recommend_card", 0));
        bundle.putInt("impl_order_from_recommend_card", getIntent().getIntExtra("impl_order_from_recommend_card", -1));
        bundle.putLong("fans_count_from_recommend_card", getIntent().getLongExtra("fans_count_from_recommend_card", 0L));
        bundle.putString("enter_from_request_id", getIntent().getStringExtra("enter_from_request_id"));
        bundle.putInt("rec_user_card_show_method", getIntent().getIntExtra("rec_user_card_show_method", 0));
        bundle.putString("push_id", getIntent().getStringExtra("push_id"));
        bundle.putString("gd_label", getIntent().getStringExtra("gd_label"));
        bundle.putInt("general_search_card_type", getIntent().getIntExtra("general_search_card_type", -1));
        bundle.putInt("prefer_profile_tab_type", getIntent().getIntExtra("prefer_profile_tab_type", -1));
        bundle.putBoolean("is_notify_miniapp_follow_status", getIntent().getBooleanExtra("is_notify_miniapp_follow_status", false));
        bundle.putInt("tab_type", getIntent().getIntExtra("tab_type", 0));
        bundle.putBoolean("collection_to_folder_sub_tab", getIntent().getBooleanExtra("collection_to_folder_sub_tab", false));
        bundle.putBoolean("collection_to_sub_tab", getIntent().getBooleanExtra("collection_to_sub_tab", false));
        bundle.putInt("collection_sub_tab_id", getIntent().getIntExtra("collection_sub_tab_id", -1));
        bundle.putString("cid", getIntent().getStringExtra("cid"));
        bundle.putString("enterprise_tab_extra", getIntent().getStringExtra("enterprise_tab_extra"));
        bundle.putInt("is_mix_user", getIntent().getIntExtra("is_mix_user", 1));
        if (getIntent() != null) {
            bundle.putString("event_map_json", getIntent().getStringExtra("event_map_json"));
            bundle.putString("silent_param", getIntent().getStringExtra("silent_param"));
            bundle.putString("msg_id", getIntent().getStringExtra("msg_id"));
            bundle.putString("jump_aweme_id", getIntent().getStringExtra("jump_aweme_id"));
            bundle.putString("jump_aweme_id_type", getIntent().getStringExtra("jump_aweme_id_type"));
        }
        bundle.putInt("extra_follow_from_familiar_path", getIntent().getIntExtra("extra_follow_from_familiar_path", 0));
        bundle.putBoolean("open_block", getIntent().getBooleanExtra("open_block", false));
        bundle.putInt("notice_position", this.A);
        bundle.putString("notice_id", this.z);
        if (!TextUtils.isEmpty(getIntent().getStringExtra("account_type"))) {
            bundle.putString("account_type", getIntent().getStringExtra("account_type"));
        }
        String stringExtra5 = getIntent().getStringExtra("ecom_share_track_params");
        if (stringExtra5 != null && !stringExtra5.isEmpty()) {
            bundle.putString("ecom_share_track_params", stringExtra5);
        }
        if (!TextUtils.isEmpty(getIntent().getStringExtra("previous_page_position"))) {
            bundle.putString("previous_page_position", getIntent().getStringExtra("previous_page_position"));
        }
        if (!TextUtils.isEmpty(getIntent().getStringExtra("second_previous_page"))) {
            bundle.putString("second_previous_page", getIntent().getStringExtra("second_previous_page"));
        }
        if (!TextUtils.isEmpty(getIntent().getStringExtra("im_share_user_source"))) {
            bundle.putString("im_share_user_source", getIntent().getStringExtra("im_share_user_source"));
        }
        if (!TextUtils.isEmpty(getIntent().getStringExtra("is_from_share_card"))) {
            bundle.putString("is_from_share_card", getIntent().getStringExtra("is_from_share_card"));
        }
        bundle.putString("play_meta_id", getIntent().getStringExtra("play_meta_id"));
        bundle.putString("play_type", getIntent().getStringExtra("play_type"));
        bundle.putString("material_id", getIntent().getStringExtra("material_id"));
        bundle.putString("poi_id", getIntent().getStringExtra("poi_id"));
        bundle.putString("life_scan_log_extra", getIntent().getStringExtra("life_scan_log_extra"));
        bundle.putString("extra_info", getIntent().getStringExtra("extra_info"));
        bundle.putString("offline_extra_params", getIntent().getStringExtra("offline_extra_params"));
        if (!TextUtils.isEmpty(getIntent().getStringExtra("uri_string")) && !TextUtils.isEmpty(Uri.parse(getIntent().getStringExtra("uri_string")).getQueryParameter("previous_page"))) {
            bundle.putString("previous_page", Uri.parse(getIntent().getStringExtra("uri_string")).getQueryParameter("previous_page"));
        }
        if (!TextUtils.isEmpty(getIntent().getStringExtra("uri_string")) && !TextUtils.isEmpty(Uri.parse(getIntent().getStringExtra("uri_string")).getQueryParameter("previous_page_position"))) {
            bundle.putString("previous_page_position", Uri.parse(getIntent().getStringExtra("uri_string")).getQueryParameter("previous_page_position"));
        }
        bundle.putString("message_fans_from", getIntent().getStringExtra("message_fans_from"));
        bundle.putString("message_fans_from_pre", getIntent().getStringExtra("message_fans_from_pre"));
        bundle.putString("mob_report", getIntent().getStringExtra("mob_report"));
        bundle.putInt("following_list_sort_type", getIntent().getIntExtra("following_list_sort_type", 0));
        bundle.putString("ticker_icon_type", getIntent().getStringExtra("ticker_icon_type"));
        bundle.putString("track_node", getIntent().getStringExtra("track_node"));
        bundle.putString("invite_token_type", getIntent().getStringExtra("invite_token_type"));
        bundle.putString("out_follow_method", getIntent().getStringExtra("out_follow_method"));
        bundle.putString("log_pb", getIntent().getStringExtra("log_pb"));
        bundle.putBoolean("from_maessage_from_familiar", getIntent().getBooleanExtra("from_maessage_from_familiar", false));
        bundle.putString("source_btm_token", getIntent().getStringExtra("source_btm_token"));
        bundle.putBoolean("stay_time_visible_hint", !C10RI.LJIIZILJ(this.y, this.C));
        bundle.putBoolean("from_social_scene", getIntent().getBooleanExtra("from_social_scene", false));
        bundle.putString("waterfall_enter_from_comment", getIntent().getStringExtra("waterfall_enter_from_comment"));
        if (C10RI.LJIIZILJ(this.y, this.C)) {
            bundle.putString("show_quick_switch_account", getIntent().getStringExtra("show_quick_switch_account"));
            bundle.putString("quick_switch_enter_from", getIntent().getStringExtra("quick_switch_enter_from"));
        }
        return bundle;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.activity.IActivityResult
    public final void setActivityResultListener(ActivityResultListener activityResultListener) {
        this.G = activityResultListener;
    }

    @Override // X.C0XIN
    public final void unRegisterActivityOnKeyDownListener(InterfaceC714370RtQ interfaceC714370RtQ) {
        List<InterfaceC714370RtQ> list = this.D;
        if (list != null) {
            ((ArrayList) list).remove(interfaceC714370RtQ);
        }
    }

    @Override // X.C0XIN
    public final void registerActivityOnKeyDownListener(InterfaceC714370RtQ interfaceC714370RtQ) {
        if (!((ArrayList) this.D).contains(interfaceC714370RtQ)) {
            ((ArrayList) this.D).add(interfaceC714370RtQ);
        }
    }

    public final void Y3(boolean z) {
        super.onWindowFocusChanged(z);
        ((IFlamePendant) ServiceManager.get().getService(IFlamePendant.class)).LIZIZ();
        if (this.H && z) {
            this.H = false;
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0joJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    HpMainStructSwipeBackConfigExp.LIZ(this.a);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LifecycleObserver lifecycleObserver = this.E;
            if (lifecycleObserver != null && (lifecycleObserver instanceof C19X2)) {
                this.F.onDispatchTouchEvent((C19X2) lifecycleObserver, motionEvent);
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        LifecycleObserver lifecycleObserver2 = this.E;
        if (lifecycleObserver2 != null && (lifecycleObserver2 instanceof C19X2)) {
            this.F.onDispatchTouchEvent((C19X2) lifecycleObserver2, motionEvent);
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        OperateMonitor.LIZJ(motionEvent);
        return zDispatchTouchEvent;
    }

    @Subscribe
    public void onAccountSwitchEvent(C800410VLg c800410VLg) {
        Class<? extends Fragment> cls;
        this.y = AccountProxyService.userService().getCurUserId();
        this.C = AccountProxyService.userService().getCurSecUserId();
        getIntent().putExtra("uid", this.y);
        getIntent().putExtra("sec_user_id", this.C);
        ((PandaEventViewModel) ViewModelProviders.of(this).get(PandaEventViewModel.class)).Yk1(new C10VF(LandingType.NONE, Collections.emptyMap()));
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        if (C10RI.LJIIZILJ(this.y, this.C)) {
            cls = MyPandaFragment.class;
        } else {
            cls = UserPandaFragment.class;
        }
        fragmentTransactionBeginTransaction.replace(R.id._4p4_res_0x7f0ac72f, cls, X3());
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Y3(z);
            return;
        }
        if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
            VideoBrightHelper.getInstance().recoverSystemAdjust(this, z);
        }
        MLCommonService.instance().onWindowFocusChanged(this, z);
        SplashAdServices.getSplashServiceV2().onWindowFocusChanged(this, z);
        Y3(z);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws NumberFormatException {
        Class<? extends Fragment> cls;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (C018R.LIZ) {
            C19361010i5 c19361010i5 = new C19361010i5(false, "other_homepage");
            C19348110g0.LIZIZ = c19361010i5;
            c19361010i5.LIZ.LIZIZ();
            c19361010i5.LIZ.LIZ(null, "event_activity_oncreate_begin");
            C0LPC.LIZ("is_profile_activity", Boolean.TRUE, c19361010i5.LIZLLL);
        }
        super.onCreate(bundle);
        try {
            String schema = getIntent().getData().getScheme();
            Z3();
            String queryParameter = Uri.parse(schema).getQueryParameter("uid");
            if (!TextUtils.isEmpty(queryParameter)) {
                this.y = queryParameter;
            }
            Intrinsics.checkNotNullParameter(schema, "schema");
            Uri uri = Uri.parse(schema);
            String queryParameter2 = uri.getQueryParameter("sec_user_id");
            if (queryParameter2 == null || queryParameter2.length() == 0) {
                queryParameter2 = uri.getQueryParameter("sec_uid");
            }
            if (!TextUtils.isEmpty(queryParameter2)) {
                this.C = queryParameter2;
            }
            if (TextUtils.isEmpty(this.y) && TextUtils.isEmpty(this.C)) {
                throw new RuntimeException("mUserId & mSecUserId is empty");
            }
            super.overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            getWindow().setSoftInputMode(48);
            getWindow().setBackgroundDrawable(new ColorDrawable(ViewCompat.MEASURED_STATE_MASK));
            RoundedFrameLayout roundedFrameLayout = new RoundedFrameLayout(this, null);
            roundedFrameLayout.setRadius(PandaViewUtils.LJIIL(8.0f));
            roundedFrameLayout.setId(R.id._4p4_res_0x7f0ac72f);
            SceneContextHookUtil.setViewInvokePoint(roundedFrameLayout, "com.ss.android.ugc.aweme.profile.ui.UserProfileActivity.onCreateNew()");
            roundedFrameLayout.setBackgroundColor(0);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, roundedFrameLayout);
            if (((Number) ProfileUserFragmentAddOptExp.LIZ.getValue()).intValue() != 1 || getSupportFragmentManager().findFragmentById(R.id._4p4_res_0x7f0ac72f) == null) {
                FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
                if (C10RI.LJIIZILJ(this.y, this.C)) {
                    cls = MyPandaFragment.class;
                } else {
                    cls = UserPandaFragment.class;
                }
                fragmentTransactionBeginTransaction.add(R.id._4p4_res_0x7f0ac72f, cls, X3());
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
            ICommerceNationalTaskService iCommerceNationalTaskServiceLJJIIJZLJL = NationalTaskServiceImpl.LJJIIJZLJL();
            this.F = iCommerceNationalTaskServiceLJJIIJZLJL;
            if (iCommerceNationalTaskServiceLJJIIJZLJL != null) {
                iCommerceNationalTaskServiceLJJIIJZLJL.LJJI(1, getIntent(), this);
                this.F.LJIIJJI(new Pair<>("profile", String.valueOf(this.y)));
                this.F.setPageType(2, String.valueOf(this.y));
            }
            Lifecycle lifecycle = getLifecycle();
            ICommerceNationalTaskService iCommerceNationalTaskService = this.F;
            if (iCommerceNationalTaskService != null && iCommerceNationalTaskService.LJIILLIIL(this.h)) {
                this.E = this.F.LJIIIIZZ("profile", String.valueOf(this.y));
                this.F.LJI(String.valueOf(this.y));
                lifecycle.addObserver(this.E);
                this.F.LJJ();
            }
            if (C10RI.LJIIZILJ(this.y, this.C) && ProfileManager.VERSION.equals(getIntent().getStringExtra("show_quick_switch_account"))) {
                String stringExtra = getIntent().getStringExtra("quick_switch_enter_from");
                if (TextUtils.isEmpty(stringExtra)) {
                    stringExtra = LiveAudienceAvatarConfig.DEFAULT;
                }
                PandaEventViewModel pandaEventViewModel = (PandaEventViewModel) ViewModelProviders.of(this).get(PandaEventViewModel.class);
                HashMap map = new HashMap();
                map.put("quick_switch_enter_from", stringExtra);
                map.put("show_quick_switch_account", ProfileManager.VERSION);
                map.put("ignore_switch_app_black_list", ProfileManager.VERSION);
                pandaEventViewModel.Yk1(new C10VF(LandingType.AUTO_SWITCH, map));
            }
            AwemePaasTargetUtilsKt.call(new AObjectS316S0100000_25(this, 2));
            Intent intent = getIntent();
            if (intent != null) {
                try {
                    String stringExtra2 = intent.getStringExtra("scan_qr_code");
                    String stringExtra3 = intent.getStringExtra("enter_from");
                    String stringExtra4 = intent.getStringExtra("schema_type");
                    if (TextUtils.equals(stringExtra3, "scan") && TextUtils.equals(stringExtra4, String.valueOf(46))) {
                        ShareProxyService.shareService().tryToShowCommandDialog(new ShowCommandDialogParams(stringExtra2, Integer.parseInt(intent.getStringExtra("scan_qr_type")), "pic", false, "default", true));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.use12", "trtscom5di", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere();
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ui.use12", "ocne", "java/lang/Throwable", ProfileManager.VERSION);
            PandaLog.LIZJ("UserProfileActivity", "onCreate failed", th);
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        if (!isViewValid()) {
            return false;
        }
        Iterator it = ((ArrayList) this.D).iterator();
        while (it.hasNext()) {
            if (((InterfaceC714370RtQ) it.next()).onKeyDown(i, keyEvent)) {
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        if (i == 10086 && i2 == -1) {
            setResult(-1, intent);
            finish();
            overridePendingTransition(0, 0);
        } else {
            ActivityResultListener activityResultListener = this.G;
            if (activityResultListener != null) {
                activityResultListener.onActivityResult(i, i2, intent);
            }
            super.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-activity");
        }
        AwemePermissionUtils.onRequestPermissionsResult(this, i, strArr, iArr);
        if (!HeliosOptimize.shouldSkip(102611, this)) {
            Object[] objArr = {Integer.valueOf(i), strArr, iArr};
            if (!HeliosOptimize.shouldSkip(102611, this, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(I[Ljava/lang/String;[I)V");
                extraInfo.setHashTokenValue(1573953914);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(102611, "com/ss/android/ugc/aweme/base/activity/AmeSSActivity", "onRequestPermissionsResult", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }
}
