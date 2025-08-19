package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant;

import X.C0FX6;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1486205l3;
import X.C1720520ulT;
import X.C1727210uwG;
import X.C1754270vdu;
import X.C394320FRj;
import X.C555440Ljf;
import X.C559630LqQ;
import X.InterfaceC1847080y3b;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.facebook.drawee.drawable.ScalingUtils;
import com.gyf.barlibrary.ImmersionBar;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.common.settings.IMGroupAIManageBgSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes54.dex */
public final class GroupAIManageActivity extends BaseImSlideActivity {
    public static final /* synthetic */ int g = 0;
    public String d = "";
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 219));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(215));

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "GroupAIManageActivity";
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
        immersionBarWith.transparentStatusBar();
        immersionBarWith.statusBarDarkFont(!PlatformAbility.LIZIZ.getApplication().isNightMode());
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.gr.im.bu.set.ui.ass1.GroupAIManageActivity", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_assistant_GroupAIManageActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.gr.im.bu.set.ui.ass1.GroupAIManageActivity", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_assistant_GroupAIManageActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void init() {
        String strLIZIZ;
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.wm1);
        recyclerView.setAdapter((RecyclerView.Adapter) this.f.getValue());
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setItemAnimator(null);
        ((GroupAIManageViewModel) this.e.getValue()).a.observe(this, new C394320FRj(new ALambdaS481S0200000_8(this, recyclerView, 69)));
        View viewFindViewById = findViewById(R.id.k6x);
        if (viewFindViewById != null) {
            IMExtKt.setHeight(viewFindViewById, StatusBarUtil.getStatusBarHeight());
        }
        ((ImTextTitleBar) findViewById(R.id.title_bar)).setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0FX7
            @Override // X.InterfaceC1847080y3b
            public final void LIZ() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void R3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void S3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void T3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void U3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void V3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void W3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void X3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void Y3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZIZ() {
                this.LIZ.finish();
            }
        });
        ImageView imageView = (ImageView) findViewById(R.id.nq9);
        if (imageView != null) {
            if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                strLIZIZ = ((C0FX6) IMGroupAIManageBgSettings.LIZIZ.getValue()).LIZ();
            } else {
                strLIZIZ = ((C0FX6) IMGroupAIManageBgSettings.LIZIZ.getValue()).LIZIZ();
            }
            C555440Ljf c555440Ljf = new C555440Ljf(imageView);
            ScalingUtils.ScaleType scaleType = ScalingUtils.ScaleType.FIT_XY;
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJJIJIIJIL = scaleType;
            frescoLoadParams.LIZLLL = strLIZIZ;
            c555440Ljf.LIZ("cause_GroupAIManageActivity");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        }
        GroupAIManageViewModel groupAIManageViewModel = (GroupAIManageViewModel) this.e.getValue();
        String conversationId = this.d;
        groupAIManageViewModel.getClass();
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(groupAIManageViewModel), null, null, new GroupAIManageViewModel$loadData$1(groupAIManageViewModel, conversationId, null, null), 3, null);
        ((GroupAIManageViewModel) this.e.getValue()).b.observe(this, new C394320FRj(new ALambdaS892S0100000_8(this, 210)));
    }

    public final void X3(boolean z) {
        GroupAIManageViewModel groupAIManageViewModel = (GroupAIManageViewModel) this.e.getValue();
        groupAIManageViewModel.getClass();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(groupAIManageViewModel), null, null, new GroupAIManageViewModel$updateSetting$1(groupAIManageViewModel, z, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = GroupAIManageActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1643);
        String stringExtra = getIntent().getStringExtra("conversation_id");
        if (stringExtra == null) {
            C559630LqQ.LJFF("GroupAIManageActivity need params: conversationId!", false, false, false, 14);
            return;
        }
        this.d = stringExtra;
        C1754270vdu.LIZ().LIZ().setupStatusBar(this);
        if (C1720520ulT.LIZJ) {
            C1727210uwG.LIZIZ(this);
        } else {
            C1486205l3.LIZ(this);
        }
        if (isFinishing()) {
            return;
        }
        init();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), GroupAIManageActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
