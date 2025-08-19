package com.minigame.merge.miniapp.ad;

import X.C1CD4;
import X.C1CD6;
import X.C1CDA;
import X.C1CDB;
import X.C1CDH;
import X.C1CDR;
import X.C1CDZ;
import X.C2230811CCu;
import X.InterfaceC1805310wyE;
import X.InterfaceC2230871CDa;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdErrorIntercept;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.IAdInterceptor;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.minigame.merge.miniapp.ad.service.BdpAdDependService;
import com.ss.android.excitingvideo.BannerAdView;
import com.ss.android.excitingvideo.interstitial.IInterstitialAd;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class GameAdManagerService extends ContextService<BdpAppContext> implements InterfaceC1805310wyE {
    public C1CDZ a;
    public boolean b;

    public boolean isSwipeEnableBefore() {
        return this.b;
    }

    public boolean isShowingVideoAd() {
        C1CDZ c1cdz = this.a;
        if (c1cdz != null && ((C1CD6) c1cdz).b.isShowingVideoAd()) {
            return true;
        }
        return false;
    }

    public boolean onBackPressed() {
        C1CDZ c1cdz = this.a;
        if (c1cdz != null && ((C1CD6) c1cdz).b.onBackPressed()) {
            return true;
        }
        return false;
    }

    public void onCreateActivity() {
        C1CDZ c1cdz = this.a;
        if (c1cdz != null) {
            C1CDH c1cdh = ((C1CD6) c1cdz).a;
            if (c1cdh.LIZ != null) {
                C1CDB c1cdb = c1cdh.LIZ;
                c1cdb.d.clear();
                c1cdb.e.clear();
            }
        }
    }

    public void onResumeActivity() {
        C1CDZ c1cdz = this.a;
        if (c1cdz != null) {
            C1CD6 c1cd6 = (C1CD6) c1cdz;
            C1CDH c1cdh = c1cd6.a;
            if (c1cdh.LIZ != null) {
                Iterator<C1CDA> it = c1cdh.LIZ.d.values().iterator();
                while (it.hasNext()) {
                    it.next().LJFF();
                }
            }
            C1CD4 c1cd4 = c1cd6.c;
            if (c1cd4.LIZ != null) {
                c1cd4.LIZ.c.getClass();
            }
        }
    }

    public void setRootViewRenderComplete() {
        C1CDZ c1cdz = this.a;
        if (c1cdz != null) {
            C1CDH c1cdh = ((C1CD6) c1cdz).a;
            if (c1cdh.LIZ != null) {
                C1CDB c1cdb = c1cdh.LIZ;
                c1cdb.c = true;
                synchronized (c1cdb.e) {
                    Iterator<InterfaceC2230871CDa> it = c1cdb.e.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ();
                    }
                    c1cdb.e.clear();
                }
            }
        }
    }

    public void onDestroyActivity() {
        C1CDZ c1cdz = this.a;
        if (c1cdz != null) {
            C1CD6 c1cd6 = (C1CD6) c1cdz;
            C1CDH c1cdh = c1cd6.a;
            if (c1cdh.LIZ != null) {
                C1CDB c1cdb = c1cdh.LIZ;
                Iterator<C1CDA> it = c1cdb.d.values().iterator();
                while (it.hasNext()) {
                    it.next().LIZLLL(false);
                }
                c1cdb.d.clear();
                c1cdb.e.clear();
            }
            C1CD4 c1cd4 = c1cd6.c;
            if (c1cd4.LIZ != null) {
                C2230811CCu c2230811CCu = c1cd4.LIZ.c;
                IInterstitialAd iInterstitialAd = c2230811CCu.d;
                if (iInterstitialAd != null) {
                    iInterstitialAd.hide();
                    iInterstitialAd.release();
                }
                Set<String> setKeySet = c2230811CCu.c.keySet();
                if (!setKeySet.isEmpty()) {
                    Iterator<String> it2 = setKeySet.iterator();
                    while (it2.hasNext()) {
                        C2230811CCu.LJIIIIZZ(c2230811CCu.c.remove(it2.next()));
                    }
                }
            }
            ((ConcurrentHashMap) c1cd6.e.LIZ.LIZ).clear();
        }
    }

    public void onPauseActivity() {
        C1CDZ c1cdz = this.a;
        if (c1cdz != null) {
            C1CD6 c1cd6 = (C1CD6) c1cdz;
            C1CDH c1cdh = c1cd6.a;
            if (c1cdh.LIZ != null) {
                for (C1CDA c1cda : c1cdh.LIZ.d.values()) {
                    TransmitHandler transmitHandler = c1cda.LIZLLL;
                    if (transmitHandler != null) {
                        QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
                    }
                    BannerAdView bannerAdView = c1cda.LIZJ;
                    if (bannerAdView instanceof BannerAdView) {
                        bannerAdView.onPause();
                    }
                }
            }
            C1CD4 c1cd4 = c1cd6.c;
            if (c1cd4.LIZ != null) {
                c1cd4.LIZ.c.getClass();
            }
        }
    }

    public GameAdManagerService(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    public void setSwipeEnableBefore(boolean z) {
        this.b = z;
    }

    public void bindManager(C1CDR c1cdr) {
        this.a = ((BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class)).createGameAdManager(c1cdr);
    }

    public void registerInterceptor(IAdInterceptor iAdInterceptor) {
        C1CDZ c1cdz = this.a;
        if (c1cdz == null) {
            return;
        }
        ((ArrayList) ((C1CD6) c1cdz).e.LIZIZ).add(iAdInterceptor);
    }

    @Override // X.InterfaceC1805310wyE
    public void createBannerView(GameAdModel gameAdModel, AdCallback adCallback) throws JSONException {
        C1CDZ c1cdz = this.a;
        if (c1cdz == null) {
            adCallback.onNotSupported();
        } else {
            ((C1CD6) c1cdz).createBannerView(gameAdModel, adCallback);
        }
    }

    @Override // X.InterfaceC1805310wyE
    public void createVideoAd(GameAdModel gameAdModel, AdCallback adCallback) {
        C1CDZ c1cdz = this.a;
        if (c1cdz == null) {
            adCallback.onNotSupported();
        } else {
            ((C1CD6) c1cdz).createVideoAd(gameAdModel, adCallback);
        }
    }

    @Override // X.InterfaceC1805310wyE
    public void operateBannerView(GameAdModel gameAdModel, AdCallback adCallback) throws JSONException {
        C1CDZ c1cdz = this.a;
        if (c1cdz == null) {
            adCallback.onNotSupported();
        } else {
            ((C1CD6) c1cdz).operateBannerView(gameAdModel, adCallback);
        }
    }

    @Override // X.InterfaceC1805310wyE
    public void operateInterstitialAd(GameAdModel gameAdModel, AdCallback adCallback) throws JSONException {
        C1CDZ c1cdz = this.a;
        if (c1cdz == null) {
            adCallback.onNotSupported();
        } else {
            ((C1CD6) c1cdz).operateInterstitialAd(gameAdModel, adCallback);
        }
    }

    @Override // X.InterfaceC1805310wyE
    public void updateBannerView(GameAdModel gameAdModel, AdCallback adCallback) throws JSONException {
        C1CDZ c1cdz = this.a;
        if (c1cdz == null) {
            adCallback.onNotSupported();
        } else {
            ((C1CD6) c1cdz).updateBannerView(gameAdModel, adCallback);
        }
    }

    public void operateVideoAd(GameAdModel gameAdModel, AdCallback adCallback) {
        C1CDZ c1cdz = this.a;
        if (c1cdz == null) {
            adCallback.onNotSupported();
        } else {
            ((C1CD6) c1cdz).b.LIZ(gameAdModel, adCallback);
        }
    }

    @Override // X.InterfaceC1805310wyE
    public void operateVideoAd(GameAdModel gameAdModel, AdCallback adCallback, AdErrorIntercept adErrorIntercept) {
        C1CDZ c1cdz = this.a;
        if (c1cdz == null) {
            adCallback.onNotSupported();
        } else {
            ((C1CD6) c1cdz).operateVideoAd(gameAdModel, adCallback, adErrorIntercept);
        }
    }

    public void operateVideoAdIntercept(GameAdModel gameAdModel, AdCallback adCallback, AdErrorIntercept adErrorIntercept) {
        C1CDZ c1cdz = this.a;
        if (c1cdz == null) {
            adCallback.onNotSupported();
        } else {
            ((C1CD6) c1cdz).operateVideoAd(gameAdModel, adCallback, adErrorIntercept);
        }
    }

    @Override // X.InterfaceC1805310wyE
    public void showECommerceAd(String str, int i, JSONObject jSONObject, AdCallback adCallback) {
        C1CDZ c1cdz = this.a;
        if (c1cdz == null) {
            adCallback.onNotSupported();
        } else {
            ((C1CD6) c1cdz).showECommerceAd(str, i, jSONObject, adCallback);
        }
    }
}
