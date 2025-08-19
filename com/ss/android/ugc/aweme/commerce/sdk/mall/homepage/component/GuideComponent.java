package com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.component;

import X.C0O4K;
import X.C0O9V;
import X.C1147630frS;
import X.C1BS2;
import X.C582920Mmt;
import X.InterfaceC2210001BUt;
import Y.AUListenerS211S0200000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.animate.MallSpCardAnimateSetting;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class GuideComponent extends MallBaseComponent<ViewModel, C582920Mmt> {
    public static final /* synthetic */ Collection d;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 331));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 330));

    static {
        ArrayList arrayList = new ArrayList(3);
        d = arrayList;
        arrayList.add(new C0O4K(101, 0, MallPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, MallPageState.ON_DESTROY, false, "onDestroy"));
        arrayList.add(new C0O4K(103, 0, MallPageState.JUMP_TO_MALL, false, "jumpToMall"));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final Collection<C0O4K<MallPageState>> getComponentMessages() {
        return d;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final String key() {
        return "GuideComponent";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0O9U, java.lang.Object] */
    public static void LJFF(final int i, final Bundle bundle, final FragmentActivity fragmentActivity) {
        final FlippableViewPager viewPager;
        C1BS2 iMFViewPagerAbility = EzHomePage.INSTANCE.getIMFViewPagerAbility();
        if (iMFViewPagerAbility != null && (viewPager = iMFViewPagerAbility.getViewPager()) != null) {
            int width = viewPager.getWidth();
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, width);
            final ?? r6 = new C0O9V() { // from class: X.0O9U
                @Override // X.C0O9V
                public final void onEvent(MotionEvent motionEvent) {
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    ValueAnimator valueAnimator = valueAnimatorOfFloat;
                    try {
                        booleanRef2.element = true;
                        valueAnimator.cancel();
                        Lazy lazy = ECMallLogUtil.LIZ;
                        ECMallLogUtil.LIZLLL(C0NFT.LIZIZ, "GuideComponent fakeDragTopTab viewpager touched, cancel animate.");
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.ho.com3.GuideComponent$fakeDragTopTab$action$1", "oe", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            };
            if (viewPager.u2 == null) {
                viewPager.u2 = new ArrayList();
            }
            if (!((ArrayList) viewPager.u2).contains(r6)) {
                ((ArrayList) viewPager.u2).add(r6);
            }
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS211S0200000_4(viewPager, booleanRef, 9));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1BUf
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    FlippableViewPager flippableViewPager = viewPager;
                    try {
                        if (flippableViewPager.P0) {
                            flippableViewPager.LJIILJJIL();
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.ho.com3.GuideComponent$fakeDragTopTab$2", "onAnimationEnd", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    FlippableViewPager flippableViewPager2 = viewPager;
                    C0O9V c0o9v = r6;
                    List<C0O9V> list = flippableViewPager2.u2;
                    if (list != null) {
                        ((ArrayList) list).remove(c0o9v);
                    }
                    Lazy lazy = ECMallLogUtil.LIZ;
                    ECMallLogUtil.LIZLLL(C0NFT.LIZIZ, "GuideComponent fakeDragTopTab onAnimationEnd");
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    try {
                        Result.m1866constructorimpl(Boolean.valueOf(viewPager.LJ()));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.ho.com3.GuideComponent$fakeDragTopTab$2", "onAnimationStart", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    Lazy lazy = ECMallLogUtil.LIZ;
                    ECMallLogUtil.LIZLLL(C0NFT.LIZIZ, "GuideComponent fakeDragTopTab onAnimationStart");
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    FlippableViewPager flippableViewPager = viewPager;
                    try {
                        if (flippableViewPager.P0) {
                            flippableViewPager.LJIILJJIL();
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.ho.com3.GuideComponent$fakeDragTopTab$2", "onAnimationCancel", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    FlippableViewPager flippableViewPager2 = viewPager;
                    C0O9V c0o9v = r6;
                    FragmentActivity fragmentActivity2 = fragmentActivity;
                    int i2 = i;
                    Bundle bundle2 = bundle;
                    try {
                        List<C0O9V> list = flippableViewPager2.u2;
                        if (list != null) {
                            ((ArrayList) list).remove(c0o9v);
                        }
                        Result.m1866constructorimpl(Boolean.valueOf(C2209211BRs.LIZ(fragmentActivity2).e.LIZIZ(i2, bundle2)));
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com2.sd.ma.ho.com3.GuideComponent$fakeDragTopTab$2", "onAnimationCancel", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                    Lazy lazy = ECMallLogUtil.LIZ;
                    ECMallLogUtil.LIZLLL(C0NFT.LIZIZ, "GuideComponent fakeDragTopTab onAnimationCancel");
                }
            });
            valueAnimatorOfFloat.setDuration(MallSpCardAnimateSetting.LIZ().getEnterTopMallAnimationDuration());
            valueAnimatorOfFloat.start();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:153:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0226  */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(int r20, android.os.Bundle r21, X.C039G r22) {
        /*
            Method dump skipped, instructions count: 1104
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.component.GuideComponent.LJ(int, android.os.Bundle, X.039G):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJI(Fragment fragment, Bundle bundle, boolean z, FragmentActivity fragmentActivity) {
        InterfaceC2210001BUt interfaceC2210001BUt;
        if ((fragment instanceof InterfaceC2210001BUt) && (interfaceC2210001BUt = (InterfaceC2210001BUt) fragment) != null) {
            interfaceC2210001BUt.AQ(bundle, z);
        }
        C1147630frS.LIZ(fragmentActivity).j = null;
    }
}
