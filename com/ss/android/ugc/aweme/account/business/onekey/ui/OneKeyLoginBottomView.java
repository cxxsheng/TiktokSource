package com.ss.android.ugc.aweme.account.business.onekey.ui;

import X.AnonymousClass0418;
import X.C0XNL;
import X.InterfaceC1068803zv;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.ThirdPartyListView;
import com.ss.android.ugc.aweme.account.ui.dialog.DmtLoadingDialog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class OneKeyLoginBottomView extends FrameLayout {
    public Map<Integer, View> a;
    public WeakReference<Activity> b;
    public InterfaceC1068803zv c;
    public final Lazy d;
    public final Lazy e;
    public Function0<Unit> f;
    public AccountPrivacyView g;
    public Fragment h;

    public int LIZIZ() {
        return R.layout.__res_0x7f0d03ca;
    }

    public final Fragment getFragment() {
        return this.h;
    }

    public final Function0<Unit> getOnShowListener() {
        return this.f;
    }

    public final AccountPrivacyView getPrivacyView() {
        return this.g;
    }

    public View getOtherLoginView() {
        return LIZ(R.id.sr3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b = null;
    }

    private final TranslateAnimation getUpAnimation() {
        return (TranslateAnimation) this.e.getValue();
    }

    public final DmtLoadingDialog getLoadingDialog() {
        return (DmtLoadingDialog) this.d.getValue();
    }

    public final List<String> getShowPlatform() {
        List<String> showPlatform;
        ThirdPartyListView thirdPartyListView = (ThirdPartyListView) LIZ(R.id._4sy_res_0x7f0ac7a4);
        if (thirdPartyListView == null || (showPlatform = thirdPartyListView.getShowPlatform()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return showPlatform;
    }

    public final void LIZJ() {
        if (LIZ(R.id._4sy_res_0x7f0ac7a4).getVisibility() == 8) {
            InterfaceC1068803zv interfaceC1068803zv = this.c;
            if (interfaceC1068803zv != null) {
                ((ThirdPartyListView) LIZ(R.id._4sy_res_0x7f0ac7a4)).setThirdPartyVisibleController(interfaceC1068803zv);
            }
            getOtherLoginView().setVisibility(8);
            LIZ(R.id._4sy_res_0x7f0ac7a4).setVisibility(0);
            LIZ(R.id._4sy_res_0x7f0ac7a4).startAnimation(getUpAnimation());
            Function0<Unit> function0 = this.f;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public final void setFragment(Fragment fragment) {
        this.h = fragment;
    }

    public final void setOnShowListener(Function0<Unit> function0) {
        this.f = function0;
    }

    public final void setPrivacyView(AccountPrivacyView accountPrivacyView) {
        this.g = accountPrivacyView;
    }

    public View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.onekey.ui.OneKeyLoginBottomView", "com_ss_android_ugc_aweme_account_business_onekey_ui_OneKeyLoginBottomView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setThirdPartyClickListener(final AnonymousClass0418 clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        if (this.g != null) {
            List<View> platformViews = ((ThirdPartyListView) LIZ(R.id._4sy_res_0x7f0ac7a4)).getPlatformViews();
            if (platformViews != null) {
                Iterator<T> it = platformViews.iterator();
                while (it.hasNext()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) it.next(), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.onekey.ui.OneKeyLoginBottomView$setThirdPartyClickListener$1$1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, OneKeyLoginBottomView$setThirdPartyClickListener$1$1.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(OneKeyLoginBottomView$setThirdPartyClickListener$1$1 oneKeyLoginBottomView$setThirdPartyClickListener$1$1, View view) {
                            String simpleName;
                            AccountPrivacyView privacyView = oneKeyLoginBottomView$setThirdPartyClickListener$1$1.a.getPrivacyView();
                            if (privacyView != null) {
                                AccountPrivacyView.LJI(privacyView, oneKeyLoginBottomView$setThirdPartyClickListener$1$1.a.getFragment(), new ALambdaS526S0200000_1(view, clickListener, 19), 2);
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(oneKeyLoginBottomView$setThirdPartyClickListener$1$1.toString());
                                    sb.append(',');
                                    if (view == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.onekey.ui.OneKeyLoginBottomView$setThirdPartyClickListener$1$1", "com_ss_android_ugc_aweme_account_business_onekey_ui_OneKeyLoginBottomView$setThirdPartyClickListener$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }
                return;
            }
            return;
        }
        ThirdPartyListView thirdPartyListView = (ThirdPartyListView) LIZ(R.id._4sy_res_0x7f0ac7a4);
        if (thirdPartyListView != null) {
            List<? extends View> list = thirdPartyListView.b;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("platformList");
                list = null;
            }
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) it2.next(), new ACListenerS16S0200000_2(clickListener, (Object) null, 282));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneKeyLoginBottomView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.a = new LinkedHashMap();
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 88));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
        LayoutInflater.from(context).inflate(LIZIZ(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getOtherLoginView(), new ACListenerS40S0100000_2(this, 1273));
    }
}
