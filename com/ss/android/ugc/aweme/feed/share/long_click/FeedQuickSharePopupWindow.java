package com.ss.android.ugc.aweme.feed.share.long_click;

import X.C058Z;
import X.C0XUJ;
import X.C1093720eSV;
import X.C1261570ipE;
import X.C1381940lxN;
import X.C1D8Q;
import X.C2045407t3;
import X.C2255111D8g;
import X.C851540XLx;
import X.InterfaceC1381950lxO;
import X.InterfaceC945000aad;
import X.InterpolatorC699100RNp;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionManager;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.share.long_click.FeedQuickSharePopupWindow;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS527S0200000_2;
import kotlin.jvm.internal.ALambdaS57S0500000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class FeedQuickSharePopupWindow extends PopupWindow implements InterfaceC1381950lxO {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f10079m = 0;
    public final C1093720eSV a;
    public ImageView b;
    public View c;
    public Rect d;
    public SmartImageView e;
    public final ViewGroup f;
    public final ViewGroup g;
    public final View h;
    public final View i;
    public final LinearLayout j;
    public final LinearLayout k;
    public final List<SmartImageView> l;

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        LJ();
    }

    public final Map<String, String> LIZIZ() {
        String authorUid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme aweme = this.a.LIZJ;
        String aid = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.a.LIZIZ);
        Aweme aweme2 = this.a.LIZJ;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("show_cnt", ((ArrayList) this.l).size());
        return eventMapBuilderNewBuilder.builder();
    }

    public final void LJ() {
        RelativeLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = this.i.getLayoutParams();
        if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.removeRule(18);
        }
        InterpolatorC699100RNp interpolatorC699100RNp = new InterpolatorC699100RNp(1.0f, 0.0f, 1.0f, 1.0f);
        ViewGroup viewGroup = this.g;
        Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type android.view.View");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "alpha", 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setInterpolator(interpolatorC699100RNp);
        AnimatorSet animatorSet = new AnimatorSet();
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0eSZ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                FeedQuickSharePopupWindow.LIZ(this.a);
                View view = this.a.c;
                if (view != null) {
                    view.requestLayout();
                }
            }
        });
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0eSb
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }
        });
        animatorSet.playTogether(objectAnimatorOfFloat);
        animatorSet.start();
    }

    public static void LIZ(PopupWindow popupWindow) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.dismiss();
            return;
        }
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(popupWindow);
        }
        super.dismiss();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedQuickSharePopupWindow(C1093720eSV param) {
        super(LayoutInflater.from(param.LIZ).inflate(R.layout.__res_0x7f0d09c4, (ViewGroup) null), -1, -1);
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = param;
        setFocusable(true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.h40);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.g = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.p5w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.azq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.ek6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.j = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.ere);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.k = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.l = new ArrayList();
    }

    public final void LJFF(View view) {
        C058Z c058z;
        C058Z c058z2;
        Iterator it = ((ArrayList) this.l).iterator();
        while (it.hasNext()) {
            Object tag = ((View) it.next()).getTag();
            if ((tag instanceof C058Z) && (c058z2 = (C058Z) tag) != null) {
                ViewGroup viewGroup = c058z2.LIZ;
                int iDp2px = DuxUnitExtensionKt.dp2px(48);
                Intrinsics.checkNotNullParameter(viewGroup, "<this>");
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                layoutParams.width = iDp2px;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
                SmartImageView smartImageView = c058z2.LIZLLL;
                int iDp2px2 = DuxUnitExtensionKt.dp2px(48);
                Intrinsics.checkNotNullParameter(smartImageView, "<this>");
                ViewGroup.LayoutParams layoutParams2 = smartImageView.getLayoutParams();
                layoutParams2.height = iDp2px2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams2);
                c058z2.LIZIZ.animate().alpha(0.0f).setDuration(100L).start();
            }
        }
        if (view != null) {
            Object tag2 = view.getTag();
            if ((tag2 instanceof C058Z) && (c058z = (C058Z) tag2) != null) {
                ViewGroup viewGroup2 = c058z.LIZ;
                int iDp2px3 = DuxUnitExtensionKt.dp2px(64);
                Intrinsics.checkNotNullParameter(viewGroup2, "<this>");
                ViewGroup.LayoutParams layoutParams3 = viewGroup2.getLayoutParams();
                layoutParams3.width = iDp2px3;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams3);
                SmartImageView smartImageView2 = c058z.LIZLLL;
                int iDp2px4 = DuxUnitExtensionKt.dp2px(64);
                Intrinsics.checkNotNullParameter(smartImageView2, "<this>");
                ViewGroup.LayoutParams layoutParams4 = smartImageView2.getLayoutParams();
                layoutParams4.height = iDp2px4;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams4);
                c058z.LIZIZ.animate().alpha(1.0f).setDuration(100L).start();
                C2045407t3.LIZ(c058z.LJ, new ALambdaS527S0200000_2(this, c058z, 37));
            }
        }
        ViewGroup viewGroup3 = this.f;
        AutoTransition autoTransition = new AutoTransition();
        autoTransition.LJFF(new C0XUJ(0.79f));
        autoTransition.setDuration(497L);
        autoTransition.excludeTarget(DuxTextView.class, true);
        autoTransition.excludeTarget((View) this.k, true);
        TransitionManager.beginDelayedTransition(viewGroup3, autoTransition);
    }

    @Override // X.InterfaceC1381950lxO
    public void onCoverTouchEvent(MotionEvent motionEvent) {
        SmartImageView smartImageView;
        Integer numValueOf;
        SmartImageView smartImageView2;
        int rawX;
        int rawY;
        int i;
        Iterator it = ((ArrayList) this.l).iterator();
        while (true) {
            if (it.hasNext()) {
                smartImageView = (SmartImageView) it.next();
                int[] iArr = {0, 0};
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(smartImageView, iArr);
                if (motionEvent != null) {
                    rawX = (int) motionEvent.getRawX();
                    rawY = (int) motionEvent.getRawY();
                } else {
                    rawX = 0;
                    rawY = 0;
                }
                int i2 = iArr[0];
                if (rawX > i2 && rawX < i2 + smartImageView.getWidth() && rawY > (i = iArr[1]) && rawY < i + smartImageView.getHeight()) {
                    break;
                }
            } else {
                smartImageView = null;
                break;
            }
        }
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() == 2) {
                if (smartImageView != null) {
                    smartImageView.setSelected(true);
                }
                if (!Intrinsics.areEqual(this.e, smartImageView) && (smartImageView2 = this.e) != null) {
                    smartImageView2.setSelected(false);
                }
                if (smartImageView != null && !Intrinsics.areEqual(this.e, smartImageView)) {
                    C1381940lxN.LIZ(this.a.LIZ);
                    LJFF(smartImageView);
                } else if (this.e != null && smartImageView == null) {
                    LJFF(null);
                }
            } else if (numValueOf.intValue() == 1) {
                if (smartImageView != null) {
                    smartImageView.setSelected(false);
                    LIZJ(smartImageView, true);
                }
            } else if (numValueOf.intValue() == 3 && smartImageView != null) {
                smartImageView.setSelected(false);
            }
        }
        this.e = smartImageView;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0306  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact> r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 992
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.share.long_click.FeedQuickSharePopupWindow.LIZLLL(java.util.List):void");
    }

    public final void LIZJ(SmartImageView smartImageView, boolean z) {
        C058Z c058z;
        String str;
        C1381940lxN.LIZ(this.a.LIZ);
        LJ();
        if (this.a.LIZJ == null) {
            return;
        }
        Object tag = smartImageView.getTag();
        if ((tag instanceof C058Z) && (c058z = (C058Z) tag) != null) {
            ShareService shareServiceLIZIZ = ShareServiceImpl.LIZIZ();
            Intrinsics.checkNotNull(shareServiceLIZIZ);
            C1093720eSV c1093720eSV = this.a;
            SharePackage aweme = shareServiceLIZIZ.parseAweme(c1093720eSV.LIZ, c1093720eSV.LIZJ, 0, c1093720eSV.LIZIZ, "press_share_button");
            aweme.getExtras().putString("platform", "chat_head");
            Bundle extras = aweme.getExtras();
            if (z) {
                str = "press";
            } else {
                str = "click";
            }
            extras.putString("share_way", str);
            if (c058z.LIZJ instanceof IMConversation) {
                aweme.getExtras().putString("chat_type", "group");
            } else {
                aweme.getExtras().putString("chat_type", "private");
            }
            IMContact iMContact = c058z.LIZJ;
            if (iMContact == null) {
                return;
            }
            InterfaceC945000aad interfaceC945000aad = new InterfaceC945000aad() { // from class: X.0eSW
                @Override // X.InterfaceC945000aad
                public final void dismiss(String str2) {
                }

                @Override // X.InterfaceC945000aad
                public final Context getContext() {
                    return this.a.a.LIZ;
                }
            };
            C1093720eSV c1093720eSV2 = this.a;
            Aweme aweme2 = c1093720eSV2.LIZJ;
            String str2 = c1093720eSV2.LIZIZ;
            Activity activity = c1093720eSV2.LIZ;
            String string = aweme.getExtras().getString(Scene.SCENE_SERVICE, "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            C2255111D8g.LIZIZ.LJI(new C1D8Q(this.a.LIZJ, CollectionsKt__CollectionsKt.mutableListOf(iMContact), new ALambdaS57S0500000_24(this, aweme, new ActionsManager(interfaceC945000aad, aweme2, str2, "", "press_share_button", activity, string, "", "", null, null, null, 3584), iMContact, smartImageView, 0)));
        }
    }
}
