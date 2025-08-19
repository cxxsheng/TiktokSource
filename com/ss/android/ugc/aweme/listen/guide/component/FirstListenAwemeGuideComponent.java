package com.ss.android.ugc.aweme.listen.guide.component;

import X.AnonymousClass0123;
import X.C05WF;
import X.C20140313kU;
import X.C20140813kZ;
import X.C20192813sx;
import X.C20193413t3;
import X.InterfaceC20193313t2;
import Y.ACListenerS40S0100000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.popupNotice.NoticeExtra;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPlayEntranceOptConfig;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBizProxy;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class FirstListenAwemeGuideComponent extends C20192813sx<Object> {
    public DuxPopupNotice c;
    public Boolean d;
    public ViewPager2 e;
    public boolean f;

    @Override // X.InterfaceC20193113t0
    public final List<InterfaceC20193313t2> LIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(C20193413t3.LIZ);
    }

    @Override // X.C20193613t5
    public final void LIZLLL() {
        this.e = null;
        DuxPopupNotice duxPopupNotice = this.c;
        if (duxPopupNotice != null) {
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
    }

    public final void LJII() {
        Boolean bool = this.d;
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            return;
        }
        if (bool == null) {
            boolean z = false;
            if (StringUtilsKt.isNonNullOrEmpty(this.a.LIZ().a.c)) {
                List<C20140813kZ> listNl1 = this.a.LIZ().c.nl1();
                if ((listNl1 instanceof Collection) && listNl1.isEmpty()) {
                    z = true;
                } else {
                    Iterator<C20140813kZ> it = listNl1.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(it.next().getAweme().getAid(), this.a.LIZ().a.c)) {
                            break;
                        }
                    }
                    z = true;
                }
            }
            this.d = Boolean.valueOf(z);
        }
        if (Intrinsics.areEqual(this.d, Boolean.TRUE)) {
            this.d = Boolean.FALSE;
            ViewPager2 viewPager2 = this.e;
            if (viewPager2 != null) {
                TimonTransmit.android_view_View_post(viewPager2, new Runnable() { // from class: com.ss.android.ugc.aweme.listen.guide.component.FirstListenAwemeGuideComponent$showInvalidAwemeToast$2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        FragmentActivity activity = this.a.a.getActivity();
                        if (activity == null) {
                            return;
                        }
                        FirstListenAwemeGuideComponent firstListenAwemeGuideComponent = this.a;
                        DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
                        NoticeExtra noticeExtraLJIIIIZZ = NoticeBizProxy.INSTANCE.LJIIIIZZ();
                        FirstListenAwemeGuideComponent firstListenAwemeGuideComponent2 = this.a;
                        DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, noticeExtraLJIIIIZZ);
                        if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
                            str = "当前视频不可听，已为您推荐更优内容";
                        } else {
                            str = "当前视频不可听，已为您播放更优内容";
                        }
                        builder.setLeftTitle(str);
                        if (BgPlayEntranceOptConfig.LIZ()) {
                            builder.setLeftTitle("作品因音频版权原因无法播放，已为你播放新的内容");
                        }
                        builder.setLeftTextAttrs(AFLambdaS382S0000000_24.get$arr$(98));
                        if (BgPlayEntranceOptConfig.LIZ()) {
                            builder.setLeftIcon(R.drawable.__res_0x7f0842a9);
                        }
                        builder.setRightIconAttrs(new ALambdaS475S0200000_2(firstListenAwemeGuideComponent2, builder, 38));
                        DuxPopupNotice duxPopupNoticeBuild = builder.build();
                        duxPopupNoticeBuild.show();
                        firstListenAwemeGuideComponent.c = duxPopupNoticeBuild;
                    }
                });
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirstListenAwemeGuideComponent(C20140313kU feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    public final void LJI(View view) {
        final FrameLayout frameLayout;
        LottieAnimationView lottieAnimationView;
        if (AnonymousClass0123.LIZ("gesture_guide") || view == null || (frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n4t)) == null || (lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n4v)) == null) {
            return;
        }
        frameLayout.setVisibility(0);
        lottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.13t4
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                frameLayout.setVisibility(8);
                this.LJII();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                frameLayout.setVisibility(8);
                this.LJII();
            }
        });
        lottieAnimationView.playAnimation();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2((Object) lottieAnimationView, 3015));
    }

    @Override // X.C20193613t5
    public final void LJFF(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.e = (ViewPager2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n50);
        this.a.LIZ().c.ol1().observe(this.a.getFragment(), new C05WF(new ALambdaS924S0100000_40(this, 156)));
    }
}
