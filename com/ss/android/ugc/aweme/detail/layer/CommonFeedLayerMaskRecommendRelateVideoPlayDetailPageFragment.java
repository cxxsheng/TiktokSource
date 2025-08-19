package com.ss.android.ugc.aweme.detail.layer;

import X.AbstractC1023460cdB;
import X.C09DR;
import X.C0G0D;
import X.C0LMC;
import X.C1229530hzY;
import X.C1351240l9r;
import X.C1351460lAD;
import X.C1405110mYk;
import X.C2128408Fj;
import X.C554160Lhb;
import X.C554210Lhg;
import X.C554240Lhj;
import X.C554280Lhn;
import X.C8398039t;
import X.C857520Xdj;
import X.InterfaceC1351250l9s;
import X.InterfaceC1969607gp;
import X.InterfaceC1992507kW;
import X.InterfaceC21624819dL;
import Y.ACListenerS50S0100000_13;
import Y.AObjectS151S0100000_13;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Message;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.player.ECVideoPlayState;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor;
import com.ss.android.ugc.aweme.feed.controller.PlayerControllerV2;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.experiment.ClickDescLayerMaskRelatedCommendExp;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.metrics.StayTimeEvent;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes6.dex */
public final class CommonFeedLayerMaskRecommendRelateVideoPlayDetailPageFragment extends C1351240l9r {
    public long T;
    public final Lazy U = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 188));
    public final Lazy V = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 187));
    public ViewGroup W;

    /* renamed from: X, reason: collision with root package name */
    public View f9314X;

    /* renamed from: Y, reason: collision with root package name */
    public View f9315Y;
    public View Z;

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/detail/layer/CommonFeedLayerMaskRecommendRelateVideoPlayDetailPageFragment";
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CommonFeedLayerMaskRecommendRelateVideoPlayDetailPageFragment";
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.T = System.currentTimeMillis();
    }

    @Override // X.C1351240l9r
    public final C0LMC xV() {
        FeedParam param = this.q;
        Intrinsics.checkNotNullExpressionValue(param, "param");
        return new CommonFeedLayerMaskRecommendRelatedVideoDetailFragmentPanel(param);
    }

    @Override // X.C1351240l9r
    public final void YV() {
        QLiveData<String> qLiveData;
        QLiveData<String> qLiveData2;
        super.YV();
        if (Intrinsics.areEqual(ClickDescLayerMaskRelatedCommendExp.LJII.getValue(), Boolean.TRUE)) {
            C1229530hzY c1229530hzY = (C1229530hzY) this.U.getValue();
            if (c1229530hzY != null && (qLiveData2 = c1229530hzY.b) != null) {
                qLiveData2.setValue("internal_click");
            }
            C554160Lhb c554160Lhb = (C554160Lhb) this.V.getValue();
            if (c554160Lhb != null && (qLiveData = c554160Lhb.b) != null) {
                qLiveData.setValue("internal_click");
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        QLiveData<VideoItemParams> qLiveData;
        VideoItemParams value;
        Aweme aweme;
        int i;
        String aid;
        super.onPause();
        ECVideoPlayState eCVideoPlayState = this.G;
        Long lValueOf = null;
        if (eCVideoPlayState != null) {
            lValueOf = Long.valueOf(eCVideoPlayState.getProgressMs());
        }
        String str = "";
        if (lValueOf != null && lValueOf.longValue() > 0 && this.V.getValue() != null) {
            Aweme aweme2 = getAweme();
            if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                aid = "";
            }
            new Pair(aid, lValueOf);
        }
        Aweme aweme3 = getAweme();
        if (aweme3 != null && (i = aweme3.photosCurPos) >= 0 && i < C0G0D.LIZ(aweme3.images).size() && this.V.getValue() != null) {
            String aid2 = aweme3.getAid();
            if (aid2 != null) {
                str = aid2;
            }
            new Pair(str, Integer.valueOf(i));
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.T;
        C1229530hzY c1229530hzY = (C1229530hzY) this.U.getValue();
        if (c1229530hzY != null && (qLiveData = c1229530hzY.a) != null && (value = qLiveData.getValue()) != null && (aweme = value.getAweme()) != null) {
            StayTimeEvent stayTimeEvent = new StayTimeEvent();
            stayTimeEvent.LIZJ = "recommend_page";
            stayTimeEvent.LJJJJZ = String.valueOf(jCurrentTimeMillis);
            stayTimeEvent.LJJJJIZL(aweme);
            String fromGroupId = this.q.getFromGroupId();
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            stayTimeEvent.LJ("from_item_id", fromGroupId, c8398039t);
            stayTimeEvent.LJ("stay_from", "feed", c8398039t);
            stayTimeEvent.LJ("log_pb", aweme.getRequestId(), c8398039t);
            stayTimeEvent.post();
        }
    }

    public final void hW(boolean z) {
        int i;
        View view = this.f9314X;
        int i2 = 4;
        if (view != null) {
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            view.setVisibility(i);
        }
        View view2 = this.f9315Y;
        if (view2 != null) {
            if (!z) {
                i2 = 0;
            }
            view2.setVisibility(i2);
        }
    }

    @Override // X.C1351240l9r
    public final void GV(boolean z) {
        String aid;
        InterfaceC1969607gp interfaceC1969607gp;
        IFeedViewHolder iFeedViewHolderLJIIL;
        C09DR c09drLJ;
        if (this.V.getValue() != null) {
            Aweme aweme = getAweme();
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            C0LMC c0lmc = this.u;
            float speed = 1.0f;
            if (c0lmc != null && (interfaceC1969607gp = c0lmc.mPlayerController) != null && (iFeedViewHolderLJIIL = ((PlayerControllerV2) interfaceC1969607gp).LJIIL()) != null && (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) != null) {
                speed = c09drLJ.getSpeed();
            }
            new Pair(aid, Float.valueOf(speed));
        }
        super.GV(z);
    }

    @Override // X.C1351240l9r
    public void onDislikeAwemeEvent(C1351460lAD c1351460lAD) {
        Integer numValueOf;
        super.onDislikeAwemeEvent(c1351460lAD);
        Set of = SetsKt__SetsKt.setOf((Object[]) new Integer[]{0, 8, 7, 1});
        if (c1351460lAD != null) {
            numValueOf = Integer.valueOf(c1351460lAD.LJFF);
        } else {
            numValueOf = null;
        }
        if (CollectionsKt___CollectionsKt.contains(of, numValueOf)) {
            if (c1351460lAD != null && c1351460lAD.LIZ) {
                View view = this.Z;
                if (view != null) {
                    C2128408Fj.LIZ(view.getAlpha(), 0.0f, view);
                    return;
                }
                return;
            }
            View view2 = this.Z;
            if (view2 == null) {
                return;
            }
            C2128408Fj.LIZ(view2.getAlpha(), 1.0f, view2);
        }
    }

    @Subscribe
    public final void onReceiveDislikeAwemeEvent(C1351460lAD event) {
        int i;
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(event, "event");
        if ((getActivity() == null || (i = event.LJ) == 0 || ((activity = getActivity()) != null && i == activity.hashCode())) && CollectionsKt__CollectionsKt.arrayListOf(7, 8).contains(Integer.valueOf(event.LJFF))) {
            hW(event.LIZ);
        }
    }

    @Override // X.C1351240l9r
    public final InterfaceC1351250l9s zV(AbstractC1023460cdB<?, ?> abstractC1023460cdB) {
        Intent intent;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C857520Xdj.LIZ.getClass();
            final DetailPagePanelFlow value = ((C1229530hzY) C857520Xdj.LJ(activity, null, true).get(C1229530hzY.class)).l.getValue();
            if (value != null) {
                FragmentActivity activity2 = getActivity();
                if (activity2 != null && (intent = activity2.getIntent()) != null && intent.getBooleanExtra("extra_disable_vertical_view_pager_scroll", false)) {
                    return new C1405110mYk() { // from class: X.0Lhk
                        @Override // X.C1405110mYk, X.InterfaceC1351250l9s
                        public final int getPageType(int i) {
                            return 99;
                        }

                        @Override // X.C1405110mYk, X.InterfaceC1351250l9s
                        public final void request(int i, FeedParam feedParam, int i2, boolean z) {
                            Aweme next;
                            Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                            C0G2I c0g2i = this.b;
                            Intrinsics.checkNotNull(c0g2i, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.presenter.DetailModel");
                            Message messageObtain = Message.obtain();
                            Iterator<Aweme> it = value.nl1().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (Intrinsics.areEqual(next.getAid(), feedParam.getAid())) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            messageObtain.obj = next;
                            c0g2i.handleMsg(messageObtain);
                        }
                    };
                }
                return new C554280Lhn<FlowAwemeSet>(value) { // from class: X.0Lhf
                    @Override // X.C554280Lhn, X.InterfaceC1351250l9s
                    public final int getPageType(int i) {
                        return 99;
                    }
                };
            }
        }
        FragmentActivity activity3 = getActivity();
        if (activity3 != null) {
            activity3.finish();
        }
        return new C1405110mYk() { // from class: X.0Lhh
            @Override // X.C1405110mYk, X.InterfaceC1351250l9s
            public final int getPageType(int i) {
                return 99;
            }
        };
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ICleanModeExecutor iCleanModeExecutorLJJIIJ = CleanModeServiceImpl.LJJIIJ();
        String eventType = this.q.getEventType();
        if (eventType == null) {
            eventType = "";
        }
        iCleanModeExecutorLJJIIJ.observeNonHolderClean(this, eventType, new AObjectS151S0100000_13(this, 18));
        IPinchViewModel pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel(getActivity(), null);
        if (pinchViewModel != null) {
            pinchViewModel.Jg0(this, new AObjectS151S0100000_13(this, 19));
        }
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        CharSequence text;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Lazy lazy = ClickDescLayerMaskRelatedCommendExp.LJIIIIZZ;
        Object value = lazy.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            FragmentActivity activity = getActivity();
            if (C554210Lhg.LIZ && (activity instanceof DetailActivity)) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = Nita.INSTANCE.getNitaView("DetailActOtherNitaView").getView(R.layout.__res_0x7f0d0b35, activity, true);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0b35, viewGroup, false);
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            this.W = viewGroup2;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                viewGroup2 = null;
            }
            this.f9314X = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.rdb);
            ViewGroup viewGroup3 = this.W;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                viewGroup3 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.a7j);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                if (Intrinsics.areEqual(lazy.getValue(), bool)) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    ViewGroup viewGroup4 = this.W;
                    if (viewGroup4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("root");
                        viewGroup4 = null;
                    }
                    AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.text);
                    ViewGroup viewGroup5 = this.W;
                    if (viewGroup5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("root");
                        viewGroup5 = null;
                    }
                    ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.icon);
                    ViewGroup viewGroup6 = this.W;
                    if (viewGroup6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("root");
                        viewGroup6 = null;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.a7j);
                    if (appCompatTextView != null) {
                        text = appCompatTextView.getText();
                    } else {
                        text = null;
                    }
                    Lazy lazy2 = ClickDescLayerMaskRelatedCommendExp.LJIILIIL;
                    if (!Intrinsics.areEqual(text, lazy2.getValue()) && appCompatTextView != null) {
                        appCompatTextView.setText((String) lazy2.getValue());
                    }
                    Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    String str = (String) ClickDescLayerMaskRelatedCommendExp.LJIILL.getValue();
                    if (appCompatTextView != null) {
                        if (str != null) {
                            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = C554240Lhj.LIZ(str, "#FFFFFF");
                        } else {
                            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse);
                        }
                        appCompatTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                    }
                    if (Intrinsics.areEqual(ClickDescLayerMaskRelatedCommendExp.LJIILLIIL.getValue(), bool)) {
                        if (imageView != null) {
                            imageView.setImageResource(R.drawable.__res_0x7f082adc);
                        }
                    } else if (imageView != null) {
                        imageView.setImageResource(R.drawable.__res_0x7f081436);
                    }
                    Context context2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    String str2 = (String) ClickDescLayerMaskRelatedCommendExp.LJIILJJIL.getValue();
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        if (str2 != null) {
                            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = C554240Lhj.LIZ(str2, "#33FFFFFF");
                        } else {
                            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f06008e);
                        }
                        gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(gradientDrawable);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS50S0100000_13(this, 80));
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.f9315Y = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            ViewGroup viewGroup7 = this.W;
            if (viewGroup7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                viewGroup7 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, R.id.n_r);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new View.OnClickListener() { // from class: X.04g3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1200404g3.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1200404g3 viewOnClickListenerC1200404g3, View view) {
                        String simpleName;
                        viewOnClickListenerC1200404g3.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1200404g3.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.lay1.CommonFeedLayerMaskRecommendRelateVideoPlayDetailPageFragment$onCreateView$2$1", "com_ss_android_ugc_aweme_detail_layer_CommonFeedLayerMaskRecommendRelateVideoPlayDetailPageFragment$onCreateView$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
            }
            this.Z = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            if (((Boolean) ClickDescLayerMaskRelatedCommendExp.LJIIL.getValue()).booleanValue() && ClickDescLayerMaskRelatedCommendExp.LIZIZ()) {
                final Ref.FloatRef floatRef = new Ref.FloatRef();
                ViewGroup viewGroup8 = this.W;
                if (viewGroup8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("root");
                    viewGroup8 = null;
                }
                final VerticalViewPager verticalViewPager = (VerticalViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup8, R.id.viewpager);
                if (verticalViewPager != null) {
                    verticalViewPager.LJIIIIZZ(new InterfaceC21624819dL() { // from class: X.0LhW
                        @Override // X.InterfaceC21624819dL
                        public final void LIZ(Float f, Float f2, Integer num) {
                            Integer numValueOf;
                            QLiveData<String> qLiveData;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onDraggedOver ");
                            sb.append(num);
                            sb.append(' ');
                            sb.append(f);
                            sb.append(' ');
                            sb.append(f2);
                            sb.append(' ');
                            sb.append(verticalViewPager.getScrollState());
                            sb.append(' ');
                            VerticalViewPager verticalViewPager2 = verticalViewPager;
                            if (verticalViewPager2 != null) {
                                numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(verticalViewPager2));
                            } else {
                                numValueOf = null;
                            }
                            sb.append(numValueOf);
                            StringBuilderCache.release(sb);
                            if (this.IV() == 0 && num != null) {
                                if (num.intValue() == 0) {
                                    Ref.FloatRef floatRef2 = floatRef;
                                    Intrinsics.checkNotNull(f2);
                                    floatRef2.element = f2.floatValue();
                                } else {
                                    if (num.intValue() == 1) {
                                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(verticalViewPager) == 0 && f2.floatValue() - floatRef.element > MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                                            C1229530hzY c1229530hzY = (C1229530hzY) this.U.getValue();
                                            if (c1229530hzY != null && (qLiveData = c1229530hzY.b) != null) {
                                                qLiveData.setValue("slide_down");
                                            }
                                            FragmentActivity activity2 = this.getActivity();
                                            if (activity2 != null) {
                                                activity2.finish();
                                                activity2.overridePendingTransition(0, R.anim.__res_0x7f010101);
                                            }
                                        }
                                        floatRef.element = 0.0f;
                                        return;
                                    }
                                    num.intValue();
                                }
                            }
                        }
                    });
                }
            }
            ViewGroup viewGroup9 = this.W;
            if (viewGroup9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                return null;
            }
            return viewGroup9;
        }
        return super.onCreateView(inflater, viewGroup, bundle);
    }
}
