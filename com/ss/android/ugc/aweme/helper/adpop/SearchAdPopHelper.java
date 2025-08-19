package com.ss.android.ugc.aweme.helper.adpop;

import X.C0ZHL;
import X.C19818112Zc;
import X.C21400218iD;
import X.C21403418ij;
import X.C874120YAt;
import X.C877410YNk;
import X.C878900YTd;
import X.C898510Z6o;
import X.InterfaceC878920YTf;
import Y.AObjectS149S0100000_9;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.AdPopConfig;
import com.ss.android.ugc.aweme.discover.settings.SearchFixAIAndBrandPendantOverlapSetting;
import com.ss.android.ugc.aweme.helper.adpop.SearchAdPopHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class SearchAdPopHelper extends ViewModel implements CoroutineScope {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f10351m = 0;
    public AdPopConfig b;
    public boolean c;
    public AnimatorSet d;
    public boolean e;
    public boolean i;
    public long j;
    public C0ZHL k;
    public C898510Z6o l;
    public Function0<? extends FrameLayout> a = AFLambdaS319S0000000_21.get$arr$(377);
    public final C878900YTd f = new ByteXGenericLifecycleObserver() { // from class: X.0YTd
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_RESUME) {
                onResume();
            } else if (event == Lifecycle.Event.ON_PAUSE) {
                onPause();
            } else if (event == Lifecycle.Event.ON_DESTROY) {
                onDestroy();
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
        public final void onPause() {
            this.a.Zk1(false);
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
        public final void onResume() {
            SearchAdPopHelper searchAdPopHelper = this.a;
            if (!searchAdPopHelper.e) {
                searchAdPopHelper.Zk1(true);
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        public final void onDestroy() {
            SearchAdPopHelper searchAdPopHelper = this.a;
            Job.DefaultImpls.cancel$default((Job) searchAdPopHelper.h, (CancellationException) null, 1, (Object) null);
            AnimatorSet animatorSet = searchAdPopHelper.d;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
            }
            AnimatorSet animatorSet2 = searchAdPopHelper.d;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            searchAdPopHelper.d = null;
        }
    };
    public final AObjectS149S0100000_9 g = new AObjectS149S0100000_9(this, 5);
    public final CompletableJob h = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);

    public final FrameLayout Yk1() {
        return this.a.invoke();
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return Dispatchers.getMain().plus(this.h);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Job.DefaultImpls.cancel$default((Job) this.h, (CancellationException) null, 1, (Object) null);
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        AnimatorSet animatorSet2 = this.d;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.d = null;
    }

    public final void cl1() {
        C0ZHL c0zhl;
        C874120YAt c874120YAt;
        Object obj;
        Object next;
        if (SearchFixAIAndBrandPendantOverlapSetting.LIZ() && (c0zhl = this.k) != null && (c874120YAt = c0zhl.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC878920YTf) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC878920YTf) {
                obj = next;
            }
            InterfaceC878920YTf interfaceC878920YTf = (InterfaceC878920YTf) obj;
            if (interfaceC878920YTf != null) {
                interfaceC878920YTf.LLLLLLLLL(this.l);
            }
        }
    }

    public final void Zk1(boolean z) {
        C0ZHL c0zhl;
        C874120YAt c874120YAt;
        Object next;
        Object obj = null;
        if (z && this.j > 0) {
            this.i = false;
            bl1(0.0f, 1.0f);
            if (this.c) {
                BuildersKt__Builders_commonKt.launch$default(this, null, null, new SearchAdPopHelper$launchCountDown$1(this, null), 3, null);
            }
            if (SearchFixAIAndBrandPendantOverlapSetting.LIZ() && (c0zhl = this.k) != null && (c874120YAt = c0zhl.LIZLLL) != null) {
                Iterator<T> it = c874120YAt.LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof InterfaceC878920YTf) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (next instanceof InterfaceC878920YTf) {
                    obj = next;
                }
                InterfaceC878920YTf interfaceC878920YTf = (InterfaceC878920YTf) obj;
                if (interfaceC878920YTf != null) {
                    interfaceC878920YTf.LLJI();
                    return;
                }
                return;
            }
            return;
        }
        FrameLayout frameLayoutYk1 = Yk1();
        if (frameLayoutYk1 != null && frameLayoutYk1.getVisibility() == 0) {
            bl1(1.0f, 0.0f);
        }
        this.i = true;
        JobKt__JobKt.cancelChildren$default((Job) this.h, (CancellationException) null, 1, (Object) null);
    }

    public final void al1(String str, String str2) {
        Long lValueOf;
        String logExtra;
        String strLJ;
        String logExtra2;
        int i;
        String logExtra3;
        IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
        AdPopConfig adPopConfig = this.b;
        String conflictWith = null;
        if (adPopConfig != null && (logExtra3 = adPopConfig.getLogExtra()) != null) {
            lValueOf = Long.valueOf(C877410YNk.LIZLLL(logExtra3));
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        AdPopConfig adPopConfig2 = this.b;
        if (adPopConfig2 != null) {
            logExtra = adPopConfig2.getLogExtra();
        } else {
            logExtra = null;
        }
        C19818112Zc c19818112ZcLIZ = iAdLogServiceLIZIZ.LIZ("result_ad", str, strValueOf, logExtra, "", null);
        c19818112ZcLIZ.LIZLLL("popup_window", "refer");
        c19818112ZcLIZ.LIZJ("挂件", "module");
        if (Intrinsics.areEqual(str, "othershow")) {
            AdPopConfig adPopConfig3 = this.b;
            if (adPopConfig3 != null) {
                conflictWith = adPopConfig3.getConflictWith();
            }
            if (conflictWith != null && conflictWith.length() != 0) {
                i = 0;
            } else {
                i = 1;
            }
            c19818112ZcLIZ.LIZJ(Integer.valueOf(1 ^ i), "is_conflict");
        }
        if (!TextUtils.isEmpty(str2)) {
            c19818112ZcLIZ.LIZJ(str2, "fail_reason");
        }
        AdPopConfig adPopConfig4 = this.b;
        if (adPopConfig4 == null || (logExtra2 = adPopConfig4.getLogExtra()) == null || (strLJ = C877410YNk.LJ(logExtra2)) == null) {
            strLJ = "";
        }
        c19818112ZcLIZ.LIZ(C21403418ij.LIZ(strLJ));
        c19818112ZcLIZ.LJIIIZ();
    }

    public final void bl1(final float f, float f2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null && animatorSet.isStarted()) {
            return;
        }
        FrameLayout frameLayoutYk1 = Yk1();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (frameLayoutYk1 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayoutYk1, R.id.img_content);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        FrameLayout frameLayoutYk12 = Yk1();
        if (frameLayoutYk12 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayoutYk12, R.id.lj1);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "scaleX", f, f2);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "scaleY", f, f2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "alpha", f, f2);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "alpha", f, f2);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.d = animatorSet2;
        animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        AnimatorSet animatorSet3 = this.d;
        if (animatorSet3 != null) {
            animatorSet3.setDuration(300L);
        }
        AnimatorSet animatorSet4 = this.d;
        if (animatorSet4 != null && !animatorSet4.isStarted()) {
            FrameLayout frameLayoutYk13 = Yk1();
            if (frameLayoutYk13 != null) {
                frameLayoutYk13.setVisibility(0);
            }
            AnimatorSet animatorSet5 = this.d;
            if (animatorSet5 != null) {
                animatorSet5.start();
            }
        }
        AnimatorSet animatorSet6 = this.d;
        if (animatorSet6 != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet6, new Animator.AnimatorListener() { // from class: X.0YTe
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
                    if (f == 1.0f) {
                        FrameLayout frameLayoutYk14 = this.Yk1();
                        if (frameLayoutYk14 != null) {
                            frameLayoutYk14.setVisibility(8);
                        }
                        this.cl1();
                        return;
                    }
                    FrameLayout frameLayoutYk15 = this.Yk1();
                    if (frameLayoutYk15 == null) {
                        return;
                    }
                    frameLayoutYk15.setVisibility(0);
                }
            });
        }
    }
}
