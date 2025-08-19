package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1435805cv;
import X.C1754620veT;
import X.C1839270xr0;
import X.C1847060y3Z;
import X.C1865790yXm;
import X.C398280Fcl;
import X.InterfaceC1710110uUg;
import X.InterfaceC398260Fcj;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS45S0100000_8;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.proto.BlockStatus;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.exp.ImSafeGroupBigFontSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.ttm.player.MediaPlayer;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS189S1100000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupDetailSilentNewActivity extends BaseImSlideActivity implements InterfaceC398260Fcj {
    public static final /* synthetic */ int q = 0;
    public final /* synthetic */ C1847060y3Z d = new C1847060y3Z(0);
    public Map<Integer, View> e = new LinkedHashMap();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 512));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 515));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 509));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));

    /* renamed from: m, reason: collision with root package name */
    public Conversation f10617m;
    public ConversationModelImpl n;
    public final int o;
    public final int p;

    @Override // X.InterfaceC398260Fcj
    public final int getDp(int i) {
        return this.d.getDp(i);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "GroupSilentActivity";
    }

    public final SwitchCompat Y3() {
        return (SwitchCompat) this.k.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ConversationModelImpl conversationModelImpl = this.n;
        if (conversationModelImpl != null) {
            conversationModelImpl.LJIIL();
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

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupDetailSilentNewActivity", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupDetailSilentNewActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupDetailSilentNewActivity", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupDetailSilentNewActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        int i;
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            i = R.color.__res_0x7f060004;
        } else {
            i = R.color.__res_0x7f060123;
        }
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(i);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    public GroupDetailSilentNewActivity() {
        int i;
        int i2;
        if (C1865790yXm.LJIILJJIL()) {
            i = R.color.__res_0x7f0607ec;
        } else {
            i = R.color.__res_0x7f0607eb;
        }
        this.o = i;
        if (C1865790yXm.LJIILJJIL()) {
            i2 = R.color.__res_0x7f0607ea;
        } else {
            i2 = R.color.__res_0x7f0607e9;
        }
        this.p = i2;
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.d.LIZ(new ALambdaS189S1100000_13(this, name, 7));
    }

    public final View _$_findCachedViewById(int i) {
        if (this.e == null) {
            this.e = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.e).get(Integer.valueOf(i));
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
        String conversationId;
        int i2;
        ConversationCoreInfo coreInfo;
        String name = GroupDetailSilentNewActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d164b);
        Intent intent = getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("conversation_id");
            if (stringExtra != null) {
                ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(stringExtra);
                this.n = conversationModelImplLIZ;
                Conversation conversationLIZIZ = conversationModelImplLIZ.LIZIZ();
                this.f10617m = conversationLIZIZ;
                if (conversationLIZIZ == null || this.n == null) {
                    IMLog.i("conversation is null, finish activity");
                    finish();
                }
            } else {
                IMLog.i("cid is null, finish activity");
                finish();
            }
        }
        ConversationModelImpl conversationModelImpl = this.n;
        if (conversationModelImpl != null) {
            conversationModelImpl.LJFF((InterfaceC1710110uUg) this.l.getValue());
        }
        View leftView = ((ImTextTitleBar) this.g.getValue()).getLeftView();
        if (leftView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(leftView, new ACListenerS40S0100000_2(this, 2630));
        }
        View view = (View) this.i.getValue();
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        boolean z = false;
        if (GroupConfigsManager.LJJJJZ(this.f10617m)) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        Y3().setTrackTintList(AppCompatResources.getColorStateList(this, this.o));
        Y3().setThumbTintList(AppCompatResources.getColorStateList(this, this.p));
        C1435805cv.LIZLLL((View) this.i.getValue(), ((DmtTextView) this.j.getValue()).getText().toString(), Y3().isChecked());
        SwitchCompat switchCompatY3 = Y3();
        Conversation conversation = this.f10617m;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && coreInfo.getSilent() == BlockStatus.BLOCK.getValue()) {
            z = true;
        }
        switchCompatY3.setChecked(z);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.i.getValue(), new ACListenerS45S0100000_8(this, 46));
        C1839270xr0 c1839270xr0 = C1839270xr0.LIZIZ;
        Conversation conversation2 = this.f10617m;
        if (conversation2 == null || (conversationId = conversation2.getConversationId()) == null) {
            conversationId = "";
        }
        Fragment fragmentLJIJ = c1839270xr0.LJIJ(((View) this.f.getValue()).getId(), conversationId, true ^ GroupConfigsManager.LJJJJZ(this.f10617m));
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.itw, fragmentLJIJ);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            i2 = R.color.__res_0x7f060004;
        } else {
            i2 = R.color.__res_0x7f060123;
        }
        ((View) this.h.getValue()).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i2));
        if (ImSafeGroupBigFontSetting.LIZ()) {
            C398280Fcl.LIZ((ImTextTitleBar) this.g.getValue());
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), GroupDetailSilentNewActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
