package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import X.C0FY2;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1723450uqC;
import X.C1754270vdu;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;

/* loaded from: classes54.dex */
public final class GroupInfoEditActivity extends C0FY2 {
    public static final /* synthetic */ int e = 0;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 214));

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "group_info_edit";
    }

    @Override // X.C0FY2
    public final IMBaseFragment Y3() {
        return (IMBaseFragment) this.d.getValue();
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

    @Override // X.C0FY2, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupInfoEditActivity", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupInfoEditActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupInfoEditActivity", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupInfoEditActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0FY2
    public final Bundle Z3() {
        String stringExtra;
        String notice;
        ConversationCoreInfo coreInfo;
        Bundle bundle = new Bundle();
        if (IMExtensionsKt.isNonNullOrEmpty(getIntent().getStringExtra("conversation_id"))) {
            stringExtra = getIntent().getStringExtra("conversation_id");
        } else {
            stringExtra = getIntent().getStringExtra("conversation_id");
        }
        if (getIntent().hasExtra("editInfo")) {
            notice = getIntent().getStringExtra("editInfo");
        } else {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(stringExtra);
            if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null) {
                notice = coreInfo.getNotice();
            } else {
                notice = null;
            }
        }
        bundle.putString("editInfo", notice);
        bundle.putString("conversation_id", stringExtra);
        bundle.putString("source", getIntent().getStringExtra("source"));
        bundle.putString("enter_from", getIntent().getStringExtra("enter_from"));
        bundle.putInt("type", getIntent().getIntExtra("type", 1));
        return bundle;
    }

    @Override // X.C0FY2, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = GroupInfoEditActivity.class.getName();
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
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), GroupInfoEditActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
