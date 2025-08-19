package com.ss.android.ugc.aweme.feed.component;

import X.C08C6;
import X.C1025120cfr;
import X.C1092630eQk;
import X.C1093440eS3;
import X.C1668630tPm;
import X.C1670130tSC;
import X.C1979607iR;
import X.C21629519e6;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceSwitchExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextBaseComponent;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.vm.RevisitAutoPlayViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes28.dex */
public final class FollowUpRevisitComponent extends AutoNextBaseComponent {
    public IPinchViewModel l;

    /* renamed from: m, reason: collision with root package name */
    public RevisitAutoPlayViewModel f9821m;
    public boolean n;
    public final String o;
    public final String p;
    public boolean q;
    public final Lazy r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9822t;
    public final Lazy u;
    public final Lazy v;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FollowUpRevisitComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        RevisitAutoPlayViewModel revisitAutoPlayViewModel;
        QLiveData<Boolean> qLiveDataYk1;
        if (getNullableActivity() != null && (revisitAutoPlayViewModel = this.f9821m) != null && (qLiveDataYk1 = revisitAutoPlayViewModel.Yk1()) != null) {
            qLiveDataYk1.removeObserver((Observer) this.v.getValue());
        }
        EventBusWrapper.unregister(this);
    }

    public final void LJJZ() {
        Aweme aweme;
        IAwemeService iAwemeServiceLJIJI;
        FeedItemFragmentVM feedVM;
        QLiveData<Boolean> qLiveData;
        Boolean value;
        C1668630tPm c1668630tPmLIZ;
        Fragment fragmentP = this.a.getFragmentP();
        if (fragmentP != null && (c1668630tPmLIZ = C08C6.LIZ(fragmentP)) != null && c1668630tPmLIZ.a) {
            return;
        }
        if (Intrinsics.areEqual(getEventType(), "homepage_mediumvideo") && C1092630eQk.LIZ) {
            IPinchViewModel iPinchViewModel = this.l;
            if (iPinchViewModel != null && iPinchViewModel.XA0()) {
                return;
            }
            IPinchViewModel iPinchViewModel2 = this.l;
            if (iPinchViewModel2 != null && iPinchViewModel2.G70()) {
                return;
            }
            IPinchViewModel iPinchViewModel3 = this.l;
            if (iPinchViewModel3 != null && iPinchViewModel3.Eg1()) {
                return;
            }
        }
        if (!this.a.feedViewPagerContext().LJIILIIL()) {
            return;
        }
        DialogShowingManager dialogShowingManager = (DialogShowingManager) this.r.getValue();
        if (dialogShowingManager != null && dialogShowingManager.isAnyDialogShowing(true)) {
            return;
        }
        CommentService.LIZ.getClass();
        if (CommentServiceImpl.LLLL().LJJJ(LJJLIIJ()) || this.a.feedDataContext().getItemCount() - 1 <= LJJLIL()) {
            return;
        }
        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
        if (currentViewHolderP != null && (feedVM = currentViewHolderP.getFeedVM()) != null && (qLiveData = feedVM.R4) != null && (value = qLiveData.getValue()) != null && value.booleanValue()) {
            return;
        }
        IPinchViewModel iPinchViewModel4 = this.l;
        if (iPinchViewModel4 != null && iPinchViewModel4.XA0()) {
            return;
        }
        IPinchViewModel iPinchViewModel5 = this.l;
        if (iPinchViewModel5 != null && iPinchViewModel5.G70()) {
            return;
        }
        int currentPosition = this.a.feedDataContext().getCurrentPosition() + 1;
        IPinchViewModel iPinchViewModel6 = this.l;
        if (iPinchViewModel6 != null && iPinchViewModel6.cB()) {
            List<Aweme> listV3 = this.a.feedDataContext().v3();
            while (currentPosition < listV3.size() && (aweme = listV3.get(currentPosition)) != null && (iAwemeServiceLJIJI = AwemeService.LJIJI()) != null && iAwemeServiceLJIJI.LJ(aweme)) {
                currentPosition++;
            }
        }
        if (currentPosition - 1 != LJJLIL()) {
            if (!this.a.feedViewPagerContext().LJIILJJIL(currentPosition)) {
                return;
            }
            DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "已为你自动跳过付费视频");
            return;
        }
        Lazy lazy = FollowUpPlaybackSequenceSwitchExperiment.LIZ;
        if (FollowUpPlaybackSequenceSwitchExperiment.LIZJ(getEventType(), this.a.getFeedParamP().getTabName()) && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(this.o, 1).getBoolean(this.p, true)) {
            DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "自动连播已开启，长按面板可设置关闭", 48, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(this.o, 1).storeBoolean(this.p, false);
        }
        if (Intrinsics.areEqual(getEventType(), "homepage_mediumvideo") && C1092630eQk.LIZ && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(this.o, 1).getBoolean(this.p, true)) {
            DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "自动连播已开启，长按面板可设置关闭", 48, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(this.o, 1).storeBoolean(this.p, false);
        }
        IPinchViewModel iPinchViewModel7 = this.l;
        if (iPinchViewModel7 != null && iPinchViewModel7.cB()) {
            this.a.feedViewPagerContext().moveViewPagerToNext(false);
        } else {
            this.a.feedViewPagerContext().moveViewPagerToNext(true);
        }
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onAutoPlayEvent(C1670130tSC event) {
        QLiveData<Boolean> qLiveDataYk1;
        QLiveData<Boolean> qLiveDataYk12;
        Intrinsics.checkNotNullParameter(event, "event");
        RevisitAutoPlayViewModel revisitAutoPlayViewModel = this.f9821m;
        if (revisitAutoPlayViewModel == null || (qLiveDataYk12 = revisitAutoPlayViewModel.Yk1()) == null || !Intrinsics.areEqual(Boolean.valueOf(event.LIZ), qLiveDataYk12.getValue())) {
            this.n = true;
            RevisitAutoPlayViewModel revisitAutoPlayViewModel2 = this.f9821m;
            if (revisitAutoPlayViewModel2 != null && (qLiveDataYk1 = revisitAutoPlayViewModel2.Yk1()) != null) {
                qLiveDataYk1.setValue(Boolean.valueOf(event.LIZ));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowUpRevisitComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.o = "repo_revisit_keva";
        this.p = "auto_play_toast_first_time";
        this.q = true;
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 296));
        this.f9822t = LazyKt__LazyJVMKt.lazy(new ALambdaS558S0200000_33(this, feedContext, 23));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS558S0200000_33(this, feedContext, 24));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 295));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextBaseComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        C1025120cfr c1025120cfr;
        QLiveData<String> qLiveData;
        QLiveData<String> qLiveData2;
        VideoItemParams videoItemParams;
        super.onPageSelected(i);
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        FeedItemFragmentVM feedVM = null;
        if (currentViewHolder != null && (videoItemParams = currentViewHolder.getVideoItemParams()) != null) {
            c1025120cfr = videoItemParams.feedItemFragment;
        } else {
            c1025120cfr = null;
        }
        IFeedViewHolder currentViewHolder2 = getCurrentViewHolder();
        if (currentViewHolder2 != null) {
            feedVM = currentViewHolder2.getFeedVM();
        }
        if (c1025120cfr != null) {
            if (C21629519e6.LJJJJI(getCurrentAweme())) {
                if (feedVM != null && (qLiveData2 = feedVM.P3) != null) {
                    qLiveData2.observe(c1025120cfr, (Observer) this.u.getValue());
                    return;
                }
                return;
            }
            if (feedVM == null || (qLiveData = feedVM.p) == null) {
                return;
            }
            qLiveData.observe(c1025120cfr, (Observer) this.f9822t.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        RevisitAutoPlayViewModel revisitAutoPlayViewModel;
        QLiveData<Boolean> qLiveDataYk1;
        this.l = FeedPinchService.INSTANCE.getPinchViewModel(getNullableActivity(), getEventType());
        if (FollowUpPlaybackSequenceSwitchExperiment.LIZ() || C1092630eQk.LIZ) {
            this.f9821m = C1093440eS3.LIZ(getNullableActivity());
            FragmentActivity nullableActivity = getNullableActivity();
            if (nullableActivity != null && (revisitAutoPlayViewModel = this.f9821m) != null && (qLiveDataYk1 = revisitAutoPlayViewModel.Yk1()) != null) {
                qLiveDataYk1.observe(nullableActivity, (Observer) this.v.getValue());
            }
        }
        EventBusWrapper.register(this);
        VerticalViewPager verticalViewPagerLJFF = this.a.feedViewPagerContext().LJFF();
        if ((verticalViewPagerLJFF instanceof VerticalViewPager) && verticalViewPagerLJFF != null) {
            verticalViewPagerLJFF.LJIIIZ(new C1979607iR() { // from class: X.0tSD
                @Override // X.C1979607iR, X.InterfaceC2287261EXx
                public final void onCurrentPageDataChanged() {
                    String str;
                    String aid;
                    Aweme currentAweme;
                    String aid2;
                    String str2;
                    Aweme currentAweme2;
                    FeedParam feedParamP = this.a.a.getFeedParamP();
                    HashMap<String, String> extra = feedParamP.getExtra();
                    String aid3 = null;
                    if (extra != null) {
                        str = extra.get("ml_channel_enter_aid");
                    } else {
                        str = null;
                    }
                    Aweme currentAweme3 = this.a.getCurrentAweme();
                    if (currentAweme3 != null) {
                        aid = currentAweme3.getAid();
                    } else {
                        aid = null;
                    }
                    if (!Intrinsics.areEqual(str, aid)) {
                        String aid4 = feedParamP.getAid();
                        Aweme currentAweme4 = this.a.getCurrentAweme();
                        if (currentAweme4 != null) {
                            aid2 = currentAweme4.getAid();
                        } else {
                            aid2 = null;
                        }
                        if (!Intrinsics.areEqual(aid4, aid2)) {
                            HashMap<String, String> logExtra = feedParamP.getLogExtra();
                            Intrinsics.checkNotNullExpressionValue(logExtra, "getLogExtra(...)");
                            String str3 = "slide";
                            if (this.a.s) {
                                str2 = "slide";
                            } else {
                                str2 = "auto";
                            }
                            logExtra.put("play_method", str2);
                            this.a.getEventType();
                            this.a.a.getFeedParamP().getTabName();
                            if (C1093170eRc.LIZIZ() && (currentAweme2 = this.a.getCurrentAweme()) != null && currentAweme2.getAid() != null) {
                                HashMap<String, String> logExtra2 = feedParamP.getLogExtra();
                                Intrinsics.checkNotNullExpressionValue(logExtra2, "getLogExtra(...)");
                                StringBuilder sb = StringBuilderCache.get();
                                Aweme currentAweme5 = this.a.getCurrentAweme();
                                if (currentAweme5 != null) {
                                    aid3 = currentAweme5.getAid();
                                }
                                sb.append(aid3);
                                sb.append("#play_method");
                                String strRelease = StringBuilderCache.release(sb);
                                if (!this.a.s) {
                                    str3 = "auto";
                                }
                                logExtra2.put(strRelease, str3);
                                return;
                            }
                            return;
                        }
                    }
                    HashMap<String, String> logExtra3 = feedParamP.getLogExtra();
                    Intrinsics.checkNotNullExpressionValue(logExtra3, "getLogExtra(...)");
                    logExtra3.put("play_method", "click");
                    this.a.getEventType();
                    this.a.a.getFeedParamP().getTabName();
                    if (!C1093170eRc.LIZIZ() || (currentAweme = this.a.getCurrentAweme()) == null || currentAweme.getAid() == null) {
                        return;
                    }
                    HashMap<String, String> logExtra4 = feedParamP.getLogExtra();
                    Intrinsics.checkNotNullExpressionValue(logExtra4, "getLogExtra(...)");
                    StringBuilder sb2 = StringBuilderCache.get();
                    Aweme currentAweme6 = this.a.getCurrentAweme();
                    if (currentAweme6 != null) {
                        aid3 = currentAweme6.getAid();
                    }
                    sb2.append(aid3);
                    sb2.append("#play_method");
                    logExtra4.put(StringBuilderCache.release(sb2), "click");
                }

                @Override // X.C1979607iR, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                    if (i != 0) {
                        if (i == 1) {
                            this.a.s = true;
                            return;
                        }
                        return;
                    }
                    this.a.s = false;
                }
            });
        }
    }
}
