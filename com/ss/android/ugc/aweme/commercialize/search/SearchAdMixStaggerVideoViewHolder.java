package com.ss.android.ugc.aweme.commercialize.search;

import X.C0Y11;
import X.C0Y1L;
import X.C0YUJ;
import X.C1975207hj;
import X.C785490Ukq;
import X.C863750Xnm;
import X.C867130XtE;
import X.C867170XtI;
import X.C867530Xts;
import X.C867540Xtt;
import X.C867550Xtu;
import X.C867670Xu6;
import X.C867890XuS;
import X.C869160XwV;
import X.C870250XyG;
import X.C872910Y6c;
import X.C876050YIe;
import X.C877410YNk;
import X.C877420YNl;
import X.C901003Xh;
import X.InterfaceC862670Xm2;
import X.InterfaceC866220Xrl;
import X.InterfaceC867510Xtq;
import X.InterfaceC868510XvS;
import X.InterfaceC869450Xwy;
import X.InterfaceC872300Y3t;
import X.InterfaceC872790Y5q;
import Y.ACListenerS34S0200000_21;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS58S0100000_21;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdDCOptimizationAB;
import com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback;
import com.ss.android.ugc.aweme.commercialize.search.SearchAdMixStaggerVideoViewHolder;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdDataService;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdDataService;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.block.StaggerVideoBottomBlock;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.widget.StaggerVideoItemActionHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.search.SearchData;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.h;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchAdFeedbackMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowVideoMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchAdMixStaggerVideoViewHolder extends C867130XtE implements InterfaceC862670Xm2 {
    public static final C867550Xtu x1 = new C867550Xtu();
    public final boolean H0;
    public final Lazy L0;
    public SearchMixFeed P0;
    public boolean V0;

    /* renamed from: Y, reason: collision with root package name */
    public C867530Xts f9204Y;
    public C867540Xtt Z;
    public InterfaceC868510XvS b1;
    public final C867670Xu6 g1;
    public final C867890XuS p1;
    public final Lazy u1;
    public int v1;

    @Override // X.C867130XtE
    public final void I2() {
    }

    @Override // X.C867130XtE
    public final void J2() {
    }

    @Override // X.C867130XtE, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public final boolean p2() {
        return false;
    }

    @Override // X.C867130XtE, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public final void z2() {
    }

    @Override // X.C867130XtE
    public final void LJIIIZ() {
        N2();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public final void i2() {
        N2();
    }

    @Override // X.InterfaceC862670Xm2
    public final String b() {
        this.g1.getClass();
        return "ad";
    }

    @Override // X.InterfaceC862670Xm2
    public final String getTokenType() {
        return this.g1.LJ();
    }

    @Override // X.C867130XtE, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public final StaggerVideoBottomBlock o2() {
        return new C867170XtI(this.i);
    }

    public final InterfaceC869450Xwy L2() {
        return (InterfaceC869450Xwy) this.u1.getValue();
    }

    @Override // X.C867130XtE
    public final void D2() {
        C867670Xu6 c867670Xu6 = this.g1;
        c867670Xu6.getClass();
        SearchResultShowVideoMobEvent searchResultShowVideoMobEvent = new SearchResultShowVideoMobEvent(c867670Xu6.a, c867670Xu6.LJJJIL());
        c867670Xu6.LIZIZ(searchResultShowVideoMobEvent);
        SearchAdDataUtils.INSTANCE.appendAdParam(searchResultShowVideoMobEvent, c867670Xu6.a);
        searchResultShowVideoMobEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public final void t2() {
        InterfaceC869450Xwy interfaceC869450XwyL2 = L2();
        if (interfaceC869450XwyL2 != null) {
            interfaceC869450XwyL2.getLog();
            C872910Y6c.LIZ.LIZ(AwemeRawAdExtensions.LIZIZ(this.z), UGCMonitor.TYPE_VIDEO);
        }
    }

    @Override // X.C867130XtE
    public final void G2() {
        if (C1975207hj.LIZ(this.z)) {
            C0Y1L.LIZIZ().LJFF = 0;
            this.v1 = C0Y1L.LIZIZ().LJFF;
            C0Y1L.LIZIZ().LJI = false;
            InterfaceC869450Xwy interfaceC869450XwyL2 = L2();
            if (interfaceC869450XwyL2 != null) {
                interfaceC869450XwyL2.LIZLLL();
            }
        }
    }

    @Override // X.C867130XtE
    public final void LJJLIIIJLJLI() {
        if (!this.V0) {
            C869160XwV.LIZ(this.P0);
            this.v1 = C0Y1L.LIZIZ().LJFF;
            InterfaceC869450Xwy interfaceC869450XwyL2 = L2();
            if (interfaceC869450XwyL2 != null) {
                interfaceC869450XwyL2.LIZJ();
            }
            InterfaceC869450Xwy interfaceC869450XwyL22 = L2();
            if (interfaceC869450XwyL22 != null) {
                interfaceC869450XwyL22.getLog();
                C872910Y6c.LIZ.LJIIIIZZ(this.z);
            }
            this.V0 = true;
        }
    }

    public final void M2() {
        if (h.LIZ()) {
            StaggerVideoItemActionHelper staggerVideoItemActionHelper = this.E;
            if (staggerVideoItemActionHelper != null) {
                staggerVideoItemActionHelper.LIZJ();
            }
            InterfaceC869450Xwy interfaceC869450XwyL2 = L2();
            if (interfaceC869450XwyL2 != null) {
                interfaceC869450XwyL2.getLog();
                C872910Y6c.LIZ.LIZ(AwemeRawAdExtensions.LIZIZ(this.z), "blank");
            }
        }
    }

    public final void N2() {
        InterfaceC869450Xwy interfaceC869450XwyL2;
        InterfaceC869450Xwy interfaceC869450XwyL22;
        long currentPosition;
        if (this.V0) {
            InterfaceC869450Xwy interfaceC869450XwyL23 = L2();
            if (interfaceC869450XwyL23 != null) {
                interfaceC869450XwyL23.LIZ();
            }
            Aweme aweme = this.z;
            if (aweme != null && (((interfaceC869450XwyL2 = L2()) == null || !interfaceC869450XwyL2.LJIILJJIL()) && (interfaceC869450XwyL22 = L2()) != null)) {
                interfaceC869450XwyL22.getLog();
                C872910Y6c c872910Y6c = C872910Y6c.LIZ;
                SearchVideoView searchVideoView = this.q;
                long videoLength = 0;
                if (searchVideoView != null) {
                    currentPosition = searchVideoView.getCurrentPosition();
                } else {
                    currentPosition = 0;
                }
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                Video video = aweme.getVideo();
                if (video != null) {
                    videoLength = video.getVideoLength();
                }
                c872910Y6c.LJI(currentPosition, awemeRawAdLIZIZ, videoLength, this.v1 + 1);
            }
            this.V0 = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.AbsSearchStaggerViewHolder, X.InterfaceC869950Xxm
    public final void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        param.LJIL(AFLambdaS378S0000000_20.get$arr$(77));
        super.LJJII(param);
        C867670Xu6 c867670Xu6 = this.g1;
        c867670Xu6.getClass();
        c867670Xu6.c = param;
    }

    @Subscribe
    public final void logResultClick(C870250XyG event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C876050YIe.LJIIIIZZ(LJJJIL(), AwemeRawAdExtensions.LIZIZ(this.z), event.LIZ, C877410YNk.LJIIJ(this.z));
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public final void s2(ViewStub viewStub) {
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        viewStub.setLayoutResource(R.layout.__res_0x7f0d3177);
        this.f9204Y = new C867530Xts(C863750Xnm.LIZ(viewStub));
    }

    @Override // X.C867130XtE
    public final void onPlayCompleted(String str) {
        if (!C1975207hj.LIZ(this.z)) {
            return;
        }
        InterfaceC869450Xwy interfaceC869450XwyL2 = L2();
        if (interfaceC869450XwyL2 != null) {
            interfaceC869450XwyL2.onPlayCompleted();
        }
        this.v1++;
        C0Y1L.LIZIZ().LJFF = this.v1;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public final void r2(ViewStub viewStub) {
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        viewStub.setLayoutResource(R.layout.__res_0x7f0d30ab);
        C863750Xnm.LIZ(viewStub).setPadding((int) C901003Xh.LIZ(8.0f), (int) C901003Xh.LIZ(8.0f), (int) C901003Xh.LIZ(8.0f), 0);
    }

    @Override // X.C867130XtE
    public final void onPlayProgressChange(String str, long j, long j2) {
        InterfaceC869450Xwy interfaceC869450XwyL2 = L2();
        if (interfaceC869450XwyL2 != null) {
            interfaceC869450XwyL2.onPlayProgressChange(str, j, j2);
        }
    }

    public final void K2(SearchMixFeed searchMixFeed, InterfaceC868510XvS interfaceC868510XvS, SearchResultParam searchResultParam, int i) {
        Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
        this.P0 = searchMixFeed;
        this.b1 = interfaceC868510XvS;
        j2(searchMixFeed.getAweme(), interfaceC868510XvS, searchResultParam, i);
        Aweme aweme = searchMixFeed.getAweme();
        if (aweme != null) {
            this.g1.LIZ(aweme, LJJJIL(), i);
            C867530Xts c867530Xts = this.f9204Y;
            if (c867530Xts != null) {
                c867530Xts.LIZ(aweme);
            }
            C867540Xtt c867540Xtt = this.Z;
            if (c867540Xtt != null) {
                c867540Xtt.LIZ(aweme);
            }
        }
        View view = this.p;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 1683));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0Xtr] */
    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public final void j2(Aweme aweme, InterfaceC868510XvS interfaceC868510XvS, SearchResultParam searchResultParam, int i) throws JSONException {
        String creativeIdStr;
        if (aweme != null) {
            SearchData searchDataLIZ = C877420YNl.LIZ(aweme);
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
            } else {
                creativeIdStr = null;
            }
            searchDataLIZ.setSearchResultId(creativeIdStr);
            searchDataLIZ.setMixAdVideo(true);
            InterfaceC867510Xtq interfaceC867510Xtq = (InterfaceC867510Xtq) this.L0.getValue();
            if (interfaceC867510Xtq != 0) {
                View view = this.i;
                ItemMobParam itemMobParamLJJJIL = LJJJIL();
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("rank", Integer.valueOf(getPosition()));
                jSONObject.putOpt("search_keyword", itemMobParamLJJJIL.LJFF);
                jSONObject.putOpt("search_id", itemMobParamLJJJIL.LJIIL);
                interfaceC867510Xtq.LIZ(view, jSONObject, aweme, new C0YUJ() { // from class: X.0Xtr
                    @Override // X.C0YUJ
                    public final void LIZ() {
                    }

                    @Override // X.C0YUJ
                    public final void onFail() {
                        C867540Xtt c867540Xtt = this.LIZ.Z;
                        if (c867540Xtt != null) {
                            c867540Xtt.LIZ.setVisibility(8);
                        }
                        C867530Xts c867530Xts = this.LIZ.f9204Y;
                        if (c867530Xts != null) {
                            c867530Xts.LJ = false;
                            c867530Xts.LIZ.setVisibility(0);
                        }
                        StaggerVideoBottomBlock staggerVideoBottomBlock = this.LIZ.D;
                        if (staggerVideoBottomBlock != null) {
                            Lazy lazy = MixMultiColumnExperiment.LIZ;
                            staggerVideoBottomBlock.LJIIIIZZ.setMaxLines(1);
                        }
                    }
                }, MixMultiColumnExperiment.LIZJ, AFLambdaS319S0000000_21.get$arr$(45));
            }
        }
        if (this.H0 && MixMultiColumnExperiment.LIZJ) {
            int iLIZ = (int) C901003Xh.LIZ(4.0f);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.a_9_res_0x7f0a0cbd);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, iLIZ, 0, iLIZ);
            }
        }
        super.j2(aweme, interfaceC868510XvS, searchResultParam, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0XuS] */
    public SearchAdMixStaggerVideoViewHolder(final View itemView, Fragment fragment, SearchRecomWordModel searchRecomWordModel, InterfaceC872790Y5q interfaceC872790Y5q, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var, final String eventType) {
        ViewGroup viewGroup;
        DuxTextView duxTextView;
        super(itemView, fragment, searchRecomWordModel, interfaceC872790Y5q, interfaceC872300Y3t, c0y11, a0Var, eventType);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        boolean zLIZ = ((C785490Ukq) SearchAdDCOptimizationAB.LIZIZ.getValue()).LIZ();
        this.H0 = zLIZ;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.L0 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS852S0100000_21(this, 141));
        this.g1 = new C867670Xu6(itemView);
        this.p1 = new ICommercializeFlowFeedCallback() { // from class: X.0XuS
            @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
            public final void LIZ(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
            }

            @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
            public final void LJ(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
            }

            @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
            public final void LJI() {
            }

            @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
            public final void pauseVideo() {
            }

            @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
            public final String getEventType() {
                return eventType;
            }

            @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
            public final boolean LIZJ() {
                return C0Y1L.LIZIZ().LIZLLL;
            }

            @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
            public final InterfaceC877540YNx LIZLLL() {
                final SearchAdMixStaggerVideoViewHolder searchAdMixStaggerVideoViewHolder = this;
                return new InterfaceC877540YNx() { // from class: X.0XuT
                    @Override // X.InterfaceC877540YNx
                    public final void LIZ(String eventName) {
                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                        SearchAdFeedbackMobEvent searchAdFeedbackMobEvent = new SearchAdFeedbackMobEvent(eventName);
                        searchAdFeedbackMobEvent.LJLJL(searchAdMixStaggerVideoViewHolder.z, searchAdMixStaggerVideoViewHolder.LJJJIL());
                        searchAdFeedbackMobEvent.post();
                    }
                };
            }

            @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
            public final int LJJIJIIJI() {
                return C0Y1L.LIZIZ().LJFF;
            }

            @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
            public final void LLLLII() {
                C0Y1L.LIZIZ().LJ = false;
            }

            @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
            public final JSONObject getSearchParams() {
                return ICommercializeFlowFeedCallback.DefaultImpls.getSearchParams(this);
            }

            @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
            public final void LJFF() {
                C0Y1L.LIZIZ().LIZLLL = true;
                C0Y1L.LIZIZ().LJ = true;
            }

            @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
            public final long getCurrentPosition() {
                SearchVideoView searchVideoView = this.q;
                if (searchVideoView != null) {
                    return searchVideoView.getCurrentPosition();
                }
                return 0L;
            }

            @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
            public final String getSearchId() {
                return this.LJJJIL().LJIIL;
            }

            @Override // com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback
            public final void LIZIZ() {
                String creativeIdStr;
                SearchAdMixStaggerVideoViewHolder searchAdMixStaggerVideoViewHolder = this;
                searchAdMixStaggerVideoViewHolder.getClass();
                ISearchAdDataService iSearchAdDataServiceLJI = SearchAdDataService.LJI();
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(searchAdMixStaggerVideoViewHolder.z);
                if (awemeRawAdLIZIZ != null) {
                    creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
                } else {
                    creativeIdStr = null;
                }
                iSearchAdDataServiceLJI.LJFF(System.currentTimeMillis(), creativeIdStr);
                InterfaceC869450Xwy interfaceC869450XwyL2 = searchAdMixStaggerVideoViewHolder.L2();
                if (interfaceC869450XwyL2 != null) {
                    interfaceC869450XwyL2.getLog();
                    C872910Y6c.LIZ.LJFF(searchAdMixStaggerVideoViewHolder.z);
                }
            }
        };
        this.u1 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS546S0200000_21(this, itemView, 17));
        itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0XuP
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                EventBusWrapper.register(this.a);
                C0Y1L.LIZIZ().LIZLLL = false;
                final View view = itemView;
                final SearchAdMixStaggerVideoViewHolder searchAdMixStaggerVideoViewHolder = this.a;
                C1192970h2a.LIZ(view, new Runnable() { // from class: X.0XuQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC869450Xwy interfaceC869450XwyL2;
                        SearchAdMixStaggerVideoViewHolder searchAdMixStaggerVideoViewHolder2 = searchAdMixStaggerVideoViewHolder;
                        Aweme aweme = searchAdMixStaggerVideoViewHolder2.z;
                        if (aweme != null && (interfaceC869450XwyL2 = searchAdMixStaggerVideoViewHolder2.L2()) != null) {
                            interfaceC869450XwyL2.LIZIZ(view, aweme);
                        }
                    }
                });
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                EventBusWrapper.unregister(this.a);
                InterfaceC869450Xwy interfaceC869450XwyL2 = this.a.L2();
                if (interfaceC869450XwyL2 != null) {
                    interfaceC869450XwyL2.onViewDetachedFromWindow(itemView);
                }
            }
        });
        StaggerVideoBottomBlock staggerVideoBottomBlock = this.D;
        if (staggerVideoBottomBlock != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(staggerVideoBottomBlock.LJIIIIZZ, new ACListenerS58S0100000_21(this, 13));
        }
        StaggerVideoBottomBlock staggerVideoBottomBlock2 = this.D;
        if (staggerVideoBottomBlock2 != null) {
            staggerVideoBottomBlock2.LJIJ = new ALambdaS905S0100000_21(this, 20);
        }
        StaggerVideoBottomBlock staggerVideoBottomBlock3 = this.D;
        if (staggerVideoBottomBlock3 != null) {
            staggerVideoBottomBlock3.LJFF = new InterfaceC866220Xrl() { // from class: X.0Xu1
                @Override // X.InterfaceC866220Xrl
                public final void LIZ(View view, Aweme aweme) {
                    String str;
                    InterfaceC867630Xu2 interfaceC867630Xu2;
                    InterfaceC867630Xu2 interfaceC867630Xu22;
                    User author;
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (view.getId() == R.id.a8z) {
                        this.LIZ.g1.LIZLLL("click_photo").post();
                        str = UGCMonitor.TYPE_PHOTO;
                    } else {
                        this.LIZ.g1.LIZLLL("click_name").post();
                        str = "name";
                    }
                    InterfaceC869450Xwy interfaceC869450XwyL2 = this.LIZ.L2();
                    if (interfaceC869450XwyL2 != null && interfaceC869450XwyL2.LJIIIZ(str)) {
                        return;
                    }
                    User author2 = null;
                    if (view.getId() == R.id.a8z) {
                        SearchAdMixStaggerVideoViewHolder searchAdMixStaggerVideoViewHolder = this.LIZ;
                        InterfaceC868510XvS interfaceC868510XvS = searchAdMixStaggerVideoViewHolder.b1;
                        if ((interfaceC868510XvS instanceof InterfaceC867630Xu2) && (interfaceC867630Xu22 = (InterfaceC867630Xu2) interfaceC868510XvS) != null) {
                            View view2 = itemView;
                            Aweme aweme2 = searchAdMixStaggerVideoViewHolder.z;
                            if (aweme2 != null) {
                                author = aweme2.getAuthor();
                            } else {
                                author = null;
                            }
                            interfaceC867630Xu22.LIZ(view2, aweme2, author, null);
                            return;
                        }
                        return;
                    }
                    SearchAdMixStaggerVideoViewHolder searchAdMixStaggerVideoViewHolder2 = this.LIZ;
                    InterfaceC868510XvS interfaceC868510XvS2 = searchAdMixStaggerVideoViewHolder2.b1;
                    if (!(interfaceC868510XvS2 instanceof InterfaceC867630Xu2) || (interfaceC867630Xu2 = (InterfaceC867630Xu2) interfaceC868510XvS2) == null) {
                        return;
                    }
                    View view3 = itemView;
                    Aweme aweme3 = searchAdMixStaggerVideoViewHolder2.z;
                    if (aweme3 != null) {
                        author2 = aweme3.getAuthor();
                    }
                    C867650Xu4 c867650Xu4 = new C867650Xu4();
                    c867650Xu4.LIZ = str;
                    interfaceC867630Xu2.LJ(view3, aweme3, author2, c867650Xu4);
                }
            };
        }
        C867530Xts c867530Xts = this.f9204Y;
        if (c867530Xts != null && (duxTextView = c867530Xts.LIZJ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS34S0200000_21(this, itemView, 11));
        }
        C867530Xts c867530Xts2 = this.f9204Y;
        if (c867530Xts2 != null && (viewGroup = c867530Xts2.LIZLLL) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS34S0200000_21(this, itemView, 12));
        }
        if (zLIZ) {
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.i, R.id.c4d);
            viewStub.setLayoutResource(R.layout.__res_0x7f0d2ecd);
            Intrinsics.checkNotNull(viewStub);
            C863750Xnm.LIZ(viewStub);
            ViewStub viewStub2 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.i, R.id.w1b);
            Intrinsics.checkNotNull(viewStub2);
            Intrinsics.checkNotNullParameter(viewStub2, "viewStub");
            viewStub2.setLayoutResource(R.layout.__res_0x7f0d3178);
            View viewLIZ = C863750Xnm.LIZ(viewStub2);
            this.Z = new C867540Xtt(viewLIZ);
            viewLIZ.setVisibility(0);
            C867530Xts c867530Xts3 = this.f9204Y;
            if (c867530Xts3 != null) {
                c867530Xts3.LJ = true;
                c867530Xts3.LIZ.setVisibility(8);
            }
            StaggerVideoBottomBlock staggerVideoBottomBlock4 = this.D;
            if (staggerVideoBottomBlock4 != null) {
                staggerVideoBottomBlock4.LJIIIIZZ.setMaxLines(1);
            }
        }
    }
}
