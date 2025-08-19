package com.ss.android.ugc.aweme.commercialize.live;

import X.AbstractC874830YDm;
import X.C0Y11;
import X.C0Y5X;
import X.C0YBP;
import X.C0YBQ;
import X.C0YEU;
import X.C0YGL;
import X.C860360XiJ;
import X.C905010ZVo;
import X.C921650Zyy;
import X.InterfaceC1362205Er;
import X.InterfaceC872300Y3t;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.commercialize.model.LiveProductCard;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.commercialize.service.ILocalTestService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchLiveStruct;
import com.ss.android.ugc.aweme.discover.ui.live.SearchLiveViewHolderV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.LivesdkLiveShowMobEvent;
import kotlin.jvm.internal.ALambdaS958S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchAdLiveViewHolder extends SearchLiveViewHolderV2 {
    public static final /* synthetic */ int V = 0;
    public final InterfaceC1362205Er U;

    @Override // com.ss.android.ugc.aweme.discover.ui.live.SearchLiveViewHolderV2
    public final void N2() throws JSONException {
        super.N2();
        ((C0YGL) this.q.getValue()).LIZLLL(new ACListenerS40S0100000_2(this, 1680));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.r, new ACListenerS40S0100000_2(this, 1681));
    }

    @Override // X.C0YAG, com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        InterfaceC1362205Er interfaceC1362205Er = this.U;
        if (interfaceC1362205Er != null) {
            interfaceC1362205Er.onViewDetachedFromWindow();
        }
        ILocalTestService iLocalTestService = (ILocalTestService) ServiceManager.get().getService(ILocalTestService.class);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        iLocalTestService.stopAutoSnapShotMonitor(itemView);
    }

    @Override // X.C0YAG, com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        String creativeIdStr;
        String logExtra;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        InterfaceC1362205Er interfaceC1362205Er = this.U;
        if (interfaceC1362205Er != null) {
            interfaceC1362205Er.onViewAttachedToWindow();
        }
        ILocalTestService iLocalTestService = (ILocalTestService) ServiceManager.get().getService(ILocalTestService.class);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        Aweme aweme = this.k;
        if (aweme == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        Aweme aweme2 = this.k;
        if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
            logExtra = awemeRawAdLIZIZ.getLogExtra();
        } else {
            logExtra = null;
        }
        iLocalTestService.startAutoSnapShotMonitor(itemView, creativeIdStr, logExtra, "result_ad", "", "");
    }

    public final void P2(LiveProductCard liveProductCard) {
        String aid;
        Aweme liveAweme;
        Aweme liveAweme2;
        C0YBP c0ybp = this.z;
        if (c0ybp != null) {
            c0ybp.LLLIIIIL();
        }
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        Bundle bundle = new Bundle();
        SearchLiveStruct searchLiveStruct = this.o;
        String groupId = null;
        if (searchLiveStruct != null && (liveAweme2 = searchLiveStruct.getLiveAweme()) != null) {
            aid = liveAweme2.getAid();
        } else {
            aid = null;
        }
        bundle.putString("id", aid);
        bundle.putString("video_from", "from_search_live");
        bundle.putInt("page_type", 9);
        bundle.putString("enter_from", "search_result");
        bundle.putString("search_id", itemMobParamLJJJIL.LJIIL);
        bundle.putString("search_keyword", itemMobParamLJJJIL.LJFF);
        bundle.putInt("search_result_level", 1);
        C0Y5X.LIZ.getClass();
        bundle.putString("search_type", C0YEU.LIZ(9));
        bundle.putString("live_enter_method", "live_cell");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("search_id", LJJJIL().LJIIL);
        SearchLiveStruct searchLiveStruct2 = this.o;
        if (searchLiveStruct2 != null && (liveAweme = searchLiveStruct2.getLiveAweme()) != null) {
            groupId = liveAweme.getGroupId();
        }
        jSONObject.put("search_result_id", groupId);
        bundle.putString("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        C905010ZVo.LIZ(bundle, this.k);
        bundle.putBoolean("click_enter_detail", true);
        if (liveProductCard != null) {
            bundle.putString("product_id", liveProductCard.getProductId());
            bundle.putString("from_click_live_commodity", ProfileManager.VERSION);
            Integer jumpType = liveProductCard.getJumpType();
            if (jumpType != null && jumpType.intValue() == 1) {
                bundle.putString("pop_goods_detail", ProfileManager.VERSION);
                bundle.putString("should_not_show_panel", ProfileManager.VERSION);
            }
        }
        DetailFeedManager detailFeedManager = DetailFeedManager.LIZ;
        FragmentActivity fragmentActivityI2 = i2();
        View view = this.itemView;
        detailFeedManager.getClass();
        DetailFeedManager.LIZ().launchActivityUseScaleAnimForLive(fragmentActivityI2, bundle, view);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.live.SearchLiveViewHolderV2
    public final void F2(Aweme aweme) throws JSONException {
        String enterFromMerge;
        String uid;
        Long lValueOf;
        String requestId;
        String groupId;
        Aweme liveAweme;
        User author;
        User author2;
        AwemeRawAd awemeRawAdLIZIZ;
        String enterFromMerge2;
        String uid2;
        Long lValueOf2;
        Aweme liveAweme2;
        String str = "";
        Room roomLIZ = null;
        requestId = null;
        String requestId2 = null;
        if (C860360XiJ.LIZ && aweme != null) {
            ItemMobParam itemMobParamLJJJIL = LJJJIL();
            LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(aweme);
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null) {
                enterFromMerge2 = awemeRawAdLIZIZ2.getEnterFromMerge();
            } else {
                enterFromMerge2 = null;
            }
            liveLogParamLJFF.LIZ = enterFromMerge2;
            liveLogParamLJFF.LIZIZ = "live_cell";
            User author3 = aweme.getAuthor();
            if (author3 != null) {
                uid2 = author3.getUid();
            } else {
                uid2 = null;
            }
            liveLogParamLJFF.LIZJ("anchor_id", uid2);
            User author4 = aweme.getAuthor();
            if (author4 != null) {
                lValueOf2 = Long.valueOf(author4.roomId);
            } else {
                lValueOf2 = null;
            }
            liveLogParamLJFF.LIZJ("room_id", String.valueOf(lValueOf2));
            liveLogParamLJFF.LIZJ("account_type", "click");
            liveLogParamLJFF.LIZJ("search_keyword", itemMobParamLJJJIL.LJFF);
            liveLogParamLJFF.LJ = "click";
            liveLogParamLJFF.LIZJ("search_id", itemMobParamLJJJIL.LJIIL);
            liveLogParamLJFF.LIZJ("search_type", itemMobParamLJJJIL.LIZLLL);
            SearchLiveStruct searchLiveStruct = this.o;
            if (searchLiveStruct != null && (liveAweme2 = searchLiveStruct.getLiveAweme()) != null) {
                requestId2 = liveAweme2.getRequestId();
            }
            liveLogParamLJFF.LIZJ("request_id", requestId2);
            JSONObject jSONObject = new JSONObject();
            String str2 = itemMobParamLJJJIL.LJIIL;
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("search_id", str2);
            String groupId2 = aweme.getGroupId();
            if (groupId2 != null) {
                str = groupId2;
            }
            jSONObject.put("search_result_id", str);
            liveLogParamLJFF.LIZJ("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            liveLogParamLJFF.LIZJ("IESLiveEffectAdTrackExtraServiceKey", CommonAdDataBaseUtils.LJIL(aweme));
            liveLogParamLJFF.LIZJ("is_other_channel", CommonAdDataBaseUtils.LJJIIZ(aweme));
            JSONObject jSONObject2 = this.S;
            if (jSONObject2 != null) {
                C0YBQ.LIZ(jSONObject2, new ALambdaS958S0100000_21(liveLogParamLJFF, 2));
            }
            LiveOuterService.LLLLLLIL().LLIIIJ();
            C921650Zyy.LIZ.LIZJ(liveLogParamLJFF);
            return;
        }
        LivesdkLiveShowMobEvent livesdkLiveShowMobEvent = new LivesdkLiveShowMobEvent();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            enterFromMerge = awemeRawAdLIZIZ.getEnterFromMerge();
        } else {
            enterFromMerge = null;
        }
        livesdkLiveShowMobEvent.LJLJLJ(enterFromMerge);
        livesdkLiveShowMobEvent.LJJJLZIJ("live_cell");
        livesdkLiveShowMobEvent.LJJZ(LJJJIL().LJFF);
        if (aweme != null && (author2 = aweme.getAuthor()) != null) {
            uid = author2.getUid();
        } else {
            uid = null;
        }
        livesdkLiveShowMobEvent.LJJJJIZL(uid);
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            lValueOf = Long.valueOf(author.roomId);
        } else {
            lValueOf = null;
        }
        livesdkLiveShowMobEvent.LJLJLLL(String.valueOf(lValueOf));
        livesdkLiveShowMobEvent.LJLJL();
        livesdkLiveShowMobEvent.LJJJJI("click");
        livesdkLiveShowMobEvent.LJJLL(LJJJIL().LJIIL);
        livesdkLiveShowMobEvent.LJLIIIL(LJJJIL().LIZLLL);
        SearchLiveStruct searchLiveStruct2 = this.o;
        if (searchLiveStruct2 != null && (liveAweme = searchLiveStruct2.getLiveAweme()) != null) {
            requestId = liveAweme.getRequestId();
        } else {
            requestId = null;
        }
        livesdkLiveShowMobEvent.LJJJI(requestId);
        livesdkLiveShowMobEvent.LJJI("IESLiveEffectAdTrackExtraServiceKey", CommonAdDataBaseUtils.LJIL(aweme));
        Intrinsics.checkNotNull(livesdkLiveShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.SearchLiveMobEvent");
        livesdkLiveShowMobEvent.LJJI("is_other_channel", CommonAdDataBaseUtils.LJJIIZ(aweme));
        Intrinsics.checkNotNull(livesdkLiveShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.SearchLiveMobEvent");
        if (aweme != null) {
            roomLIZ = AwemeUtilsKt.LIZ(aweme);
        }
        livesdkLiveShowMobEvent.LJLL(roomLIZ);
        JSONObject jSONObject3 = new JSONObject();
        String str3 = LJJJIL().LJIIL;
        if (str3 == null) {
            str3 = "";
        }
        jSONObject3.put("search_id", str3);
        if (aweme != null && (groupId = aweme.getGroupId()) != null) {
            str = groupId;
        }
        jSONObject3.put("search_result_id", str);
        livesdkLiveShowMobEvent.LJJZZIII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
        JSONObject jSONObject4 = this.S;
        if (jSONObject4 != null) {
            C0YBQ.LIZ(jSONObject4, new ALambdaS958S0100000_21(livesdkLiveShowMobEvent, 3));
        }
        livesdkLiveShowMobEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.live.SearchLiveViewHolderV2, X.C0YJ0
    public final void f1(SearchLiveStruct searchLiveStruct, String str) throws JSONException, NumberFormatException {
        Aweme liveAweme;
        super.f1(searchLiveStruct, str);
        if (searchLiveStruct != null && (liveAweme = searchLiveStruct.getLiveAweme()) != null) {
            InterfaceC1362205Er interfaceC1362205Er = this.U;
            if (interfaceC1362205Er != null) {
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                interfaceC1362205Er.LJFF(itemView, liveAweme);
            }
            InterfaceC1362205Er interfaceC1362205Er2 = this.U;
            if (interfaceC1362205Er2 != null) {
                View itemView2 = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                interfaceC1362205Er2.LIZJ(itemView2, liveAweme);
            }
            InterfaceC1362205Er interfaceC1362205Er3 = this.U;
            if (interfaceC1362205Er3 != null) {
                interfaceC1362205Er3.LIZLLL(new ACListenerS16S0200000_2(liveAweme, this, 392));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAdLiveViewHolder(View itemView, InterfaceC872300Y3t provider, C0Y11 playVideoObserver, a0 scrollStateManager, SearchIntermediateViewModel searchIntermediateViewModel) {
        super(itemView, provider, playVideoObserver, scrollStateManager, searchIntermediateViewModel);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(playVideoObserver, "playVideoObserver");
        Intrinsics.checkNotNullParameter(scrollStateManager, "scrollStateManager");
        this.U = CommercialFlowFeedService.LIZ().LJIL();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS40S0100000_2(this, 1679));
        w2().getDataProvider().o = new AbstractC874830YDm() { // from class: X.0YFf
            @Override // X.AbstractC874830YDm, X.InterfaceC909250Zey
            public final void LIZJ() {
                this.a.Q = false;
            }

            @Override // X.AbstractC874830YDm, X.InterfaceC909250Zey
            public final void onFinish() {
                this.a.I2();
                InterfaceC1362205Er interfaceC1362205Er = this.a.U;
                if (interfaceC1362205Er != null) {
                    interfaceC1362205Er.LIZIZ();
                }
            }

            @Override // X.AbstractC874830YDm, X.InterfaceC909250Zey
            public final void onPause() {
                InterfaceC1362205Er interfaceC1362205Er = this.a.U;
                if (interfaceC1362205Er != null) {
                    interfaceC1362205Er.LIZIZ();
                }
            }

            @Override // X.AbstractC874830YDm, X.InterfaceC909250Zey
            public final void onPlaying() {
                InterfaceC1362205Er interfaceC1362205Er = this.a.U;
                if (interfaceC1362205Er != null) {
                    interfaceC1362205Er.LJI();
                }
            }
        };
    }
}
