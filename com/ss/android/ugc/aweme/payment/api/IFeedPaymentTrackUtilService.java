package com.ss.android.ugc.aweme.payment.api;

import X.C1695330u6q;
import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance;
import com.ss.android.ugc.aweme.playlet.api.CampaignAdExtra;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public interface IFeedPaymentTrackUtilService {
    String LIZ(SeriesStructV2 seriesStructV2);

    CampaignAdExtra LIZIZ(FeedParam feedParam);

    JSONObject LIZJ(Boolean bool, String str, String str2, String str3, String str4, Long l, Long l2, boolean z, String str5, String str6);

    Map<String, String> LIZLLL(String str);

    String LJ(Aweme aweme);

    HashMap<String, String> LJFF(String str);

    HashMap<String, String> LJI(String str);

    Map<String, String> LJII(String str);

    String LJIIIIZZ(FeedParam feedParam, String str);

    String LJIIIZ(Aweme aweme);

    Map<String, String> LJIIJ(Aweme aweme, String str);

    CampaignAdExtra LJIIJJI(String str);

    String LJIIL(Aweme aweme);

    HashMap LJIILIIL(Aweme aweme, FeedParam feedParam, boolean z);

    void LJIILJJIL(FeedParam feedParam, HashMap<String, String> map, Aweme aweme, boolean z);

    Map<String, String> LJIILL(Aweme aweme);

    String LJIILLIIL(Aweme aweme);

    void LJIIZILJ(Aweme aweme, HashMap<String, String> map);

    Map<String, String> LJIJ(FeedParam feedParam);

    Map<String, String> LJIJI(FeedParam feedParam);

    String LJIJJ(Context context, String str, String str2, Aweme aweme, Object obj, TicketEntrance ticketEntrance, String str3);

    Map<String, String> LJIJJLI(String str);

    void LJIL(Aweme aweme, HashMap<String, String> map);

    Map<String, String> LJJ(String str, String str2, String str3);

    Map<String, String> LJJI(Object obj);

    Map<String, String> LJJIFFI(FeedParam feedParam, String str);

    String LJJII(C1695330u6q c1695330u6q);

    String LJJIII(Aweme aweme);

    String LJJIIJ(Aweme aweme);
}
