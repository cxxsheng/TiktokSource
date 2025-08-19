package com.ss.android.ugc.aweme.account.business.subaccount;

import X.C1261510ip8;
import X.C1261570ipE;
import Y.ACListenerS56S0100000_19;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountLogicHandler;
import com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountLogicHandler$initCreateBtnClickListener$1;
import com.ss.android.ugc.aweme.account.business.ui.AccountChooseLoginWayView;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS956S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ChooseRegisterWayActivity extends BaseAccountFlowActivity {
    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity
    public final void j4(Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity
    public final void k4(Bundle bundle) {
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R.anim.__res_0x7f010054, R.anim.__res_0x7f010055);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.sub5.ChooseRegisterWayActivity", "com_ss_android_ugc_aweme_account_business_subaccount_ChooseRegisterWayActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ac.bu.sub5.ChooseRegisterWayActivity", "com_ss_android_ugc_aweme_account_business_subaccount_ChooseRegisterWayActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = ChooseRegisterWayActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        overridePendingTransition(R.anim.slide_in_bottom, R.anim.__res_0x7f01005d);
        BaseAccountFlowFragment baseAccountFlowFragment = new BaseAccountFlowFragment() { // from class: X.0VIq
            public Map<Integer, View> L = new LinkedHashMap();

            @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
            public final String VV() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
            public final String getFragmentName() {
                return "ChooseRegisterWayFragment";
            }

            @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
            public final int getLayout() {
                return R.layout.__res_0x7f0d0361;
            }

            @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneFullName() {
                return "com/ss/android/ugc/aweme/account/business/subaccount/ChooseRegisterWayFragment";
            }

            @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneSimpleName() {
                return "ChooseRegisterWayFragment";
            }

            @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
            public final void showErrorToast(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
            }

            @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
            public final void _$_clearFindViewByIdCache() {
                this.L.clear();
            }

            @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
            public final void onDestroyView() {
                super.onDestroyView();
                _$_clearFindViewByIdCache();
            }

            @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
            public final Pair<LeftAreaType, RightAreaType> SV() {
                return new Pair<>(LeftAreaType.BACK, RightAreaType.NONE);
            }

            @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
            public final View _$_findCachedViewById(int i) {
                if (this.L == null) {
                    this.L = new LinkedHashMap();
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.L.get(Integer.valueOf(i));
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                    View view = getView();
                    if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                        this.L.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    } else {
                        return null;
                    }
                }
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }

            @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
            public final void onViewCreated(View view, Bundle bundle2) {
                Intrinsics.checkNotNullParameter(view, "view");
                super.onViewCreated(view, bundle2);
                AccountChooseLoginWayView accountChooseLoginWayView = (AccountChooseLoginWayView) _$_findCachedViewById(R.id.r5u);
                if (accountChooseLoginWayView != null) {
                    accountChooseLoginWayView.setTitle("新手机号创建");
                }
                AccountChooseLoginWayView accountChooseLoginWayView2 = (AccountChooseLoginWayView) _$_findCachedViewById(R.id.r5u);
                if (accountChooseLoginWayView2 != null) {
                    accountChooseLoginWayView2.setSubTitle("通过新手机号创建新账号");
                }
                View view_$_findCachedViewById = _$_findCachedViewById(R.id.r5u);
                if (view_$_findCachedViewById != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS56S0100000_19(this, 30));
                }
                User curUser = AccountProxyService.userService().getCurUser();
                String bindPhone = curUser.getBindPhone();
                String nickname = curUser.getNickname();
                AccountChooseLoginWayView accountChooseLoginWayView3 = (AccountChooseLoginWayView) _$_findCachedViewById(R.id.wrp);
                if (accountChooseLoginWayView3 != null) {
                    accountChooseLoginWayView3.setTitle("当前账号辅助创建");
                }
                AccountChooseLoginWayView accountChooseLoginWayView4 = (AccountChooseLoginWayView) _$_findCachedViewById(R.id.wrp);
                if (accountChooseLoginWayView4 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("验证当前账号手机号即可创建新账号，后续登录使用需要验证【");
                    sb.append(nickname);
                    sb.append("】的手机号");
                    sb.append(bindPhone);
                    accountChooseLoginWayView4.setSubTitle(StringBuilderCache.release(sb));
                }
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    Bundle arguments = getArguments();
                    if (arguments == null) {
                        arguments = new Bundle();
                    }
                    int i = arguments.getInt("create_dialog_error_code");
                    CreateSubAccountLogicHandler createSubAccountLogicHandler = new CreateSubAccountLogicHandler(activity, arguments.getString("enter_from"), null, Integer.valueOf(i), arguments.getString("CREATE_DIALOG_ERROR_MSG"), null, new ALambdaS956S0100000_19(this, 20));
                    View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.wrp);
                    if (view_$_findCachedViewById2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new CreateSubAccountLogicHandler$initCreateBtnClickListener$1(createSubAccountLogicHandler));
                    }
                }
                C793650Uy0 c793650Uy0 = new C793650Uy0();
                c793650Uy0.LJFF("enter_from", getEnterFrom());
                c793650Uy0.LJFF("params_for_special", "uc_login");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("create_account_page_show", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.subaccount.ChooseRegisterWayFragment", "com.ss.android.ugc.aweme.account.business.subaccount.ChooseRegisterWayFragment", "mobPageShow", "()V", "0");
            }
        };
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        W3(baseAccountFlowFragment, extras);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ChooseRegisterWayActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
