package com.ss.android.ugc.aweme.sidebar.component.base;

import X.C0WZW;
import X.C0XF7;
import X.C0XP6;
import X.C0XPO;
import X.C0XTH;
import X.C0XTK;
import X.C0XTT;
import X.C19512111Fk;
import X.C849860XFl;
import X.C852090XOa;
import X.C853780XUn;
import X.InterfaceC828980WXd;
import X.InterfaceC854850XYq;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotBusiness;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotManager;
import com.ss.android.ugc.aweme.sidebar.SideBarConst$ModuleUiType;
import com.ss.android.ugc.aweme.sidebar.component.base.ProfileMoreComponent;
import com.ss.android.ugc.aweme.sidebar.viewmodel.ProfileSideBarViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class ProfileMoreComponent extends C852090XOa implements C0XPO {
    public C0XTH A;
    public final Map<ProfileDotBusiness, C0XTT> B;
    public final Lazy q;
    public ProfileSideBarViewModel r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public View f12674t;
    public C0XTK u;
    public AnimatorSet v;
    public String w;
    public String x;
    public boolean y;
    public boolean z;

    @Override // X.C0XPO
    public final View A2() {
        return null;
    }

    @Override // X.C852090XOa
    public final boolean LJJJJZI() {
        return false;
    }

    @Override // X.C0XPO
    public final View x3() {
        return null;
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZ() {
        super.LJJIIZ();
    }

    @Override // X.C0XPO
    public final boolean em() {
        return this.z;
    }

    @Override // X.C0XPO
    public final void ND() {
        LJJLIIIIJ(null);
    }

    @Override // X.C0XPO
    public final void Oz() {
        LJJLIIIJ(null);
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJIIJIL() {
        super.LJJIJIIJIL();
        ProfileDotManager profileDotManager = ProfileDotManager.a;
        C0XTH c0xth = this.A;
        profileDotManager.getClass();
        ProfileDotManager.LLIIIZ("slide_setting_more_func", c0xth);
        this.A = null;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0XTH] */
    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZI() {
        super.LJJIIZI();
        FragmentActivity activity = this.a.LIZ.getActivity();
        if (activity != null) {
            this.r = (ProfileSideBarViewModel) ViewModelProviders.of(activity).get(ProfileSideBarViewModel.class);
        }
        this.A = new InterfaceC854850XYq() { // from class: X.0XTH
            @Override // X.InterfaceC854850XYq
            public final boolean LJ() {
                return this.LIZ.LJJJLIIL();
            }

            @Override // X.InterfaceC854850XYq
            public final void LIZJ(C0XTT result) {
                String str;
                Keva keva;
                Intrinsics.checkNotNullParameter(result, "result");
                int i = C0XTM.LIZ[result.LIZ.ordinal()];
                String str2 = null;
                if (i != 1) {
                    if (i == 2) {
                        ProfileSideBarViewModel profileSideBarViewModel = this.LIZ.r;
                        String str3 = "";
                        if (profileSideBarViewModel != null && (keva = (Keva) profileSideBarViewModel.c.getValue()) != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("morecompo_dot_consumed_");
                            sb.append(result.LIZJ);
                            String string = keva.getString(StringBuilderCache.release(sb), "");
                            if (string != null) {
                                str3 = string;
                            }
                        }
                        C853780XUn c853780XUn = result.LIZIZ;
                        if (c853780XUn != null) {
                            str = c853780XUn.LJI;
                        } else {
                            str = null;
                        }
                        if (!Intrinsics.areEqual(str3, str)) {
                            this.LIZ.B.put(result.LIZJ, result);
                            ProfileMoreComponent profileMoreComponent = this.LIZ;
                            if (profileMoreComponent.z) {
                                profileMoreComponent.LJJJLZIJ(true);
                                return;
                            }
                            return;
                        }
                        C0XP6 c0xp6 = C0XP6.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onDotUpdate business:");
                        sb2.append(result.LIZJ);
                        sb2.append(" showDot, dotId:");
                        C853780XUn c853780XUn2 = result.LIZIZ;
                        if (c853780XUn2 != null) {
                            str2 = c853780XUn2.LJI;
                        }
                        sb2.append(str2);
                        sb2.append(" has consumed. componentId:");
                        sb2.append(result.LIZLLL);
                        c0xp6.LIZJ("ProfileMoreComponent", StringBuilderCache.release(sb2));
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                this.LIZ.B.put(result.LIZJ, null);
                if (this.LIZ.LJJLI()) {
                    return;
                }
                this.LIZ.LJJJLZIJ(false);
            }
        };
        C19512111Fk.LIZIZ.getIProfileDotManager().LJZL("slide_setting_more_func", this.A);
    }

    public final boolean LJJLI() {
        Map<ProfileDotBusiness, C0XTT> map = this.B;
        if (map.isEmpty()) {
            return false;
        }
        Iterator it = ((LinkedHashMap) map).entrySet().iterator();
        while (it.hasNext()) {
            if (((Map.Entry) it.next()).getValue() != null) {
                return true;
            }
        }
        return false;
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        View viewA2;
        View viewX3;
        C0XTK c0xtk;
        String str;
        String str2;
        C0XPO c0xpo;
        C0XPO c0xpo2;
        super.LJJIL();
        ActivityResultCaller activityResultCaller = this.a.LIZ;
        if ((activityResultCaller instanceof C0XPO) && (c0xpo2 = (C0XPO) activityResultCaller) != null) {
            viewA2 = c0xpo2.A2();
        } else {
            viewA2 = null;
        }
        this.s = viewA2;
        ActivityResultCaller activityResultCaller2 = this.a.LIZ;
        if ((activityResultCaller2 instanceof C0XPO) && (c0xpo = (C0XPO) activityResultCaller2) != null) {
            viewX3 = c0xpo.x3();
        } else {
            viewX3 = null;
        }
        this.f12674t = viewX3;
        InterfaceC828980WXd<C0XF7> interfaceC828980WXdLJII = this.p.LJII();
        if (interfaceC828980WXdLJII instanceof C0XTK) {
            c0xtk = (C0XTK) interfaceC828980WXdLJII;
        } else {
            c0xtk = null;
        }
        this.u = c0xtk;
        Object obj = this.a.LJ.get(MiPushMessage.KEY_TITLE);
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (str != null && str.length() > 0) {
            this.w = str;
        }
        Object obj2 = this.a.LJ.get("back_title");
        if ((obj2 instanceof String) && (str2 = (String) obj2) != null && str2.length() > 0) {
            this.x = str2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileMoreComponent(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(612));
        this.v = new AnimatorSet();
        this.w = "更多功能";
        this.x = "返回";
        this.z = true;
        this.B = new LinkedHashMap();
    }

    public final void LJJLIIIIJ(final Function0<Unit> function0) {
        if (this.z) {
            return;
        }
        if (this.f12674t != null && this.s != null) {
            this.v.cancel();
            float fDip2Px = UIUtils.dip2Px(this.a.LIZ.getContext(), 10.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            View view = this.f12674t;
            Intrinsics.checkNotNull(view);
            View view2 = this.f12674t;
            Intrinsics.checkNotNull(view2);
            View view3 = this.s;
            Intrinsics.checkNotNull(view3);
            ObjectAnimator duration = ObjectAnimator.ofFloat(view3, "translationY", -fDip2Px, 0.0f).setDuration(250L);
            duration.setStartDelay(100L);
            View view4 = this.s;
            Intrinsics.checkNotNull(view4);
            ObjectAnimator duration2 = ObjectAnimator.ofFloat(view4, "alpha", 0.0f, 1.0f).setDuration(250L);
            duration2.setStartDelay(100L);
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, "translationY", 0.0f, fDip2Px).setDuration(250L), ObjectAnimator.ofFloat(view2, "alpha", 1.0f, 0.0f).setDuration(250L), duration, duration2);
            this.v = animatorSet;
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0XTI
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
                    this.a.y = true;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view5 = this.a.f12674t;
                    if (view5 != null) {
                        view5.setVisibility(8);
                    }
                    View view6 = this.a.s;
                    if (view6 != null) {
                        view6.setAlpha(1.0f);
                    }
                    this.a.y = false;
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
            });
            this.v.start();
            this.z = true;
            View view5 = this.s;
            if (view5 != null) {
                view5.setVisibility(0);
            }
            C0XTK c0xtk = this.u;
            if (c0xtk != null) {
                c0xtk.t(true);
                c0xtk.updateTitle(this.w);
                if (LJJLI()) {
                    LJJJLZIJ(true);
                    return;
                } else {
                    LJJJLZIJ(false);
                    return;
                }
            }
            return;
        }
        C0XP6.LIZIZ.LIZ("ProfileMoreComponent", "showMainPage, moduleContainer or moreModuleContainer is null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJLIIIJ(final Function0<Unit> function0) {
        Keva keva;
        ProfileDotBusiness profileDotBusiness;
        String str;
        C853780XUn c853780XUn;
        if (!this.z) {
            return;
        }
        if (this.f12674t != null && this.s != null) {
            this.v.cancel();
            float fDip2Px = UIUtils.dip2Px(this.a.LIZ.getContext(), 10.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            View view = this.s;
            Intrinsics.checkNotNull(view);
            View view2 = this.s;
            Intrinsics.checkNotNull(view2);
            View view3 = this.f12674t;
            Intrinsics.checkNotNull(view3);
            ObjectAnimator duration = ObjectAnimator.ofFloat(view3, "translationY", fDip2Px, 0.0f).setDuration(250L);
            duration.setStartDelay(100L);
            View view4 = this.f12674t;
            Intrinsics.checkNotNull(view4);
            ObjectAnimator duration2 = ObjectAnimator.ofFloat(view4, "alpha", 0.0f, 1.0f).setDuration(250L);
            duration2.setStartDelay(100L);
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, "translationY", 0.0f, -fDip2Px).setDuration(250L), ObjectAnimator.ofFloat(view2, "alpha", 1.0f, 0.0f).setDuration(250L), duration, duration2);
            this.v = animatorSet;
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0XTJ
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
                    this.a.y = true;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view5 = this.a.s;
                    if (view5 != null) {
                        view5.setVisibility(8);
                    }
                    View view6 = this.a.f12674t;
                    if (view6 != null) {
                        view6.setAlpha(1.0f);
                    }
                    this.a.y = false;
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
            });
            this.v.start();
            this.z = false;
            View view5 = this.f12674t;
            if (view5 != null) {
                view5.setVisibility(0);
            }
            C0XTK c0xtk = this.u;
            if (c0xtk != null) {
                c0xtk.t(false);
                c0xtk.updateTitle(this.x);
                LJJJLZIJ(false);
                for (Map.Entry entry : ((LinkedHashMap) this.B).entrySet()) {
                    C0XTT c0xtt = (C0XTT) entry.getValue();
                    ProfileSideBarViewModel profileSideBarViewModel = this.r;
                    if (profileSideBarViewModel != null && (keva = (Keva) profileSideBarViewModel.c.getValue()) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("morecompo_dot_consumed_");
                        if (c0xtt != null) {
                            profileDotBusiness = c0xtt.LIZJ;
                        } else {
                            profileDotBusiness = null;
                        }
                        sb.append(profileDotBusiness);
                        String strRelease = StringBuilderCache.release(sb);
                        if (c0xtt != null && (c853780XUn = c0xtt.LIZIZ) != null) {
                            str = c853780XUn.LJI;
                        } else {
                            str = null;
                        }
                        keva.storeString(strRelease, str);
                    }
                    this.B.put(entry.getKey(), null);
                }
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "setting_page");
            eventMapBuilderNewBuilder.appendParam("enter_method", "click");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_navigation_more", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.base.ProfileMoreComponent", "com.ss.android.ugc.aweme.sidebar.component.base.ProfileMoreComponent", "showMorePageInner", "(Lkotlin/jvm/functions/Function0;)V", "0");
            return;
        }
        C0XP6.LIZIZ.LIZ("ProfileMoreComponent", "showMorePage, moduleContainer or moreModuleContainer is null");
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        if (this.y) {
            return;
        }
        if (this.z) {
            LJJLIIIJ(new ALambdaS851S0100000_20(this, 746));
        } else {
            LJJLIIIIJ(new ALambdaS851S0100000_20(this, 747));
        }
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final View LJJIJIIJI(Bundle bundle, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (Intrinsics.areEqual(bundle.getString("module_ui_type", ""), SideBarConst$ModuleUiType.MORE_MODULE.getValue())) {
            C0WZW c0wzw = new C0WZW(this.a);
            this.p.LJIILIIL(c0wzw);
            return c0wzw;
        }
        return super.LJJIJIIJI(bundle, viewGroup);
    }
}
