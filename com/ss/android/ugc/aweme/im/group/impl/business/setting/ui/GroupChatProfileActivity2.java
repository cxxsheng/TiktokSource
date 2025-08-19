package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1710190uUo;
import X.C1723450uqC;
import X.C1750370vXc;
import X.C1754620veT;
import X.C1755170vfM;
import X.C1832350xfq;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C394920FTr;
import X.C398280Fcl;
import X.C398880Fdj;
import X.C399000Fdv;
import X.InterfaceC1710110uUg;
import X.InterfaceC398910Fdm;
import Y.ACListenerS45S0100000_8;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.common.utils.UExKt;
import com.gyf.barlibrary.ImmersionBar;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.exp.IMPublicGroupAgreementEntryExp;
import com.ss.android.ugc.aweme.im.group.api.exp.ImSafeGroupBigFontSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMWallpaperFragmentSetting;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.BaseChatProfileActivity;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.GroupChatBlockWrapper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.sdk.widget.AutoRTLImageView;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes54.dex */
public final class GroupChatProfileActivity2 extends BaseChatProfileActivity {
    public static final /* synthetic */ int o = 0;
    public String i;
    public GroupChatBlockWrapper j;
    public ConversationModelImpl k;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f10616m;
    public int l = R.color.__res_0x7f060123;
    public final C1710190uUo n = new InterfaceC1710110uUg() { // from class: X.0uUo
        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ int getSortSeq() {
            return 0;
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onAddMembers(List list) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onCreateConversation(Conversation conversation) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onDissolveConversation(Conversation conversation) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onLeaveConversation(Conversation conversation) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onLoadMember2(String str, List list) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onPreloadMember(Map map) {
            IConversationObserver.CC.$default$onPreloadMember(this, map);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onRemoveMembers(List list) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
            IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
            return IConversationObserver.CC.$default$onUpdateConversation(this, conversation, updateConversationInfo);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i) {
            IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onUpdateMembers(List list) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
            IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final void onUpdateConversation(Conversation conversation, int i) {
            String strLJJLIIIJLLLLLLLZ;
            if (conversation != null && (strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversation)) != null && strLJJLIIIJLLLLLLLZ.length() != 0 && !Intrinsics.areEqual(this.a.i, strLJJLIIIJLLLLLLLZ)) {
                this.a.a4();
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.BaseChatProfileActivity
    public final int Z3() {
        return R.layout.__res_0x7f0d1644;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "chat_detail_group";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        GroupChatBlockWrapper groupChatBlockWrapper = this.j;
        if (groupChatBlockWrapper != null) {
            groupChatBlockWrapper.LJ.LJJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.BaseChatProfileActivity, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ConversationModelImpl conversationModelImpl = this.k;
        if (conversationModelImpl != null) {
            conversationModelImpl.LJIIL();
        }
        EventBusWrapper.unregister(this);
        GroupChatBlockWrapper groupChatBlockWrapper = this.j;
        if (groupChatBlockWrapper != null) {
            groupChatBlockWrapper.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.BaseChatProfileActivity, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.BaseChatProfileActivity, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(this.l);
        immersionBarWith.statusBarDarkFont(!PlatformAbility.LIZIZ.getApplication().isNightMode());
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.BaseChatProfileActivity, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupChatProfileActivity2", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupChatProfileActivity2_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupChatProfileActivity2", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupChatProfileActivity2_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void a4() {
        ImTextTitleBar imTextTitleBar = (ImTextTitleBar) findViewById(R.id.title_bar);
        Intrinsics.checkNotNull(imTextTitleBar);
        Intrinsics.checkNotNullParameter(imTextTitleBar, "<set-?>");
        this.e = imTextTitleBar;
        if (!ConversationExtKt.LLILZ(C1723450uqC.LIZ().LJII(this.g))) {
            imTextTitleBar.setTitle(R.string.__res_0x7f1141c5);
            return;
        }
        imTextTitleBar.setTitle(R.string.__res_0x7f1141c6);
        if (IMPublicGroupAgreementEntryExp.LIZ() == 2 || IMPublicGroupAgreementEntryExp.LIZ() == 4) {
            int dp = getDp(24);
            int dp2 = getDp(24);
            AutoRTLImageView autoRTLImageView = imTextTitleBar.H;
            if (autoRTLImageView != null) {
                ViewGroup.LayoutParams layoutParams = autoRTLImageView.getLayoutParams();
                layoutParams.width = dp;
                layoutParams.height = dp2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imTextTitleBar.H, layoutParams);
            }
            imTextTitleBar.setRightIcon(R.drawable.im_icon_settings_page_group_agreement);
            View rightIconView = imTextTitleBar.getRightIconView();
            if (rightIconView != null) {
                if (!(rightIconView instanceof ImageView)) {
                    rightIconView = null;
                }
                ImageView imageView = (ImageView) rightIconView;
                if (imageView != null) {
                    imageView.setImageTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imTextTitleBar.getContext(), R.color.TextPrimary)));
                }
            }
            ViewGroup rightView = imTextTitleBar.getRightView();
            if (rightView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rightView, new ACListenerS45S0100000_8(this, 39));
            }
            String str = C1848800y6N.LIZ;
            C1848800y6N.LJJLI("chat_setting", this.g, "show");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.BaseChatProfileActivity
    public final void initParams() {
        String stringExtra;
        String stringExtra2;
        Intent intent = getIntent();
        if (intent != null) {
            stringExtra = intent.getStringExtra("conversation_id");
        } else {
            stringExtra = null;
        }
        String strValueOf = String.valueOf(stringExtra);
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        this.g = strValueOf;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.g);
        if (!StringsKt__StringsKt.isBlank(this.g) && conversationLJII != null) {
            this.i = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII);
            if (!ImAbNewReportV2Experiment.LIZ()) {
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("chat_type", "group");
                c1849320y7D.LJJIFFI("group_type", ConversationExtKt.LJJJLZIJ(conversationLJII));
                C1866710yZG.LJFF("chat_setting_show", c1849320y7D.builder());
            }
            C398880Fdj c398880Fdj = new C398880Fdj();
            c398880Fdj.LIZ = this;
            String convID = this.g;
            Intrinsics.checkNotNullParameter(convID, "convID");
            c398880Fdj.LIZJ = convID;
            c398880Fdj.LJ = new C1755170vfM();
            InterfaceC398910Fdm<C1755170vfM> processor = C1832350xfq.LIZ(this.g);
            Intrinsics.checkNotNullParameter(processor, "processor");
            c398880Fdj.LIZLLL = processor;
            c398880Fdj.LIZJ(GroupChatBlockWrapper.FROM.PROFILE);
            Intent intent2 = getIntent();
            boolean booleanExtra = false;
            if (intent2 != null) {
                booleanExtra = intent2.getBooleanExtra("edit_group_info_notice", false);
            }
            c398880Fdj.LIZIZ("edit_group_info_notice", Boolean.valueOf(booleanExtra));
            Intent intent3 = getIntent();
            if (intent3 == null || (stringExtra2 = intent3.getStringExtra("quit")) == null) {
                stringExtra2 = "";
            }
            c398880Fdj.LIZIZ("quit", stringExtra2);
            this.j = c398880Fdj.LIZ();
            ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(this.g);
            this.k = conversationModelImplLIZ;
            conversationModelImplLIZ.LJFF(this.n);
            C1750370vXc.LIZ(this.g);
            return;
        }
        finish();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.BaseChatProfileActivity
    public final void initViews() {
        View viewLIZIZ;
        View viewFindViewById = findViewById(R.id.title_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ImTextTitleBar imTextTitleBar = (ImTextTitleBar) viewFindViewById;
        Intrinsics.checkNotNullParameter(imTextTitleBar, "<set-?>");
        this.e = imTextTitleBar;
        this.f10616m = (ViewGroup) findViewById(R.id._2au_res_0x7f0ab82b);
        View viewFindViewById2 = findViewById(R.id._0m4_res_0x7f0aad74);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.f = viewFindViewById2;
        ImTextTitleBar imTextTitleBar2 = this.e;
        ViewGroup.LayoutParams layoutParams = null;
        if (imTextTitleBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTitleBar");
            imTextTitleBar2 = null;
        }
        imTextTitleBar2.setVisibility(0);
        a4();
        IMExtKt.setHeight(findViewById(R.id.status_bar), StatusBarUtil.getStatusBarHeight());
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.t__res_0x7f0a0389);
        GroupChatBlockWrapper groupChatBlockWrapper = this.j;
        if (groupChatBlockWrapper != null) {
            Intrinsics.checkNotNull(viewGroup);
            viewLIZIZ = groupChatBlockWrapper.LIZIZ(viewGroup);
        } else {
            viewLIZIZ = null;
        }
        viewGroup.addView(viewLIZIZ);
        if (ImSafeGroupBigFontSetting.LIZ()) {
            ImTextTitleBar imTextTitleBar3 = this.e;
            if (imTextTitleBar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTitleBar");
                imTextTitleBar3 = null;
            }
            C398280Fcl.LIZ(imTextTitleBar3);
            ViewGroup viewGroup2 = this.f10616m;
            if (viewGroup2 != null) {
                ViewGroup.LayoutParams layoutParams2 = viewGroup2.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = UExKt.LIZIZ(44);
                    layoutParams = layoutParams2;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams);
            }
            findViewById(R.id.t__res_0x7f0a0389).setPadding(0, UExKt.LIZIZ(12), 0, UExKt.LIZIZ(16));
        }
    }

    @Subscribe
    public final void onEvent(C394920FTr event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            finish();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C399000Fdv event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (((Boolean) IMWallpaperFragmentSetting.LIZ.getValue()).booleanValue()) {
            if (event.LIZ && getLifecycle().getCurrentState().compareTo(Lifecycle.State.DESTROYED) >= 0) {
                finish();
                return;
            }
            return;
        }
        if (getLifecycle().getCurrentState().compareTo(Lifecycle.State.DESTROYED) >= 0) {
            finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.BaseChatProfileActivity, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i;
        String name = GroupChatProfileActivity2.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            i = R.color.__res_0x7f06011b;
        } else {
            i = R.color.__res_0x7f060123;
        }
        this.l = i;
        super.onCreate(bundle);
        findViewById(R.id.rmz).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), this.l));
        EventBusWrapper.register(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), GroupChatProfileActivity2.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
