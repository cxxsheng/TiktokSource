package com.bytedance.ies.ugc.aweme.classroom.course.video.playctrl.child;

import X.C842290WuG;
import X.C842300WuH;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.course.video.bottombar.BottomBarModule;
import com.bytedance.ies.ugc.aweme.classroom.course.video.centerctrl.CenterPlayPauseModule;
import com.bytedance.ies.ugc.aweme.classroom.course.video.right.RightLayerModule;
import com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.TopBarModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class OperationUIModules extends QUIModule {
    public final HashMap<View, ObjectAnimator> a;
    public final HashMap<View, ObjectAnimator> b;
    public final C842290WuG c;
    public final C842300WuH d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String groupId() {
        return ProfileManager.VERSION;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "OperationUIModules";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0WuG] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0WuH] */
    public OperationUIModules() {
        super(R.id._4g__res_0x7f0ac5cf);
        this.a = new HashMap<>();
        this.b = new HashMap<>();
        this.c = new AnimatorListenerAdapter() { // from class: X.0WuG
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.getClass();
                if (animation instanceof ObjectAnimator) {
                    Object target = ((ObjectAnimator) animation).getTarget();
                    if (target instanceof View) {
                        ((View) target).setVisibility(0);
                    }
                }
            }
        };
        this.d = new AnimatorListenerAdapter() { // from class: X.0WuH
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.getClass();
                if (animation instanceof ObjectAnimator) {
                    Object target = ((ObjectAnimator) animation).getTarget();
                    if (target instanceof View) {
                        ((View) target).setVisibility(8);
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsKt.mutableListOf(new TopBarModule(), new BottomBarModule(), new RightLayerModule(), new CenterPlayPauseModule());
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        this.a.put(view, LJIIZILJ(this, view, new float[]{0.0f, 1.0f}, new DecelerateInterpolator(), this.c));
        this.b.put(view, LJIIZILJ(this, view, new float[]{1.0f, 0.0f}, new AccelerateInterpolator(), this.d));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        View view;
        ObjectAnimator objectAnimator;
        View view2;
        ObjectAnimator objectAnimator2;
        ObjectAnimator objectAnimator3;
        ObjectAnimator objectAnimator4;
        ObjectAnimator objectAnimator5;
        ObjectAnimator objectAnimator6;
        if (i == 0) {
            View view3 = getView();
            if (view3 != null && 8 == view3.getVisibility()) {
                View view4 = getView();
                if (view4 != null && (objectAnimator6 = this.a.get(view4)) != null) {
                    objectAnimator6.start();
                }
            } else {
                View view5 = getView();
                if (view5 != null && (objectAnimator3 = this.b.get(view5)) != null && objectAnimator3.isRunning()) {
                    View view6 = getView();
                    if (view6 != null && (objectAnimator5 = this.b.get(view6)) != null) {
                        objectAnimator5.cancel();
                    }
                    View view7 = getView();
                    if (view7 != null && (objectAnimator4 = this.a.get(view7)) != null) {
                        objectAnimator4.start();
                        return false;
                    }
                }
            }
        } else {
            View view8 = getView();
            if (view8 != null && view8.getVisibility() == 0 && (view = getView()) != null && (objectAnimator = this.b.get(view)) != null && !objectAnimator.isRunning() && (view2 = getView()) != null && (objectAnimator2 = this.b.get(view2)) != null) {
                objectAnimator2.start();
                return false;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QUIAction handleConflict(ArrayList<QUIModule> conflictModule, QModel qModel) {
        Intrinsics.checkNotNullParameter(conflictModule, "conflictModule");
        return QUIAction.REPLACE;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(context, "context");
        if (viewGroup == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4g__res_0x7f0ac5cf)) == null) {
            return new FrameLayout(context);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static ObjectAnimator LJIIZILJ(OperationUIModules operationUIModules, View view, float[] fArr, TimeInterpolator timeInterpolator, AnimatorListenerAdapter animatorListenerAdapter) {
        operationUIModules.getClass();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", Arrays.copyOf(fArr, fArr.length));
        objectAnimatorOfFloat.setDuration(300L);
        if (animatorListenerAdapter != null) {
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, animatorListenerAdapter);
        }
        objectAnimatorOfFloat.setInterpolator(timeInterpolator);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }
}
