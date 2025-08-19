package com.ss.android.ugc.aweme.payment.feedrefresh.base;

import X.C01VX;
import X.C03GU;
import X.C0LUL;
import X.C13Y0;
import X.C1602880rhj;
import X.C1681050tjo;
import X.C1681230tk6;
import X.C1681480tkV;
import X.C1691420u0X;
import X.C1691750u14;
import X.C1692510u2I;
import X.C1692690u2a;
import X.C1692840u2p;
import X.C1692850u2q;
import X.C1692860u2r;
import X.C1692890u2u;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1693220u3R;
import X.C1693610u44;
import X.C1693640u47;
import X.C1693810u4O;
import X.C1693820u4P;
import X.C1693920u4Z;
import X.C1693980u4f;
import X.C1695330u6q;
import X.C1695390u6w;
import X.C1695430u70;
import X.C1697760uAl;
import X.C2209211BRs;
import X.C2305108tq;
import X.C545980LMr;
import X.InterfaceC1659530tB6;
import X.InterfaceC1685090tqK;
import X.InterfaceC1688750twE;
import X.InterfaceC1693780u4L;
import X.InterfaceC1972907hM;
import X.InterfaceC2264641Ddj;
import Y.AConsumerS120S0100000_33;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import android.view.Surface;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.exp.PaymentVideoRefreshOptimize;
import com.ss.android.ugc.aweme.exp.PaymentVideoRefreshOptimizeII;
import com.ss.android.ugc.aweme.exp.PlayletPlayFailedRefreshSettings;
import com.ss.android.ugc.aweme.feed.IInterceptVideoPlay;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelKt;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.adcharge.PlayletGoldTaskViewModel;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.payment.experiment.FeedPaymentPreviewAutoOpenPageOptAB;
import com.ss.android.ugc.aweme.payment.experiment.FeedPaymentViewHolderSelectedExperiment;
import com.ss.android.ugc.aweme.payment.experiment.PaymentCDNExpiredCheckEnable;
import com.ss.android.ugc.aweme.payment.experiment.PaymentMonitorStrategySetting;
import com.ss.android.ugc.aweme.payment.experiment.PaymentPagePullUpRepeatedlySetting;
import com.ss.android.ugc.aweme.payment.experiment.PaymentPlayMonitorEnable;
import com.ss.android.ugc.aweme.payment.experiment.PaymentPlayMonitorStackTraceSetting;
import com.ss.android.ugc.aweme.payment.experiment.ServerPaidDataMessageSettings;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent;
import com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonType;
import com.ss.android.ugc.aweme.payment.trackevent.EntRightType;
import com.ss.android.ugc.aweme.payment.util.PaidContentStatusMap;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesReloadWhenPlayFailedExperiment;
import com.ss.android.ugc.aweme.playlet.setting.PlayletPlayMethodSetting;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.simkit.api.ICommonConfig;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.config.IPlayerExperiment;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.AdChargeConfig;
import com.ss.ugc.aweme.CommonBtnBasicInfoStruct;
import com.ss.ugc.aweme.CommonBtnInfoStruct;
import com.ss.ugc.aweme.CommonBtnStruct;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentItemLabel;
import com.ss.ugc.aweme.EntertainmentLogExtraStruct;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import com.ss.ugc.aweme.ItemEntRightDetail;
import com.ss.ugc.aweme.ItemEntRightInfo;
import com.ss.ugc.aweme.MixChargeStruct;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import com.ss.ugc.aweme.SeriesUIConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS133S0101000_33;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public abstract class AbsChargeFeedComponent extends AbsFeedComponent implements C0LUL {
    public static String G = "";
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public C1691750u14 E;
    public final Lazy F;
    public final InterfaceC1693780u4L j;
    public boolean k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11522m;
    public boolean n;
    public boolean o;
    public boolean p;
    public String q;
    public String r;
    public Disposable s;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f11523t;
    public String u;
    public Disposable v;
    public int w;
    public final Set<String> x;
    public C1693820u4P y;
    public final Lazy z;

    public void LJJZ(Aweme aweme) {
    }

    public String LJLJL() {
        return "";
    }

    public void LLFZ(C1693640u47 c1693640u47) {
    }

    public void LLIFFJFJJ() {
    }

    public void LLII(String str) {
    }

    public boolean LLIL() {
        return false;
    }

    public boolean LLILIL() {
        return false;
    }

    public boolean LLILL() {
        return false;
    }

    public String LLILLL() {
        return "AbsChargeFeedComponent";
    }

    public void onResumePlay(String str) {
    }

    public boolean LLILII() {
        return ServerPaidDataMessageSettings.LIZ();
    }

    public final PlayletGoldTaskViewModel LJLL() {
        return (PlayletGoldTaskViewModel) this.z.getValue();
    }

    public final void LJLLI() {
        if (!AccountProxyService.get().userService().isLogin()) {
            G = "";
            this.x.clear();
            return;
        }
        String curUserId = AccountProxyService.get().userService().getCurUserId();
        if (curUserId != null && !TextUtils.equals(curUserId, G)) {
            G = curUserId;
            this.x.clear();
        }
    }

    public final void LJLLLL() {
        FeedParam paramP;
        HashMap<String, String> map;
        if (Intrinsics.areEqual(getEventType(), "playlet") && ((Number) PlayletPlayMethodSetting.LIZ.getValue()).intValue() == 1 && (paramP = this.a.getParamP()) != null && (map = paramP.logExtra) != null) {
            map.put("play_method", "refresh_after_unlock");
        }
    }

    public final void LLIIII() {
        Aweme currentAweme;
        IPaymentService iPaymentServiceLJIILJJIL;
        C1692850u2q c1692850u2qLIZ = PaymentVideoRefreshOptimizeII.LIZ();
        if (c1692850u2qLIZ != null && c1692850u2qLIZ.LIZIZ() && LLILL() && (currentAweme = getCurrentAweme()) != null && (iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL()) != null) {
            iPaymentServiceLJIILJJIL.LIZJ(currentAweme);
        }
    }

    public final void LLIIJLIL() {
        ServerPaidDataMessageChannel serverPaidDataMessageChannel = ServerPaidDataMessageChannel.LIZ;
        ALambdaS864S0100000_33 aLambdaS864S0100000_33 = new ALambdaS864S0100000_33(this, 759);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new ServerPaidDataMessageChannel$ensureMessageChannelAvailable$1(LiveOuterService.LLLLLLIL(), aLambdaS864S0100000_33, null), 3, null);
    }

    public final void LLILZ() {
        C1693820u4P c1693820u4P = this.y;
        if (c1693820u4P != null) {
            ArrayList arrayList = (ArrayList) ServerPaidDataMessageChannel.LIZJ;
            if (arrayList.remove(c1693820u4P)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove listener, listener alive: ");
                sb.append(arrayList.size());
                ALog.i("ServerPaidDataMessageChannel", StringBuilderCache.release(sb));
            }
            if (arrayList.isEmpty()) {
                C1602880rhj c1602880rhj = ServerPaidDataMessageChannel.LIZIZ;
                if (c1602880rhj != null) {
                    ALog.i("ServerPaidDataMessageChannel", "release server message channel");
                    c1602880rhj.removeMessageListener(MessageType.ENTERTAINMENT_PAID_DATA_MESSAGE.getWsMethod(), ServerPaidDataMessageChannel.LIZLLL);
                    c1602880rhj.stopMessage(true);
                    c1602880rhj.release();
                }
                ServerPaidDataMessageChannel.LIZIZ = null;
            }
            this.y = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onDestroy() {
        if (Intrinsics.areEqual(this.a.getFeedParamP().getEventType(), "playlet")) {
            C2209211BRs.LIZ(LJJLIIJ()).c.LJ("page_root", (Observer) this.F.getValue());
        }
        EventBusWrapper.unregister(this);
        C1693610u44 c1693610u44 = (C1693610u44) this.D.getValue();
        c1693610u44.getClass();
        EventCenter.unregisterJsEventSubscriber("pay_panel_visit_recall", c1693610u44);
        c1693610u44.a = null;
        c1693610u44.b = null;
        c1693610u44.c = null;
        LLILZ();
        Disposable disposable = this.f11523t;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onResume() {
        Long lValueOf;
        SeriesStatsStruct seriesStatsStruct;
        super.onResume();
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null || !this.j.LIZLLL(currentAweme) || this.j.LIZIZ(currentAweme)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        SeriesStructV2 seriesStructV2 = currentAweme.seriesInfo;
        if (seriesStructV2 != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
            lValueOf = Long.valueOf(seriesStatsStruct.currentEpisode);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append("]onResume");
        LLIILZL(StringBuilderCache.release(sb));
        LLIIIILZ(currentAweme, "on_resume");
    }

    public void LLIIJI() {
        C1681230tk6 c1681230tk6LJJIIJZLJL = LJJIIJZLJL();
        FlowKt.launchIn(FlowKt.onEach(c1681230tk6LJJIIJZLJL.a, new AbsChargeFeedComponent$registerEvent$1(this, null)), LifecycleOwnerKt.getLifecycleScope(LJJLIIJ()));
        c1681230tk6LJJIIJZLJL.b.observe(LJJLIIJ(), new C03GU(new ALambdaS917S0100000_33(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR)));
        c1681230tk6LJJIIJZLJL.d.observe(LJJLIIJ(), new C03GU(new ALambdaS917S0100000_33(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME)));
        c1681230tk6LJJIIJZLJL.f.observe(LJJLIIJ(), new C03GU(new ALambdaS917S0100000_33(this, 512)));
        c1681230tk6LJJIIJZLJL.g.observe(LJJLIIJ(), new C03GU(new ALambdaS917S0100000_33(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID)));
        if (PaymentPagePullUpRepeatedlySetting.LIZ()) {
            if (LJJLIIJ() != null) {
                Aweme currentAweme = getCurrentAweme();
                FeedParam feedParamP = this.a.getFeedParamP();
                C1693610u44 c1693610u44 = (C1693610u44) this.D.getValue();
                c1693610u44.getClass();
                c1693610u44.a = currentAweme;
                c1693610u44.b = feedParamP;
                c1693610u44.c = this;
                EventCenter.registerJsEventSubscriber("pay_panel_visit_recall", c1693610u44);
                C1692890u2u.LJIIL = 0;
                C1692890u2u.LJIILIIL = 0;
                return;
            }
            return;
        }
        C1693610u44 c1693610u442 = (C1693610u44) this.D.getValue();
        c1693610u442.getClass();
        EventCenter.registerJsEventSubscriber("pay_panel_visit_recall", c1693610u442);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x014b A[EDGE_INSN: B:104:0x014b->B:62:0x014b BREAK  A[LOOP:0: B:92:0x022c->B:105:0x022c]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0186  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJIIIZ() {
        /*
            Method dump skipped, instructions count: 595
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent.LJIIIZ():void");
    }

    public void LJZL(Aweme aweme) {
        if (aweme == null) {
            return;
        }
        LJLLLL();
        LLIILII(aweme);
    }

    public final boolean LLILLJJLI(Aweme aweme) {
        boolean z;
        int i = 1;
        if (LJJLIL() > this.w) {
            z = true;
        } else {
            z = false;
        }
        String eventType = getEventType();
        C1691750u14 c1691750u14 = this.E;
        Fragment fragment = getFragment();
        if (!z) {
            i = 2;
        }
        return C1691420u0X.LIZ(eventType, aweme, c1691750u14, fragment, i);
    }

    public void LJZI(C1681050tjo result) {
        InterfaceC1688750twE interfaceC1688750twE;
        DmtStatusView statusView;
        InterfaceC1688750twE interfaceC1688750twE2;
        DmtStatusView statusView2;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.LJII) {
            return;
        }
        if (result.LIZ) {
            ActivityResultCaller fragment = getFragment();
            if ((fragment instanceof InterfaceC1688750twE) && (interfaceC1688750twE2 = (InterfaceC1688750twE) fragment) != null && (statusView2 = interfaceC1688750twE2.getStatusView()) != null) {
                statusView2.reset(true);
            }
            LJZL(result.LIZIZ);
            return;
        }
        ActivityResultCaller fragment2 = getFragment();
        if (!(fragment2 instanceof InterfaceC1688750twE) || (interfaceC1688750twE = (InterfaceC1688750twE) fragment2) == null || (statusView = interfaceC1688750twE.getStatusView()) == null) {
            return;
        }
        statusView.showError2();
    }

    public final void LLIILZL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme == null || !this.j.LIZLLL(currentAweme)) {
            return;
        }
        String strLLILLL = LLILLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(getEventType());
        sb.append(']');
        sb.append(msg);
        ALog.i(strLLILLL, StringBuilderCache.release(sb));
    }

    @Subscribe
    public final void onEvent(C545980LMr event) {
        Context context;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.j.LJFF(getCurrentAweme(), this.a.getFeedParamP()) && !event.LIZ && (context = getContext()) != null) {
            LJLL().bl1(context);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean rq(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (this.j.LIZLLL(aweme) && !this.j.LIZIZ(aweme) && this.j.LIZJ(aweme) && this.j.LJIIIIZZ(aweme)) {
            return true;
        }
        return false;
    }

    public static void LLIIIL(C1693640u47 c1693640u47) {
        if (c1693640u47 != null) {
            if (c1693640u47.LIZJ == VideoType.LONG_VIDEO.getType() || C1693810u4O.LIZ(c1693640u47.LIZLLL)) {
                C1692860u2r c1692860u2r = new C1692860u2r(null);
                int i = c1693640u47.LIZJ;
                c1692860u2r.LIZ = i;
                if (i == VideoType.LONG_VIDEO.getType()) {
                    c1692860u2r.LIZIZ = 2;
                    c1692860u2r.LIZJ = c1693640u47.LIZ();
                } else if (c1693640u47.LIZLLL == OrderType.OPEN_SERIES_VIP.getType()) {
                    c1692860u2r.LIZIZ = 1;
                } else {
                    List<String> arrayList = c1693640u47.LJIILL;
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    c1692860u2r.LIZLLL = arrayList;
                }
                IPaymentService iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL();
                if (iPaymentServiceLJIILJJIL != null) {
                    iPaymentServiceLJIILJJIL.LIZIZ(c1692860u2r);
                }
            }
        }
    }

    public final boolean LJLLJ(C1693640u47 c1693640u47) {
        String str;
        List<Integer> listLIZ;
        int i;
        C1692840u2p c1692840u2pLIZ = PaymentVideoRefreshOptimize.LIZ();
        boolean z = false;
        if (c1692840u2pLIZ != null && (listLIZ = c1692840u2pLIZ.LIZ()) != null) {
            if (c1693640u47 != null) {
                i = c1693640u47.LIZJ;
            } else {
                i = -1;
            }
            if (listLIZ.contains(Integer.valueOf(i))) {
                PaidContentStatusMap.INSTANCE.getClass();
                if (c1693640u47 != null) {
                    LruCache<String, Boolean> lruCache = PaidContentStatusMap.LJIIJ;
                    String str2 = c1693640u47.LJIILLIIL;
                    String str3 = "";
                    if (str2 == null) {
                        str2 = "";
                    }
                    Boolean bool = lruCache.get(str2);
                    Boolean bool2 = Boolean.TRUE;
                    if (!Intrinsics.areEqual(bool, bool2)) {
                        String str4 = c1693640u47.LJIILLIIL;
                        if (str4 != null) {
                            str3 = str4;
                        }
                        lruCache.put(str3, bool2);
                        z = true;
                    }
                }
                return !z;
            }
        }
        Set<String> set = this.x;
        if (c1693640u47 != null) {
            str = c1693640u47.LIZIZ;
        } else {
            str = null;
        }
        return set.contains(str);
    }

    public final void LJZ(Aweme aweme) {
        C1695330u6q c1695330u6qLIZIZ;
        IPaymentService iPaymentServiceLJIILJJIL;
        String aid;
        String aid2 = aweme.getAid();
        if (aid2 != null) {
            ISearchService.Companion.LIZ(ISearchService.LIZ).LLJJIJIIJIL(aid2);
        }
        if (C1692510u2I.LIZIZ(aweme) && (c1695330u6qLIZIZ = C1695390u6w.LIZIZ(aweme)) != null && (iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL()) != null) {
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null) {
                aid = currentAweme.getAid();
            } else {
                aid = null;
            }
            String paymentEntranceKey = this.a.getFeedParamP().getPaymentEntranceKey();
            Intrinsics.checkNotNullExpressionValue(paymentEntranceKey, "getPaymentEntranceKey(...)");
            InterfaceC1685090tqK interfaceC1685090tqKLJI = iPaymentServiceLJIILJJIL.LJI(aid, paymentEntranceKey);
            if (interfaceC1685090tqKLJI != null) {
                interfaceC1685090tqKLJI.LIZJ(c1695330u6qLIZIZ);
            }
        }
    }

    public void LLD(C1693980u4f c1693980u4f) {
        String str;
        String aid;
        String aid2 = null;
        if (c1693980u4f != null) {
            str = c1693980u4f.LIZIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, String.valueOf(LJJLIIJ().hashCode()))) {
            String str2 = c1693980u4f.LIZ;
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null) {
                aid = currentAweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str2, aid)) {
                Aweme currentAweme2 = getCurrentAweme();
                if (currentAweme2 != null) {
                    aid2 = currentAweme2.getAid();
                }
                LJJJJZI(aid2, currentAweme2, false, false, 0, null, null, null);
            }
        }
    }

    public final void LLILLIZIL(int i) {
        C1692850u2q c1692850u2qLIZ = PaymentVideoRefreshOptimizeII.LIZ();
        if (c1692850u2qLIZ != null && c1692850u2qLIZ.LIZ()) {
            ALog.i("AbsChargeFeedComponent", "startCheckPlaying");
            Disposable disposable = this.f11523t;
            if (disposable != null) {
                disposable.dispose();
            }
            if (i > 0) {
                this.f11523t = Observable.timer(300L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS133S0101000_33(this, i, 13), 63));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onPageScrollStateChanged(int i) {
        C1693920u4Z c1693920u4Z;
        String aid;
        if (i == 1 && (c1693920u4Z = (C1693920u4Z) PaymentMonitorStrategySetting.LIZIZ.getValue()) != null && c1693920u4Z.LIZ() && LLILIL()) {
            PaidContentStatusMap paidContentStatusMap = PaidContentStatusMap.INSTANCE;
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null) {
                aid = currentAweme.getAid();
            } else {
                aid = null;
            }
            paidContentStatusMap.getClass();
            if (PaidContentStatusMap.LJ(aid) != null && this.a.feedPlayerContext().LJIJJ()) {
                LJLIL(2, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("first_frame_method", "page_scroll")));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0071 A[PHI: r10
      0x0071: PHI (r10v4 java.lang.String) = (r10v0 java.lang.String), (r10v5 java.lang.String) binds: [B:27:0x006f, B:25:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0075 A[PHI: r10
      0x0075: PHI (r10v3 java.lang.String) = (r10v0 java.lang.String), (r10v4 java.lang.String) binds: [B:27:0x006f, B:29:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b7 A[PHI: r10 r11
      0x00b7: PHI (r10v1 java.lang.String) = (r10v3 java.lang.String), (r10v4 java.lang.String) binds: [B:31:0x0076, B:29:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x00b7: PHI (r11v0 java.lang.String) = (r11v2 java.lang.String), (r11v3 java.lang.String) binds: [B:31:0x0076, B:29:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJL(final com.ss.android.ugc.aweme.feed.model.Aweme r14) {
        /*
            r13 = this;
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.exp.PaymentCheckRightStatusEnable.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lbc
            boolean r0 = r13.LLIL()
            if (r0 == 0) goto Lbc
            java.lang.String r1 = r14.getAid()
            java.lang.String r0 = r13.q
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L24
            r13.LLIIII()
            return
        L24:
            io.reactivex.disposables.Disposable r0 = r13.s
            if (r0 == 0) goto L2b
            r0.dispose()
        L2b:
            X.08vz r0 = com.ss.android.ugc.aweme.payment.api.PaymentApi.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.payment.api.PaymentApi r5 = X.C2318408vz.LIZ()
            java.lang.String r6 = "client_check_privilege"
            com.google.gson.Gson r4 = new com.google.gson.Gson
            r4.<init>()
            X.0olr r3 = new X.0olr
            com.ss.ugc.aweme.EntertainmentProductStruct r2 = r14.entertainmentProductInfo
            r1 = 0
            if (r2 == 0) goto Lba
            java.lang.String r0 = r2.productIdStr
            java.lang.String r1 = r2.skuIdStr
        L46:
            r3.<init>(r0, r1)
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r3)
            java.lang.String r7 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r4, r0)
            java.lang.String r0 = "toJson(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
            java.lang.String r8 = r14.getAid()
            java.lang.String r2 = ""
            if (r8 != 0) goto L5f
            r8 = r2
        L5f:
            java.lang.String r9 = com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor.LJIIIIZZ(r14)
            if (r9 != 0) goto L66
            r9 = r2
        L66:
            com.ss.ugc.aweme.EntertainmentProductStruct r0 = r14.entertainmentProductInfo
            if (r0 == 0) goto L6e
            java.lang.String r10 = r0.productIdStr
            if (r10 != 0) goto L71
        L6e:
            r10 = r2
            if (r0 == 0) goto L75
        L71:
            java.lang.String r11 = r0.skuIdStr
            if (r11 != 0) goto Lb7
        L75:
            r11 = r2
            if (r0 != 0) goto Lb7
            r12 = 0
        L79:
            io.reactivex.Observable r1 = r5.getPrivileges(r6, r7, r8, r9, r10, r11, r12)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r5 = r1.observeOn(r0)
            com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent$checkPaymentRightStatus$1 r1 = new com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent$checkPaymentRightStatus$1
            r1.<init>()
            Y.AConsumerS120S0100000_33 r4 = new Y.AConsumerS120S0100000_33
            r0 = 63
            r4.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS506S0200000_33 r3 = new kotlin.jvm.internal.ALambdaS506S0200000_33
            r0 = 76
            r3.<init>(r14, r13, r0)
            Y.AConsumerS120S0100000_33 r1 = new Y.AConsumerS120S0100000_33
            r0 = 63
            r1.<init>(r3, r0)
            io.reactivex.disposables.Disposable r0 = r5.subscribe(r4, r1)
            r13.s = r0
            java.lang.String r0 = r14.getAid()
            if (r0 == 0) goto Lb4
            r2 = r0
        Lb4:
            r13.q = r2
            return
        Lb7:
            int r12 = r0.biz
            goto L79
        Lba:
            r0 = r1
            goto L46
        Lbc:
            io.reactivex.disposables.Disposable r0 = r13.s
            if (r0 == 0) goto Lc3
            r0.dispose()
        Lc3:
            r13.LLIIII()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent.LJL(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public void LLI(C1693640u47 c1693640u47) {
        String aid;
        if (c1693640u47 == null) {
            return;
        }
        FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
        if (fragmentActivityLJJLIIJ != null) {
            DialogShowingManager.Companion.getInstance(fragmentActivityLJJLIIJ).setPaymentPayDialogShowing(false);
        }
        Aweme currentAweme = getCurrentAweme();
        Integer numValueOf = Integer.valueOf(this.a.feedPlayerContext().currentPosition(currentAweme));
        VideoItemParams videoItemParams = null;
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        C1693220u3R.LIZJ(currentAweme, numValueOf, aid);
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, "pay");
        String enterFrom = this.a.getFeedParamP().getEnterFrom();
        String str = "";
        if (enterFrom == null) {
            enterFrom = "";
        }
        pairArr[1] = TuplesKt.to("enter_from", enterFrom);
        String previousPage = this.a.getFeedParamP().getPreviousPage();
        if (previousPage == null) {
            previousPage = "";
        }
        pairArr[2] = TuplesKt.to("previous_page", previousPage);
        String str2 = c1693640u47.LIZIZ;
        if (str2 != null) {
            str = str2;
        }
        pairArr[3] = TuplesKt.to("charge_aid", str);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        Disposable disposable = PaymentMonitor.LIZ;
        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
        if (currentViewHolderP != null) {
            videoItemParams = currentViewHolderP.getVideoItemParams();
        }
        PaymentMonitor.LJIIJJI(videoItemParams, mapMutableMapOf);
        LJJJJZI(c1693640u47.LIZIZ, currentAweme, true, false, 0, mapMutableMapOf, this.a.getFeedParamP(), c1693640u47);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0111  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onPageSelected(int r6) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent.onPageSelected(int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LLIILII(Aweme aweme) {
        boolean z;
        int awemePosition;
        InterfaceC2264641Ddj interfaceC2264641Ddj;
        String aid;
        String aid2;
        String aid3;
        String aid4;
        String aid5;
        String aid6;
        IFeedPlayerView feedPlayerView;
        Surface surface;
        String aid7;
        Aweme currentAweme;
        Aweme currentAweme2;
        EntertainmentUIConfig entertainmentUIConfig;
        EntertainmentItemLabel entertainmentItemLabel;
        SeriesStructV2 seriesStructV2;
        SeriesUIConfig seriesUIConfig;
        SeriesStructV2 seriesStructV22;
        MixChargeStruct mixChargeStruct;
        List<ItemEntRightDetail> list;
        EntertainmentUIConfig entertainmentUIConfig2;
        List<EntertainmentButtonInfo> list2;
        EntertainmentUIConfig entertainmentUIConfig3;
        CommonBtnStruct commonBtnStruct;
        List<CommonBtnInfoStruct> list3;
        String str;
        CommonBtnStruct commonBtnStruct2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Aweme currentAweme3 = getCurrentAweme();
        Boolean boolValueOf = null;
        String aid8 = null;
        Integer numValueOf = null;
        boolValueOf = null;
        if (currentAweme3 != null && (commonBtnStruct = currentAweme3.commonButton) != null && (list3 = commonBtnStruct.buttonList) != null) {
            Iterator<T> it = list3.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                CommonBtnBasicInfoStruct commonBtnBasicInfoStruct = ((CommonBtnInfoStruct) next).basicInfo;
                if (commonBtnBasicInfoStruct != null && (str = commonBtnBasicInfoStruct.btnName) != null && str.equals("playlet_guidance")) {
                    if (next != null) {
                        Aweme currentAweme4 = getCurrentAweme();
                        if (currentAweme4 != null) {
                            commonBtnStruct2 = currentAweme4.commonButton;
                        } else {
                            commonBtnStruct2 = null;
                        }
                        aweme.commonButton = commonBtnStruct2;
                    }
                }
            }
        }
        Aweme currentAweme5 = getCurrentAweme();
        if (currentAweme5 != null && (entertainmentUIConfig2 = currentAweme5.entertainmentUiConfig) != null && (list2 = entertainmentUIConfig2.guidanceButtons) != null) {
            for (Object obj : list2) {
                EntertainmentButtonInfo entertainmentButtonInfo = (EntertainmentButtonInfo) obj;
                if (entertainmentButtonInfo.type == CeButtonType.BUTTON_TYPE_GUIDE_WATCH_ALL_BOTTOM.getValue() || entertainmentButtonInfo.type == CeButtonType.BUTTON_TYPE_GUIDE_WATCH_ALL_BLOCK_BOTTOM.getValue()) {
                    if (obj != null) {
                        Aweme currentAweme6 = getCurrentAweme();
                        if (currentAweme6 != null) {
                            entertainmentUIConfig3 = currentAweme6.entertainmentUiConfig;
                        } else {
                            entertainmentUIConfig3 = null;
                        }
                        aweme.entertainmentUiConfig = entertainmentUIConfig3;
                    }
                }
            }
        }
        C1692850u2q c1692850u2qLIZ = PaymentVideoRefreshOptimizeII.LIZ();
        if (c1692850u2qLIZ != null && c1692850u2qLIZ.LIZJ()) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "";
        if (z && aweme.isSeriesAweme() && C1693080u3D.LIZLLL(aweme)) {
            String aid9 = aweme.getAid();
            Aweme currentAweme7 = getCurrentAweme();
            if (currentAweme7 != null) {
                aid2 = currentAweme7.getAid();
            } else {
                aid2 = null;
            }
            if (TextUtils.equals(aid9, aid2)) {
                ItemEntRightInfo itemEntRightInfo = aweme.entRightInfo;
                if (itemEntRightInfo != null && (list = itemEntRightInfo.entRights) != null && (!(list instanceof Collection) || !list.isEmpty())) {
                    for (ItemEntRightDetail itemEntRightDetail : list) {
                        if (itemEntRightDetail.rightType != EntRightType.AD_CHARGE.getValue() || itemEntRightDetail.rightStatus != 1) {
                        }
                    }
                }
                Aweme currentAweme8 = getCurrentAweme();
                if (currentAweme8 != null) {
                    aid3 = currentAweme8.getAid();
                } else {
                    aid3 = null;
                }
                if (!TextUtils.isEmpty(aid3)) {
                    Aweme currentAweme9 = getCurrentAweme();
                    if (currentAweme9 != null) {
                        aid7 = currentAweme9.getAid();
                    } else {
                        aid7 = null;
                    }
                    if (TextUtils.equals(aid7, aweme.getAid())) {
                        Aweme currentAweme10 = getCurrentAweme();
                        if (currentAweme10 != null) {
                            currentAweme10.setVideo(aweme.getVideo());
                        }
                        Aweme currentAweme11 = getCurrentAweme();
                        if (currentAweme11 != null) {
                            currentAweme11.chargeInfo = aweme.chargeInfo;
                        }
                        Aweme currentAweme12 = getCurrentAweme();
                        if (currentAweme12 != null) {
                            currentAweme12.entRightInfo = aweme.entRightInfo;
                        }
                        Aweme currentAweme13 = getCurrentAweme();
                        if (currentAweme13 != null && (seriesStructV22 = currentAweme13.seriesInfo) != null) {
                            SeriesStructV2 seriesStructV23 = aweme.seriesInfo;
                            if (seriesStructV23 != null) {
                                mixChargeStruct = seriesStructV23.chargeInfo;
                            } else {
                                mixChargeStruct = null;
                            }
                            seriesStructV22.chargeInfo = mixChargeStruct;
                        }
                        Aweme currentAweme14 = getCurrentAweme();
                        if (currentAweme14 != null && (seriesStructV2 = currentAweme14.seriesInfo) != null) {
                            SeriesStructV2 seriesStructV24 = aweme.seriesInfo;
                            if (seriesStructV24 != null) {
                                seriesUIConfig = seriesStructV24.seriesUiConfig;
                            } else {
                                seriesUIConfig = null;
                            }
                            seriesStructV2.seriesUiConfig = seriesUIConfig;
                        }
                        Aweme currentAweme15 = getCurrentAweme();
                        if (currentAweme15 != null) {
                            currentAweme15.danmakuControl = aweme.danmakuControl;
                        }
                        Aweme currentAweme16 = getCurrentAweme();
                        if (currentAweme16 != null) {
                            currentAweme16.setVideoControl(aweme.getVideoControl());
                        }
                        Aweme currentAweme17 = getCurrentAweme();
                        if (currentAweme17 != null) {
                            currentAweme17.entertainmentPreviewConfig = aweme.entertainmentPreviewConfig;
                        }
                        Aweme currentAweme18 = getCurrentAweme();
                        if (currentAweme18 != null) {
                            currentAweme18.entertainmentVideoPaidWay = aweme.entertainmentVideoPaidWay;
                        }
                        Aweme currentAweme19 = getCurrentAweme();
                        if (currentAweme19 != null && (entertainmentUIConfig = currentAweme19.entertainmentUiConfig) != null) {
                            EntertainmentUIConfig entertainmentUIConfig4 = aweme.entertainmentUiConfig;
                            if (entertainmentUIConfig4 != null) {
                                entertainmentItemLabel = entertainmentUIConfig4.itemLabelInfo;
                            } else {
                                entertainmentItemLabel = null;
                            }
                            entertainmentUIConfig.itemLabelInfo = entertainmentItemLabel;
                        }
                        Aweme currentAweme20 = getCurrentAweme();
                        if (currentAweme20 != null) {
                            currentAweme20.entertainmentVideoType = aweme.entertainmentVideoType;
                        }
                        AdChargeConfig adChargeConfig = aweme.adChargeConfig;
                        if (adChargeConfig != null && (currentAweme2 = getCurrentAweme()) != null) {
                            currentAweme2.adChargeConfig = adChargeConfig;
                        }
                        EntertainmentLogExtraStruct entertainmentLogExtraStruct = aweme.entLogExtra;
                        if (entertainmentLogExtraStruct != null && (currentAweme = getCurrentAweme()) != null) {
                            currentAweme.entLogExtra = entertainmentLogExtraStruct;
                        }
                        this.k = this.j.LJIIIIZZ(getCurrentAweme());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("isCurrentAwemeUnpaid: ");
                        sb.append(this.k);
                        sb.append(", after updateCurrentAweme");
                        LLIILZL(StringBuilderCache.release(sb));
                    }
                }
                IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                Aweme currentAweme21 = getCurrentAweme();
                if (currentAweme21 != null) {
                    aid4 = currentAweme21.getAid();
                } else {
                    aid4 = null;
                }
                iAwemeServiceLJIJI.LJIILJJIL(getCurrentAweme(), aid4);
                LJZ(aweme);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("play with new data, aid=");
                Aweme currentAweme22 = getCurrentAweme();
                if (currentAweme22 != null) {
                    aid5 = currentAweme22.getAid();
                } else {
                    aid5 = null;
                }
                sb2.append(aid5);
                sb2.append(", ");
                sb2.append(Log.getStackTraceString(new Throwable()));
                LLIILZL(StringBuilderCache.release(sb2));
                IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
                if (currentViewHolderP != null && (feedPlayerView = currentViewHolderP.getFeedPlayerView()) != null && (surface = feedPlayerView.getSurface()) != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("set surface ");
                    sb3.append(C13Y0.LJ(surface));
                    LLIILZL(StringBuilderCache.release(sb3));
                    this.a.feedPlayerContext().LJIIJ().setSurface(surface);
                }
                Video video = aweme.getVideo();
                if (video != null) {
                    video.setSourceId(aweme.getAid());
                }
                LLIILZL("try Play");
                this.a.feedPlayerContext().LJIIJ().LLII(aweme.getVideo(), true);
                LLILLIZIL(5);
                Pair[] pairArr = new Pair[2];
                String enterFrom = this.a.getFeedParamP().getEnterFrom();
                if (enterFrom == null) {
                    enterFrom = "";
                }
                pairArr[0] = TuplesKt.to("enter_from", enterFrom);
                String previousPage = this.a.getFeedParamP().getPreviousPage();
                if (previousPage == null) {
                    previousPage = "";
                }
                pairArr[1] = TuplesKt.to("previous_page", previousPage);
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                Disposable disposable = PaymentMonitor.LIZ;
                PaymentMonitor.LJIILL(getCurrentAweme(), mapMutableMapOf, new LinkedHashMap());
                C1692850u2q c1692850u2qLIZ2 = PaymentVideoRefreshOptimizeII.LIZ();
                if (c1692850u2qLIZ2 != null && c1692850u2qLIZ2.LJFF()) {
                    Aweme currentAweme23 = getCurrentAweme();
                    if (currentAweme23 != null && (aid6 = currentAweme23.getAid()) != null) {
                        str2 = aid6;
                    }
                    this.u = str2;
                    this.v = Observable.timer(1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS506S0200000_33(this, aweme, 77), 63));
                    return true;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("refresh ui after try play, aid=");
                Aweme currentAweme24 = getCurrentAweme();
                if (currentAweme24 != null) {
                    aid8 = currentAweme24.getAid();
                }
                sb4.append(aid8);
                sb4.append(", needRefreshUIAid=");
                sb4.append(this.u);
                ALog.i("AbsChargeFeedComponent", StringBuilderCache.release(sb4));
                LLIIIZ(aweme, "instant_refresh");
                return true;
            }
        }
        String aid10 = aweme.getAid();
        Aweme currentAweme25 = getCurrentAweme();
        if (currentAweme25 != null && (aid = currentAweme25.getAid()) != null) {
            str2 = aid;
        }
        if ((TextUtils.equals(aid10, str2) && (awemePosition = LJJLIL()) >= 0) || (awemePosition = this.a.feedDataContext().getAwemePosition(aweme.getAid())) >= 0) {
            if (getFragment() instanceof InterfaceC1972907hM) {
                int i = C2305108tq.LIZ;
                if (C1697760uAl.LIZIZ.LJIIL(aweme) && C2305108tq.LIZ == 1) {
                    IInterceptVideoPlay iInterceptVideoPlay = C1692690u2a.LIZ;
                    String eventType = this.a.getFeedParamP().getEventType();
                    Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                    C1692690u2a.LIZ(LJJLIIJ(), eventType, aweme.getAid());
                }
                ReplaceResult replaceResultLJIILJJIL = this.a.feedDataContext().LJIILJJIL("feed_refresh", aweme, awemePosition);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("IReplaceItemListener replaceItem success: ");
                if (replaceResultLJIILJJIL != null) {
                    numValueOf = Integer.valueOf(replaceResultLJIILJJIL.LIZ);
                }
                sb5.append(numValueOf);
                ALog.i("AbsChargeFeedComponent", StringBuilderCache.release(sb5));
                AwemeService.LJIJI().LJIILJJIL(aweme, aweme.getAid());
                if (!((Boolean) FeedPaymentViewHolderSelectedExperiment.LIZ.getValue()).booleanValue()) {
                    IFeedViewHolder currentViewHolderP2 = this.a.getCurrentViewHolderP();
                    if (currentViewHolderP2 != null) {
                        currentViewHolderP2.onViewHolderSelected(LJJLIL());
                    }
                    this.a.feedPlayerContext().LJIIJ().LLII(aweme.getVideo(), false);
                }
                LJZ(aweme);
                return true;
            }
            if (getFragment() instanceof InterfaceC1688750twE) {
                int i2 = C2305108tq.LIZ;
                if (C1697760uAl.LIZIZ.LJIIL(aweme) && C2305108tq.LIZ == 1) {
                    IInterceptVideoPlay iInterceptVideoPlay2 = C1692690u2a.LIZ;
                    String eventType2 = this.a.getFeedParamP().getEventType();
                    Intrinsics.checkNotNullExpressionValue(eventType2, "getEventType(...)");
                    C1692690u2a.LIZ(LJJLIIJ(), eventType2, aweme.getAid());
                }
                Fragment fragment = getFragment();
                Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.ui.IDetailPageFragment");
                IBaseListFragmentPanel iBaseListFragmentPanelR2 = ((InterfaceC1688750twE) fragment).r2();
                if ((iBaseListFragmentPanelR2 instanceof InterfaceC2264641Ddj) && (interfaceC2264641Ddj = (InterfaceC2264641Ddj) iBaseListFragmentPanelR2) != null) {
                    boolValueOf = Boolean.valueOf(interfaceC2264641Ddj.R8(awemePosition, aweme));
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("replaceDetailItems success: ");
                sb6.append(boolValueOf);
                ALog.i("AbsChargeFeedComponent", StringBuilderCache.release(sb6));
                AwemeService.LJIJI().LJIILJJIL(aweme, aweme.getAid());
                if (!((Boolean) FeedPaymentViewHolderSelectedExperiment.LIZ.getValue()).booleanValue()) {
                    IFeedViewHolder currentViewHolderP3 = this.a.getCurrentViewHolderP();
                    if (currentViewHolderP3 != null) {
                        currentViewHolderP3.onViewHolderSelected(LJJLIL());
                    }
                    this.a.feedPlayerContext().LJIIJ().LLII(aweme.getVideo(), false);
                }
                LJZ(aweme);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsChargeFeedComponent(InterfaceC1659530tB6 feedContext, InterfaceC1693780u4L factory) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.j = factory;
        this.l = "";
        this.q = "";
        this.r = "";
        this.u = "";
        this.x = new LinkedHashSet();
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 252));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 758));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 604));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 605));
        this.D = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(660));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 757));
    }

    public final boolean LLIIIILZ(Aweme aweme, String str) {
        if (!this.j.LIZLLL(aweme)) {
            return false;
        }
        String str2 = "";
        if (!Intrinsics.areEqual(this.l, aweme.getAid())) {
            this.l = "";
        }
        if (!this.k || !LJIIL() || Intrinsics.areEqual(this.l, aweme.getAid())) {
            return false;
        }
        LJLJJLL(aweme, "payment_status_error", str);
        String aid = aweme.getAid();
        if (aid != null) {
            str2 = aid;
        }
        this.l = str2;
        return true;
    }

    public final boolean LJLJI(Aweme aweme, String str) {
        Video video;
        boolean z;
        if (!((Boolean) PaymentCDNExpiredCheckEnable.LIZ.getValue()).booleanValue()) {
            return true;
        }
        if ((this.j.LJ(aweme) || this.j.LJII(aweme)) && aweme != null && (video = aweme.getVideo()) != null) {
            long j = video.cdnUrlExpired;
            if (j == 0) {
                return true;
            }
            ICommonConfig commonConfig = C01VX.LIZ().getConfig().getCommonConfig();
            IPlayerExperiment simPlayerExperiment = C01VX.LIZ().getConfig().getSimPlayerExperiment();
            if (commonConfig != null && simPlayerExperiment != null) {
                long defaultCDNTimeoutTime = commonConfig.getDefaultCDNTimeoutTime();
                long jCdnUrlExpiredOffset = simPlayerExperiment.cdnUrlExpiredOffset();
                boolean zEnableCdnUrlExpiredExperiment = simPlayerExperiment.enableCdnUrlExpiredExperiment();
                long jLIZJ = TimeUtil.LIZJ();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (j <= 0 || !zEnableCdnUrlExpiredExperiment ? jLIZJ - aweme.getCreateTime() >= defaultCDNTimeoutTime : jLIZJ / 1000 >= j + jCdnUrlExpiredOffset) {
                    z = true;
                } else {
                    z = false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkPlayAddrAvailable[");
                sb.append(str);
                sb.append("] check for currentIndex:");
                sb.append(LJJLIL());
                sb.append(", aid:");
                sb.append(aweme.getAid());
                sb.append(", isCdnExpired:");
                sb.append(z);
                sb.append(", currentClientTime:");
                sb.append(jCurrentTimeMillis);
                sb.append(", currentNtpTime:");
                sb.append(jLIZJ);
                sb.append(", cdnUrlExpiredOffset:");
                sb.append(jCdnUrlExpiredOffset);
                sb.append(", cdnUrlExpiredTime:");
                sb.append(j);
                ALog.i("AbsChargeFeedComponent", StringBuilderCache.release(sb));
                return !z;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onViewCreated(View view, Bundle bundle) {
        Fragment fragment;
        LifecycleOwner viewLifecycleOwner;
        LifecycleOwner viewLifecycleOwner2;
        Fragment fragment2;
        LifecycleOwner viewLifecycleOwner3;
        if (((Boolean) SeriesReloadWhenPlayFailedExperiment.LIZ.getValue()).booleanValue() && (fragment2 = getFragment()) != null && (viewLifecycleOwner3 = fragment2.getViewLifecycleOwner()) != null) {
            this.a.feedPlayerContext().observer(viewLifecycleOwner3, new FeedPlayContextObserver() { // from class: X.0u41
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                public final long getFeedPlayerContextFlags() {
                    return FeedPlayContextObserver.I0 | FeedPlayContextObserver.N0;
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void LI(FeedPausePlayParam feedPausePlayParam) {
                    FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Na(FeedResumePlayParam feedResumePlayParam) {
                    FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void eN(FeedPlayingParam feedPlayingParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                    FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void wm(FeedResumeParam feedResumeParam) {
                    FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void yF(boolean z) {
                    FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void I1(FeedTryPreRenderParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void In(FeedPlayReadyParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Ks(FeedSeekStartParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void OG(FeedPlayReadyParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void PJ(FeedSeekEndParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void SL(FeedSubtitleInfoParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void a4(FeedPlayStopParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void yD(FeedResumePlayParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                    Context context;
                    FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
                    if (feedSpeedChangedParam == null) {
                        return;
                    }
                    AbsChargeFeedComponent absChargeFeedComponent = this.a;
                    if (absChargeFeedComponent.j.LJFF(absChargeFeedComponent.getCurrentAweme(), this.a.a.getFeedParamP()) && feedSpeedChangedParam.LIZJ() > 1.0f && (context = this.a.getContext()) != null) {
                        this.a.LJLL().bl1(context);
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void cI(FeedPlayFailedParam param) {
                    String str;
                    String str2;
                    String eventType;
                    VideoUrlModel playAddr;
                    String str3;
                    Video video;
                    VideoItemParams videoItemParams;
                    FeedParam feedParamLJJ;
                    String previousPage;
                    VideoItemParams videoItemParams2;
                    FeedParam feedParamLJJ2;
                    Intrinsics.checkNotNullParameter(param, "param");
                    Aweme currentAweme = this.a.getCurrentAweme();
                    if (currentAweme == null) {
                        return;
                    }
                    if (param.LIZJ().errorCode == -203 && ((this.a.j.LJ(currentAweme) || this.a.j.LJII(currentAweme)) && C967520bAx.LIZ(currentAweme.getAid()) && (!PlayletPlayFailedRefreshSettings.LIZ().LJII() || !currentAweme.isSeriesAweme()))) {
                        this.a.LJJJJZI(currentAweme.getAid(), currentAweme, false, false, 0, null, null, null);
                        String aid = currentAweme.getAid();
                        if (aid != null) {
                            ((ArrayList) C967520bAx.LIZ).add(aid);
                        }
                    }
                    if (this.a.LLILIL()) {
                        MediaError mediaErrorLIZJ = param.LIZJ();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        AbsChargeFeedComponent absChargeFeedComponent = this.a;
                        linkedHashMap.put("error_code", "403");
                        linkedHashMap.put("error_name", "video_play_failed");
                        linkedHashMap.put("sub_error_code", String.valueOf(mediaErrorLIZJ.errorCode));
                        linkedHashMap.put("error_internal_code", String.valueOf(mediaErrorLIZJ.errorExtra));
                        linkedHashMap.put("is_h265", String.valueOf(mediaErrorLIZJ.codecType));
                        if (mediaErrorLIZJ.isDash) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        linkedHashMap.put("is_dash", str);
                        linkedHashMap.put("internet_speed", String.valueOf(C20049013Px.LIZLLL()));
                        Aweme currentAweme2 = absChargeFeedComponent.getCurrentAweme();
                        if (currentAweme2 != null) {
                            str2 = currentAweme2.respFrom;
                        } else {
                            str2 = null;
                        }
                        linkedHashMap.put("resp_from", String.valueOf(str2));
                        linkedHashMap.put(Scene.SCENE_SERVICE, "on_play");
                        IFeedViewHolder currentViewHolderP = absChargeFeedComponent.a.getCurrentViewHolderP();
                        String str4 = "";
                        if (currentViewHolderP == null || (videoItemParams2 = currentViewHolderP.getVideoItemParams()) == null || (feedParamLJJ2 = videoItemParams2.LJJ()) == null || (eventType = feedParamLJJ2.getEventType()) == null) {
                            eventType = "";
                        }
                        linkedHashMap.put("enter_from", eventType);
                        IFeedViewHolder currentViewHolderP2 = absChargeFeedComponent.a.getCurrentViewHolderP();
                        if (currentViewHolderP2 != null && (videoItemParams = currentViewHolderP2.getVideoItemParams()) != null && (feedParamLJJ = videoItemParams.LJJ()) != null && (previousPage = feedParamLJJ.getPreviousPage()) != null) {
                            str4 = previousPage;
                        }
                        linkedHashMap.put("previous_page", str4);
                        Pair[] pairArr = new Pair[2];
                        Aweme currentAweme3 = this.a.getCurrentAweme();
                        if (currentAweme3 != null && (video = currentAweme3.getVideo()) != null) {
                            playAddr = video.getPlayAddr();
                        } else {
                            playAddr = null;
                        }
                        pairArr[0] = TuplesKt.to("play_url", String.valueOf(playAddr));
                        pairArr[1] = TuplesKt.to("error_info", mediaErrorLIZJ.extraInfo.toString());
                        Map extra = MapsKt__MapsKt.mutableMapOf(pairArr);
                        Disposable disposable = PaymentMonitor.LIZ;
                        Aweme currentAweme4 = this.a.getCurrentAweme();
                        Intrinsics.checkNotNullParameter(extra, "extra");
                        if (PaymentPlayMonitorEnable.LIZ() && currentAweme4 != null && C1692510u2I.LIZJ(currentAweme4)) {
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            linkedHashMap2.putAll(extra);
                            linkedHashMap2.putAll(PaymentMonitor.LJII(currentAweme4, "play_fail"));
                            if (((Boolean) PaymentPlayMonitorStackTraceSetting.LIZ.getValue()).booleanValue() && linkedHashMap.containsKey("sub_error_code") && (str3 = (String) linkedHashMap.get("sub_error_code")) != null && StringsKt__StringsKt.contains$default((CharSequence) str3, (CharSequence) "-499973", false, 2, (Object) null)) {
                                linkedHashMap2.put("trace", PaymentMonitor.LJI());
                            }
                            C1695430u70.LJI(currentAweme4, "payment_video_play_failed", "monitorPlayFail", linkedHashMap, linkedHashMap2);
                            PaidContentStatusMap paidContentStatusMap = PaidContentStatusMap.INSTANCE;
                            String aid2 = currentAweme4.getAid();
                            paidContentStatusMap.getClass();
                            if (PaidContentStatusMap.LJ(aid2) != null && TextUtils.equals(String.valueOf(linkedHashMap.get(Scene.SCENE_SERVICE)), "on_play")) {
                                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                for (Map.Entry entry : linkedHashMap.entrySet()) {
                                    Object key = entry.getKey();
                                    String str5 = (String) entry.getValue();
                                    str5.toString();
                                    linkedHashMap3.put(key, str5);
                                }
                                linkedHashMap3.putAll(linkedHashMap2);
                                linkedHashMap3.putAll(PaymentMonitor.LIZLLL(currentAweme4.getAid(), null));
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("payment_after_pay_video_play_result", linkedHashMap3, "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "monitorPlayFail", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/util/Map;Ljava/util/Map;)V", "0");
                                PaidContentStatusMap paidContentStatusMap2 = PaidContentStatusMap.INSTANCE;
                                String aid3 = currentAweme4.getAid();
                                paidContentStatusMap2.getClass();
                                PaidContentStatusMap.LJIIIZ(aid3, null);
                            }
                        }
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }
            });
        }
        FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
        if ((fragmentActivityLJJLIIJ instanceof FragmentActivity) && fragmentActivityLJJLIIJ != null) {
            this.E = (C1691750u14) ViewModelProviders.of(fragmentActivityLJJLIIJ).get(C1691750u14.class);
        }
        Fragment fragment3 = getFragment();
        if (fragment3 != null && (viewLifecycleOwner2 = fragment3.getViewLifecycleOwner()) != null) {
            this.a.feedPlayerContext().observer(viewLifecycleOwner2, new FeedPlayContextObserver() { // from class: X.0u42
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                public final long getFeedPlayerContextFlags() {
                    return FeedPlayContextObserver.z0 | FeedPlayContextObserver.FLAG_Playing | FeedPlayContextObserver.E0 | FeedPlayContextObserver.D0 | FeedPlayContextObserver.F0 | FeedPlayContextObserver.FLAG_RenderFirstFrame | FeedPlayContextObserver.B0 | FeedPlayContextObserver.U0;
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void LI(FeedPausePlayParam feedPausePlayParam) {
                    FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                    FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                    FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void wm(FeedResumeParam feedResumeParam) {
                    FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void I1(FeedTryPreRenderParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void In(FeedPlayReadyParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Ks(FeedSeekStartParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void OG(FeedPlayReadyParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void PJ(FeedSeekEndParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void SL(FeedSubtitleInfoParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void a4(FeedPlayStopParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void yD(FeedResumePlayParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void qe(FeedPlayPrepareParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    this.a.LLIFFJFJJ();
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Na(FeedResumePlayParam param) {
                    String aid;
                    Aweme currentAweme;
                    Intrinsics.checkNotNullParameter(param, "param");
                    AbsChargeFeedComponent absChargeFeedComponent = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onResumePlay, id ");
                    sb.append(param.getId());
                    absChargeFeedComponent.LLIILZL(StringBuilderCache.release(sb));
                    PaidContentStatusMap paidContentStatusMap = PaidContentStatusMap.INSTANCE;
                    Aweme currentAweme2 = this.a.getCurrentAweme();
                    if (currentAweme2 != null) {
                        aid = currentAweme2.getAid();
                    } else {
                        aid = null;
                    }
                    paidContentStatusMap.getClass();
                    if (PaidContentStatusMap.LJ(aid) != null && (currentAweme = this.a.getCurrentAweme()) != null && C1693090u3E.LJIIJ(currentAweme)) {
                        this.a.LJLIL(0, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("first_frame_method", "on_resume_play")));
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void eN(FeedPlayingParam param) {
                    String aid;
                    Aweme currentAweme;
                    Intrinsics.checkNotNullParameter(param, "param");
                    AbsChargeFeedComponent absChargeFeedComponent = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onPlaying, id ");
                    sb.append(param.getId());
                    absChargeFeedComponent.LLIILZL(StringBuilderCache.release(sb));
                    PaidContentStatusMap paidContentStatusMap = PaidContentStatusMap.INSTANCE;
                    Aweme currentAweme2 = this.a.getCurrentAweme();
                    if (currentAweme2 != null) {
                        aid = currentAweme2.getAid();
                    } else {
                        aid = null;
                    }
                    paidContentStatusMap.getClass();
                    if (PaidContentStatusMap.LJ(aid) != null && (currentAweme = this.a.getCurrentAweme()) != null && C1693090u3E.LJIIJ(currentAweme)) {
                        this.a.LJLIL(0, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("first_frame_method", "on_playing")));
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void ip(FeedPlayCompletedParam param) {
                    String aid;
                    Aweme currentAweme;
                    Intrinsics.checkNotNullParameter(param, "param");
                    PaidContentStatusMap paidContentStatusMap = PaidContentStatusMap.INSTANCE;
                    Aweme currentAweme2 = this.a.getCurrentAweme();
                    if (currentAweme2 != null) {
                        aid = currentAweme2.getAid();
                    } else {
                        aid = null;
                    }
                    paidContentStatusMap.getClass();
                    if (PaidContentStatusMap.LJ(aid) != null && (currentAweme = this.a.getCurrentAweme()) != null && C1693090u3E.LJIIJ(currentAweme)) {
                        this.a.LJLIL(0, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("first_frame_method", "on_play_completed")));
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void j9(FeedFirstFrameParam param) {
                    String aid;
                    String eventType;
                    String previousPage;
                    FeedParam feedParamLJJ;
                    FeedParam feedParamLJJ2;
                    FeedParam feedParamLJJ3;
                    String aid2;
                    Intrinsics.checkNotNullParameter(param, "param");
                    AbsChargeFeedComponent absChargeFeedComponent = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRenderFirstFrame, id ");
                    sb.append(param.getId());
                    absChargeFeedComponent.LLIILZL(StringBuilderCache.release(sb));
                    if (this.a.LLILIL() && C1692510u2I.LIZJ(this.a.getCurrentAweme())) {
                        VideoItemParams videoItemParams = null;
                        if (!TextUtils.isEmpty(this.a.r)) {
                            AbsChargeFeedComponent absChargeFeedComponent2 = this.a;
                            String str = absChargeFeedComponent2.r;
                            Aweme currentAweme = absChargeFeedComponent2.getCurrentAweme();
                            if (currentAweme != null) {
                                aid2 = currentAweme.getAid();
                            } else {
                                aid2 = null;
                            }
                            if (TextUtils.equals(str, aid2)) {
                                return;
                            }
                        }
                        Disposable disposable = PaymentMonitor.LIZ;
                        Aweme currentAweme2 = this.a.getCurrentAweme();
                        IFeedViewHolder currentViewHolderP = this.a.a.getCurrentViewHolderP();
                        if (currentViewHolderP != null) {
                            videoItemParams = currentViewHolderP.getVideoItemParams();
                        }
                        String str2 = "";
                        if (currentAweme2 != null && C1692510u2I.LIZJ(currentAweme2)) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            if (videoItemParams == null || (((feedParamLJJ2 = videoItemParams.LJJ()) == null || (eventType = feedParamLJJ2.getEnterFrom()) == null) && ((feedParamLJJ3 = videoItemParams.LJJ()) == null || (eventType = feedParamLJJ3.getEventType()) == null))) {
                                eventType = "";
                            }
                            linkedHashMap.put("enter_from", eventType);
                            if (videoItemParams == null || (feedParamLJJ = videoItemParams.LJJ()) == null || (previousPage = feedParamLJJ.getPreviousPage()) == null) {
                                previousPage = "";
                            }
                            linkedHashMap.put("previous_page", previousPage);
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            String playSlideMethod = currentAweme2.getPlaySlideMethod();
                            if (playSlideMethod == null) {
                                playSlideMethod = "";
                            }
                            linkedHashMap2.put("play_video_method", playSlideMethod);
                            linkedHashMap2.putAll(PaymentMonitor.LJII(currentAweme2, "play_other_episode"));
                            C1695430u70.LJI(currentAweme2, "payment_video_play", "monitorFirstFrame", linkedHashMap, linkedHashMap2);
                        }
                        AbsChargeFeedComponent absChargeFeedComponent3 = this.a;
                        Aweme currentAweme3 = absChargeFeedComponent3.getCurrentAweme();
                        if (currentAweme3 != null && (aid = currentAweme3.getAid()) != null) {
                            str2 = aid;
                        }
                        absChargeFeedComponent3.r = str2;
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void yF(boolean z) {
                    String enterFrom;
                    String previousPage;
                    String str;
                    String str2;
                    VideoItemParams videoItemParams;
                    FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
                    Disposable disposable = PaymentMonitor.LIZ;
                    Aweme currentAweme = this.a.getCurrentAweme();
                    IFeedViewHolder currentViewHolderP = this.a.a.getCurrentViewHolderP();
                    FeedParam feedParamLJJ = null;
                    if (currentViewHolderP != null && (videoItemParams = currentViewHolderP.getVideoItemParams()) != null) {
                        feedParamLJJ = videoItemParams.LJJ();
                    }
                    if (PaymentPlayMonitorEnable.LIZ() && currentAweme != null && C1692510u2I.LIZJ(currentAweme)) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        String str3 = "";
                        if (feedParamLJJ == null || ((enterFrom = feedParamLJJ.getEnterFrom()) == null && (enterFrom = feedParamLJJ.getEventType()) == null)) {
                            enterFrom = "";
                        }
                        linkedHashMap.put("enter_from", enterFrom);
                        if (feedParamLJJ == null || (previousPage = feedParamLJJ.getPreviousPage()) == null) {
                            previousPage = "";
                        }
                        linkedHashMap.put("previous_page", previousPage);
                        String aid = currentAweme.getAid();
                        if (aid != null) {
                            str3 = aid;
                        }
                        linkedHashMap.put("aid", str3);
                        if (C1693090u3E.LJIIJ(currentAweme)) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        linkedHashMap.put("has_paid", str);
                        linkedHashMap.put("access_key", C1693630u46.LIZ(currentAweme));
                        Video video = currentAweme.getVideo();
                        if (video == null) {
                            str2 = "[video is null]";
                        } else {
                            str2 = video.format;
                            if (str2 == null) {
                                str2 = "[unknown]";
                            }
                        }
                        linkedHashMap.put("format", str2);
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        if (((Boolean) PaymentPlayMonitorStackTraceSetting.LIZ.getValue()).booleanValue() && (true ^ C1693090u3E.LJIIJ(currentAweme)) && !PaymentStatusUtils.INSTANCE.isAwemePreview(currentAweme)) {
                            linkedHashMap2.put("trace", PaymentMonitor.LJI());
                        }
                        C1695430u70.LJI(currentAweme, "payment_play_request", "monitorRequestPlay", linkedHashMap, linkedHashMap2);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("payment_play_request", linkedHashMap, "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "monitorRequestPlay", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/feed/param/FeedParam;)V", "0");
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:42:0x00d6  */
                /* JADX WARN: Removed duplicated region for block: B:54:0x0124  */
                /* JADX WARN: Removed duplicated region for block: B:76:0x01f1  */
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LLLJ(com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam r26) {
                    /*
                        Method dump skipped, instructions count: 730
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1693590u42.LLLJ(com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam):void");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }
            });
        }
        if (((Boolean) FeedPaymentPreviewAutoOpenPageOptAB.LIZIZ.getValue()).booleanValue() && (fragment = getFragment()) != null && (viewLifecycleOwner = fragment.getViewLifecycleOwner()) != null) {
            this.a.feedPlayerContext().observer(viewLifecycleOwner, new FeedPlayContextObserver() { // from class: X.0mN4
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                public final long getFeedPlayerContextFlags() {
                    return FeedPlayContextObserver.FLAG_RenderFirstFrame | FeedPlayContextObserver.B0;
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void LI(FeedPausePlayParam feedPausePlayParam) {
                    FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void eN(FeedPlayingParam feedPlayingParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                    FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                    FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void wm(FeedResumeParam feedResumeParam) {
                    FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void yF(boolean z) {
                    FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void I1(FeedTryPreRenderParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void In(FeedPlayReadyParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Ks(FeedSeekStartParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void OG(FeedPlayReadyParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void PJ(FeedSeekEndParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void SL(FeedSubtitleInfoParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void a4(FeedPlayStopParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void yD(FeedResumePlayParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Na(FeedResumePlayParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    FeedPlayContextObserver.DefaultImpls.onResumePlay(this, param);
                    this.a.onResumePlay(param.getId());
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void j9(FeedFirstFrameParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
                    this.a.LLII(param.getId());
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }
            });
        }
        if (Intrinsics.areEqual(this.a.getFeedParamP().getEventType(), "playlet")) {
            C2209211BRs.LIZ(LJJLIIJ()).c.LJ("page_root", (Observer) this.F.getValue());
            C2209211BRs.LIZ(LJJLIIJ()).c.LIZJ(LJJLIIJ(), (Observer) this.F.getValue(), "page_root");
        }
        EventBusWrapper.register(this);
    }

    public final void LLIIIZ(Aweme aweme, String str) {
        C1692850u2q c1692850u2qLIZ;
        boolean zLJFF;
        IPaymentService iPaymentServiceLJIILJJIL;
        Aweme currentAweme;
        BaseListFragmentPanel baseListFragmentPanel;
        if (aweme == null) {
            return;
        }
        if ((TextUtils.isEmpty(this.u) || !TextUtils.equals(this.u, aweme.getAid())) && (c1692850u2qLIZ = PaymentVideoRefreshOptimizeII.LIZ()) != null && c1692850u2qLIZ.LJFF()) {
            return;
        }
        Aweme currentAweme2 = getCurrentAweme();
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("refresh_from", str);
        pairArr[1] = TuplesKt.to("need_refresh_aid", this.u);
        C1692850u2q c1692850u2qLIZ2 = PaymentVideoRefreshOptimizeII.LIZ();
        if (c1692850u2qLIZ2 != null) {
            zLJFF = c1692850u2qLIZ2.LJFF();
        } else {
            zLJFF = false;
        }
        pairArr[2] = TuplesKt.to("refresh_ui_after_first_frame", String.valueOf(zLJFF));
        C1695430u70.LJI(currentAweme2, "payment_video_refresh_ui_after_pay", "refreshUIAfterPay", MapsKt__MapsKt.mutableMapOf(pairArr), new LinkedHashMap());
        Disposable disposable = this.v;
        if (disposable != null) {
            disposable.dispose();
        }
        IPaymentService iPaymentServiceLJIILJJIL2 = PaymentService.LJIILJJIL();
        if (iPaymentServiceLJIILJJIL2 != null) {
            String aid = aweme.getAid();
            String paymentEntranceKey = this.a.getFeedParamP().getPaymentEntranceKey();
            Intrinsics.checkNotNullExpressionValue(paymentEntranceKey, "getPaymentEntranceKey(...)");
            InterfaceC1685090tqK interfaceC1685090tqKLJI = iPaymentServiceLJIILJJIL2.LJI(aid, paymentEntranceKey);
            if (interfaceC1685090tqKLJI != null) {
                interfaceC1685090tqKLJI.LJ(C1693090u3E.LJIIJ(aweme));
            }
        }
        this.a.feedPlayerContext().LJ().hidePlayIcon();
        Aweme currentAweme3 = getCurrentAweme();
        if (currentAweme3 != null && C1693080u3D.LIZLLL(currentAweme3) && ((currentAweme = getCurrentAweme()) == null || !C1693090u3E.LJIIIZ(currentAweme))) {
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
            if ((interfaceC1659530tB6 instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC1659530tB6) != null) {
                EventBusWrapper.post(new C1681480tkV(this.a.getFeedParamP().getPageType(), getCurrentAweme(), baseListFragmentPanel, this.a.getFeedParamP().getEventType()));
            }
        }
        Aweme currentAweme4 = getCurrentAweme();
        if (currentAweme4 != null && (iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL()) != null) {
            iPaymentServiceLJIILJJIL.LIZ(currentAweme4);
        }
        LJJIIJZLJL().h.setValue(Boolean.TRUE);
        this.u = "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x01f1, code lost:
    
        if (android.text.TextUtils.isEmpty(r0) == false) goto L139;
     */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0218 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0273 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0157 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008e  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean checkCanPlay(com.ss.android.ugc.aweme.feed.model.Aweme r21, int r22) {
        /*
            Method dump skipped, instructions count: 1022
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent.checkCanPlay(com.ss.android.ugc.aweme.feed.model.Aweme, int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJLIL(int r20, java.util.Map<java.lang.String, java.lang.String> r21) {
        /*
            Method dump skipped, instructions count: 1060
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent.LJLIL(int, java.util.Map):boolean");
    }

    public final void LJLJJLL(Aweme aweme, String str, String str2) {
        VideoItemParams videoItemParams;
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("from", str2);
        pairArr[1] = TuplesKt.to(Scene.SCENE_SERVICE, str);
        String enterFrom = this.a.getFeedParamP().getEnterFrom();
        String str3 = "";
        if (enterFrom == null) {
            enterFrom = "";
        }
        pairArr[2] = TuplesKt.to("enter_from", enterFrom);
        String previousPage = this.a.getFeedParamP().getPreviousPage();
        if (previousPage == null) {
            previousPage = "";
        }
        pairArr[3] = TuplesKt.to("previous_page", previousPage);
        String aid = aweme.getAid();
        if (aid != null) {
            str3 = aid;
        }
        pairArr[4] = TuplesKt.to("target_aid", str3);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        Disposable disposable = PaymentMonitor.LIZ;
        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
        if (currentViewHolderP != null) {
            videoItemParams = currentViewHolderP.getVideoItemParams();
        } else {
            videoItemParams = null;
        }
        PaymentMonitor.LJIIJJI(videoItemParams, mapMutableMapOf);
        LJJJJZI(aweme.getAid(), aweme, false, false, 0, mapMutableMapOf, this.a.getFeedParamP(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b4 A[LOOP:0: B:42:0x00ae->B:44:0x00b4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e5 A[LOOP:1: B:51:0x00df->B:53:0x00e5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLIIZ(com.ss.android.ugc.aweme.feed.model.Aweme r15, java.lang.String r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent.LLIIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, boolean):void");
    }

    @Override // X.C0LUL
    public final void LJJJJZI(String str, Aweme aweme, boolean z, boolean z2, int i, Map<String, String> map, FeedParam feedParam, C1693640u47 c1693640u47) {
        InterfaceC1688750twE interfaceC1688750twE;
        DmtStatusView statusView;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadNewData: ");
        sb.append(Log.getStackTraceString(new Throwable()));
        LLIILZL(StringBuilderCache.release(sb));
        ActivityResultCaller fragment = getFragment();
        if ((fragment instanceof InterfaceC1688750twE) && (interfaceC1688750twE = (InterfaceC1688750twE) fragment) != null && (statusView = interfaceC1688750twE.getStatusView()) != null) {
            statusView.showLoading();
        }
        C1681230tk6 c1681230tk6LJJIIJZLJL = LJJIIJZLJL();
        c1681230tk6LJJIIJZLJL.getClass();
        BuildersKt__Builders_commonKt.launch$default(QViewModelKt.getViewModelScope(c1681230tk6LJJIIJZLJL), null, null, new AbsChargeRefreshVM$loadDetailAweme$1(c1681230tk6LJJIIJZLJL, aweme, c1693640u47, str, map, feedParam, z, z2, i, null), 3, null);
    }
}
