package com.ss.android.ugc.aweme.im.sdk.group;

import X.C1228070hxC;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1754270vdu;
import X.C396790FaM;
import X.C397000Fah;
import X.C397100Far;
import X.C397510FbW;
import X.InterfaceC1828280xZH;
import X.InterfaceC396940Fab;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.internal.UserActiveStatusRepository;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectModelViewFragment;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupMemberSelectActivity extends BaseImSlideActivity implements InterfaceC1828280xZH {
    public static final /* synthetic */ int h = 0;
    public Map<Integer, View> d = new LinkedHashMap();
    public final C397510FbW e = C397510FbW.LIZ;
    public Fragment f;
    public EnterRelationParams g;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "group_member_select";
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        if (this.f instanceof C396790FaM) {
            overridePendingTransition(R.anim.__res_0x7f01019e, R.anim.__res_0x7f0101a3);
        }
        if (this.f instanceof InterfaceC396940Fab) {
            overridePendingTransition(R.anim.__res_0x7f01019e, 0);
        }
    }

    @Override // X.InterfaceC1828280xZH
    public final ViewGroup getDecorView() {
        BaseSelectFragment baseSelectFragment;
        ViewGroup decorView;
        Fragment fragment = this.f;
        if (!(fragment instanceof BaseSelectFragment) || (baseSelectFragment = (BaseSelectFragment) fragment) == null || (decorView = baseSelectFragment.getDecorView()) == null) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        }
        return decorView;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.__res_0x7f060004);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.gr.GroupMemberSelectActivity", "com_ss_android_ugc_aweme_im_sdk_group_GroupMemberSelectActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.gr.GroupMemberSelectActivity", "com_ss_android_ugc_aweme_im_sdk_group_GroupMemberSelectActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        Fragment fragment = this.f;
        if (fragment instanceof C396790FaM) {
            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.group.AtMemberFragment");
            if (!((BaseSelectFragment) fragment).handleBackPressed()) {
                super.onBackPressed();
            }
        }
        Fragment fragment2 = this.f;
        if (fragment2 instanceof GroupManagerAddFragment) {
            Intrinsics.checkNotNull(fragment2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.group.GroupManagerAddFragment");
            if (!((BaseSelectFragment) fragment2).handleBackPressed()) {
                super.onBackPressed();
            }
        }
        Fragment fragment3 = this.f;
        if (fragment3 instanceof C397000Fah) {
            Intrinsics.checkNotNull(fragment3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.group.GroupManagerRemoveFragment");
            if (!((BaseSelectFragment) fragment3).handleBackPressed()) {
                super.onBackPressed();
            }
        }
        Fragment fragment4 = this.f;
        if (fragment4 instanceof GroupMemberDetailFragment) {
            Intrinsics.checkNotNull(fragment4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.group.GroupMemberDetailFragment");
            FragmentActivity activity = fragment4.getActivity();
            if (activity != null) {
                activity.finish();
            }
            UserActiveStatusRepository userActiveStatusRepositoryLJIIZILJ = UserActiveStatusManager.LJIIZILJ();
            Disposable disposable = userActiveStatusRepositoryLJIIZILJ.LJIIIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            userActiveStatusRepositoryLJIIZILJ.LJIIIZ = null;
        }
        Fragment fragment5 = this.f;
        if (fragment5 instanceof C397100Far) {
            Intrinsics.checkNotNull(fragment5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.group.GroupMemberInActiveFragment");
            ((BaseSelectFragment) fragment5).handleBackPressed();
        }
        ActivityResultCaller activityResultCaller = this.f;
        if (activityResultCaller instanceof InterfaceC396940Fab) {
            Intrinsics.checkNotNull(activityResultCaller, "null cannot be cast to non-null type com.aweme.im.platform.host.business.xrtc.wrapper.IGroupVideoChatBottomSheetFragment");
            if (!((InterfaceC396940Fab) activityResultCaller).handleBackPressed()) {
                super.onBackPressed();
            }
        }
        Fragment fragment6 = this.f;
        if (fragment6 instanceof GroupDangerMemberFragment) {
            Intrinsics.checkNotNull(fragment6, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.group.GroupDangerMemberFragment");
            ((BaseSelectFragment) fragment6).handleBackPressed();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        EnterRelationParams enterRelationParams;
        int i;
        String name = GroupMemberSelectActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            enterRelationParams = (EnterRelationParams) extras.getParcelable("key_enter_relation_select_params");
        } else {
            enterRelationParams = null;
        }
        this.g = enterRelationParams;
        if (enterRelationParams == null && Intrinsics.areEqual("resolve_risk", getIntent().getStringExtra("type"))) {
            EnterRelationParams.V2.getClass();
            EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(35, null);
            builderLIZ.LIZ.A = getIntent().getStringExtra("converstion_id");
            Long lValueOf = Long.valueOf(getIntent().getLongExtra("conversation_short_id", 0L));
            EnterRelationParams enterRelationParams2 = builderLIZ.LIZ;
            enterRelationParams2.B = lValueOf;
            this.g = enterRelationParams2;
        }
        setTheme(R.style.__res_0x7f1201a8);
        if (Build.VERSION.SDK_INT >= 30) {
            setTranslucent(true);
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1648);
        C1754270vdu.LIZ().LIZ().setupStatusBar(this);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("GROUP_MEMBER_FRAGMENT_TAG");
        if (fragmentFindFragmentByTag == null) {
            EnterRelationParams enterRelationParams3 = this.g;
            if (enterRelationParams3 != null) {
                i = enterRelationParams3.d;
            } else {
                i = 15;
            }
            this.e.getClass();
            fragmentFindFragmentByTag = C397510FbW.LIZ(i, null);
        }
        this.f = fragmentFindFragmentByTag;
        if (fragmentFindFragmentByTag != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("key_enter_relation_select_params", this.g);
            fragmentFindFragmentByTag.setArguments(bundle2);
            fragmentTransactionBeginTransaction.replace(R.id.gif, fragmentFindFragmentByTag, "GROUP_MEMBER_FRAGMENT_TAG");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        Fragment fragment = this.f;
        if ((fragment instanceof C396790FaM) || (fragment instanceof InterfaceC396940Fab)) {
            overridePendingTransition(R.anim.__res_0x7f0101a2, R.anim.__res_0x7f01019e);
        }
        if (this.f instanceof BaseSelectModelViewFragment) {
            C1228070hxC.LIZ(this);
            if (this.d == null) {
                this.d = new LinkedHashMap();
            }
            View viewFindViewById = (View) ((LinkedHashMap) this.d).get(Integer.valueOf(R.id.root_view));
            if (viewFindViewById == null) {
                viewFindViewById = findViewById(R.id.root_view);
                if (viewFindViewById != null) {
                    this.d.put(Integer.valueOf(R.id.root_view), viewFindViewById);
                } else {
                    viewFindViewById = null;
                }
            }
            viewFindViewById.setBackground(null);
            overridePendingTransition(0, 0);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), GroupMemberSelectActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("GroupMemberSelectActivity");
        }
        super.onActivityResult(i, i2, intent);
        Fragment fragment = this.f;
        if (fragment != null) {
            fragment.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }
}
