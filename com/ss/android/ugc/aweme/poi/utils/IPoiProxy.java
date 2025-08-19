package com.ss.android.ugc.aweme.poi.utils;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.location.LocationResult;
import java.util.HashMap;

/* loaded from: classes38.dex */
public interface IPoiProxy {
    String LIZ();

    void LIZIZ(String str);

    void LIZJ(Context context, Aweme aweme, String str);

    void LIZLLL(String str, String str2, String str3, String str4, String str5, String str6);

    void LJ(Context context, Aweme aweme, String str);

    boolean LJFF();

    void LJI(AwemeRawAd awemeRawAd);

    void LJII(Context context, Aweme aweme, String str, String str2, View view, LocationResult locationResult);

    void LJIIIIZZ(AwemeRawAd awemeRawAd);

    void LJIIIZ(Context context, Aweme aweme, String str);

    void LJIIJ(Aweme aweme, String str);

    void LJIIJJI(Context context, Aweme aweme, String str);

    String generateSession(HashMap<String, String> map);
}
