package com.ss.android.ugc.aweme.discover.ui.live;

import X.C0Y11;
import X.C0Y3F;
import X.C0Y5X;
import X.C0YBP;
import X.C0YBQ;
import X.C0YEU;
import X.C0YFS;
import X.C0YGL;
import X.C0YJ0;
import X.C1B0H;
import X.C21629419e5;
import X.C2227308hI;
import X.C2249061Cth;
import X.C424460Gdt;
import X.C615610NyW;
import X.C860360XiJ;
import X.C862750XmA;
import X.C870560Xyl;
import X.C873890Y9w;
import X.C874810YDk;
import X.C875860YHl;
import X.C878160YQh;
import X.C921650Zyy;
import X.C938603ev;
import X.InterfaceC871950Y2k;
import X.InterfaceC872300Y3t;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS58S0100000_21;
import android.graphics.Outline;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.bst.api.BstBindBuilder;
import com.bytedance.android.bst.api.BstBindItem;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.models.SearchShoppingMediaModel;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.applog.GlobalContext;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtra;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchLiveStruct;
import com.ss.android.ugc.aweme.discover.model.SearchLiveUiConfig;
import com.ss.android.ugc.aweme.discover.model.VideoTag;
import com.ss.android.ugc.aweme.discover.ui.live.SearchLiveReplayViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.LiveReplayMobEvent;
import com.ss.android.ugc.aweme.search.mob.LivesdkLiveShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.viewholder.SearchBaseVideoViewHolder;
import com.ss.android.ugc.aweme.views.MentionTextView;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.ALambdaS958S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchLiveReplayViewHolder extends SearchBaseVideoViewHolder implements C0YJ0 {
    public static final /* synthetic */ int P = 0;
    public boolean A;
    public boolean B;
    public boolean C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public C0YBP H;
    public JSONObject I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f9544J;
    public Object K;
    public User L;
    public float M;
    public final int N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f9545O;
    public final InterfaceC872300Y3t n;
    public SearchLiveStruct o;
    public final Lazy p;
    public final DmtTextView q;
    public final ViewGroup r;
    public final MentionTextView s;

    /* renamed from: t, reason: collision with root package name */
    public float f9546t;
    public float u;
    public final SmartImageView v;
    public final SmartImageView w;
    public SearchCommodityAwemeExtra x;
    public int y;
    public boolean z;

    public final String D2() {
        String str = LJJJIL().LJII;
        if (str == null) {
            return "search_result_live";
        }
        return str;
    }

    public final String C2() throws JSONException {
        String aid;
        Aweme replayAweme;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("search_id", LJJJIL().LJIIL);
        SearchLiveStruct searchLiveStruct = this.o;
        if (searchLiveStruct != null && (replayAweme = searchLiveStruct.getReplayAweme()) != null) {
            aid = replayAweme.getAid();
        } else {
            aid = null;
        }
        jSONObject.put("search_result_id", aid);
        JSONObject jSONObject2 = this.I;
        if (jSONObject2 != null) {
            C0YBQ.LIZ(jSONObject2, new ALambdaS941S0100000_4(jSONObject, 31));
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "with(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final void H2() {
        ViewGroup.LayoutParams layoutParams;
        this.u = this.f9546t / this.M;
        SmartImageView smartImageView = this.v;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (smartImageView != null) {
            ViewGroup.LayoutParams layoutParams3 = smartImageView.getLayoutParams();
            if (layoutParams3 != null) {
                layoutParams3.height = (int) this.u;
            } else {
                layoutParams3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams3);
        }
        SearchVideoView searchVideoViewU2 = u2();
        if (searchVideoViewU2 != null) {
            SearchVideoView searchVideoViewU22 = u2();
            if (searchVideoViewU22 != null && (layoutParams = searchVideoViewU22.getLayoutParams()) != null) {
                layoutParams.height = (int) this.u;
                layoutParams2 = layoutParams;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchVideoViewU2, layoutParams2);
        }
        ViewGroup.LayoutParams layoutParams4 = this.r.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4;
        marginLayoutParams.width = (int) this.f9546t;
        marginLayoutParams.height = (int) (this.u + this.y);
    }

    public final void G2() {
        User author;
        String requestId;
        Aweme aweme = this.k;
        if (aweme != null && (author = aweme.getAuthor()) != null && !TextUtils.isEmpty(author.getUid())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://user/profile/");
            sb.append(author.getUid());
            C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
            c1b0h.LIZIZ("enter_from", "live_search");
            c1b0h.LIZIZ("sec_user_id", author.getSecUid());
            if (!TextUtils.isEmpty(author.getRequestId())) {
                requestId = author.getRequestId();
            } else {
                requestId = "";
            }
            c1b0h.LIZIZ("enter_from_request_id", requestId);
            c1b0h.LIZIZ("silent_param", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C0YFS.LIZIZ("search_result_live")));
            c1b0h.LIZIZ("event_map_json", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C0YFS.LIZ(C2())));
            C2249061Cth.LIZLLL();
            C2249061Cth.LJFF.LJI(i2(), c1b0h.LIZJ());
        }
    }

    @Override // X.C0YJ0
    public final void LLLLIILL(JSONObject jSONObject) {
        this.I = jSONObject;
    }

    @Override // X.C0YJ0
    public final void v(C0YBP c0ybp) {
        this.H = c0ybp;
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, X.InterfaceC869950Xxm
    public final void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        super.LJJII(param);
        param.LJIL = new ALambdaS905S0100000_21(this, 112);
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 21) {
            C878160YQh.LIZ.LIZ(LJJJIL());
        }
    }

    public final void F2(String buttonType) {
        String productId;
        Integer numValueOf;
        String aid;
        String aid2;
        String uid;
        String aid3;
        String productId2;
        User author;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(LJJJIL());
        searchResultClickMobEventLIZIZ.LJJIJIIJI(D2());
        searchResultClickMobEventLIZIZ.LJZ("live_replay");
        SearchCommodityAwemeExtra searchCommodityAwemeExtra = this.x;
        Integer numValueOf2 = null;
        if (searchCommodityAwemeExtra != null) {
            productId = searchCommodityAwemeExtra.getProductId();
        } else {
            productId = null;
        }
        searchResultClickMobEventLIZIZ.LJLLLL(productId);
        searchResultClickMobEventLIZIZ.LJJI("button_type", buttonType);
        SearchLiveStruct searchLiveStruct = this.o;
        if (searchLiveStruct != null) {
            numValueOf = Integer.valueOf(searchLiveStruct.rank);
        } else {
            numValueOf = null;
        }
        searchResultClickMobEventLIZIZ.LJJLIIJ(numValueOf);
        searchResultClickMobEventLIZIZ.LJLLI("0");
        Aweme aweme = this.k;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        searchResultClickMobEventLIZIZ.LJLI(aid);
        JSONObject jSONObject = this.I;
        if (jSONObject != null) {
            C0YBQ.LIZ(jSONObject, new ALambdaS958S0100000_21(searchResultClickMobEventLIZIZ, 24));
        }
        searchResultClickMobEventLIZIZ.post();
        LiveReplayMobEvent liveReplayMobEvent = new LiveReplayMobEvent(LJJJIL(), "livesdk_explain_replay_entrance_click");
        liveReplayMobEvent.LJJLIIIJL(LJJJIL().LJIILLIIL);
        liveReplayMobEvent.LJJLIIIJ(LJJJIL().LJIILJJIL);
        liveReplayMobEvent.LJJLL(LJJJIL().LJIIL);
        liveReplayMobEvent.LJJZ(LJJJIL().LJFF);
        Aweme aweme2 = this.k;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        liveReplayMobEvent.LJJIJIL(aid2);
        Aweme aweme3 = this.k;
        if (aweme3 != null && (author = aweme3.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        liveReplayMobEvent.LJJJJIZL(uid);
        liveReplayMobEvent.LJJIJIIJI(D2());
        liveReplayMobEvent.LJZ("live_replay");
        Aweme aweme4 = this.k;
        if (aweme4 != null) {
            aid3 = aweme4.getAid();
        } else {
            aid3 = null;
        }
        liveReplayMobEvent.LJLI(aid3);
        SearchCommodityAwemeExtra searchCommodityAwemeExtra2 = this.x;
        if (searchCommodityAwemeExtra2 != null) {
            productId2 = searchCommodityAwemeExtra2.getProductId();
        } else {
            productId2 = null;
        }
        liveReplayMobEvent.LJLLLL(productId2);
        SearchLiveStruct searchLiveStruct2 = this.o;
        if (searchLiveStruct2 != null) {
            numValueOf2 = Integer.valueOf(searchLiveStruct2.rank);
        }
        liveReplayMobEvent.LJJLIIJ(numValueOf2);
        liveReplayMobEvent.LJLLI("0");
        liveReplayMobEvent.LJJI("button_type", buttonType);
        JSONObject jSONObject2 = this.I;
        if (jSONObject2 != null) {
            C0YBQ.LIZ(jSONObject2, new ALambdaS958S0100000_21(liveReplayMobEvent, 25));
        }
        liveReplayMobEvent.post();
    }

    public final void z2(SearchCommodityAwemeExtra searchCommodityAwemeExtra, View view) {
        String productId;
        Aweme liveAweme;
        String authorUid;
        Room roomLIZ;
        if (searchCommodityAwemeExtra != null && (productId = searchCommodityAwemeExtra.getProductId()) != null && BstSDK.getABPageControl().isBstBindEnable("live_search")) {
            SearchLiveStruct searchLiveStruct = this.o;
            Long lValueOf = null;
            if (searchLiveStruct != null) {
                liveAweme = searchLiveStruct.getLiveAweme();
            } else {
                liveAweme = null;
            }
            ItemMobParam itemMobParamLJJJIL = LJJJIL();
            Pair[] pairArr = new Pair[6];
            if (liveAweme != null) {
                authorUid = liveAweme.getAuthorUid();
            } else {
                authorUid = null;
            }
            pairArr[0] = TuplesKt.to("author_id", authorUid);
            if (liveAweme != null && (roomLIZ = AwemeUtilsKt.LIZ(liveAweme)) != null) {
                lValueOf = Long.valueOf(roomLIZ.getRoomId());
            }
            pairArr[1] = TuplesKt.to("room_id", lValueOf);
            pairArr[2] = TuplesKt.to("source_page", D2());
            pairArr[3] = TuplesKt.to("enter_from", D2());
            pairArr[4] = TuplesKt.to("search_keyword", itemMobParamLJJJIL.LJFF);
            pairArr[5] = TuplesKt.to("search_params", C2());
            Map<? extends String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            SearchShoppingMediaModel searchShoppingMediaModel = new SearchShoppingMediaModel(productId, 0, "live", 0);
            searchShoppingMediaModel.getExtraInfo().putAll(mapMutableMapOf);
            BstBindBuilder bstBindBuilder = new BstBindBuilder();
            bstBindBuilder.setView(view);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("c72122.d8630_i");
            sb.append(itemMobParamLJJJIL.LJIIZILJ + 1);
            bstBindBuilder.setBtm(StringBuilderCache.release(sb));
            bstBindBuilder.setModel(searchShoppingMediaModel);
            bstBindBuilder.setUniqueKey(searchCommodityAwemeExtra);
            BstBindItem bstBindItemBuild = bstBindBuilder.build();
            if (bstBindItemBuild != null) {
                BstSDK.bindView(bstBindItemBuild);
            }
        }
    }

    public final void A2(String enterMethod, SearchCommodityAwemeExtra searchCommodityAwemeExtra) {
        String aid;
        String strLIZIZ;
        SearchVideoDataProvider dataProvider;
        Aweme replayAweme;
        ImageView mCoverView;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        C0YBP c0ybp = this.H;
        if (c0ybp != null) {
            c0ybp.LLLIIIIL();
        }
        u2();
        SearchVideoView searchVideoViewU2 = u2();
        if (searchVideoViewU2 != null && (mCoverView = searchVideoViewU2.getMCoverView()) != null) {
            mCoverView.setVisibility(0);
        }
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        C878160YQh.LIZ.LIZ(itemMobParamLJJJIL);
        Bundle bundle = new Bundle();
        String strC2 = C2();
        SearchLiveStruct searchLiveStruct = this.o;
        if (searchLiveStruct != null && (replayAweme = searchLiveStruct.getReplayAweme()) != null) {
            aid = replayAweme.getAid();
        } else {
            aid = null;
        }
        bundle.putString("id", aid);
        bundle.putString("video_from", "from_search_live");
        bundle.putInt("page_type", 9);
        if (TextUtils.equals(D2(), "search_order_center_ecom_live_channel")) {
            bundle.putString("enter_from", "search_order_center_ecom_live_channel");
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("ecom_scene_id", LJJJIL().LJJJZ);
            bundle.putString("tracker_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } else {
            bundle.putString("enter_from", "search_result_live");
            bundle.putString("refer", "search_result");
        }
        bundle.putString("search_id", itemMobParamLJJJIL.LJIIL);
        bundle.putString("search_keyword", itemMobParamLJJJIL.LJFF);
        bundle.putInt("search_result_level", 1);
        C0Y5X.LIZ.getClass();
        bundle.putString("search_type", C0YEU.LIZ(9));
        bundle.putString("enter_method", enterMethod);
        bundle.putString("search_params", strC2);
        SearchVideoView searchVideoViewU22 = u2();
        if (searchVideoViewU22 == null || (dataProvider = searchVideoViewU22.getDataProvider()) == null || (strLIZIZ = dataProvider.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        bundle.putString("search_share_id", strLIZIZ);
        if (searchCommodityAwemeExtra != null) {
            bundle.putString("product_id", searchCommodityAwemeExtra.getProductId());
            bundle.putString("from_click_live_commodity", ProfileManager.VERSION);
            JSONObject jSONObject2 = this.I;
            if (jSONObject2 != null) {
                C0YBQ.LIZ(jSONObject2, new ALambdaS941S0100000_4(bundle, 30));
            }
        }
        JSONObject jSONObject3 = new JSONObject(strC2);
        String string = bundle.getString("enter_from", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = bundle.getString("enter_method", "");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        View view = this.itemView;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("c72122.d8630_i");
        sb.append(LJJJIL().LJIIZILJ + 1);
        C615610NyW.LIZIZ(view, jSONObject3, null, null, string, string2, null, null, StringBuilderCache.release(sb), "live", null, true);
        DetailFeedManager detailFeedManager = DetailFeedManager.LIZ;
        FragmentActivity fragmentActivityI2 = i2();
        View view2 = this.itemView;
        detailFeedManager.getClass();
        DetailFeedManager.LIZ().launchActivityUseScaleAnimForLive(fragmentActivityI2, bundle, view2);
    }

    @Override // X.C0YJ0
    public final void f1(SearchLiveStruct searchLiveStruct, String str) {
        Object orNull;
        String productId;
        int width;
        int height;
        int iIntValue;
        C874810YDk c874810YDk;
        User author;
        User author2;
        UrlModel cover;
        VideoTag videoTag;
        String title;
        String title2;
        String groupId;
        String productId2;
        Integer numValueOf;
        String aid;
        String aid2;
        String uid;
        String aid3;
        String productId3;
        User author3;
        String nickname;
        Video video;
        Video video2;
        ImageView mCoverView;
        User author4;
        String uid2;
        Long lValueOf;
        Long lValueOf2;
        Room roomLIZ;
        String requestId;
        Aweme replayAweme;
        User author5;
        User author6;
        User author7;
        String uid3;
        Long lValueOf3;
        Long lValueOf4;
        String requestId2;
        Aweme replayAweme2;
        User author8;
        User author9;
        User author10;
        SearchCommonCommodityBar searchCommonCommodityBar;
        Aweme liveAweme;
        Aweme liveAweme2;
        Aweme liveAweme3;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Integer commodityStyleVersion;
        Video video3;
        Video video4;
        SearchCommodityAwemeExtra searchCommodityAwemeExtra;
        if (searchLiveStruct == null) {
            return;
        }
        this.y = 0;
        this.o = searchLiveStruct;
        Aweme replayAweme3 = searchLiveStruct.getReplayAweme();
        this.k = replayAweme3;
        if (replayAweme3 == null) {
            return;
        }
        C424460Gdt.LIZ(replayAweme3);
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        List list = searchLiveStruct.commodityList;
        Integer numValueOf2 = null;
        if (list != null) {
            orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
        } else {
            orNull = null;
        }
        if ((orNull instanceof SearchCommodityAwemeExtra) && (searchCommodityAwemeExtra = (SearchCommodityAwemeExtra) orNull) != null) {
            productId = searchCommodityAwemeExtra.getProductId();
        } else {
            productId = null;
        }
        itemMobParamLJJJIL.LJJJJJL = productId;
        Aweme aweme = this.k;
        Intrinsics.checkNotNull(aweme);
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.k = aweme;
        SearchVideoDataProvider dataProvider = u2().getDataProvider();
        if (dataProvider != null) {
            dataProvider.x = LJJJIL();
        }
        u2().bind(aweme);
        this.s.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.ConstTextInverse));
        int iCoerceAtMost = this.N;
        Aweme aweme2 = this.k;
        if (aweme2 != null && (video4 = aweme2.getVideo()) != null) {
            width = video4.getWidth();
        } else {
            width = 0;
        }
        Aweme aweme3 = this.k;
        if (aweme3 != null && (video3 = aweme3.getVideo()) != null) {
            height = video3.getHeight();
        } else {
            height = 0;
        }
        float f = 0.75f;
        if (width > 0 && height > 0) {
            float f2 = (width * 1.0f) / height;
            if (f2 > 1.78f) {
                f = 1.78f;
            } else if (f2 >= 0.75f) {
                f = f2;
            }
        }
        this.M = f;
        if (f > 1.0f && this.x != null) {
            this.M = 1.0f;
        }
        if (this.M != 1.78f) {
            iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(iCoerceAtMost, (int) C938603ev.LIZ(480));
        }
        this.f9546t = iCoerceAtMost - UIUtils.dip2Px(getContext(), 32.0f);
        SearchLiveUiConfig uiControlInfo = searchLiveStruct.getUiControlInfo();
        if (uiControlInfo != null && (commodityStyleVersion = uiControlInfo.getCommodityStyleVersion()) != null) {
            iIntValue = commodityStyleVersion.intValue();
        } else {
            iIntValue = 2;
        }
        Integer numValueOf3 = Integer.valueOf(iIntValue);
        C875860YHl c875860YHl = C875860YHl.LIZ;
        List commodityList = searchLiveStruct.commodityList;
        Intrinsics.checkNotNullExpressionValue(commodityList, "commodityList");
        List<SearchCommodityAwemeExtra> listLIZJ = C875860YHl.LIZJ(commodityList);
        Object obj = searchLiveStruct.searchExtraInAweme;
        if (obj instanceof C874810YDk) {
            c874810YDk = (C874810YDk) obj;
        } else {
            c874810YDk = null;
        }
        if (this.z) {
            ((SearchCommonCommodityBar) this.D.getValue()).LIZ.setVisibility(8);
        }
        if (this.A) {
            ((SearchCommonCommodityBar) this.E.getValue()).LIZ.setVisibility(8);
        }
        if (this.B) {
            ((SearchCommonCommodityBar) this.F.getValue()).LIZ.setVisibility(8);
        }
        if (this.C) {
            ((SearchCommonCommodityBar) this.G.getValue()).LIZ.setVisibility(8);
        }
        if (this.o != null) {
            this.x = (SearchCommodityAwemeExtra) CollectionsKt___CollectionsKt.getOrNull(listLIZJ, 0);
            if (!((ArrayList) listLIZJ).isEmpty()) {
                ViewGroup.LayoutParams layoutParams = this.s.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams2.bottomMargin = (int) C938603ev.LIZ(10);
                }
                if (numValueOf3 != null) {
                    if (numValueOf3.intValue() == 1) {
                        this.s.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060096));
                        this.s.setTextSize(14.0f);
                        ViewGroup.LayoutParams layoutParams2 = this.s.getLayoutParams();
                        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                            marginLayoutParams.bottomMargin = (int) C938603ev.LIZ(6);
                        }
                        ArrayList arrayList = new ArrayList();
                        Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(listLIZJ, 0);
                        if (orNull2 != null) {
                            arrayList.add(orNull2);
                        }
                        SearchCommonCommodityBar searchCommonCommodityBar2 = (SearchCommonCommodityBar) this.D.getValue();
                        SearchLiveStruct searchLiveStruct2 = this.o;
                        if (searchLiveStruct2 != null) {
                            liveAweme3 = searchLiveStruct2.getLiveAweme();
                        } else {
                            liveAweme3 = null;
                        }
                        searchCommonCommodityBar2.LIZ(liveAweme3, arrayList, c874810YDk, LJJJIL(), new ALambdaS958S0100000_21(this, 21), new SearchLiveReplayViewHolder$bindCommodity$2(this));
                        ((SearchCommonCommodityBar) this.D.getValue()).LIZ.setVisibility(0);
                    } else if (numValueOf3 != null) {
                        if (numValueOf3.intValue() == 2) {
                            this.s.setTextSize(15.0f);
                            SearchCommonCommodityBar searchCommonCommodityBar3 = (SearchCommonCommodityBar) this.E.getValue();
                            SearchLiveStruct searchLiveStruct3 = this.o;
                            if (searchLiveStruct3 != null) {
                                liveAweme2 = searchLiveStruct3.getLiveAweme();
                            } else {
                                liveAweme2 = null;
                            }
                            searchCommonCommodityBar3.LIZ(liveAweme2, listLIZJ, c874810YDk, LJJJIL(), new ALambdaS958S0100000_21(this, 22), new SearchLiveReplayViewHolder$bindCommodity$4(this));
                            ((SearchCommonCommodityBar) this.E.getValue()).LIZ.setVisibility(0);
                        } else if (numValueOf3.intValue() == 3) {
                            this.s.setTextSize(15.0f);
                            this.s.setTextSize(15.0f);
                            if (this.M < 1.0f) {
                                this.y = 0;
                                ((SearchCommonCommodityBar) this.F.getValue()).LIZ.setBackgroundResource(R.color.__res_0x7f060095);
                                searchCommonCommodityBar = (SearchCommonCommodityBar) this.F.getValue();
                            } else {
                                this.y = (int) C938603ev.LIZ(69);
                                ((SearchCommonCommodityBar) this.G.getValue()).LIZ.setBackgroundResource(R.color.__res_0x7f060040);
                                searchCommonCommodityBar = (SearchCommonCommodityBar) this.G.getValue();
                            }
                            H2();
                            SearchLiveStruct searchLiveStruct4 = this.o;
                            if (searchLiveStruct4 != null) {
                                liveAweme = searchLiveStruct4.getLiveAweme();
                            } else {
                                liveAweme = null;
                            }
                            searchCommonCommodityBar.LIZ(liveAweme, listLIZJ, c874810YDk, LJJJIL(), new ALambdaS958S0100000_21(this, 23), new SearchLiveReplayViewHolder$bindCommodity$6(this));
                            searchCommonCommodityBar.LIZ.setVisibility(0);
                        }
                    }
                }
            }
        }
        Aweme aweme4 = this.k;
        if (aweme4 != null) {
            author = aweme4.getAuthor();
        } else {
            author = null;
        }
        this.L = author;
        C0YGL c0ygl = (C0YGL) this.p.getValue();
        Aweme aweme5 = this.k;
        if (aweme5 != null) {
            author2 = aweme5.getAuthor();
        } else {
            author2 = null;
        }
        c0ygl.LIZ(author2);
        ((C0YGL) this.p.getValue()).LIZLLL(new ACListenerS58S0100000_21(this, 57));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.q, new ACListenerS40S0100000_2(this, 1880));
        Aweme aweme6 = this.k;
        if (aweme6 != null && (author4 = aweme6.getAuthor()) != null && author4.isLive()) {
            Aweme aweme7 = this.k;
            if (C860360XiJ.LIZ && aweme7 != null) {
                LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(aweme7);
                liveLogParamLJFF.LIZ = LJJJIL().LJII;
                liveLogParamLJFF.LIZIZ = "others_photo";
                Aweme aweme8 = this.k;
                if (aweme8 != null && (author10 = aweme8.getAuthor()) != null) {
                    uid3 = author10.getUid();
                } else {
                    uid3 = null;
                }
                liveLogParamLJFF.LIZJ("anchor_id", uid3);
                Aweme aweme9 = this.k;
                if (aweme9 != null && (author9 = aweme9.getAuthor()) != null) {
                    lValueOf3 = Long.valueOf(author9.roomId);
                } else {
                    lValueOf3 = null;
                }
                liveLogParamLJFF.LIZJ("room_id", String.valueOf(lValueOf3));
                Aweme aweme10 = this.k;
                if (aweme10 != null && (author8 = aweme10.getAuthor()) != null) {
                    lValueOf4 = Long.valueOf(author8.roomId);
                } else {
                    lValueOf4 = null;
                }
                liveLogParamLJFF.LIZJ("live_id", String.valueOf(lValueOf4));
                liveLogParamLJFF.LIZJ("enter_from", LJJJIL().LJII);
                liveLogParamLJFF.LIZJ("search_id", LJJJIL().LJIIL);
                liveLogParamLJFF.LIZJ("search_type", LJJJIL().LIZLLL);
                SearchLiveStruct searchLiveStruct5 = this.o;
                if (searchLiveStruct5 != null && (replayAweme2 = searchLiveStruct5.getReplayAweme()) != null) {
                    requestId2 = replayAweme2.getRequestId();
                } else {
                    requestId2 = null;
                }
                liveLogParamLJFF.LIZJ("request_id", requestId2);
                liveLogParamLJFF.LIZJ("search_keyword", LJJJIL().LJFF);
                liveLogParamLJFF.LIZJ("search_params", C2());
                LiveOuterService.LLLLLLIL().LLIIIJ();
                C921650Zyy.LIZ.LIZJ(liveLogParamLJFF);
            } else {
                LivesdkLiveShowMobEvent livesdkLiveShowMobEvent = new LivesdkLiveShowMobEvent();
                livesdkLiveShowMobEvent.LJLJLJ(LJJJIL().LJII);
                livesdkLiveShowMobEvent.LJJJLZIJ("others_photo");
                Aweme aweme11 = this.k;
                if (aweme11 != null && (author7 = aweme11.getAuthor()) != null) {
                    uid2 = author7.getUid();
                } else {
                    uid2 = null;
                }
                livesdkLiveShowMobEvent.LJJJJIZL(uid2);
                Aweme aweme12 = this.k;
                if (aweme12 != null && (author6 = aweme12.getAuthor()) != null) {
                    lValueOf = Long.valueOf(author6.roomId);
                } else {
                    lValueOf = null;
                }
                livesdkLiveShowMobEvent.LJLJLLL(String.valueOf(lValueOf));
                Aweme aweme13 = this.k;
                if (aweme13 != null && (author5 = aweme13.getAuthor()) != null) {
                    lValueOf2 = Long.valueOf(author5.roomId);
                } else {
                    lValueOf2 = null;
                }
                livesdkLiveShowMobEvent.LJJLIIIJJIZ(String.valueOf(lValueOf2));
                Aweme aweme14 = this.k;
                if (aweme14 != null) {
                    roomLIZ = AwemeUtilsKt.LIZ(aweme14);
                } else {
                    roomLIZ = null;
                }
                livesdkLiveShowMobEvent.LJLL(roomLIZ);
                livesdkLiveShowMobEvent.LJJLL(LJJJIL().LJIIL);
                livesdkLiveShowMobEvent.LJLIIIL(LJJJIL().LIZLLL);
                SearchLiveStruct searchLiveStruct6 = this.o;
                if (searchLiveStruct6 != null && (replayAweme = searchLiveStruct6.getReplayAweme()) != null) {
                    requestId = replayAweme.getRequestId();
                } else {
                    requestId = null;
                }
                livesdkLiveShowMobEvent.LJJJI(requestId);
                livesdkLiveShowMobEvent.LJJZ(LJJJIL().LJFF);
                livesdkLiveShowMobEvent.LJJZZIII(C2());
                livesdkLiveShowMobEvent.post();
            }
        }
        SearchVideoView searchVideoViewU2 = u2();
        if (searchVideoViewU2 != null && (mCoverView = searchVideoViewU2.getMCoverView()) != null) {
            mCoverView.setVisibility(0);
        }
        H2();
        this.r.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0YF8
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), UIUtils.dip2Px(GlobalContext.getContext(), 4.0f));
            }
        });
        this.r.setClipToOutline(true);
        Aweme aweme15 = this.k;
        if (aweme15 != null && (video2 = aweme15.getVideo()) != null) {
            cover = video2.getCover();
        } else {
            cover = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
        lightenImageRequestBuilderLoad.into(this.v);
        lightenImageRequestBuilderLoad.display();
        Aweme aweme16 = this.k;
        if (aweme16 != null && (video = aweme16.getVideo()) != null) {
            videoTag = video.getVideoTag();
        } else {
            videoTag = null;
        }
        SmartImageView smartImageView = this.w;
        if (smartImageView != null) {
            smartImageView.setVisibility(8);
        }
        if (videoTag != null) {
            SmartImageView smartImageView2 = this.w;
            if (smartImageView2 != null) {
                smartImageView2.setVisibility(0);
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(videoTag.getIconUrl()));
            lightenImageRequestBuilderLoad2.into(this.w);
            lightenImageRequestBuilderLoad2.display(new DummyImageDisplayListener() { // from class: X.05k1
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                    if (imageInfo != null) {
                        SearchLiveReplayViewHolder searchLiveReplayViewHolder = this.LIZIZ;
                        ViewGroup.LayoutParams layoutParams3 = searchLiveReplayViewHolder.w.getLayoutParams();
                        float width2 = imageInfo.getWidth() / imageInfo.getHeight();
                        if (layoutParams3 != null) {
                            layoutParams3.width = (int) (layoutParams3.height * width2);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchLiveReplayViewHolder.w, layoutParams3);
                    }
                }
            });
        }
        Aweme aweme17 = this.k;
        if (aweme17 != null) {
            title = aweme17.getTitle();
        } else {
            title = null;
        }
        if (TextUtils.isEmpty(title)) {
            this.s.setVisibility(8);
        } else if (C873890Y9w.LIZ(false)) {
            C870560Xyl.LIZJ(this.s, this.k, LJJJIL().LJ, LJJJIL().LJFF, getAdapterPosition(), 9, this.f9546t, UIUtils.dip2Px(getContext(), 24.0f), 1);
        } else {
            MentionTextView mentionTextView = this.s;
            Aweme aweme18 = this.k;
            if (aweme18 != null) {
                title2 = aweme18.getTitle();
            } else {
                title2 = null;
            }
            mentionTextView.setText(title2);
        }
        DmtTextView dmtTextView = this.q;
        if (dmtTextView != null) {
            User user = this.L;
            if (user != null) {
                nickname = user.getNickname();
            } else {
                nickname = null;
            }
            dmtTextView.setText(nickname);
        }
        Aweme aweme19 = this.k;
        SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(LJJJIL());
        searchResultShowMobEventLIZJ.LJJIJIIJI(D2());
        searchResultShowMobEventLIZJ.LJZ("live_replay");
        Aweme aweme20 = this.k;
        if (aweme20 != null) {
            groupId = aweme20.getGroupId();
        } else {
            groupId = null;
        }
        searchResultShowMobEventLIZJ.LJLI(groupId);
        SearchCommodityAwemeExtra searchCommodityAwemeExtra2 = this.x;
        if (searchCommodityAwemeExtra2 != null) {
            productId2 = searchCommodityAwemeExtra2.getProductId();
        } else {
            productId2 = null;
        }
        searchResultShowMobEventLIZJ.LJLLLL(productId2);
        SearchLiveStruct searchLiveStruct7 = this.o;
        if (searchLiveStruct7 != null) {
            numValueOf = Integer.valueOf(searchLiveStruct7.rank);
        } else {
            numValueOf = null;
        }
        searchResultShowMobEventLIZJ.LJJLIIJ(numValueOf);
        searchResultShowMobEventLIZJ.LJLLI("0");
        if (aweme19 != null) {
            aid = aweme19.getAid();
        } else {
            aid = null;
        }
        searchResultShowMobEventLIZJ.LJLI(aid);
        JSONObject jSONObject = this.I;
        if (jSONObject != null) {
            C0YBQ.LIZ(jSONObject, new ALambdaS958S0100000_21(searchResultShowMobEventLIZJ, 26));
        }
        searchResultShowMobEventLIZJ.post();
        LiveReplayMobEvent liveReplayMobEvent = new LiveReplayMobEvent(LJJJIL(), "livesdk_explain_replay_entrance_show");
        liveReplayMobEvent.LJJLIIIJL(LJJJIL().LJIILLIIL);
        liveReplayMobEvent.LJJLIIIJ(LJJJIL().LJIILJJIL);
        liveReplayMobEvent.LJJLL(LJJJIL().LJIIL);
        liveReplayMobEvent.LJJZ(LJJJIL().LJFF);
        Aweme aweme21 = this.k;
        if (aweme21 != null) {
            aid2 = aweme21.getAid();
        } else {
            aid2 = null;
        }
        liveReplayMobEvent.LJJIJIL(aid2);
        Aweme aweme22 = this.k;
        if (aweme22 != null && (author3 = aweme22.getAuthor()) != null) {
            uid = author3.getUid();
        } else {
            uid = null;
        }
        liveReplayMobEvent.LJJJJIZL(uid);
        liveReplayMobEvent.LJJIJIIJI(D2());
        liveReplayMobEvent.LJZ("live_replay");
        Aweme aweme23 = this.k;
        if (aweme23 != null) {
            aid3 = aweme23.getAid();
        } else {
            aid3 = null;
        }
        liveReplayMobEvent.LJLI(aid3);
        SearchCommodityAwemeExtra searchCommodityAwemeExtra3 = this.x;
        if (searchCommodityAwemeExtra3 != null) {
            productId3 = searchCommodityAwemeExtra3.getProductId();
        } else {
            productId3 = null;
        }
        liveReplayMobEvent.LJLLLL(productId3);
        SearchLiveStruct searchLiveStruct8 = this.o;
        if (searchLiveStruct8 != null) {
            numValueOf2 = Integer.valueOf(searchLiveStruct8.rank);
        }
        liveReplayMobEvent.LJJLIIJ(numValueOf2);
        liveReplayMobEvent.LJLLI("0");
        JSONObject jSONObject2 = this.I;
        if (jSONObject2 != null) {
            C0YBQ.LIZ(jSONObject2, new ALambdaS958S0100000_21(liveReplayMobEvent, 27));
        }
        liveReplayMobEvent.post();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLiveReplayViewHolder(View itemView, InterfaceC872300Y3t provider, C0Y11 playVideoObserver, a0 scrollStateManager, final SearchIntermediateViewModel searchIntermediateViewModel) {
        final SearchVideoDataProvider dataProvider;
        super(itemView, provider, playVideoObserver, scrollStateManager);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(playVideoObserver, "playVideoObserver");
        Intrinsics.checkNotNullParameter(scrollStateManager, "scrollStateManager");
        this.n = provider;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 736));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o86);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.q = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zd1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.r = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lwb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.s = (MentionTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o7a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.w = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(this, itemView, 60));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(this, itemView, 61));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(this, itemView, 63));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(this, itemView, 62));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 735));
        this.f9544J = lazy;
        this.M = 1.0f;
        this.N = UIUtils.getScreenWidth(itemView.getContext());
        this.f9545O = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(335));
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        this.v = smartImageView;
        u2().setMCoverView(smartImageView);
        SearchVideoDataProvider dataProvider2 = u2().getDataProvider();
        if (dataProvider2 != null) {
            dataProvider2.p = (InterfaceC871950Y2k) lazy.getValue();
        }
        SearchVideoDataProvider dataProvider3 = u2().getDataProvider();
        if (dataProvider3 != null) {
            C0Y3F[] c0y3fArr = new C0Y3F[1];
            SearchVideoView searchVideoViewU2 = u2();
            if (searchVideoViewU2 != null) {
                dataProvider = searchVideoViewU2.getDataProvider();
            } else {
                dataProvider = null;
            }
            c0y3fArr[0] = new SearchVideoMob(dataProvider, searchIntermediateViewModel) { // from class: X.0Y4x
                public final SearchIntermediateViewModel e;

                @Override // com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob
                public final void LJIIL() {
                }

                public final String LJIILLIIL() {
                    String searchEnterFromPage;
                    NextLiveData<SearchResultParam> nextLiveDataPl1;
                    SearchResultParam value;
                    SearchIntermediateViewModel searchIntermediateViewModel2 = this.e;
                    if (searchIntermediateViewModel2 == null || (nextLiveDataPl1 = searchIntermediateViewModel2.pl1()) == null || (value = nextLiveDataPl1.getValue()) == null || (searchEnterFromPage = value.getSearchEnterFromPage()) == null) {
                        searchEnterFromPage = "";
                    }
                    if (!TextUtils.equals(searchEnterFromPage, "search_order_center_ecom_live_channel")) {
                        return "search_result_live";
                    }
                    return searchEnterFromPage;
                }

                @Override // com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob
                public final void LJIIJJI(boolean z) {
                    ItemMobParam itemMobParam;
                    String str;
                    String str2;
                    String str3;
                    String str4;
                    String aid;
                    String uid;
                    String aid2;
                    String str5;
                    Integer numValueOf;
                    Aweme aweme;
                    Aweme aweme2;
                    User author;
                    Aweme aweme3;
                    SearchVideoDataProvider searchVideoDataProvider = this.a;
                    Map<String, String> map = null;
                    if (searchVideoDataProvider != null) {
                        itemMobParam = searchVideoDataProvider.x;
                    } else {
                        itemMobParam = null;
                    }
                    LiveReplayMobEvent liveReplayMobEvent = new LiveReplayMobEvent(itemMobParam, "search_explain_replay_play");
                    if (itemMobParam != null) {
                        str = itemMobParam.LJIILLIIL;
                    } else {
                        str = null;
                    }
                    liveReplayMobEvent.LJJLIIIJL(str);
                    if (itemMobParam != null) {
                        str2 = itemMobParam.LJIILJJIL;
                    } else {
                        str2 = null;
                    }
                    liveReplayMobEvent.LJJLIIIJ(str2);
                    if (itemMobParam != null) {
                        str3 = itemMobParam.LJIIL;
                    } else {
                        str3 = null;
                    }
                    liveReplayMobEvent.LJJLL(str3);
                    if (itemMobParam != null) {
                        str4 = itemMobParam.LJFF;
                    } else {
                        str4 = null;
                    }
                    liveReplayMobEvent.LJJZ(str4);
                    SearchVideoDataProvider searchVideoDataProvider2 = this.a;
                    if (searchVideoDataProvider2 != null && (aweme3 = searchVideoDataProvider2.d) != null) {
                        aid = aweme3.getAid();
                    } else {
                        aid = null;
                    }
                    liveReplayMobEvent.LJJIJIL(aid);
                    SearchVideoDataProvider searchVideoDataProvider3 = this.a;
                    if (searchVideoDataProvider3 != null && (aweme2 = searchVideoDataProvider3.d) != null && (author = aweme2.getAuthor()) != null) {
                        uid = author.getUid();
                    } else {
                        uid = null;
                    }
                    liveReplayMobEvent.LJJJJIZL(uid);
                    liveReplayMobEvent.LJJIJIIJI(LJIILLIIL());
                    liveReplayMobEvent.LJZ("live_replay");
                    SearchVideoDataProvider searchVideoDataProvider4 = this.a;
                    if (searchVideoDataProvider4 != null && (aweme = searchVideoDataProvider4.d) != null) {
                        aid2 = aweme.getAid();
                    } else {
                        aid2 = null;
                    }
                    liveReplayMobEvent.LJLI(aid2);
                    if (itemMobParam != null) {
                        str5 = itemMobParam.LJJJJJL;
                    } else {
                        str5 = null;
                    }
                    liveReplayMobEvent.LJLLLL(str5);
                    if (itemMobParam != null) {
                        numValueOf = Integer.valueOf(itemMobParam.LJIIZILJ);
                    } else {
                        numValueOf = null;
                    }
                    liveReplayMobEvent.LJJLIIJ(numValueOf);
                    liveReplayMobEvent.LJLLI("0");
                    if (itemMobParam != null) {
                        map = itemMobParam.LJJJIL;
                    }
                    liveReplayMobEvent.appendExtraParams(map);
                    liveReplayMobEvent.post();
                }

                @Override // com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob
                public final void LJIILIIL(long j) {
                    ItemMobParam itemMobParam;
                    String str;
                    String str2;
                    String str3;
                    String str4;
                    String aid;
                    String uid;
                    String aid2;
                    String str5;
                    Integer numValueOf;
                    Aweme aweme;
                    Aweme aweme2;
                    User author;
                    Aweme aweme3;
                    SearchVideoDataProvider searchVideoDataProvider = this.a;
                    Map<String, String> map = null;
                    if (searchVideoDataProvider != null) {
                        itemMobParam = searchVideoDataProvider.x;
                    } else {
                        itemMobParam = null;
                    }
                    LiveReplayMobEvent liveReplayMobEvent = new LiveReplayMobEvent(itemMobParam, "search_explain_replay_duration");
                    if (itemMobParam != null) {
                        str = itemMobParam.LJIILLIIL;
                    } else {
                        str = null;
                    }
                    liveReplayMobEvent.LJJLIIIJL(str);
                    if (itemMobParam != null) {
                        str2 = itemMobParam.LJIILJJIL;
                    } else {
                        str2 = null;
                    }
                    liveReplayMobEvent.LJJLIIIJ(str2);
                    if (itemMobParam != null) {
                        str3 = itemMobParam.LJIIL;
                    } else {
                        str3 = null;
                    }
                    liveReplayMobEvent.LJJLL(str3);
                    if (itemMobParam != null) {
                        str4 = itemMobParam.LJFF;
                    } else {
                        str4 = null;
                    }
                    liveReplayMobEvent.LJJZ(str4);
                    SearchVideoDataProvider searchVideoDataProvider2 = this.a;
                    if (searchVideoDataProvider2 != null && (aweme3 = searchVideoDataProvider2.d) != null) {
                        aid = aweme3.getAid();
                    } else {
                        aid = null;
                    }
                    liveReplayMobEvent.LJJIJIL(aid);
                    SearchVideoDataProvider searchVideoDataProvider3 = this.a;
                    if (searchVideoDataProvider3 != null && (aweme2 = searchVideoDataProvider3.d) != null && (author = aweme2.getAuthor()) != null) {
                        uid = author.getUid();
                    } else {
                        uid = null;
                    }
                    liveReplayMobEvent.LJJJJIZL(uid);
                    liveReplayMobEvent.LJJIJIIJI(LJIILLIIL());
                    liveReplayMobEvent.LJZ("live_replay");
                    SearchVideoDataProvider searchVideoDataProvider4 = this.a;
                    if (searchVideoDataProvider4 != null && (aweme = searchVideoDataProvider4.d) != null) {
                        aid2 = aweme.getAid();
                    } else {
                        aid2 = null;
                    }
                    liveReplayMobEvent.LJLI(aid2);
                    if (itemMobParam != null) {
                        str5 = itemMobParam.LJJJJJL;
                    } else {
                        str5 = null;
                    }
                    liveReplayMobEvent.LJLLLL(str5);
                    if (itemMobParam != null) {
                        numValueOf = Integer.valueOf(itemMobParam.LJIIZILJ);
                    } else {
                        numValueOf = null;
                    }
                    liveReplayMobEvent.LJJLIIJ(numValueOf);
                    liveReplayMobEvent.LJLLI("0");
                    liveReplayMobEvent.LJJJLIIL(j);
                    if (itemMobParam != null) {
                        map = itemMobParam.LJJJIL;
                    }
                    liveReplayMobEvent.appendExtraParams(map);
                    liveReplayMobEvent.post();
                }

                {
                    this.e = searchIntermediateViewModel;
                }
            };
            dataProvider3.LIZ(c0y3fArr);
        }
    }
}
