package com.ss.android.ugc.aweme.im.format.profile;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1754940vez;
import X.C1755170vfM;
import X.InterfaceC398910Fdm;
import android.os.Bundle;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.im.business.chatprofilepage.SingleChatProfileActivity2;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class FormatChatProfileActivity extends SingleChatProfileActivity2 {
    public static final /* synthetic */ int o = 0;
    public FormatRoom l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10596m;
    public Bundle n = new Bundle();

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

    @Override // com.ss.android.ugc.aweme.im.business.chatprofilepage.SingleChatProfileActivity2, com.ss.android.ugc.aweme.im.sdk.chatprofile.BaseChatProfileActivity, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.for.pr.FormatChatProfileActivity", "com_ss_android_ugc_aweme_im_format_profile_FormatChatProfileActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.for.pr.FormatChatProfileActivity", "com_ss_android_ugc_aweme_im_format_profile_FormatChatProfileActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chatprofilepage.SingleChatProfileActivity2
    public final InterfaceC398910Fdm<C1755170vfM> a4() {
        FormatRoom formatRoom;
        Serializable serializableExtra = getIntent().getSerializableExtra("format_room");
        if (serializableExtra instanceof FormatRoom) {
            formatRoom = (FormatRoom) serializableExtra;
        } else {
            formatRoom = null;
        }
        this.l = formatRoom;
        this.f10596m = getIntent().getBooleanExtra("isAnchor", false);
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(getIntent(), "log_extra");
        if (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra == null) {
            bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = new Bundle();
        }
        this.n = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra;
        getIntent().getIntExtra("follow_status", 0);
        return new C1754940vez(this.l, this.f10596m, this.n);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), FormatChatProfileActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
