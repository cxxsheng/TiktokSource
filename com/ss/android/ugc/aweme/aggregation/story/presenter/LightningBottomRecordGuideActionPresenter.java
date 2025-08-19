package com.ss.android.ugc.aweme.aggregation.story.presenter;

import X.AbstractC816780VuD;
import X.C1374810lls;
import X.RunnableC1357010lJA;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS46S0100000_9;
import Y.AObserverS259S0100000_29;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS3S0100001_4;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aggregation.story.presenter.LightningBottomRecordGuideActionPresenter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class LightningBottomRecordGuideActionPresenter extends AbstractC816780VuD {
    public ACListenerS42S0100000_4 o;
    public ACListenerS46S0100000_9 p;
    public final Lazy n = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS843S0100000_12(this, 40));
    public final RunnableC1357010lJA q = new Runnable() { // from class: X.0lJA
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            LightningBottomRecordGuideActionPresenter lightningBottomRecordGuideActionPresenter = this.a;
            VideoItemParams videoItemParams = lightningBottomRecordGuideActionPresenter.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s-1798485572(...)");
            lightningBottomRecordGuideActionPresenter.getClass();
            C816770VuC.LIZLLL(lightningBottomRecordGuideActionPresenter, videoItemParams);
        }
    };

    @Override // X.C818380Vwn
    public final void unBind() {
        Aweme aweme = this.j;
        if (aweme != null) {
            aweme.guideBtnShowing = false;
        }
    }

    public final DmtTextView V() {
        View view = this.b;
        if (view instanceof DmtTextView) {
            return (DmtTextView) view;
        }
        return null;
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(fragment, new AObserverS259S0100000_29(this, 26));
        }
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null) {
            if (aweme.getGuideBtnType() == 1 || aweme.getGuideBtnType() == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        String strLIZ;
        DmtTextView dmtTextViewV = V();
        if (dmtTextViewV != null) {
            dmtTextViewV.setVisibility(8);
        }
        DmtTextView dmtTextViewV2 = V();
        if (dmtTextViewV2 != null) {
            TimonTransmit.android_view_View_removeCallbacks(dmtTextViewV2, this.q);
        }
        Aweme aweme = this.j;
        if (aweme != null && aweme.getGuideBtnType() == 1) {
            ACListenerS42S0100000_4 aCListenerS42S0100000_4 = this.o;
            if (aCListenerS42S0100000_4 == null) {
                aCListenerS42S0100000_4 = new ACListenerS42S0100000_4(this, 145);
                this.o = aCListenerS42S0100000_4;
            }
            DmtTextView dmtTextViewV3 = V();
            if (dmtTextViewV3 != null) {
                C1374810lls c1374810lls = (C1374810lls) this.n.getValue();
                if (c1374810lls == null || (strLIZ = c1374810lls.LIZ()) == null) {
                    strLIZ = "";
                }
                dmtTextViewV3.setText(strLIZ);
            }
            DmtTextView dmtTextViewV4 = V();
            if (dmtTextViewV4 != null) {
                dmtTextViewV4.setBackgroundResource(R.drawable.__res_0x7f081d27);
            }
            DmtTextView dmtTextViewV5 = V();
            if (dmtTextViewV5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewV5, aCListenerS42S0100000_4);
            }
        } else {
            Aweme aweme2 = this.j;
            if (aweme2 != null && aweme2.getGuideBtnType() == 2) {
                ACListenerS46S0100000_9 aCListenerS46S0100000_9 = this.p;
                if (aCListenerS46S0100000_9 == null) {
                    aCListenerS46S0100000_9 = new ACListenerS46S0100000_9(this, 0);
                    this.p = aCListenerS46S0100000_9;
                }
                DmtTextView dmtTextViewV6 = V();
                if (dmtTextViewV6 != null) {
                    dmtTextViewV6.setText(R.string.__res_0x7f112de9);
                }
                DmtTextView dmtTextViewV7 = V();
                if (dmtTextViewV7 != null) {
                    dmtTextViewV7.setBackgroundResource(R.drawable.__res_0x7f081d0f);
                }
                DmtTextView dmtTextViewV8 = V();
                if (dmtTextViewV8 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewV8, aCListenerS46S0100000_9);
                }
            }
        }
        DmtTextView dmtTextViewV9 = V();
        if (dmtTextViewV9 != null) {
            ViewExtentionKt.LIZ(dmtTextViewV9);
        }
    }

    @Override // X.AbstractC816780VuD, X.InterfaceC816740Vu9
    public final boolean handleModuleVisibility(int i) {
        boolean z;
        String aid;
        String aid2;
        if (i != 0) {
            return false;
        }
        DmtTextView dmtTextViewV = V();
        if (dmtTextViewV != null) {
            dmtTextViewV.setVisibility(0);
        }
        Aweme aweme = this.j;
        if (aweme != null && aweme.getGuideBtnType() == 1) {
            z = true;
        } else {
            z = false;
        }
        String authorUid = null;
        if (z) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS3S0100001_4(FunctoolsKt.LIZJ(34), this, 1));
            valueAnimatorOfFloat.start();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.h);
            Aweme aweme2 = this.j;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid2);
            Aweme aweme3 = this.j;
            if (aweme3 != null) {
                authorUid = aweme3.getAuthorUid();
            }
            eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("fast_shoot_start_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.aggregation.story.presenter.LightningBottomRecordGuideActionPresenter", "com.ss.android.ugc.aweme.aggregation.story.presenter.LightningBottomRecordGuideActionPresenter", "showBtn0", "()V", "0");
        } else {
            Aweme aweme4 = this.j;
            if (aweme4 != null && aweme4.getGuideBtnType() == 2) {
                DmtTextView dmtTextViewV2 = V();
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, FunctoolsKt.LIZJ(34));
                valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1((Object) dmtTextViewV2, 95));
                valueAnimatorOfFloat2.start();
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("enter_from", this.h);
                Aweme aweme5 = this.j;
                if (aweme5 != null) {
                    aid = aweme5.getAid();
                } else {
                    aid = null;
                }
                eventMapBuilderNewBuilder2.appendParam("group_id", aid);
                Aweme aweme6 = this.j;
                if (aweme6 != null) {
                    authorUid = aweme6.getAuthorUid();
                }
                eventMapBuilderNewBuilder2.appendParam("author_id", authorUid);
                eventMapBuilderNewBuilder2.appendParam("intro_type", "icon");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("fast_shoot_again_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.aggregation.story.presenter.LightningBottomRecordGuideActionPresenter", "com.ss.android.ugc.aweme.aggregation.story.presenter.LightningBottomRecordGuideActionPresenter", "showBtn1", "()V", "0");
                return true;
            }
        }
        return true;
    }
}
