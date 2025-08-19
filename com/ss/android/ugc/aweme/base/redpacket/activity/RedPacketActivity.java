package com.ss.android.ugc.aweme.base.redpacket.activity;

import X.AbstractC21379418er;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C18RL;
import X.C1919100zvl;
import X.C21379518es;
import X.C21380118ey;
import X.C961303ia;
import Y.ACListenerS32S1100000_13;
import Y.ACListenerS7S0101000_2;
import Y.AObjectS181S0100000_44;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.interpolator.SpringInterpolator;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.bullet.core.device.UIUtils;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.redpacket.panel.RedPacketDetailPanel;
import com.ss.android.ugc.aweme.base.redpacket.panel.RedPacketDialogPanel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class RedPacketActivity extends AmeSSActivity implements C18RL {
    public static Integer h;
    public static C21380118ey i;
    public static C21379518es j;
    public static Integer k;
    public static String l;

    /* renamed from: m, reason: collision with root package name */
    public static Function1<? super Pair<Integer, String>, Unit> f8665m;
    public Map<Integer, View> a = new LinkedHashMap();
    public AbstractC21379418er b;
    public RedPacketDialogPanel c;
    public RedPacketDetailPanel d;
    public String e;
    public LottieAnimationView f;
    public DuxImageView g;

    @Override // X.C18RL
    public final void closePanel() {
        finish();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparentSystemUI(this);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class PanelType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PanelType[] $VALUES;
        public static final PanelType RED_PACKET_DETAIL;
        public static final PanelType RED_PACKET_DIALOG;

        public static EnumEntries<PanelType> getEntries() {
            return $ENTRIES;
        }

        public static PanelType[] values() {
            return (PanelType[]) $VALUES.clone();
        }

        static {
            PanelType panelType = new PanelType("RED_PACKET_DIALOG", 0);
            RED_PACKET_DIALOG = panelType;
            PanelType panelType2 = new PanelType("RED_PACKET_DETAIL", 1);
            RED_PACKET_DETAIL = panelType2;
            PanelType[] panelTypeArr = {panelType, panelType2};
            $VALUES = panelTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(panelTypeArr);
        }

        public static PanelType valueOf(String str) {
            return (PanelType) Enum.valueOf(PanelType.class, str);
        }

        public PanelType(String str, int i) {
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        PanelType panelTypeLIZ;
        super.finish();
        AbstractC21379418er abstractC21379418er = this.b;
        if (abstractC21379418er != null) {
            panelTypeLIZ = abstractC21379418er.LIZ();
        } else {
            panelTypeLIZ = null;
        }
        if (panelTypeLIZ == PanelType.RED_PACKET_DETAIL) {
            overridePendingTransition(0, R.anim.__res_0x7f010186);
        } else {
            overridePendingTransition(0, 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        PanelType panelTypeLIZ;
        Function1<? super Pair<Integer, String>, Unit> function1;
        Integer num = k;
        if (num != null && num.intValue() == 3) {
            AbstractC21379418er abstractC21379418er = this.b;
            if (abstractC21379418er != null) {
                panelTypeLIZ = abstractC21379418er.LIZ();
            } else {
                panelTypeLIZ = null;
            }
            if (panelTypeLIZ == PanelType.RED_PACKET_DIALOG && (function1 = f8665m) != null) {
                function1.invoke(new Pair(2, "press back"));
            }
        }
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.red.act.RedPacketActivity", "com_ss_android_ugc_aweme_base_redpacket_activity_RedPacketActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ba.red.act.RedPacketActivity", "com_ss_android_ugc_aweme_base_redpacket_activity_RedPacketActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        PanelType panelTypeLIZ;
        RedPacketDetailPanel redPacketDetailPanel;
        RedPacketDetailPanel redPacketDetailPanel2;
        String str;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        AbstractC21379418er abstractC21379418er = this.b;
        if (abstractC21379418er != null) {
            panelTypeLIZ = abstractC21379418er.LIZ();
        } else {
            panelTypeLIZ = null;
        }
        if (panelTypeLIZ == PanelType.RED_PACKET_DETAIL && (redPacketDetailPanel = this.d) != null && redPacketDetailPanel.LJJIII && (redPacketDetailPanel2 = this.d) != null && (str = this.e) != null) {
            redPacketDetailPanel2.LJJIII = false;
            ((LiveData) redPacketDetailPanel2.LIZIZ().c.getValue()).observe(redPacketDetailPanel2.LIZ, new AObjectS181S0100000_44(redPacketDetailPanel2, 63));
            ((LiveData) redPacketDetailPanel2.LIZIZ().d.getValue()).observe(redPacketDetailPanel2.LIZ, new AObjectS181S0100000_44(redPacketDetailPanel2, 64));
            redPacketDetailPanel2.LIZIZ().Zk1(str);
        }
    }

    public final View _$_findCachedViewById(int i2) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i2));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i2);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i2), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Throwable {
        boolean z;
        String name = RedPacketActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1479);
        this.f = (LottieAnimationView) findViewById(R.id.n_6_res_0x7f0a5f4d);
        this.g = (DuxImageView) findViewById(R.id.nfl);
        LottieAnimationView lottieAnimationView = this.f;
        if (lottieAnimationView != null) {
            lottieAnimationView.disableAsyncDraw();
        }
        LottieAnimationView lottieAnimationView2 = this.f;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.disableRecycleBitmap();
        }
        if (getIntent().getIntExtra("enter_from", -1) == 4) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            overridePendingTransition(R.anim.__res_0x7f010185, 0);
            final String token = getIntent().getStringExtra("token");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("go to detail page by apply tips, token = ");
            sb.append(token);
            ALog.i("RedPacketActivity", StringBuilderCache.release(sb));
            if (token != null && token.length() != 0) {
                this.e = token;
                final RedPacketDetailPanel redPacketDetailPanel = new RedPacketDetailPanel(this, (ViewGroup) _$_findCachedViewById(R.id.i5r), this);
                this.d = redPacketDetailPanel;
                this.b = redPacketDetailPanel;
                Intrinsics.checkNotNullParameter(token, "token");
                ALog.i("RedPacketDetailPanel", "initPanelByApplyTips is called");
                if (redPacketDetailPanel.LIZIZ().e) {
                    ALog.i("RedPacketDetailPanel", "detail is requesting, return");
                    return;
                }
                redPacketDetailPanel.LIZLLL();
                final PopupToast popupToastShowDoubleBallLoadingToast = DuxToast.showDoubleBallLoadingToast(redPacketDetailPanel.LIZ, "");
                popupToastShowDoubleBallLoadingToast.LIZ();
                ((LiveData) redPacketDetailPanel.LIZIZ().a.getValue()).observe(redPacketDetailPanel.LIZ, new Observer() { // from class: X.18RD
                    public final /* synthetic */ int c = 4;

                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        C21379518es c21379518es = (C21379518es) obj;
                        PopupToast popupToast = popupToastShowDoubleBallLoadingToast;
                        if (popupToast != null) {
                            popupToast.hidePopupToast();
                        }
                        redPacketDetailPanel.LJI(c21379518es, this.c);
                        redPacketDetailPanel.LIZJ(c21379518es, this.c, null);
                        ALog.i("RedPacketDetailPanel", "detail resp success");
                    }
                });
                ((LiveData) redPacketDetailPanel.LIZIZ().b.getValue()).observe(redPacketDetailPanel.LIZ, new Observer() { // from class: X.18eq
                    public final /* synthetic */ int d = 4;

                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        String string = (String) obj;
                        PopupToast popupToast = popupToastShowDoubleBallLoadingToast;
                        if (popupToast != null) {
                            popupToast.hidePopupToast();
                        }
                        FragmentActivity fragmentActivity = redPacketDetailPanel.LIZ;
                        if (string == null) {
                            string = fragmentActivity.getString(R.string.__res_0x7f1136d1);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        }
                        DuxToast.showText(fragmentActivity, string);
                        RedPacketDetailPanel redPacketDetailPanel2 = redPacketDetailPanel;
                        String str = token;
                        int i2 = this.d;
                        redPacketDetailPanel2.getClass();
                        ALog.i("RedPacketDetailPanel", "initRetryPageListener is called");
                        DuxImageView duxImageView = redPacketDetailPanel2.LJFF;
                        if (duxImageView != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS7S0101000_2(i2, redPacketDetailPanel2, 12));
                        }
                        DuxTextView duxTextView = redPacketDetailPanel2.LJJIFFI;
                        if (duxTextView != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS32S1100000_13(redPacketDetailPanel2, str, 0));
                        }
                        DuxImageView duxImageView2 = redPacketDetailPanel.LJI;
                        if (duxImageView2 != null) {
                            duxImageView2.setVisibility(8);
                        }
                        LinearLayout linearLayout = redPacketDetailPanel.LJII;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(8);
                        }
                        LinearLayout linearLayout2 = redPacketDetailPanel.LJIJI;
                        if (linearLayout2 != null) {
                            linearLayout2.setVisibility(8);
                        }
                        ConstraintLayout constraintLayout = redPacketDetailPanel.LJIJJ;
                        if (constraintLayout != null) {
                            constraintLayout.setVisibility(8);
                        }
                        LinearLayout linearLayout3 = redPacketDetailPanel.LJJI;
                        if (linearLayout3 != null) {
                            linearLayout3.setVisibility(0);
                        }
                    }
                });
                redPacketDetailPanel.LIZIZ().Yk1(token);
                return;
            }
            finish();
            return;
        }
        this.e = l;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("panelType = ");
        sb2.append(h);
        ALog.i("RedPacketActivity", StringBuilderCache.release(sb2));
        Integer num = h;
        if (num != null) {
            if (num.intValue() == 1) {
                overridePendingTransition(0, 0);
                RedPacketDialogPanel redPacketDialogPanel = new RedPacketDialogPanel(this, (ViewGroup) _$_findCachedViewById(R.id.i5s), this);
                this.c = redPacketDialogPanel;
                this.b = redPacketDialogPanel;
                RedPacketDialogPanel redPacketDialogPanel2 = this.c;
                if (redPacketDialogPanel2 == null) {
                    return;
                }
                redPacketDialogPanel2.LIZIZ(i, k, l, this.f, this.g, AFLambdaS365S0000000_12.get$arr$(158));
                return;
            }
            if (num.intValue() == 2) {
                overridePendingTransition(R.anim.__res_0x7f010185, 0);
                RedPacketDetailPanel redPacketDetailPanel2 = new RedPacketDetailPanel(this, (ViewGroup) _$_findCachedViewById(R.id.i5r), this);
                this.d = redPacketDetailPanel2;
                this.b = redPacketDetailPanel2;
                C21379518es c21379518es = j;
                ALog.i("RedPacketDetailPanel", "initPanelByOpenImCard is called");
                if (c21379518es == null) {
                    ALog.i("RedPacketDetailPanel", "data is null, return");
                    redPacketDetailPanel2.LIZJ.closePanel();
                    return;
                } else {
                    redPacketDetailPanel2.LIZLLL();
                    redPacketDetailPanel2.LJI(c21379518es, 2);
                    redPacketDetailPanel2.LIZJ(c21379518es, 2, null);
                    return;
                }
            }
        }
        Function1<? super Pair<Integer, String>, Unit> function1 = f8665m;
        if (function1 != null) {
            function1.invoke(new Pair(7, "panelType error"));
        }
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i2);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), RedPacketActivity.class.getName(), null);
        }
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // X.C18RL
    public final void x1(C21379518es c21379518es, RelativeLayout relativeLayout) throws Throwable {
        Context context;
        RedPacketDialogPanel redPacketDialogPanel = this.c;
        if (redPacketDialogPanel != null) {
            redPacketDialogPanel.LIZIZ.setVisibility(8);
        }
        RedPacketDetailPanel redPacketDetailPanel = new RedPacketDetailPanel(this, (ViewGroup) _$_findCachedViewById(R.id.i5r), this);
        this.d = redPacketDetailPanel;
        this.b = redPacketDetailPanel;
        ALog.i("RedPacketDetailPanel", "initPanelByClickRedPacketDetail is called");
        if (c21379518es == null) {
            ALog.i("RedPacketDetailPanel", "data is null, return");
            return;
        }
        redPacketDetailPanel.LIZLLL();
        ConstraintLayout constraintLayout = redPacketDetailPanel.LJ;
        ALog.i("RedPacketOpenAnimationHelper", "startDialogToDetailAni is called");
        if (relativeLayout != null && constraintLayout != null && (context = constraintLayout.getContext()) != null) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f010186);
            Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f010185);
            relativeLayout.startAnimation(animationLoadAnimation);
            constraintLayout.startAnimation(animationLoadAnimation2);
        }
        redPacketDetailPanel.LJI(c21379518es, 3);
        redPacketDetailPanel.LIZJ(c21379518es, 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C18RL
    public final void LLLZ(C1919100zvl c1919100zvl, final RelativeLayout relativeLayout, final RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, RelativeLayout relativeLayout4, int i2) throws Throwable {
        boolean z;
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2;
        LottieAnimationView lottieAnimationView3;
        DuxImageView duxImageView;
        RedPacketDialogPanel redPacketDialogPanel = this.c;
        if (redPacketDialogPanel != null && (duxImageView = redPacketDialogPanel.LJIJI) != null) {
            duxImageView.setVisibility(8);
        }
        RedPacketDetailPanel redPacketDetailPanel = new RedPacketDetailPanel(this, (ViewGroup) _$_findCachedViewById(R.id.i5r), this);
        this.d = redPacketDetailPanel;
        this.b = redPacketDetailPanel;
        final LottieAnimationView lottieAnimationView4 = this.f;
        final DuxImageView duxImageView2 = this.g;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initPanelByOpenRedPacket is called, enterFrom = ");
        sb.append(i2);
        sb.append(", source = ");
        boolean z2 = true;
        sb.append(1);
        ALog.i("RedPacketDetailPanel", StringBuilderCache.release(sb));
        if (relativeLayout2 != null && relativeLayout != null && relativeLayout3 != null && relativeLayout4 != null && lottieAnimationView4 != null && duxImageView2 != 0 && c1919100zvl != null) {
            redPacketDetailPanel.LIZLLL();
            redPacketDetailPanel.LJI(c1919100zvl.LIZ(), 1);
            redPacketDetailPanel.LIZJ(c1919100zvl.LIZ(), 1, Integer.valueOf(i2));
            if (i2 == 3) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                ObjectAnimator duration = ObjectAnimator.ofFloat(relativeLayout, (Property<RelativeLayout, Float>) View.ALPHA, 1.0f, 0.0f).setDuration(150L);
                Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                duration.setInterpolator(new LinearInterpolator());
                TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.03mG
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        relativeLayout.setVisibility(8);
                    }
                });
                duration.start();
            }
            final DuxImageView duxImageView3 = redPacketDetailPanel.LJI;
            int[] iArr = new int[2];
            if (C961303ia.LIZ) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(lottieAnimationView4, iArr);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(duxImageView2, iArr);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            if (C961303ia.LIZ) {
                lottieAnimationView = lottieAnimationView4;
            } else {
                lottieAnimationView = duxImageView2;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(lottieAnimationView, (Property<LottieAnimationView, Float>) View.TRANSLATION_Y, -((iArr[1] - UnitUtils.dp2px(130.0d)) + StatusBarUtils.getStatusBarHeight(lottieAnimationView4.getContext())));
            if (C961303ia.LIZ) {
                lottieAnimationView2 = lottieAnimationView4;
            } else {
                lottieAnimationView2 = duxImageView2;
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(lottieAnimationView2, (Property<LottieAnimationView, Float>) View.SCALE_X, 1.0f, 0.7f);
            if (C961303ia.LIZ) {
                lottieAnimationView3 = lottieAnimationView4;
            } else {
                lottieAnimationView3 = duxImageView2;
            }
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, ObjectAnimator.ofFloat(lottieAnimationView3, (Property<LottieAnimationView, Float>) View.SCALE_Y, 1.0f, 0.7f));
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03jI
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (C961303ia.LIZ) {
                        lottieAnimationView4.pauseAnimation();
                        lottieAnimationView4.setVisibility(8);
                        duxImageView2.setVisibility(8);
                        DuxImageView duxImageView4 = duxImageView3;
                        if (duxImageView4 != null) {
                            duxImageView4.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    lottieAnimationView4.setVisibility(8);
                    duxImageView2.setVisibility(8);
                    DuxImageView duxImageView5 = duxImageView3;
                    if (duxImageView5 == null) {
                        return;
                    }
                    duxImageView5.setVisibility(0);
                }
            });
            animatorSet.start();
            ConstraintLayout constraintLayout = redPacketDetailPanel.LJ;
            if (constraintLayout != null) {
                int screenHeight = UIUtils.INSTANCE.getScreenHeight(constraintLayout.getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(relativeLayout3, new int[2]);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(relativeLayout3, (Property<RelativeLayout, Float>) View.SCALE_X, 1.0f, 1.2f);
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(relativeLayout3, (Property<RelativeLayout, Float>) View.TRANSLATION_Y, -(relativeLayout3.getHeight() + r10[1]));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(relativeLayout4, new int[2]);
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(relativeLayout4, (Property<RelativeLayout, Float>) View.SCALE_X, 1.0f, 1.2f);
                ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(relativeLayout4, (Property<RelativeLayout, Float>) View.TRANSLATION_Y, (relativeLayout4.getHeight() + screenHeight) - r7[1]);
                ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(constraintLayout, (Property<ConstraintLayout, Float>) View.ALPHA, 0.0f, 1.0f);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.setDuration(500L);
                animatorSet2.setInterpolator(PathInterpolatorCompat.create(0.34f, 0.69f, 0.1f, 1.0f));
                animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6, objectAnimatorOfFloat7);
                TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.03mH
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        relativeLayout2.setVisibility(8);
                    }
                });
                animatorSet2.start();
            }
            final LinearLayout linearLayout = redPacketDetailPanel.LJII;
            if (linearLayout != null) {
                TimonTransmit.android_view_View_postDelayed(linearLayout, new Runnable() { // from class: X.03iF
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ObjectAnimator duration2 = ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(300L);
                        Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
                        duration2.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
                        final LinearLayout linearLayout2 = linearLayout;
                        TimonTransmit.android_animation_Animator_addListener(duration2, new AnimatorListenerAdapter() { // from class: X.03Z4
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                linearLayout2.setVisibility(0);
                            }
                        });
                        duration2.start();
                    }
                }, 700L);
            }
            final LinearLayout linearLayout2 = redPacketDetailPanel.LJIJI;
            if (linearLayout2 != null) {
                TimonTransmit.android_view_View_postDelayed(linearLayout2, new Runnable() { // from class: X.03iE
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) View.ALPHA, 0.0f, 1.0f);
                        ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) View.TRANSLATION_Y, -UnitUtils.dp2px(9.0d));
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        animatorSet3.playTogether(objectAnimatorOfFloat8, objectAnimatorOfFloat9);
                        animatorSet3.setDuration(300L);
                        animatorSet3.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
                        final LinearLayout linearLayout3 = linearLayout2;
                        TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.03Z5
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                linearLayout3.setVisibility(0);
                            }
                        });
                        animatorSet3.start();
                    }
                }, 750L);
            }
            if (RedPacketDetailPanel.LJ()) {
                final DuxTextView duxTextView = redPacketDetailPanel.LJIL;
                if (duxTextView != null) {
                    TimonTransmit.android_view_View_postDelayed(duxTextView, new Runnable() { // from class: X.03iD
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ObjectAnimator duration2 = ObjectAnimator.ofFloat(duxTextView, (Property<DuxTextView, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(350L);
                            Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
                            duration2.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
                            final DuxTextView duxTextView2 = duxTextView;
                            TimonTransmit.android_animation_Animator_addListener(duration2, new AnimatorListenerAdapter() { // from class: X.03eC
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    duxTextView2.setVisibility(0);
                                }
                            });
                            duration2.start();
                        }
                    }, 800L);
                }
                final DuxTextView duxTextView2 = redPacketDetailPanel.LJJ;
                if (duxTextView2 != null) {
                    TimonTransmit.android_view_View_postDelayed(duxTextView2, new Runnable() { // from class: X.03iU
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(duxTextView2, (Property<DuxTextView, Float>) View.SCALE_X, 0.0f, 1.0f);
                            ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(duxTextView2, (Property<DuxTextView, Float>) View.SCALE_Y, 0.0f, 1.0f);
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            animatorSet3.setDuration(350L);
                            animatorSet3.playTogether(objectAnimatorOfFloat8, objectAnimatorOfFloat9);
                            animatorSet3.setInterpolator(new SpringInterpolator(0.666f));
                            final DuxTextView duxTextView3 = duxTextView2;
                            TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.03eB
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    duxTextView3.setVisibility(0);
                                }
                            });
                            animatorSet3.start();
                        }
                    }, 850L);
                    return;
                }
                return;
            }
            final DuxTextView duxTextView3 = redPacketDetailPanel.LJIJJLI;
            if (duxTextView3 == null) {
                return;
            }
            TimonTransmit.android_view_View_postDelayed(duxTextView3, new Runnable() { // from class: X.03iD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ObjectAnimator duration2 = ObjectAnimator.ofFloat(duxTextView3, (Property<DuxTextView, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(350L);
                    Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
                    duration2.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
                    final DuxTextView duxTextView22 = duxTextView3;
                    TimonTransmit.android_animation_Animator_addListener(duration2, new AnimatorListenerAdapter() { // from class: X.03eC
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            duxTextView22.setVisibility(0);
                        }
                    });
                    duration2.start();
                }
            }, 800L);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("data is null ? ");
        if (c1919100zvl != null) {
            z2 = false;
        }
        sb2.append(z2);
        ALog.i("RedPacketDetailPanel", StringBuilderCache.release(sb2));
        redPacketDetailPanel.LIZJ.closePanel();
    }
}
