package com.ss.android.ugc.aweme.commercialize.utils.adrouter;

import X.C0YGE;
import X.C1554270qRK;
import X.C1554520qRj;
import X.C1558850qYi;
import X.C1564600qhz;
import X.C1564860qiP;
import X.C1565010qie;
import X.C1565020qif;
import X.C1570200qr1;
import X.C1572920qvP;
import X.C1572940qvR;
import X.C21426618mT;
import X.RunnableC1565060qij;
import android.content.Context;
import android.util.Log;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStarAtlas;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AdRouterTask implements C0YGE {
    public static final /* synthetic */ int LJ = 0;
    public Context LIZ;
    public final List<AbsAdRouterHandler> LIZIZ;
    public C1554520qRj LIZJ;
    public AbsAdRouterHandler LIZLLL;

    /* JADX WARN: Type inference failed for: r0v26, types: [X.0qic] */
    @Override // X.C0YGE
    public final boolean execute() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("execute(");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.LIZIZ, ">", null, null, 0, null, AFLambdaS389S0000000_31.get$arr$(99), 30, null));
        sb.append(')');
        AdALogHelper.LJIIIIZZ("AdRouterTask", StringBuilderCache.release(sb));
        C1565020qif c1565020qif = C1565020qif.LIZ;
        final C1554520qRj params = this.LIZJ;
        Intrinsics.checkNotNullParameter(params, "params");
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0qik
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<InterfaceC1565080qil> list = C1565020qif.LIZIZ;
                C1554520qRj c1554520qRj = params;
                Iterator<InterfaceC1565080qil> it = list.iterator();
                while (it.hasNext()) {
                    it.next().LIZJ(c1554520qRj);
                }
            }
        });
        synchronized (c1565020qif) {
            if (C1565020qif.LIZJ == null) {
                C1565020qif.LIZJ = new C1565010qie();
            }
        }
        C1565010qie c1565010qie = C1565020qif.LIZJ;
        if (c1565010qie != null) {
            c1565010qie.LIZ = params;
        }
        if (c1565010qie != null) {
            c1565010qie.LJFF = true;
            c1565010qie.LIZJ = System.currentTimeMillis();
            ThreadUtils.LIZ(c1565010qie.LIZIZ);
        }
        this.LIZLLL = null;
        C21426618mT.LIZ("ROUTER", "router_start");
        LIZ(0L, "router_start");
        long jCurrentTimeMillis = System.currentTimeMillis();
        final C1554520qRj params2 = this.LIZJ;
        Intrinsics.checkNotNullParameter(params2, "params");
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0qii
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<InterfaceC1565080qil> list = C1565020qif.LIZIZ;
                C1554520qRj c1554520qRj = params2;
                Iterator<InterfaceC1565080qil> it = list.iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ(c1554520qRj);
                }
            }
        });
        for (AbsAdRouterHandler absAdRouterHandler : this.LIZIZ) {
            Context context = this.LIZ;
            absAdRouterHandler.getClass();
            Intrinsics.checkNotNullParameter(context, "<set-?>");
            absAdRouterHandler.LIZ = context;
            C1554520qRj c1554520qRj = this.LIZJ;
            Intrinsics.checkNotNullParameter(c1554520qRj, "<set-?>");
            absAdRouterHandler.LIZIZ = c1554520qRj;
            if (absAdRouterHandler.LJII()) {
                absAdRouterHandler.LIZJ = new ALambdaS915S0100000_31(this, 162);
            }
            if (absAdRouterHandler.canHandle()) {
                if (absAdRouterHandler instanceof C1564860qiP) {
                    C1554520qRj c1554520qRj2 = this.LIZJ;
                    if (c1554520qRj2.LJIIJ == null) {
                        c1554520qRj2.LJIIJ = new C1564600qhz(new Runnable() { // from class: X.0qic
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.LIZ(0L, "router_timeout");
                            }
                        });
                    }
                }
                boolean zLIZ = absAdRouterHandler.LIZ();
                absAdRouterHandler.LJIIJ(zLIZ, this.LIZJ);
                if (zLIZ) {
                    this.LIZLLL = absAdRouterHandler;
                    LIZ(jCurrentTimeMillis, absAdRouterHandler.LJI());
                    C1565020qif.LIZ(this.LIZJ, absAdRouterHandler.LJI());
                    return true;
                }
            }
        }
        C1554520qRj params3 = this.LIZJ;
        Intrinsics.checkNotNullParameter(params3, "params");
        ThreadUtils.LIZIZ(new RunnableC1565060qij(params3));
        LIZ(jCurrentTimeMillis, "router_noop");
        return false;
    }

    public AdRouterTask(int i) {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        ArrayList arrayList = new ArrayList();
        C1554520qRj c1554520qRj = new C1554270qRK().LIZ;
        this.LIZ = applicationContext;
        this.LIZIZ = arrayList;
        this.LIZJ = c1554520qRj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init\n");
        sb.append(Log.getStackTraceString(new AdRouterException()));
        AdALogHelper.LJIIIIZZ("AdRouterTask", StringBuilderCache.release(sb));
    }

    public final void LIZ(long j, String str) {
        int iLJIIL;
        String strOptString;
        String strOptString2;
        String strOptString3;
        int i;
        int i2;
        Long adId;
        String webUrl;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        int i3;
        String pageFrom;
        String strOptString4;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeStarAtlas starAtlasInfo;
        AwemeRawAd awemeRawAdLIZIZ2;
        JSONObject logExtraJSONObject;
        AwemeRawAd awemeRawAdLIZIZ3;
        AwemeStarAtlas starAtlasInfo2;
        AwemeRawAd awemeRawAdLIZIZ4;
        AwemeRawAd awemeRawAdLIZIZ5;
        AwemeRawAd awemeRawAdLIZIZ6;
        AwemeRawAd awemeRawAdLIZIZ7;
        AwemeRawAd awemeRawAdLIZIZ8;
        AwemeRawAd awemeRawAdLIZIZ9;
        AwemeRawAd awemeRawAdLIZIZ10;
        JSONObject logExtraJSONObject2;
        AwemeRawAd awemeRawAdLIZIZ11;
        JSONObject logExtraJSONObject3;
        AwemeRawAd awemeRawAdLIZIZ12;
        JSONObject logExtraJSONObject4;
        AwemeRawAd awemeRawAdLIZIZ13;
        long jCurrentTimeMillis = 0;
        if (j > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - j;
        }
        C1554520qRj c1554520qRj = this.LIZJ;
        String str2 = c1554520qRj.LJ.LIZ;
        String strValueOf = String.valueOf(c1554520qRj.LIZ.LIZIZ);
        C1558850qYi c1558850qYi = this.LIZJ.LIZ;
        Integer numValueOf4 = null;
        C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP(str2, "ad_router", strValueOf, c1558850qYi.LIZJ, String.valueOf(c1558850qYi.LIZLLL), null, this.LIZJ.LJ.LIZIZ, 32));
        c1570200qr1LIZ.LJI = str;
        Aweme aweme2 = this.LIZJ.LIZ.LIZ;
        if (aweme2 != null && (awemeRawAdLIZIZ13 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
            iLJIIL = awemeRawAdLIZIZ13.getRit();
        } else {
            iLJIIL = CommonAdDataBaseUtils.LJIIL(this.LIZJ.LIZ.LIZJ);
        }
        c1570200qr1LIZ.LIZLLL = Integer.valueOf(iLJIIL);
        Aweme aweme3 = this.LIZJ.LIZ.LIZ;
        String strLJI = null;
        if (aweme3 != null && (awemeRawAdLIZIZ12 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null && (logExtraJSONObject4 = awemeRawAdLIZIZ12.getLogExtraJSONObject()) != null) {
            strOptString = logExtraJSONObject4.optString("render_type");
        } else {
            strOptString = null;
        }
        c1570200qr1LIZ.LJIILIIL.LIZJ(strOptString, "render_type");
        c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(this.LIZJ.LIZ.LJI), "click_from");
        c1570200qr1LIZ.LJIILIIL.LIZJ(this.LIZJ.LIZ.LJIIIZ, "enter_method");
        c1570200qr1LIZ.LJIILIIL.LIZJ(Boolean.valueOf(AdRouterHandlerDepend.INSTANCE.LIZ(this.LIZJ.LIZ.LIZ)), "should_show_ad_browser");
        Aweme aweme4 = this.LIZJ.LIZ.LIZ;
        if (aweme4 != null && (awemeRawAdLIZIZ11 = AwemeRawAdExtensions.LIZIZ(aweme4)) != null && (logExtraJSONObject3 = awemeRawAdLIZIZ11.getLogExtraJSONObject()) != null) {
            strOptString2 = logExtraJSONObject3.optString("landing_type");
        } else {
            strOptString2 = null;
        }
        c1570200qr1LIZ.LJIILIIL.LIZJ(strOptString2, "router_landing_type");
        Aweme aweme5 = this.LIZJ.LIZ.LIZ;
        if (aweme5 != null && (awemeRawAdLIZIZ10 = AwemeRawAdExtensions.LIZIZ(aweme5)) != null && (logExtraJSONObject2 = awemeRawAdLIZIZ10.getLogExtraJSONObject()) != null) {
            strOptString3 = logExtraJSONObject2.optString("external_action");
        } else {
            strOptString3 = null;
        }
        c1570200qr1LIZ.LJIILIIL.LIZJ(strOptString3, "router_external_action");
        Aweme aweme6 = this.LIZJ.LIZ.LIZ;
        if (aweme6 != null && (awemeRawAdLIZIZ9 = AwemeRawAdExtensions.LIZIZ(aweme6)) != null && awemeRawAdLIZIZ9.isHardAd()) {
            i = 1;
        } else {
            i = 0;
        }
        c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(i), "is_hard_ad");
        Aweme aweme7 = this.LIZJ.LIZ.LIZ;
        if (aweme7 != null && AwemeRawAdExtensions.LJIIJ(aweme7)) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(i2), "is_image");
        if (Intrinsics.areEqual(str, "router_noop") || Intrinsics.areEqual(str, "router_timeout")) {
            Aweme aweme8 = this.LIZJ.LIZ.LIZ;
            if (aweme8 != null && (awemeRawAdLIZIZ8 = AwemeRawAdExtensions.LIZIZ(aweme8)) != null) {
                adId = awemeRawAdLIZIZ8.getAdId();
            } else {
                adId = null;
            }
            c1570200qr1LIZ.LIZ(adId, "ad_id");
            Aweme aweme9 = this.LIZJ.LIZ.LIZ;
            if (aweme9 != null && (awemeRawAdLIZIZ7 = AwemeRawAdExtensions.LIZIZ(aweme9)) != null) {
                webUrl = awemeRawAdLIZIZ7.getWebUrl();
            } else {
                webUrl = null;
            }
            c1570200qr1LIZ.LIZ(webUrl, "web_url");
            Aweme aweme10 = this.LIZJ.LIZ.LIZ;
            if (aweme10 != null && (awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(aweme10)) != null) {
                numValueOf = Integer.valueOf(awemeRawAdLIZIZ6.pricingType);
            } else {
                numValueOf = null;
            }
            c1570200qr1LIZ.LIZ(numValueOf, "pricing_type");
            Aweme aweme11 = this.LIZJ.LIZ.LIZ;
            if (aweme11 != null && (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme11)) != null) {
                numValueOf2 = Integer.valueOf(awemeRawAdLIZIZ5.getSystemOrigin());
            } else {
                numValueOf2 = null;
            }
            c1570200qr1LIZ.LIZ(numValueOf2, "system_origin");
            Aweme aweme12 = this.LIZJ.LIZ.LIZ;
            if (aweme12 != null && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme12)) != null) {
                numValueOf3 = Integer.valueOf(awemeRawAdLIZIZ4.getOriginalSystemOrigin());
            } else {
                numValueOf3 = null;
            }
            c1570200qr1LIZ.LIZ(numValueOf3, "original_system_origin");
            Aweme aweme13 = this.LIZJ.LIZ.LIZ;
            if (aweme13 != null && (starAtlasInfo2 = aweme13.getStarAtlasInfo()) != null && starAtlasInfo2.getStarAtlasLink() != null) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            c1570200qr1LIZ.LIZ(Integer.valueOf(i3), "star_atlas");
            Aweme aweme14 = this.LIZJ.LIZ.LIZ;
            if (aweme14 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme14)) != null) {
                pageFrom = awemeRawAdLIZIZ3.getPageFrom();
            } else {
                pageFrom = null;
            }
            c1570200qr1LIZ.LIZ(pageFrom, "page_from");
            Aweme aweme15 = this.LIZJ.LIZ.LIZ;
            if (aweme15 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme15)) != null && (logExtraJSONObject = awemeRawAdLIZIZ2.getLogExtraJSONObject()) != null) {
                strOptString4 = logExtraJSONObject.optString("pricing_type");
            } else {
                strOptString4 = null;
            }
            c1570200qr1LIZ.LIZ(strOptString4, "le_pricing_type");
            C1558850qYi c1558850qYi2 = this.LIZJ.LIZ;
            if (c1558850qYi2.LJI != 1 && ((aweme = c1558850qYi2.LIZ) == null || (starAtlasInfo = aweme.getStarAtlasInfo()) == null || starAtlasInfo.getStarAtlasLink() == null)) {
                Integer[] numArr = {15, 19, 24};
                Aweme aweme16 = this.LIZJ.LIZ.LIZ;
                if (aweme16 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme16)) != null) {
                    numValueOf4 = Integer.valueOf(awemeRawAdLIZIZ.getOriginalSystemOrigin());
                }
                if (!ArraysKt___ArraysKt.contains(numArr, numValueOf4)) {
                    EnsureManager.ensureNotReachHere(new AdRouterException());
                }
            }
        }
        if (Intrinsics.areEqual(str, "router_async_fallback")) {
            AbsAdRouterHandler absAdRouterHandler = this.LIZLLL;
            if (absAdRouterHandler != null) {
                strLJI = absAdRouterHandler.LJI();
            }
            c1570200qr1LIZ.LIZ(strLJI, "handler");
        }
        c1570200qr1LIZ.LJIILIIL.LIZLLL(Long.valueOf(jCurrentTimeMillis), "duration");
        c1570200qr1LIZ.LIZIZ();
        if (str != null) {
            C21426618mT.LIZ("ROUTER", str);
        }
    }
}
