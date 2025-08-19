package com.ss.android.ugc.aweme.main.service;

import X.C1549610qJo;
import X.C1550150qKg;
import X.InterfaceC1514710pPW;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface ICommerceService {
    void LIZ(String str, UrlModel urlModel, Long l, String str2);

    boolean LIZIZ(Context context, String str);

    void LIZJ(String str, List<String> list);

    boolean LIZLLL(Uri uri);

    boolean LJ(Context context, String str, C1550150qKg c1550150qKg);

    boolean LJFF(Aweme aweme);

    AbsAdRouterHandler LJI();

    void LJII(Application application);

    boolean LJIIIIZZ(Context context, C1550150qKg c1550150qKg);

    void LJIIIZ(AwemeRawAd awemeRawAd, JSONObject jSONObject);

    C1549610qJo LJIIJ(Context context, C1550150qKg c1550150qKg);

    boolean LJIIJJI(Uri uri, boolean z);

    boolean LJIIL(Uri uri);

    void LJIILIIL(String str, String str2, String str3, String str4, Long l, Object obj, Context context);

    InterfaceC1514710pPW LJIILJJIL();

    boolean LJIILL(String str);

    Map<String, String> getCommerceEventParams(Aweme aweme);

    void onAdEvent(String str, String str2, String str3, String str4, String str5, String str6, Map<String, ? extends Object> map, Map<String, ? extends Object> map2);

    void onClickProfileAdBottomCloseEvent(String str, String str2, AwemeRawAd awemeRawAd);

    void track(String str, List<String> list, Long l, String str2);
}
