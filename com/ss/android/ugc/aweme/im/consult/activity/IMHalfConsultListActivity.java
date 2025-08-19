package com.ss.android.ugc.aweme.im.consult.activity;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1749930vWu;
import X.C1858470yLy;
import X.C1858710yMM;
import X.C20433614qh;
import X.InterfaceC10946049t;
import Y.ACListenerS40S0100000_2;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.live.LiveUserBox;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.consult.activity.IMHalfConsultListActivity;
import com.ss.android.ugc.aweme.im.consult.event.IMConsultHalfChatCloseEvent;
import com.ss.android.ugc.aweme.im.consult.event.IMLiveRoomCloseEvent;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.view.DragDownFrameLayout;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class IMHalfConsultListActivity extends BaseImSlideActivity {
    public View d;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "consult_half_con_list";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        X3();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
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

    public final void X3() {
        View view = this.d;
        if (view != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(300L);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0yLJ
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.finish();
                }
            });
            objectAnimatorOfFloat.start();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.con27.act.IMHalfConsultListActivity", "com_ss_android_ugc_aweme_im_consult_activity_IMHalfConsultListActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.con27.act.IMHalfConsultListActivity", "com_ss_android_ugc_aweme_im_consult_activity_IMHalfConsultListActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(IMLiveRoomCloseEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!isFinishing()) {
            finish();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(IMConsultHalfChatCloseEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!isFinishing()) {
            getSupportFragmentManager().popBackStack();
            X3();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        final HashMap map;
        String name = IMHalfConsultListActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        StatusBarUtils.setTranslucent(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).setBackgroundResource(R.drawable.im_bg_chat_room_transparent);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d164f);
        final int intExtra = getIntent().getIntExtra("key_role", -1);
        final String stringExtra = getIntent().getStringExtra("key_sp_uid");
        Serializable serializableExtra = getIntent().getSerializableExtra("log_map");
        if (serializableExtra instanceof HashMap) {
            map = (HashMap) serializableExtra;
        } else {
            map = null;
        }
        if (!C1858710yMM.LIZIZ(intExtra)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("role is=");
            sb.append(intExtra);
            sb.append(" invalid");
            IMLog.LIZJ(StringBuilderCache.release(sb));
            finish();
            return;
        }
        View viewFindViewById = findViewById(R.id._35e_res_0x7f0ac34f);
        this.d = viewFindViewById;
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 4514));
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewFindViewById, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.start();
        }
        DragDownFrameLayout dragDownFrameLayout = (DragDownFrameLayout) findViewById(R.id.ggv);
        if (dragDownFrameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dragDownFrameLayout, null);
            ViewGroup.LayoutParams layoutParams = dragDownFrameLayout.getLayoutParams();
            int screenHeight = UIUtils.getScreenHeight(dragDownFrameLayout.getContext());
            Context context = dragDownFrameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            layoutParams.height = screenHeight - ((int) C1749930vWu.LIZIZ(context, 75.0f));
            dragDownFrameLayout.setCloseListener(new InterfaceC10946049t() { // from class: X.0yLN
                @Override // X.InterfaceC10946049t
                public final void LIZ() {
                    this.LIZ.X3();
                }
            });
        }
        EventBusWrapper.register(this);
        IRequestListener<LiveUserBox> iRequestListener = new IRequestListener<LiveUserBox>() { // from class: X.0yLQ
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                this.finish();
                IMLog.LIZJ("get staff box error");
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(LiveUserBox liveUserBox) {
                String str;
                Conversation conversation;
                ConversationCoreInfo coreInfo;
                LiveUserBox liveUserBox2 = liveUserBox;
                if (liveUserBox2 != null && (conversation = liveUserBox2.LIZIZ) != null && (coreInfo = conversation.getCoreInfo()) != null) {
                    String str2 = coreInfo.getExt().get("a:s_service_provider_uid");
                    str = coreInfo.getExt().get("a:s_service_provider_sec_uid");
                    if (str2 != null && !Intrinsics.areEqual(str2, stringExtra)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("get staff box but not valid boxSpUid=");
                        sb2.append(str2);
                        sb2.append(", spUid=");
                        sb2.append(stringExtra);
                        IMLog.LIZJ(StringBuilderCache.release(sb2));
                        this.finish();
                        return;
                    }
                } else {
                    str = null;
                }
                IMHalfConsultListActivity iMHalfConsultListActivity = this;
                int i = intExtra;
                HashMap<String, String> map2 = map;
                FragmentTransaction fragmentTransactionBeginTransaction = iMHalfConsultListActivity.getSupportFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.bottom_in, R.anim.bottom_out, 0, R.anim.bottom_out);
                fragmentTransactionBeginTransaction.add(R.id.ggv, C1858010yLE.LIZ(map2, stringExtra, i, str, true));
                fragmentTransactionBeginTransaction.addToBackStack(null);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        };
        C1858470yLy.LIZ().getClass();
        C20433614qh.LJIILLIIL().J1(iRequestListener);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), IMHalfConsultListActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
