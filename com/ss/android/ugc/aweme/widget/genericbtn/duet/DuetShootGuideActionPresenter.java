package com.ss.android.ugc.aweme.widget.genericbtn.duet;

import X.AbstractC816780VuD;
import X.C1020003s3;
import X.C1075890dzk;
import X.C1655810t56;
import X.C2283608qN;
import Y.ACListenerS49S0100000_12;
import Y.AObserverS249S0100000_19;
import Y.AUListenerS3S0100001_4;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ToolsDetailServiceImpl;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class DuetShootGuideActionPresenter extends AbstractC816780VuD {
    public DmtTextView n;

    @Override // X.C818380Vwn
    public final void initView(View rootView) {
        DmtTextView dmtTextView;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        if (rootView instanceof DmtTextView) {
            dmtTextView = (DmtTextView) rootView;
        } else {
            dmtTextView = null;
        }
        this.n = dmtTextView;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS49S0100000_12(this, 63));
        }
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return ToolsDetailServiceImpl.LJJIJIIJI().LJIJ(this.j, this.h);
    }

    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        DmtTextView dmtTextView;
        String string;
        Aweme aweme;
        View view = this.b;
        if (view != null && view.getVisibility() == 0 && (dmtTextView = this.n) != null) {
            VideoItemParams videoItemParams2 = this.d;
            if (videoItemParams2 == null || (aweme = videoItemParams2.getAweme()) == null || (string = aweme.guideBtnText) == null) {
                Context context = this.a;
                if (context != null) {
                    string = context.getString(R.string.__res_0x7f112db9);
                } else {
                    string = null;
                }
            }
            dmtTextView.setText(string);
        }
        View view2 = this.b;
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QArchLiveData<C1075890dzk> qArchLiveData;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(fragment, new AObserverS249S0100000_19(this, 47));
        }
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qArchLiveData = c1655810t56.s) != null) {
            qArchLiveData.observe(fragment, new C2283608qN(new ALambdaS903S0100000_19(this, 664)));
        }
    }

    @Override // X.AbstractC816780VuD, X.InterfaceC816740Vu9
    public final boolean handleModuleVisibility(int i) {
        String str;
        String aid;
        String string;
        Aweme aweme;
        if (i == 0) {
            DmtTextView dmtTextView = this.n;
            String aid2 = null;
            if (dmtTextView != null) {
                VideoItemParams videoItemParams = this.d;
                if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null || (string = aweme.guideBtnText) == null) {
                    Context context = this.a;
                    if (context != null) {
                        string = context.getString(R.string.__res_0x7f112db9);
                    } else {
                        string = null;
                    }
                }
                dmtTextView.setText(string);
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS3S0100001_4(FunctoolsKt.LIZJ(34), this, 7));
            valueAnimatorOfFloat.start();
            Aweme aweme2 = this.j;
            if (aweme2 != null) {
                str = aweme2.duetOriginItemId;
            } else {
                str = null;
            }
            if (!C1020003s3.LIZIZ(str)) {
                Aweme aweme3 = this.j;
                if (aweme3 != null) {
                    aid2 = aweme3.duetOriginItemId;
                }
            } else {
                Aweme aweme4 = this.j;
                if (aweme4 != null) {
                    aid2 = aweme4.getAid();
                }
            }
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("enter_from", this.h);
            eventMapBuilder.appendParam("entrance_type", "duet");
            Aweme aweme5 = this.j;
            if (aweme5 == null || (aid = aweme5.getAid()) == null) {
                aid = "";
            }
            eventMapBuilder.appendParam("group_id", aid);
            if (aid2 == null) {
                aid2 = "";
            }
            eventMapBuilder.appendParam("original_group_id", aid2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("shoot_entrance_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.widget.genericbtn.duet.DuetShootGuideActionPresenter", "com.ss.android.ugc.aweme.widget.genericbtn.duet.DuetShootGuideActionPresenter", "mobButtonShow", "()V", "0");
            return false;
        }
        return false;
    }
}
