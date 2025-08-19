package com.ss.android.ugc.aweme.commercialize.service;

import X.AnonymousClass1930;
import X.C09AI;
import X.C09DQ;
import X.C0LN9;
import X.C13E0;
import X.C13HQ;
import X.C1561420qcr;
import X.C1662890tGW;
import X.C1663620tHh;
import X.C193T;
import X.C195J;
import X.C197U;
import X.C21417318ky;
import X.InterfaceC1072330du0;
import X.InterfaceC1183840gnr;
import X.InterfaceC1232480i4J;
import X.InterfaceC1259470ilq;
import X.InterfaceC1259800imN;
import X.InterfaceC1271790j5i;
import X.InterfaceC1293300jeP;
import X.InterfaceC1293360jeV;
import X.InterfaceC1293380jeX;
import X.InterfaceC1293500jej;
import X.InterfaceC1561150qcQ;
import X.InterfaceC1570150qqw;
import X.InterfaceC1572460quf;
import X.InterfaceC19913312oy;
import X.InterfaceC20013713Ci;
import X.InterfaceC20021313Fg;
import X.InterfaceC20022213Fp;
import X.InterfaceC20022313Fq;
import X.InterfaceC215167192k;
import X.InterfaceC2205301BCr;
import X.InterfaceC2205381BCz;
import X.InterfaceC930380aD3;
import X.InterfaceC951840alf;
import X.InterfaceC951870ali;
import X.InterfaceC951890alk;
import X.InterfaceC976940bQ9;
import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.ss.android.mannor.api.download.IMannorDownloadHandler;
import com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdStatus;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public interface ICommercializeFeedService {
    void LIZ(C1663620tHh c1663620tHh, C1662890tGW c1662890tGW);

    void LIZIZ(boolean z);

    InterfaceC19913312oy LIZJ();

    InterfaceC1293380jeX LIZLLL();

    void LJ(AwemeRawAd awemeRawAd);

    void LJFF(Context context, FeedItemList feedItemList);

    InterfaceC951870ali LJI(ViewStub viewStub, Context context);

    void LJII(Context context);

    C09AI LJIIIIZZ();

    InterfaceC20013713Ci LJIIIZ();

    C0LN9 LJIIJ(Fragment fragment, FeedParam feedParam);

    void LJIIJJI(Context context, Aweme aweme, int i, C195J c195j);

    boolean LJIIL(Aweme aweme);

    InterfaceC215167192k LJIILIIL();

    C193T LJIILJJIL(Context context, LinearLayout linearLayout);

    InterfaceC1570150qqw LJIILL();

    C197U LJIILLIIL();

    InterfaceC1572460quf LJIIZILJ();

    InterfaceC951840alf LJIJ();

    InterfaceC930380aD3 LJIJI();

    InterfaceC951890alk LJIJJ(ViewStub viewStub, Context context);

    C09DQ LJIJJLI();

    InterfaceC1271790j5i LJIL();

    AwemeAdStatus LJJ(int i, int i2, String str);

    InterfaceC2205381BCz LJJI(Context context);

    C13E0 LJJIFFI();

    IMannorDownloadHandler LJJII(IJsAppDownloadManager iJsAppDownloadManager);

    InterfaceC2205301BCr LJJIII();

    InterfaceC1293300jeP LJJIIJ();

    boolean LJJIIJZLJL(AwemeRawAd awemeRawAd);

    InterfaceC1561150qcQ LJJIIZ(C1561420qcr c1561420qcr);

    void LJJIIZI(Context context, Aweme aweme);

    boolean LJJIJ(C21417318ky c21417318ky);

    InterfaceC20021313Fg<Aweme> LJJIJIIJI();

    InterfaceC20022313Fq LJJIJIIJIL();

    JSONObject LJJIJIL(Aweme aweme);

    boolean LJJIJL(Context context, Aweme aweme, int i);

    InterfaceC1183840gnr LJJIJLIJ();

    InterfaceC1232480i4J LJJIL();

    InterfaceC1293360jeV LJJIZ();

    C13HQ LJJJ();

    InterfaceC1293500jej LJJJI();

    InterfaceC976940bQ9 LJJJIL();

    void LJJJJ(AwemeRawAd awemeRawAd, ViewGroup viewGroup, Context context, AnonymousClass1930 anonymousClass1930);

    void LJJJJI(boolean z);

    InterfaceC1072330du0 LJJJJIZL();

    void LJJJJJ(Aweme aweme, ViewGroup viewGroup, Context context, String str);

    InterfaceC1259470ilq LJJJJJL();

    InterfaceC20022213Fp LJJJJL();

    boolean LJJJJLI();

    boolean LJJJJLL(Aweme aweme, String str);

    InterfaceC1259800imN LJJJJZ();
}
