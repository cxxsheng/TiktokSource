package com.bytedance.ies.ui_for_d.view;

import X.C056B;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C18BW;
import X.C2186551Ab4;
import X.C2186701AbJ;
import X.C2186711AbK;
import X.C2186741AbN;
import X.C2186831AbW;
import X.C2187041Abr;
import X.C2317381Fgb;
import X.C706780RhB;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.logic.model.api.data.ProfileNaviUserConfigureModel;
import com.bytedance.ies.ui_for_d.api.ProfileNaviMultipleRolesState;
import com.bytedance.ies.ui_for_d.api.ProfileNaviMultipleRolesViewModel;
import com.bytedance.ies.ui_for_d.api.ProfileNaviService;
import com.bytedance.ies.ui_for_d.jedi.arch.BaseJediViewModel;
import com.bytedance.ies.ui_for_d.utils.EventHelper;
import com.bytedance.ies.ui_for_d.view.customView.ExitConfirmDialog;
import com.bytedance.ies.ui_for_d.view.editor.ProfileNaviEditorFragment;
import com.bytedance.ies.ui_for_d.view.guide.ProfileNaviGuideFragment;
import com.bytedance.ies.ui_for_d.view.mutipleRoles.ProfileNaviMultipleRolesFragment;
import com.bytedance.ies.ui_for_d.view.onboarding.ProfileNaviOnboardingFragment;
import com.bytedance.ies.ui_for_d.view.publish.ProfileNaviPublishFragment;
import com.bytedance.ies.ui_for_d.view.virtualRole.ProfileNaviVirtualRoleFragment;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviGuideState;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviOnboardingState;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviOnboardingViewModel;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviPublishState;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviState;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviViewModel;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviVirtualRoleState;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviVirtualRoleViewModel;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.services.clonex.ProfileNaviParam;
import com.ss.android.ugc.aweme.services.clonex.UserStruct;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviAutoCreationState;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorState;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.EffectManager;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS1029S0100000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS979S0100000_42;
import kotlin.jvm.internal.ALambdaS982S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class ProfileNaviActivity extends AmeSSActivity implements JediView {
    public String k;

    /* renamed from: m, reason: collision with root package name */
    public String f7811m;
    public ImmersionBar n;
    public Map<Integer, View> a = new LinkedHashMap();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 98));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 101));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 97));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 100));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 96));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 99));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 95));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 94));
    public Integer j = 0;
    public String l = "";

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    public final ProfileNaviEditorViewModel X3() {
        return (ProfileNaviEditorViewModel) this.h.getValue();
    }

    public final ProfileNaviViewModel Y3() {
        return (ProfileNaviViewModel) this.b.getValue();
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final Fragment getCurrentFragment() {
        Object next;
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        Iterator<T> it = fragments.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((Fragment) next).isAdded()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (Fragment) next;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        Fragment currentFragment = getCurrentFragment();
        if (currentFragment instanceof ProfileNaviEditorFragment) {
            ExitConfirmDialog exitConfirmDialog = new ExitConfirmDialog(this, R.style.__res_0x7f120a5d);
            exitConfirmDialog.setClickListener(new C056B() { // from class: X.1AbV
                @Override // X.C056B
                public final void onCancel() {
                }

                @Override // X.C056B
                public final void onConfirm() {
                    this.LIZ.a4();
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(exitConfirmDialog);
        } else {
            if (currentFragment instanceof ProfileNaviMultipleRolesFragment) {
                ((ProfileNaviMultipleRolesViewModel) this.d.getValue()).ll1();
            }
            a4();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.ui_.v.pro165", "com_bytedance_ies_ui_for_d_view_ProfileNaviActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.ui_.v.pro165", "com_bytedance_ies_ui_for_d_view_ProfileNaviActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        Map<String, Boolean> map = C18BW.LIZ;
        if (map != null) {
            ((LinkedHashMap) map).clear();
        }
        C18BW.LIZ = null;
        C2186741AbN c2186741AbN = C2186741AbN.LIZ;
        if (C2186741AbN.LIZIZ <= 0) {
            synchronized (c2186741AbN) {
                c2186741AbN.LIZ();
                C2186741AbN.LJ = null;
                C2186741AbN.LJFF = null;
            }
            ProfileNaviService.LIZ.destroyCloneX();
            EffectManager effectManager = C2317381Fgb.LJI;
            if (effectManager != null) {
                effectManager.destroy();
            }
            C2317381Fgb.LJI = null;
            ((LinkedHashMap) EventHelper.LIZIZ).clear();
        }
        ImmersionBar immersionBar = this.n;
        if (immersionBar != null) {
            immersionBar.destroy();
        }
        Lighten.LIZ().LJIILL();
    }

    public final void a4() {
        String str;
        Fragment currentFragment = getCurrentFragment();
        if (currentFragment instanceof ProfileNaviMultipleRolesFragment) {
            EventHelper.LIZ.onEvent("exit_avatar_duet_edit_page", null);
        } else if (currentFragment instanceof ProfileNaviEditorFragment) {
            ProfileNaviEditorFragment profileNaviEditorFragment = (ProfileNaviEditorFragment) currentFragment;
            profileNaviEditorFragment.getClass();
            ProfileNaviViewModel naviViewModel = profileNaviEditorFragment.getNaviViewModel();
            FragmentActivity fragmentActivityRequireActivity = profileNaviEditorFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            boolean zIsFirstCreate = naviViewModel.Yk1(fragmentActivityRequireActivity).isFirstCreate();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (zIsFirstCreate) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            linkedHashMap.put("has_avatar", str);
            EventHelper.LJIIJ("exit_avatar_edit_page", linkedHashMap);
            profileNaviEditorFragment.vV();
        } else if (currentFragment instanceof ProfileNaviPublishFragment) {
            ((ProfileNaviPublishFragment) currentFragment)._$_findCachedViewById(R.id.u7c).setVisibility(0);
            EventHelper.LIZ.onEvent("exit_avatar_post_page", MapsKt__MapsKt.toMutableMap(EventHelper.LIZJ));
        }
        if (getSupportFragmentManager().getBackStackEntryCount() > 1) {
            TimonTransmit.android_view_View_post(_$_findCachedViewById(R.id.uz2), new Runnable() { // from class: X.1Aam
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i;
                    int i2;
                    try {
                        this.a.getSupportFragmentManager().popBackStackImmediate();
                        Fragment currentFragment2 = this.a.getCurrentFragment();
                        if (currentFragment2 instanceof ProfileNaviMultipleRolesFragment) {
                            i = 5;
                        } else if (currentFragment2 instanceof ProfileNaviEditorFragment) {
                            i = 2;
                        } else if (currentFragment2 instanceof ProfileNaviPublishFragment) {
                            i = 3;
                        } else if (currentFragment2 instanceof ProfileNaviVirtualRoleFragment) {
                            i = 4;
                        } else if (currentFragment2 instanceof ProfileNaviOnboardingFragment) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        this.a.X3().Ol1(i);
                        ImageView imageView = (ImageView) this.a._$_findCachedViewById(R.id.uz2);
                        if (i == 5) {
                            i2 = R.drawable.__res_0x7f085107;
                        } else {
                            i2 = R.drawable.__res_0x7f0850fa;
                        }
                        imageView.setImageResource(i2);
                    } catch (IllegalStateException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.ui_.v.ProfileNaviActivity$popBackStack$1", "ru", "java/lang/IllegalStateException", ProfileManager.VERSION);
                        C2186271Aac.LIZ(e.getMessage());
                    }
                }
            });
            return;
        }
        X3().reset();
        HashMap<Integer, C2187041Abr> map = C2186741AbN.LIZLLL;
        map.remove(Integer.valueOf(C2186741AbN.LIZIZ));
        int i = C2186741AbN.LIZIZ - 1;
        C2186741AbN.LIZIZ = i;
        C2186741AbN.LIZJ = map.get(Integer.valueOf(i));
        finish();
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(R.id.uz2));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(R.id.uz2);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(R.id.uz2), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    public final void Z3(int i) {
        String emotionData;
        String str;
        int i2;
        X3().Ol1(i);
        switch (i) {
            case 0:
                c4(this, new ProfileNaviGuideFragment());
                break;
            case 1:
                c4(this, new ProfileNaviOnboardingFragment());
                break;
            case 2:
                X3().Wl1(false);
                c4(this, C2186551Ab4.LIZ("face", this.k));
                break;
            case 3:
                String enterFrom = this.l;
                String str2 = this.f7811m;
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                ProfileNaviPublishFragment profileNaviPublishFragment = new ProfileNaviPublishFragment();
                Bundle bundle = new Bundle();
                bundle.putString("enter_from", enterFrom);
                bundle.putString("guide_check_publish_toast", str2);
                profileNaviPublishFragment.setArguments(bundle);
                c4(this, profileNaviPublishFragment);
                break;
            case 4:
                X3().Wl1(true);
                String enterFrom2 = this.l;
                Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
                ProfileNaviVirtualRoleFragment profileNaviVirtualRoleFragment = new ProfileNaviVirtualRoleFragment();
                Bundle bundle2 = new Bundle();
                bundle2.putString("enter_from", enterFrom2);
                profileNaviVirtualRoleFragment.setArguments(bundle2);
                c4(this, profileNaviVirtualRoleFragment);
                break;
            case 5:
                C2186701AbJ.LIZ.LIZ();
                C2186701AbJ.LIZIZ = System.currentTimeMillis();
                c4(this, new ProfileNaviMultipleRolesFragment());
                break;
            case 6:
                X3().Wl1(false);
                c4(this, C2186551Ab4.LIZ("emotion", this.k));
                ProfileNaviUserConfigureModel selfUserConfig = Y3().Yk1(this).getSelfUserConfig();
                if (selfUserConfig != null) {
                    emotionData = selfUserConfig.getEmotionData();
                } else {
                    emotionData = null;
                }
                Pair[] pairArr = new Pair[1];
                if (emotionData != null && emotionData.length() != 0) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                pairArr[0] = TuplesKt.to("status", str);
                EventHelper.LJIIJ("enter_color_emotion", MapsKt__MapsKt.mutableMapOf(pairArr));
                X3().Ql1(1);
                break;
            case 7:
                X3().Wl1(false);
                c4(this, C2186551Ab4.LIZ("cloth", this.k));
                X3().Ql1(2);
                break;
        }
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.uz2);
        if (i == 5) {
            i2 = R.drawable.__res_0x7f085107;
        } else {
            i2 = R.drawable.__res_0x7f0850fa;
        }
        imageView.setImageResource(i2);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i;
        String name = ProfileNaviActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        try {
            Intrinsics.checkNotNullExpressionValue(applicationContext.getApplicationInfo(), "getApplicationInfo(...)");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ui_.ut.per61", "isapkinde", "java/lang/Exception", ProfileManager.VERSION);
        }
        C2186741AbN.LIZIZ++;
        C2186831AbW.LIZ = getApplicationContext();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2b6a);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.transparentStatusBar();
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
        this.n = immersionBarWith;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.uz2), new ACListenerS40S0100000_2(this, 1132));
        ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.uz2).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = C706780RhB.LIZIZ(this);
        ProfileNaviParam profileNaviParam = (ProfileNaviParam) getIntent().getParcelableExtra("enter_param");
        if (profileNaviParam != null) {
            List<UserStruct> users = profileNaviParam.getUsers();
            boolean z = false;
            if ((!users.isEmpty()) && users.get(0).getGender() == 0) {
                i = 0;
            } else {
                i = 1;
            }
            ProfileNaviOnboardingViewModel profileNaviOnboardingViewModel = (ProfileNaviOnboardingViewModel) this.g.getValue();
            profileNaviOnboardingViewModel.getClass();
            profileNaviOnboardingViewModel.b = i;
            String enterFrom = profileNaviParam.getEnterFrom();
            String enterMethod = profileNaviParam.getEnterMethod();
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            Map<String, String> map = EventHelper.LIZIZ;
            map.put("enter_from", enterFrom);
            map.put("enter_method", enterMethod);
            String enterScene = profileNaviParam.getEnterScene();
            if (enterScene == null) {
                enterScene = "";
            }
            EventHelper.LJIIJJI("enter_scene", enterScene);
            String applyKey = profileNaviParam.getApplyKey();
            if (applyKey.length() != 0) {
                Context baseContext = getBaseContext();
                Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
                C2186711AbK.LIZ(baseContext);
                Y3().Yk1(this).setApplyKey(applyKey);
                JsonArray asJsonArray = GsonProtectorUtils.parse(new JsonParser(), applyKey).getAsJsonArray();
                HashMap<String, String> map2 = new HashMap<>();
                HashMap<String, String> map3 = new HashMap<>();
                Intrinsics.checkNotNull(asJsonArray);
                Iterator<JsonElement> it = asJsonArray.iterator();
                while (it.hasNext()) {
                    JsonObject asJsonObject = it.next().getAsJsonObject();
                    String string = asJsonObject.get("category_key").toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    if (asJsonObject.has("effect_name")) {
                        String string2 = asJsonObject.get("effect_name").toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        map2.put(string, string2);
                    }
                    if (asJsonObject.has("inspiration_key")) {
                        String string3 = asJsonObject.get("inspiration_key").toString();
                        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                        map3.put(string, string3);
                    }
                }
                X3().gl1(map2);
                X3().fl1(map3);
            }
            Y3().cl1(Boolean.valueOf(profileNaviParam.getAutoSwitchAvatar()), profileNaviParam.getFontEndSchema(), profileNaviParam.getUsers(), Boolean.valueOf(profileNaviParam.isNightMode()));
            ProfileNaviState profileNaviStateYk1 = Y3().Yk1(this);
            profileNaviStateYk1.setEnterFrom(profileNaviParam.getEnterFrom());
            profileNaviStateYk1.setSkipCreatedRedirection(profileNaviParam.getSkipCreatedRedirection());
            X3().Sl1(profileNaviParam.isClosePageAfterDone());
            ProfileNaviEditorState profileNaviEditorStateYk1 = X3().Yk1(this);
            profileNaviEditorStateYk1.setIgnoreHiddens(profileNaviParam.getIgnoreHiddens());
            profileNaviEditorStateYk1.setNecessaryEffects(profileNaviParam.getNecessaryEffects());
            profileNaviEditorStateYk1.setNecessaryToast(profileNaviParam.getNecessaryToast());
            X3().n = profileNaviParam.getEffectNameEditPanel();
            this.k = profileNaviParam.getEnterEditorSecondTab();
            ProfileNaviPublishState profileNaviPublishState = (ProfileNaviPublishState) ((BaseJediViewModel) this.e.getValue()).Yk1(this);
            profileNaviPublishState.setActivityVideoType(profileNaviParam.getActivityVideoType());
            profileNaviPublishState.setActivityExtraJson(profileNaviParam.getActivityExtraJson());
            profileNaviPublishState.setMissionInfoJson(profileNaviParam.getMissionInfoJson());
            profileNaviPublishState.setHidePublishToDaily(profileNaviParam.getHidePublishToDaily());
            profileNaviPublishState.setAnchorInfo(profileNaviParam.getAnchorInfo());
            profileNaviPublishState.setDailyHint(profileNaviParam.getDailyHint());
            profileNaviPublishState.setCheckDaily(profileNaviParam.getCheckDaily());
            profileNaviPublishState.setAutoSave(profileNaviParam.getAutoSave());
            profileNaviPublishState.setPreviewHint(profileNaviParam.getPreviewHint());
            profileNaviPublishState.setEnableDailyForce(profileNaviParam.getEnableDailyForce());
            profileNaviPublishState.setPublishButtonTitle(profileNaviParam.getPublishButtonTitle());
            profileNaviPublishState.setLandingFriendPageFlag(Boolean.TRUE);
            this.f7811m = profileNaviParam.getGuideCheckPublishToast();
            this.l = profileNaviParam.getEnterFrom();
            List<UserStruct> users2 = profileNaviParam.getUsers();
            if (users2.size() >= 2 && users2.get(1).getUid().length() > 0) {
                z = true;
            }
            ((ProfileNaviVirtualRoleViewModel) this.c.getValue()).el1(profileNaviParam.getUserName(), profileNaviParam.getUserState(), profileNaviParam.getInteractList(), !z);
            ProfileNaviMultipleRolesViewModel profileNaviMultipleRolesViewModel = (ProfileNaviMultipleRolesViewModel) this.d.getValue();
            profileNaviMultipleRolesViewModel.ol1(profileNaviParam.getActionPoseApplyKey());
            profileNaviMultipleRolesViewModel.pl1(profileNaviParam.getBackgroundApplyKey());
            profileNaviMultipleRolesViewModel.nl1(!profileNaviParam.getHideChangeFriends());
            profileNaviMultipleRolesViewModel.ml1(true ^ profileNaviParam.getHideChangeBackground());
            profileNaviMultipleRolesViewModel.tl1(profileNaviParam.getSwitchDefaultActionToast());
            profileNaviMultipleRolesViewModel.ql1(profileNaviParam.getExclusiveGroups());
            profileNaviMultipleRolesViewModel.sl1(profileNaviParam.getMentions());
            profileNaviMultipleRolesViewModel.rl1(profileNaviParam.getHashtags());
            String traceExtraJson = profileNaviParam.getTraceExtraJson();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (traceExtraJson != null) {
                try {
                    Object objFromJson = new Gson().fromJson(traceExtraJson, new TypeToken<HashMap<String, String>>() { // from class: X.089g
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    linkedHashMap.putAll((Map) objFromJson);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ie.ui_.v.pro165", "gextra1ma", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            Map<String, String> map4 = EventHelper.LIZJ;
            ((LinkedHashMap) map4).clear();
            map4.putAll(linkedHashMap);
            this.j = Integer.valueOf(profileNaviParam.getDestination());
        }
        ISubscriber.DefaultImpls.selectSubscribe$default(this, Y3(), new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.ProfileNaviActivity$initViewModelObservers$1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviState) obj).getSelfUserConfig();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviState) obj).setSelfUserConfig((ProfileNaviUserConfigureModel) obj2);
            }
        }, new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.ProfileNaviActivity$initViewModelObservers$2
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviState) obj).getOtherUserConfig();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviState) obj).setOtherUserConfig((List) obj2);
            }
        }, null, new ALambdaS1029S0100000_46(this, 1), 4, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, (JediViewModel) this.f.getValue(), new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.ProfileNaviActivity$initViewModelObservers$4
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((ProfileNaviGuideState) obj).getShouldShowOnBoarding());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviGuideState) obj).setShouldShowOnBoarding(((Boolean) obj2).booleanValue());
            }
        }, null, new ALambdaS982S0100000_46(this, 10), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, (JediViewModel) this.g.getValue(), new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.ProfileNaviActivity$initViewModelObservers$6
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((ProfileNaviOnboardingState) obj).getShouldStartAutoCreation());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviOnboardingState) obj).setShouldStartAutoCreation(((Boolean) obj2).booleanValue());
            }
        }, null, new ALambdaS982S0100000_46(this, 11), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, (JediViewModel) this.i.getValue(), new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.ProfileNaviActivity$initViewModelObservers$8
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((ProfileNaviAutoCreationState) obj).getAutoCreationComplete());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviAutoCreationState) obj).setAutoCreationComplete(((Boolean) obj2).booleanValue());
            }
        }, null, new ALambdaS982S0100000_46(this, 12), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, (JediViewModel) this.e.getValue(), new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.ProfileNaviActivity$initViewModelObservers$10
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((ProfileNaviPublishState) obj).getEnterPublishPage());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviPublishState) obj).setEnterPublishPage(((Boolean) obj2).booleanValue());
            }
        }, null, new ALambdaS982S0100000_46(this, 4), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, (JediViewModel) this.d.getValue(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.ProfileNaviActivity$initViewModelObservers$12
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((ProfileNaviMultipleRolesState) obj).getEnterMultiRoles());
            }
        }, null, new ALambdaS982S0100000_46(this, 5), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, (JediViewModel) this.d.getValue(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.ProfileNaviActivity$initViewModelObservers$14
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((ProfileNaviMultipleRolesState) obj).getChangeClothes());
            }
        }, null, new ALambdaS982S0100000_46(this, 6), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, (JediViewModel) this.c.getValue(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.ProfileNaviActivity$initViewModelObservers$16
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((ProfileNaviVirtualRoleState) obj).getChangeClothes());
            }
        }, null, new ALambdaS982S0100000_46(this, 7), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, (JediViewModel) this.c.getValue(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.ProfileNaviActivity$initViewModelObservers$18
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((ProfileNaviVirtualRoleState) obj).getChangeEmotions());
            }
        }, null, new ALambdaS982S0100000_46(this, 8), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, (JediViewModel) this.i.getValue(), new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.ProfileNaviActivity$initViewModelObservers$20
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((ProfileNaviAutoCreationState) obj).isBackPressed());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviAutoCreationState) obj).setBackPressed(((Boolean) obj2).booleanValue());
            }
        }, null, new ALambdaS982S0100000_46(this, 9), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, Y3(), new MutablePropertyReference1Impl() { // from class: com.bytedance.ies.ui_for_d.view.ProfileNaviActivity$initViewModelObservers$22
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProfileNaviState) obj).getUsers();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ProfileNaviState) obj).setUsers((List) obj2);
            }
        }, null, new ALambdaS979S0100000_42(this, 4), 2, null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ProfileNaviActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void c4(ProfileNaviActivity profileNaviActivity, Fragment fragment) {
        profileNaviActivity.getClass();
        String name = fragment.getClass().getName();
        Intrinsics.checkNotNull(name);
        for (int backStackEntryCount = profileNaviActivity.getSupportFragmentManager().getBackStackEntryCount() - 1; -1 < backStackEntryCount; backStackEntryCount--) {
            FragmentManager.BackStackEntry backStackEntryAt = profileNaviActivity.getSupportFragmentManager().getBackStackEntryAt(backStackEntryCount);
            Intrinsics.checkNotNullExpressionValue(backStackEntryAt, "getBackStackEntryAt(...)");
            String name2 = backStackEntryAt.getName();
            if (name2 != null && Intrinsics.areEqual(name2, name)) {
                profileNaviActivity.getSupportFragmentManager().popBackStack(name, 0);
                return;
            }
        }
        FragmentTransaction fragmentTransactionBeginTransaction = profileNaviActivity.getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.replace(R.id.uzz, fragment, "navi_fragment");
        fragmentTransactionBeginTransaction.addToBackStack(name);
        fragmentTransactionBeginTransaction.commit();
    }

    public final void d4(int i, boolean z) {
        if (!C2186831AbW.LIZ() && i != 4 && i != 3 && !Y3().Yk1(this).getSkipCreatedRedirection()) {
            if (z) {
                if (i == 0 || i == 1) {
                    i = 2;
                }
            } else {
                boolean z2 = getPreferences(0).getBoolean("key_shown_profile_navi_guide_", false);
                if (i == 5) {
                    EventHelper.LJIIJJI("enter_method", "friends_duet_guide");
                }
                i = z2;
            }
            Z3(i);
            return;
        }
        Z3(i);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withState(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return JediView.DefaultImpls.subscribe(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return JediView.DefaultImpls.asyncSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
