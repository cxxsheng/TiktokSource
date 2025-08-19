package com.ss.android.ugc.aweme.playlet.pocket;

import X.AnonymousClass0997;
import X.C03O8;
import X.C0CV0;
import X.C0LUT;
import X.C1044620dBJ;
import X.C1140280ffb;
import X.C1692870u2s;
import X.C1693090u3E;
import X.C1693260u3V;
import X.C1694610u5g;
import X.C1694940u6D;
import X.C1694970u6G;
import X.C1695090u6S;
import X.C1696710u94;
import X.C1696850u9I;
import X.C1697090u9g;
import X.C1697820uAr;
import X.C1697950uB4;
import X.C1697960uB5;
import X.C1698010uBA;
import X.C1698070uBG;
import X.C1698200uBT;
import X.C1698350uBi;
import X.C1698990uCk;
import X.C421740GYv;
import X.C537001wL;
import X.C555120Lj9;
import X.C857520Xdj;
import X.InterfaceC1696780u9B;
import X.InterfaceC1696860u9J;
import X.InterfaceC1698100uBJ;
import X.InterfaceC1698120uBL;
import X.InterfaceC1698140uBN;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.GoldBoosterKtxKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.detail.pocket.AbsPocketComponent;
import com.ss.android.ugc.aweme.detail.pocket.PocketDialogShowType;
import com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog;
import com.ss.android.ugc.aweme.entertainment.ab.MobExp;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.payment.adcharge.PlayletGoldTaskViewModel;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance;
import com.ss.android.ugc.aweme.payment.mix.IMixPaymentTagService;
import com.ss.android.ugc.aweme.payment.mix.PaymentContentType;
import com.ss.android.ugc.aweme.playlet.collect_guide.SeriesButtonColor;
import com.ss.android.ugc.aweme.playlet.common.SeriesTabEnum;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesCollectGuideExperiment;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesDialogShowSetting;
import com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesPocketDialog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ChargeStrategyStruct;
import com.ss.ugc.aweme.EntButtonInfo;
import com.ss.ugc.aweme.EntVIPDataStruct;
import com.ss.ugc.aweme.MixChargeStruct;
import com.ss.ugc.aweme.SeriesInteractive;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import com.ss.ugc.aweme.SeriesUIConfig;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS80S0110000_9;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class SeriesPocketDialog extends PocketVideoListDialog<SeriesFlowDataSet, SeriesViewModel> implements LifecycleEventObserver, InterfaceC1698100uBJ {
    public static final C1696710u94 Companion = new Object() { // from class: X.0u94
    };
    public int countDownTimes;
    public Aweme currentAweme;
    public PocketDialogShowType dialogShowType;
    public boolean hasLableMeasured;
    public boolean hasMobCollectButtonShow;
    public SeriesDialogTwoLineHeader header;
    public C1698350uBi mCollectButton;
    public SeriesStructV2 mSeriesInfo;
    public String mUniqueId;
    public boolean needToMob;
    public FragmentActivity outerActivity;
    public FeedParam param;
    public DuxTextView payCollectionButton;
    public DuxTextView payCollectionLabel;
    public DuxTextView payCouponLabel;
    public Runnable pendingAddRunnable;
    public Aweme previousAweme;
    public PlayletVideoParam seriesParam;
    public Function0<? extends VideoItemParams> videoItemParamsGetter;
    public final JsEventSubscriber jsEventSubscriber = new JsEventSubscriber() { // from class: X.0uB3
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) throws Resources.NotFoundException {
            String string;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            if (Intrinsics.areEqual(jsEvent.getEventName(), "seriesPanel.changeTab")) {
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    string = params.getString("tab");
                } else {
                    string = null;
                }
                Iterator<C1698010uBA> it = this.a.getPagerAdapter().a.iterator();
                int i = 0;
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().LIZJ.getValue(), string)) {
                        if (i > 0) {
                            this.a.getViewPager().setCurrentItem(i, false);
                            return;
                        }
                        return;
                    }
                    i++;
                }
            }
        }
    };
    public final Lazy seriesDialogScale$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 951));
    public boolean isFirstUpdate = true;
    public int bottomSheetState = 4;
    public final C1698070uBG relatedRegister = new C1698070uBG();
    public long refreshTime = -1;

    @Override // X.InterfaceC1698100uBJ
    public void collectSeries(int i, String str, int i2) {
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog
    public int getBottomViewLayoutId() {
        return R.layout.__res_0x7f0d2843;
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog
    public int getCenterListLayoutId() {
        return R.layout.__res_0x7f0d284b;
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog, X.InterfaceC1696870u9K
    public Fragment getPocketFragment() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog, X.InterfaceC1696870u9K
    public String getPocketLabel() {
        return "series";
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog
    public String getTAG() {
        return "SeriesPocketDialog";
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog
    public int getTopViewLayoutId() {
        return R.layout.__res_0x7f0d2844;
    }

    public final void onRefresh() {
    }

    @Override // X.InterfaceC1698100uBJ
    public void switchEpisode(Aweme aweme) {
    }

    @Override // X.InterfaceC1698100uBJ
    public void dismissDialog() {
        dismissAllowingStateLoss();
    }

    public final int getBottomSheetState() {
        return this.bottomSheetState;
    }

    public final int getCountDownTimes() {
        return this.countDownTimes;
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog, X.InterfaceC1696870u9K
    public Aweme getCurrentAwemePlaying() {
        return this.currentAweme;
    }

    public final FragmentActivity getOuterActivity() {
        return this.outerActivity;
    }

    public final long getRefreshTime() {
        return this.refreshTime;
    }

    public final Function0<VideoItemParams> getVideoItemParamsGetter() {
        return this.videoItemParamsGetter;
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog
    public InterfaceC1696860u9J<Aweme, SeriesFlowDataSet, SeriesViewModel> getPocketComponentFactory() {
        return new C1696850u9I();
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog, X.InterfaceC1696870u9K
    public Context getPocketContext() {
        return getContext();
    }

    private final SeriesDialogScale getSeriesDialogScale() {
        return (SeriesDialogScale) this.seriesDialogScale$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog, X.InterfaceC1696870u9K
    public FragmentActivity getPocketActivity() {
        FragmentActivity fragmentActivity = this.outerActivity;
        if (fragmentActivity == null) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            return fragmentActivityRequireActivity;
        }
        return fragmentActivity;
    }

    public final String getPreviousPage() {
        FeedParam feedParam = this.param;
        if (feedParam != null) {
            return feedParam.getPreviousPage();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog
    public int getRootViewLayoutId() {
        if (C0LUT.LIZ) {
            return R.layout.__res_0x7f0d284d;
        }
        return R.layout.__res_0x7f0d284c;
    }

    public final String getSeriesId() {
        String str;
        SeriesStructV2 seriesStructV2 = this.mSeriesInfo;
        if (seriesStructV2 == null || (str = seriesStructV2.seriesId) == null) {
            return "";
        }
        return str;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        SeriesDialogScale seriesDialogScale = getSeriesDialogScale();
        if (seriesDialogScale != null) {
            seriesDialogScale.LIZ(getDialog());
        }
        super.dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        SeriesDialogScale seriesDialogScale = getSeriesDialogScale();
        if (seriesDialogScale != null) {
            seriesDialogScale.LIZ(getDialog());
        }
        super.dismissAllowingStateLoss();
    }

    public final Aweme getCurrentAwemePlayingWithoutAd() {
        Aweme aweme = this.currentAweme;
        if (aweme != null && aweme.isAd()) {
            return this.previousAweme;
        }
        return this.currentAweme;
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog, X.InterfaceC1696870u9K
    public SeriesViewModel getViewModel() {
        C857520Xdj c857520Xdj = C857520Xdj.LIZ;
        FragmentActivity pocketActivity = getPocketActivity();
        boolean zIsShareViewModel = isShareViewModel();
        c857520Xdj.getClass();
        return (SeriesViewModel) C857520Xdj.LJ(pocketActivity, null, zIsShareViewModel).get(SeriesViewModel.class);
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog
    public boolean isShareViewModel() {
        String previousPage;
        FeedParam feedParam = this.param;
        if (feedParam != null) {
            previousPage = feedParam.getPreviousPage();
        } else {
            previousPage = null;
        }
        return TextUtils.equals(previousPage, "playlet_detail");
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        EventBusWrapper.unregister(this);
        super.onDestroyView();
        C1697960uB5 c1697960uB5 = this.relatedRegister.LIZIZ;
        if (c1697960uB5 != null) {
            EventCenter.unregisterJsEventSubscriber("openPlatform.openAwemeInnerFeed", c1697960uB5);
        }
        EventCenter.unregisterJsEventSubscriber("seriesPanel.changeTab", this.jsEventSubscriber);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        String eventType;
        super.onResume();
        PlayletVideoParam playletVideoParam = this.seriesParam;
        if (playletVideoParam != null) {
            eventType = playletVideoParam.getEventType();
        } else {
            eventType = null;
        }
        C1698200uBT.LIZJ(eventType, this.currentAweme, this.dialogShowType);
        updateVisibleItemPosition();
    }

    private final PlayletGoldTaskViewModel getGoldTaskViewModel() {
        try {
            C857520Xdj c857520Xdj = C857520Xdj.LIZ;
            FragmentActivity pocketActivity = getPocketActivity();
            c857520Xdj.getClass();
            return (PlayletGoldTaskViewModel) C857520Xdj.LJ(pocketActivity, null, false).get(PlayletGoldTaskViewModel.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.poc.ser12", "ggoltavmod", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SeriesPocketDialog getGoldTaskViewModel error:");
            sb.append(e.getMessage());
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
            return null;
        }
    }

    private final void initArguments() {
        FeedParam feedParam;
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("feed_param");
            PlayletVideoParam playletVideoParam = null;
            if (serializable instanceof FeedParam) {
                feedParam = (FeedParam) serializable;
            } else {
                feedParam = null;
            }
            this.param = feedParam;
            Serializable serializable2 = arguments.getSerializable("playlet_video_list_params");
            if (serializable2 instanceof PlayletVideoParam) {
                playletVideoParam = (PlayletVideoParam) serializable2;
            }
            this.seriesParam = playletVideoParam;
            getViewModel().L0 = this.seriesParam;
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog
    public void initView() {
        SeriesInteractive seriesInteractive;
        super.initView();
        C1698070uBG c1698070uBG = this.relatedRegister;
        c1698070uBG.getClass();
        c1698070uBG.LIZ = this;
        SeriesStructV2 value = getViewModel().W.getValue();
        boolean z = false;
        if (value != null && (seriesInteractive = value.seriesInteractive) != null && seriesInteractive.enableConfig) {
            z = true;
        }
        getViewModel().I.observe(getPocketActivity(), new C421740GYv(new ALambdaS80S0110000_9(this, z, 12)));
    }

    public final void resetScale() {
        Unit unit;
        SeriesDialogScale seriesDialogScale = getSeriesDialogScale();
        if (seriesDialogScale != null) {
            try {
                OnShowHeightChangeListener onShowHeightChangeListener = seriesDialogScale.LIZ;
                if (onShowHeightChangeListener != null) {
                    onShowHeightChangeListener.onShowHeightChange(0.0f, seriesDialogScale.LIZIZ);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.poc.ser22", "res6sca1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final void pagerLanding() {
        List<C1698010uBA> list;
        Integer numValueOf;
        int iIntValue;
        PagerAdapter adapter;
        List<C1698010uBA> list2;
        if (!getViewModel().Vl1()) {
            C1697950uB4 pagerAdapter = getPagerAdapter();
            if (pagerAdapter != null && (list2 = pagerAdapter.a) != null) {
                Iterator<C1698010uBA> it = list2.iterator();
                int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        if (it.next().LIZJ == SeriesTabEnum.PLAYLET_RELATIVE) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
                numValueOf = Integer.valueOf(i);
            } else {
                return;
            }
        } else {
            C1697950uB4 pagerAdapter2 = getPagerAdapter();
            if (pagerAdapter2 != null && (list = pagerAdapter2.a) != null) {
                Iterator<C1698010uBA> it2 = list.iterator();
                int i2 = 0;
                while (true) {
                    if (it2.hasNext()) {
                        if (it2.next().LIZJ == SeriesTabEnum.SELECT_EPISODE) {
                            break;
                        } else {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                numValueOf = Integer.valueOf(i2);
            } else {
                return;
            }
        }
        if (numValueOf != null && (iIntValue = numValueOf.intValue()) >= 0 && (adapter = getViewPager().getAdapter()) != null && iIntValue < adapter.getCount()) {
            getViewPager().setCurrentItem(iIntValue);
        }
    }

    private final void showSeriesCollectButtonEvent() {
        String eventType;
        int type;
        Long lValueOf;
        String eventType2;
        String seriesId;
        String authorId;
        String aid;
        String previousPage;
        SeriesStatsStruct seriesStatsStruct;
        FeedParam feedParam = this.param;
        if (feedParam == null || (eventType = feedParam.getEventType()) == null) {
            eventType = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (SeriesCollectGuideExperiment.LIZ().LIZIZ() > 0) {
            type = SeriesButtonColor.LIGHT_TO_RED_COLOR.getType();
        } else {
            type = SeriesButtonColor.LIGHT_COLOR.getType();
        }
        eventMapBuilderNewBuilder.appendParam("color", type);
        SeriesStructV2 seriesStructV2 = this.mSeriesInfo;
        String enterMethod = null;
        if (seriesStructV2 != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
            lValueOf = Long.valueOf(seriesStatsStruct.currentEpisode);
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("current_episode", lValueOf);
        eventMapBuilderNewBuilder.appendParam("occur_second_before_finish", SeriesCollectGuideExperiment.LIZ().LIZ());
        PlayletVideoParam playletVideoParam = this.seriesParam;
        if (playletVideoParam != null) {
            eventType2 = playletVideoParam.getEventType();
        } else {
            eventType2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType2);
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_favourite_playlet_icon");
        PlayletVideoParam playletVideoParam2 = this.seriesParam;
        if (playletVideoParam2 != null) {
            seriesId = playletVideoParam2.getSeriesId();
        } else {
            seriesId = null;
        }
        eventMapBuilderNewBuilder.appendParam("playlet_id", seriesId);
        FeedParam feedParam2 = this.param;
        if (feedParam2 != null) {
            authorId = feedParam2.getAuthorId();
        } else {
            authorId = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorId);
        FeedParam feedParam3 = this.param;
        if (feedParam3 != null) {
            aid = feedParam3.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        PlayletVideoParam playletVideoParam3 = this.seriesParam;
        if (playletVideoParam3 != null) {
            previousPage = playletVideoParam3.getPreviousPage();
        } else {
            previousPage = null;
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        PlayletVideoParam playletVideoParam4 = this.seriesParam;
        if (playletVideoParam4 != null) {
            enterMethod = playletVideoParam4.getEnterMethod();
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        C1697090u9g.LJIILJJIL(eventType, "favourite_playlet_button_show", eventMapBuilderNewBuilder.builder(), this.currentAweme, null);
    }

    private final void updateVisibleItemPosition() {
        RecyclerView.LayoutManager layoutManager;
        LinearLayoutManager linearLayoutManager;
        RecyclerView.LayoutManager layoutManager2;
        LinearLayoutManager linearLayoutManager2;
        int iFindLastVisibleItemPosition;
        RecyclerView.Adapter adapter;
        List list;
        String aid;
        BaseAdapter baseAdapter;
        FpsRecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            FpsRecyclerView recyclerView2 = getRecyclerView();
            if (recyclerView2 != null) {
                layoutManager2 = recyclerView2.getLayoutManager();
            } else {
                layoutManager2 = null;
            }
            if ((layoutManager2 instanceof LinearLayoutManager) && (linearLayoutManager2 = (LinearLayoutManager) layoutManager2) != null && iFindFirstVisibleItemPosition < (iFindLastVisibleItemPosition = linearLayoutManager2.findLastVisibleItemPosition())) {
                if (C1698200uBT.LIZIZ.getFirst().intValue() != iFindFirstVisibleItemPosition || C1698200uBT.LIZIZ.getSecond().intValue() != iFindLastVisibleItemPosition) {
                    C1698200uBT.LIZIZ = new Pair<>(Integer.valueOf(iFindFirstVisibleItemPosition), Integer.valueOf(iFindLastVisibleItemPosition));
                    FpsRecyclerView recyclerView3 = getRecyclerView();
                    if (recyclerView3 != null) {
                        adapter = recyclerView3.getAdapter();
                    } else {
                        adapter = null;
                    }
                    if ((adapter instanceof C1697820uAr) && (baseAdapter = (BaseAdapter) adapter) != null) {
                        list = baseAdapter.mItems;
                    } else {
                        list = null;
                    }
                    if (iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
                        return;
                    }
                    while (true) {
                        if (list != null && iFindFirstVisibleItemPosition > 0 && iFindFirstVisibleItemPosition <= list.size()) {
                            HashSet<String> hashSet = C1698200uBT.LIZ;
                            Aweme aweme = (Aweme) list.get(iFindFirstVisibleItemPosition - 1);
                            if (aweme != null) {
                                aid = aweme.getAid();
                            } else {
                                aid = null;
                            }
                            hashSet.add(aid);
                        }
                        if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                            iFindFirstVisibleItemPosition++;
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog
    public HashMap<String, String> getLogParam() {
        Object obj;
        FeedParam feedParam;
        String str;
        String previousPage;
        HashMap<String, String> map;
        Bundle arguments = getArguments();
        String previousPage2 = null;
        if (arguments != null) {
            obj = arguments.get("feed_param");
        } else {
            obj = null;
        }
        if (obj instanceof FeedParam) {
            feedParam = (FeedParam) obj;
        } else {
            feedParam = null;
        }
        PlayletCenterSourceHolder.INSTANCE.getClass();
        HashMap mapLIZIZ = PlayletCenterSourceHolder.LIZIZ();
        if (mapLIZIZ != null) {
            str = (String) mapLIZIZ.get("first_page");
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            if (feedParam != null) {
                previousPage2 = feedParam.getPreviousPage();
            }
            str = previousPage2;
        }
        try {
            HashMap<String, String> map2 = new HashMap<>();
            map2.put("enter_from", "playlet");
            if (feedParam == null || (previousPage = feedParam.getPreviousPage()) == null) {
                previousPage = "";
            }
            map2.put("previous_page", previousPage);
            if (str == null) {
                str = "";
            }
            map2.put("first_page", str);
            map2.put("enter_entrance", "select_panel_recommend");
            map2.put("first_page_openway", "select_panel_recommend");
            if (feedParam != null && (map = feedParam.logExtra) != null) {
                map2.putAll(map);
                return map2;
            }
            return map2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.poc.ser12", "glpar", "java/lang/Exception", ProfileManager.VERSION);
            return new HashMap<>();
        }
    }

    private final void mobCollectButtonShow() {
        String eventType;
        String fromGroupId;
        Long lValueOf;
        String eventType2;
        String seriesId;
        String seriesId2;
        String authorUid;
        String aid;
        String previousPage;
        String trackParamsExtra;
        String str;
        SeriesStructV2 seriesStructV2;
        SeriesStatsStruct seriesStatsStruct;
        FeedParam feedParam = this.param;
        if (feedParam == null || (eventType = feedParam.getEventType()) == null) {
            eventType = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        FeedParam feedParam2 = this.param;
        String seriesTabInsertType = null;
        if (feedParam2 != null) {
            fromGroupId = feedParam2.getFromGroupId();
        } else {
            fromGroupId = null;
        }
        C1044620dBJ.LIZ("from_group_id", fromGroupId, eventMapBuilderNewBuilder);
        Aweme aweme = this.currentAweme;
        if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
            lValueOf = Long.valueOf(seriesStatsStruct.currentEpisode);
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("current_episode", lValueOf);
        FeedParam feedParam3 = this.param;
        if (feedParam3 != null) {
            eventType2 = feedParam3.getEventType();
        } else {
            eventType2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType2);
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_favourite_playlet_icon");
        Aweme aweme2 = this.currentAweme;
        if (aweme2 != null) {
            seriesId = aweme2.getSeriesId();
        } else {
            seriesId = null;
        }
        eventMapBuilderNewBuilder.appendParam("playlet_id", seriesId);
        Aweme aweme3 = this.currentAweme;
        if (aweme3 != null) {
            seriesId2 = aweme3.getSeriesId();
        } else {
            seriesId2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("ce_content_id", seriesId2);
        Aweme aweme4 = this.currentAweme;
        if (aweme4 != null) {
            authorUid = aweme4.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        Aweme aweme5 = this.currentAweme;
        if (aweme5 != null) {
            aid = aweme5.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        FeedParam feedParam4 = this.param;
        if (feedParam4 != null) {
            previousPage = feedParam4.getPreviousPage();
        } else {
            previousPage = null;
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        eventMapBuilderNewBuilder.appendParam("favorite_entrance", "video_list");
        C1694610u5g c1694610u5g = C1694610u5g.LIZIZ;
        eventMapBuilderNewBuilder.appendParam(c1694610u5g.LJIIJ(this.currentAweme, null));
        PlayletVideoParam playletVideoParam = this.seriesParam;
        if (playletVideoParam != null) {
            trackParamsExtra = playletVideoParam.getTrackParamsExtra();
        } else {
            trackParamsExtra = null;
        }
        eventMapBuilderNewBuilder.appendParam(c1694610u5g.LJII(trackParamsExtra));
        PlayletCenterSourceHolder.INSTANCE.getClass();
        HashMap mapLIZIZ = PlayletCenterSourceHolder.LIZIZ();
        if (mapLIZIZ != null && (str = (String) mapLIZIZ.get("first_page")) != null && StringExtKt.isNotNullOrEmpty(str)) {
            Aweme aweme6 = this.currentAweme;
            if (aweme6 != null) {
                seriesTabInsertType = aweme6.getSeriesTabInsertType();
            }
            if (!TextUtils.isEmpty(seriesTabInsertType)) {
                eventMapBuilderNewBuilder.appendParam("barge_in_type", seriesTabInsertType);
                eventMapBuilderNewBuilder.appendParam("is_barge_in_playlet", ProfileManager.VERSION);
            }
        }
        C1697090u9g.LJIILJJIL(eventType, "favourite_playlet_show", eventMapBuilderNewBuilder.builder(), this.currentAweme, null);
        showSeriesCollectButtonEvent();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog, X.InterfaceC1698630uCA
    public void onScrolled(int i) {
        updateVisibleItemPosition();
    }

    public final void setBottomSheetState(int i) {
        this.bottomSheetState = i;
    }

    public final void setCountDownTimes(int i) {
        this.countDownTimes = i;
    }

    public final void setOuterActivity(FragmentActivity fragmentActivity) {
        this.outerActivity = fragmentActivity;
    }

    public final void setRefreshTime(long j) {
        this.refreshTime = j;
    }

    public final void setVideoItemParamsGetter(Function0<? extends VideoItemParams> function0) {
        this.videoItemParamsGetter = function0;
    }

    public final void updatePreviousAweme(Aweme aweme) {
        this.previousAweme = aweme;
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initArguments();
        EventCenter.registerJsEventSubscriber("seriesPanel.changeTab", this.jsEventSubscriber);
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog
    public void initTopView(View view) {
        if (!isAdded() || view == null) {
            return;
        }
        this.header = new SeriesDialogTwoLineHeader(view);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        SeriesDialogScale seriesDialogScale = getSeriesDialogScale();
        if (seriesDialogScale != null) {
            seriesDialogScale.LIZ(getDialog());
        }
        super.onCancel(dialog);
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog, X.InterfaceC1696360u8V
    public void updateCurrentAweme(Aweme aweme) {
        SeriesDialogScale seriesDialogScale;
        this.currentAweme = aweme;
        if (aweme != null) {
            updatePayButton(aweme.seriesInfo);
        }
        if (isAdded() && (seriesDialogScale = getSeriesDialogScale()) != null) {
            seriesDialogScale.LJFF(getDialog(), this.videoItemParamsGetter);
        }
    }

    private final void measureLabelWidth(TextView textView) {
        Paint paint = new Paint();
        paint.setTextSize(textView.getTextSize());
        paint.setTypeface(textView.getTypeface());
        textView.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(paint.measureText(" 00:00:00后优惠券失效 ")) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.hasLableMeasured = true;
    }

    @Subscribe
    public final void onSeriesPocketDialogHideEvent(C0CV0 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!TextUtils.isEmpty(this.mUniqueId) && TextUtils.equals(this.mUniqueId, event.LIZ)) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 949));
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog, X.InterfaceC1698630uCA
    public void scrollStateIdle(String status) {
        String str;
        Intrinsics.checkNotNullParameter(status, "status");
        SeriesStructV2 seriesStructV2 = this.mSeriesInfo;
        if (seriesStructV2 != null) {
            str = seriesStructV2.seriesId;
        } else {
            str = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "playlet");
        eventMapBuilderNewBuilder.appendParam("page_type", "simple");
        eventMapBuilderNewBuilder.appendParam("playlet_id", str);
        eventMapBuilderNewBuilder.appendParam("direction", status);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("slide_video_list", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.PlayletMonitorUtil", "com.ss.android.ugc.aweme.playlet.PlayletMonitorUtil", "slidePlayletDetailPlayList", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final void updateCollectionButton(String str) {
        if (!isAdded()) {
            return;
        }
        SeriesStructV2 seriesStructV2 = this.mSeriesInfo;
        C1698350uBi c1698350uBi = this.mCollectButton;
        if (c1698350uBi != null) {
            c1698350uBi.u = this.currentAweme;
            if (str == null) {
                str = "";
            }
            c1698350uBi.LIZ(seriesStructV2);
            c1698350uBi.f3654t = str;
        }
        View mBottomView = getMBottomView();
        if (mBottomView != null) {
            mBottomView.setVisibility(0);
        }
        View mBottomView2 = getMBottomView();
        if (mBottomView2 != null && ViewExtensionsKt.isVisibile(mBottomView2) && !this.hasMobCollectButtonShow) {
            mobCollectButtonShow();
            this.hasMobCollectButtonShow = true;
        }
    }

    public final void updateSeriesInfoToLynx(SeriesStructV2 seriesStructV2) {
        AnnieXLynxView annieXLynxView;
        for (C1698010uBA c1698010uBA : getViewPages()) {
            if (c1698010uBA.LIZJ == SeriesTabEnum.PROFILE) {
                View view = c1698010uBA.LIZIZ;
                if ((view instanceof AnnieXLynxView) && (annieXLynxView = (AnnieXLynxView) view) != null) {
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SeriesPocketDialog$updateSeriesInfoToLynx$1$1$1(seriesStructV2, annieXLynxView, null), 2, null);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog
    public String appendSchema(String str) {
        String value;
        if (str == null) {
            return "";
        }
        Aweme aweme = this.currentAweme;
        if (aweme == null || (value = aweme.getSeriesId()) == null) {
            value = getViewModel().V.getValue();
        }
        String strLIZ = IMExtKt.LIZ(IMExtKt.LIZ(str, "series_id", value), "theme", "dark");
        Integer value2 = getViewModel().G.getValue();
        Integer num = value2;
        if (num != null && num.intValue() == 1008611) {
            value2 = null;
        }
        Integer num2 = value2;
        if (num2 != null) {
            IMExtKt.LIZ(strLIZ, "active_relative_aweme_tag", String.valueOf(num2.intValue()));
        }
        return strLIZ;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        String previousPage;
        String fromGroupId;
        HashMap<String, String> playletCenterSourceLogParams;
        String strLIZJ;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        this.isFirstUpdate = true;
        SeriesStructV2 seriesStructV2 = this.mSeriesInfo;
        String value = getViewModel().u.getValue();
        FeedParam feedParam = this.param;
        String trackParamsExtra = null;
        if (feedParam != null) {
            previousPage = feedParam.getPreviousPage();
        } else {
            previousPage = null;
        }
        FeedParam feedParam2 = this.param;
        if (feedParam2 != null) {
            fromGroupId = feedParam2.getFromGroupId();
        } else {
            fromGroupId = null;
        }
        PlayletVideoParam playletVideoParam = this.seriesParam;
        if (playletVideoParam != null) {
            playletCenterSourceLogParams = playletVideoParam.getPlayletCenterSourceLogParams();
        } else {
            playletCenterSourceLogParams = null;
        }
        C1694610u5g c1694610u5g = C1694610u5g.LIZIZ;
        Map<String, String> mapLJIIJ = c1694610u5g.LJIIJ(this.currentAweme, null);
        PlayletVideoParam playletVideoParam2 = this.seriesParam;
        if (playletVideoParam2 != null) {
            trackParamsExtra = playletVideoParam2.getTrackParamsExtra();
        }
        Map<String, String> mapLJII = c1694610u5g.LJII(trackParamsExtra);
        C03O8 c03o8 = new C03O8();
        c03o8.LIZ(new C1692870u2s(this.currentAweme, "episodeDialogShowEvent"));
        Map<String, String> mapLIZIZ = c03o8.LIZIZ();
        SeriesDialogTwoLineHeader seriesDialogTwoLineHeader = this.header;
        if (seriesDialogTwoLineHeader == null || (strLIZJ = seriesDialogTwoLineHeader.LIZJ()) == null) {
            strLIZJ = "";
        }
        mapLIZIZ.put("category_name", strLIZJ);
        C1695090u6S.LIZJ(false, seriesStructV2, value, previousPage, fromGroupId, playletCenterSourceLogParams, mapLJIIJ, mapLJII, mapLIZIZ, this.currentAweme);
        this.hasMobCollectButtonShow = false;
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog
    public void initBottomView(View view) {
        DuxTextView duxTextView;
        DuxTextView duxTextView2;
        DuxTextView duxTextView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        CheckableImageView checkableImageView;
        DuxTextView duxTextView4;
        String enterMethod;
        String previousPage;
        String eventType;
        Lifecycle lifecycle;
        if (!isAdded()) {
            return;
        }
        String fromGroupId = null;
        if (view != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s5z);
        } else {
            duxTextView = null;
        }
        this.payCollectionButton = duxTextView;
        if (view != null) {
            duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s52);
        } else {
            duxTextView2 = null;
        }
        this.payCollectionLabel = duxTextView2;
        if (view != null) {
            duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s53);
        } else {
            duxTextView3 = null;
        }
        this.payCouponLabel = duxTextView3;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4r_res_0x7f0a0522);
            checkableImageView = (CheckableImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mrv);
            duxTextView4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1yn_res_0x7f0ab5a2);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            checkableImageView = null;
            duxTextView4 = null;
        }
        PlayletVideoParam playletVideoParam = this.seriesParam;
        if (playletVideoParam == null || (enterMethod = playletVideoParam.getEnterMethod()) == null) {
            enterMethod = "outer";
        }
        FeedParam feedParam = this.param;
        if (feedParam != null) {
            previousPage = feedParam.getPreviousPage();
        } else {
            previousPage = null;
        }
        FeedParam feedParam2 = this.param;
        if (feedParam2 != null) {
            eventType = feedParam2.getEventType();
        } else {
            eventType = null;
        }
        PlayletVideoParam playletVideoParam2 = this.seriesParam;
        FeedParam feedParam3 = this.param;
        if (feedParam3 != null) {
            fromGroupId = feedParam3.getFromGroupId();
        }
        this.mCollectButton = new C1698350uBi(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, checkableImageView, duxTextView4, enterMethod, previousPage, null, true, false, eventType, playletVideoParam2, fromGroupId, getActivity(), "video_list", new ALambdaS864S0100000_33(this, 948), 512);
        FragmentActivity activity = getActivity();
        if (activity != null && (lifecycle = activity.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        updateCollectionButton("");
    }

    public final void updatePayButton(SeriesStructV2 seriesStructV2) {
        boolean z;
        String logExtra;
        String trackParamsExtra;
        String anchorLogExtra;
        String seriesId;
        String uid;
        String eventType;
        String previousPage;
        String fromGroupId;
        EntButtonInfo entButtonInfo;
        String aid;
        String str;
        AnonymousClass0997 anonymousClass0997;
        String previousPage2;
        Aweme aweme;
        SeriesStructV2 seriesStructV22;
        Aweme aweme2;
        SeriesStructV2 seriesStructV23;
        MixChargeStruct mixChargeStruct;
        DuxTextView duxTextView;
        MixChargeStruct mixChargeStruct2;
        MutableLiveData<C1140280ffb> mutableLiveData;
        C1140280ffb value;
        C537001wL c537001wL;
        MutableLiveData<C1140280ffb> mutableLiveData2;
        C1140280ffb value2;
        C537001wL c537001wL2;
        SeriesStructV2 seriesStructV24;
        Aweme aweme3;
        String logExtra2;
        Object objOptString;
        if (seriesStructV2 == null) {
            return;
        }
        if (this.isFirstUpdate && this.currentAweme != null && this.payCollectionButton != null) {
            z = true;
        } else {
            z = false;
        }
        this.needToMob = z;
        DuxTextView duxTextView2 = this.payCollectionButton;
        if (duxTextView2 != null) {
            HashMap<String, Object> map = new HashMap<>();
            PlayletVideoParam playletVideoParam = this.seriesParam;
            if (playletVideoParam != null) {
                logExtra = playletVideoParam.getLogExtra();
            } else {
                logExtra = null;
            }
            if (logExtra == null) {
                logExtra = "";
            }
            if (logExtra.length() > 0) {
                map.put("log_extra", logExtra);
            }
            PlayletVideoParam playletVideoParam2 = this.seriesParam;
            if (playletVideoParam2 == null || (trackParamsExtra = playletVideoParam2.getTrackParamsExtra()) == null) {
                trackParamsExtra = "";
            }
            if (trackParamsExtra.length() > 0) {
                map.put("track_params", trackParamsExtra);
            }
            PlayletVideoParam playletVideoParam3 = this.seriesParam;
            if (playletVideoParam3 == null || (anchorLogExtra = playletVideoParam3.getAnchorLogExtra()) == null) {
                anchorLogExtra = "";
            }
            if (anchorLogExtra.length() > 0) {
                map.put("anchor_log_extra", anchorLogExtra);
            }
            FeedParam feedParam = this.param;
            if (feedParam == null || (seriesId = feedParam.getSeriesId()) == null) {
                seriesId = "";
            }
            if (seriesId.length() > 0) {
                map.put("origin_series_id", seriesId);
            }
            if (MobExp.LIZ()) {
                map.put("need_mob", Boolean.valueOf(this.needToMob));
            } else {
                map.put("is_first", Boolean.valueOf(this.isFirstUpdate));
            }
            try {
                PlayletVideoParam playletVideoParam4 = this.seriesParam;
                if (playletVideoParam4 == null || (logExtra2 = playletVideoParam4.getLogExtra()) == null) {
                    logExtra2 = "";
                }
                if (!StringExtKt.isNotNullOrEmpty(logExtra2)) {
                    PlayletVideoParam playletVideoParam5 = this.seriesParam;
                    if (playletVideoParam5 == null || (objOptString = playletVideoParam5.getEnterMethod()) == null) {
                        objOptString = "";
                    }
                } else {
                    objOptString = new JSONObject(logExtra2).optString("enter_method");
                    Intrinsics.checkNotNullExpressionValue(objOptString, "optString(...)");
                }
                map.put("enter_method", objOptString);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.poc.ser12", "upaybut", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e(getTAG(), e.toString());
            }
            FeedParam feedParam2 = this.param;
            if (feedParam2 != null) {
                addCustomParams(feedParam2, map);
            }
            IMixPaymentTagService iMixPaymentTagServiceLIZIZ = C1698990uCk.LIZIZ();
            MixChargeStruct mixChargeStruct3 = seriesStructV2.chargeInfo;
            ChargeStrategyStruct chargeStrategyStruct = seriesStructV2.chargeStrategy;
            PaymentContentType paymentContentType = PaymentContentType.SERIES;
            String str2 = seriesStructV2.seriesId;
            if (str2 == null) {
                str2 = "";
            }
            User user = seriesStructV2.author;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            FeedParam feedParam3 = this.param;
            if (feedParam3 != null) {
                eventType = feedParam3.getEventType();
            } else {
                eventType = null;
            }
            FeedParam feedParam4 = this.param;
            if (feedParam4 != null) {
                previousPage = feedParam4.getPreviousPage();
            } else {
                previousPage = null;
            }
            String type = TicketEntrance.SELECTION_PANEL.getType();
            FeedParam feedParam5 = this.param;
            if (feedParam5 != null) {
                fromGroupId = feedParam5.getFromGroupId();
            } else {
                fromGroupId = null;
            }
            Map<String, String> mapLJIIJ = C1694610u5g.LIZIZ.LJIIJ(this.currentAweme, null);
            EntVIPDataStruct entVIPDataStruct = seriesStructV2.entVipData;
            Aweme aweme4 = this.currentAweme;
            SeriesUIConfig seriesUIConfig = seriesStructV2.seriesUiConfig;
            if (seriesUIConfig != null) {
                entButtonInfo = seriesUIConfig.selectPanelBuyButton;
            } else {
                entButtonInfo = null;
            }
            if (aweme4 != null && C1693090u3E.LJII(aweme4) && (aweme3 = this.currentAweme) != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            Long lValueOf = null;
            iMixPaymentTagServiceLIZIZ.LJI(new C1694970u6G(duxTextView2, mixChargeStruct3, chargeStrategyStruct, paymentContentType, str2, uid, eventType, previousPage, type, map, new ALambdaS864S0100000_33(this, 952), new ALambdaS864S0100000_33(this, 953), true, fromGroupId, null, mapLJIIJ, entVIPDataStruct, entButtonInfo, null, null, aweme4, aid, 802816), false);
            C1693260u3V c1693260u3V = C1693260u3V.LIZIZ;
            Aweme aweme5 = this.currentAweme;
            if (aweme5 != null && (seriesStructV24 = aweme5.seriesInfo) != null) {
                str = seriesStructV24.seriesId;
            } else {
                str = null;
            }
            Object objLJIIIZ = c1693260u3V.LJIIIZ(str);
            if (objLJIIIZ instanceof AnonymousClass0997) {
                anonymousClass0997 = (AnonymousClass0997) objLJIIIZ;
            } else {
                anonymousClass0997 = null;
            }
            PlayletVideoParam playletVideoParam6 = this.seriesParam;
            if (playletVideoParam6 != null) {
                previousPage2 = playletVideoParam6.getPreviousPage();
            } else {
                previousPage2 = null;
            }
            if (Intrinsics.areEqual(previousPage2, "gold_page") && (duxTextView = this.payCollectionButton) != null && ViewExtensionsKt.isVisibile(duxTextView) && !C1694940u6D.LJ(seriesStructV2) && (mixChargeStruct2 = seriesStructV2.chargeInfo) != null && mixChargeStruct2.unpaidCount > 0) {
                PlayletGoldTaskViewModel goldTaskViewModel = getGoldTaskViewModel();
                if (goldTaskViewModel != null) {
                    if (goldTaskViewModel.d != 0 && (mutableLiveData = goldTaskViewModel.a) != null && (value = mutableLiveData.getValue()) != null && (c537001wL = value.LJ) != null && c537001wL.LIZIZ > 0 && (mutableLiveData2 = goldTaskViewModel.a) != null && (value2 = mutableLiveData2.getValue()) != null && !value2.LIZIZ) {
                        DuxTextView duxTextView3 = this.payCollectionLabel;
                        if (duxTextView3 != null) {
                            ViewExtensionsKt.LJIIIIZZ(duxTextView3);
                        }
                        DuxTextView duxTextView4 = this.payCollectionLabel;
                        if (duxTextView4 != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append((char) 24471);
                            C1140280ffb value3 = goldTaskViewModel.a.getValue();
                            if (value3 != null && (c537001wL2 = value3.LJ) != null) {
                                lValueOf = Long.valueOf(c537001wL2.LIZIZ);
                            }
                            sb.append(lValueOf);
                            sb.append("金币");
                            duxTextView4.setText(StringBuilderCache.release(sb));
                        }
                    } else {
                        DuxTextView duxTextView5 = this.payCollectionLabel;
                        if (duxTextView5 != null) {
                            ViewExtensionsKt.makeGone(duxTextView5);
                        }
                    }
                }
            } else if (anonymousClass0997 == null || (aweme = this.currentAweme) == null || (seriesStructV22 = aweme.seriesInfo) == null || C1694940u6D.LJ(seriesStructV22) || ((aweme2 = this.currentAweme) != null && (seriesStructV23 = aweme2.seriesInfo) != null && (mixChargeStruct = seriesStructV23.chargeInfo) != null && mixChargeStruct.unpaidCount == 0)) {
                DuxTextView duxTextView6 = this.payCollectionLabel;
                if (duxTextView6 != null) {
                    ViewExtensionsKt.makeGone(duxTextView6);
                }
                DuxTextView duxTextView7 = this.payCouponLabel;
                if (duxTextView7 != null) {
                    ViewExtensionsKt.makeGone(duxTextView7);
                }
            } else {
                this.refreshTime = (anonymousClass0997.LJII * 1000) - System.currentTimeMillis();
                updateCouponLabel(seriesStructV2, anonymousClass0997);
                DuxTextView duxTextView8 = this.payCouponLabel;
                if (duxTextView8 != null) {
                    ViewExtensionsKt.LJIIIIZZ(duxTextView8);
                }
            }
        }
        if (MobExp.LIZ()) {
            if (this.needToMob) {
                this.isFirstUpdate = false;
                return;
            }
            return;
        }
        this.isFirstUpdate = false;
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog
    public void onBottomSheetSlide(View view, float f) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onBottomSheetSlide(view, f);
        SeriesDialogScale seriesDialogScale = getSeriesDialogScale();
        if (seriesDialogScale != null) {
            seriesDialogScale.LIZLLL(f);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog
    public void onBottomSheetStateChanged(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onBottomSheetStateChanged(view, i);
        this.bottomSheetState = i;
        if (i == 5) {
            SeriesDialogScale seriesDialogScale = getSeriesDialogScale();
            if (seriesDialogScale != null) {
                seriesDialogScale.LJ = true;
            }
            dismissAllowingStateLoss();
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event != Lifecycle.Event.ON_DESTROY) {
            return;
        }
        Lifecycle lifecycle = source.getLifecycle();
        if (lifecycle != null) {
            lifecycle.removeObserver(this);
        }
        C1698350uBi c1698350uBi = this.mCollectButton;
        if (c1698350uBi != null) {
            EventBusWrapper.unregister(c1698350uBi);
        }
    }

    private final void addCustomParams(FeedParam feedParam, HashMap<String, Object> map) {
        HashMap<String, String> map2;
        HashMap map3 = new HashMap();
        if (Intrinsics.areEqual(feedParam.playletId, feedParam.getSeriesId())) {
            map2 = feedParam.customCurrentParams;
        } else {
            map2 = feedParam.customAllParams;
        }
        if (map2 != null) {
            map3.putAll(map2);
        }
        map3.put("url_query", C1694610u5g.LIZIZ.LJIIIIZZ(feedParam, feedParam.getSeriesId()));
        map.put("current_params", map3);
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog
    public void onFirstScreen(SeriesTabEnum tab, AnnieXLynxView view) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(view, "view");
        super.onFirstScreen(tab, view);
        if (tab == SeriesTabEnum.PROFILE) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("series_info", new JSONObject(FormatExtensionKtKt.toJSONString(this.mSeriesInfo)));
            view.updateData(linkedHashMap);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog, X.InterfaceC1696360u8V
    public void show(FragmentManager fragmentManager, PocketDialogShowType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.dialogShowType = type;
        C1698200uBT.LIZ.clear();
        C1698200uBT.LIZIZ = new Pair<>(0, 0);
        if (((Boolean) SeriesDialogShowSetting.LIZ.getValue()).booleanValue()) {
            if (fragmentManager != null && !isAdded()) {
                show(fragmentManager, getTAG());
                ArrayList<InterfaceC1698140uBN> mDialogAppearanceCallbackLists = getMDialogAppearanceCallbackLists();
                if (mDialogAppearanceCallbackLists != null) {
                    Iterator<InterfaceC1698140uBN> it = mDialogAppearanceCallbackLists.iterator();
                    while (it.hasNext()) {
                        it.next().onDialogEvent(true);
                    }
                    return;
                }
                return;
            }
            return;
        }
        super.show(fragmentManager, type);
    }

    public final void updateCouponLabel(final SeriesStructV2 seriesStructV2, final AnonymousClass0997 anonymousClass0997) {
        Aweme aweme;
        SeriesStructV2 seriesStructV22;
        Aweme aweme2;
        DuxTextView duxTextView;
        SeriesStructV2 seriesStructV23;
        MixChargeStruct mixChargeStruct;
        if (this.payCouponLabel == null || (aweme = this.currentAweme) == null || (seriesStructV22 = aweme.seriesInfo) == null || C1694940u6D.LJ(seriesStructV22) || ((aweme2 = this.currentAweme) != null && (seriesStructV23 = aweme2.seriesInfo) != null && (mixChargeStruct = seriesStructV23.chargeInfo) != null && mixChargeStruct.unpaidCount == 0)) {
            DuxTextView duxTextView2 = this.payCouponLabel;
            if (duxTextView2 != null) {
                ViewExtensionsKt.makeGone(duxTextView2);
                return;
            }
            return;
        }
        if (!this.hasLableMeasured && (duxTextView = this.payCouponLabel) != null) {
            measureLabelWidth(duxTextView);
        }
        long jCurrentTimeMillis = (anonymousClass0997.LJII * 1000) - System.currentTimeMillis();
        if (jCurrentTimeMillis < 0) {
            DuxTextView duxTextView3 = this.payCouponLabel;
            if (duxTextView3 != null) {
                ViewExtensionsKt.makeGone(duxTextView3);
                return;
            }
            return;
        }
        DuxTextView duxTextView4 = this.payCouponLabel;
        if (duxTextView4 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C555120Lj9.LIZ(jCurrentTimeMillis, Boolean.TRUE));
            sb.append("后优惠券失效");
            duxTextView4.setText(StringBuilderCache.release(sb));
        }
        DuxTextView duxTextView5 = this.payCouponLabel;
        if (duxTextView5 != null) {
            ViewExtensionsKt.LJIIIIZZ(duxTextView5);
        }
        GoldBoosterKtxKt.getMainThreadHandler().postDelayed(new Runnable() { // from class: X.0uB6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.getCountDownTimes() * 1000 >= this.a.getRefreshTime()) {
                    this.a.setCountDownTimes(0);
                    Handler mainThreadHandler = GoldBoosterKtxKt.getMainThreadHandler();
                    final SeriesPocketDialog seriesPocketDialog = this.a;
                    final SeriesStructV2 seriesStructV24 = seriesStructV2;
                    mainThreadHandler.postDelayed(new Runnable() { // from class: X.0uBF
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            seriesPocketDialog.updatePayButton(seriesStructV24);
                        }
                    }, 100L);
                    return;
                }
                this.a.updateCouponLabel(seriesStructV2, anonymousClass0997);
                this.a.setCountDownTimes(this.a.getCountDownTimes() + 1);
            }
        }, 1000L);
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String previousPage;
        String fromGroupId;
        HashMap<String, String> playletCenterSourceLogParams;
        String trackParamsExtra;
        String strLIZJ;
        VideoItemParams videoItemParamsInvoke;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        SeriesDialogScale seriesDialogScale = getSeriesDialogScale();
        if (seriesDialogScale != null) {
            Function0<? extends VideoItemParams> function0 = this.videoItemParamsGetter;
            if (function0 != null) {
                videoItemParamsInvoke = function0.invoke();
            } else {
                videoItemParamsInvoke = null;
            }
            seriesDialogScale.LJ(videoItemParamsInvoke, getDialog());
        }
        getViewModel().W.observe(getPocketActivity(), new C421740GYv(new ALambdaS917S0100000_33(this, 564)));
        getViewModel().H0.observe(getPocketActivity(), new C421740GYv(new ALambdaS917S0100000_33(this, 565)));
        SeriesStructV2 seriesStructV2 = this.mSeriesInfo;
        String value = getViewModel().u.getValue();
        FeedParam feedParam = this.param;
        if (feedParam != null) {
            previousPage = feedParam.getPreviousPage();
        } else {
            previousPage = null;
        }
        FeedParam feedParam2 = this.param;
        if (feedParam2 != null) {
            fromGroupId = feedParam2.getFromGroupId();
        } else {
            fromGroupId = null;
        }
        PlayletVideoParam playletVideoParam = this.seriesParam;
        if (playletVideoParam != null) {
            playletCenterSourceLogParams = playletVideoParam.getPlayletCenterSourceLogParams();
        } else {
            playletCenterSourceLogParams = null;
        }
        C1694610u5g c1694610u5g = C1694610u5g.LIZIZ;
        Map<String, String> mapLJIIJ = c1694610u5g.LJIIJ(this.currentAweme, null);
        PlayletVideoParam playletVideoParam2 = this.seriesParam;
        if (playletVideoParam2 != null) {
            trackParamsExtra = playletVideoParam2.getTrackParamsExtra();
        } else {
            trackParamsExtra = null;
        }
        Map<String, String> mapLJII = c1694610u5g.LJII(trackParamsExtra);
        C03O8 c03o8 = new C03O8();
        c03o8.LIZ(new C1692870u2s(this.currentAweme, "episodeDialogShowEvent"));
        Map<String, String> mapLIZIZ = c03o8.LIZIZ();
        SeriesDialogTwoLineHeader seriesDialogTwoLineHeader = this.header;
        if (seriesDialogTwoLineHeader == null || (strLIZJ = seriesDialogTwoLineHeader.LIZJ()) == null) {
            strLIZJ = "";
        }
        mapLIZIZ.put("category_name", strLIZJ);
        C1695090u6S.LIZJ(true, seriesStructV2, value, previousPage, fromGroupId, playletCenterSourceLogParams, mapLJIIJ, mapLJII, mapLIZIZ, this.currentAweme);
        updateCollectionButton(getViewModel().u.getValue());
        FpsMonitorFactory.Companion.create("awe_show_playlet_album_dialog").startRecyclerView(getRecyclerView());
        C1698070uBG c1698070uBG = this.relatedRegister;
        SeriesViewModel viewModel = getViewModel();
        c1698070uBG.getClass();
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        C1697960uB5 c1697960uB5 = new C1697960uB5(c1698070uBG, viewModel);
        c1698070uBG.LIZIZ = c1697960uB5;
        EventCenter.registerJsEventSubscriber("openPlatform.openAwemeInnerFeed", c1697960uB5);
        Runnable runnable = this.pendingAddRunnable;
        if (runnable != null) {
            runnable.run();
        }
        this.pendingAddRunnable = null;
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog, X.InterfaceC1696360u8V
    public void show(FragmentManager fragmentManager, Aweme aweme, PocketDialogShowType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.currentAweme = aweme;
        show(fragmentManager, type);
    }

    @Override // com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        if (context != null) {
            string = Integer.valueOf(context.hashCode()).toString();
        } else {
            string = null;
        }
        this.mUniqueId = string;
        EventBusWrapper.register(this);
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // X.InterfaceC1698100uBJ
    public void switchRelatedItem(String str, String seriesId, int i) {
        AbsPocketComponent absPocketComponent;
        ArrayList<InterfaceC1698120uBL> arrayList;
        Intrinsics.checkNotNullParameter(seriesId, "seriesId");
        InterfaceC1696780u9B<Aweme, SeriesFlowDataSet, SeriesViewModel> pocketComponent = getPocketComponent();
        if ((pocketComponent instanceof AbsPocketComponent) && (absPocketComponent = (AbsPocketComponent) pocketComponent) != null && (arrayList = absPocketComponent.g) != null) {
            Iterator<InterfaceC1698120uBL> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().LJZI(i, str, seriesId);
            }
        }
    }
}
