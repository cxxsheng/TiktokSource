package com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter;

import X.AbstractC988070bi6;
import X.AbstractC992160boh;
import X.C012R;
import X.C1009520cGh;
import X.C1910480zhr;
import X.C19818112Zc;
import X.C547560LSt;
import X.C782380Ufp;
import X.C787940Uon;
import X.C960270azG;
import X.C972830bJW;
import X.C973550bKg;
import X.C980170bVM;
import X.C980180bVN;
import X.C980760bWJ;
import X.C982680bZP;
import X.C985910bec;
import X.C987690bhU;
import X.C988120biB;
import X.C990410bls;
import X.C991980boP;
import X.C992010boS;
import X.C992020boT;
import X.C992110boc;
import X.C996690bw0;
import X.InterfaceC985880beZ;
import X.InterfaceC992870bpq;
import X.InterfaceC997150bwk;
import X.InterfaceC997190bwo;
import Y.AObjectS161S0100000_23;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.util.Range;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.locallife.aweme.groupon.basic.data.NearbyC2CardState;
import com.bytedance.locallife.aweme.groupon.basic.utils.feed.MobUtil;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.ui.NearbyC2BulletCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.viewmodel.NearbyC2BridgeViewModel;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.FeedLynxHandlerThreadVM;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.play.INearbyC2PlayStateListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.GrouponC2AdOverTimeSetting;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedLynxLoadAsynctExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedPreRenderExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedRefreshOptExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedSlowMethodExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2LynxPresenter;
import com.ss.android.ugc.aweme.bizmodule.c2feed.ui.NearbyRespAllEventFrameLayout;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS548S0200000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class NearbyC2LynxPresenter extends AbstractC992160boh implements InterfaceC997150bwk {
    public boolean A;
    public long B;
    public AObjectS161S0100000_23 C;
    public AObjectS161S0100000_23 D;
    public final C991980boP E;
    public boolean F;
    public final C985910bec n;
    public final AbstractC988070bi6 o;
    public final Lazy p;
    public NearbyRespAllEventFrameLayout q;
    public NearbyC2BulletCard r;
    public NearbyC2DynamicCard s;

    /* renamed from: t, reason: collision with root package name */
    public String f8718t;
    public boolean u;
    public NearbyC2BridgeViewModel v;
    public boolean w;
    public boolean x;
    public boolean y;
    public int z;

    @Override // X.InterfaceC990540bm5
    public final boolean LJIL() {
        return true;
    }

    @Override // X.InterfaceC997150bwk
    public final Aweme getCurrentAweme() {
        return null;
    }

    @Override // X.AbstractC992160boh, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.InterfaceC990540bm5
    public final boolean isPlaying() {
        LJJIII("isPlaying...");
        return this.A;
    }

    @Override // X.InterfaceC990540bm5
    public final int LJ() {
        C988120biB c988120biB = this.e;
        if (c988120biB != null) {
            return c988120biB.d;
        }
        return 0;
    }

    @Override // X.InterfaceC990540bm5
    public final void stop() {
        LJJIII("stop...");
        LJIJJ(0);
    }

    @Override // X.InterfaceC997150bwk
    public final void tryStop() {
        LJJIII("tryStop...");
        LJIJJ(0);
    }

    @Override // X.InterfaceC990540bm5
    public final boolean LJIIL() {
        NearbyC2DynamicCard nearbyC2DynamicCard;
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData == null || (nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard()) == null || !nearbyC2DynamicCard.getCanPlay()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC990540bm5
    public final String getUniqueId() {
        NearbyC2DynamicCard nearbyC2DynamicCard;
        String cardId;
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData == null || (nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard()) == null || (cardId = nearbyC2DynamicCard.getCardId()) == null) {
            return "";
        }
        return cardId;
    }

    @Override // X.InterfaceC990540bm5
    public final int priority() {
        NearbyC2DynamicCard nearbyC2DynamicCard;
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData != null && (nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard()) != null && nearbyC2DynamicCard.getCardType() == 7) {
            return 999;
        }
        return 1000;
    }

    @Override // X.AbstractC992160boh
    public final void LJIJ() {
        C996690bw0 c996690bw0;
        Context context;
        Integer numValueOf;
        String aid;
        Aweme aweme;
        LJJIIJ(this.o.itemView.getHeight());
        super.LJIJ();
        this.x = false;
        NearbyC2DynamicCard nearbyC2DynamicCard = null;
        if (this.w) {
            this.w = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("visible aweme(");
            NearbyC2CardData nearbyC2CardData = this.f;
            if ((nearbyC2CardData instanceof NearbyC2CardData) && nearbyC2CardData != null) {
                numValueOf = Integer.valueOf(NearbyC2CardData.getPositionInModule$default(nearbyC2CardData, null, 1, null));
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(") in unbind in lynx ");
            NearbyC2CardData nearbyC2CardData2 = this.f;
            if (nearbyC2CardData2 != null && (aweme = nearbyC2CardData2.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            sb.append(" is hiden");
            StringBuilderCache.release(sb);
            NearbyC2BulletCard nearbyC2BulletCard = this.r;
            if (nearbyC2BulletCard != null) {
                nearbyC2BulletCard.LJFF("onCardHideEvent", new C992020boT("onCardHideEvent"));
            }
        }
        if (NearbyC2FeedRefreshOptExp.LIZ() && isPlaying()) {
            stop();
        }
        C992010boS c992010boS = (C992010boS) this.p.getValue();
        C991980boP eventListener = this.E;
        c992010boS.getClass();
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        Map<String, JsEventSubscriber> map = c992010boS.LIZ;
        eventListener.getClass();
        JsEventSubscriber jsEventSubscriber = (JsEventSubscriber) ((LinkedHashMap) map).get("onCardPlayEvent");
        if (jsEventSubscriber != null) {
            EventCenter.unregisterJsEventSubscriber("onCardPlayEvent", jsEventSubscriber);
        }
        this.F = false;
        NearbyC2BulletCard nearbyC2BulletCard2 = this.r;
        if (nearbyC2BulletCard2 != null && (c996690bw0 = nearbyC2BulletCard2.h) != null && (context = c996690bw0.getContext()) != null) {
            NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
            NearbyPageType nearbyPageType = nearbyC2BulletCard2.a;
            String url = nearbyC2BulletCard2.e;
            Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
            Intrinsics.checkNotNullParameter(url, "url");
            NearbyC2LynxCardPreloadManager.LJIJI(context, nearbyPageType, NearbyC2LynxCardPreloadManager.LJII, url, -1);
        }
        NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager2 = NearbyC2LynxCardPreloadManager.LIZ;
        NearbyC2CardData nearbyC2CardData3 = this.f;
        if (nearbyC2CardData3 != null) {
            nearbyC2DynamicCard = nearbyC2CardData3.getNearbyC2DynamicCard();
        }
        NearbyC2LynxCardPreloadManager.LJJ(nearbyC2DynamicCard);
    }

    @Override // X.AbstractC992160boh, X.InterfaceC988140biD
    public final void onViewAttachedToWindow() {
        String cardId;
        final Aweme aweme;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        FragmentActivity fragmentActivity;
        Handler handler;
        View view;
        NearbyC2DynamicCard nearbyC2DynamicCard2;
        NearbyC2CardData nearbyC2CardData = this.f;
        FragmentActivity fragmentActivity2 = null;
        if (nearbyC2CardData != null && (nearbyC2DynamicCard2 = nearbyC2CardData.getNearbyC2DynamicCard()) != null) {
            cardId = nearbyC2DynamicCard2.getCardId();
        } else {
            cardId = null;
        }
        this.y = true;
        if (cardId != null && StringsKt__StringsKt.contains$default((CharSequence) cardId, (CharSequence) "insert_card", false, 2, (Object) null) && (view = this.o.itemView) != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0boR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Aweme aweme2;
                    int positionInModule$default;
                    boolean z;
                    boolean z2;
                    if (this.a.LJIIJ().getHeight() == 0) {
                        return;
                    }
                    Rect rect = new Rect();
                    this.a.LJIIJ().getGlobalVisibleRect(rect);
                    rect.height();
                    NearbyC2LynxPresenter nearbyC2LynxPresenter = this.a;
                    nearbyC2LynxPresenter.w = true;
                    nearbyC2LynxPresenter.z++;
                    NearbyC2BulletCard nearbyC2BulletCard = nearbyC2LynxPresenter.r;
                    if (nearbyC2BulletCard != null) {
                        NearbyC2CardData nearbyC2CardData2 = nearbyC2LynxPresenter.f;
                        if (nearbyC2CardData2 != null) {
                            aweme2 = nearbyC2CardData2.getAweme();
                        } else {
                            aweme2 = null;
                        }
                        NearbyC2LynxPresenter nearbyC2LynxPresenter2 = this.a;
                        C980760bWJ c980760bWJ = nearbyC2LynxPresenter2.j;
                        NearbyC2CardData nearbyC2CardData3 = nearbyC2LynxPresenter2.f;
                        if (nearbyC2CardData3 != null) {
                            positionInModule$default = NearbyC2CardData.getPositionInModule$default(nearbyC2CardData3, null, 1, null);
                        } else {
                            positionInModule$default = 0;
                        }
                        NearbyC2LynxPresenter nearbyC2LynxPresenter3 = this.a;
                        int i = nearbyC2LynxPresenter3.z;
                        NearbyC2CardData nearbyC2CardData4 = nearbyC2LynxPresenter3.f;
                        if (nearbyC2CardData4 != null && nearbyC2CardData4.isCache()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        NearbyC2CardData nearbyC2CardData5 = this.a.f;
                        if (nearbyC2CardData5 != null && nearbyC2CardData5.isPreload()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        nearbyC2BulletCard.LIZJ(aweme2, c980760bWJ, positionInModule$default, i, z, z2);
                    }
                    NearbyC2LynxPresenter nearbyC2LynxPresenter4 = this.a;
                    InterfaceC985880beZ interfaceC985880beZ = nearbyC2LynxPresenter4.n.LIZIZ;
                    if (interfaceC985880beZ != null) {
                        interfaceC985880beZ.LIZ(nearbyC2LynxPresenter4.f);
                    }
                }
            }, 200L);
        }
        NearbyC2CardData nearbyC2CardData2 = this.f;
        if (nearbyC2CardData2 != null && (aweme = nearbyC2CardData2.getAweme()) != null) {
            TimonTransmit.android_view_View_post(this.o.itemView, new Runnable() { // from class: X.0boX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.o.k2() == 0) {
                        aweme.nearbyIsRight = false;
                    } else {
                        if (this.a.o.k2() != 1) {
                            return;
                        }
                        aweme.nearbyIsRight = true;
                    }
                }
            });
            this.B = System.currentTimeMillis();
            NearbyC2CardData nearbyC2CardData3 = this.f;
            if (nearbyC2CardData3 != null && (nearbyC2DynamicCard = nearbyC2CardData3.getNearbyC2DynamicCard()) != null && nearbyC2DynamicCard.isAdCard()) {
                Runnable runnable = new Runnable() { // from class: X.0boO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        NearbyC2DynamicCard nearbyC2DynamicCard3;
                        AwemeRawAd adData;
                        int cardType;
                        NearbyC2DynamicCard nearbyC2DynamicCard4;
                        NearbyC2DynamicCard nearbyC2DynamicCard5;
                        NearbyC2CardData nearbyC2CardData4 = this.a.f;
                        if (nearbyC2CardData4 != null && (nearbyC2DynamicCard5 = nearbyC2CardData4.getNearbyC2DynamicCard()) != null) {
                            nearbyC2DynamicCard5.getAdData();
                        }
                        NearbyC2CardData nearbyC2CardData5 = this.a.f;
                        if (nearbyC2CardData5 != null && (nearbyC2DynamicCard3 = nearbyC2CardData5.getNearbyC2DynamicCard()) != null && (adData = nearbyC2DynamicCard3.getAdData()) != null) {
                            NearbyC2LynxPresenter nearbyC2LynxPresenter = this.a;
                            ISendTrackService.LIZ.getClass();
                            C930390aD4.LIZ().LIZ("show", adData.getClickTrackUrlList(), adData.getCreativeId(), adData.getLogExtra());
                            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", adData, "show", null);
                            NearbyC2CardData nearbyC2CardData6 = nearbyC2LynxPresenter.f;
                            if (nearbyC2CardData6 != null && (nearbyC2DynamicCard4 = nearbyC2CardData6.getNearbyC2DynamicCard()) != null) {
                                cardType = nearbyC2DynamicCard4.getCardType();
                            } else {
                                cardType = 0;
                            }
                            c19818112ZcLJ.LIZJ(Integer.valueOf(cardType), "card_type");
                            c19818112ZcLJ.LJIIIZ();
                        }
                    }
                };
                if (NearbyC2FeedSlowMethodExp.LIZ()) {
                    Context context = this.d;
                    if (context instanceof FragmentActivity) {
                        fragmentActivity = (FragmentActivity) context;
                    } else {
                        fragmentActivity = null;
                    }
                    if (C782380Ufp.LIZ(fragmentActivity) != null) {
                        Context context2 = this.d;
                        if (context2 instanceof FragmentActivity) {
                            fragmentActivity2 = (FragmentActivity) context2;
                        }
                        FeedLynxHandlerThreadVM feedLynxHandlerThreadVMLIZ = C782380Ufp.LIZ(fragmentActivity2);
                        if (feedLynxHandlerThreadVMLIZ != null && (handler = (Handler) feedLynxHandlerThreadVMLIZ.b.getValue()) != null) {
                            handler.post(runnable);
                            return;
                        }
                        return;
                    }
                }
                runnable.run();
            }
        }
    }

    @Override // X.AbstractC992160boh, X.InterfaceC988140biD
    public final void onViewDetachedFromWindow() {
        INearbyC2PlayStateListener iNearbyC2PlayStateListener;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        NearbyC2CardData nearbyC2CardData;
        NearbyC2DynamicCard nearbyC2DynamicCard2;
        AwemeRawAd adData;
        int cardType;
        NearbyC2DynamicCard nearbyC2DynamicCard3;
        NearbyC2DynamicCard nearbyC2DynamicCard4;
        super.onViewDetachedFromWindow();
        int cardType2 = 0;
        this.y = false;
        long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(System.currentTimeMillis() - this.B, 0L);
        NearbyC2CardData nearbyC2CardData2 = this.f;
        if (nearbyC2CardData2 != null && (nearbyC2DynamicCard = nearbyC2CardData2.getNearbyC2DynamicCard()) != null && nearbyC2DynamicCard.isAdCard() && (nearbyC2CardData = this.f) != null && (nearbyC2DynamicCard2 = nearbyC2CardData.getNearbyC2DynamicCard()) != null && (adData = nearbyC2DynamicCard2.getAdData()) != null) {
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", adData, "break", null);
            NearbyC2CardData nearbyC2CardData3 = this.f;
            if (nearbyC2CardData3 != null && (nearbyC2DynamicCard4 = nearbyC2CardData3.getNearbyC2DynamicCard()) != null) {
                cardType = nearbyC2DynamicCard4.getCardType();
            } else {
                cardType = 0;
            }
            c19818112ZcLJ.LIZJ(Integer.valueOf(cardType), "card_type");
            c19818112ZcLJ.LIZLLL(Long.valueOf(jCoerceAtLeast), "duration");
            c19818112ZcLJ.LJIIIZ();
            if (jCoerceAtLeast > ((Number) GrouponC2AdOverTimeSetting.LIZ.getValue()).longValue()) {
                C19818112Zc c19818112ZcLJ2 = AdLogService.LJI().LJ("draw_ad", adData, "over", null);
                NearbyC2CardData nearbyC2CardData4 = this.f;
                if (nearbyC2CardData4 != null && (nearbyC2DynamicCard3 = nearbyC2CardData4.getNearbyC2DynamicCard()) != null) {
                    cardType2 = nearbyC2DynamicCard3.getCardType();
                }
                c19818112ZcLJ2.LIZJ(Integer.valueOf(cardType2), "card_type");
                c19818112ZcLJ2.LJIIIZ();
            }
        }
        if (LJIIL() && (iNearbyC2PlayStateListener = this.n.LIZLLL) != null) {
            iNearbyC2PlayStateListener.LIZ(this, new Range<>(Float.valueOf(0.0f), Float.valueOf(0.0f)));
        }
    }

    public final void LJJIIZ(NearbyC2CardData nearbyC2CardData) {
        NearbyC2DynamicCard nearbyC2DynamicCard;
        String recommendAfterClickData = null;
        if (nearbyC2CardData != null) {
            nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard();
        } else {
            nearbyC2DynamicCard = null;
        }
        this.s = nearbyC2DynamicCard;
        if (nearbyC2CardData != null) {
            recommendAfterClickData = nearbyC2CardData.getRecommendAfterClickData();
        }
        this.f8718t = recommendAfterClickData;
    }

    @Override // X.InterfaceC990540bm5
    public final void play(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("play...isResume = ");
        sb.append(z);
        LJJIII(StringBuilderCache.release(sb));
        LJIJJ(1);
    }

    @Override // X.AbstractC992160boh
    public final boolean LJIILLIIL(NearbyC2CardData nearbyC2CardData) throws JSONException {
        Intrinsics.checkNotNullParameter(nearbyC2CardData, "nearbyC2CardData");
        int cardIndex = 0;
        if (this.r == null) {
            LJJI(nearbyC2CardData, false);
            if (!LJJII(nearbyC2CardData, true, false)) {
                return false;
            }
        } else {
            LJJIIZI(nearbyC2CardData, true);
        }
        NearbyRespAllEventFrameLayout nearbyRespAllEventFrameLayout = this.q;
        Intrinsics.checkNotNull(nearbyRespAllEventFrameLayout);
        NearbyC2DynamicCard nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard();
        if (nearbyC2DynamicCard != null) {
            cardIndex = nearbyC2DynamicCard.getCardIndex();
        }
        nearbyRespAllEventFrameLayout.setCardIndex(cardIndex);
        this.F = true;
        return true;
    }

    public final void LJIJJ(int i) {
        String cardId;
        int cardType;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        NearbyC2DynamicCard nearbyC2DynamicCard2;
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        this.A = z;
        NearbyC2BulletCard nearbyC2BulletCard = this.r;
        if (nearbyC2BulletCard != null) {
            C992020boT c992020boT = new C992020boT("onCardPlayerControlEvent");
            c992020boT.LJIILJJIL = i;
            NearbyC2CardData nearbyC2CardData = this.f;
            if (nearbyC2CardData == null || (nearbyC2DynamicCard2 = nearbyC2CardData.getNearbyC2DynamicCard()) == null || (cardId = nearbyC2DynamicCard2.getCardId()) == null) {
                cardId = "";
            }
            c992020boT.LIZJ = cardId;
            NearbyC2CardData nearbyC2CardData2 = this.f;
            if (nearbyC2CardData2 != null && (nearbyC2DynamicCard = nearbyC2CardData2.getNearbyC2DynamicCard()) != null) {
                cardType = nearbyC2DynamicCard.getCardType();
            } else {
                cardType = -1;
            }
            c992020boT.LIZLLL = cardType;
            nearbyC2BulletCard.LJFF("onCardPlayerControlEvent", c992020boT);
        }
    }

    @Override // X.InterfaceC990540bm5
    public final Range<Float> LJIJJLI(Range<Float> curRange) {
        Intrinsics.checkNotNullParameter(curRange, "curRange");
        Float f = C992110boc.LIZ;
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        if (f != null) {
            float fFloatValue = f.floatValue();
            if (curRange.contains((Range<Float>) fValueOf2)) {
                return new Range<>(Float.valueOf((1.0f * (1 - fFloatValue)) + 0.0f), fValueOf2);
            }
            return new Range<>(fValueOf, Float.valueOf((fFloatValue * 1.0f) + 0.0f));
        }
        return new Range<>(fValueOf, fValueOf2);
    }

    public final boolean LJJIFFI(NearbyC2CardData nearbyC2CardData) {
        if ((this.s != null && !Intrinsics.areEqual(nearbyC2CardData.getNearbyC2DynamicCard(), this.s)) || !Intrinsics.areEqual(nearbyC2CardData.getRecommendAfterClickData(), this.f8718t) || nearbyC2CardData.isDislike() != this.u || nearbyC2CardData.isForceUpdate()) {
            return true;
        }
        return false;
    }

    public final void LJJIII(String str) {
        String cardId;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cardId = ");
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData != null && (nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard()) != null) {
            cardId = nearbyC2DynamicCard.getCardId();
        } else {
            cardId = null;
        }
        sb.append(cardId);
        sb.append(' ');
        sb.append(str);
        StringBuilderCache.release(sb);
    }

    public static JSONObject LJJ(NearbyC2CardData nearbyC2CardData) throws JSONException {
        String recommendAfterClickData;
        boolean z;
        if (nearbyC2CardData != null && (recommendAfterClickData = nearbyC2CardData.getRecommendAfterClickData()) != null && C1009520cGh.LIZ(recommendAfterClickData)) {
            try {
                String recommendAfterClickData2 = nearbyC2CardData.getRecommendAfterClickData();
                Intrinsics.checkNotNull(recommendAfterClickData2);
                JSONObject jSONObject = new JSONObject(recommendAfterClickData2);
                if (nearbyC2CardData.getFirstShowRecommendAfterClick()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    jSONObject.put("first_show", 1);
                    nearbyC2CardData.setFirstShowRecommendAfterClick(false);
                }
                return jSONObject;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.f.pre.nea38", "gen1rec2afcld", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
        return new JSONObject();
    }

    public final void LJJIIJ(int i) {
        Integer numValueOf;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        NearbyC2DynamicCard nearbyC2DynamicCard2;
        NearbyC2DynamicCard nearbyC2DynamicCard3;
        if (!this.x) {
            return;
        }
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData == null || (nearbyC2DynamicCard3 = nearbyC2CardData.getNearbyC2DynamicCard()) == null || nearbyC2DynamicCard3.getLastMeasureHeight() != i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onHeightChange，pos = ");
            sb.append(this.o.getAdapterPosition());
            sb.append(", data记录高度");
            NearbyC2CardData nearbyC2CardData2 = this.f;
            if (nearbyC2CardData2 != null && (nearbyC2DynamicCard = nearbyC2CardData2.getNearbyC2DynamicCard()) != null) {
                numValueOf = Integer.valueOf(nearbyC2DynamicCard.getLastMeasureHeight());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", new = ");
            sb.append(i);
            StringBuilderCache.release(sb);
        }
        NearbyC2CardData nearbyC2CardData3 = this.f;
        if (nearbyC2CardData3 != null && (nearbyC2DynamicCard2 = nearbyC2CardData3.getNearbyC2DynamicCard()) != null) {
            nearbyC2DynamicCard2.setLastMeasureHeight(i);
        }
    }

    @Override // X.AbstractC992160boh, X.InterfaceC988090bi8
    public final void LIZ(NearbyC2CardState contextState) {
        Aweme aweme;
        String cardId;
        int positionInModule$default;
        boolean z;
        boolean z2;
        String str;
        String str2;
        Aweme aweme2;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        Aweme aweme3;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        NearbyC2CardData nearbyC2CardData = this.f;
        boolean z3 = true;
        if (nearbyC2CardData != null && (aweme = nearbyC2CardData.getAweme()) != null && !aweme.isNearbyPartialClientShow) {
            NearbyC2CardData nearbyC2CardData2 = this.f;
            if (nearbyC2CardData2 != null && (aweme3 = nearbyC2CardData2.getAweme()) != null) {
                aweme3.isNearbyPartialClientShow = true;
            }
            NearbyC2BulletCard nearbyC2BulletCard = this.r;
            if (nearbyC2BulletCard != null) {
                C992020boT c992020boT = new C992020boT("onCardPartialShowEvent");
                NearbyC2CardData nearbyC2CardData3 = this.f;
                if (nearbyC2CardData3 == null || (nearbyC2DynamicCard = nearbyC2CardData3.getNearbyC2DynamicCard()) == null || (cardId = nearbyC2DynamicCard.getCardId()) == null) {
                    cardId = "";
                }
                c992020boT.LIZJ = cardId;
                NearbyC2CardData nearbyC2CardData4 = this.f;
                String str3 = null;
                if (nearbyC2CardData4 != null) {
                    positionInModule$default = NearbyC2CardData.getPositionInModule$default(nearbyC2CardData4, null, 1, null);
                } else {
                    positionInModule$default = 0;
                }
                c992020boT.LJ = positionInModule$default;
                NearbyC2CardData nearbyC2CardData5 = this.f;
                if (nearbyC2CardData5 != null && nearbyC2CardData5.isCache()) {
                    z = true;
                } else {
                    z = false;
                }
                c992020boT.LJIIL = z;
                NearbyC2CardData nearbyC2CardData6 = this.f;
                if (nearbyC2CardData6 != null && nearbyC2CardData6.isPreload()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c992020boT.LJIILIIL = z2;
                C980760bWJ c980760bWJ = this.j;
                if (c980760bWJ != null) {
                    str = c980760bWJ.b;
                } else {
                    str = null;
                }
                c992020boT.LJIIIIZZ = str;
                if (c980760bWJ != null) {
                    str2 = c980760bWJ.c;
                } else {
                    str2 = null;
                }
                c992020boT.LJII = str2;
                if (c980760bWJ != null) {
                    str3 = c980760bWJ.a;
                }
                c992020boT.LJIIIZ = str3;
                NearbyC2CardData nearbyC2CardData7 = this.f;
                if (nearbyC2CardData7 == null || (aweme2 = nearbyC2CardData7.getAweme()) == null || !aweme2.nearbyIsRight) {
                    z3 = false;
                }
                c992020boT.LJI = z3;
                nearbyC2BulletCard.LJFF("onCardPartialShowEvent", c992020boT);
            }
        }
    }

    public final C980170bVM LJJIIJZLJL(NearbyC2CardData nearbyC2CardData) throws JSONException {
        String schema;
        String cardData;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        C1910480zhr cardStyle;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        NearbyC2DynamicCard nearbyC2DynamicCard2;
        Context context = this.d;
        Intrinsics.checkNotNull(context);
        if (nearbyC2CardData == null || (nearbyC2DynamicCard2 = nearbyC2CardData.getNearbyC2DynamicCard()) == null || (schema = nearbyC2DynamicCard2.getSchema()) == null) {
            schema = "";
        }
        C980170bVM c980170bVM = new C980170bVM(context, schema);
        Integer numValueOf = null;
        if (nearbyC2CardData != null && (nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard()) != null) {
            cardData = nearbyC2DynamicCard.getCardData();
        } else {
            cardData = null;
        }
        c980170bVM.LIZLLL = cardData;
        NearbyRespAllEventFrameLayout container = this.q;
        Intrinsics.checkNotNull(container);
        Intrinsics.checkNotNullParameter(container, "container");
        c980170bVM.LJ = container;
        if (nearbyC2CardData != null) {
            boolValueOf = Boolean.valueOf(nearbyC2CardData.isCache());
        } else {
            boolValueOf = null;
        }
        c980170bVM.LIZ(C547560LSt.LIZLLL(boolValueOf, false));
        if (nearbyC2CardData != null) {
            boolValueOf2 = Boolean.valueOf(nearbyC2CardData.isDislike());
        } else {
            boolValueOf2 = null;
        }
        c980170bVM.LJII = C547560LSt.LIZLLL(boolValueOf2, false);
        JSONObject data = LJJ(nearbyC2CardData);
        Intrinsics.checkNotNullParameter(data, "data");
        c980170bVM.LJIIIIZZ = data;
        if (nearbyC2CardData != null && (cardStyle = nearbyC2CardData.getCardStyle()) != null) {
            numValueOf = Integer.valueOf(cardStyle.LIZ());
        }
        c980170bVM.LJIIJJI = numValueOf;
        if (NearbyC2FeedLynxLoadAsynctExp.LIZ()) {
            c980170bVM.LJIIJ = (int) Math.ceil((UIUtils.getScreenWidth(this.d) - DuxUnitExtensionKt.LJIIIIZZ(this.n.LJ.LJII)) / 2.0f);
        }
        return c980170bVM;
    }

    @Override // X.AbstractC992160boh
    public final void LJIIJJI(View itemView) {
        C2Model c2Model;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        NearbyC2DynamicCard nearbyC2DynamicCard2;
        C2Model c2Model2;
        C2Model c2Model3;
        NearbyC2DynamicCard nearbyC2DynamicCard3;
        NearbyC2DynamicCard nearbyC2DynamicCard4;
        Integer numValueOf;
        NearbyC2DynamicCard nearbyC2DynamicCard5;
        Integer numValueOf2;
        NearbyC2DynamicCard nearbyC2DynamicCard6;
        NearbyC2CardData nearbyC2CardData;
        NearbyC2DynamicCard nearbyC2DynamicCard7;
        String cardId;
        C2Model c2Model4;
        int cardIndex;
        NearbyC2CardData nearbyC2CardData2;
        NearbyC2DynamicCard nearbyC2DynamicCard8;
        NearbyRespAllEventFrameLayout nearbyRespAllEventFrameLayout;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        NearbyRespAllEventFrameLayout nearbyRespAllEventFrameLayout2 = (NearbyRespAllEventFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.r4d);
        this.q = nearbyRespAllEventFrameLayout2;
        if (nearbyRespAllEventFrameLayout2 != null) {
            nearbyRespAllEventFrameLayout2.setOnClickListener(new ALambdaS548S0200000_23(this, itemView, 20));
        }
        if (!C012R.LIZ && (nearbyRespAllEventFrameLayout = this.q) != null) {
            nearbyRespAllEventFrameLayout.setDescendantFocusability(393216);
        }
        int cardIndex2 = 0;
        Integer numValueOf3 = null;
        String recommendAfterClickData = null;
        numValueOf3 = null;
        if (!NearbyC2FeedPreRenderExp.LJIIIZ) {
            LJJI(this.f, false);
            NearbyC2BulletCard nearbyC2BulletCard = this.r;
            if (nearbyC2BulletCard != null) {
                nearbyC2BulletCard.g = new C990410bls(this.n, this.f);
            }
            if (this.d != null && this.q != null) {
                C988120biB c988120biB = this.e;
                if (c988120biB != null) {
                    c2Model2 = c988120biB.c;
                } else {
                    c2Model2 = null;
                }
                if (c2Model2 instanceof NearbyC2CardData) {
                    if (c988120biB != null) {
                        c2Model3 = c988120biB.c;
                    } else {
                        c2Model3 = null;
                    }
                    if ((c2Model3 instanceof NearbyC2CardData) && (nearbyC2CardData = (NearbyC2CardData) c2Model3) != null && (nearbyC2DynamicCard7 = nearbyC2CardData.getNearbyC2DynamicCard()) != null && (cardId = nearbyC2DynamicCard7.getCardId()) != null && cardId.length() != 0) {
                        Map<String, C960270azG> map = C987690bhU.LIZ;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C988120biB c988120biB2 = this.e;
                        if (c988120biB2 != null) {
                            c2Model4 = c988120biB2.c;
                        } else {
                            c2Model4 = null;
                        }
                        if ((c2Model4 instanceof NearbyC2CardData) && (nearbyC2CardData2 = (NearbyC2CardData) c2Model4) != null && (nearbyC2DynamicCard8 = nearbyC2CardData2.getNearbyC2DynamicCard()) != null) {
                            cardIndex = nearbyC2DynamicCard8.getCardIndex();
                        } else {
                            cardIndex = 0;
                        }
                        ((HashMap) map).put(cardId, new C960270azG(jCurrentTimeMillis, cardIndex, false));
                    }
                    C980180bVN c980180bVN = new C980180bVN(LJJIIJZLJL(this.f));
                    C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
                    NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.n.LIZ.getPageType());
                    C787940Uon.LIZ.getClass();
                    if (Intrinsics.areEqual(C787940Uon.LIZJ(), Boolean.TRUE)) {
                        NearbyRespAllEventFrameLayout nearbyRespAllEventFrameLayout3 = this.q;
                        Intrinsics.checkNotNull(nearbyRespAllEventFrameLayout3);
                        NearbyC2CardData nearbyC2CardData3 = this.f;
                        if (nearbyC2CardData3 != null && (nearbyC2DynamicCard6 = nearbyC2CardData3.getNearbyC2DynamicCard()) != null) {
                            numValueOf2 = Integer.valueOf(nearbyC2DynamicCard6.getPredictHeight());
                        } else {
                            numValueOf2 = null;
                        }
                        nearbyRespAllEventFrameLayout3.setPredictHeight(numValueOf2);
                    }
                    NearbyC2BulletCard nearbyC2BulletCard2 = this.r;
                    if (nearbyC2BulletCard2 != null) {
                        NearbyC2CardData nearbyC2CardData4 = this.f;
                        if (nearbyC2CardData4 != null && (nearbyC2DynamicCard5 = nearbyC2CardData4.getNearbyC2DynamicCard()) != null) {
                            numValueOf = Integer.valueOf(nearbyC2DynamicCard5.getCardIndex());
                        } else {
                            numValueOf = null;
                        }
                        nearbyC2BulletCard2.LIZIZ(c980180bVN, false, numValueOf, nearbyC2FmpManagerLIZIZ, false);
                    }
                    NearbyRespAllEventFrameLayout nearbyRespAllEventFrameLayout4 = this.q;
                    Intrinsics.checkNotNull(nearbyRespAllEventFrameLayout4);
                    NearbyC2CardData nearbyC2CardData5 = this.f;
                    if (nearbyC2CardData5 != null && (nearbyC2DynamicCard4 = nearbyC2CardData5.getNearbyC2DynamicCard()) != null) {
                        cardIndex2 = nearbyC2DynamicCard4.getCardIndex();
                    }
                    nearbyRespAllEventFrameLayout4.setCardIndex(cardIndex2);
                    NearbyRespAllEventFrameLayout nearbyRespAllEventFrameLayout5 = this.q;
                    Intrinsics.checkNotNull(nearbyRespAllEventFrameLayout5);
                    nearbyRespAllEventFrameLayout5.LJIILLIIL();
                    NearbyC2CardData nearbyC2CardData6 = this.f;
                    if (nearbyC2CardData6 != null) {
                        nearbyC2DynamicCard3 = nearbyC2CardData6.getNearbyC2DynamicCard();
                    } else {
                        nearbyC2DynamicCard3 = null;
                    }
                    this.s = nearbyC2DynamicCard3;
                    NearbyC2CardData nearbyC2CardData7 = this.f;
                    if (nearbyC2CardData7 != null) {
                        recommendAfterClickData = nearbyC2CardData7.getRecommendAfterClickData();
                    }
                    this.f8718t = recommendAfterClickData;
                    return;
                }
                return;
            }
            return;
        }
        if (this.d == null || this.q == null) {
            return;
        }
        C988120biB c988120biB3 = this.e;
        if (c988120biB3 != null) {
            c2Model = c988120biB3.c;
        } else {
            c2Model = null;
        }
        if (!(c2Model instanceof NearbyC2CardData)) {
            return;
        }
        C787940Uon.LIZ.getClass();
        if (Intrinsics.areEqual(C787940Uon.LIZJ(), Boolean.TRUE)) {
            NearbyRespAllEventFrameLayout nearbyRespAllEventFrameLayout6 = this.q;
            Intrinsics.checkNotNull(nearbyRespAllEventFrameLayout6);
            NearbyC2CardData nearbyC2CardData8 = this.f;
            if (nearbyC2CardData8 != null && (nearbyC2DynamicCard2 = nearbyC2CardData8.getNearbyC2DynamicCard()) != null) {
                numValueOf3 = Integer.valueOf(nearbyC2DynamicCard2.getPredictHeight());
            }
            nearbyRespAllEventFrameLayout6.setPredictHeight(numValueOf3);
        }
        NearbyRespAllEventFrameLayout nearbyRespAllEventFrameLayout7 = this.q;
        Intrinsics.checkNotNull(nearbyRespAllEventFrameLayout7);
        NearbyC2CardData nearbyC2CardData9 = this.f;
        if (nearbyC2CardData9 != null && (nearbyC2DynamicCard = nearbyC2CardData9.getNearbyC2DynamicCard()) != null) {
            cardIndex2 = nearbyC2DynamicCard.getCardIndex();
        }
        nearbyRespAllEventFrameLayout7.setCardIndex(cardIndex2);
        NearbyRespAllEventFrameLayout nearbyRespAllEventFrameLayout8 = this.q;
        Intrinsics.checkNotNull(nearbyRespAllEventFrameLayout8);
        nearbyRespAllEventFrameLayout8.LJIILLIIL();
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01a5  */
    @Override // X.AbstractC992160boh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(X.C988120biB r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1096
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2LynxPresenter.LJII(X.0biB):void");
    }

    @Override // X.AbstractC992160boh, X.InterfaceC988090bi8
    public final void onCardDisplayRange(CardContextState contextState, Range<Float> range) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(range, "range");
        super.onCardDisplayRange(contextState, range);
        NearbyC2BulletCard nearbyC2BulletCard = this.r;
        if (nearbyC2BulletCard != null) {
            C992020boT c992020boT = new C992020boT("onCardStateChangedEvent");
            c992020boT.LIZIZ = range;
            nearbyC2BulletCard.LJFF("onCardStateChangedEvent", c992020boT);
        }
    }

    @Override // X.AbstractC992160boh
    public final void LJIILL(Fragment fragment, LifecycleOwner lifecycleOwner) {
        MutableLiveData<String> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        super.LJIILL(fragment, lifecycleOwner);
        NearbyC2BridgeViewModel nearbyC2BridgeViewModelLIZ = C982680bZP.LIZ(fragment, this.c.getPageType());
        this.v = nearbyC2BridgeViewModelLIZ;
        AObjectS161S0100000_23 aObjectS161S0100000_23 = new AObjectS161S0100000_23(this, 22);
        if (nearbyC2BridgeViewModelLIZ != null && (mutableLiveData2 = nearbyC2BridgeViewModelLIZ.n) != null) {
            mutableLiveData2.observe(fragment, aObjectS161S0100000_23);
        }
        this.C = aObjectS161S0100000_23;
        AObjectS161S0100000_23 aObjectS161S0100000_232 = new AObjectS161S0100000_23(this, 23);
        NearbyC2BridgeViewModel nearbyC2BridgeViewModel = this.v;
        if (nearbyC2BridgeViewModel != null && (mutableLiveData = nearbyC2BridgeViewModel.o) != null) {
            mutableLiveData.observe(fragment, aObjectS161S0100000_232);
        }
        this.D = aObjectS161S0100000_232;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData r6, boolean r7) {
        /*
            r5 = this;
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.ui.NearbyC2BulletCard r0 = r5.r
            if (r0 != 0) goto L62
            r4 = 0
            if (r6 == 0) goto L63
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard r0 = r6.getNearbyC2DynamicCard()
            if (r0 == 0) goto L63
            java.lang.String r3 = r0.getSchema()
            if (r3 == 0) goto L63
            android.content.Context r2 = r5.d
            if (r2 == 0) goto L63
            com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager r1 = com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager.LIZ
            X.0bec r0 = r5.n
            X.0bKt r0 = r0.LIZ
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r0.getPageType()
            X.0bLC r2 = r1.LJIIL(r2, r0, r3)
            if (r2 == 0) goto L63
            boolean r0 = r2 instanceof com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.ui.NearbyC2BulletCard
            if (r0 != 0) goto L2c
            r2 = r4
        L2c:
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.ui.NearbyC2BulletCard r2 = (com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.ui.NearbyC2BulletCard) r2
            if (r2 == 0) goto L63
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "加载卡片时获得预加载卡片:"
            r1.append(r0)
            if (r6 == 0) goto L45
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard r0 = r6.getNearbyC2DynamicCard()
            if (r0 == 0) goto L45
            java.lang.String r4 = r0.getSchema()
        L45:
            r1.append(r4)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
        L4b:
            r5.r = r2
            if (r7 == 0) goto L58
            X.0bls r1 = new X.0bls
            X.0bec r0 = r5.n
            r1.<init>(r0, r6)
            r2.g = r1
        L58:
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.ui.NearbyC2BulletCard r1 = r5.r
            if (r1 == 0) goto L62
            X.0bec r0 = r5.n
            androidx.lifecycle.LifecycleOwner r0 = r0.LJI
            r1.k = r0
        L62:
            return
        L63:
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.ui.NearbyC2BulletCard r2 = new com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.ui.NearbyC2BulletCard
            X.0bec r0 = r5.n
            X.0bKt r0 = r0.LIZ
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r0.getPageType()
            r2.<init>(r0)
            goto L4b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2LynxPresenter.LJJI(com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData, boolean):void");
    }

    @Override // X.AbstractC992160boh, X.InterfaceC988090bi8
    public final void onCardInvisiblePercent(CardContextState contextState, float f) {
        Integer numValueOf;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardInvisiblePercent(contextState, f);
        if (this.w && f <= 0.0f) {
            this.w = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("visible aweme(");
            NearbyC2CardData nearbyC2CardData = this.f;
            String aid = null;
            if ((nearbyC2CardData instanceof NearbyC2CardData) && nearbyC2CardData != null) {
                numValueOf = Integer.valueOf(NearbyC2CardData.getPositionInModule$default(nearbyC2CardData, null, 1, null));
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(") in lynx ");
            NearbyC2CardData nearbyC2CardData2 = this.f;
            if (nearbyC2CardData2 != null && (aweme = nearbyC2CardData2.getAweme()) != null) {
                aid = aweme.getAid();
            }
            sb.append(aid);
            sb.append(" is hiden");
            StringBuilderCache.release(sb);
            NearbyC2BulletCard nearbyC2BulletCard = this.r;
            if (nearbyC2BulletCard != null) {
                nearbyC2BulletCard.LJFF("onCardHideEvent", new C992020boT("onCardHideEvent"));
            }
        }
    }

    @Override // X.AbstractC992160boh, X.InterfaceC988090bi8
    public final void LIZJ(long j, NearbyC2CardState contextState) {
        Aweme aweme;
        String cardId;
        int positionInModule$default;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        String str2;
        Aweme aweme2;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        Aweme aweme3;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        NearbyC2CardData nearbyC2CardData = this.f;
        boolean z4 = true;
        if (nearbyC2CardData != null && (aweme = nearbyC2CardData.getAweme()) != null && !aweme.isNearbyPartialTimeMob) {
            NearbyC2CardData nearbyC2CardData2 = this.f;
            if (nearbyC2CardData2 != null && (aweme3 = nearbyC2CardData2.getAweme()) != null) {
                aweme3.isNearbyPartialTimeMob = true;
            }
            NearbyC2BulletCard nearbyC2BulletCard = this.r;
            if (nearbyC2BulletCard != null) {
                C992020boT c992020boT = new C992020boT("onCardPartialShowDurationEvent");
                NearbyC2CardData nearbyC2CardData3 = this.f;
                if (nearbyC2CardData3 == null || (nearbyC2DynamicCard = nearbyC2CardData3.getNearbyC2DynamicCard()) == null || (cardId = nearbyC2DynamicCard.getCardId()) == null) {
                    cardId = "";
                }
                c992020boT.LIZJ = cardId;
                NearbyC2CardData nearbyC2CardData4 = this.f;
                String str3 = null;
                if (nearbyC2CardData4 != null) {
                    positionInModule$default = NearbyC2CardData.getPositionInModule$default(nearbyC2CardData4, null, 1, null);
                } else {
                    positionInModule$default = 0;
                }
                c992020boT.LJ = positionInModule$default;
                NearbyC2CardData nearbyC2CardData5 = this.f;
                if (nearbyC2CardData5 != null && nearbyC2CardData5.isCache()) {
                    z = true;
                } else {
                    z = false;
                }
                c992020boT.LJIIL = z;
                NearbyC2CardData nearbyC2CardData6 = this.f;
                if (nearbyC2CardData6 != null && nearbyC2CardData6.isPreload()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c992020boT.LJIILIIL = z2;
                String strValueOf = String.valueOf(j);
                Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                c992020boT.LJIIJJI = strValueOf;
                c992020boT.LJIIJ = MobUtil.LIZJ(contextState);
                NearbyC2CardData nearbyC2CardData7 = this.f;
                if (nearbyC2CardData7 != null && nearbyC2CardData7.isCache()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                c992020boT.LJIIL = z3;
                C980760bWJ c980760bWJ = this.j;
                if (c980760bWJ != null) {
                    str = c980760bWJ.b;
                } else {
                    str = null;
                }
                c992020boT.LJIIIIZZ = str;
                if (c980760bWJ != null) {
                    str2 = c980760bWJ.c;
                } else {
                    str2 = null;
                }
                c992020boT.LJII = str2;
                if (c980760bWJ != null) {
                    str3 = c980760bWJ.a;
                }
                c992020boT.LJIIIZ = str3;
                NearbyC2CardData nearbyC2CardData8 = this.f;
                if (nearbyC2CardData8 == null || (aweme2 = nearbyC2CardData8.getAweme()) == null || !aweme2.nearbyIsRight) {
                    z4 = false;
                }
                c992020boT.LJI = z4;
                nearbyC2BulletCard.LJFF("onCardPartialShowDurationEvent", c992020boT);
            }
        }
    }

    @Override // X.AbstractC992160boh, X.InterfaceC988090bi8
    public final void onCardVisiblePercent(CardContextState contextState, float f) {
        NearbyC2CardData nearbyC2CardData;
        Aweme aweme;
        Integer numValueOf;
        String aid;
        Aweme aweme2;
        int positionInModule$default;
        boolean z;
        boolean z2;
        Aweme aweme3;
        Aweme aweme4;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardVisiblePercent(contextState, f);
        if (!this.w && f > 0.0f) {
            if (this.o.k2() == 0) {
                NearbyC2CardData nearbyC2CardData2 = this.f;
                if (nearbyC2CardData2 != null && (aweme4 = nearbyC2CardData2.getAweme()) != null) {
                    aweme4.nearbyIsRight = false;
                }
            } else if (this.o.k2() == 1 && (nearbyC2CardData = this.f) != null && (aweme = nearbyC2CardData.getAweme()) != null) {
                aweme.nearbyIsRight = true;
            }
            this.w = true;
            this.z++;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("visible aweme(");
            NearbyC2CardData nearbyC2CardData3 = this.f;
            if ((nearbyC2CardData3 instanceof NearbyC2CardData) && nearbyC2CardData3 != null) {
                numValueOf = Integer.valueOf(NearbyC2CardData.getPositionInModule$default(nearbyC2CardData3, null, 1, null));
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(") in lynx ");
            NearbyC2CardData nearbyC2CardData4 = this.f;
            if (nearbyC2CardData4 != null && (aweme3 = nearbyC2CardData4.getAweme()) != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            sb.append(" is shown");
            StringBuilderCache.release(sb);
            NearbyC2BulletCard nearbyC2BulletCard = this.r;
            if (nearbyC2BulletCard != null) {
                NearbyC2CardData nearbyC2CardData5 = this.f;
                if (nearbyC2CardData5 != null) {
                    aweme2 = nearbyC2CardData5.getAweme();
                } else {
                    aweme2 = null;
                }
                C980760bWJ c980760bWJ = this.j;
                NearbyC2CardData nearbyC2CardData6 = this.f;
                if (nearbyC2CardData6 != null) {
                    positionInModule$default = NearbyC2CardData.getPositionInModule$default(nearbyC2CardData6, null, 1, null);
                } else {
                    positionInModule$default = 0;
                }
                int i = this.z;
                NearbyC2CardData nearbyC2CardData7 = this.f;
                if (nearbyC2CardData7 != null && nearbyC2CardData7.isCache()) {
                    z = true;
                } else {
                    z = false;
                }
                NearbyC2CardData nearbyC2CardData8 = this.f;
                if (nearbyC2CardData8 != null && nearbyC2CardData8.isPreload()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                nearbyC2BulletCard.LIZJ(aweme2, c980760bWJ, positionInModule$default, i, z, z2);
            }
            InterfaceC985880beZ interfaceC985880beZ = this.n.LIZIZ;
            if (interfaceC985880beZ != null) {
                interfaceC985880beZ.LIZ(this.f);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIZI(com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData r10, boolean r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2LynxPresenter.LJJIIZI(com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData, boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0boP] */
    public NearbyC2LynxPresenter(C985910bec vhContext, InterfaceC997190bwo nearbyC2Context, AbstractC988070bi6 viewHolder) {
        super(nearbyC2Context);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.n = vhContext;
        this.o = viewHolder;
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(317));
        this.E = new InterfaceC992870bpq() { // from class: X.0boP
            @Override // X.InterfaceC992870bpq
            public final String getName() {
                return "onCardPlayEvent";
            }

            @Override // X.InterfaceC992870bpq
            public void onEvent(InterfaceC978770bT6 event) {
                String string;
                NearbyC2DynamicCard nearbyC2DynamicCard;
                Intrinsics.checkNotNullParameter(event, "event");
                try {
                    Object params = event.getParams();
                    String cardId = null;
                    if (params != null) {
                        string = params.toString();
                    } else {
                        string = null;
                    }
                    Object objFromJson = GsonUtil.fromJson(string, (Class<Object>) C992090boa.class);
                    Intrinsics.checkNotNull(objFromJson);
                    C992090boa c992090boa = (C992090boa) objFromJson;
                    String strLIZ = c992090boa.LIZ();
                    if (strLIZ == null) {
                        return;
                    }
                    NearbyC2CardData nearbyC2CardData = this.LIZ.f;
                    if (nearbyC2CardData != null && (nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard()) != null) {
                        cardId = nearbyC2DynamicCard.getCardId();
                    }
                    if (!Intrinsics.areEqual(strLIZ, cardId)) {
                        return;
                    }
                    int iLIZIZ = c992090boa.LIZIZ();
                    if (iLIZIZ != 1) {
                        if (iLIZIZ == 2) {
                            NearbyC2LynxPresenter nearbyC2LynxPresenter = this.LIZ;
                            nearbyC2LynxPresenter.LJJIII("notifyPlayError...");
                            if (nearbyC2LynxPresenter.A) {
                                nearbyC2LynxPresenter.A = false;
                                INearbyC2PlayStateListener iNearbyC2PlayStateListener = nearbyC2LynxPresenter.n.LIZLLL;
                                if (iNearbyC2PlayStateListener != null) {
                                    iNearbyC2PlayStateListener.LIZIZ(nearbyC2LynxPresenter, INearbyC2PlayStateListener.FailedReason.PLAYER_ERROR);
                                }
                                nearbyC2LynxPresenter.LJJIII("notifyPlayError...done");
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    NearbyC2LynxPresenter nearbyC2LynxPresenter2 = this.LIZ;
                    nearbyC2LynxPresenter2.LJJIII("notifyPlayEnd...");
                    if (!nearbyC2LynxPresenter2.A) {
                        return;
                    }
                    nearbyC2LynxPresenter2.A = false;
                    INearbyC2PlayStateListener iNearbyC2PlayStateListener2 = nearbyC2LynxPresenter2.n.LIZLLL;
                    if (iNearbyC2PlayStateListener2 != null) {
                        iNearbyC2PlayStateListener2.LIZLLL(nearbyC2LynxPresenter2);
                    }
                    nearbyC2LynxPresenter2.LJJIII("notifyPlayEnd...done");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.f.pre.NearbyC2LynxPresenter$mPlayEventReceiver$1", "oe", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
    }

    public final boolean LJJII(final NearbyC2CardData nearbyC2CardData, final boolean z, final boolean z2) {
        if (this.d == null) {
            return false;
        }
        C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
        final NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.n.LIZ.getPageType());
        new Runnable() { // from class: X.0bNL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object objCreateFailure;
                boolean z3;
                NearbyC2DynamicCard nearbyC2DynamicCard;
                NearbyC2LynxPresenter nearbyC2LynxPresenter = this.a;
                NearbyC2CardData nearbyC2CardData2 = nearbyC2CardData;
                NearbyC2FmpManager nearbyC2FmpManager = nearbyC2FmpManagerLIZIZ;
                boolean z4 = z2;
                boolean z5 = z;
                try {
                    C980170bVM c980170bVMLJJIIJZLJL = nearbyC2LynxPresenter.LJJIIJZLJL(nearbyC2CardData2);
                    c980170bVMLJJIIJZLJL.LJI = z5;
                    C980180bVN c980180bVN = new C980180bVN(c980170bVMLJJIIJZLJL);
                    NearbyC2BulletCard nearbyC2BulletCard = nearbyC2LynxPresenter.r;
                    objCreateFailure = null;
                    numValueOf = null;
                    Integer numValueOf = null;
                    if (nearbyC2BulletCard != null) {
                        if (nearbyC2CardData2 != null && (nearbyC2DynamicCard = nearbyC2CardData2.getNearbyC2DynamicCard()) != null) {
                            numValueOf = Integer.valueOf(nearbyC2DynamicCard.getCardIndex());
                        }
                        if (!z4) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        nearbyC2BulletCard.LIZIZ(c980180bVN, false, numValueOf, nearbyC2FmpManager, z3);
                        objCreateFailure = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.c2.f.pre.NearbyC2LynxPresenter$loadTemplate$runnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                NearbyC2LynxPresenter nearbyC2LynxPresenter2 = this.a;
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null && nearbyC2LynxPresenter2.F) {
                    nearbyC2LynxPresenter2.F = false;
                }
            }
        }.run();
        LJJIIZ(nearbyC2CardData);
        return true;
    }
}
