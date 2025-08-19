package com.bytedance.ies.ugc.aweme.book.book.view;

import X.C0XNL;
import X.C780702uY;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.content.res.AppCompatResources;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LearningBookRatingBar extends FrameLayout implements View.OnClickListener {
    public static final /* synthetic */ int h = 0;
    public final List<LottieAnimationView> a;
    public final List<ImageView> b;
    public Drawable c;
    public final String d;
    public final String e;
    public int f;
    public View.OnClickListener g;

    public final View.OnClickListener getClickListener() {
        return this.g;
    }

    public final Drawable getUnSelectDrawable() {
        return this.c;
    }

    public final int getRating() {
        return (this.f + 1) * 2;
    }

    public final void setClickListener(View.OnClickListener onClickListener) {
        this.g = onClickListener;
    }

    public final void setUnSelectDrawable(Drawable drawable) {
        this.c = drawable;
    }

    private final void setUnSelectImageDrawable(int i) {
        ImageView imageView = (ImageView) ((ArrayList) this.b).get(i);
        imageView.setImageDrawable(this.c);
        ViewExtensionsKt.LJIIIIZZ(imageView);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, LearningBookRatingBar.class.getName());
            LIZ(this, view);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.boo.boo.v.LearningBookRatingBar", "com_bytedance_ies_ugc_aweme_book_book_view_LearningBookRatingBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setDefaultRate(Integer num) {
        if (num != null) {
            num.intValue();
            int iIntValue = (num.intValue() / 2) - 1;
            this.f = iIntValue;
            int i = 0;
            if (iIntValue == ((ArrayList) this.a).size() - 1) {
                Iterator it = ((ArrayList) this.a).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    LottieAnimationView lottieAnimationView = (LottieAnimationView) next;
                    ViewExtensionsKt.LJII((View) ((ArrayList) this.b).get(i));
                    lottieAnimationView.setAnimationFromUrl(this.e);
                    lottieAnimationView.setProgress(1.0f);
                    lottieAnimationView.setFrame((int) lottieAnimationView.getMaxFrame());
                    ViewExtensionsKt.LJIIIIZZ(lottieAnimationView);
                    i = i2;
                }
                return;
            }
            Iterator it2 = ((ArrayList) this.a).iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                int i3 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) next2;
                if (i <= iIntValue) {
                    ViewExtensionsKt.LJII((View) ((ArrayList) this.b).get(i));
                    lottieAnimationView2.setAnimationFromUrl(this.e);
                    lottieAnimationView2.setProgress(1.0f);
                    lottieAnimationView2.setFrame((int) lottieAnimationView2.getMaxFrame());
                    ViewExtensionsKt.LJIIIIZZ(lottieAnimationView2);
                } else {
                    ViewExtensionsKt.LJII(lottieAnimationView2);
                    setUnSelectImageDrawable(i);
                }
                i = i3;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LearningBookRatingBar(Context context, AttributeSet attributeSet) throws Throwable {
        String strLIZ;
        String strLIZ2;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        this.b = new ArrayList();
        this.c = AppCompatResources.getDrawable(getContext(), R.drawable.__res_0x7f0841d4);
        int i = 0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d215e, this, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.olv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.olw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.olu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.olx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.oly);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) it.next(), this);
        }
        List<ImageView> list = this.b;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ol1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        ((ArrayList) list).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
        List<ImageView> list2 = this.b;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ol2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        ((ArrayList) list2).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
        List<ImageView> list3 = this.b;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ol0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        ((ArrayList) list3).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8);
        List<ImageView> list4 = this.b;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ol3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        ((ArrayList) list4).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9);
        List<ImageView> list5 = this.b;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ol4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        ((ArrayList) list5).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10);
        for (ImageView imageView : this.b) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ImageView imageView2 = imageView;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, this);
            setUnSelectImageDrawable(i);
            ViewExtensionsKt.LJIIIIZZ(imageView2);
            i = i2;
        }
        addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        if (StringUtilsKt.isNonNullOrEmpty(C780702uY.LIZ())) {
            strLIZ = C780702uY.LIZ();
        } else {
            strLIZ = "https://lf3-static.bytednsdoc.com/obj/eden-cn/lnklsdvur_ltldh/ljhwZthlaukjlkulzlp/Rating_starlight_24n40.json";
        }
        this.d = strLIZ;
        if (StringUtilsKt.isNonNullOrEmpty(C780702uY.LIZ())) {
            strLIZ2 = C780702uY.LIZ();
        } else {
            strLIZ2 = "https://lf3-static.bytednsdoc.com/obj/eden-cn/lnklsdvur_ltldh/ljhwZthlaukjlkulzlp/Rating_starlight_24n40_final.json";
        }
        this.e = strLIZ2;
        this.f = -1;
    }

    public static void LIZ(LearningBookRatingBar learningBookRatingBar, View view) {
        String simpleName;
        String str;
        String str2;
        Iterator it = ((ArrayList) learningBookRatingBar.b).iterator();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (it.hasNext()) {
                Object next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(view, next)) {
                    break;
                } else {
                    i2 = i3;
                }
            } else {
                Iterator it2 = ((ArrayList) learningBookRatingBar.a).iterator();
                i2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    int i4 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    if (!Intrinsics.areEqual(view, next2)) {
                        i2 = i4;
                    }
                }
            }
        }
        if (i2 >= 0 && (str = learningBookRatingBar.d) != null && str.length() != 0 && (str2 = learningBookRatingBar.e) != null && str2.length() != 0 && i2 != learningBookRatingBar.f) {
            View.OnClickListener onClickListener = learningBookRatingBar.g;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            learningBookRatingBar.f = i2;
            if (i2 == ((ArrayList) learningBookRatingBar.a).size() - 1) {
                Iterator it3 = ((ArrayList) learningBookRatingBar.a).iterator();
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    int i5 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    final LottieAnimationView lottieAnimationView = (LottieAnimationView) next3;
                    ViewExtensionsKt.LJIIIIZZ(lottieAnimationView);
                    ViewExtensionsKt.LJII((View) ((ArrayList) learningBookRatingBar.b).get(i));
                    lottieAnimationView.setAnimationFromUrl(learningBookRatingBar.e);
                    lottieAnimationView.playAnimation();
                    lottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.08dV
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            lottieAnimationView.setProgress(1.0f);
                            LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                            lottieAnimationView2.setFrame((int) lottieAnimationView2.getMaxFrame());
                        }
                    });
                    i = i5;
                }
            } else {
                Iterator it4 = ((ArrayList) learningBookRatingBar.a).iterator();
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    int i6 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    final LottieAnimationView lottieAnimationView2 = (LottieAnimationView) next4;
                    if (i <= i2) {
                        ViewExtensionsKt.LJIIIIZZ(lottieAnimationView2);
                        ViewExtensionsKt.LJII((View) ((ArrayList) learningBookRatingBar.b).get(i));
                        lottieAnimationView2.setAnimationFromUrl(learningBookRatingBar.d);
                        lottieAnimationView2.playAnimation();
                        lottieAnimationView2.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.08dW
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                lottieAnimationView2.setProgress(1.0f);
                                LottieAnimationView lottieAnimationView3 = lottieAnimationView2;
                                lottieAnimationView3.setFrame((int) lottieAnimationView3.getMaxFrame());
                            }
                        });
                    } else {
                        ViewExtensionsKt.LJII(lottieAnimationView2);
                        learningBookRatingBar.setUnSelectImageDrawable(i);
                    }
                    i = i6;
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(learningBookRatingBar.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.boo.boo.v.LearningBookRatingBar", "com_bytedance_ies_ugc_aweme_book_book_view_LearningBookRatingBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
