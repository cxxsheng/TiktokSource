package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.component;

import X.C03VX;
import X.C112J;
import X.C112K;
import X.C1316710kGA;
import X.C1317300kH7;
import X.C1318010kIG;
import X.C1397850mN2;
import X.C1669030tQQ;
import X.C1669040tQR;
import X.C1670980tTZ;
import X.C1671020tTd;
import X.C788130Up6;
import X.InterfaceC1659530tB6;
import X.InterfaceC1670940tTV;
import X.InterfaceC1670990tTa;
import Y.AObjectS63S0200000_1;
import Y.AObjectS87S0200000_33;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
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
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.component.AntiAddictionComponent;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.popview.AntiAddictionPopViewTrigger;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AntiAddictionComponent extends AbsFeedComponent implements InterfaceC1670940tTV {
    public static final /* synthetic */ int v = 0;
    public final String j;
    public final TransmitHandler k;
    public RemindEvent l;

    /* renamed from: m, reason: collision with root package name */
    public C1316710kGA f9925m;
    public long n;
    public int o;
    public String p;
    public String q;
    public final Lazy r;
    public final AObjectS87S0200000_33 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS63S0200000_1 f9926t;
    public final C1397850mN2 u;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "AntiAddictionComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        C1670980tTZ c1670980tTZ = (C1670980tTZ) this.r.getValue();
        c788130Up6.getClass();
        C788130Up6.LJIIIIZZ(InterfaceC1670990tTa.class, c1670980tTZ);
        C1317300kH7.LIZ.getClass();
        C1317300kH7.LIZIZ.postValue(new C1671020tTd(false, false, MapsKt__MapsKt.hashMapOf(TuplesKt.to(getEventType(), Boolean.FALSE))));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        QArchLiveData<Boolean> qArchLiveData;
        super.onDestroyView();
        ComplianceServiceProvider.antiAddictionService().LJJIIZ().removeObserver(this.s);
        C1669040tQR c1669040tQRLIZ = C1669030tQQ.LIZ(getFragment());
        if (c1669040tQRLIZ != null && (qArchLiveData = c1669040tQRLIZ.a) != null) {
            qArchLiveData.removeObserver(this.f9926t);
        }
    }

    @Override // X.InterfaceC1670940tTV
    public final void Tj1() {
        String aid;
        if (!CommonAdDataBaseUtils.LJJJ(getCurrentAweme())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Anti addiction page unselected unexpectedly, from anti video ");
            String desc = null;
            sb.append((String) null);
            sb.append(" to video [aid:");
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null) {
                aid = currentAweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            sb.append(", desc: ");
            Aweme currentAweme2 = getCurrentAweme();
            if (currentAweme2 != null) {
                desc = currentAweme2.getDesc();
            }
            sb.append(desc);
            sb.append(']');
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1670940tTV
    public final void n10() {
        boolean z;
        if (this.l != null && this.f9925m != null) {
            IAntiAddictionService iAntiAddictionServiceAntiAddictionService = ComplianceServiceProvider.antiAddictionService();
            RemindEvent remindEvent = this.l;
            Intrinsics.checkNotNull(remindEvent);
            C1316710kGA c1316710kGA = this.f9925m;
            Intrinsics.checkNotNull(c1316710kGA);
            iAntiAddictionServiceAntiAddictionService.LJJIJIIJIL(remindEvent, c1316710kGA);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected:mRemindEvent == null( ");
        boolean z2 = true;
        if (this.l == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(") ,mReminderUXStyle == null(");
        if (this.f9925m != null) {
            z2 = false;
        }
        sb.append(z2);
        sb.append(") ");
        CrashlyticsWrapper.log(6, "AntiAddiction_Test", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        Fragment fragment = getFragment();
        Intrinsics.checkNotNull(fragment);
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC1670940tTV.class, this, fragment);
        C1670980tTZ c1670980tTZ = (C1670980tTZ) this.r.getValue();
        FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC1670990tTa.class, c1670980tTZ, fragmentActivityLJJLIIJ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0mN2] */
    public AntiAddictionComponent(final InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = "before_refactor";
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AntiAddictionComponent_<init>_handler");
        this.k = transmitHandler;
        this.p = "";
        this.q = "";
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(feedContext, 337));
        this.s = new AObjectS87S0200000_33(this, feedContext, 22);
        this.f9926t = new AObjectS63S0200000_1(this, feedContext, 2);
        this.u = new FeedPlayContextObserver(this) { // from class: X.0mN2
            public final /* synthetic */ AntiAddictionComponent b;

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.FLAG_RenderFirstFrame | FeedPlayContextObserver.I0;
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
            public final void cI(FeedPlayFailedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, param);
                IFeedViewHolder viewHolderByAwemeId = feedContext.getViewHolderByAwemeId(param.getId());
                if (viewHolderByAwemeId != null && viewHolderByAwemeId.getAweme() != null) {
                    C1318450kIy.LIZ(this.b.getEventType(), viewHolderByAwemeId.getAweme(), this.b.j, 1, param.LIZJ().errorCode);
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void j9(FeedFirstFrameParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
                IFeedViewHolder viewHolderByAwemeId = feedContext.getViewHolderByAwemeId(param.getId());
                if (viewHolderByAwemeId != null && viewHolderByAwemeId.getAweme() != null) {
                    C1318450kIy.LIZ(this.b.getEventType(), viewHolderByAwemeId.getAweme(), this.b.j, 0, 0);
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
            }

            {
                this.b = this;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        };
    }

    @Override // X.InterfaceC1670940tTV
    public final void Iq(boolean z) {
        String aid;
        int i;
        Integer numValueOf;
        C1318010kIG c1318010kIG;
        String str;
        C1318010kIG c1318010kIG2;
        Aweme aweme;
        String str2 = "";
        if (z) {
            this.n = System.nanoTime();
            C1316710kGA c1316710kGA = this.f9925m;
            if (c1316710kGA == null || (c1318010kIG2 = c1316710kGA.LJFF) == null || (aweme = c1318010kIG2.LIZ) == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            this.q = aid;
            C1316710kGA c1316710kGA2 = this.f9925m;
            if (c1316710kGA2 != null && (c1318010kIG = c1316710kGA2.LJFF) != null && (str = c1318010kIG.LIZLLL) != null) {
                str2 = str;
            }
            this.p = str2;
            RemindEvent remindEvent = this.l;
            if (remindEvent != null && (numValueOf = Integer.valueOf(remindEvent.LJIIIZ())) != null) {
                if (numValueOf.intValue() == 3) {
                    i = 1;
                } else {
                    i = 2;
                }
            } else {
                i = 0;
            }
            this.o = i;
            ComplianceServiceProvider.antiAddictionService().LJIIIIZZ();
            C112K c112k = C112J.LIZJ;
            FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
            FragmentActivity fragmentActivityLJJLIIJ2 = LJJLIIJ();
            Intrinsics.checkNotNull(fragmentActivityLJJLIIJ2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            PopViewManager.LJIIJJI(C112K.LIZ(c112k, fragmentActivityLJJLIIJ, fragmentActivityLJJLIIJ2), AntiAddictionPopViewTrigger.LIZ);
            C1317300kH7.LIZ.getClass();
            C1317300kH7.LIZIZ.postValue(new C1671020tTd(true, false, MapsKt__MapsKt.hashMapOf(TuplesKt.to(getEventType(), Boolean.TRUE))));
            return;
        }
        ComplianceServiceProvider.antiAddictionService().LJIJ();
        long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.n);
        String eventType = this.a.getFeedParamP().getEventType();
        if (eventType != null) {
            str2 = eventType;
        }
        C03VX.LIZIZ(this.o, millis, str2, this.p, this.q);
        C1317300kH7.LIZ.getClass();
        C1317300kH7.LIZIZ.postValue(new C1671020tTd(false, false, MapsKt__MapsKt.hashMapOf(TuplesKt.to(getEventType(), Boolean.FALSE))));
    }

    @Override // X.InterfaceC1670940tTV
    public final boolean vd(Aweme aweme, FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return C03VX.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        QArchLiveData<Boolean> qArchLiveData;
        LiveData<RemindEvent> liveDataLJJIIZ = ComplianceServiceProvider.antiAddictionService().LJJIIZ();
        Activity activityP = this.a.getActivityP();
        Intrinsics.checkNotNull(activityP, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        liveDataLJJIIZ.observe((ComponentActivity) activityP, this.s);
        FeedPlayerContext feedPlayerContext = this.a.feedPlayerContext();
        Activity activityP2 = this.a.getActivityP();
        Intrinsics.checkNotNull(activityP2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        feedPlayerContext.observer((ComponentActivity) activityP2, this.u);
        C1669040tQR c1669040tQRLIZ = C1669030tQQ.LIZ(getFragment());
        if (c1669040tQRLIZ != null && (qArchLiveData = c1669040tQRLIZ.a) != null) {
            qArchLiveData.observeForever(this.f9926t);
        }
    }
}
