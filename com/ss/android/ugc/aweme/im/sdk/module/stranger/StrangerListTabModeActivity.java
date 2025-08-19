package com.ss.android.ugc.aweme.im.sdk.module.stranger;

import X.C1233080i5H;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1748690vUu;
import X.C1754270vdu;
import X.C3205016a;
import X.C515030K1q;
import X.InterfaceC205068155z;
import X.InterfaceC20634415hz;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.module.stranger.ChatSettingManager;
import com.ss.android.ugc.aweme.im.service.experiment.StrangerBoxRequireDataSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatPermission;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import java.util.List;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class StrangerListTabModeActivity extends BaseImSlideActivity implements InterfaceC205068155z {
    public static final /* synthetic */ int h = 0;
    public C1233080i5H d;
    public ChatSettingManager e;
    public boolean f;
    public final StrangerListTabModeFragment g;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "stranger_list";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        this.f = true;
    }

    public StrangerListTabModeActivity() {
        StrangerListTabModeFragment strangerListTabModeFragment = new StrangerListTabModeFragment();
        if (C1748690vUu.LIZIZ(C3205016a.LIZ)) {
            strangerListTabModeFragment.h = this;
        }
        this.g = strangerListTabModeFragment;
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

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        int i;
        Resources resources = super.getResources();
        Intrinsics.checkNotNull(resources);
        if (this.f) {
            if (TiktokSkinHelper.isNightMode()) {
                i = -419430401;
            } else {
                i = -15329245;
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.TextPrimary) != i) {
                this.f = false;
                TiktokSkinHelper.supportResourceNightMode(resources, true);
            }
        }
        return resources;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.mod.str3.StrangerListTabModeActivity", "com_ss_android_ugc_aweme_im_sdk_module_stranger_StrangerListTabModeActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.mod.str3.StrangerListTabModeActivity", "com_ss_android_ugc_aweme_im_sdk_module_stranger_StrangerListTabModeActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        String name = StrangerListTabModeActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (C1754270vdu.LJI().LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 3);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
        }
        C1754270vdu.LIZ().LJI();
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d166a);
        C1754270vdu.LIZ().LIZ().setupStatusBar(this);
        C1233080i5H c1233080i5H = (C1233080i5H) new ViewModelProvider(this).get(C1233080i5H.class);
        this.d = c1233080i5H;
        if (c1233080i5H != null && (mutableLiveData2 = c1233080i5H.a) != null) {
            mutableLiveData2.observe(this, new C515030K1q(new ALambdaS920S0100000_36(this, 332)));
        }
        C1233080i5H c1233080i5H2 = this.d;
        if (c1233080i5H2 != null && (mutableLiveData = c1233080i5H2.b) != null) {
            mutableLiveData.observe(this, new C515030K1q(new ALambdaS896S0100000_12(this, 461)));
        }
        final ChatSettingManager chatSettingManager = new ChatSettingManager(this, this.d);
        if (((Boolean) StrangerBoxRequireDataSetting.LIZ.getValue()).booleanValue()) {
            PlatformAbility.LIZIZ.getSettings().LJIIL("stranger_box_opt", new InterfaceC20634415hz() { // from class: X.0yIP
                @Override // X.InterfaceC20634415hz
                public final void onFailed(Exception e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    chatSettingManager.LJFF();
                }

                @Override // X.InterfaceC20634415hz
                public final void onSuccess(PushSettings settings) {
                    Intrinsics.checkNotNullParameter(settings, "settings");
                    ChatSettingManager chatSettingManager2 = chatSettingManager;
                    ChatPermission chatPermissionLJIIIIZZ = C1754050vdY.LJ().LJIIIIZZ();
                    Intrinsics.checkNotNullExpressionValue(chatPermissionLJIIIIZZ, "getChatPermission(...)");
                    chatSettingManager2.LJ = chatPermissionLJIIIIZZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get setting ");
                    sb.append(chatSettingManager.LJ);
                    IMLog.LIZIZ("yyyyyyyy", StringBuilderCache.release(sb));
                    chatSettingManager.LJIIJJI();
                    chatSettingManager.LIZJ();
                    chatSettingManager.LJFF();
                }
            });
        }
        this.e = chatSettingManager;
        Intent intent = getIntent();
        Bundle extras = null;
        if (intent != null && intent.getExtras() != null) {
            StrangerListTabModeFragment strangerListTabModeFragment = this.g;
            Intent intent2 = getIntent();
            if (intent2 != null) {
                extras = intent2.getExtras();
            }
            strangerListTabModeFragment.setArguments(extras);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.container, this.g);
        fragmentTransactionBeginTransaction.show(this.g);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // X.InterfaceC205068155z
    public final void E3(String str, String str2) {
        ChatSettingManager chatSettingManager = this.e;
        if (chatSettingManager != null) {
            chatSettingManager.LJIIIZ(str, str2);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), StrangerListTabModeActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
