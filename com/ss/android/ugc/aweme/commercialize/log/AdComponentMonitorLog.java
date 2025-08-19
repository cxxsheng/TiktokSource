package com.ss.android.ugc.aweme.commercialize.log;

import X.C1570200qr1;
import X.C1572940qvR;
import X.C18TJ;
import X.C193I;
import X.C19779812Kj;
import X.C19818012Zb;
import X.C19818112Zc;
import X.C21415718ki;
import X.C21416018kl;
import X.C215293197g;
import X.InterfaceC1293450jee;
import X.InterfaceC1572150quA;
import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashDisableLogReport;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad_xplayer_api.AdXPlayerService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.egg.impl.service.CommerceEggServiceImpl;
import com.ss.android.ugc.aweme.commercialize.egg.service.ICommerceEggService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.feed.model.CommerceConfigData;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdComponentMonitorLog implements InterfaceC1293450jee {
    public static final AdComponentMonitorLog LIZ = new AdComponentMonitorLog();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(422));

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC1293450jee
    public final void LIZJ(List<? extends Aweme> list) {
        Long creativeId;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (C193I.LJI(AwemeRawAdExtensions.LIZIZ((Aweme) obj))) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                String logExtra = null;
                if (awemeRawAdLIZIZ != null) {
                    creativeId = awemeRawAdLIZIZ.getCreativeId();
                } else {
                    creativeId = null;
                }
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ2 != null) {
                    logExtra = awemeRawAdLIZIZ2.getLogExtra();
                }
                LJFF("douplus", creativeId, logExtra, aweme.getAid());
            }
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC1293450jee
    public final void LIZ(List<? extends Aweme> list) {
        String awesomeSplashId;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo splashInfo;
        List<CommerceConfigData> commerceConfigDataList;
        AwemeRawAd awemeRawAdLIZIZ2;
        String string;
        String cloudGameId;
        Long creativeId;
        String cloudGameId2;
        InterfaceC1572150quA interfaceC1572150quALIZ;
        Long creativeId2;
        String logExtra;
        String type;
        UrlModel redImageUrl;
        String redSourceUrl;
        ICommerceEggService iCommerceEggServiceLJIIIZ = CommerceEggServiceImpl.LJIIIZ();
        if (iCommerceEggServiceLJIIIZ != null) {
            iCommerceEggServiceLJIIIZ.LJII();
            C21416018kl c21416018kl = C21416018kl.LIZ;
            c21416018kl.LIZIZ(list);
            c21416018kl.LIZ(list);
        }
        C215293197g.LIZIZ.LIZJ().LIZ(list);
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                Aweme aweme = (Aweme) obj;
                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ3 != null) {
                    type = awemeRawAdLIZIZ3.getType();
                } else {
                    type = null;
                }
                AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ4 != null) {
                    redImageUrl = awemeRawAdLIZIZ4.getRedImageUrl();
                } else {
                    redImageUrl = null;
                }
                AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ5 != null) {
                    redSourceUrl = awemeRawAdLIZIZ5.getRedSourceUrl();
                } else {
                    redSourceUrl = null;
                }
                if (C193I.LJIILJJIL(redImageUrl, type, redSourceUrl)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Aweme aweme2 = (Aweme) it.next();
                AwemeRawAd awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(aweme2);
                if (awemeRawAdLIZIZ6 != null) {
                    creativeId2 = awemeRawAdLIZIZ6.getCreativeId();
                } else {
                    creativeId2 = null;
                }
                AwemeRawAd awemeRawAdLIZIZ7 = AwemeRawAdExtensions.LIZIZ(aweme2);
                if (awemeRawAdLIZIZ7 != null) {
                    logExtra = awemeRawAdLIZIZ7.getLogExtra();
                } else {
                    logExtra = null;
                }
                LJFF("redpacket", creativeId2, logExtra, aweme2.getAid());
            }
        }
        if (!CollectionUtils.isEmpty(list) && (interfaceC1572150quALIZ = C19779812Kj.LIZ.LIZ()) != null) {
            interfaceC1572150quALIZ.LJFF(list);
        }
        if (!CollectionUtils.isEmpty(list)) {
            AdXPlayerService adXPlayerService = AdXPlayerService.Companion.get();
            if (list != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    Aweme aweme3 = (Aweme) obj2;
                    if (aweme3.isAd()) {
                        AwemeRawAd awemeRawAdLIZIZ8 = AwemeRawAdExtensions.LIZIZ(aweme3);
                        if (awemeRawAdLIZIZ8 != null) {
                            cloudGameId2 = awemeRawAdLIZIZ8.getCloudGameId();
                        } else {
                            cloudGameId2 = null;
                        }
                        if (!TextUtils.isEmpty(cloudGameId2)) {
                            arrayList2.add(obj2);
                        }
                    }
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Aweme aweme4 = (Aweme) it2.next();
                    AwemeRawAd awemeRawAdLIZIZ9 = AwemeRawAdExtensions.LIZIZ(aweme4);
                    if (awemeRawAdLIZIZ9 != null && (creativeId = awemeRawAdLIZIZ9.getCreativeId()) != null) {
                        string = creativeId.toString();
                    } else {
                        string = null;
                    }
                    AwemeRawAd awemeRawAdLIZIZ10 = AwemeRawAdExtensions.LIZIZ(aweme4);
                    if (awemeRawAdLIZIZ10 != null) {
                        cloudGameId = awemeRawAdLIZIZ10.getCloudGameId();
                    } else {
                        cloudGameId = null;
                    }
                    adXPlayerService.onReceiveXPlayerData(string, cloudGameId);
                }
            }
        }
        if (!CollectionUtils.isEmpty(list) && list != null) {
            for (Aweme aweme5 : list) {
                if (aweme5.isAd() && (commerceConfigDataList = aweme5.getCommerceConfigDataList()) != null) {
                    Iterator<T> it3 = commerceConfigDataList.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            Object next = it3.next();
                            if (((CommerceConfigData) next).getType() == 14) {
                                if (next != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme5)) != null) {
                                    C19818112Zc c19818112ZcLIZJ = C19818012Zb.LIZJ("draw_ad", "receive", String.valueOf(awemeRawAdLIZIZ2.getCreativeId()), awemeRawAdLIZIZ2.getLogExtra(), null, null, Boolean.FALSE, null);
                                    c19818112ZcLIZJ.LIZLLL("additional_ads", "refer");
                                    c19818112ZcLIZJ.LJIIIZ();
                                }
                            }
                        }
                    }
                }
            }
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (!CollectionUtils.isEmpty(list) && list != null) {
                for (Aweme aweme6 : list) {
                    if (aweme6.isAd()) {
                        AwemeRawAd awemeRawAdLIZIZ11 = AwemeRawAdExtensions.LIZIZ(aweme6);
                        if (awemeRawAdLIZIZ11 != null && (splashInfo = awemeRawAdLIZIZ11.getSplashInfo()) != null) {
                            awesomeSplashId = splashInfo.getAwesomeSplashId();
                        } else {
                            awesomeSplashId = null;
                        }
                        if (!TextUtils.isEmpty(awesomeSplashId) && !SplashDisableLogReport.LIZ() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme6)) != null) {
                            C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(C18TJ.LIZ(awemeRawAdLIZIZ, "splash_wrong_show_in_feed"));
                            c1570200qr1LIZ.LJIILIIL.LIZLLL(awemeRawAdLIZIZ.getAdId(), "awesome_splash_ad_id");
                            c1570200qr1LIZ.LIZIZ();
                        }
                    }
                }
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final X.C21415718ki r11) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.log.AdComponentMonitorLog.LIZIZ(X.18ki):void");
    }

    public static String LJ(String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        sb.append('_');
        sb.append(str3);
        return StringBuilderCache.release(sb);
    }

    public static void LJFF(String refer, Long l, String str, String str2) {
        String string;
        AdComponentMonitorLog adComponentMonitorLog = LIZ;
        if (l == null || (string = l.toString()) == null) {
            string = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        Intrinsics.checkNotNullParameter(refer, "refer");
        C21415718ki c21415718ki = new C21415718ki(refer, "data_received", -1);
        c21415718ki.LIZLLL = str2;
        c21415718ki.LJ = string;
        c21415718ki.LJFF = str;
        adComponentMonitorLog.LIZIZ(c21415718ki);
    }
}
