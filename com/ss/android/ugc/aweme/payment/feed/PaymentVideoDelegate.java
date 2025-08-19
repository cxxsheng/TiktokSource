package com.ss.android.ugc.aweme.payment.feed;

import X.C1670160tSF;
import X.C1681230tk6;
import X.C1684710tpi;
import X.C1693080u3D;
import X.C1693640u47;
import X.C1693650u48;
import X.C1693930u4a;
import X.C1693940u4b;
import X.C1694220u53;
import X.C1694230u54;
import X.C1694240u55;
import X.C1694250u56;
import X.C1695330u6q;
import X.C1695390u6w;
import X.C1695430u70;
import X.C1CZ5;
import X.C960790b06;
import X.C960800b07;
import X.C964790b6Y;
import X.InterfaceC1672340tVl;
import X.InterfaceC1684530tpQ;
import X.InterfaceC1685090tqK;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.GoldBoosterKtxKt;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.mix.service.ActivityStartService;
import com.ss.android.ugc.aweme.mix.service.IMixActivityStartService;
import com.ss.android.ugc.aweme.payment.experiment.GotoPlayletPageAfterOneMoreAdExperiment;
import com.ss.android.ugc.aweme.payment.experiment.IAARefreshTimeOptimize;
import com.ss.android.ugc.aweme.payment.experiment.PaymentPlayMonitorEnable;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.OrderType;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.PayStatus;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.UnlockType;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.VideoType;
import com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor;
import com.ss.android.ugc.aweme.payment.util.PaidContentStatusMap;
import com.ss.android.ugc.aweme.playlet.service.IPlayletActivityStartService;
import com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService;
import com.ss.android.ugc.aweme.playlet.service.IRecommondSeriesFlowVMService;
import com.ss.android.ugc.aweme.playlet.service.PlayletHelperService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.playlet.service.RecommendSeriesFlowVMService;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes28.dex */
public final class PaymentVideoDelegate implements InterfaceC1672340tVl {
    public final Fragment LIZ;
    public final VideoItemParams LIZIZ;
    public final Context LIZJ;
    public InterfaceC1685090tqK LIZLLL;
    public InterfaceC1684530tpQ LJ;
    public Aweme LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public boolean LJIIIIZZ;
    public final PaymentVideoDelegate$paymentStatusListener$1 LJIIIZ;
    public boolean LJIIJ;

    public final FragmentActivity LIZ() {
        return (FragmentActivity) this.LJI.getValue();
    }

    @Override // X.InterfaceC1672340tVl
    public final void unBind() {
        if (this.LJIIIIZZ) {
            this.LJIIJ = true;
        } else {
            LJ();
        }
    }

    public final void LJ() {
        InterfaceC1684530tpQ interfaceC1684530tpQ = this.LJ;
        if (interfaceC1684530tpQ != null) {
            interfaceC1684530tpQ.reset();
        }
        this.LJ = null;
        InterfaceC1685090tqK interfaceC1685090tqK = this.LIZLLL;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.release();
        }
        this.LIZLLL = null;
        this.LJFF = null;
    }

    @Override // X.InterfaceC1672340tVl
    public final void onDestroyView() {
        Aweme aweme;
        Disposable disposable = PaymentMonitor.LIZ;
        VideoItemParams videoItemParams = this.LIZIZ;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        PaymentMonitor.LJIIIZ(aweme, this.LIZIZ, "leave_container");
        if (this.LJIIIIZZ) {
            this.LJIIJ = true;
        } else {
            LJ();
        }
    }

    public final String LIZJ() {
        String eventType;
        int iHashCode;
        FeedParam feedParamLJJ;
        StringBuilder sb = StringBuilderCache.get();
        VideoItemParams videoItemParams = this.LIZIZ;
        if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null) {
            eventType = feedParamLJJ.getEventType();
        } else {
            eventType = null;
        }
        sb.append(eventType);
        sb.append('_');
        Fragment fragment = this.LIZ;
        if (fragment != null) {
            iHashCode = fragment.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1672340tVl
    public final void onViewHolderUnSelected() {
        Aweme aweme;
        if (!this.LJIIIIZZ) {
            InterfaceC1685090tqK interfaceC1685090tqK = this.LIZLLL;
            if (interfaceC1685090tqK != null) {
                interfaceC1685090tqK.LJJII(this.LJIIIZ);
            }
            InterfaceC1685090tqK interfaceC1685090tqK2 = this.LIZLLL;
            if (interfaceC1685090tqK2 != null) {
                interfaceC1685090tqK2.onHide();
            }
            InterfaceC1684530tpQ interfaceC1684530tpQ = this.LJ;
            if (interfaceC1684530tpQ != null) {
                interfaceC1684530tpQ.reset();
            }
        }
        Disposable disposable = PaymentMonitor.LIZ;
        VideoItemParams videoItemParams = this.LIZIZ;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        PaymentMonitor.LJIIIZ(aweme, this.LIZIZ, "unselect");
    }

    @Override // X.InterfaceC1672340tVl
    public final void LIZIZ() {
        Aweme aweme;
        String eventType;
        FeedParam feedParamLJJ;
        String previousPage;
        FeedParam feedParamLJJ2;
        FeedParam feedParamLJJ3;
        InterfaceC1685090tqK interfaceC1685090tqK;
        C1695330u6q c1695330u6qLIZIZ;
        Aweme aweme2;
        VideoItemParams videoItemParams = this.LIZIZ;
        Aweme aweme3 = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        LIZLLL(aweme);
        InterfaceC1685090tqK interfaceC1685090tqK2 = this.LIZLLL;
        if (interfaceC1685090tqK2 != null) {
            interfaceC1685090tqK2.LIZLLL(this.LJIIIZ);
        }
        if (!this.LJIIIIZZ && (interfaceC1685090tqK = this.LIZLLL) != null) {
            VideoItemParams videoItemParams2 = this.LIZIZ;
            if (videoItemParams2 != null && (aweme2 = videoItemParams2.getAweme()) != null) {
                c1695330u6qLIZIZ = C1695390u6w.LIZIZ(aweme2);
            } else {
                c1695330u6qLIZIZ = null;
            }
            interfaceC1685090tqK.LJIJJ(c1695330u6qLIZIZ);
        }
        InterfaceC1685090tqK interfaceC1685090tqK3 = this.LIZLLL;
        if (interfaceC1685090tqK3 != null) {
            interfaceC1685090tqK3.onShow();
        }
        InterfaceC1684530tpQ interfaceC1684530tpQ = this.LJ;
        if (interfaceC1684530tpQ != null) {
            interfaceC1684530tpQ.LIZ();
        }
        Disposable disposable = PaymentMonitor.LIZ;
        VideoItemParams videoItemParams3 = this.LIZIZ;
        if (videoItemParams3 != null) {
            aweme3 = videoItemParams3.getAweme();
        }
        VideoItemParams videoItemParams4 = this.LIZIZ;
        if (PaymentPlayMonitorEnable.LIZ() && aweme3 != null) {
            PaidContentStatusMap paidContentStatusMap = PaidContentStatusMap.INSTANCE;
            String aid = aweme3.getAid();
            paidContentStatusMap.getClass();
            C1693650u48 c1693650u48LJ = PaidContentStatusMap.LJ(aid);
            if (c1693650u48LJ != null) {
                Long l = c1693650u48LJ.LJIIIIZZ;
                if (l == null || l.longValue() < 0) {
                    c1693650u48LJ.LJIIIIZZ = Long.valueOf(System.currentTimeMillis());
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String str = "";
                if (videoItemParams4 == null || (((feedParamLJJ2 = videoItemParams4.LJJ()) == null || (eventType = feedParamLJJ2.getEnterFrom()) == null) && ((feedParamLJJ3 = videoItemParams4.LJJ()) == null || (eventType = feedParamLJJ3.getEventType()) == null))) {
                    eventType = "";
                }
                linkedHashMap.put("enter_from", eventType);
                if (videoItemParams4 != null && (feedParamLJJ = videoItemParams4.LJJ()) != null && (previousPage = feedParamLJJ.getPreviousPage()) != null) {
                    str = previousPage;
                }
                linkedHashMap.put("previous_page", str);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.putAll(PaymentMonitor.LJII(aweme3, "show"));
                C1695430u70.LJI(aweme3, "payment_show_video_after_pay", "monitorPlay", linkedHashMap, linkedHashMap2);
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.putAll(linkedHashMap);
                linkedHashMap3.putAll(linkedHashMap2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("payment_show_video_after_pay", linkedHashMap3, "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor", "monitorShowPaymentVideo", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;)V", "0");
            }
        }
    }

    @Override // X.InterfaceC1672340tVl
    public final void bind(Aweme aweme) {
        LIZLLL(aweme);
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme r15) {
        /*
            Method dump skipped, instructions count: 755
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.feed.PaymentVideoDelegate.LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.ss.android.ugc.aweme.payment.feed.PaymentVideoDelegate$paymentStatusListener$1] */
    public PaymentVideoDelegate(Fragment fragment, VideoItemParams videoItemParams, Context context) {
        this.LIZ = fragment;
        this.LIZIZ = videoItemParams;
        this.LIZJ = context;
        VideoType.AWEME.getType();
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 755));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 756));
        this.LJIIIZ = new C1CZ5() { // from class: com.ss.android.ugc.aweme.payment.feed.PaymentVideoDelegate$paymentStatusListener$1
            @Override // X.C1CZ5
            public final void LJI(Long l) {
            }

            @Override // X.C1CZ5
            public final void LJIJI() {
            }

            @Override // X.C1CZ5
            public final void LJLJJI(C1670160tSF params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJII(C960790b06 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJIIJ(C960800b07 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJIILIIL(C1684710tpi params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJIILJJIL(C1695330u6q paymentData) {
                Intrinsics.checkNotNullParameter(paymentData, "paymentData");
            }

            @Override // X.C1CZ5
            public final void LJJJLZIJ(C964790b6Y params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJJ(C1694230u54 params) {
                NextLiveData<C1694240u55> nextLiveData;
                Intrinsics.checkNotNullParameter(params, "params");
                C1694240u55 c1694240u55 = new C1694240u55();
                PaymentVideoDelegate paymentVideoDelegate = this.a;
                c1694240u55.LIZ = UnlockType.UNLOCK_PROGRESS.getType();
                int iHashCode = 0;
                c1694240u55.LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(params.LIZIZ, Integer.valueOf(params.LIZ)));
                FragmentActivity fragmentActivityLIZ = paymentVideoDelegate.LIZ();
                if (fragmentActivityLIZ != null) {
                    iHashCode = fragmentActivityLIZ.hashCode();
                }
                c1694240u55.LJFF = String.valueOf(iHashCode);
                c1694240u55.LIZJ = params.LIZJ;
                c1694240u55.LIZLLL = params.LIZLLL;
                c1694240u55.LJ = params.LJ;
                C1681230tk6 c1681230tk6 = (C1681230tk6) this.a.LJII.getValue();
                if (c1681230tk6 != null && (nextLiveData = c1681230tk6.c) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("更新解锁进度，");
                    sb.append(params);
                    sb.append(' ');
                    ALog.i("PaymentVideoDelegate", StringBuilderCache.release(sb));
                    nextLiveData.postValue(c1694240u55);
                }
            }

            @Override // X.C1CZ5
            public final void LJFF(C1694220u53 params) {
                List<Integer> list;
                C1693640u47 c1693640u47;
                int type;
                OrderType orderType;
                int iHashCode;
                String aid;
                LifecycleCoroutineScope lifecycleScope;
                LifecycleCoroutineScope lifecycleScope2;
                Intrinsics.checkNotNullParameter(params, "params");
                String str = params.LIZLLL;
                if (str == null || str.length() == 0 || (list = params.LIZIZ) == null || list.isEmpty() || params.LIZ == 2) {
                    return;
                }
                Log.i("PaymentVideoDelegate", "use flow with new payment struct");
                PaymentVideoDelegate paymentVideoDelegate = this.a;
                Integer num = params.LJFF;
                String str2 = params.LJ;
                paymentVideoDelegate.getClass();
                int type2 = VideoType.SERIES.getType();
                if (num != null && num.intValue() == type2) {
                    C1693940u4b c1693940u4b = new C1693940u4b();
                    c1693940u4b.LJIIZILJ = str2;
                    c1693640u47 = c1693940u4b;
                } else {
                    int type3 = VideoType.MIX.getType();
                    if (num != null && num.intValue() == type3) {
                        C1693930u4a c1693930u4a = new C1693930u4a();
                        c1693930u4a.LJIIZILJ = str2;
                        c1693640u47 = c1693930u4a;
                    } else {
                        c1693640u47 = new C1693640u47();
                    }
                }
                PaymentVideoDelegate paymentVideoDelegate2 = this.a;
                c1693640u47.LIZ = PayStatus.SUCCESS.getType();
                c1693640u47.LIZIZ = params.LIZLLL;
                Integer num2 = params.LJFF;
                if (num2 != null) {
                    type = num2.intValue();
                } else {
                    type = VideoType.AWEME.getType();
                }
                c1693640u47.LIZJ = type;
                List<Integer> arrayList = params.LIZIZ;
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                c1693640u47.LJFF = arrayList;
                List<String> list2 = params.LIZJ;
                Intrinsics.checkNotNullParameter(list2, "<set-?>");
                c1693640u47.LJIILL = list2;
                List<Integer> list3 = params.LIZIZ;
                if (list3 != null && list3.size() > 1) {
                    orderType = OrderType.MULTIPLE_CONTENT;
                } else {
                    orderType = OrderType.SINGLE_CONTENT;
                }
                c1693640u47.LIZLLL = orderType.getType();
                FragmentActivity fragmentActivityLIZ = paymentVideoDelegate2.LIZ();
                if (fragmentActivityLIZ != null) {
                    iHashCode = fragmentActivityLIZ.hashCode();
                } else {
                    iHashCode = 0;
                }
                c1693640u47.LJ = String.valueOf(iHashCode);
                c1693640u47.LJI = Boolean.TRUE;
                c1693640u47.LJIIJJI = "iaa";
                PaymentMonitor.LJIILIIL(c1693640u47, "iaa");
                List<String> list4 = c1693640u47.LJIILL;
                Aweme aweme = this.a.LJFF;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (CollectionsKt___CollectionsKt.contains(list4, aid)) {
                    Aweme aweme2 = this.a.LJFF;
                    if (C1693080u3D.LIZJ(aweme2) || C1693080u3D.LIZIZ(2, aweme2) || C1693080u3D.LIZIZ(7, aweme2)) {
                        this.a.LJIIIIZZ = true;
                    }
                }
                FragmentActivity fragmentActivityLIZ2 = this.a.LIZ();
                if (fragmentActivityLIZ2 != null && (lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(fragmentActivityLIZ2)) != null) {
                    BuildersKt__Builders_commonKt.launch$default(lifecycleScope2, null, null, new PaymentVideoDelegate$paymentStatusListener$1$onHasFullRight$1(this.a, c1693640u47, params, null), 3, null);
                }
                FragmentActivity fragmentActivityLIZ3 = this.a.LIZ();
                if (fragmentActivityLIZ3 != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragmentActivityLIZ3)) != null) {
                    lifecycleScope.launchWhenResumed(new PaymentVideoDelegate$paymentStatusListener$1$onHasFullRight$2(this.a, params, null));
                }
            }

            @Override // X.C1CZ5
            public final void LJJI(C1694220u53 params) {
                String eventType;
                boolean z;
                IMixActivityStartService iMixActivityStartServiceLIZIZ;
                String eventType2;
                String mixId;
                String aid;
                MixStruct mixInfo;
                MixStatisStruct mixStatisStruct;
                String string;
                FeedParam feedParamLJJ;
                String seriesId;
                String eventType3;
                Long lValueOf;
                ViewModel viewModelLIZIZ;
                boolean z2;
                String aid2;
                String seriesId2;
                String seriesId3;
                String seriesId4;
                String seriesId5;
                FeedParam feedParamLJJ2;
                VideoItemParams videoItemParams2;
                IPlayletHelperService iPlayletHelperServiceLJJJI;
                Aweme aweme;
                FeedParam feedParamLJJ3;
                Intrinsics.checkNotNullParameter(params, "params");
                VideoItemParams videoItemParams3 = this.a.LIZIZ;
                String seriesId6 = null;
                if (videoItemParams3 != null && (feedParamLJJ3 = videoItemParams3.LJJ()) != null) {
                    eventType = feedParamLJJ3.getEventType();
                } else {
                    eventType = null;
                }
                PaymentVideoDelegate paymentVideoDelegate = this.a;
                if (paymentVideoDelegate.LJIIIIZZ && paymentVideoDelegate.LJIIJ) {
                    paymentVideoDelegate.LJIIIIZZ = false;
                    Handler mainThreadHandler = GoldBoosterKtxKt.getMainThreadHandler();
                    final PaymentVideoDelegate paymentVideoDelegate2 = this.a;
                    mainThreadHandler.post(new Runnable() { // from class: X.0u3A
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            paymentVideoDelegate2.LJ();
                        }
                    });
                }
                if (!Intrinsics.areEqual(eventType, "playlet") && !Intrinsics.areEqual(eventType, "compilation_play")) {
                    Aweme aweme2 = this.a.LJFF;
                    if ((aweme2 != null && !aweme2.isSeriesAweme() && (aweme = this.a.LJFF) != null && !aweme.isMixAweme()) || params.LJII <= 1 || !((Boolean) GotoPlayletPageAfterOneMoreAdExperiment.LIZ.getValue()).booleanValue()) {
                        return;
                    }
                    Aweme aweme3 = this.a.LJFF;
                    if (aweme3 != null && aweme3.isSeriesAweme()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String str = "";
                    if (z) {
                        C1694250u56 c1694250u56LIZ = IAARefreshTimeOptimize.LIZ();
                        if (c1694250u56LIZ != null && c1694250u56LIZ.LIZ() && (videoItemParams2 = this.a.LIZIZ) != null && (iPlayletHelperServiceLJJJI = PlayletHelperService.LJJJI()) != null) {
                            iPlayletHelperServiceLJJJI.LIZLLL(videoItemParams2);
                        }
                        IPlayletActivityStartService iPlayletActivityStartServiceActivity = PlayletServiceProvider.INSTANCE.activity();
                        Context context2 = this.a.LIZJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("aweme://playlet?playlet_id=");
                        Aweme aweme4 = this.a.LJFF;
                        if (aweme4 != null) {
                            seriesId = aweme4.getSeriesId();
                        } else {
                            seriesId = null;
                        }
                        sb.append(seriesId);
                        sb.append("&from=");
                        VideoItemParams videoItemParams4 = this.a.LIZIZ;
                        if (videoItemParams4 != null && (feedParamLJJ2 = videoItemParams4.LJJ()) != null) {
                            eventType3 = feedParamLJJ2.getEventType();
                        } else {
                            eventType3 = null;
                        }
                        sb.append(eventType3);
                        sb.append("&enter_method=video&from_order=");
                        Aweme aweme5 = this.a.LJFF;
                        if (aweme5 != null) {
                            lValueOf = Long.valueOf(aweme5.getSeriesCurrentEpisode());
                        } else {
                            lValueOf = null;
                        }
                        sb.append(lValueOf);
                        sb.append("&hide_panel=1");
                        Uri.Builder builderBuildUpon = Uri.parse(StringBuilderCache.release(sb)).buildUpon();
                        PaymentVideoDelegate paymentVideoDelegate3 = this.a;
                        HashMap map = new HashMap();
                        IRecommondSeriesFlowVMService iRecommondSeriesFlowVMServiceLJIIIIZZ = RecommendSeriesFlowVMService.LJIIIIZZ();
                        if (iRecommondSeriesFlowVMServiceLJIIIIZZ != null) {
                            viewModelLIZIZ = iRecommondSeriesFlowVMServiceLJIIIIZZ.LIZIZ(paymentVideoDelegate3.LIZ);
                            Aweme aweme6 = paymentVideoDelegate3.LJFF;
                            if (aweme6 != null) {
                                seriesId5 = aweme6.getSeriesId();
                            } else {
                                seriesId5 = null;
                            }
                            String strLJFF = iRecommondSeriesFlowVMServiceLJIIIIZZ.LJFF(seriesId5, viewModelLIZIZ);
                            if (strLJFF != null) {
                                map.put("pre_current_episode", strLJFF);
                            }
                        } else {
                            viewModelLIZIZ = null;
                        }
                        builderBuildUpon.appendQueryParameter("log_extra", FormatExtensionKtKt.toJSONString(map));
                        if (iRecommondSeriesFlowVMServiceLJIIIIZZ != null) {
                            Aweme aweme7 = paymentVideoDelegate3.LJFF;
                            if (aweme7 != null) {
                                seriesId3 = aweme7.getSeriesId();
                            } else {
                                seriesId3 = null;
                            }
                            String strLIZ = iRecommondSeriesFlowVMServiceLJIIIIZZ.LIZ(seriesId3, viewModelLIZIZ);
                            if (strLIZ != null) {
                                builderBuildUpon.appendQueryParameter("recommend_info", strLIZ);
                            }
                            Aweme aweme8 = paymentVideoDelegate3.LJFF;
                            if (aweme8 != null) {
                                seriesId4 = aweme8.getSeriesId();
                            } else {
                                seriesId4 = null;
                            }
                            String strLJ = iRecommondSeriesFlowVMServiceLJIIIIZZ.LJ(seriesId4, viewModelLIZIZ);
                            if (strLJ != null) {
                                builderBuildUpon.appendQueryParameter("advertise_param", strLJ);
                            }
                        }
                        if (Intrinsics.areEqual(eventType, "homepage_hot") && iRecommondSeriesFlowVMServiceLJIIIIZZ != null) {
                            Aweme aweme9 = paymentVideoDelegate3.LJFF;
                            if (aweme9 != null) {
                                seriesId2 = aweme9.getSeriesId();
                            } else {
                                seriesId2 = null;
                            }
                            Integer numLIZLLL = iRecommondSeriesFlowVMServiceLJIIIIZZ.LIZLLL(seriesId2, viewModelLIZIZ);
                            if (numLIZLLL != null) {
                                builderBuildUpon.appendQueryParameter("pre_current_series_material_type", String.valueOf(numLIZLLL.intValue()));
                            }
                            Aweme aweme10 = paymentVideoDelegate3.LJFF;
                            if (aweme10 != null) {
                                seriesId6 = aweme10.getSeriesId();
                            }
                            Long lLIZJ = iRecommondSeriesFlowVMServiceLJIIIIZZ.LIZJ(seriesId6, viewModelLIZIZ);
                            if (lLIZJ != null) {
                                builderBuildUpon.appendQueryParameter("pre_current_series_aweme_index", String.valueOf(lLIZJ.longValue()));
                            }
                        }
                        builderBuildUpon.appendQueryParameter("enter_method_for_performance", "iaa_unlock");
                        C1694250u56 c1694250u56LIZ2 = IAARefreshTimeOptimize.LIZ();
                        if (c1694250u56LIZ2 != null && c1694250u56LIZ2.LIZLLL()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            Aweme aweme11 = paymentVideoDelegate3.LJFF;
                            if (aweme11 != null && (aid2 = aweme11.getAid()) != null) {
                                str = aid2;
                            }
                            builderBuildUpon.appendQueryParameter("aid", str);
                            builderBuildUpon.appendQueryParameter("force_use_prerender", ProfileManager.VERSION);
                        }
                        C1694250u56 c1694250u56LIZ3 = IAARefreshTimeOptimize.LIZ();
                        if (c1694250u56LIZ3 != null && c1694250u56LIZ3.LIZ()) {
                            builderBuildUpon.appendQueryParameter("enable_transfer_anim", ProfileManager.VERSION);
                        }
                        iPlayletActivityStartServiceActivity.LIZ(context2, builderBuildUpon.build(), true);
                        return;
                    }
                    Aweme aweme12 = this.a.LJFF;
                    if (aweme12 != null && aweme12.isMixAweme()) {
                        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMixActivityStartService.class, false);
                        if (serviceFromMap != null) {
                            iMixActivityStartServiceLIZIZ = (IMixActivityStartService) serviceFromMap;
                        } else {
                            iMixActivityStartServiceLIZIZ = ActivityStartService.LIZIZ();
                        }
                        Context context3 = this.a.LIZJ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("aweme://mix_video/panel_table?hide_panel=1&previous_page=");
                        VideoItemParams videoItemParams5 = this.a.LIZIZ;
                        if (videoItemParams5 != null && (feedParamLJJ = videoItemParams5.LJJ()) != null) {
                            eventType2 = feedParamLJJ.getEventType();
                        } else {
                            eventType2 = null;
                        }
                        sb2.append(eventType2);
                        sb2.append("_video&from_order=");
                        Aweme aweme13 = this.a.LJFF;
                        if (aweme13 != null && (mixInfo = aweme13.getMixInfo()) != null && (mixStatisStruct = mixInfo.statis) != null && (string = Long.valueOf(mixStatisStruct.currentEpisode).toString()) != null) {
                            str = string;
                        }
                        sb2.append(str);
                        sb2.append("&mix_id=");
                        Aweme aweme14 = this.a.LJFF;
                        if (aweme14 != null) {
                            mixId = aweme14.getMixId();
                        } else {
                            mixId = null;
                        }
                        sb2.append(mixId);
                        sb2.append("&group_id=");
                        Aweme aweme15 = this.a.LJFF;
                        if (aweme15 != null) {
                            aid = aweme15.getAid();
                        } else {
                            aid = null;
                        }
                        sb2.append(aid);
                        iMixActivityStartServiceLIZIZ.LIZ(context3, Uri.parse(StringBuilderCache.release(sb2)), null);
                    }
                }
            }
        };
    }
}
