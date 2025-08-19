package com.ss.android.ugc.aweme.partshow.widget;

import X.C1178180gej;
import X.C1178210gem;
import X.C853520XTn;
import X.InterfaceC1178200gel;
import X.InterfaceC1178260ger;
import Y.AUListenerS211S0100000_26;
import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.partshow.widget.ScrollState;
import com.ss.android.ugc.aweme.partshow.widget.SearchPartShowScrollHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchPartShowScrollHelper implements InterfaceC1178260ger {
    public static final /* synthetic */ int LJIIL = 0;
    public final View LIZ;
    public float LIZIZ;
    public final MutableLiveData<ScrollState> LIZJ;
    public final int LIZLLL;
    public int LJ;
    public final int LJFF;
    public int LJI;
    public int LJII;
    public final Set<InterfaceC1178200gel> LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final C1178180gej LJIIJ;
    public final AUListenerS211S0100000_26 LJIIJJI;

    @Override // X.InterfaceC1178260ger
    public final ScrollState LJII() {
        ScrollState value = this.LIZJ.getValue();
        if (value == null) {
            return ScrollState.IDLE;
        }
        return value;
    }

    @Override // X.InterfaceC1178260ger
    public final void cancelAnimation() {
        this.LIZ.animate().cancel();
    }

    public final AnimationType LJFF() {
        Object tag = this.LIZ.getTag(R.id.xdm);
        if (tag instanceof AnimationType) {
            return (AnimationType) tag;
        }
        return null;
    }

    @Override // X.InterfaceC1178260ger
    public final void LIZJ() {
        int i;
        float translationY = this.LIZ.getTranslationY();
        float f = this.LJ;
        if (translationY <= f) {
            i = 0;
        } else if (translationY > f && translationY <= this.LJFF) {
            i = this.LJII;
        } else {
            i = this.LIZLLL;
        }
        LJ(AnimationType.ANIMATION_DRAG_FINISH, this.LIZ.getTranslationX(), i, 260L);
    }

    @Override // X.InterfaceC1178260ger
    public final void LIZ(ScrollState scrollState) {
        Intrinsics.checkNotNullParameter(scrollState, "scrollState");
        this.LIZJ.setValue(scrollState);
    }

    public final void LIZLLL(InterfaceC1178200gel interfaceC1178200gel) {
        if (interfaceC1178200gel == null) {
            return;
        }
        ((HashSet) this.LJIIIIZZ).add(interfaceC1178200gel);
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0gej] */
    public SearchPartShowScrollHelper(View view, float f) {
        Activity activity;
        ComponentActivity componentActivity;
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = f;
        MutableLiveData<ScrollState> mutableLiveData = new MutableLiveData<>(ScrollState.IDLE);
        this.LIZJ = mutableLiveData;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iLIZ = C1178210gem.LIZ(context);
        this.LIZLLL = iLIZ;
        Context context2 = view.getContext();
        if (context2 instanceof Activity) {
            activity = (Activity) context2;
        } else {
            activity = null;
        }
        C853520XTn.LIZLLL(activity);
        double d = iLIZ;
        this.LJ = (int) (0.2d * d);
        this.LJFF = (int) (d * 0.5d);
        int i = (int) (iLIZ * this.LIZIZ);
        this.LJI = i;
        this.LJII = iLIZ - i;
        this.LJIIIIZZ = new HashSet();
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 444));
        this.LJIIJ = new Animator.AnimatorListener() { // from class: X.0gej
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Iterator<InterfaceC1178200gel> it = this.a.LJIIIIZZ.iterator();
                while (it.hasNext()) {
                    it.next().onAnimationCancel(animation);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Iterator<InterfaceC1178200gel> it = this.a.LJIIIIZZ.iterator();
                while (it.hasNext()) {
                    it.next().onAnimationRepeat(animation);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZJ.setValue(ScrollState.IDLE);
                SearchPartShowScrollHelper searchPartShowScrollHelper = this.a;
                for (InterfaceC1178200gel interfaceC1178200gel : searchPartShowScrollHelper.LJIIIIZZ) {
                    interfaceC1178200gel.onAnimationEnd(animation);
                    interfaceC1178200gel.onScrollEnd();
                    interfaceC1178200gel.LJIILIIL(animation, searchPartShowScrollHelper.LIZ);
                }
                this.a.LIZ.setTag(R.id.xdm, null);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZJ.setValue(ScrollState.ANIMATION);
                Iterator<InterfaceC1178200gel> it = this.a.LJIIIIZZ.iterator();
                while (it.hasNext()) {
                    it.next().onAnimationStart(animation);
                }
            }
        };
        this.LJIIJJI = new AUListenerS211S0100000_26(this, 20);
        ActivityUtil activityUtil = ActivityUtil.INSTANCE;
        Context context3 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        Activity activityByContext = activityUtil.getActivityByContext(context3);
        if ((activityByContext instanceof FragmentActivity) && (componentActivity = (ComponentActivity) activityByContext) != null) {
            mutableLiveData.observe(componentActivity, new Observer<ScrollState>() { // from class: X.0gek
                public boolean a;

                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    if (obj != ScrollState.IDLE) {
                        if (!this.a) {
                            this.a = true;
                            Iterator it = ((HashSet) this.b.LJIIIIZZ).iterator();
                            while (it.hasNext()) {
                                ((InterfaceC1178200gel) it.next()).onScrollStart();
                            }
                            return;
                        }
                        return;
                    }
                    this.a = false;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f9  */
    @Override // X.InterfaceC1178260ger
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.android.ugc.aweme.partshow.widget.ScrollOrientation r7, int r8, int r9) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.partshow.widget.SearchPartShowScrollHelper.LIZIZ(com.ss.android.ugc.aweme.partshow.widget.ScrollOrientation, int, int):void");
    }

    public final void LJ(final AnimationType animationType, float f, float f2, long j) {
        Intrinsics.checkNotNullParameter(animationType, "animationType");
        if (this.LIZ.getTag(R.id.xdm) == AnimationType.ANIMATION_PAGE_ENTER) {
            return;
        }
        this.LIZ.animate().cancel();
        this.LIZ.animate().translationX(f).translationY(f2).setDuration(j).setListener(this.LJIIJ).setUpdateListener(this.LJIIJJI).withStartAction(new Runnable() { // from class: X.0gen
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.setTag(R.id.xdm, animationType);
            }
        }).start();
    }
}
