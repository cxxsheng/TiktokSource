package com.ss.android.ugc.aweme.commercialize.pitaya.similar;

import X.C08OV;
import X.C1364590lVO;
import X.C1364610lVQ;
import X.C13HE;
import X.C13HO;
import X.C13HS;
import X.C146D;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C191Z;
import X.C20026013Hb;
import X.C20026113Hc;
import X.C20026213Hd;
import X.C20027213Hn;
import X.C20210413vn;
import X.C787810Uoa;
import X.C929260aBF;
import X.C938320aPr;
import X.C951690alQ;
import X.InterfaceC1667240tNX;
import X.InterfaceC20026413Hf;
import X.InterfaceC787820Uob;
import X.InterfaceC944310aZW;
import X.RunnableC20018413Ed;
import X.RunnableC20025913Ha;
import Y.ACallableS133S0200000_40;
import Y.AObjectS177S0100000_40;
import Y.AObjectS92S0200000_40;
import android.content.Context;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.commercialize.depend.SimilarAdDependImpl;
import com.ss.android.ugc.aweme.commercialize.depend.SimilarAdDependProviderImpl;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.IAdGapInfoLogService;
import com.ss.android.ugc.aweme.commercialize.model.AdDislikeModel;
import com.ss.android.ugc.aweme.commercialize.pitaya.candidate.CandidateAwemeManagerV2;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.AwemeAdRankPitayaService;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.CandidateAwemeManager;
import com.ss.android.ugc.aweme.commercialize.pitaya.similar.SimilarAdFeedComponent;
import com.ss.android.ugc.aweme.commercialize.util.AdGapInfoLogUtils;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackTag;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeExtensionsKt;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.SimilarAdGapType;
import com.ss.android.ugc.aweme.feed.model.SimilarAdInfo;
import com.ss.android.ugc.aweme.feed.model.SimilarAdModel;
import com.ss.android.ugc.aweme.feed.model.SimilarAdStatus;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.MonitorScrollFrameLayout;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS565S0200000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class SimilarAdFeedComponent extends BaseAdFeedComponent {
    public static final String v1 = SimilarAdFeedComponent.class.getSimpleName();
    public C191Z A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public Pair<Long, SimilarAdModel> G;
    public final Lazy H;
    public View H0;
    public C13HO I;

    /* renamed from: J, reason: collision with root package name */
    public C20210413vn f9196J;
    public boolean K;
    public final Set<String> L;
    public final AObjectS177S0100000_40 L0;
    public final RunnableC20018413Ed M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public final C20026113Hc f9197O;
    public MonitorScrollFrameLayout P;
    public final AObjectS177S0100000_40 P0;
    public final C1364590lVO Q;
    public final C1364610lVQ R;
    public boolean S;
    public boolean T;
    public boolean U;
    public InterfaceC1667240tNX V;
    public final AObjectS177S0100000_40 V0;
    public long W;

    /* renamed from: X, reason: collision with root package name */
    public View f9198X;

    /* renamed from: Y, reason: collision with root package name */
    public View f9199Y;
    public View Z;
    public final AObjectS177S0100000_40 b1;
    public final Function0<Unit> g1;
    public final Function0<Unit> p1;
    public final AObjectS92S0200000_40 u1;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.SIMILAR_AD_FEED;
    }

    public final SimilarAdInfo LJJLIIIJL() {
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            return awemeRawAdLIZIZ.getSimilarAdInfo();
        }
        return null;
    }

    public final void LJJLIIJ() {
        InterfaceC1667240tNX monitor;
        MonitorScrollFrameLayout monitorScrollFrameLayout = this.P;
        if (monitorScrollFrameLayout == null || (monitor = monitorScrollFrameLayout.getMonitor()) == null) {
            monitor = null;
        }
        Objects.toString(monitor);
        InterfaceC1667240tNX interfaceC1667240tNX = this.V;
        if (!(interfaceC1667240tNX instanceof C1364590lVO) && !(interfaceC1667240tNX instanceof C1364610lVQ)) {
            MonitorScrollFrameLayout monitorScrollFrameLayout2 = this.P;
            if (monitorScrollFrameLayout2 != null) {
                monitorScrollFrameLayout2.setMonitor(interfaceC1667240tNX);
                return;
            }
            return;
        }
        if (interfaceC1667240tNX == null) {
            interfaceC1667240tNX = null;
        }
        Objects.toString(interfaceC1667240tNX);
        MonitorScrollFrameLayout monitorScrollFrameLayout3 = this.P;
        if (monitorScrollFrameLayout3 == null) {
            return;
        }
        monitorScrollFrameLayout3.setMonitor(null);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        QArchLiveData<Pair<Long, SimilarAdModel>> qArchLiveData;
        super.LJJJJL();
        C13HO c13ho = this.I;
        if (c13ho != null && (qArchLiveData = c13ho.c) != null) {
            qArchLiveData.removeObserver(this.u1);
        }
        this.f9196J = null;
        this.f9198X = null;
        this.f9199Y = null;
        this.Z = null;
        this.H0 = null;
        this.I = null;
        this.P = null;
        if (((Boolean) this.D.getValue()).booleanValue() && (!this.L.isEmpty())) {
            Iterator<String> it = this.L.iterator();
            while (it.hasNext()) {
                TTVideoEngine.cancelPreloadTask(it.next());
            }
            this.L.clear();
        }
    }

    public final void LJJLIIIJLLLLLLLZ() {
        SimilarAdGapType similarAdGapType;
        ILokiBus iLokiBusLIZ;
        if (this.T && this.f && this.S && !this.U) {
            this.U = true;
            C191Z c191z = this.A;
            if (c191z != null && (iLokiBusLIZ = c191z.LIZ()) != null) {
                iLokiBusLIZ.LJ("showContent", null);
            }
            SimilarAdInfo similarAdInfoLJJLIIIJL = LJJLIIIJL();
            if (similarAdInfoLJJLIIIJL != null) {
                similarAdGapType = similarAdInfoLJJLIIIJL.getSimilarAdGapType();
            } else {
                similarAdGapType = null;
            }
            if (similarAdGapType == SimilarAdGapType.GAP_0) {
                ((Handler) this.H.getValue()).postDelayed(new RunnableC20025913Ha(this.g1), ((Number) this.C.getValue()).longValue());
            }
            LJJLIIIJJIZ("adtrace_try_show", null);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        SimilarAdGapType similarAdGapType;
        QArchLiveData<Pair<Long, SimilarAdModel>> qArchLiveData;
        SimilarAdModel similarAdModel;
        super.LJJIJLIJ();
        SimilarAdInfo similarAdInfoLJJLIIIJL = LJJLIIIJL();
        C13HO c13ho = null;
        if (similarAdInfoLJJLIIIJL != null) {
            similarAdGapType = similarAdInfoLJJLIIIJL.getSimilarAdGapType();
        } else {
            similarAdGapType = null;
        }
        if (similarAdGapType == SimilarAdGapType.GAP_N) {
            C938320aPr.LIZIZ.LIZJ(48, this.a.getAweme());
            this.f9198X = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.bh4);
            this.f9199Y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.v_3);
            this.Z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id._4ld_res_0x7f0ac674);
            FrameLayout frameLayout = new FrameLayout(this.a.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
            frameLayout.setBackground(ContextCompat.getDrawable(this.a.getContext(), R.drawable.__res_0x7f080b56));
            this.H0 = frameLayout;
            SimilarAdInfo similarAdInfoLJJLIIIJL2 = LJJLIIIJL();
            if (similarAdInfoLJJLIIIJL2 != null && (similarAdModel = similarAdInfoLJJLIIIJL2.getSimilarAdModel()) != null && ((Boolean) this.D.getValue()).booleanValue()) {
                Task.callInBackground(new ACallableS133S0200000_40(similarAdModel, this, 0));
            }
        }
        this.P = (MonitorScrollFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.vac);
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null) {
                c13ho = (C13HO) viewModelProviderLIZ.get(C13HO.class);
            }
            this.I = c13ho;
            if (c13ho != null && (qArchLiveData = c13ho.c) != null) {
                qArchLiveData.observe(fragment, this.u1);
            }
            if (ABManager.getInstance().getBooleanValue(true, "similar_ad_enable_fps_tracer", 31744, false)) {
                this.f9196J = C20026213Hd.LIZ(fragment);
            }
        }
    }

    public final void LJJLIIIJLJLI() {
        InterfaceC1667240tNX monitor;
        Aweme aweme;
        Aweme aweme2;
        AwemeRawAd awemeRawAdLIZIZ;
        Object objCreateFailure;
        String strOptString;
        MonitorScrollFrameLayout monitorScrollFrameLayout = this.P;
        if (monitorScrollFrameLayout != null) {
            monitor = monitorScrollFrameLayout.getMonitor();
        } else {
            monitor = null;
        }
        this.V = monitor;
        MonitorScrollFrameLayout monitorScrollFrameLayout2 = this.P;
        if (monitorScrollFrameLayout2 != null) {
            monitorScrollFrameLayout2.setMonitor(this.R);
        }
        IAdGapInfoLogService iAdGapInfoLogServiceLIZJ = AdGapInfoLogUtils.LIZJ();
        if (iAdGapInfoLogServiceLIZJ != null && (aweme = this.a.getAweme()) != null && (aweme2 = this.a.getAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
            String aid = aweme.getAid();
            Long adId = awemeRawAdLIZIZ.getAdId();
            Long creativeId = awemeRawAdLIZIZ.getCreativeId();
            try {
                String str = aweme.extraInfo;
                if (str == null) {
                    str = "{}";
                }
                objCreateFailure = new JSONObject(str);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.pit.sim13.sim33", "ladgapi", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            JSONObject jSONObject = (JSONObject) objCreateFailure;
            if (jSONObject != null) {
                strOptString = jSONObject.optString("item_pitaya_param");
            } else {
                strOptString = null;
            }
            if (aid != null && adId != null && creativeId != null && awemeRawAdLIZIZ.isFirstShow) {
                iAdGapInfoLogServiceLIZJ.LIZIZ(new C13HE(aid, adId.toString(), creativeId.toString(), awemeRawAdLIZIZ.getLogExtra(), AwemeAdRankUtilsKt.LIZ(aweme) ? 1 : 0, aweme.getAwemeType(), 0, aweme.getPullType(), aweme.getRequestId(), AwemeExtensionsKt.LIZLLL(aweme).getType(), aweme.awemePosition, System.currentTimeMillis(), strOptString), awemeRawAdLIZIZ.getRit(), null);
                awemeRawAdLIZIZ.isFirstShow = false;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        SimilarAdModel similarAdModel;
        boolean z;
        ISimilarAdDependProvider iSimilarAdDependProviderLIZIZ;
        SimilarAdGapType similarAdGapType;
        SimilarAdStatus asyncSimilarStatus;
        SimilarAdStatus asyncSimilarStatus2;
        SimilarAdStatus asyncSimilarStatus3;
        Object lokiComponents;
        C13HO c13ho;
        QArchLiveData<Integer> qArchLiveData;
        C1673740tY1 c1673740tY1LIZ;
        C1673830tYA<C929260aBF> c1673830tYA;
        C13HO c13ho2;
        QArchLiveData<Integer> qArchLiveData2;
        C13HO c13ho3;
        QArchLiveData<Integer> qArchLiveData3;
        Integer value;
        C13HO c13ho4;
        QArchLiveData<Integer> qArchLiveData4;
        C13HO c13ho5;
        QArchLiveData<Integer> qArchLiveData5;
        Integer value2;
        ViewGroup viewGroup;
        int i;
        super.LJJJJJL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("****************");
        String str = v1;
        sb.append(str);
        sb.append(": on select ");
        sb.append(this);
        sb.append(": similarAdModel == null: ");
        SimilarAdInfo similarAdInfoLJJLIIIJL = LJJLIIIJL();
        SimilarAdStatus asyncSimilarStatus4 = null;
        InterfaceC1667240tNX monitor = null;
        if (similarAdInfoLJJLIIIJL != null) {
            similarAdModel = similarAdInfoLJJLIIIJL.getSimilarAdModel();
        } else {
            similarAdModel = null;
        }
        if (similarAdModel == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(" ************");
        StringBuilderCache.release(sb);
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISimilarAdDependProvider.class, false);
        if (serviceFromMap != null) {
            iSimilarAdDependProviderLIZIZ = (ISimilarAdDependProvider) serviceFromMap;
        } else {
            iSimilarAdDependProviderLIZIZ = SimilarAdDependProviderImpl.LIZIZ();
        }
        SimilarAdDependImpl similarAdDependImplLIZ = iSimilarAdDependProviderLIZIZ.LIZ(this.a.LJFF());
        SimilarAdInfo similarAdInfoLJJLIIIJL2 = LJJLIIIJL();
        if (similarAdInfoLJJLIIIJL2 != null) {
            similarAdGapType = similarAdInfoLJJLIIIJL2.getSimilarAdGapType();
        } else {
            similarAdGapType = null;
        }
        if (similarAdGapType == SimilarAdGapType.GAP_N) {
            C938320aPr.LIZIZ.LIZJ(49, this.a.getAweme());
            View view = this.f9198X;
            if (view != null) {
                view.setVisibility(4);
            }
            View view2 = this.f9199Y;
            if (view2 != null) {
                view2.setVisibility(4);
            }
            View view3 = this.Z;
            if (view3 != null) {
                view3.setVisibility(4);
            }
            View view4 = this.H0;
            if (view4 != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.jm)) != null) {
                if (viewGroup.getChildCount() > 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                viewGroup.addView(view4, i);
            }
            LJJLIIIJLLLLLLLZ();
            if (this.T && (c13ho5 = this.I) != null && (qArchLiveData5 = c13ho5.a) != null && (value2 = qArchLiveData5.getValue()) != null && value2.intValue() == 1) {
                LJJLIIIJLJLI();
            } else {
                Fragment fragment = this.a.getFragment();
                if (fragment != null && (c13ho4 = this.I) != null && (qArchLiveData4 = c13ho4.a) != null) {
                    qArchLiveData4.observe(fragment, this.P0);
                }
            }
            ((Handler) this.H.getValue()).postDelayed(new RunnableC20025913Ha(this.p1), ((Number) this.C.getValue()).longValue());
            return;
        }
        if (similarAdGapType != SimilarAdGapType.GAP_0) {
            return;
        }
        SimilarAdInfo similarAdInfoLJJLIIIJL3 = LJJLIIIJL();
        if (similarAdInfoLJJLIIIJL3 != null) {
            asyncSimilarStatus = similarAdInfoLJJLIIIJL3.getAsyncSimilarStatus();
        } else {
            asyncSimilarStatus = null;
        }
        if (asyncSimilarStatus == SimilarAdStatus.GAP_0_SUCCESS) {
            C20026013Hb c20026013Hb = C20026013Hb.LIZ;
            Context context = this.a.getContext();
            c20026013Hb.getClass();
            C20026013Hb.LIZIZ(context, similarAdDependImplLIZ);
            LJJLIIIJLLLLLLLZ();
            if (this.T && (c13ho3 = this.I) != null && (qArchLiveData3 = c13ho3.a) != null && (value = qArchLiveData3.getValue()) != null && value.intValue() == 1) {
                MonitorScrollFrameLayout monitorScrollFrameLayout = this.P;
                if (monitorScrollFrameLayout != null) {
                    monitor = monitorScrollFrameLayout.getMonitor();
                }
                this.V = monitor;
                MonitorScrollFrameLayout monitorScrollFrameLayout2 = this.P;
                if (monitorScrollFrameLayout2 != null) {
                    monitorScrollFrameLayout2.setMonitor(this.R);
                }
            } else {
                Fragment fragment2 = this.a.getFragment();
                if (fragment2 != null && (c13ho2 = this.I) != null && (qArchLiveData2 = c13ho2.a) != null) {
                    qArchLiveData2.observe(fragment2, this.V0);
                }
            }
        } else {
            SimilarAdInfo similarAdInfoLJJLIIIJL4 = LJJLIIIJL();
            if (similarAdInfoLJJLIIIJL4 != null) {
                asyncSimilarStatus2 = similarAdInfoLJJLIIIJL4.getAsyncSimilarStatus();
            } else {
                asyncSimilarStatus2 = null;
            }
            if (asyncSimilarStatus2 == SimilarAdStatus.NONE) {
                C20026013Hb c20026013Hb2 = C20026013Hb.LIZ;
                Context context2 = this.a.getContext();
                c20026013Hb2.getClass();
                C20026013Hb.LIZIZ(context2, similarAdDependImplLIZ);
                C787810Uoa.LJFF(this.f9197O, CollectionsKt__CollectionsKt.listOf((Object[]) new ConvertPageType[]{ConvertPageType.AD_PROFILE_PAGE, ConvertPageType.LANDING_PAGE, ConvertPageType.GOODS_DETAIL_PAGE}));
                Fragment fragment3 = this.a.getFragment();
                if (fragment3 != null && (c13ho = this.I) != null && (qArchLiveData = c13ho.a) != null) {
                    qArchLiveData.observe(fragment3, this.L0);
                }
            } else {
                SimilarAdInfo similarAdInfoLJJLIIIJL5 = LJJLIIIJL();
                if (similarAdInfoLJJLIIIJL5 != null) {
                    asyncSimilarStatus3 = similarAdInfoLJJLIIIJL5.getAsyncSimilarStatus();
                } else {
                    asyncSimilarStatus3 = null;
                }
                if (asyncSimilarStatus3 == SimilarAdStatus.GAP_0_FAILED) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append(" asyncSimilarStatus：");
                    SimilarAdInfo similarAdInfoLJJLIIIJL6 = LJJLIIIJL();
                    if (similarAdInfoLJJLIIIJL6 != null) {
                        asyncSimilarStatus4 = similarAdInfoLJJLIIIJL6.getAsyncSimilarStatus();
                    }
                    sb2.append(asyncSimilarStatus4);
                    StringBuilderCache.release(sb2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(str);
                    sb3.append(" lokiComponents: ");
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.a.getAweme());
                    if (awemeRawAdLIZIZ == null || (lokiComponents = awemeRawAdLIZIZ.getLokiComponents()) == null) {
                        lokiComponents = "empty loki";
                    }
                    sb3.append(lokiComponents);
                    StringBuilderCache.release(sb3);
                }
            }
        }
        Fragment fragment4 = this.a.getFragment();
        if (fragment4 == null || (c1673740tY1LIZ = C08OV.LIZ(fragment4, 6)) == null || (c1673830tYA = c1673740tY1LIZ.g) == null) {
            return;
        }
        c1673830tYA.observe(fragment4, this.b1, false);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        SimilarAdGapType similarAdGapType;
        SimilarAdGapType similarAdGapType2;
        ViewParent parent;
        C1673740tY1 c1673740tY1LIZ;
        C1673830tYA<C929260aBF> c1673830tYA;
        QArchLiveData<Integer> qArchLiveData;
        QArchLiveData<Integer> qArchLiveData2;
        QArchLiveData<Integer> qArchLiveData3;
        InterfaceC20026413Hf interfaceC20026413Hf;
        ViewGroup viewGroup;
        ILokiBus iLokiBusLIZ;
        ViewGroup viewGroup2;
        Pair<Long, SimilarAdModel> pair;
        boolean z;
        AwemeRawAd awemeRawAdLIZIZ;
        List<String> lokiComponents;
        Iterator<String> it;
        Object objCreateFailure;
        AdDislikeModel adDislikeModel;
        int adFeedbackPanelStyle;
        List<AdFeedbackTag> adFeedbackTags;
        String logExtra;
        List<String> lokiComponents2;
        String aid;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        AwemeRawAd awemeRawAdLIZIZ4;
        AwemeRawAd awemeRawAdLIZIZ5;
        AwemeRawAd awemeRawAdLIZIZ6;
        super.LJJJJLI();
        SimilarAdInfo similarAdInfoLJJLIIIJL = LJJLIIIJL();
        if (similarAdInfoLJJLIIIJL != null) {
            similarAdGapType = similarAdInfoLJJLIIIJL.getSimilarAdGapType();
        } else {
            similarAdGapType = null;
        }
        if (similarAdGapType == SimilarAdGapType.GAP_0 && (pair = this.G) != null && pair.getSecond() != null && !this.K) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(v1);
            sb.append(" unselect: cache similar ad: similarAdModelInfo is null: ");
            if (this.G == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            StringBuilderCache.release(sb);
            Pair<Long, SimilarAdModel> pair2 = this.G;
            if (pair2 != null) {
                Aweme[] awemeArr = new Aweme[1];
                Aweme aweme = this.a.getAweme();
                if (aweme != null && (awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                    adDislikeModel = awemeRawAdLIZIZ6.getAdDislikeModel();
                } else {
                    adDislikeModel = null;
                }
                Aweme aweme2 = this.a.getAweme();
                if (aweme2 != null && (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                    adFeedbackPanelStyle = awemeRawAdLIZIZ5.getAdFeedbackPanelStyle();
                } else {
                    adFeedbackPanelStyle = 1;
                }
                Aweme aweme3 = this.a.getAweme();
                if (aweme3 != null && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null) {
                    adFeedbackTags = awemeRawAdLIZIZ4.getAdFeedbackTags();
                } else {
                    adFeedbackTags = null;
                }
                Aweme aweme4 = this.a.getAweme();
                if (aweme4 == null || (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme4)) == null || (logExtra = awemeRawAdLIZIZ3.getLogExtra()) == null) {
                    logExtra = "";
                }
                Aweme aweme5 = this.a.getAweme();
                if (aweme5 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme5)) != null) {
                    lokiComponents2 = awemeRawAdLIZIZ2.getLokiComponents();
                } else {
                    lokiComponents2 = null;
                }
                long jLongValue = pair2.getFirst().longValue();
                Aweme aweme6 = this.a.getAweme();
                if (aweme6 == null || (aid = aweme6.getAid()) == null) {
                    aid = "";
                }
                awemeArr[0] = C13HS.LIZ(adDislikeModel, adFeedbackPanelStyle, adFeedbackTags, logExtra, lokiComponents2, jLongValue, aid, pair2.getSecond());
                List<? extends Aweme> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(awemeArr);
                CandidateAwemeManagerV2 candidateAwemeManagerV2 = CandidateAwemeManagerV2.LIZ;
                if (CandidateAwemeManagerV2.LIZJ()) {
                    candidateAwemeManagerV2.LIZ(listMutableListOf);
                } else {
                    CandidateAwemeManager.LIZ.LIZ(listMutableListOf);
                }
            }
            SimilarAdInfo similarAdInfoLJJLIIIJL2 = LJJLIIIJL();
            if (similarAdInfoLJJLIIIJL2 != null) {
                similarAdInfoLJJLIIIJL2.setAsyncSimilarStatus(SimilarAdStatus.GAP_0_FAILED);
            }
            Aweme aweme7 = this.a.getAweme();
            if (aweme7 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme7)) != null && (lokiComponents = awemeRawAdLIZIZ.getLokiComponents()) != null && (it = lokiComponents.iterator()) != null) {
                while (it.hasNext()) {
                    try {
                        objCreateFailure = new JSONObject(it.next());
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.pit.sim13.sim33", "ounsel", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    JSONObject jSONObject = (JSONObject) objCreateFailure;
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("host_data");
                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optBoolean("is_similar_ad_full_screen_container")) {
                        it.remove();
                    }
                }
            }
        }
        SimilarAdInfo similarAdInfoLJJLIIIJL3 = LJJLIIIJL();
        if (similarAdInfoLJJLIIIJL3 != null) {
            similarAdGapType2 = similarAdInfoLJJLIIIJL3.getSimilarAdGapType();
        } else {
            similarAdGapType2 = null;
        }
        if (similarAdGapType2 == SimilarAdGapType.GAP_N) {
            View view = this.f9198X;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.f9199Y;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            View view3 = this.Z;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            View view4 = this.H0;
            if (view4 != null && (viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.jm)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view4);
            }
            C191Z c191z = this.A;
            if (c191z != null && (iLokiBusLIZ = c191z.LIZ()) != null) {
                iLokiBusLIZ.LJ("viewDisappeared", null);
            }
        }
        this.W = -1L;
        LJJLIIJ();
        this.S = false;
        this.T = false;
        this.U = false;
        C787810Uoa.LJII(this.f9197O);
        C20026013Hb.LIZ.getClass();
        C20027213Hn c20027213Hn = C20026013Hb.LIZIZ;
        if (c20027213Hn != null) {
            parent = c20027213Hn.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, C20026013Hb.LIZIZ);
        }
        C20027213Hn c20027213Hn2 = C20026013Hb.LIZIZ;
        if (c20027213Hn2 != null && !c20027213Hn2.d && (interfaceC20026413Hf = c20027213Hn2.a) != null) {
            interfaceC20026413Hf.release();
        }
        C20026013Hb.LIZIZ = null;
        C20026013Hb.LIZJ = null;
        C13HO c13ho = this.I;
        if (c13ho != null && (qArchLiveData3 = c13ho.a) != null) {
            qArchLiveData3.removeObserver(this.L0);
        }
        C13HO c13ho2 = this.I;
        if (c13ho2 != null && (qArchLiveData2 = c13ho2.a) != null) {
            qArchLiveData2.removeObserver(this.V0);
        }
        C13HO c13ho3 = this.I;
        if (c13ho3 != null && (qArchLiveData = c13ho3.a) != null) {
            qArchLiveData.removeObserver(this.P0);
        }
        Fragment fragment = this.a.getFragment();
        if (fragment != null && (c1673740tY1LIZ = C08OV.LIZ(fragment, 6)) != null && (c1673830tYA = c1673740tY1LIZ.g) != null) {
            c1673830tYA.removeObserver(this.b1);
        }
        this.K = false;
        this.G = null;
        this.N = -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.13Ed] */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.13Hc] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0lVQ] */
    public SimilarAdFeedComponent(final C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(230));
        this.C = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(226));
        this.D = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(229));
        this.E = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(228));
        this.F = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(227));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(provider, 92));
        this.L = new LinkedHashSet();
        this.M = new Runnable() { // from class: X.13Ed
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                Long creativeId;
                AwemeRawAd awemeRawAdLIZIZ;
                JSONObject jSONObject = null;
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    C146D c146d = provider;
                    jSONObject2.put("trigger_action", "web_page_stay");
                    JSONObject jSONObject3 = new JSONObject();
                    Aweme aweme = c146d.getAweme();
                    if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                        creativeId = awemeRawAdLIZIZ.getCreativeId();
                    } else {
                        creativeId = null;
                    }
                    jSONObject3.put("cid", creativeId);
                    jSONObject2.put("extra_params", jSONObject3);
                    JSONObject jSONObject4 = new JSONObject();
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("message_trigger", jSONObject2);
                    jSONObject4.put("client_side_params", jSONObject5);
                    jSONObject = jSONObject4;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.pit.sim13.SimilarAdFeedComponent$fetchSimilarAdRunnable$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                }
                AwemeAdRankPitayaService.LIZ.LJIJJ(6, jSONObject);
            }
        };
        this.N = -1;
        this.f9197O = new InterfaceC787820Uob() { // from class: X.13Hc
            @Override // X.InterfaceC787820Uob
            public final void S1(int i, ConvertPageType type) {
                Intrinsics.checkNotNullParameter(type, "type");
                SimilarAdFeedComponent similarAdFeedComponent = this.a;
                if (similarAdFeedComponent.N == -1) {
                    similarAdFeedComponent.N = i;
                    Handler handler = (Handler) similarAdFeedComponent.H.getValue();
                    SimilarAdFeedComponent similarAdFeedComponent2 = this.a;
                    handler.postDelayed(similarAdFeedComponent2.M, ((Number) similarAdFeedComponent2.B.getValue()).longValue());
                }
            }

            @Override // X.InterfaceC787820Uob
            public final void Gg(int i, long j, ConvertPageType type) {
                Intrinsics.checkNotNullParameter(type, "type");
                SimilarAdFeedComponent similarAdFeedComponent = this.a;
                if (similarAdFeedComponent.N == i) {
                    QmiHandler.removeCallbacks2((Handler) similarAdFeedComponent.H.getValue(), this.a.M);
                    this.a.N = -1;
                }
            }
        };
        C1364590lVO c1364590lVO = new C1364590lVO(ViewConfiguration.get(provider.getContext()).getScaledPagingTouchSlop() / 2.0f);
        c1364590lVO.LJII = new ALambdaS871S0100000_40(this, 93);
        this.Q = c1364590lVO;
        final float scaledPagingTouchSlop = ViewConfiguration.get(provider.getContext()).getScaledPagingTouchSlop() / 2.0f;
        this.R = new InterfaceC1667240tNX(scaledPagingTouchSlop) { // from class: X.0lVQ
            public final float LIZ;
            public float LIZIZ;
            public float LIZJ;
            public float LIZLLL;
            public float LJ;
            public float LJFF;
            public int LJI;

            {
                this.LIZ = scaledPagingTouchSlop;
            }

            public final boolean LIZJ(MotionEvent motionEvent) {
                this.LIZLLL = motionEvent.getX() - this.LIZIZ;
                this.LJ = motionEvent.getY() - this.LIZJ;
                this.LJFF = Math.abs(this.LIZLLL);
                float fAbs = Math.abs(this.LJ);
                if (this.LIZLLL < (-this.LIZ) && this.LJFF > fAbs) {
                    this.LJI = 4;
                }
                if (this.LJI != 0) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:26:0x0039  */
            @Override // X.InterfaceC1667240tNX
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZ(android.view.MotionEvent r5, android.view.ViewGroup r6) {
                /*
                    r4 = this;
                    java.lang.String r0 = "view"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    r3 = 0
                    if (r5 != 0) goto L9
                    return r3
                L9:
                    int r1 = r5.getActionMasked()
                    r2 = 1
                    if (r1 == 0) goto L43
                    if (r1 == r2) goto L39
                    r0 = 2
                    if (r1 == r0) goto L19
                    r0 = 3
                    if (r1 == r0) goto L39
                L18:
                    return r3
                L19:
                    int r1 = r4.LJI
                    r0 = 4
                    if (r1 != r0) goto L1f
                    return r3
                L1f:
                    boolean r0 = r4.LIZJ(r5)
                    if (r0 == 0) goto L2f
                    android.view.ViewParent r0 = r6.getParent()
                    if (r0 == 0) goto L18
                    r0.requestDisallowInterceptTouchEvent(r2)
                    return r3
                L2f:
                    android.view.ViewParent r0 = r6.getParent()
                    if (r0 == 0) goto L18
                    r0.requestDisallowInterceptTouchEvent(r3)
                    return r3
                L39:
                    android.view.ViewParent r0 = r6.getParent()
                    if (r0 == 0) goto L18
                    r0.requestDisallowInterceptTouchEvent(r3)
                    return r3
                L43:
                    float r0 = r5.getX()
                    r4.LIZIZ = r0
                    float r0 = r5.getY()
                    r4.LIZJ = r0
                    android.view.ViewParent r0 = r6.getParent()
                    if (r0 == 0) goto L18
                    r0.requestDisallowInterceptTouchEvent(r2)
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1364610lVQ.LIZ(android.view.MotionEvent, android.view.ViewGroup):boolean");
            }

            /* JADX WARN: Code restructure failed: missing block: B:10:0x0014, code lost:
            
                if (r2 != 3) goto L11;
             */
            @Override // X.InterfaceC1667240tNX
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZIZ(android.view.MotionEvent r5, android.view.ViewGroup r6) {
                /*
                    r4 = this;
                    java.lang.String r0 = "view"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    r3 = 0
                    if (r5 != 0) goto L9
                    return r3
                L9:
                    int r2 = r5.getActionMasked()
                    r1 = 1
                    if (r2 == r1) goto L35
                    r0 = 2
                    if (r2 == r0) goto L17
                    r0 = 3
                    if (r2 == r0) goto L35
                L16:
                    return r1
                L17:
                    int r0 = r4.LJI
                    if (r0 != 0) goto L16
                    boolean r0 = r4.LIZJ(r5)
                    if (r0 == 0) goto L2b
                    android.view.ViewParent r0 = r6.getParent()
                    if (r0 == 0) goto L16
                    r0.requestDisallowInterceptTouchEvent(r1)
                    return r1
                L2b:
                    android.view.ViewParent r0 = r6.getParent()
                    if (r0 == 0) goto L16
                    r0.requestDisallowInterceptTouchEvent(r3)
                    return r1
                L35:
                    int r0 = r4.LJI
                    if (r0 != 0) goto L3a
                    r1 = 0
                L3a:
                    r0 = 0
                    r4.LIZIZ = r0
                    r4.LIZJ = r0
                    r4.LIZLLL = r0
                    r4.LJ = r0
                    r4.LJI = r3
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1364610lVQ.LIZIZ(android.view.MotionEvent, android.view.ViewGroup):boolean");
            }
        };
        this.W = -1L;
        this.L0 = new AObjectS177S0100000_40(this, 37);
        this.P0 = new AObjectS177S0100000_40(this, 39);
        this.V0 = new AObjectS177S0100000_40(this, 38);
        this.b1 = new AObjectS177S0100000_40(this, 40);
        this.g1 = new ALambdaS871S0100000_40(this, 94);
        this.p1 = new ALambdaS565S0200000_40(this, provider, 8);
        this.u1 = new AObjectS92S0200000_40(this, provider, 5);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJJIZ(java.lang.String r12, java.util.Map<java.lang.String, java.lang.Object> r13) {
        /*
            r11 = this;
            X.146D r0 = r11.a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r1 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            X.0qvP r2 = new X.0qvP
            java.lang.String r3 = "draw_ad"
            if (r1 == 0) goto L1c
            java.lang.Long r0 = r1.getCreativeId()
            if (r0 == 0) goto L1c
            java.lang.String r5 = r0.toString()
            if (r5 != 0) goto L1e
        L1c:
            java.lang.String r5 = "0"
        L1e:
            r8 = 0
            if (r1 == 0) goto L6c
            java.lang.String r6 = r1.getLogExtra()
            java.lang.Long r0 = r1.getGroupId()
            if (r0 == 0) goto L6d
            java.lang.String r7 = r0.toString()
        L2f:
            java.lang.String r9 = "similar_ad"
            r10 = 32
            r4 = r12
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            X.0qr1 r4 = X.C1572940qvR.LIZ(r2)
            r1 = 1
            kotlin.Pair[] r3 = new kotlin.Pair[r1]
            com.ss.android.ugc.aweme.feed.model.SimilarAdInfo r0 = r11.LJJLIIIJL()
            if (r0 == 0) goto L48
            com.ss.android.ugc.aweme.feed.model.SimilarAdGapType r8 = r0.getSimilarAdGapType()
        L48:
            com.ss.android.ugc.aweme.feed.model.SimilarAdGapType r0 = com.ss.android.ugc.aweme.feed.model.SimilarAdGapType.GAP_0
            r2 = 0
            if (r8 != r0) goto L4e
            r1 = 0
        L4e:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r0 = "gap"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r3[r2] = r0
            java.util.Map r1 = kotlin.collections.MapsKt.mutableMapOf(r3)
            if (r13 == 0) goto L63
            r1.putAll(r13)
        L63:
            X.12Zc r0 = r4.LJIILIIL
            r0.LIZ(r1)
            r4.LIZIZ()
            return
        L6c:
            r6 = r8
        L6d:
            r7 = r8
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.pitaya.similar.SimilarAdFeedComponent.LJJLIIIJJIZ(java.lang.String, java.util.Map):void");
    }
}
