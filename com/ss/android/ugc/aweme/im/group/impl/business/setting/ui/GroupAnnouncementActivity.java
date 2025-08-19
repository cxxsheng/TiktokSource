package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import X.C0FY2;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1723450uqC;
import X.C1753440vcZ;
import X.C1754270vdu;
import X.C1847060y3Z;
import X.InterfaceC398260Fcj;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS184S1100000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupAnnouncementActivity extends C0FY2 implements InterfaceC398260Fcj {
    public static final /* synthetic */ int g = 0;
    public boolean e;
    public final /* synthetic */ C1847060y3Z d = new C1847060y3Z(0);
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 213));

    @Override // X.InterfaceC398260Fcj
    public final int getDp(int i) {
        return this.d.getDp(i);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "group_announcement";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // X.C0FY2
    public final IMBaseFragment Y3() {
        return (IMBaseFragment) this.f.getValue();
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
        if (!IMExperienceOpt.LIZ(6)) {
            super.setStatusBarColor();
            return;
        }
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.__res_0x7f060004);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    @Override // X.C0FY2, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupAnnouncementActivity", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupAnnouncementActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupAnnouncementActivity", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupAnnouncementActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0FY2
    public final Bundle Z3() {
        String stringExtra;
        Bundle bundle = new Bundle();
        bundle.putString("conversation_id", getIntent().getStringExtra("conversation_id"));
        bundle.putString("source", getIntent().getStringExtra("source"));
        bundle.putInt("parentId", R.id.gif);
        bundle.putString("enter_from", getIntent().getStringExtra("enter_from"));
        Intent intent = getIntent();
        Serializable serializableExtra = null;
        if (intent != null) {
            stringExtra = intent.getStringExtra("type");
        } else {
            stringExtra = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(stringExtra, "edit_announcement");
        this.e = zAreEqual;
        if (!zAreEqual) {
            Intent intent2 = getIntent();
            if (intent2 != null) {
                serializableExtra = intent2.getSerializableExtra("live_announce_info");
            }
            Intent intent3 = getIntent();
            boolean booleanExtra = false;
            if (intent3 != null) {
                booleanExtra = intent3.getBooleanExtra("is_live_announce", false);
            }
            bundle.putSerializable("live_announce_info", serializableExtra);
            bundle.putBoolean("is_live_announce", booleanExtra);
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getIntent().getStringExtra("conversation_id"));
        if (conversationLJII != null) {
            C1753440vcZ c1753440vcZ = C1753440vcZ.LIZ;
            C1753440vcZ.LIZIZ(conversationLJII);
        }
        return bundle;
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.d.LIZ(new ALambdaS184S1100000_8(this, name, 4));
    }

    @Override // X.C0FY2, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = GroupAnnouncementActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        C1754270vdu.LIZ().LIZ().setupStatusBar(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), GroupAnnouncementActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
