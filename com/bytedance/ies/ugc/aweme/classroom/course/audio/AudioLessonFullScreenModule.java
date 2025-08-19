package com.bytedance.ies.ugc.aweme.classroom.course.audio;

import X.AbstractC843410Ww4;
import X.C839540Wpp;
import X.C842100Wtx;
import X.C842120Wtz;
import X.C842830Wv8;
import X.C842960WvL;
import X.C843020WvR;
import X.C843200Wvj;
import X.C843220Wvl;
import X.C843240Wvn;
import X.C843300Wvt;
import X.C843660WwT;
import Y.ACListenerS33S0200000_20;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.DisplayMetrics;
import android.util.Property;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.aweme.classroom.course.AbsCourseContainerFragment;
import com.bytedance.ies.ugc.aweme.classroom.course.audio.time.AudioPlayTimePresenter;
import com.bytedance.ies.ugc.aweme.classroom.lesson.modules.AudioFSHorizontalLessonListUIModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class AudioLessonFullScreenModule extends QUIModule {
    public final Fragment a;
    public int b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String groupId() {
        return "0";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AudioLessonFullScreenModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new C842100Wtx());
        qGroupPresenter2.add(new AudioPlayTimePresenter());
        qGroupPresenter2.add(new C842120Wtz());
        qGroupPresenter2.add(new C842830Wv8());
        qGroupPresenter2.add(new C839540Wpp());
        qGroupPresenter2.add(new AbstractC843410Ww4() { // from class: X.0Wv3
            @Override // X.AbstractC843410Ww4
            public final void s0(QModel qModel) {
                DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.a7s);
                if (duxImageView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS33S0200000_20(duxImageView, this, 0));
                }
            }
        });
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        C843200Wvj c843200Wvj = new C843200Wvj();
        c843200Wvj.LJIIIIZZ = R.id.a9r;
        int iDp2px = DuxUnitExtensionKt.dp2px(8);
        int iDp2px2 = DuxUnitExtensionKt.dp2px(8);
        C843220Wvl c843220Wvl = c843200Wvj.LIZJ.LIZLLL;
        c843220Wvl.LIZ = iDp2px;
        c843220Wvl.LIZIZ = iDp2px2;
        c843200Wvj.LIZJ.LIZLLL.LIZJ = DuxUnitExtensionKt.dp2px(4);
        c843200Wvj.LIZJ.LIZLLL.LJ = C842960WvL.LIZ(R.color.ConstTextInverse);
        int iLIZ = C842960WvL.LIZ(R.color.__res_0x7f060097);
        C843240Wvn c843240Wvn = c843200Wvj.LIZJ;
        C843300Wvt c843300Wvt = c843240Wvn.LIZIZ;
        c843300Wvt.LIZIZ = iLIZ;
        c843300Wvt.LIZ = 255;
        c843240Wvn.LIZ.LIZ = 18;
        int iDp2px3 = DuxUnitExtensionKt.dp2px(8);
        int iDp2px4 = DuxUnitExtensionKt.dp2px(8);
        C843220Wvl c843220Wvl2 = c843200Wvj.LIZLLL.LIZLLL;
        c843220Wvl2.LIZ = iDp2px3;
        c843220Wvl2.LIZIZ = iDp2px4;
        int iDp2px5 = DuxUnitExtensionKt.dp2px(4);
        C843240Wvn c843240Wvn2 = c843200Wvj.LIZLLL;
        c843240Wvn2.LIZLLL.LIZJ = iDp2px5;
        c843240Wvn2.LIZ.LIZ = 18;
        c843200Wvj.LIZLLL.LJFF = DuxUnitExtensionKt.dp2px(2);
        c843200Wvj.LJII.a = false;
        c843200Wvj.LJI.a = false;
        ((ArrayList) c843200Wvj.LIZ.d).add(new C843020WvR());
        arrayList.add(c843200Wvj.LIZ());
        Fragment fragment = this.a;
        if (fragment != null) {
            arrayList.add(new AudioFSHorizontalLessonListUIModule(fragment));
        }
        return arrayList;
    }

    public AudioLessonFullScreenModule(AbsCourseContainerFragment absCourseContainerFragment) {
        super(R.id.ht__res_0x7f0a3670);
        this.a = absCourseContainerFragment;
        this.b = 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel instanceof C843660WwT) {
            C843660WwT c843660WwT = (C843660WwT) qModel;
            if (c843660WwT.LIZLLL() && Intrinsics.areEqual(c843660WwT.d, Boolean.TRUE)) {
                return 0;
            }
            return 8;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        final boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        float f;
        DisplayMetrics displayMetrics;
        float f2;
        DisplayMetrics displayMetrics2;
        float f3;
        if (i != this.b) {
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            View view = getView();
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a8o);
            }
            View view2 = getView();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = null;
            if (view2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.a8p);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            View view3 = getView();
            if (view3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.a8_);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            View view4 = getView();
            if (view4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.a89);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
            }
            View view5 = getView();
            if (view5 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.a8__res_0x7f0a0c1c);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
            }
            View view6 = getView();
            if (view6 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.a9a);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            if (z) {
                f = 140;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f = 189;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
            if (z) {
                f2 = 189;
                displayMetrics2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f2 = 140;
                displayMetrics2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            ValueAnimator valueAnimatorOfInt = ObjectAnimator.ofInt(iRoundToInt, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, displayMetrics2)));
            valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, 73));
            float f4 = 0.0f;
            if (z) {
                f3 = 0.0f;
                f4 = 1.0f;
            } else {
                f3 = 1.0f;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (Property<View, Float>) View.ALPHA, f3, f4), ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, (Property<View, Float>) View.ALPHA, f3, f4), ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, (Property<View, Float>) View.ALPHA, f3, f4), ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, (Property<View, Float>) View.ALPHA, f3, f4), valueAnimatorOfInt);
            animatorSet.setDuration(300L);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0Wvm
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    View view7;
                    if (!z && (view7 = this.getView()) != null) {
                        view7.setVisibility(8);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    View view7;
                    if (z && (view7 = this.getView()) != null) {
                        view7.setVisibility(0);
                    }
                }
            });
            animatorSet.start();
            this.b = i;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QUIAction handleConflict(ArrayList<QUIModule> conflictModule, QModel qModel) {
        Intrinsics.checkNotNullParameter(conflictModule, "conflictModule");
        return QUIAction.REPLACE;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d067b, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
