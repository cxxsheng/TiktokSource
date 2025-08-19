package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import X.C0FXQ;
import X.C0FXU;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1722940upN;
import X.C1723450uqC;
import X.C234100oa;
import X.InterfaceC1847080y3b;
import Y.ACListenerS40S0100000_2;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.ability.AIDoubleShowModel;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AddedAIDoubleViewModel;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.GroupAiDoubleListAdapter;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.PageType;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import java.io.Serializable;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupAddedAiDoubleActivity extends BaseImSlideActivity implements C0FXQ {
    public static final /* synthetic */ int j = 0;
    public EnterAiDoubleListPageParams d;
    public Conversation f;
    public GroupAiDoubleListAdapter g;
    public ViewGroup i;
    public String e = "";
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 212));

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "GroupOwnerInviteAiDoubleActivity";
    }

    public final AddedAIDoubleViewModel Z3() {
        return (AddedAIDoubleViewModel) this.h.getValue();
    }

    public final boolean X3() {
        if (C234100oa.LIZ()) {
            return false;
        }
        if (!ConversationExtKt.LLILL(this.f) && ConversationExtKt.LLILZ(this.f)) {
            return false;
        }
        return true;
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

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupAddedAiDoubleActivity", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupAddedAiDoubleActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupAddedAiDoubleActivity", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupAddedAiDoubleActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void a4() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (this.i == null) {
            View viewInflate = ((ViewStub) findViewById(R.id.acx)).inflate();
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            this.i = (ViewGroup) viewInflate;
        }
        ViewGroup viewGroup = this.i;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.sl6);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (C234100oa.LIZ() || (!ConversationExtKt.LLILL(this.f) && ConversationExtKt.LLILZ(this.f))) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            } else {
                return;
            }
        } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2600));
    }

    public final void Y3() {
        String str;
        String str2;
        String str3;
        HashMap<String, String> ext;
        String str4;
        HashMap<String, String> ext2;
        HashMap<String, String> ext3;
        HashMap<String, String> ext4;
        String str5 = this.e;
        PageType pageType = PageType.INVITE;
        HashMap map = new HashMap();
        EnterAiDoubleListPageParams enterAiDoubleListPageParams = this.d;
        String str6 = "chat_setting";
        if (enterAiDoubleListPageParams == null || (ext4 = enterAiDoubleListPageParams.getExt()) == null || (str = ext4.get("enter_from")) == null) {
            str = "chat_setting";
        }
        map.put("enter_from", str);
        EnterAiDoubleListPageParams enterAiDoubleListPageParams2 = this.d;
        if (enterAiDoubleListPageParams2 == null || (ext3 = enterAiDoubleListPageParams2.getExt()) == null || (str2 = ext3.get("enter_method")) == null) {
            str2 = "click_setting_page";
        }
        map.put("enter_method", str2);
        EnterAiDoubleListPageParams enterAiDoubleListPageParams3 = this.d;
        if (enterAiDoubleListPageParams3 == null || (ext2 = enterAiDoubleListPageParams3.getExt()) == null || (str3 = ext2.get("source")) == null) {
            str3 = "chat_setting";
        }
        map.put("source", str3);
        EnterAiDoubleListPageParams enterAiDoubleListPageParams4 = new EnterAiDoubleListPageParams(str5, pageType, map);
        Intent intent = new Intent(this, (Class<?>) GroupInviteAIDoubleListActivity.class);
        intent.putExtra("enter_params", enterAiDoubleListPageParams4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent);
        HashMap map2 = new HashMap();
        EnterAiDoubleListPageParams enterAiDoubleListPageParams5 = this.d;
        if (enterAiDoubleListPageParams5 != null && (ext = enterAiDoubleListPageParams5.getExt()) != null && (str4 = ext.get("enter_from")) != null) {
            str6 = str4;
        }
        map2.put("enter_from", str6);
        map2.put("click_type", "invite");
        C1722940upN.LIZIZ(this.f, "group_ai_role_list_click", map2);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        EnterAiDoubleListPageParams enterAiDoubleListPageParams;
        String conversationId;
        WindowInsetsController insetsController;
        String name = GroupAddedAiDoubleActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1874);
        Serializable serializableExtra = getIntent().getSerializableExtra("enterParams");
        if (serializableExtra instanceof EnterAiDoubleListPageParams) {
            enterAiDoubleListPageParams = (EnterAiDoubleListPageParams) serializableExtra;
        } else {
            enterAiDoubleListPageParams = null;
        }
        this.d = enterAiDoubleListPageParams;
        if (enterAiDoubleListPageParams == null || (conversationId = enterAiDoubleListPageParams.getConversationId()) == null) {
            conversationId = "";
        }
        this.e = conversationId;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.e);
        this.f = conversationLJII;
        if (conversationLJII != null) {
            conversationLJII.getConversationShortId();
        }
        ImTextTitleBar imTextTitleBar = (ImTextTitleBar) findViewById(R.id.title_bar);
        if (!X3() && imTextTitleBar != null) {
            imTextTitleBar.setRightText("");
        }
        imTextTitleBar.setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0FXL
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

            @Override // X.InterfaceC1847080y3b
            public final void LIZ() {
                if (this.LIZ.X3()) {
                    this.LIZ.Y3();
                }
            }
        });
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), OpenOptimizeTakePhotoMaxH.OPTION_H);
            getWindow().setStatusBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f06011b));
            if (Build.VERSION.SDK_INT >= 30 && (insetsController = getWindow().getInsetsController()) != null) {
                insetsController.setSystemBarsAppearance(0, WindowInsets.Type.statusBars());
            }
        }
        if (this.d == null) {
            String str = this.e;
            PageType pageType = PageType.MANAGE;
            HashMap map = new HashMap();
            map.put("enter_from", "chat_setting");
            map.put("enter_method", "click_setting_page");
            map.put("source", "chat_setting");
            this.d = new EnterAiDoubleListPageParams(str, pageType, map);
        }
        EnterAiDoubleListPageParams enterAiDoubleListPageParams2 = this.d;
        Intrinsics.checkNotNull(enterAiDoubleListPageParams2);
        GroupAiDoubleListAdapter groupAiDoubleListAdapter = new GroupAiDoubleListAdapter(enterAiDoubleListPageParams2);
        Z3();
        groupAiDoubleListAdapter.A = new C0FXU() { // from class: X.0FXK
            @Override // X.C0FXU
            public final void LIZ(AIDoubleShowModel aiUser) {
                Collection collection;
                List<T> list;
                Intrinsics.checkNotNullParameter(aiUser, "aiUser");
                AddedAIDoubleViewModel addedAIDoubleViewModelZ3 = this.LIZ.Z3();
                addedAIDoubleViewModelZ3.getClass();
                List<AIDoubleShowModel> value = addedAIDoubleViewModelZ3.Yk1().getValue();
                if (value != null) {
                    value.remove(aiUser);
                }
                addedAIDoubleViewModelZ3.Yk1().setValue(value);
                GroupAiDoubleListAdapter groupAiDoubleListAdapter2 = this.LIZ.g;
                if (groupAiDoubleListAdapter2 != null && (list = groupAiDoubleListAdapter2.mItems) != 0) {
                    list.remove(aiUser);
                }
                GroupAiDoubleListAdapter groupAiDoubleListAdapter3 = this.LIZ.g;
                if (groupAiDoubleListAdapter3 == null || (collection = groupAiDoubleListAdapter3.mItems) == null || collection.isEmpty()) {
                    this.LIZ.a4();
                }
                DuxToast.showText(this.LIZ, "已移除AI分身");
                GroupAiDoubleListAdapter groupAiDoubleListAdapter4 = this.LIZ.g;
                if (groupAiDoubleListAdapter4 != null) {
                    groupAiDoubleListAdapter4.notifyDataSetChanged();
                }
            }
        };
        this.g = groupAiDoubleListAdapter;
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.wl__res_0x7f0a9409);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        recyclerView.setAdapter(this.g);
        this.f = C1723450uqC.LIZ().LJII(this.e);
        Z3().kl1(this.e, new ALambdaS892S0100000_8(this, 206));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), GroupAddedAiDoubleActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
