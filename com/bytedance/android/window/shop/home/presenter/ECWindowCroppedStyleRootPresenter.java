package com.bytedance.android.window.shop.home.presenter;

import X.C0OE7;
import X.C612050Nsm;
import X.C612060Nsn;
import X.C612070Nso;
import Y.AUListenerS199S0100000_14;
import android.animation.ValueAnimator;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.StatusBarFontTool;
import com.bytedance.android.ec.window.base.utils.window.IECFeedControllerPresenter;
import com.bytedance.android.window.shop.home.presenter.ECWindowCroppedStyleRootPresenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS845S0100000_14;

/* loaded from: classes7.dex */
public final class ECWindowCroppedStyleRootPresenter extends AbsECWindowPresenter implements ByteXGenericLifecycleObserver {
    public C612060Nsn j;
    public ImmersionBar l;
    public final C612070Nso h = new IECFeedControllerPresenter() { // from class: X.0Nso
        @Override // com.bytedance.android.ec.window.base.utils.window.IECFeedControllerPresenter
        public final LifecycleOwner LIZLLL() {
            return this.LIZLLL.d0();
        }

        @Override // com.bytedance.android.ec.window.base.utils.window.IECFeedControllerPresenter
        public final boolean LJ() {
            return this.LIZLLL.b0();
        }

        @Override // com.bytedance.android.ec.window.base.utils.window.IECFeedControllerPresenter
        public final boolean LJFF() {
            return this.LIZLLL.isFullScreen();
        }

        @Override // com.bytedance.android.ec.window.base.utils.window.IECFeedControllerPresenter
        public final Context LIZIZ() {
            return this.LIZLLL.getQContext().context();
        }

        @Override // com.bytedance.android.ec.window.base.utils.window.IECFeedControllerPresenter
        public final C983203m7 LIZJ() {
            return this.LIZLLL.a0().e;
        }
    };
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 651));
    public final C612050Nsm k = new C0OE7() { // from class: X.0Nsm
        @Override // X.C0OE7
        public final boolean LIZJ() {
            return false;
        }

        @Override // X.C0OE7
        public final void LIZLLL() {
        }

        @Override // X.C0OE7
        public final long LJFF() {
            return 200L;
        }

        @Override // X.C0OE7
        public final void LJ() {
            this.LIZ.T();
        }

        @Override // X.C0OE7
        public final int LIZ() {
            return this.LIZ.W() / 2;
        }

        @Override // X.C0OE7
        public final void LIZIZ(int i) {
            ValueAnimator valueAnimator;
            ECWindowCroppedStyleRootPresenter eCWindowCroppedStyleRootPresenter = this.LIZ;
            C612060Nsn c612060Nsn = eCWindowCroppedStyleRootPresenter.j;
            if (c612060Nsn != null) {
                int iIntValue = ((Number) eCWindowCroppedStyleRootPresenter.b.getValue()).intValue() - i;
                ValueAnimator valueAnimator2 = c612060Nsn.c;
                if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                    return;
                }
                ValueAnimator valueAnimator3 = c612060Nsn.h;
                if (valueAnimator3 != null && valueAnimator3.isRunning()) {
                    return;
                }
                ValueAnimator valueAnimator4 = c612060Nsn.f;
                if (valueAnimator4 != null && valueAnimator4.isRunning() && (valueAnimator = c612060Nsn.f) != null) {
                    valueAnimator.cancel();
                }
                c612060Nsn.LIZIZ(iIntValue);
            }
        }

        @Override // X.C0OE7
        public final void onRelease(int i) {
            C612060Nsn c612060Nsn = this.LIZ.j;
            if (c612060Nsn != null) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(c612060Nsn.g, c612060Nsn.a);
                c612060Nsn.f = valueAnimatorOfInt;
                if (valueAnimatorOfInt != null) {
                    valueAnimatorOfInt.setDuration(100L);
                    valueAnimatorOfInt.addUpdateListener(new AUListenerS199S0100000_14(c612060Nsn, 2));
                }
                ValueAnimator valueAnimator = c612060Nsn.f;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
            }
            if (i > ((int) (this.LIZ.W() * 1.35f))) {
                this.LIZ.T();
            }
        }
    };

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7328m = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 137));

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        boolean statusBarDarkFont = a0().i.getStatusBarDarkFont();
        QContext qContext = getQContext();
        FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
        if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
            fragmentActivityFindFragmentActivity = qContext.activity();
        }
        StatusBarFontTool.INSTANCE.trySetStatusBar(fragmentActivityFindFragmentActivity, fragmentActivityFindFragmentActivity.getWindow(), statusBarDarkFont);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        Unit unit;
        super.onUnBind();
        C612070Nso c612070Nso = this.h;
        c612070Nso.LIZJ().removeObserver((Observer) c612070Nso.LIZIZ.getValue());
        c612070Nso.LIZLLL().getLifecycle().removeObserver((LifecycleObserver) c612070Nso.LIZJ.getValue());
        d0().getLifecycle().removeObserver(this);
        try {
            ImmersionBar immersionBar = this.l;
            if (immersionBar != null) {
                immersionBar.destroy();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.wi.sho1.hom.pre.ecw1", "ounbi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.l = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01e8 A[PHI: r0
      0x01e8: PHI (r0v35 java.lang.Object) = (r0v28 java.lang.Object), (r0v37 java.lang.Object) binds: [B:85:0x021a, B:72:0x01e6] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r9) {
        /*
            Method dump skipped, instructions count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.window.shop.home.presenter.ECWindowCroppedStyleRootPresenter.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
