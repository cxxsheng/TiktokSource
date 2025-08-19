package com.ss.android.ugc.aweme.payment.repurchase.bottom;

import X.AnonymousClass0998;
import X.C099A;
import X.C09EF;
import X.C0D70;
import X.C1692470u2E;
import X.C1692560u2N;
import X.C1692770u2i;
import X.C1692780u2j;
import X.C1692800u2l;
import X.C1694340u5F;
import X.C1694440u5P;
import X.C1697090u9g;
import X.C16EO;
import X.C1972707hK;
import X.C242100ps;
import X.C775420UNd;
import X.C778220UXx;
import X.C815260Vrl;
import X.InterfaceC1659530tB6;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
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
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.payment.experiment.FeedAdsPaymentActionStatusSettings;
import com.ss.android.ugc.aweme.payment.experiment.PaymentRePurchaseExperiment;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance;
import com.ss.android.ugc.aweme.payment.repurchase.RePurchaseVM;
import com.ss.android.ugc.aweme.payment.repurchase.bottom.IAPRePurchaseBtnPresenter;
import com.ss.android.ugc.aweme.payment.repurchase.model.EntertainmentOrderBuyResponse;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CeRePurChaseButtonStatus;
import com.ss.android.ugc.aweme.payment.trackevent.CeWatchStatus;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.PreviewConfig;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class IAPRePurchaseBtnPresenter extends FeedKtAsyncPresenter {
    public Aweme A;
    public final Lazy B;
    public boolean C;
    public final String D;
    public final C1692770u2i E;
    public final String q;
    public final Lazy r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public DuxTextView f11554t;
    public DuxTextView u;
    public CeButtonStatus v;
    public CeWatchStatus w;
    public CeRePurChaseButtonStatus x;
    public boolean y;
    public TicketEntrance z;

    public final RePurchaseVM LJJLIIIIJ() {
        return (RePurchaseVM) this.B.getValue();
    }

    public final String LJJLIIIJ() {
        return (String) this.r.getValue();
    }

    public final AnonymousClass0998 LJJL() {
        Map<String, AnonymousClass0998> map = LJJLIIIIJ().a;
        String aid = null;
        if (map == null) {
            return null;
        }
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            aid = awemeLJJIJLIJ.getAid();
        }
        return (AnonymousClass0998) ((LinkedHashMap) map).get(aid);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        FeedPlayerContext feedPlayerContext;
        InterfaceC1659530tB6 interfaceC1659530tB6 = LJJIZ().mFeedContext;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.removeObserverForever(this.E);
        }
        if (!C1692470u2E.LJI(LJJIJLIJ())) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 843));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        FeedPlayerContext feedPlayerContext;
        InterfaceC1659530tB6 interfaceC1659530tB6 = LJJIZ().mFeedContext;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.removeObserverForever(this.E);
        }
        this.A = null;
        this.y = false;
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 846));
    }

    public final HashMap<String, String> LJJJJZ() {
        Pair[] pairArr = new Pair[2];
        String str = this.h;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("enter_from", str);
        String strLIZIZ = C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(LJJIJLIJ()));
        if (strLIZIZ != null) {
            str2 = strLIZIZ;
        }
        pairArr[1] = TuplesKt.to("logid", str2);
        return MapsKt__MapsKt.hashMapOf(pairArr);
    }

    public final boolean LJJLI() {
        C1692780u2j c1692780u2j;
        Integer num;
        AnonymousClass0998 anonymousClass0998LJJL;
        C1692780u2j c1692780u2j2;
        AnonymousClass0998 anonymousClass0998LJJL2 = LJJL();
        if (anonymousClass0998LJJL2 != null && (c1692780u2j = anonymousClass0998LJJL2.LIZLLL) != null && (num = c1692780u2j.LIZ) != null && num.intValue() == 2 && (anonymousClass0998LJJL = LJJL()) != null && (c1692780u2j2 = anonymousClass0998LJJL.LIZLLL) != null && c1692780u2j2.LJIIIZ == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        FeedPlayerContext feedPlayerContext;
        FeedPlayerContext feedPlayerContext2;
        PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
        if (paymentStatusUtils.isAwemeChargeContent(LJJIJLIJ()) && paymentStatusUtils.isAwemePreview(LJJIJLIJ())) {
            InterfaceC1659530tB6 interfaceC1659530tB6 = LJJIZ().mFeedContext;
            if (interfaceC1659530tB6 != null && (feedPlayerContext2 = interfaceC1659530tB6.feedPlayerContext()) != null) {
                feedPlayerContext2.observerForever(this.E);
            }
        } else {
            InterfaceC1659530tB6 interfaceC1659530tB62 = LJJIZ().mFeedContext;
            if (interfaceC1659530tB62 != null && (feedPlayerContext = interfaceC1659530tB62.feedPlayerContext()) != null) {
                feedPlayerContext.removeObserverForever(this.E);
            }
        }
        this.y = false;
        AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS864S0100000_33(this, 842));
    }

    public final void LJJLIIIJILLIZJL() {
        if (this.y) {
            return;
        }
        String str = this.h;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LJJJJLI(eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("button_type", this.D);
        C1697090u9g.LJIILJJIL(str, "ce_paidcontent_iapbutton_show", eventMapBuilderNewBuilder.builder(), LJJIJLIJ(), null);
        if (Intrinsics.areEqual(this.q, "payment_card")) {
            String str2 = this.h;
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder2, "newBuilder(...)");
            LJJJJLI(eventMapBuilderNewBuilder2);
            eventMapBuilderNewBuilder2.appendParam("button_type", this.D);
            eventMapBuilderNewBuilder2.appendParam("ce_button_name", "other_choice");
            eventMapBuilderNewBuilder2.appendParam("is_balance_sufficient", 0);
            C1697090u9g.LJIILJJIL(str2, "buy_complete_content_show", eventMapBuilderNewBuilder2.builder(), LJJIJLIJ(), null);
        }
        this.y = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LJJJJLL() {
        /*
            r12 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r12.LJJIJLIJ()
            r10 = 0
            if (r0 == 0) goto Ld
            java.lang.String r4 = r0.getPlayletFromGroupId()
            if (r4 != 0) goto L21
        Ld:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r12.LJJIZ()
            if (r0 == 0) goto L1f
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJJ()
            if (r0 == 0) goto L1f
            java.lang.String r4 = r0.getFromGroupId()
            if (r4 != 0) goto L21
        L1f:
            java.lang.String r4 = ""
        L21:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r12.LJJIZ()
            if (r0 == 0) goto L9d
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJJ()
            if (r0 == 0) goto L9d
            boolean r0 = r0.isFromBarFirstVideo()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
        L35:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r12.LJJIZ()
            if (r0 == 0) goto L9b
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJJ()
            if (r0 == 0) goto L9b
            java.lang.String r3 = r0.getEnterBarFrom()
        L45:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r12.LJJIJLIJ()
            if (r0 == 0) goto L99
            java.lang.String r5 = X.C1695730u7U.LJIIIIZZ(r0)
        L4f:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r12.LJJIJLIJ()
            if (r0 == 0) goto L97
            com.ss.ugc.aweme.PreviewConfig r0 = X.C1693090u3E.LIZIZ(r0)
            if (r0 == 0) goto L97
            long r0 = r0.startTime
            java.lang.Long r7 = java.lang.Long.valueOf(r0)
        L61:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r12.LJJIJLIJ()
            if (r0 == 0) goto L95
            com.ss.ugc.aweme.PreviewConfig r0 = X.C1693090u3E.LIZIZ(r0)
            if (r0 == 0) goto L95
            long r0 = r0.endTime
            java.lang.Long r8 = java.lang.Long.valueOf(r0)
        L73:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r12.LJJIJLIJ()
            if (r0 == 0) goto L93
            boolean r0 = r0.isSeriesAweme()
            r9 = 1
            if (r0 != r9) goto L93
        L80:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r12.LJJIJLIJ()
            if (r0 == 0) goto L8a
            java.lang.String r10 = r0.getPlaySlideMethod()
        L8a:
            java.lang.String r11 = r12.h
            java.lang.String r6 = "click"
            org.json.JSONObject r0 = com.ss.android.ugc.aweme.payment.trackevent.FeedPaymentTrackUtil.Companion.LJ(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
        L93:
            r9 = 0
            goto L80
        L95:
            r8 = r10
            goto L73
        L97:
            r7 = r10
            goto L61
        L99:
            r5 = r10
            goto L4f
        L9b:
            r3 = r10
            goto L45
        L9d:
            r2 = r10
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.repurchase.bottom.IAPRePurchaseBtnPresenter.LJJJJLL():org.json.JSONObject");
    }

    public final void LJJLIIIJJI() {
        String str;
        C1692780u2j c1692780u2j;
        int size;
        List<C099A> list;
        int i = C775420UNd.LIZ[this.x.ordinal()];
        if (i != 1) {
            if (i != 2) {
                str = "什么情况";
            } else {
                str = "确认支付";
            }
        } else {
            try {
                AnonymousClass0998 anonymousClass0998LJJL = LJJL();
                if (anonymousClass0998LJJL != null) {
                    c1692780u2j = anonymousClass0998LJJL.LIZLLL;
                } else {
                    c1692780u2j = null;
                }
                String strLIZIZ = C1692560u2N.LIZIZ(c1692780u2j);
                AnonymousClass0998 anonymousClass0998LJJL2 = LJJL();
                if (anonymousClass0998LJJL2 != null && (list = anonymousClass0998LJJL2.LIZIZ) != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                str = "支付" + strLIZIZ + " 再看" + size + (char) 38598;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.rep17.bot.iap1", "sebttv$pri1te", "java/lang/Exception", ProfileManager.VERSION);
                str = "支付XX元 看X集";
            }
        }
        if (Intrinsics.areEqual(this.q, "payment_card") && str.length() > 12) {
            DuxTextView duxTextView = this.f11554t;
            if (duxTextView != null) {
                duxTextView.setTextSize(1, 13.0f);
            }
            DuxTextView duxTextView2 = this.u;
            if (duxTextView2 != null) {
                duxTextView2.setTextSize(1, 13.0f);
            }
        } else {
            DuxTextView duxTextView3 = this.f11554t;
            if (duxTextView3 != null) {
                duxTextView3.setTextSize(1, 14.0f);
            }
            DuxTextView duxTextView4 = this.u;
            if (duxTextView4 != null) {
                duxTextView4.setTextSize(1, 14.0f);
            }
        }
        DuxTextView duxTextView5 = this.f11554t;
        if (duxTextView5 != null) {
            duxTextView5.setText(str);
        }
    }

    public final void LJJLIIIJJIZ() {
        String aid;
        EntertainmentProductStruct entertainmentProductStruct;
        if (!PaymentRePurchaseExperiment.LIZ()) {
            ALog.i(LJJLIIIJ(), "experiment disable,skip");
            View view = this.s;
            if (view != null) {
                ViewExtensionsKt.makeGone(view);
                return;
            }
            return;
        }
        PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        paymentStatusUtils.getClass();
        if (!PaymentStatusUtils.LIZJ(awemeLJJIJLIJ)) {
            String strLJJLIIIJ = LJJLIIIJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("current aweme ");
            Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
            Integer numValueOf = null;
            if (awemeLJJIJLIJ2 != null) {
                aid = awemeLJJIJLIJ2.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            sb.append(" can not repurchase, isInRepurchase:");
            Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
            if (awemeLJJIJLIJ3 != null && (entertainmentProductStruct = awemeLJJIJLIJ3.entertainmentProductInfo) != null) {
                numValueOf = Integer.valueOf(entertainmentProductStruct.hasRePurchase);
            }
            sb.append(Intrinsics.areEqual((Object) numValueOf, (Object) 1));
            sb.append(", exp=");
            sb.append(PaymentRePurchaseExperiment.LIZIZ());
            sb.append(", isPlayletBalanceEnough:");
            sb.append(C1692800u2l.LJFF(LJJIJLIJ()));
            ALog.i(strLJJLIIIJ, StringBuilderCache.release(sb));
            View view2 = this.s;
            if (view2 != null) {
                ViewExtensionsKt.makeGone(view2);
                return;
            }
            return;
        }
        if (paymentStatusUtils.isAwemeChargeContent(LJJIJLIJ()) && !paymentStatusUtils.isAwemePreview(LJJIJLIJ()) && !paymentStatusUtils.hasAwemePaid(LJJIJLIJ())) {
            AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS864S0100000_33(this, 844));
            CeWatchStatus ceWatchStatus = CeWatchStatus.NO_TRY;
            if (this.w != ceWatchStatus) {
                this.w = ceWatchStatus;
            }
            if (LJJL() != null) {
                CeButtonStatus ceButtonStatus = CeButtonStatus.TRANSPARENT;
                LJJLIIIJILLIZJL();
            }
        }
        AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS850S0100000_19(this, 543));
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0u2i] */
    public IAPRePurchaseBtnPresenter(String moduleSource) {
        String str;
        Intrinsics.checkNotNullParameter(moduleSource, "moduleSource");
        this.q = moduleSource;
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 1083));
        this.v = CeButtonStatus.TRANSPARENT;
        this.w = CeWatchStatus.NO_TRY;
        this.x = CeRePurChaseButtonStatus.PRICE;
        this.z = TicketEntrance.TRY_BUTTON;
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 847));
        if (Intrinsics.areEqual(moduleSource, "feed_bottom")) {
            str = LiveAudienceAvatarConfig.DEFAULT;
        } else if (Intrinsics.areEqual(moduleSource, "payment_card")) {
            str = "block";
        } else {
            str = "";
        }
        this.D = str;
        this.E = new FeedPlayContextObserver() { // from class: X.0u2i
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str2, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str2, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.D0;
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
            public final void VC(FeedPlayProgressParam param, String str2) {
                String aid;
                PreviewConfig previewConfigLIZIZ;
                PreviewConfig previewConfigLIZIZ2;
                Aweme aweme;
                Intrinsics.checkNotNullParameter(param, "param");
                Aweme awemeLJJIJLIJ = this.a.LJJIJLIJ();
                String aid2 = null;
                if (awemeLJJIJLIJ != null) {
                    aid = awemeLJJIJLIJ.getAid();
                } else {
                    aid = null;
                }
                if (!Intrinsics.areEqual(str2, aid) && (aweme = this.a.A) != null && Intrinsics.areEqual(aweme.getAid(), str2)) {
                    Aweme awemeLJJIJLIJ2 = this.a.LJJIJLIJ();
                    if (awemeLJJIJLIJ2 != null) {
                        str2 = awemeLJJIJLIJ2.getAid();
                    } else {
                        str2 = null;
                    }
                }
                Aweme awemeLJJIJLIJ3 = this.a.LJJIJLIJ();
                if (awemeLJJIJLIJ3 != null) {
                    aid2 = awemeLJJIJLIJ3.getAid();
                }
                if (Intrinsics.areEqual(str2, aid2) && this.a.LJJIJLIJ() != null) {
                    Integer numValueOf = Integer.valueOf(((Number) FeedAdsPaymentActionStatusSettings.LIZ.getValue()).intValue());
                    int iIntValue = 0;
                    if (numValueOf.intValue() > 0) {
                        iIntValue = numValueOf.intValue();
                    }
                    long j = iIntValue * 1000;
                    Aweme awemeLJJIJLIJ4 = this.a.LJJIJLIJ();
                    if (awemeLJJIJLIJ4 != null && (previewConfigLIZIZ = C1693090u3E.LIZIZ(awemeLJJIJLIJ4)) != null) {
                        long j2 = previewConfigLIZIZ.endTime;
                        Aweme awemeLJJIJLIJ5 = this.a.LJJIJLIJ();
                        if (awemeLJJIJLIJ5 != null && (previewConfigLIZIZ2 = C1693090u3E.LIZIZ(awemeLJJIJLIJ5)) != null) {
                            long j3 = previewConfigLIZIZ2.startTime;
                            if (param.LJ() < j3) {
                                if (j > 0) {
                                    IAPRePurchaseBtnPresenter iAPRePurchaseBtnPresenter = this.a;
                                    iAPRePurchaseBtnPresenter.getClass();
                                    AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS864S0100000_33(iAPRePurchaseBtnPresenter, 844));
                                }
                                IAPRePurchaseBtnPresenter iAPRePurchaseBtnPresenter2 = this.a;
                                CeWatchStatus ceWatchStatus = CeWatchStatus.TRY_END;
                                if (iAPRePurchaseBtnPresenter2.w != ceWatchStatus) {
                                    iAPRePurchaseBtnPresenter2.w = ceWatchStatus;
                                }
                                if (Intrinsics.areEqual(iAPRePurchaseBtnPresenter2.q, "payment_card") && this.a.LJJL() != null) {
                                    this.a.LJJLIIIJILLIZJL();
                                    return;
                                }
                                return;
                            }
                            if (j3 < param.LJ() && param.LJ() < j2 - j) {
                                IAPRePurchaseBtnPresenter iAPRePurchaseBtnPresenter3 = this.a;
                                CeWatchStatus ceWatchStatus2 = CeWatchStatus.TRY;
                                if (iAPRePurchaseBtnPresenter3.w != ceWatchStatus2) {
                                    iAPRePurchaseBtnPresenter3.w = ceWatchStatus2;
                                }
                                if (!Intrinsics.areEqual(iAPRePurchaseBtnPresenter3.q, "feed_bottom") || this.a.LJJL() == null) {
                                    return;
                                }
                                this.a.LJJLIIIJILLIZJL();
                                return;
                            }
                            if (j2 - j < param.LJ() && param.LJ() < j2) {
                                if (j > 0) {
                                    IAPRePurchaseBtnPresenter iAPRePurchaseBtnPresenter4 = this.a;
                                    iAPRePurchaseBtnPresenter4.getClass();
                                    AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS864S0100000_33(iAPRePurchaseBtnPresenter4, 844));
                                }
                                if (!Intrinsics.areEqual(this.a.q, "feed_bottom") || this.a.LJJL() == null) {
                                    return;
                                }
                                this.a.LJJLIIIJILLIZJL();
                                return;
                            }
                            if (j2 >= param.LJ()) {
                                return;
                            }
                            if (j > 0) {
                                IAPRePurchaseBtnPresenter iAPRePurchaseBtnPresenter5 = this.a;
                                iAPRePurchaseBtnPresenter5.getClass();
                                AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS864S0100000_33(iAPRePurchaseBtnPresenter5, 844));
                            }
                            IAPRePurchaseBtnPresenter iAPRePurchaseBtnPresenter6 = this.a;
                            CeWatchStatus ceWatchStatus3 = CeWatchStatus.TRY_END;
                            if (iAPRePurchaseBtnPresenter6.w != ceWatchStatus3) {
                                iAPRePurchaseBtnPresenter6.w = ceWatchStatus3;
                            }
                            if (!Intrinsics.areEqual(iAPRePurchaseBtnPresenter6.q, "payment_card") || this.a.LJJL() == null) {
                                return;
                            }
                            this.a.LJJLIIIJILLIZJL();
                        }
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str2, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        String operatorClzName;
        IFeedViewHolder currentViewHolderP;
        Aweme originalAweme;
        FeedParam feedParamLJJ;
        if (C09EF.LIZIZ(this.h)) {
            VideoItemParams videoItemParamsLJJIZ = LJJIZ();
            Aweme aweme = null;
            if (videoItemParamsLJJIZ != null && (feedParamLJJ = videoItemParamsLJJIZ.LJJ()) != null) {
                operatorClzName = feedParamLJJ.getOperatorClzName();
            } else {
                operatorClzName = null;
            }
            if (Intrinsics.areEqual(operatorClzName, "ExtDetailChatOperator")) {
                InterfaceC1659530tB6 interfaceC1659530tB6 = LJJIZ().mFeedContext;
                if (interfaceC1659530tB6 != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null && (originalAweme = currentViewHolderP.getOriginalAweme()) != null && originalAweme.isForwardAweme()) {
                    aweme = originalAweme;
                }
                this.A = aweme;
            }
        }
    }

    public final void LJJJLL(boolean z) {
        C1692780u2j c1692780u2j;
        Integer num;
        String strLJJLIIIJ = LJJLIIIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doOnConfirmClick click btn, isFromDoubleClick = ");
        sb.append(z);
        ALog.i(strLJJLIIIJ, StringBuilderCache.release(sb));
        AnonymousClass0998 anonymousClass0998LJJL = LJJL();
        if (anonymousClass0998LJJL != null && (c1692780u2j = anonymousClass0998LJJL.LIZLLL) != null && (num = c1692780u2j.LIZ) != null) {
            if (num.intValue() == 2) {
                ALog.i(LJJLIIIJ(), "doOnConfirmClick ent CURRENCY_TYPE_DIAMOND");
                RePurchaseVM rePurchaseVMLJJLIIIIJ = LJJLIIIIJ();
                if (rePurchaseVMLJJLIIIIJ != null) {
                    rePurchaseVMLJJLIIIIJ.bl1(LJJIJLIJ(), hashCode(), new ALambdaS903S0100000_19(this, 537));
                    return;
                }
                return;
            }
            if (num.intValue() != 1) {
                return;
            }
            ALog.i(LJJLIIIJ(), "doOnConfirmClick ent CURRENCY_TYPE_CNY");
            LJJJZ(1, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        NextLiveData<String> nextLiveData;
        NextLiveData<C815260Vrl> nextLiveData2;
        NextLiveData<Pair<String, AnonymousClass0998>> nextLiveData3;
        NextLiveData<Pair<Integer, EntertainmentOrderBuyResponse>> nextLiveData4;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        RePurchaseVM rePurchaseVMLJJLIIIIJ = LJJLIIIIJ();
        if (rePurchaseVMLJJLIIIIJ != null && (nextLiveData4 = rePurchaseVMLJJLIIIIJ.f) != null) {
            nextLiveData4.observe(getQContext().lifecycleOwner(), new C0D70(new ALambdaS903S0100000_19(this, 538)));
        }
        RePurchaseVM rePurchaseVMLJJLIIIIJ2 = LJJLIIIIJ();
        if (rePurchaseVMLJJLIIIIJ2 != null && (nextLiveData3 = rePurchaseVMLJJLIIIIJ2.b) != null) {
            nextLiveData3.observe(getQContext().lifecycleOwner(), new C0D70(new ALambdaS903S0100000_19(this, 539)), true);
        }
        RePurchaseVM rePurchaseVMLJJLIIIIJ3 = LJJLIIIIJ();
        if (rePurchaseVMLJJLIIIIJ3 != null && (nextLiveData2 = rePurchaseVMLJJLIIIIJ3.j) != null) {
            nextLiveData2.observe(getQContext().lifecycleOwner(), new C0D70(new ALambdaS903S0100000_19(this, 540)));
        }
        RePurchaseVM rePurchaseVMLJJLIIIIJ4 = LJJLIIIIJ();
        if (rePurchaseVMLJJLIIIIJ4 != null && (nextLiveData = rePurchaseVMLJJLIIIIJ4.i) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C0D70(new ALambdaS917S0100000_33(this, 526)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJLI(com.ss.android.ugc.aweme.app.event.EventMapBuilder r11) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.repurchase.bottom.IAPRePurchaseBtnPresenter.LJJJJLI(com.ss.android.ugc.aweme.app.event.EventMapBuilder):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (LJJIJLIJ() != null && (qModel instanceof VideoItemParams)) {
            PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
            if (paymentStatusUtils.isChargeAwemeAndNotLimitedFree(LJJIJLIJ()) && !paymentStatusUtils.hasAwemePaid(((VideoItemParams) qModel).getAweme())) {
                this.y = false;
                AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS864S0100000_33(this, 845));
            }
        }
    }

    public final void LJJJZ(int i, EntertainmentOrderBuyResponse entertainmentOrderBuyResponse) {
        Integer num;
        NextLiveData<C778220UXx> nextLiveData;
        C1694340u5F c1694340u5F = null;
        String strLIZ = C1694440u5P.LIZ(getQContext().activity(), LJJIJLIJ(), C242100ps.LIZ, null, LJJJLIIL(this.z, false), LJJJJZ(), null);
        if (LJJLI()) {
            num = 0;
        } else {
            num = null;
        }
        RePurchaseVM rePurchaseVMLJJLIIIIJ = LJJLIIIIJ();
        if (rePurchaseVMLJJLIIIIJ != null && (nextLiveData = rePurchaseVMLJJLIIIIJ.h) != null) {
            String strLJJLIIIJ = LJJLIIIJ();
            if (entertainmentOrderBuyResponse != null) {
                c1694340u5F = entertainmentOrderBuyResponse.a;
            }
            nextLiveData.postValue(new C778220UXx(strLIZ, strLJJLIIIJ, i, c1694340u5F, num));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x01af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.HashMap<java.lang.String, java.lang.String> LJJJLIIL(com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance r8, boolean r9) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.repurchase.bottom.IAPRePurchaseBtnPresenter.LJJJLIIL(com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance, boolean):java.util.HashMap");
    }
}
