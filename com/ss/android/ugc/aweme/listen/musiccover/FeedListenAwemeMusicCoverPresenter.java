package com.ss.android.ugc.aweme.listen.musiccover;

import X.C1348700l5l;
import X.C792950Uws;
import X.C814430VqQ;
import X.C814540Vqb;
import X.C815630VsM;
import Y.ACListenerS56S0100000_19;
import Y.AObserverS249S0100000_19;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeCommonExtKt;
import com.ss.android.ugc.aweme.listen.v2.experiment.LAEntranceTitleCanShowComplicationAB;
import com.ss.android.ugc.aweme.listen.v2.experiment.LAFeedMusicCoverStyleAB;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedListenAwemeMusicCoverPresenter extends C1348700l5l {
    public FeedItemFragmentVM u;
    public boolean v;
    public boolean w;
    public final Lazy x = FeedDescExternalKt.LIZLLL(new ALambdaS850S0100000_19(this, 519));
    public final Lazy y = FeedDescExternalKt.LIZLLL(new ALambdaS850S0100000_19(this, 518));
    public final Lazy z = FeedDescExternalKt.LIZLLL(new ALambdaS850S0100000_19(this, 521));
    public final Lazy A = FeedDescExternalKt.LIZLLL(new ALambdaS850S0100000_19(this, 520));

    @Override // X.C1348700l5l
    public final void LJJJI() {
        this.w = false;
    }

    public final LottieAnimationView LJJJIL() {
        return (LottieAnimationView) this.A.getValue();
    }

    @Override // X.C1348700l5l
    public final void LJJIZ() {
        Set<String> linkedHashSet;
        QLiveData<Set<String>> qLiveData;
        QLiveData<Set<String>> qLiveData2;
        FeedItemFragmentVM feedItemFragmentVM = this.u;
        if (feedItemFragmentVM == null || (qLiveData2 = feedItemFragmentVM.U4) == null || (linkedHashSet = qLiveData2.getValue()) == null) {
            linkedHashSet = new LinkedHashSet<>();
        }
        linkedHashSet.remove("listen_video");
        FeedItemFragmentVM feedItemFragmentVM2 = this.u;
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.U4) != null) {
            qLiveData.postValue(linkedHashSet);
        }
    }

    public final void LJJJJ() {
        Set<String> linkedHashSet;
        QLiveData<Set<String>> qLiveData;
        QLiveData<Set<String>> qLiveData2;
        FeedItemFragmentVM feedItemFragmentVM = this.u;
        if (feedItemFragmentVM == null || (qLiveData2 = feedItemFragmentVM.U4) == null || (linkedHashSet = qLiveData2.getValue()) == null) {
            linkedHashSet = new LinkedHashSet<>();
        }
        linkedHashSet.add("listen_video");
        FeedItemFragmentVM feedItemFragmentVM2 = this.u;
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.U4) != null) {
            qLiveData.postValue(linkedHashSet);
        }
    }

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        QLiveData<String> qLiveData;
        QLiveData<String> qLiveData2;
        QLiveData<Set<String>> qLiveData3;
        QLiveData<Set<String>> qLiveData4;
        QLiveData<String> qLiveData5;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM == null) {
            return;
        }
        this.u = feedItemFragmentVM;
        QLiveData<Boolean> qLiveData6 = feedItemFragmentVM.b;
        if (qLiveData6 != null) {
            C792950Uws.LIZIZ(qLiveData6, fragment, this.f, new AObserverS249S0100000_19(this, 31));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.u;
        if (feedItemFragmentVM2 != null && (qLiveData5 = feedItemFragmentVM2.T4) != null) {
            qLiveData5.observe(fragment, new AObserverS249S0100000_19(this, 32));
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.u;
        if (feedItemFragmentVM3 != null && (qLiveData4 = feedItemFragmentVM3.V4) != null) {
            qLiveData4.observe(fragment, new AObserverS249S0100000_19(this, 33));
        }
        FeedItemFragmentVM feedItemFragmentVM4 = this.u;
        if (feedItemFragmentVM4 != null && (qLiveData3 = feedItemFragmentVM4.W4) != null) {
            qLiveData3.observe(fragment, new AObserverS249S0100000_19(this, 34));
        }
        FeedItemFragmentVM feedItemFragmentVM5 = this.u;
        if (feedItemFragmentVM5 != null && (qLiveData2 = feedItemFragmentVM5.i) != null) {
            qLiveData2.observe(fragment, new AObserverS249S0100000_19(this, 35));
        }
        FeedItemFragmentVM feedItemFragmentVM6 = this.u;
        if (feedItemFragmentVM6 != null && (qLiveData = feedItemFragmentVM6.j) != null) {
            qLiveData.observe(fragment, new AObserverS249S0100000_19(this, 36));
        }
        LJJJJ();
    }

    @Override // X.C1348700l5l
    public final void LJJJ(VideoItemParams videoItemParams) {
        boolean z;
        String strLIZJ;
        LottieAnimationView lottieAnimationViewLJJJIL;
        LottieAnimationView lottieAnimationViewLJJJIL2;
        AppCompatImageView appCompatImageView;
        float f;
        float f2;
        this.w = true;
        View viewLJJIJL = getQuery().LJIIJ(R.id.oy8).LJJIJL();
        if (viewLJJIJL != null) {
            IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
            if (iPadCommonServiceDelegate.isPad()) {
                f = C814540Vqb.LIZ;
            } else {
                f = C814430VqQ.LIZ;
            }
            Integer numValueOf = Integer.valueOf((int) f);
            if (iPadCommonServiceDelegate.isPad()) {
                f2 = C814540Vqb.LIZ;
            } else {
                f2 = C814430VqQ.LIZ;
            }
            ListenAwemeCommonExtKt.LJIIIIZZ(viewLJJIJL, numValueOf, Integer.valueOf((int) f2));
        }
        if (viewLJJIJL != null) {
            viewLJJIJL.setVisibility(0);
        }
        if (LAFeedMusicCoverStyleAB.LIZ() != 1 && LAFeedMusicCoverStyleAB.LIZ() != 2) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            ImageView imageView = (ImageView) this.y.getValue();
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            LottieAnimationView lottieAnimationViewLJJJIL3 = LJJJIL();
            if (lottieAnimationViewLJJJIL3 != null) {
                lottieAnimationViewLJJJIL3.setVisibility(8);
            }
            View view = (View) this.y.getValue();
            if (view != null) {
                ListenAwemeCommonExtKt.LJIIIIZZ(view, 24, 24);
            }
            AppCompatTextView appCompatTextView = (AppCompatTextView) this.z.getValue();
            if (appCompatTextView != null) {
                appCompatTextView.setTextAppearance(getQContext().context(), R.style.__res_0x7f1206f8);
            }
            TextView textView = (TextView) this.z.getValue();
            if (textView != null) {
                textView.setGravity(17);
            }
            try {
                DuxImageView duxImageView = (DuxImageView) this.x.getValue();
                if (duxImageView != null) {
                    duxImageView.setBackground(ContextCompat.getDrawable(getQContext().context(), R.drawable.__res_0x7f0842a7));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.mus13.FeedListenAwemeMusicCoverPresenter", "inv", "java/lang/Exception", ProfileManager.VERSION);
                ALog.w("FeedListenAwemeMusicCoverPresenter", "musicCoverBg2 set background fail", e);
            }
        }
        if (LAFeedMusicCoverStyleAB.LIZ() == 1 && (appCompatImageView = (AppCompatImageView) this.y.getValue()) != null) {
            appCompatImageView.setImageResource(R.drawable.__res_0x7f082dd5);
        }
        if (LAFeedMusicCoverStyleAB.LIZ() == 2) {
            ImageView imageView2 = (ImageView) this.y.getValue();
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            LottieAnimationView lottieAnimationViewLJJJIL4 = LJJJIL();
            if (lottieAnimationViewLJJJIL4 != null) {
                lottieAnimationViewLJJJIL4.setVisibility(0);
            }
            LottieAnimationView lottieAnimationViewLJJJIL5 = LJJJIL();
            if (lottieAnimationViewLJJJIL5 != null && lottieAnimationViewLJJJIL5.getVisibility() == 0 && (lottieAnimationViewLJJJIL = LJJJIL()) != null && !lottieAnimationViewLJJJIL.isAnimating() && (lottieAnimationViewLJJJIL2 = LJJJIL()) != null) {
                lottieAnimationViewLJJJIL2.playAnimation();
            }
        }
        TextView textView2 = (TextView) this.z.getValue();
        if (textView2 != null) {
            Aweme aweme = null;
            if (videoItemParams != null) {
                aweme = videoItemParams.getAweme();
            }
            if (((Boolean) LAEntranceTitleCanShowComplicationAB.LIZ.getValue()).booleanValue() && aweme != null && aweme.getMixInfo() != null) {
                strLIZJ = "听合集";
            } else {
                strLIZJ = C815630VsM.LIZ().LIZJ();
            }
            textView2.setText(strLIZJ);
        }
        if (viewLJJIJL != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJIJL, new ACListenerS56S0100000_19(this, 63));
        }
        LJJJJ();
    }
}
