package com.ss.android.ugc.aweme.poi.service;

import X.AbstractC20739915z0;
import X.C0LXK;
import X.C1003640c7D;
import X.C1012840cM3;
import X.C1013550cNC;
import X.C1229404kj;
import X.C1489890olU;
import X.C1489900olV;
import X.C163E;
import X.C16CJ;
import X.C16CK;
import X.C16CL;
import X.C16CO;
import X.C16XD;
import X.C1ASF;
import X.C20739615yx;
import X.C20741115zC;
import X.C20781616Dr;
import X.C2162508Sm;
import X.C2223008gb;
import X.C2223108gc;
import X.InterfaceC21598119Xs;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.base.ui.FeedAnchorLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.location.ByteLocationTtnetHttpClientImpl;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.monitor.network.PoiConnectMonitorInterceptor;
import com.ss.android.ugc.aweme.poi.anchor.AnchorType;
import com.ss.android.ugc.aweme.poi.anchor.goods.publish.EditGoodsAnchorExtension;
import com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension;
import com.ss.android.ugc.aweme.poi.anchor.task.publish.GroupExtensionStateModel;
import com.ss.android.ugc.aweme.poi.anchor.task.publish.PoiTaskPublishExtension;
import com.ss.android.ugc.aweme.poi.bean.PoiFeedPoiRankReqStruct;
import com.ss.android.ugc.aweme.poi.collect.view.PoiRankFeedBottomCollectView;
import com.ss.android.ugc.aweme.poi.detail.bottom.NormalPoiDetailFeedPanel;
import com.ss.android.ugc.aweme.poi.detail.bottom.PoiTradeGoodsDouFeedPanel;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.ui.feed.PoiFlippedRestaurantBottomWidget;
import com.ss.android.ugc.aweme.poi.ui.feed.PoiRoomBookBottomWidget;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public interface IPoiCreateInstanceService {
    ViewModel LIZ(Fragment fragment);

    void LIZIZ(AnchorType anchorType, FeedAnchorLayout feedAnchorLayout);

    void LIZJ();

    void LIZLLL();

    C16CO LJ();

    C1003640c7D LJFF();

    Fragment LJI(Aweme aweme, boolean z);

    C1489900olV LJII();

    C16CL LJIIIIZZ(InterfaceC21598119Xs interfaceC21598119Xs, AnchorType anchorType, ViewGroup viewGroup, String str, Activity activity, VideoItemParams videoItemParams, JSONObject jSONObject);

    C20741115zC LJIIIZ(FragmentActivity fragmentActivity, FeedParam feedParam);

    C16CK LJIIJ(Object obj);

    PoiFlippedRestaurantBottomWidget LJIIJJI(Context context, FeedParam feedParam);

    int LJIIL(AnchorType anchorType);

    void LJIILIIL(Aweme aweme);

    GroupExtensionStateModel LJIILJJIL();

    void LJIILL();

    C16XD LJIILLIIL();

    void LJIIZILJ();

    C1013550cNC LJIJ();

    NormalPoiDetailFeedPanel LJIJI(FeedParam feedParam, String str);

    PoiRoomBookBottomWidget LJIJJ(Context context, FeedParam feedParam);

    C20781616Dr LJIJJLI();

    PoiConnectMonitorInterceptor LJIL();

    PoiTradeGoodsDouFeedPanel LJJ(FeedParam feedParam, String str);

    AbstractC20739915z0 LJJI(int i, C20739615yx c20739615yx);

    Class<? extends Activity> LJJIFFI();

    String LJJII(String str, PoiFeedPoiRankReqStruct poiFeedPoiRankReqStruct, PoiFeedPoiRankReqStruct poiFeedPoiRankReqStruct2);

    PoiPublishExtension LJJIII();

    C1229404kj LJJIIJ(Context context);

    void LJJIIJZLJL();

    C1489890olU LJJIIZ();

    PoiTaskPublishExtension LJJIIZI();

    EditGoodsAnchorExtension LJJIJ();

    C2162508Sm LJJIJIIJI(Context context);

    C1ASF LJJIJIIJIL(C1012840cM3 c1012840cM3);

    int LJJIJIL(AnchorType anchorType);

    C0LXK LJJIJL(Context context, FeedParam feedParam);

    C16CJ LJJIJLIJ(Object obj);

    C2223008gb LJJIL(Context context, FeedParam feedParam);

    C163E LJJIZ(View view, LocationResult locationResult);

    ByteLocationTtnetHttpClientImpl LJJJ();

    PoiRankFeedBottomCollectView LJJJI(Context context);

    void LJJJIL();

    C2223108gc LJJJJ(Context context, PoiStruct poiStruct, FeedParam feedParam);

    void LJJJJI();
}
