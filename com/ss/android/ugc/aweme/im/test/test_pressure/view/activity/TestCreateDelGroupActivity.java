package com.ss.android.ugc.aweme.im.test.test_pressure.view.activity;

import X.C054C;
import X.C0G0D;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1745020vOz;
import X.C1754270vdu;
import Y.ACListenerS40S0100000_2;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.google.android.material.tabs.TabLayout;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.internal.IGroupService;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.test.test_pressure.logic.adapter.TestCreateDelConFPA;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS77S0301000_8;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes23.dex */
public final class TestCreateDelGroupActivity extends BaseImSlideActivity {
    public static final /* synthetic */ int h = 0;
    public Map<Integer, View> d = new LinkedHashMap();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 327));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 328));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 326));

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "TestCreateDelGroupActivity";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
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
        immersionBarWith.statusBarColor(R.color.BGPrimary);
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.tes.tes9.v.act.TestCreateDelGroupActivity", "com_ss_android_ugc_aweme_im_test_test_pressure_view_activity_TestCreateDelGroupActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.tes.tes9.v.act.TestCreateDelGroupActivity", "com_ss_android_ugc_aweme_im_test_test_pressure_view_activity_TestCreateDelGroupActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewFindViewById = this.d.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.d.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        String name = TestCreateDelGroupActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d163a);
        ViewPager viewPager = (ViewPager) this.f.getValue();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        viewPager.setAdapter(new TestCreateDelConFPA(supportFragmentManager));
        ((ViewPager) this.f.getValue()).setOffscreenPageLimit(3);
        ((TabLayout) this.e.getValue()).setupWithViewPager((ViewPager) this.f.getValue());
        View leftView = ((ImTextTitleBar) _$_findCachedViewById(R.id._3tv_res_0x7f0ac17f)).getLeftView();
        if (leftView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(leftView, new ACListenerS40S0100000_2(this, 2966));
        }
        ViewGroup rightView = ((ImTextTitleBar) _$_findCachedViewById(R.id._3tv_res_0x7f0ac17f)).getRightView();
        if (rightView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rightView, new ACListenerS40S0100000_2(this, 2967));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.yye), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.test.test_pressure.view.activity.TestCreateDelGroupActivity$initListener$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws NumberFormatException {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, TestCreateDelGroupActivity$initListener$3.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(TestCreateDelGroupActivity$initListener$3 testCreateDelGroupActivity$initListener$3, View view) throws NumberFormatException {
                String simpleName;
                int i;
                final CharSequence text;
                final List<IMUser> value = ((C054C) testCreateDelGroupActivity$initListener$3.a.g.getValue()).a.getValue();
                if (value != null && value.size() >= 2) {
                    C1745020vOz.LJIIIIZZ(testCreateDelGroupActivity$initListener$3.a, "开始创建会话", 0, 12);
                    Editable text2 = ((AppCompatEditText) testCreateDelGroupActivity$initListener$3.a._$_findCachedViewById(R.id.fen)).getText();
                    if (text2 != null && text2.length() != 0) {
                        i = Integer.parseInt(String.valueOf(((AppCompatEditText) testCreateDelGroupActivity$initListener$3.a._$_findCachedViewById(R.id.fen)).getText()));
                    } else {
                        i = 0;
                    }
                    Editable text3 = ((AppCompatEditText) testCreateDelGroupActivity$initListener$3.a._$_findCachedViewById(R.id.j_0)).getText();
                    if (text3 != null && text3.length() != 0) {
                        text = ((AppCompatEditText) testCreateDelGroupActivity$initListener$3.a._$_findCachedViewById(R.id.j_0)).getText();
                    } else {
                        text = "压测群";
                    }
                    Looper looperMyLooper = Looper.myLooper();
                    if (looperMyLooper == null) {
                        looperMyLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                    }
                    TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper);
                    QmiHandler.setName2(transmitHandler, "TestCreateDelGroupActivity$initListener$3_com_ss_android_ugc_aweme_im_test_test_pressure_view_activity_TestCreateDelGroupActivity$initListener$3__onClick$___twin____$i$f$__cast");
                    final TransmitHandler transmitHandler2 = transmitHandler;
                    for (final int i2 = 0; i2 < i; i2++) {
                        final TestCreateDelGroupActivity testCreateDelGroupActivity = testCreateDelGroupActivity$initListener$3.a;
                        transmitHandler2.postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.im.test.test_pressure.view.activity.TestCreateDelGroupActivity$initListener$3.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                String uid;
                                IGroupService iGroupServiceLIZLLL = C1754270vdu.LIZLLL();
                                CreateGroupParams createGroupParams = new CreateGroupParams();
                                List<IMUser> list = value;
                                Handler handler = transmitHandler2;
                                CharSequence charSequence = text;
                                int i3 = i2;
                                TestCreateDelGroupActivity testCreateDelGroupActivity2 = testCreateDelGroupActivity;
                                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                                for (IMUser iMUser : list) {
                                    Long longOrNull = null;
                                    if ((iMUser instanceof IMUser) && iMUser != null && (uid = iMUser.getUid()) != null) {
                                        longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid);
                                    }
                                    arrayList.add(Long.valueOf(C0G0D.LJII(longOrNull)));
                                }
                                createGroupParams.addUserIdList(arrayList);
                                createGroupParams.setCallbackForInner(new ALambdaS77S0301000_8(handler, charSequence, i3, testCreateDelGroupActivity2, 7));
                                iGroupServiceLIZLLL.LJIIIZ(createGroupParams);
                            }
                        }, 500L);
                    }
                } else {
                    C1745020vOz.LJIIIIZZ(testCreateDelGroupActivity$initListener$3.a, "请至少选择两个好友", 0, 12);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(testCreateDelGroupActivity$initListener$3.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.tes.tes9.v.act.TestCreateDelGroupActivity$initListener$3", "com_ss_android_ugc_aweme_im_test_test_pressure_view_activity_TestCreateDelGroupActivity$initListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.yyf), new ACListenerS40S0100000_2(this, 2968));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TestCreateDelGroupActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
