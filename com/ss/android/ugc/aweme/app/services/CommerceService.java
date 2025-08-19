package com.ss.android.ugc.aweme.app.services;

import X.AbstractC1566370qkq;
import X.C1027220cjF;
import X.C1028230cks;
import X.C118E;
import X.C12VK;
import X.C12VQ;
import X.C12YV;
import X.C1549610qJo;
import X.C1550150qKg;
import X.C1554280qRL;
import X.C1565100qin;
import X.C19774312Ig;
import X.C19808412Vj;
import X.C19810812Wh;
import X.C19810912Wi;
import X.C19818012Zb;
import X.C19818112Zc;
import X.C20685915qI;
import X.InterfaceC1514710pPW;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.ss.android.ad.applinksdk.model.AppLinkEventConfig;
import com.ss.android.ad.applinksdk.model.AppLinkResult;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.applink.AppLinkHelper;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.main.service.ICommerceService;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class CommerceService implements ICommerceService {
    public static volatile CommerceService LIZ;

    public static CommerceService LJIIZILJ() {
        if (LIZ == null) {
            synchronized (CommerceService.class) {
                if (LIZ == null) {
                    LIZ = new CommerceService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final AbsAdRouterHandler LJI() {
        return new C1565100qin();
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final InterfaceC1514710pPW LJIILJJIL() {
        return new C20685915qI();
    }

    public static ICommerceService LJIILLIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommerceService.class, false);
        if (serviceFromMap != null) {
            return (ICommerceService) serviceFromMap;
        }
        return LJIIZILJ();
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final boolean LJFF(Aweme aweme) {
        return C1028230cks.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final boolean LJIILL(String str) {
        return C118E.LIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final void LJII(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        AppLinkHelper.LIZLLL(application);
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final Map<String, String> getCommerceEventParams(Aweme aweme) {
        return C1027220cjF.LIZIZ().getCommerceEventParams(aweme);
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final boolean LJIIL(Uri uri) {
        if (uri == null) {
            return false;
        }
        String queryParameter = uri.getQueryParameter("url");
        if (queryParameter != null && queryParameter.length() != 0) {
            uri = Uri.parse(queryParameter);
            Intrinsics.checkNotNull(uri);
        }
        return TextUtils.equals(uri.getQueryParameter("isAds"), ProfileManager.VERSION);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(android.net.Uri r9) {
        /*
            r8 = this;
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            boolean r0 = com.ss.android.ugc.aweme.commercialize.applink.AppLinkHelper.LIZ
            X.12Vj r0 = X.C19808412Vj.LIZ
            r0.getClass()
            java.lang.String r0 = "cid"
            java.lang.String r4 = r9.getQueryParameter(r0)
            if (r4 != 0) goto L19
            java.lang.String r0 = "cid did not find"
            X.C12W7.LIZ(r0)
        L19:
            r3 = 0
            r6 = 0
            if (r4 == 0) goto L70
            X.12Vb r0 = X.C19807612Vb.LIZ
            r0.getClass()
            X.12W1 r0 = X.C12W1.LIZ
            r0.getClass()
            android.app.Application r1 = X.C12W1.LJIIL
            if (r1 == 0) goto L71
            java.lang.String r0 = "sp_ad_applink_model"
            android.content.SharedPreferences r2 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.getSharedPreferences(r1, r0, r3)
            if (r2 == 0) goto L72
            java.util.Map r0 = r2.getAll()
            if (r0 == 0) goto L72
            java.lang.Object r1 = r0.get(r4)
        L3d:
            if (r2 == 0) goto L4e
            android.content.SharedPreferences$Editor r0 = r2.edit()
            if (r0 == 0) goto L4e
            android.content.SharedPreferences$Editor r0 = r0.remove(r4)
            if (r0 == 0) goto L4e
            r0.apply()
        L4e:
            java.lang.String r0 = java.lang.String.valueOf(r1)
            X.12Va r5 = X.C12VP.LIZ(r0)
            if (r5 != 0) goto L74
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "cid: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = " is fake"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C12W7.LIZ(r0)
        L70:
            return r3
        L71:
            r2 = r6
        L72:
            r1 = r6
            goto L3d
        L74:
            X.12W1 r0 = X.C12W1.LIZ
            r0.getClass()
            X.C12W1.LJIIJJI = r6
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L95
            r7.<init>()     // Catch: java.lang.Throwable -> L95
            java.lang.String r4 = "duration"
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L95
            long r0 = r5.LJFF     // Catch: java.lang.Throwable -> L95
            long r2 = r2 - r0
            java.lang.Long r0 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L95
            org.json.JSONObject r1 = r7.putOpt(r4, r0)     // Catch: java.lang.Throwable -> L95
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L95
            goto La8
        L95:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.ad.app65.co.AppLinkEventHandler"
            java.lang.String r0 = "sendOpenUrlAppBackEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        La8:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto Laf
            r6 = r1
        Laf:
            org.json.JSONObject r6 = (org.json.JSONObject) r6
            java.lang.String r0 = "open_url_appback"
            X.C19808612Vl.LIZJ(r0, r6, r5)
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.app.services.CommerceService.LIZLLL(android.net.Uri):boolean");
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final boolean LJIIIIZZ(Context context, C1550150qKg c1550150qKg) {
        return AppLinkHelper.LJFF(context, c1550150qKg);
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final boolean LJIIJJI(Uri uri, boolean z) {
        return C19774312Ig.LIZIZ(uri, "ad_hub", z, true);
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final void LIZJ(String trackLabel, List<String> list) {
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
        C12YV.LIZIZ(trackLabel, list);
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final boolean LIZIZ(Context context, String str) {
        return AdContainerServiceProvider.LIZ().LJIIL(new C1554280qRL(context, str, "", false, null, false, null, null, 4088));
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final void LJIIIZ(AwemeRawAd awemeRawAd, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        AwemeSplashInfo splashInfo = awemeRawAd.getSplashInfo();
        if (splashInfo != null && !TextUtils.isEmpty(splashInfo.getAwesomeSplashId())) {
            SplashAdServices.getSplashAdService().LJJIIJZLJL().LIZ(awemeRawAd, jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final C1549610qJo LJIIJ(Context context, C1550150qKg c1550150qKg) throws JSONException {
        boolean z = AppLinkHelper.LIZ;
        if (!AppLinkHelper.LIZ) {
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            AppLinkHelper.LIZLLL(application);
        }
        C12VK c12vkLIZ = AppLinkHelper.LIZIZ(c1550150qKg).LIZ();
        c12vkLIZ.LJJ = c1550150qKg.LJIILJJIL;
        C12VQ c12vqLIZ = AppLinkHelper.LIZ(c1550150qKg);
        C19808412Vj c19808412Vj = C19808412Vj.LIZ;
        AppLinkEventConfig appLinkEventConfigLIZ = c12vqLIZ.LIZ();
        c19808412Vj.getClass();
        AppLinkResult appLinkResultLIZ = C19808412Vj.LIZ(context, c12vkLIZ, appLinkEventConfigLIZ);
        AppLinkHelper.LIZJ(appLinkResultLIZ, c1550150qKg.LIZ, "");
        C1549610qJo c1549610qJo = new C1549610qJo();
        c1549610qJo.LIZ = appLinkResultLIZ.LIZ();
        c1549610qJo.LIZIZ = appLinkResultLIZ.LIZIZ;
        return c1549610qJo;
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final boolean LJ(Context context, String str, C1550150qKg c1550150qKg) {
        return AbstractC1566370qkq.LJIILLIIL(context, str, false, c1550150qKg);
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public void onClickProfileAdBottomCloseEvent(String tag, String label, AwemeRawAd awemeRawAd) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        C19818012Zb.LIZIZ(tag, label, awemeRawAd, null, Boolean.FALSE, null).LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final void LIZ(String trackLabel, UrlModel urlModel, Long l, String str) {
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
        C12YV.LIZJ(trackLabel, urlModel, l, str);
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final void track(String trackLabel, List<String> list, Long l, String str) {
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
        C12YV.LIZLLL(trackLabel, list, l, str);
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public final void LJIILIIL(String str, String str2, String str3, String str4, Long l, Object obj, Context context) {
        C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
        c19810812WhLIZ.LIZ = str;
        c19810812WhLIZ.LIZIZ = str2;
        c19810812WhLIZ.LJIIIZ(str3);
        c19810812WhLIZ.LIZJ(l);
        if (str4 != null) {
            c19810812WhLIZ.LJIIIIZZ(str4);
        }
        if (obj != null) {
            c19810812WhLIZ.LIZ(obj);
        }
        c19810812WhLIZ.LJIIJ(context);
    }

    @Override // com.ss.android.ugc.aweme.main.service.ICommerceService
    public void onAdEvent(String tag, String label, String creativeId, String str, String str2, String str3, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        C19818112Zc c19818112ZcLIZJ = C19818012Zb.LIZJ(tag, label, creativeId, str, str2, str3, Boolean.FALSE, null);
        if (map != null && (r2 = map.entrySet().iterator()) != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                c19818112ZcLIZJ.LIZLLL(entry.getValue(), entry.getKey());
            }
        }
        if (map2 != null && (r2 = map2.entrySet().iterator()) != null) {
            for (Map.Entry<String, ? extends Object> entry2 : map2.entrySet()) {
                c19818112ZcLIZJ.LIZJ(entry2.getValue(), entry2.getKey());
            }
        }
        c19818112ZcLIZJ.LJIIIZ();
    }
}
