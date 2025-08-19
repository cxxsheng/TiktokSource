package com.ss.android.ugc.aweme.live;

import X.C146D;
import X.C197Q;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.commercialize.widget.AdFeedLiveBottomBarWidget;
import com.ss.android.ugc.aweme.commercialize.widget.AdFeedLiveWebCardWidget;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public interface IAdSupportService {
    boolean LIZ(Aweme aweme);

    boolean LIZIZ(Context context, String str);

    void LIZJ(int i);

    void LIZLLL(int i, JSONObject jSONObject);

    void LJ(Aweme aweme);

    boolean LJFF();

    AdFeedLiveBottomBarWidget LJI(C146D c146d);

    Map<String, String> LJII();

    int LJIIIIZZ(Aweme aweme);

    String LJIIIZ();

    boolean LJIIJ(Context context, Aweme aweme);

    boolean LJIIJJI();

    int LJIIL(Aweme aweme);

    boolean LJIILIIL(Context context, Aweme aweme);

    AdFeedLiveWebCardWidget LJIILJJIL(C146D c146d);

    void LJIILL(int i, View view);

    void LJIILLIIL(Context context, Aweme aweme, Long l, String str, String str2);

    void LJIIZILJ();

    C197Q getAdPopupPageWidget();

    void onAdEvent(String str, String str2, AwemeRawAd awemeRawAd, Map<String, Object> map);
}
