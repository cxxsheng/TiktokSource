package com.ss.android.ugc.aweme.payment.qpresenter.ads;

import X.C03O8;
import X.C1684710tpi;
import X.C1690100tyP;
import X.C1691380u0T;
import X.C1692470u2E;
import X.C1692950u30;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C16EO;
import X.C960800b07;
import X.InterfaceC1685090tqK;
import Y.AObjectS170S0100000_33;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.payment.qpresenter.ads.FeedAdsPaymentTagPresenterV2;
import com.ss.android.ugc.aweme.payment.trackevent.CeWatchStatus;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.ItemPreAccessChargeInfo;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedAdsPaymentTagPresenterV2 extends C1690100tyP {
    public View E;
    public DuxTextView F;
    public DuxTextView G;
    public boolean H;
    public final TransmitHandler I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f11536J;
    public final AObjectS170S0100000_33 K;

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2, X.C1348700l5l
    public final void LJJIZ() {
        super.LJJIZ();
        AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS864S0100000_33(this, 788));
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJJ() {
        super.LJJJJ();
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 786));
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJIL() {
        super.LJJJIL();
        this.H = false;
        AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS864S0100000_33(this, 785));
    }

    public FeedAdsPaymentTagPresenterV2() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeedAdsPaymentTagPresenterV2_<init>_mainHandler");
        this.I = transmitHandler;
        this.f11536J = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 254));
        this.K = new AObjectS170S0100000_33(this, 321);
    }

    public final void LJJLI() {
        String previousPage;
        String value;
        Aweme aweme;
        FeedParam feedParamLJJ;
        ItemPreAccessChargeInfo itemPreAccessChargeInfo;
        List<String> list;
        String value2;
        String playSlideMethod = null;
        FeedParam feedParamLJJ2 = null;
        playSlideMethod = null;
        if (C1693080u3D.LJIILJJIL(this.h)) {
            Aweme aweme2 = this.h;
            VideoItemParams videoItemParams = this.g;
            if (videoItemParams != null) {
                feedParamLJJ2 = videoItemParams.LJJ();
            }
            C03O8 c03o8LJIIIZ = C1691380u0T.LJIIIZ(aweme2, feedParamLJJ2, false, "FeedAdsPaymentTagPresenterV2", null, 16);
            InterfaceC1685090tqK interfaceC1685090tqKLJJJZ = LJJJZ();
            if (interfaceC1685090tqKLJJJZ != null) {
                String mEventType = this.i;
                Intrinsics.checkNotNullExpressionValue(mEventType, "mEventType");
                Map<String, String> mapLIZIZ = c03o8LJIIIZ.LIZIZ();
                if (this.H) {
                    value2 = CeWatchStatus.TRY.getValue();
                } else {
                    value2 = CeWatchStatus.TRY_END.getValue();
                }
                mapLIZIZ.put("ce_watch_status", value2);
                interfaceC1685090tqKLJJJZ.LJIJ(mEventType, "ce_playahead_status_show", mapLIZIZ);
            }
            Aweme aweme3 = this.h;
            if (aweme3 != null && (itemPreAccessChargeInfo = aweme3.preAccessChargeInfo) != null && (list = itemPreAccessChargeInfo.showReportLink) != null) {
                C1692950u30.LIZJ("othershow", list);
                return;
            }
            return;
        }
        InterfaceC1685090tqK interfaceC1685090tqKLJJJZ2 = LJJJZ();
        if (interfaceC1685090tqKLJJJZ2 == null) {
            return;
        }
        String mEventType2 = this.i;
        Intrinsics.checkNotNullExpressionValue(mEventType2, "mEventType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(C1692950u30.LIZ(this.h, null));
        eventMapBuilderNewBuilder.appendParam("enter_from", this.i);
        VideoItemParams videoItemParams2 = this.g;
        if (videoItemParams2 != null && (feedParamLJJ = videoItemParams2.LJJ()) != null) {
            previousPage = feedParamLJJ.getPreviousPage();
        } else {
            previousPage = null;
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        VideoItemParams videoItemParams3 = this.g;
        if (videoItemParams3 != null && (aweme = videoItemParams3.getAweme()) != null) {
            playSlideMethod = aweme.getPlaySlideMethod();
        }
        eventMapBuilderNewBuilder.appendParam("play_video_method", playSlideMethod);
        if (C1692470u2E.LJ(this.h) && C1693090u3E.LJFF(this.h)) {
            value = CeWatchStatus.SUCCESS.getValue();
        } else if (this.H) {
            value = CeWatchStatus.TRY.getValue();
        } else {
            value = CeWatchStatus.TRY_END.getValue();
        }
        eventMapBuilderNewBuilder.appendParam("ce_watch_status", value);
        eventMapBuilderNewBuilder.appendParam("is_landscape_status", "0");
        interfaceC1685090tqKLJJJZ2.LJIJ(mEventType2, "ce_iaa_status_show", eventMapBuilderNewBuilder.builder());
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x005d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x012f A[PHI: r11
      0x012f: PHI (r11v1 com.ss.ugc.aweme.EntertainmentItemLabel) = 
      (r11v0 com.ss.ugc.aweme.EntertainmentItemLabel)
      (r11v3 com.ss.ugc.aweme.EntertainmentItemLabel)
      (r11v3 com.ss.ugc.aweme.EntertainmentItemLabel)
     binds: [B:89:0x012b, B:29:0x0040, B:31:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIIJ() {
        /*
            Method dump skipped, instructions count: 722
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.qpresenter.ads.FeedAdsPaymentTagPresenterV2.LJJLIIIIJ():void");
    }

    public final String LJJL(long j) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long minutes = timeUnit.toMinutes(j);
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(minutes), Long.valueOf(timeUnit.toSeconds(j) - TimeUnit.MINUTES.toSeconds(minutes))}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJJLL(Aweme aweme) {
        View view;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Aweme aweme2 = this.h;
        if (aweme2 != null) {
            if (C1692470u2E.LJ(aweme2) || C1693080u3D.LJIILL(this.h) || C1693080u3D.LJIILJJIL(this.h) || !C1693080u3D.LJIILIIL(this.h)) {
                if (!C1693090u3E.LJFF(this.h) || !C16EO.LJJJJJL(this.h)) {
                    if (!C1693090u3E.LJJ(this.h) || !C16EO.LJJJJJL(this.h)) {
                        if (!C1693080u3D.LJIILJJIL(this.h) || !C16EO.LJJJJJL(this.h)) {
                            if ((C1693080u3D.LJIILIIL(this.h) && C16EO.LJJJJJL(this.h)) || (view = this.E) == null) {
                                return;
                            }
                            ViewExtensionsKt.LJIIIIZZ(view);
                        }
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2, X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams videoItemParams) {
        super.LJJIL(view, videoItemParams);
        if (this.h != null && videoItemParams != null) {
            if (!C1692470u2E.LJ(videoItemParams.getAweme()) && !C1693080u3D.LJIILL(this.h) && !C1693080u3D.LJIILJJIL(this.h) && !C1693080u3D.LJIILIIL(this.h)) {
                return;
            }
            this.H = false;
            AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS864S0100000_33(this, 787));
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJLL(boolean z, Aweme aweme, C960800b07 params) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(params, "params");
        this.H = true;
        if (z) {
            ALog.i("FeedAdsPaymentTagPresenterV2", "第一次试看开始");
            LJJLI();
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJLIIL(boolean z, Aweme aweme, C960800b07 params) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJJJLIIL(z, aweme, params);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("试看剩余时间:");
        sb.append(LJJL(params.LIZ));
        ALog.i("FeedAdsPaymentTagPresenterV2", StringBuilderCache.release(sb));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            DuxTextView duxTextView = this.G;
            if (duxTextView != null) {
                duxTextView.setText(getQContext().context().getString(R.string.__res_0x7f111b82, LJJL(params.LIZ)));
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public final void LJJJJZ(boolean z, Aweme aweme, C1684710tpi params, Boolean bool, Boolean bool2) {
        DuxTextView duxTextView;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(params, "params");
        ALog.i("FeedAdsPaymentTagPresenterV2", "试看结束");
        if (this.H && (duxTextView = this.G) != null) {
            duxTextView.setText(getQContext().context().getString(R.string.__res_0x7f111b82, "00:00"));
        }
        this.H = false;
        this.v.post(new Runnable() { // from class: X.0Uvg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedAdsPaymentTagPresenterV2 feedAdsPaymentTagPresenterV2 = this.a;
                DuxTextView duxTextView2 = feedAdsPaymentTagPresenterV2.G;
                if (duxTextView2 != null) {
                    duxTextView2.setText(feedAdsPaymentTagPresenterV2.getQContext().context().getString(R.string.__res_0x7f111b83));
                }
            }
        });
        if (z) {
            ALog.i("FeedAdsPaymentTagPresenterV2", "第一次试看结束");
            LJJLI();
        }
    }
}
