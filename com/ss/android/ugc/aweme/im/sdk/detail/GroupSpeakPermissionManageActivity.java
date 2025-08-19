package com.ss.android.ugc.aweme.im.sdk.detail;

import X.AbstractC1754990vf4;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1711240uWV;
import X.C1749990vX0;
import X.C1847060y3Z;
import X.C387380F0r;
import X.C398280Fcl;
import X.InterfaceC1710110uUg;
import X.InterfaceC371120Ea3;
import X.InterfaceC398260Fcj;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.SpeakPermissionMode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.exp.ImSafeGroupBigFontSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.detail.viewmodel.GroupSpeakPermissionManageViewModel;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.GroupSpeakableMemberSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS210S1100000_34;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes29.dex */
public final class GroupSpeakPermissionManageActivity extends BaseImSlideActivity implements InterfaceC398260Fcj {
    public static final /* synthetic */ int k = 0;
    public String f;
    public boolean j;
    public final /* synthetic */ C1847060y3Z d = new C1847060y3Z(0);
    public Map<Integer, View> e = new LinkedHashMap();
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 897));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 242));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 898));

    @Override // X.InterfaceC398260Fcj
    public final int getDp(int i) {
        return this.d.getDp(i);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "GroupSpeakPermissionManageActivity";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ((AbstractC1754990vf4) this.g.getValue()).LJIIL();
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.de.GroupSpeakPermissionManageActivity", "com_ss_android_ugc_aweme_im_sdk_detail_GroupSpeakPermissionManageActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.de.GroupSpeakPermissionManageActivity", "com_ss_android_ugc_aweme_im_sdk_detail_GroupSpeakPermissionManageActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        int i;
        super.setStatusBarColor();
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            i = R.color.__res_0x7f060004;
        } else {
            i = R.color.__res_0x7f060123;
        }
        immersionBarWith.statusBarColor(i);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    public final void Z3() {
        Fragment groupSpeakableMemberSelectFragment = new GroupSpeakableMemberSelectFragment();
        Bundle bundle = new Bundle();
        EnterRelationParams.V2.getClass();
        EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(60, null);
        String str = this.f;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conversationId");
            str = null;
        }
        EnterRelationParams enterRelationParams = builderLIZ.LIZ;
        enterRelationParams.A = str;
        bundle.putParcelable("key_enter_relation_select_params", enterRelationParams);
        groupSpeakableMemberSelectFragment.setArguments(bundle);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.__res_0x7f0101b7, R.anim.__res_0x7f0101b8, R.anim.__res_0x7f0101b7, R.anim.__res_0x7f0101b8);
        fragmentTransactionBeginTransaction.add(R.id.itp, groupSpeakableMemberSelectFragment, (String) null);
        fragmentTransactionBeginTransaction.addToBackStack(null);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public final void a4() {
        ViewExtensionsKt.LJII(_$_findCachedViewById(R.id.mgj));
        ViewExtensionsKt.LJII(_$_findCachedViewById(R.id.mhg));
        ViewExtensionsKt.LJII(_$_findCachedViewById(R.id.mhh));
        ViewExtensionsKt.LJII(_$_findCachedViewById(R.id.cdm));
        ViewExtensionsKt.LJIIIIZZ(_$_findCachedViewById(R.id.mhi));
        ViewExtensionsKt.makeGone(_$_findCachedViewById(R.id.itw));
        Conversation conversationLIZIZ = ((AbstractC1754990vf4) this.g.getValue()).LIZIZ();
        if (conversationLIZIZ == null) {
            return;
        }
        SpeakPermissionMode speakPermissionModeLJLIIL = ConversationExtKt.LJLIIL(conversationLIZIZ);
        if (speakPermissionModeLJLIIL == null) {
            if (ConversationExtKt.LLFFF(conversationLIZIZ)) {
                speakPermissionModeLJLIIL = SpeakPermissionMode.OWNER_AND_MANAGER;
            } else {
                speakPermissionModeLJLIIL = SpeakPermissionMode.ALL;
            }
        }
        int i = C1711240uWV.LIZ[speakPermissionModeLJLIIL.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ViewExtensionsKt.LJIIIIZZ(_$_findCachedViewById(R.id.mhh));
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                ViewExtensionsKt.LJIIIIZZ(_$_findCachedViewById(R.id.mhg));
            }
        } else {
            ViewExtensionsKt.LJIIIIZZ(_$_findCachedViewById(R.id.mgj));
        }
        ALambdaS507S0200000_34 aLambdaS507S0200000_34 = new ALambdaS507S0200000_34(this, speakPermissionModeLJLIIL, 108);
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        String str = this.f;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conversationId");
            str = null;
        }
        GroupMemberManager.LJIIL(str, new ALambdaS892S0100000_8(aLambdaS507S0200000_34, (Function1<? super InterfaceC371120Ea3, C387380F0r>) 233));
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.d.LIZ(new ALambdaS210S1100000_34(this, name, 6));
    }

    public final void Y3(SpeakPermissionMode speakPermissionMode) {
        SpeakPermissionMode speakPermissionModeLJLIIL;
        SpeakPermissionMode speakPermissionMode2 = SpeakPermissionMode.OWNER_AND_OTHERS;
        if (speakPermissionMode == speakPermissionMode2) {
            Conversation conversationLIZIZ = ((AbstractC1754990vf4) this.g.getValue()).LIZIZ();
            if (conversationLIZIZ != null) {
                speakPermissionModeLJLIIL = ConversationExtKt.LJLIIL(conversationLIZIZ);
            } else {
                speakPermissionModeLJLIIL = null;
            }
            if (speakPermissionModeLJLIIL == speakPermissionMode2 || !this.j) {
                Z3();
                return;
            }
        }
        ((GroupSpeakPermissionManageViewModel) this.h.getValue()).Yk1(speakPermissionMode);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.e == null) {
            this.e = new LinkedHashMap();
        }
        View viewFindViewById = this.e.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.e.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i;
        String name = GroupSpeakPermissionManageActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        String strLIZLLL = C1749990vX0.LIZLLL(getIntent().getStringExtra("conversation_id"));
        if (strLIZLLL == null) {
            IMLog2.LIZJ(IMModuleTag.SPEAK_PERMISSION, "conversationId is null");
            finish();
            return;
        }
        this.f = strLIZLLL;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d164c);
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            i = R.color.__res_0x7f060004;
        } else {
            i = R.color.__res_0x7f060123;
        }
        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setBackgroundResource(i);
        a4();
        if (ImSafeGroupBigFontSetting.LIZ()) {
            C398280Fcl.LIZ((ImTextTitleBar) _$_findCachedViewById(R.id.vv7));
        }
        View leftView = ((ImTextTitleBar) _$_findCachedViewById(R.id.vv7)).getLeftView();
        if (leftView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(leftView, new ACListenerS40S0100000_2(this, 2712));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.l8z), new ACListenerS40S0100000_2(this, 2713));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.l9a), new ACListenerS40S0100000_2(this, 2714));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.l9b), new ACListenerS40S0100000_2(this, 2715));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.cdm), new ACListenerS40S0100000_2(this, 2716));
        ((AbstractC1754990vf4) this.g.getValue()).LJFF(new InterfaceC1710110uUg() { // from class: X.0uUp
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
            public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i2) {
                IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i2);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateMembers(List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
                IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onUpdateConversation(Conversation conversation, int i2) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                IMModuleTag iMModuleTag = IMModuleTag.SPEAK_PERMISSION;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUpdateConversation reason: ");
                sb.append(i2);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (i2 == 5 || i2 == 21) {
                    this.a.a4();
                }
                if (C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversation)) {
                    this.a.finish();
                } else if (!C1711230uWU.LIZJ(conversation.getMember()) && !C1711230uWU.LIZIZ(conversation.getMember())) {
                    this.a.finish();
                }
            }
        });
        String conversationId = null;
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new GroupSpeakPermissionManageActivity$initData$1(this, null), 3, null);
        GroupSpeakPermissionManageViewModel groupSpeakPermissionManageViewModel = (GroupSpeakPermissionManageViewModel) this.h.getValue();
        String str = this.f;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conversationId");
        } else {
            conversationId = str;
        }
        groupSpeakPermissionManageViewModel.getClass();
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        groupSpeakPermissionManageViewModel.a = conversationId;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), GroupSpeakPermissionManageActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
