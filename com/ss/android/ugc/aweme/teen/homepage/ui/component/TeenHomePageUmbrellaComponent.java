package com.ss.android.ugc.aweme.teen.homepage.ui.component;

import X.AbstractC1307960k23;
import X.C053G;
import X.C0KAB;
import X.C1295300jhd;
import X.C1298460jmj;
import X.C1305590jyE;
import X.C1305620jyH;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS123S0200000_28;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.keva.Keva;
import com.bytedance.sysoptimizer.fdleak.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.guide.TeenModeEnterOptService;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVM;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVMKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.TeenHomePageUmbrellaShowEvent;
import com.ss.android.ugc.aweme.teen.homepage.api.event.TeenRequestRefreshFeedEvent;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.MainPageDataViewModel;
import com.ss.android.ugc.aweme.teen.homepage.content_preference.TeenContentPreferenceViewModel;
import com.ss.android.ugc.aweme.teen.homepage.ui.component.TeenHomePageUmbrellaComponent;
import com.ss.android.ugc.aweme.teen.launch.util.TeenLaunchTaskUtils;
import com.ss.android.ugc.aweme.teen.profile.api.ITeenProfileService;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS42S0001000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class TeenHomePageUmbrellaComponent extends TeenBaseFragmentComponent {
    public static boolean h;
    public static final Keva i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("repo_normal_guide", 0);
    public DuxPopover c;
    public AnimatorSet g;
    public final Lazy b = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 819));
    public final Lazy d = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 818));
    public int e = ComplianceServiceProvider.teenModeService().getMinorModeType();
    public final C1305590jyE f = new AbstractC1307960k23() { // from class: X.0jyE
        @Override // X.AbstractC1307960k23
        public final void LIZ(TeenUserSelf oldUserSelf, TeenUserSelf newUserSelf) {
            Intrinsics.checkNotNullParameter(oldUserSelf, "oldUserSelf");
            Intrinsics.checkNotNullParameter(newUserSelf, "newUserSelf");
            if (oldUserSelf.getAge() != newUserSelf.getAge()) {
                this.LIZ.LLIL();
            }
            if (!Intrinsics.areEqual(oldUserSelf, newUserSelf) && this.LIZ.LLILZ()) {
                TeenContentPreferenceViewModel teenContentPreferenceViewModel = (TeenContentPreferenceViewModel) this.LIZ.d.getValue();
                if (teenContentPreferenceViewModel != null) {
                    teenContentPreferenceViewModel.Yk1();
                }
                CrashlyticsWrapper.log(3, "TeenHomePageUmbrellaComponent", "【内容偏好】用户登录时从 Server 拉取内容偏好权重状态");
            }
        }
    };

    public static boolean LLILII() {
        TeenUserSelf curUser = C1305620jyH.LIZIZ.getCurUser();
        if (curUser == null || curUser.getAge() <= 0) {
            return false;
        }
        return true;
    }

    public final TextView LLILL() {
        View view;
        Fragment fragment = getFragment();
        if (fragment != null && (view = fragment.getView()) != null) {
            return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ko__res_0x7f0a48d2);
        }
        return null;
    }

    public final View LLILLIZIL() {
        View view;
        TeenAmeBaseFragment safeViewFragment = getSafeViewFragment();
        if (safeViewFragment != null && (view = safeViewFragment.getView()) != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z7x);
        }
        return null;
    }

    public final ImageView LLILLJJLI() {
        View view;
        Fragment fragment = getFragment();
        if (fragment != null && (view = fragment.getView()) != null) {
            return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kpc);
        }
        return null;
    }

    public final ImageView LLILLL() {
        View view;
        Fragment fragment = getFragment();
        if (fragment != null && (view = fragment.getView()) != null) {
            return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kpd);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent
    public final void LLIIIZ() {
        C1305620jyH.LIZIZ.addTeenAccountChangeListener(this.f);
        if (LLILZ()) {
            TeenLaunchTaskUtils.LIZIZ(new ALambdaS859S0100000_28(this, 820), AFLambdaS326S0000000_28.get$arr$(584));
            CrashlyticsWrapper.log(3, "TeenHomePageUmbrellaComponent", "【内容偏好】冷启或从主端进入青模时从 Server 拉取内容偏好权重状态");
        }
    }

    public final boolean LLILZ() {
        if (TeenModeServiceProxy.INSTANCE.isTerminalTeen()) {
            return true;
        }
        return !SetsKt__SetsKt.setOf((Object[]) new Integer[]{1, 2, 4}).contains(Integer.valueOf(ComplianceServiceProvider.teenModeService().getMinorModeType()));
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onResume() {
        Fragment fragment;
        View view;
        super.onResume();
        if (!h && (fragment = getFragment()) != null && (view = fragment.getView()) != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0k1B
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    final TeenHomePageUmbrellaComponent teenHomePageUmbrellaComponent = this.a;
                    teenHomePageUmbrellaComponent.getClass();
                    if (!TeenHomePageUmbrellaComponent.h) {
                        if (ComplianceServiceProvider.teenModeService().isRestartToTeenMode() && !TeenModeEnterOptService.INSTANCE.isNewUserGuideLaunch()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        TeenHomePageUmbrellaComponent.h = z;
                    }
                    if (!TeenHomePageUmbrellaComponent.h && !TeenModeEnterOptService.INSTANCE.isNewUserGuideLaunch()) {
                        TeenHomePageUmbrellaComponent.h = true;
                        if (!((ITeenProfileService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ITeenProfileService.class))).LIZLLL()) {
                            if (!TeenHomePageUmbrellaComponent.i.getBoolean("umbrella_pop_show", false)) {
                                teenHomePageUmbrellaComponent.LLJJIJIIJIL();
                                return;
                            }
                            if (teenHomePageUmbrellaComponent.LLILZ()) {
                                return;
                            }
                            double d = 31;
                            double d2 = 120;
                            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(UnitUtils.dp2px(d), UnitUtils.dp2px(d2));
                            valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
                            valueAnimatorOfInt.setDuration(250L);
                            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ss.android.ugc.aweme.teen.homepage.ui.component.TeenHomePageUmbrellaComponent$showUmbrellaTeenUmModeRemind$1
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator it) {
                                    int iIntValue;
                                    Integer num;
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    Object animatedValue = it.getAnimatedValue();
                                    if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
                                        iIntValue = num.intValue();
                                    } else {
                                        iIntValue = 0;
                                    }
                                    TextView textViewLLILL = teenHomePageUmbrellaComponent.LLILL();
                                    if (textViewLLILL != null) {
                                        UiExtKt.LIZLLL(textViewLLILL, new ALambdaS42S0001000_28(iIntValue, 8));
                                    }
                                }
                            });
                            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: com.ss.android.ugc.aweme.teen.homepage.ui.component.TeenHomePageUmbrellaComponent$showUmbrellaTeenUmModeRemind$2
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    super.onAnimationEnd(animation);
                                    TextView textViewLLILL = teenHomePageUmbrellaComponent.LLILL();
                                    if (textViewLLILL != null) {
                                        UiExtKt.LIZLLL(textViewLLILL, AFLambdaS386S0000000_28.get$arr$(175));
                                    }
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    super.onAnimationStart(animation);
                                    teenHomePageUmbrellaComponent.LLIIZ(false);
                                    TextView textViewLLILL = teenHomePageUmbrellaComponent.LLILL();
                                    if (textViewLLILL != null) {
                                        textViewLLILL.setText(UiExtKt.LJIILJJIL(R.string.__res_0x7f1188e3));
                                    }
                                    teenHomePageUmbrellaComponent.LLJJIJI(true);
                                }
                            });
                            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(UnitUtils.dp2px(d2), UnitUtils.dp2px(d));
                            valueAnimatorOfInt2.setInterpolator(new LinearInterpolator());
                            valueAnimatorOfInt2.setDuration(250L);
                            valueAnimatorOfInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ss.android.ugc.aweme.teen.homepage.ui.component.TeenHomePageUmbrellaComponent$showUmbrellaTeenUmModeRemind$3
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator it) {
                                    int iIntValue;
                                    Integer num;
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    Object animatedValue = it.getAnimatedValue();
                                    if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
                                        iIntValue = num.intValue();
                                    } else {
                                        iIntValue = 0;
                                    }
                                    TextView textViewLLILL = teenHomePageUmbrellaComponent.LLILL();
                                    if (textViewLLILL != null) {
                                        UiExtKt.LIZLLL(textViewLLILL, new ALambdaS42S0001000_28(iIntValue, 9));
                                    }
                                }
                            });
                            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt2, new AnimatorListenerAdapter() { // from class: com.ss.android.ugc.aweme.teen.homepage.ui.component.TeenHomePageUmbrellaComponent$showUmbrellaTeenUmModeRemind$4
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    super.onAnimationEnd(animation);
                                    TextView textViewLLILL = teenHomePageUmbrellaComponent.LLILL();
                                    if (textViewLLILL != null) {
                                        UiExtKt.LIZLLL(textViewLLILL, AFLambdaS386S0000000_28.get$arr$(176));
                                    }
                                    teenHomePageUmbrellaComponent.LLIIZ(true);
                                    TeenHomePageUmbrellaComponent teenHomePageUmbrellaComponent2 = teenHomePageUmbrellaComponent;
                                    teenHomePageUmbrellaComponent2.g = null;
                                    teenHomePageUmbrellaComponent2.LLIL();
                                }
                            });
                            AnimatorSet animatorSet = teenHomePageUmbrellaComponent.g;
                            if (animatorSet != null) {
                                animatorSet.cancel();
                            }
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            animatorSet2.play(valueAnimatorOfInt2).after(5000L).after(valueAnimatorOfInt);
                            animatorSet2.start();
                            teenHomePageUmbrellaComponent.g = animatorSet2;
                        }
                    }
                }
            }, 1000L);
        }
        int minorModeType = ComplianceServiceProvider.teenModeService().getMinorModeType();
        if (minorModeType != this.e) {
            this.e = minorModeType;
            LLIL();
        }
    }

    public final void LLIL() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view;
        if (this.g != null) {
            return;
        }
        if (LLILZ()) {
            UiExtKt.LJJIFFI(LLILLL(), true);
            UiExtKt.LJJIFFI(LLILLJJLI(), false);
            Fragment fragment = getFragment();
            if (fragment != null && (view = fragment.getView()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kpb);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            UiExtKt.LJJIFFI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, false);
            return;
        }
        UiExtKt.LJJIFFI(LLILLL(), false);
        TextView textViewLLILL = LLILL();
        if (textViewLLILL != null) {
            textViewLLILL.setText(C1305620jyH.LIZIZ.getAgeFormat(Integer.valueOf(R.string.__res_0x7f1188e1), Integer.valueOf(R.string.__res_0x7f1188da)));
        }
        LLJJIJI(LLILII());
    }

    public final void LLJJIJIIJIL() {
        ViewGroup.LayoutParams layoutParams;
        int i2;
        int i3;
        MutableLiveData<Boolean> mutableLiveData;
        LinearLayout.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ImageView imageViewLLILLJJLI;
        int i4;
        int i5;
        int iDp2px;
        int i6;
        int iDp2px2;
        View view;
        FragmentActivity fragmentActivityLLIIIL = LLIIIL();
        if (fragmentActivityLLIIIL == null) {
            return;
        }
        int minorModeType = ComplianceServiceProvider.teenModeService().getMinorModeType();
        TeenModeServiceProxy teenModeServiceProxy = TeenModeServiceProxy.INSTANCE;
        if (!teenModeServiceProxy.isTerminalTeen() && C1305620jyH.LIZIZ.hasLogin() && SetsKt__SetsKt.setOf((Object[]) new Integer[]{1, 2, 4}).contains(Integer.valueOf(minorModeType))) {
            DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivityLLIIIL);
            builder.setBubbleText(UiExtKt.LJIILJJIL(R.string.__res_0x7f1188e8));
            builder.setAutoDismissDelayMillis(5000L);
            builder.getClass();
            builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(UiExtKt.LJI(), R.color.__res_0x7f061b32));
            this.c = builder.build();
        } else {
            final float f = DuxPopoverLayout.D;
            DuxPopoverLayout.D = UIUtils.dip2Px(fragmentActivityLLIIIL, 12.0f);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(fragmentActivityLLIIIL), R.layout.__res_0x7f0d367b, null, false);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.z9q);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.z9g);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.z9m);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.z9o);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.z9k);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.z9i);
            textView.setText(C1305620jyH.LIZIZ.getAgeFormat(Integer.valueOf(R.string.__res_0x7f1188e1), Integer.valueOf(R.string.__res_0x7f1188da)));
            if (LLILZ()) {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.z9h);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null && (layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.getLayoutParams()) != null) {
                    layoutParams3.height = UnitUtils.dp2px(248);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.z9p);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setVisibility(8);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.z9g);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
                    layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if ((layoutParams instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams) != null) {
                    layoutParams2.topMargin = UnitUtils.dp2px(20);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.z9m);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9.setVisibility(0);
                }
                DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.z9s);
                TeenContentPreferenceViewModel teenContentPreferenceViewModel = (TeenContentPreferenceViewModel) this.d.getValue();
                if (teenContentPreferenceViewModel != null && (mutableLiveData = teenContentPreferenceViewModel.a) != null) {
                    mutableLiveData.observe(fragmentActivityLLIIIL, new C053G(new ALambdaS886S0100000_2(dmtTextView, 384)));
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.z9o);
                if (teenModeServiceProxy.isTerminalTeen()) {
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10.setVisibility(8);
                    }
                    i3 = R.id.z9k;
                    i2 = 0;
                } else {
                    i2 = 0;
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10.setVisibility(0);
                    }
                    i3 = R.id.z9k;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, i3);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11.setVisibility(i2);
                }
            }
            if (teenModeServiceProxy.isTerminalTeen()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.z9r).setVisibility(8);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(fragmentActivityLLIIIL, this, BuildConfig.VERSION_CODE));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 4155));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS16S0200000_2(fragmentActivityLLIIIL, this, 1116));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS16S0200000_2(fragmentActivityLLIIIL, this, 1117));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ACListenerS16S0200000_2(fragmentActivityLLIIIL, this, 1118));
            DuxPopover.Builder builder2 = new DuxPopover.Builder(fragmentActivityLLIIIL);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            builder2.setView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            builder2.setUseDefaultView(false);
            builder2.setAutoDismissDelayMillis(5000L);
            builder2.getClass();
            builder2.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.0hnv
                @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                public final void bubbleDismiss() {
                    int i7 = DuxPopoverLayout.C;
                    DuxPopoverLayout.D = f;
                }
            });
            builder2.setBgColor(UiExtKt.LJII(R.color.__res_0x7f061b2d));
            DuxPopover duxPopoverBuild = builder2.build();
            this.c = duxPopoverBuild;
            if (duxPopoverBuild != null) {
                duxPopoverBuild.setFocusable(true);
            }
            C1298460jmj c1298460jmj = C1298460jmj.LIZ;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("is_teen_mode", ProfileManager.VERSION);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            c1298460jmj.onEvent("teen_umbrella_click", mapBuilder);
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        if (LLILZ()) {
            imageViewLLILLJJLI = LLILLL();
            intRef.element = DuxPopoverLayout.C + UnitUtils.dp2px(4);
            iDp2px = UnitUtils.dp2px(8);
            iDp2px2 = UnitUtils.dp2px(25);
        } else {
            if (LLILII()) {
                Fragment fragment = getFragment();
                if (fragment != null && (view = fragment.getView()) != null) {
                    imageViewLLILLJJLI = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kpa);
                } else {
                    imageViewLLILLJJLI = null;
                }
            } else {
                imageViewLLILLJJLI = LLILLJJLI();
            }
            int i7 = DuxPopoverLayout.C;
            if (LLILII()) {
                i4 = 20;
            } else {
                i4 = 5;
            }
            intRef.element = i7 + UnitUtils.dp2px(i4);
            if (LLILII()) {
                i5 = 9;
            } else {
                i5 = 4;
            }
            iDp2px = UnitUtils.dp2px(i5);
            if (LLILII()) {
                i6 = 32;
            } else {
                i6 = 22;
            }
            iDp2px2 = UnitUtils.dp2px(i6);
        }
        final float f2 = iDp2px2;
        if (imageViewLLILLJJLI != null && imageViewLLILLJJLI.getWidth() == 0) {
            final ImageView imageView = imageViewLLILLJJLI;
            final int i8 = iDp2px;
            TimonTransmit.android_view_View_post(imageViewLLILLJJLI, new Runnable() { // from class: X.0jyF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Ref.IntRef intRef2 = intRef;
                    intRef2.element = this.LLILZIL(intRef2.element, imageView);
                    DuxPopover duxPopover = this.c;
                    if (duxPopover != null) {
                        duxPopover.show(imageView, 80, false, f2, -intRef.element, i8);
                    }
                }
            });
        } else {
            int iLLILZIL = LLILZIL(intRef.element, imageViewLLILLJJLI);
            DuxPopover duxPopover = this.c;
            if (duxPopover != null) {
                duxPopover.show(imageViewLLILLJJLI, 80, false, f2, -iLLILZIL, iDp2px);
            }
        }
        i.storeBoolean("umbrella_pop_show", true);
        TeenModeEnterOptService.INSTANCE.setUmbrellaNeedShown(false);
        MainPageDataViewModel.Companion.get(fragmentActivityLLIIIL).showToRecommendGuide(false);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSubscribeEvent(TeenHomePageUmbrellaShowEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        DuxPopover duxPopover = this.c;
        if (duxPopover != null && duxPopover.isShowing()) {
            return;
        }
        LLJJIJIIJIL();
        h = true;
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent
    public final void LLIILII(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        LLIL();
        View viewLLILLIZIL = LLILLIZIL();
        if (viewLLILLIZIL != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLLILLIZIL, new ACListenerS40S0100000_2(this, 4156));
        }
        UiExtKt.LJ(LLILLIZIL(), AFLambdaS386S0000000_28.get$arr$(174));
    }

    public final void LLIIZ(boolean z) {
        Fragment fragment;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (!TeenFeedStatusVMKt.isInCleanMode((TeenFeedStatusVM) this.b.getValue()) && (fragment = getFragment()) != null && (view = fragment.getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z3q)) != null) {
            UiExtKt.LJJIFFI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, z);
        }
    }

    public final void LLJJIJI(boolean z) {
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (TeenFeedStatusVMKt.isInCleanMode((TeenFeedStatusVM) this.b.getValue())) {
            return;
        }
        Fragment fragment = getFragment();
        if (fragment != null && (view = fragment.getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kpb)) != null) {
            UiExtKt.LJJIFFI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, z);
        }
        ImageView imageViewLLILLJJLI = LLILLJJLI();
        if (imageViewLLILLJJLI != null) {
            UiExtKt.LJJIFFI(imageViewLLILLJJLI, !z);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void observeUpdateContentPreferWeightStateEvent(C0KAB event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Boolean bool = event.LIZ;
        DuxToast.showText(UiExtKt.LJI(), UiExtKt.LJIILJJIL(R.string.__res_0x7f118a68));
        EventBusWrapper.post(new TeenRequestRefreshFeedEvent());
        TeenContentPreferenceViewModel teenContentPreferenceViewModel = (TeenContentPreferenceViewModel) this.d.getValue();
        if (teenContentPreferenceViewModel != null) {
            teenContentPreferenceViewModel.a.setValue(bool);
        }
        TeenContentPreferenceViewModel teenContentPreferenceViewModel2 = (TeenContentPreferenceViewModel) this.d.getValue();
        if (teenContentPreferenceViewModel2 != null) {
            Task.callInBackground(new ACallableS123S0200000_28(teenContentPreferenceViewModel2, bool, 23));
        }
    }

    public final int LLILZIL(int i2, View view) {
        int i3;
        if (C1295300jhd.LIZ() && view != null) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            int[] iArr2 = {0, 0};
            View viewLLILLIZIL = LLILLIZIL();
            if (viewLLILLIZIL != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLLILLIZIL, iArr2);
            }
            int i4 = iArr2[0];
            if (i4 > 100 && (i2 = i2 + i4) > (i3 = iArr[0])) {
                return i3;
            }
        }
        return i2;
    }
}
