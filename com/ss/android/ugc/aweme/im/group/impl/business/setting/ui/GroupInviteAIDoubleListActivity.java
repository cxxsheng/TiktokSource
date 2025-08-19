package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import X.C0FXQ;
import X.C0XH9;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1723450uqC;
import X.C20433414qf;
import X.InterfaceC1847080y3b;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.ability.AIDoubleShowModel;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleManageUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupInviteAIDoubleListActivity extends BaseImSlideActivity implements C0FXQ, C0XH9<AIDoubleShowModel> {
    public static final /* synthetic */ int i = 0;
    public EnterAiDoubleListPageParams d;
    public ViewGroup e;
    public ViewGroup f;
    public Conversation g;
    public boolean h;

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<AIDoubleShowModel> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<AIDoubleShowModel> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<AIDoubleShowModel> list, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "GroupInviteAIDoubleListActivity";
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
    }

    @Override // X.C0XH9
    public final void showLoading() {
        DmtStatusView dmtStatusView = (DmtStatusView) findViewById(R.id.uje);
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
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

    public final void initData() {
        long conversationShortId;
        String conversationId;
        if (this.d != null) {
            showLoading();
            Conversation conversation = this.g;
            if (conversation != null) {
                conversationShortId = conversation.getConversationShortId();
            } else {
                conversationShortId = 0;
            }
            Conversation conversation2 = this.g;
            if (conversation2 == null || (conversationId = conversation2.getConversationId()) == null) {
                conversationId = "";
            }
            AIDoubleManageUtils.LIZJ(conversationShortId, conversationId, "group_invite_recommend", "click_group_add_bot_setting", null, new ALambdaS892S0100000_8(this, 207));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupInviteAIDoubleListActivity", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupInviteAIDoubleListActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupInviteAIDoubleListActivity", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupInviteAIDoubleListActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        EnterAiDoubleListPageParams enterAiDoubleListPageParams;
        String conversationId;
        WindowInsetsController insetsController;
        String name = GroupInviteAIDoubleListActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d189d);
        Serializable serializableExtra = getIntent().getSerializableExtra("enter_params");
        if (serializableExtra instanceof EnterAiDoubleListPageParams) {
            enterAiDoubleListPageParams = (EnterAiDoubleListPageParams) serializableExtra;
        } else {
            enterAiDoubleListPageParams = null;
        }
        this.d = enterAiDoubleListPageParams;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        EnterAiDoubleListPageParams enterAiDoubleListPageParams2 = this.d;
        if (enterAiDoubleListPageParams2 == null || (conversationId = enterAiDoubleListPageParams2.getConversationId()) == null) {
            conversationId = "";
        }
        this.g = c20433414qfLIZ.LJII(conversationId);
        ((ImTextTitleBar) findViewById(R.id.title_bar)).setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0FXN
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
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), OpenOptimizeTakePhotoMaxH.OPTION_H);
            getWindow().setStatusBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f06011b));
            if (Build.VERSION.SDK_INT >= 30 && (insetsController = getWindow().getInsetsController()) != null) {
                insetsController.setSystemBarsAppearance(0, WindowInsets.Type.statusBars());
            }
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this);
        Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
        DmtStatusView dmtStatusView = (DmtStatusView) findViewById(R.id.uje);
        if (dmtStatusView != null) {
            dmtStatusView.reset();
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        initData();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i2);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), GroupInviteAIDoubleListActivity.class.getName(), null);
        }
        return super.onKeyDown(i2, keyEvent);
    }
}
