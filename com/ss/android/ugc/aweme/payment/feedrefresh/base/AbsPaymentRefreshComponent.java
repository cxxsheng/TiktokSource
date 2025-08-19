package com.ss.android.ugc.aweme.payment.feedrefresh.base;

import X.C1136680fZn;
import X.C1397770mMu;
import X.C1681050tjo;
import X.C1692890u2u;
import X.C1693090u3E;
import X.C1693610u44;
import X.C1693620u45;
import X.C1693640u47;
import X.C1693800u4N;
import X.C1694070u4o;
import X.C1695620u7J;
import X.C16EO;
import X.C1972707hK;
import X.InterfaceC1129310fNu;
import X.InterfaceC1659530tB6;
import X.InterfaceC1693780u4L;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.apm.ApmAgent;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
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
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.payment.autounlock.IAPAutoUnlockViewModel;
import com.ss.android.ugc.aweme.payment.experiment.PaymentPagePullUpRepeatedlySetting;
import com.ss.android.ugc.aweme.payment.experiment.PlayletInnerBillPageAfterPayExperiment;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.PaidVideoVerifyManager;
import com.ss.android.ugc.aweme.payment.feedrefresh.preload.EntBillPreloadViewModel;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.BuyButtonStruct;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.ProductPriceInfo;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public abstract class AbsPaymentRefreshComponent extends AbsChargeFeedComponent {
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f11524J;
    public String K;
    public boolean L;
    public C1397770mMu M;

    public void LLILZIL() {
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void LJIIIZ() {
        super.LJIIIZ();
        LLIZ(getCurrentAweme());
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
        super.onResume();
        Aweme currentAweme = getCurrentAweme();
        if (!this.j.LIZLLL(currentAweme) || this.j.LIZIZ(currentAweme)) {
            return;
        }
        LLIZ(currentAweme);
        LLILZLL(currentAweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onDestroy() {
        super.onDestroy();
        C1692890u2u c1692890u2u = (C1692890u2u) this.H.getValue();
        c1692890u2u.getClass();
        C1692890u2u.LJIIJJI = false;
        C1692890u2u.LJIIL = 0;
        Runnable runnable = c1692890u2u.LJ;
        if (runnable != null) {
            QmiHandler.removeCallbacks2(c1692890u2u.LJIIIIZZ, runnable);
        }
        c1692890u2u.LJ = null;
        ((LinkedHashMap) c1692890u2u.LJFF).clear();
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final void LLIIJI() {
        super.LLIIJI();
        ((C1693620u45) this.I.getValue()).gl1(this.j.LJI());
        ((C1693620u45) this.I.getValue()).fl1();
        C1693620u45 c1693620u45 = (C1693620u45) this.I.getValue();
        String eventName = this.j.LJIIIZ();
        c1693620u45.getClass();
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C1693800u4N c1693800u4NDl1 = c1693620u45.dl1();
        c1693620u45.f3651m.put(eventName, c1693800u4NDl1);
        EventCenter.registerJsEventSubscriber(eventName, c1693800u4NDl1);
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public void LLFZ(C1693640u47 c1693640u47) {
        if (c1693640u47 == null) {
            return;
        }
        C1694070u4o.LIZIZ(c1693640u47, getCurrentAweme(), getEventType());
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public void LJZI(C1681050tjo result) {
        Intrinsics.checkNotNullParameter(result, "result");
        super.LJZI(result);
        if (result.LIZJ) {
            C1694070u4o.LIZJ(result.LIZ, Boolean.valueOf(C1693090u3E.LJIIJ(result.LIZIZ)), result.LIZIZ, result.LIZLLL, getCurrentAweme(), getEventType(), null);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent
    public final void LJZL(Aweme aweme) {
        if (aweme == null) {
            return;
        }
        LJLLLL();
        if (LLIILII(aweme)) {
            LLIZ(aweme);
        }
        if (this.n) {
            LJLL().al1(getContext());
        } else {
            EventBusWrapper.post(new C1136680fZn(true));
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0mMu] */
    public final void LLIZ(Aweme aweme) {
        LifecycleOwner viewLifecycleOwner;
        if (PaidVideoVerifyManager.INSTANCE.checkVerifyPaidVideo(aweme, new ALambdaS506S0200000_33(this, aweme, 78)) && this.M == null) {
            this.M = new FeedPlayContextObserver() { // from class: X.0mMu
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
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
                public final void VC(FeedPlayProgressParam param, String str) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param, str);
                    PaidVideoVerifyManager.INSTANCE.onPlayProgressChanged(this.a.getCurrentAweme(), param.LJ());
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }
            };
            Fragment fragment = getFragment();
            if (fragment != null && (viewLifecycleOwner = fragment.getViewLifecycleOwner()) != null) {
                FeedPlayerContext feedPlayerContext = this.a.feedPlayerContext();
                C1397770mMu c1397770mMu = this.M;
                Intrinsics.checkNotNull(c1397770mMu);
                feedPlayerContext.observer(viewLifecycleOwner, c1397770mMu);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void ce(IFeedViewHolder iFeedViewHolder) {
        Context context = getContext();
        if (context != null && IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            DialogShowingManager.Companion.getInstance(context).setPaymentPayDialogShowing(false);
            List<String> list = C1692890u2u.LJIIIZ;
            ALog.i("AutoOpenPayPageChecker", "stopOpenPayPage");
            C1692890u2u.LJIIJJI = false;
        }
    }

    public void LLILZLL(Aweme aweme) {
        VideoItemParams videoItemParams;
        ALog.i("AbsPaymentRefreshComponent", "checkAutoOpenPage");
        C1692890u2u c1692890u2u = (C1692890u2u) this.H.getValue();
        Activity activityP = this.a.getActivityP();
        FeedParam paramP = this.a.getParamP();
        boolean zLJIIL = LJIIL();
        EntBillPreloadViewModel entBillPreloadViewModel = (EntBillPreloadViewModel) this.A.getValue();
        IAPAutoUnlockViewModel iAPAutoUnlockViewModel = (IAPAutoUnlockViewModel) this.B.getValue();
        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
        if (currentViewHolderP != null) {
            videoItemParams = currentViewHolderP.getVideoItemParams();
        } else {
            videoItemParams = null;
        }
        if (!c1692890u2u.LIZ(aweme, activityP, paramP, zLJIIL, entBillPreloadViewModel, iAPAutoUnlockViewModel, videoItemParams, new AbsPaymentRefreshComponent$checkAutoOpenPage$result$1(this))) {
            LLILZIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public void onPageSelected(int i) {
        String aid;
        int i2;
        String str;
        String aid2;
        EntertainmentProductStruct entertainmentProductStruct;
        String str2;
        ProductPriceInfo productPriceInfo;
        String str3;
        ProductPriceInfo productPriceInfo2;
        String str4;
        String str5;
        BuyButtonStruct buyButtonStruct;
        String str6;
        String aid3;
        Long lValueOf;
        Long lValueOf2;
        String seriesId;
        InterfaceC1129310fNu interfaceC1129310fNu;
        PlayletVideoParam playletVideoParamM;
        super.onPageSelected(i);
        this.L = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected position=");
        sb.append(i);
        ALog.i("AbsPaymentRefreshComponent", StringBuilderCache.release(sb));
        Aweme currentAweme = getCurrentAweme();
        if (!this.j.LIZLLL(currentAweme) || this.j.LIZIZ(currentAweme)) {
            return;
        }
        if (PaymentPagePullUpRepeatedlySetting.LIZ()) {
            String eventType = this.a.getFeedParamP().getEventType();
            ((C1693610u44) this.D.getValue()).a = currentAweme;
            C1692890u2u.LJIILL = eventType;
        }
        this.a.getFeedParamP().setFromBarFirstVideo(this.f11524J);
        String eventType2 = this.a.getFeedParamP().getEventType();
        String aid4 = null;
        if (((Boolean) PlayletInnerBillPageAfterPayExperiment.LIZ.getValue()).booleanValue() && this.f11524J && Intrinsics.areEqual(eventType2, "playlet")) {
            ComponentCallbacks2 activityP = this.a.getActivityP();
            if ((activityP instanceof InterfaceC1129310fNu) && (interfaceC1129310fNu = (InterfaceC1129310fNu) activityP) != null && (playletVideoParamM = interfaceC1129310fNu.M()) != null) {
                lValueOf = Long.valueOf(playletVideoParamM.getEnterEpisode());
            } else {
                lValueOf = null;
            }
            if (currentAweme != null) {
                lValueOf2 = Long.valueOf(currentAweme.getSeriesCurrentEpisode());
            } else {
                lValueOf2 = null;
            }
            String enterFrom = this.a.getFeedParamP().getEnterFrom();
            if (enterFrom == null) {
                enterFrom = eventType2;
            }
            String previousPage = this.a.getFeedParamP().getPreviousPage();
            if (currentAweme != null) {
                seriesId = currentAweme.getSeriesId();
            } else {
                seriesId = null;
            }
            if (!Intrinsics.areEqual(lValueOf, lValueOf2)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[剧集");
                sb2.append(seriesId);
                sb2.append("]集数不匹配 mEnterEpisode=");
                sb2.append(lValueOf);
                sb2.append(", currentEpisode=");
                sb2.append(lValueOf2);
                sb2.append(", 进入短剧内流onPageSelected的剧集集数不匹配, 不自动拉起提单页");
                ALog.i("AbsPaymentRefreshComponent", StringBuilderCache.release(sb2));
                C1695620u7J.LIZIZ.LJIILL(currentAweme, enterFrom, previousPage, lValueOf, lValueOf2, seriesId);
                this.L = true;
            }
        }
        this.f11524J = false;
        Intrinsics.checkNotNull(eventType2);
        Intrinsics.checkNotNullParameter(eventType2, "eventType");
        String str7 = "";
        if (C1693090u3E.LJIIIIZZ(currentAweme)) {
            if (C1693090u3E.LJIIJ(currentAweme)) {
                if (C1693090u3E.LJIIIZ(currentAweme)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("error_code", 101);
                    jSONObject.put("enter_from", eventType2);
                    if (currentAweme == null || (aid3 = currentAweme.getAid()) == null) {
                        aid3 = "";
                    }
                    jSONObject.put("aweme_id", aid3);
                    jSONObject.put("business_scene", C1694070u4o.LIZ(currentAweme, null));
                    String strLIZIZ = C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(currentAweme));
                    if (strLIZIZ == null) {
                        strLIZIZ = "";
                    }
                    jSONObject.put("logid", strLIZIZ);
                    jSONObject.put("error_desc", "购买后下发试看视频");
                    ApmAgent.monitorEvent("entertainment_pay_params_verifier", jSONObject, null, null);
                }
            } else {
                if (currentAweme != null && (entertainmentProductStruct = currentAweme.entertainmentProductInfo) != null && (str2 = entertainmentProductStruct.title) != null && str2.length() != 0) {
                    if (entertainmentProductStruct != null && (productPriceInfo = entertainmentProductStruct.priceInfo) != null && (str3 = productPriceInfo.currentPrice) != null && str3.length() != 0 && entertainmentProductStruct != null && (productPriceInfo2 = entertainmentProductStruct.priceInfo) != null && (str4 = productPriceInfo2.currencyName) != null && str4.length() != 0) {
                        if (entertainmentProductStruct != null && (str5 = entertainmentProductStruct.buySchema) != null && str5.length() != 0) {
                            if (entertainmentProductStruct == null || (buyButtonStruct = entertainmentProductStruct.buttonInfo) == null || (str6 = buyButtonStruct.textWithPrice) == null || str6.length() == 0) {
                                i2 = 604;
                                str = "购买按钮缺失";
                            }
                        } else {
                            i2 = 603;
                            str = "提单页链接丢失";
                        }
                    } else {
                        i2 = 602;
                        str = "价格缺失";
                    }
                } else {
                    i2 = 601;
                    str = "商品名称缺失";
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("error_code", i2);
                if (currentAweme == null || (aid2 = currentAweme.getAid()) == null) {
                    aid2 = "";
                }
                jSONObject2.put("aweme_id", aid2);
                jSONObject2.put("business_scene", C1694070u4o.LIZ(currentAweme, null));
                jSONObject2.put("error_desc", str);
                jSONObject2.put("enter_from", eventType2);
                String strLIZIZ2 = C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(currentAweme));
                if (strLIZIZ2 == null) {
                    strLIZIZ2 = "";
                }
                jSONObject2.put("logid", strLIZIZ2);
                ApmAgent.monitorEvent("entertainment_product_info_verifier", jSONObject2, null, null);
            }
        }
        String str8 = this.K;
        if (currentAweme != null) {
            aid4 = currentAweme.getAid();
        }
        if (!TextUtils.equals(str8, aid4)) {
            if (currentAweme != null && (aid = currentAweme.getAid()) != null) {
                str7 = aid;
            }
            this.K = str7;
            C1692890u2u c1692890u2u = (C1692890u2u) this.H.getValue();
            ((LinkedHashMap) c1692890u2u.LJI).clear();
            ((LinkedHashMap) c1692890u2u.LJII).clear();
        }
        if (!this.L) {
            LLILZLL(currentAweme);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsPaymentRefreshComponent(InterfaceC1659530tB6 feedContext, InterfaceC1693780u4L factory) {
        super(feedContext, factory);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(feedContext, 760));
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 761));
        this.f11524J = true;
        this.K = "";
    }
}
