package com.ss.android.ugc.aweme.playlet.collect_guide;

import X.C1690690tzM;
import X.C1691350u0Q;
import X.C1691380u0T;
import X.C1694610u5g;
import X.C1695900u7l;
import X.C1696630u8w;
import X.C1697930uB2;
import X.C1698020uBB;
import X.C1698350uBi;
import X.C2281108py;
import X.C775350UMw;
import X.InterfaceC1698190uBS;
import Y.ACListenerS42S0100000_4;
import Y.AObserverS263S0100000_33;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.exp.EntertainmentLargeFontAdaptationExp;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonClickType;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.payment.trackevent.CeWatchStatus;
import com.ss.android.ugc.aweme.playlet.collect_guide.SeriesButtonColor;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesCollectGuideExperiment;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStatusStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public final class SeriesCollectGuidePresenter extends FeedKtAsyncPresenter implements InterfaceC1698190uBS, IFeedBottomBtnPresenter {
    public final IFeedBottomBtnAbility q;
    public C1697930uB2 r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11618t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public DuxPopupNotice x;
    public boolean y;
    public boolean z;

    @Override // X.InterfaceC1698190uBS
    public final void LJIIJJI() {
        AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS864S0100000_33(this, 907));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        this.y = true;
        AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS864S0100000_33(this, 912));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        this.y = false;
        AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS864S0100000_33(this, 912));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        C1697930uB2 c1697930uB2 = this.r;
        if (c1697930uB2 != null) {
            EventBusWrapper.unregister(c1697930uB2);
        }
        this.r = null;
        EventBusWrapper.unregister(this);
    }

    public final View LJJJJLI() {
        return (View) this.s.getValue();
    }

    public final void LJJJJZ() {
        String eventType;
        Aweme aweme;
        LJJJJLI().setBackground(ContextCompat.getDrawable(getQContext().context(), R.drawable.__res_0x7f084bf1));
        VideoItemParams videoItemParamsLJJIZ = LJJIZ();
        String aid = null;
        if (videoItemParamsLJJIZ != null) {
            eventType = videoItemParamsLJJIZ.getEventType();
        } else {
            eventType = null;
        }
        if (!Intrinsics.areEqual(eventType, "playlet")) {
            Lazy lazy = SeriesCollectGuideStrategy.LIZ;
            VideoItemParams videoItemParamsLJJIZ2 = LJJIZ();
            if (videoItemParamsLJJIZ2 != null && (aweme = videoItemParamsLJJIZ2.getAweme()) != null) {
                aid = aweme.getAid();
            }
            SeriesCollectGuideStrategy.LJI(aid, false);
        }
    }

    public final void LJJJLIIL() {
        String eventType;
        Aweme aweme;
        LJJJJLI().setBackground(ContextCompat.getDrawable(getQContext().context(), R.drawable.__res_0x7f084bfd));
        VideoItemParams videoItemParamsLJJIZ = LJJIZ();
        String aid = null;
        if (videoItemParamsLJJIZ != null) {
            eventType = videoItemParamsLJJIZ.getEventType();
        } else {
            eventType = null;
        }
        if (!Intrinsics.areEqual(eventType, "playlet")) {
            Lazy lazy = SeriesCollectGuideStrategy.LIZ;
            VideoItemParams videoItemParamsLJJIZ2 = LJJIZ();
            if (videoItemParamsLJJIZ2 != null && (aweme = videoItemParamsLJJIZ2.getAweme()) != null) {
                aid = aweme.getAid();
            }
            SeriesCollectGuideStrategy.LJI(aid, true);
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0uB2, X.0uBi] */
    public final void LJJJJLL() {
        final String previousPage;
        final String eventType;
        final Aweme aweme;
        final String fromGroupId;
        SeriesStructV2 seriesStructV2;
        String aid;
        Context context;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Aweme aweme2;
        Aweme aweme3;
        FeedParam feedParamLJJ;
        FeedParam feedParamLJJ2;
        if (this.r != null) {
            return;
        }
        final View viewLJJJJLI = LJJJJLI();
        VideoItemParams videoItemParamsLJJIZ = LJJIZ();
        String string = null;
        if (videoItemParamsLJJIZ != null && (feedParamLJJ2 = videoItemParamsLJJIZ.LJJ()) != null) {
            previousPage = feedParamLJJ2.getPreviousPage();
        } else {
            previousPage = null;
        }
        final ACListenerS42S0100000_4 aCListenerS42S0100000_4 = new ACListenerS42S0100000_4(this, 455);
        VideoItemParams videoItemParamsLJJIZ2 = LJJIZ();
        if (videoItemParamsLJJIZ2 != null) {
            eventType = videoItemParamsLJJIZ2.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParamsLJJIZ3 = LJJIZ();
        if (videoItemParamsLJJIZ3 != null) {
            aweme = videoItemParamsLJJIZ3.getAweme();
        } else {
            aweme = null;
        }
        VideoItemParams videoItemParamsLJJIZ4 = LJJIZ();
        if (videoItemParamsLJJIZ4 != null && (feedParamLJJ = videoItemParamsLJJIZ4.LJJ()) != null) {
            fromGroupId = feedParamLJJ.getFromGroupId();
        } else {
            fromGroupId = null;
        }
        final FragmentActivity fragmentActivityActivity = getQContext().activity();
        ?? r4 = new C1698350uBi(viewLJJJJLI, previousPage, aCListenerS42S0100000_4, eventType, this, aweme, fromGroupId, fragmentActivityActivity) { // from class: X.0uB2
            public final InterfaceC1698190uBS w;
            public final Aweme x;
            public final String y;
            public final String z;

            @Override // X.C1698350uBi
            public final void LIZIZ() {
                int type;
                boolean z = !this.o;
                SeriesStructV2 seriesStructV22 = this.p;
                String str = this.e;
                String str2 = this.h;
                String str3 = this.d;
                Aweme aweme4 = this.x;
                if (SeriesCollectGuideExperiment.LIZ().LIZIZ() > 0) {
                    type = SeriesButtonColor.LIGHT_TO_RED_COLOR.getType();
                } else {
                    type = SeriesButtonColor.LIGHT_COLOR.getType();
                }
                C1695090u6S.LIZLLL(z, seriesStructV22, str, str2, str3, aweme4, null, null, null, null, Integer.valueOf(type), Integer.valueOf(SeriesCollectGuideExperiment.LIZ().LIZ()), this.y, this.z, 1984);
            }

            @Override // X.C1698350uBi, X.InterfaceC1341470ku6
            public final void onCollectFailed(Exception exc) {
                super.onCollectFailed(exc);
                this.w.LJIIJJI();
            }

            @Override // X.C1698350uBi, X.InterfaceC1341470ku6
            public final void onCollectSuccess(BaseResponse baseResponse) {
                String str;
                SeriesStatusStruct seriesStatusStruct;
                boolean z = this.o;
                SeriesStructV2 seriesStructV22 = this.p;
                if (seriesStructV22 != null && (seriesStatusStruct = seriesStructV22.status) != null) {
                    seriesStatusStruct.isCollected = z ? 1 : 0;
                }
                if (seriesStructV22 != null) {
                    str = seriesStructV22.seriesId;
                } else {
                    str = null;
                }
                EventBusWrapper.post(new C1696630u8w(str, z ? 1 : 0, true));
            }

            {
                Intrinsics.checkNotNullParameter(this, "callBack");
                this.w = this;
                this.x = aweme;
                this.y = fromGroupId;
                this.z = "playlet_video";
            }
        };
        this.r = r4;
        VideoItemParams videoItemParamsLJJIZ5 = LJJIZ();
        if (videoItemParamsLJJIZ5 != null && (aweme3 = videoItemParamsLJJIZ5.getAweme()) != null) {
            seriesStructV2 = aweme3.seriesInfo;
        } else {
            seriesStructV2 = null;
        }
        VideoItemParams videoItemParamsLJJIZ6 = LJJIZ();
        if (videoItemParamsLJJIZ6 != null && (aweme2 = videoItemParamsLJJIZ6.getAweme()) != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        r4.LIZ(seriesStructV2);
        r4.f3654t = aid;
        int i = C775350UMw.LIZ[EntertainmentLargeFontAdaptationExp.LIZ().ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            LJJJJLI().getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            View view = (View) this.f11618t.getValue();
            if (view != null && (layoutParams2 = view.getLayoutParams()) != null) {
                layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            View view2 = (View) this.f11618t.getValue();
            if (view2 != null && (layoutParams = view2.getLayoutParams()) != null) {
                layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            AppCompatTextView appCompatTextView = (AppCompatTextView) this.u.getValue();
            if (appCompatTextView != null) {
                appCompatTextView.setTextSize(1, 16.0f);
            }
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) this.u.getValue();
            if (appCompatTextView2 != null) {
                appCompatTextView2.setLineHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
        View view3 = (View) this.u.getValue();
        if (view3 != null) {
            View view4 = (View) this.u.getValue();
            if (view4 != null && (context = view4.getContext()) != null) {
                string = context.getString(R.string.__res_0x7f1167a5);
            }
            view3.setContentDescription(string);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final Map<String, String> provideShowTrackParams() {
        String fromGroupId;
        String strValueOf;
        Long lValueOf;
        String eventType;
        String seriesId;
        String seriesId2;
        String authorUid;
        String aid;
        String previousPage;
        String trackParamsExtra;
        Aweme aweme;
        Aweme aweme2;
        String aid2;
        PlayletVideoParam playletVideoParam;
        FeedParam feedParamLJJ;
        Aweme aweme3;
        Aweme aweme4;
        Aweme aweme5;
        Aweme aweme6;
        Aweme aweme7;
        SeriesStructV2 seriesStructV2;
        SeriesStatsStruct seriesStatsStruct;
        FeedParam feedParamLJJ2;
        Pair[] pairArr = new Pair[12];
        VideoItemParams videoItemParamsLJJIZ = LJJIZ();
        String str = "";
        if (videoItemParamsLJJIZ == null || (feedParamLJJ2 = videoItemParamsLJJIZ.LJJ()) == null || (fromGroupId = feedParamLJJ2.getFromGroupId()) == null) {
            fromGroupId = "";
        }
        pairArr[0] = TuplesKt.to("from_group_id", fromGroupId);
        if (SeriesCollectGuideExperiment.LIZ().LIZIZ() > 0) {
            strValueOf = String.valueOf(SeriesButtonColor.LIGHT_TO_RED_COLOR.getType());
        } else {
            strValueOf = String.valueOf(SeriesButtonColor.LIGHT_COLOR.getType());
        }
        pairArr[1] = TuplesKt.to("color", strValueOf);
        VideoItemParams videoItemParamsLJJIZ2 = LJJIZ();
        FeedParam feedParamLJJ3 = null;
        if (videoItemParamsLJJIZ2 != null && (aweme7 = videoItemParamsLJJIZ2.getAweme()) != null && (seriesStructV2 = aweme7.seriesInfo) != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
            lValueOf = Long.valueOf(seriesStatsStruct.currentEpisode);
        } else {
            lValueOf = null;
        }
        pairArr[2] = TuplesKt.to("current_episode", String.valueOf(lValueOf));
        pairArr[3] = TuplesKt.to("occur_second_before_finish", String.valueOf(SeriesCollectGuideExperiment.LIZ().LIZ()));
        VideoItemParams videoItemParamsLJJIZ3 = LJJIZ();
        if (videoItemParamsLJJIZ3 == null || (eventType = videoItemParamsLJJIZ3.getEventType()) == null) {
            eventType = "";
        }
        pairArr[4] = TuplesKt.to("enter_from", eventType);
        pairArr[5] = TuplesKt.to("enter_method", "click_favourite_playlet_icon");
        VideoItemParams videoItemParamsLJJIZ4 = LJJIZ();
        if (videoItemParamsLJJIZ4 != null && (aweme6 = videoItemParamsLJJIZ4.getAweme()) != null) {
            seriesId = aweme6.getSeriesId();
        } else {
            seriesId = null;
        }
        pairArr[6] = TuplesKt.to("playlet_id", String.valueOf(seriesId));
        VideoItemParams videoItemParamsLJJIZ5 = LJJIZ();
        if (videoItemParamsLJJIZ5 != null && (aweme5 = videoItemParamsLJJIZ5.getAweme()) != null) {
            seriesId2 = aweme5.getSeriesId();
        } else {
            seriesId2 = null;
        }
        pairArr[7] = TuplesKt.to("ce_content_id", String.valueOf(seriesId2));
        VideoItemParams videoItemParamsLJJIZ6 = LJJIZ();
        if (videoItemParamsLJJIZ6 != null && (aweme4 = videoItemParamsLJJIZ6.getAweme()) != null) {
            authorUid = aweme4.getAuthorUid();
        } else {
            authorUid = null;
        }
        pairArr[8] = TuplesKt.to("author_id", String.valueOf(authorUid));
        VideoItemParams videoItemParamsLJJIZ7 = LJJIZ();
        if (videoItemParamsLJJIZ7 == null || (aweme3 = videoItemParamsLJJIZ7.getAweme()) == null || (aid = aweme3.getAid()) == null) {
            aid = "";
        }
        pairArr[9] = TuplesKt.to("group_id", aid);
        VideoItemParams videoItemParamsLJJIZ8 = LJJIZ();
        if (videoItemParamsLJJIZ8 != null && (feedParamLJJ = videoItemParamsLJJIZ8.LJJ()) != null) {
            previousPage = feedParamLJJ.getPreviousPage();
        } else {
            previousPage = null;
        }
        pairArr[10] = TuplesKt.to("previous_page", String.valueOf(previousPage));
        pairArr[11] = TuplesKt.to("favorite_entrance", "playlet_video");
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C1694610u5g c1694610u5g = C1694610u5g.LIZIZ;
        C1695900u7l c1695900u7l = (C1695900u7l) this.w.getValue();
        if (c1695900u7l != null && (playletVideoParam = c1695900u7l.a) != null) {
            trackParamsExtra = playletVideoParam.getTrackParamsExtra();
        } else {
            trackParamsExtra = null;
        }
        mapMutableMapOf.putAll(c1694610u5g.LJII(trackParamsExtra));
        if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration() > 0) {
            mapMutableMapOf.put("interact_video_progress", String.valueOf((((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition() * 1.0f) / ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration()));
        }
        VideoItemParams videoItemParamsLJJIZ9 = LJJIZ();
        if (videoItemParamsLJJIZ9 != null) {
            aweme = videoItemParamsLJJIZ9.getAweme();
        } else {
            aweme = null;
        }
        VideoItemParams videoItemParamsLJJIZ10 = LJJIZ();
        if (videoItemParamsLJJIZ10 != null) {
            feedParamLJJ3 = videoItemParamsLJJIZ10.LJJ();
        }
        mapMutableMapOf.putAll(C1691380u0T.LIZIZ(64, aweme, feedParamLJJ3, CeButtonClickType.CLICK, new C1691350u0Q(CeButtonStatus.NONE, CeWatchStatus.FREE, CePaidEntrance.TRY_BUTTON, false), null, "SeriesCollectGuidePresenter", false).LIZIZ());
        VideoItemParams videoItemParamsLJJIZ11 = LJJIZ();
        if (videoItemParamsLJJIZ11 != null && (aweme2 = videoItemParamsLJJIZ11.getAweme()) != null && (aid2 = aweme2.getAid()) != null) {
            str = aid2;
        }
        mapMutableMapOf.put("ce_item_id", str);
        return mapMutableMapOf;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final void N(String btnName) {
        Intrinsics.checkNotNullParameter(btnName, "btnName");
    }

    @Subscribe
    public final void onCollectSeriesEvent(C1696630u8w event) {
        String seriesId;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        VideoItemParams videoItemParamsLJJIZ = LJJIZ();
        if (videoItemParamsLJJIZ != null && (aweme = videoItemParamsLJJIZ.getAweme()) != null) {
            seriesId = aweme.getSeriesId();
        } else {
            seriesId = null;
        }
        if (Intrinsics.areEqual(str, seriesId) && event.LIZIZ == 1) {
            AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS864S0100000_33(this, 908));
        }
    }

    public SeriesCollectGuidePresenter(IFeedBottomBtnAbility ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.q = ability;
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 264));
        this.f11618t = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 265));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 623));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 909));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 910));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).h.observe(fragment, new AObserverS263S0100000_33(this, 157));
        C1698020uBB c1698020uBB = (C1698020uBB) this.v.getValue();
        if (c1698020uBB != null && (mutableLiveData2 = c1698020uBB.a) != null) {
            mutableLiveData2.observe(fragment, new C2281108py(new ALambdaS917S0100000_33(this, 546)));
        }
        C1698020uBB c1698020uBB2 = (C1698020uBB) this.v.getValue();
        if (c1698020uBB2 != null && (mutableLiveData = c1698020uBB2.b) != null) {
            mutableLiveData.observe(fragment, new C2281108py(new ALambdaS917S0100000_33(this, 547)));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS864S0100000_33(this, 905));
        EventBusWrapper.register(this);
    }
}
