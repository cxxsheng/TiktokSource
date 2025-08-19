package com.bytedance.ug.sdk.luckycat.impl.route;

import X.C1160410gC4;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogService;
import com.bytedance.ug.sdk.route.LuckyRouteInterceptor;
import com.bytedance.ug.sdk.route.LuckyRouteRequest;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes19.dex */
public class TigerBlockRequestInterceptor implements LuckyRouteInterceptor {
    public static final Handler mMainHandler;
    public boolean isTigerBlockRequest;
    public final Runnable resetBlockRun = new Runnable() { // from class: X.0g2p
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            C1160410gC4.LIZJ("TigerBlockRequestInterceptor", "set isTigerBlockRequest=false");
            this.a.isTigerBlockRequest = false;
        }
    };

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public boolean canIntercept(LuckyRouteRequest luckyRouteRequest) {
        return true;
    }

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public int getInterceptorType() {
        return 0;
    }

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public boolean isMustBeAwakened() {
        return true;
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TigerBlockRequestInterceptor_<clinit>_mMainHandler");
        mMainHandler = transmitHandler;
    }

    public boolean isTigerBlockRequest() {
        boolean z = this.isTigerBlockRequest;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isTigerBlockRequest()=");
        sb.append(z);
        C1160410gC4.LIZJ("TigerBlockRequestInterceptor", StringBuilderCache.release(sb));
        return z;
    }

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public boolean intercept(LuckyRouteRequest luckyRouteRequest) {
        int iMaxTigerBlockRequestTimeout;
        Integer numValueOf;
        ILuckyDogService iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class);
        if (iLuckyDogService != null && iLuckyDogService.isEnableTigerBlockRequest() && (iMaxTigerBlockRequestTimeout = iLuckyDogService.maxTigerBlockRequestTimeout()) >= 0) {
            String url = luckyRouteRequest.getUrl();
            if (!TextUtils.isEmpty(url)) {
                StringBuilder sb = new StringBuilder();
                try {
                    Uri uri = Uri.parse(url);
                    if (uri != null && uri.isHierarchical() && ProfileManager.VERSION.equals(uri.getQueryParameter("tiger_block_request"))) {
                        sb.append(" enable");
                        String queryParameter = uri.getQueryParameter("tiger_block_request_timeout");
                        if (!TextUtils.isEmpty(queryParameter)) {
                            try {
                                numValueOf = Integer.valueOf(Integer.parseInt(queryParameter));
                            } catch (NumberFormatException e) {
                                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.ut.LuckyCatUtils", "str2int", "java/lang/NumberFormatException", ProfileManager.VERSION);
                            }
                            sb.append(" timeout=");
                            sb.append(numValueOf);
                            if (numValueOf != null && numValueOf.intValue() > 0) {
                                Integer numValueOf2 = Integer.valueOf(Math.min(numValueOf.intValue(), iMaxTigerBlockRequestTimeout));
                                sb.append(" maxTimeout=");
                                sb.append(iMaxTigerBlockRequestTimeout);
                                Handler handler = mMainHandler;
                                QmiHandler.removeCallbacks2(handler, this.resetBlockRun);
                                handler.postDelayed(this.resetBlockRun, numValueOf2.intValue());
                                handler.post(new Runnable() { // from class: X.0g2q
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C1160410gC4.LIZJ("TigerBlockRequestInterceptor", "set isTigerBlockRequest=true");
                                        this.a.isTigerBlockRequest = true;
                                    }
                                });
                            }
                        } else {
                            numValueOf = null;
                            sb.append(" timeout=");
                            sb.append(numValueOf);
                            if (numValueOf != null) {
                                Integer numValueOf22 = Integer.valueOf(Math.min(numValueOf.intValue(), iMaxTigerBlockRequestTimeout));
                                sb.append(" maxTimeout=");
                                sb.append(iMaxTigerBlockRequestTimeout);
                                Handler handler2 = mMainHandler;
                                QmiHandler.removeCallbacks2(handler2, this.resetBlockRun);
                                handler2.postDelayed(this.resetBlockRun, numValueOf22.intValue());
                                handler2.post(new Runnable() { // from class: X.0g2q
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C1160410gC4.LIZJ("TigerBlockRequestInterceptor", "set isTigerBlockRequest=true");
                                        this.a.isTigerBlockRequest = true;
                                    }
                                });
                            }
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ug.sd.lu.im.rou.tig1", "int", "java/lang/Exception", ProfileManager.VERSION);
                    sb.append(" errorMsg=");
                    sb.append(e2.getMessage());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                sb.append(" url=");
                sb.append(url);
                C1160410gC4.LIZJ("TigerBlockRequestInterceptor", sb.toString());
                return false;
            }
            return false;
        }
        return false;
    }
}
