package com.ss.android.ugc.aweme.commerce.sdk.storeanchor;

import X.C01B3;
import X.C03DA;
import X.C1025120cfr;
import X.C1027220cjF;
import X.C1027860ckH;
import X.C1028830clq;
import X.C1033390ctC;
import X.C1328480kZ9;
import X.C946520ad5;
import X.InterfaceC21562519Ka;
import X.InterfaceC21639419fh;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.commerce.sdk.storeanchor.ECShopStoreAnchorImpl;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStarAtlas;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommerceLabelStruct;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class ECShopStoreAnchorImpl implements IFeedAnchorFrameworkService {
    public static volatile ECShopStoreAnchorImpl a;

    public static ECShopStoreAnchorImpl LIZJ() {
        if (a == null) {
            synchronized (ECShopStoreAnchorImpl.class) {
                if (a == null) {
                    a = new ECShopStoreAnchorImpl();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return AnchorBusinessType.EC_SHOP_STORE_ANCHOR.getTYPE();
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final InterfaceC21639419fh LJIIJ() {
        return new InterfaceC21639419fh() { // from class: X.0cmU
            @Override // X.InterfaceC21639419fh
            public final void LIZLLL(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                Intrinsics.checkNotNullParameter(anchorView, "anchorView");
                Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
                Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
            }

            @Override // X.InterfaceC21639419fh
            public final void LIZJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorInfo) {
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                Intrinsics.checkNotNullParameter(anchorView, "anchorView");
                Intrinsics.checkNotNullParameter(commonAnchorInfo, "commonAnchorInfo");
                Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
                ECShopStoreAnchorImpl eCShopStoreAnchorImpl = this.a;
                Aweme aweme = videoItemParams.getAweme();
                eCShopStoreAnchorImpl.getClass();
                ECShopStoreAnchorImpl.LIZLLL(videoItemParams, commonAnchorInfo, aweme);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap<String, String> LJI(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, QUIModuleBusinessScene qUIModuleBusinessScene) {
        C946520ad5.LIZJ(videoItemParams, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
        return null;
    }

    public static void LIZLLL(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, Aweme aweme) {
        String str;
        if (aweme != null) {
            ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
            C1027860ckH c1027860ckH = new C1027860ckH();
            c1027860ckH.LJI = aweme.getAuthorUid();
            c1027860ckH.LJ = videoItemParams.getEventType();
            c1027860ckH.LJFF = aweme.getAid();
            c1027860ckH.LJJIIJ = "video_cart_tag";
            AnchorTextInfo anchorTextInfo = commonAnchorBasicInfoStruct.subDesc;
            if (anchorTextInfo == null || (str = anchorTextInfo.content) == null) {
                str = "";
            }
            c1027860ckH.LJJIJIL = str;
            iCommerceServiceLIZIZ.logCommerceEvents("product_entrance_show_withdetail", c1027860ckH);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJIIL(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct anchorInfo, QUIModuleBusinessScene mUiModuleBusinessScene) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        if (ABManager.getInstance().getIntValue(true, "ec_shop_store_anchor_new_ui_enable", 31744, 0) == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIJJI(VideoItemParams videoItemParams, View view, QUIModuleBusinessScene qUIModuleBusinessScene, boolean z) {
        C946520ad5.LJII(videoItemParams, view, qUIModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIILIIL(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJIIJJI(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJJ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJIIIIZZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILJJIL(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LIZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILLIIL(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LIZIZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIZILJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LJ(anchorView, videoItemParams, mUiModuleBusinessScene, anchorInfo);
    }

    public static void LJIIIIZZ(View view, Aweme aweme, String str, String str2) throws JSONException {
        Map<String, String> mapLIZIZ;
        String authorUid;
        String extra;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        String groupIdForMob = null;
        if (Intrinsics.areEqual(str, "click_store_entrance")) {
            JSONObject jSONObject = new JSONObject();
            PageFinder pageFinderVia = PageFinder.via(view);
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            Intrinsics.checkNotNull(pageFinderVia);
            for (Map.Entry<String, Object> entry : btmSDK.createReportParams("c70244.d5787", pageFinderVia).entrySet()) {
                jSONObject.putOpt(entry.getKey(), entry.getValue());
            }
            mapLIZIZ = C03DA.LIZIZ(jSONObject);
        } else {
            mapLIZIZ = null;
        }
        ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
        C1027860ckH c1027860ckH = new C1027860ckH();
        c1027860ckH.LJIIJ = "window";
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        c1027860ckH.LJIIIIZZ = authorUid;
        c1027860ckH.LJIIIZ = "video_bind_store";
        c1027860ckH.LJJLIIIJJI = str2;
        c1027860ckH.LJJLIIIJJIZ = UGCMonitor.TYPE_VIDEO;
        if (aweme != null) {
            groupIdForMob = aweme.getGroupIdForMob();
        }
        c1027860ckH.LJFF = groupIdForMob;
        if (mapLIZIZ != null) {
            c1027860ckH.LIZIZ = mapLIZIZ;
        }
        if (aweme != null) {
            try {
                AnchorInfo anchorInfo = aweme.getAnchorInfo();
                if (anchorInfo != null && (extra = anchorInfo.getExtra()) != null && extra.length() > 0 && (jSONObjectOptJSONObject = new JSONArray(extra).optJSONObject(0)) != null && (strOptString = jSONObjectOptJSONObject.optString("anchor_content")) != null) {
                    c1027860ckH.LJI = new JSONObject(strOptString).optString("window_author_id");
                    Map<String, String> mapLIZIZ2 = C03DA.LIZIZ(new JSONObject(strOptString));
                    if (mapLIZIZ2 == null) {
                        mapLIZIZ2 = MapsKt__MapsKt.emptyMap();
                    }
                    Intrinsics.checkNotNullParameter(mapLIZIZ2, "<set-?>");
                    c1027860ckH.LJII = mapLIZIZ2;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sto15.ecs22", "posto1ente", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        iCommerceServiceLIZIZ.logCommerceEvents(str, c1027860ckH);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJFF(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) throws JSONException {
        String aid;
        String authorUid;
        Integer numValueOf;
        String extra;
        JSONObject jSONObjectOptJSONObject;
        String titleTag;
        String title;
        String str;
        Activity activity;
        AwemeStarAtlas starAtlasInfo;
        String starAtlasLogExtra;
        CommerceLabelStruct ecomFriendBoughtLabel;
        AwemeRawAd awemeRawAdLIZIZ;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        Aweme aweme = videoItemParams.getAweme();
        String eventType = videoItemParams.getEventType();
        if (CommonAdDataBaseUtils.LJJJJ(aweme)) {
            C1028830clq.LJFF(aweme);
        }
        ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
        C1027860ckH c1027860ckH = new C1027860ckH();
        c1027860ckH.LJ = eventType;
        OnShowHeightChangeListener onShowHeightChangeListener = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        c1027860ckH.LJFF = aid;
        c1027860ckH.LJJIL = UGCMonitor.TYPE_VIDEO;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        c1027860ckH.LJI = authorUid;
        c1027860ckH.LJJIIJ = "video_cart_tag";
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getFollowStatus());
        } else {
            numValueOf = null;
        }
        c1027860ckH.LJIILLIIL = numValueOf;
        HashMap map = new HashMap();
        map.put("anchor_type", String.valueOf(LIZ()));
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c70244.d5787", Boolean.FALSE);
        btmItemBuilder.withView(anchorView);
        String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
        if (strCreateBtmId != null) {
            map.put("btm_id", strCreateBtmId);
        }
        int adType = 0;
        if (aweme != null) {
            try {
                AnchorInfo anchorInfo4 = aweme.getAnchorInfo();
                if (anchorInfo4 != null && (extra = anchorInfo4.getExtra()) != null && extra.length() > 0 && (jSONObjectOptJSONObject = new JSONArray(extra).optJSONObject(0)) != null) {
                    map.put("resource_id", jSONObjectOptJSONObject.optString("resource_id"));
                    map.put("shop_id", jSONObjectOptJSONObject.optString("shop_id"));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sto15.ecs22", "mancclrea1imp", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        c1027860ckH.LIZLLL = map;
        StringBuilder sb = new StringBuilder();
        if (aweme != null && (anchorInfo3 = aweme.getAnchorInfo()) != null) {
            titleTag = anchorInfo3.getTitleTag();
        } else {
            titleTag = null;
        }
        sb.append(titleTag);
        sb.append('|');
        if (aweme != null && (anchorInfo2 = aweme.getAnchorInfo()) != null) {
            title = anchorInfo2.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        c1027860ckH.LJJIJLIJ = sb.toString();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            adType = awemeRawAdLIZIZ.getAdType();
        }
        c1027860ckH.LJJJJL = String.valueOf(adType);
        String str2 = "";
        if (aweme == null || (ecomFriendBoughtLabel = aweme.getEcomFriendBoughtLabel()) == null || (str = ecomFriendBoughtLabel.labelText) == null) {
            str = "";
        }
        c1027860ckH.LJJJJLI = str;
        c1027860ckH.LJL = String.valueOf(CommonAdDataBaseUtils.LJIIIZ(aweme));
        if (aweme != null && (starAtlasInfo = aweme.getStarAtlasInfo()) != null && (starAtlasLogExtra = starAtlasInfo.getStarAtlasLogExtra()) != null) {
            str2 = starAtlasLogExtra;
        }
        c1027860ckH.LJJJLZIJ = str2;
        iCommerceServiceLIZIZ.logCommerceEvents("product_entrance_click", c1027860ckH);
        LJIIIIZZ(anchorView, aweme, "click_store_entrance", eventType);
        int iLIZ = LIZ();
        Aweme aweme2 = videoItemParams.getAweme();
        String eventType2 = videoItemParams.getEventType();
        Context context = anchorView.getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate = videoItemParams.mContentConsumptionViewHolderDelegate;
        if (contentConsumptionViewHolderDelegate != null) {
            onShowHeightChangeListener = contentConsumptionViewHolderDelegate.getOnShowHeightChangeListener(AFLambdaS403S0000000_44.get$arr$(37));
        }
        C1028830clq.LIZIZ(iLIZ, aweme2, eventType2, activity, anchorView, onShowHeightChangeListener);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJI(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) throws JSONException {
        String groupIdForMob;
        String requestId;
        String aid;
        String authorUid;
        Integer numValueOf;
        String extra;
        JSONObject jSONObjectOptJSONObject;
        String titleTag;
        int adType;
        String str;
        InterfaceC21562519Ka interfaceC21562519Ka;
        C1033390ctC c1033390ctCLLLIIII;
        AwemeStarAtlas starAtlasInfo;
        String starAtlasLogExtra;
        CommerceLabelStruct ecomFriendBoughtLabel;
        AwemeRawAd awemeRawAdLIZIZ;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        String authorUid2;
        String aid2;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        C946520ad5.LJIIIZ(anchorView, videoItemParams, mUiModuleBusinessScene, anchorInfo);
        Aweme aweme = videoItemParams.getAweme();
        String eventType = videoItemParams.getEventType();
        String title = null;
        if (C01B3.LIZ()) {
            PageFinder pageFinderVia = PageFinder.via(anchorView);
            BcmParams bcmParams = new BcmParams();
            if (aweme != null) {
                authorUid2 = aweme.getAuthorUid();
            } else {
                authorUid2 = null;
            }
            bcmParams.put("author_id", authorUid2);
            if (aweme != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            bcmParams.put("group_id", aid2);
            BcmSDK.setPageParams(pageFinderVia, "ecom_sec", bcmParams);
        }
        PageFinder pageFinderVia2 = PageFinder.via(anchorView);
        BcmParams bcmParams2 = new BcmParams();
        if (aweme != null) {
            groupIdForMob = aweme.getGroupIdForMob();
        } else {
            groupIdForMob = null;
        }
        bcmParams2.put("group_id", groupIdForMob);
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        bcmParams2.put("request_id", requestId);
        bcmParams2.put("enter_from", eventType);
        BcmSDK.appendPageParams(pageFinderVia2, "video_guide_mall", bcmParams2);
        ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
        C1027860ckH c1027860ckH = new C1027860ckH();
        c1027860ckH.LJ = eventType;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        c1027860ckH.LJFF = aid;
        c1027860ckH.LJJIL = UGCMonitor.TYPE_VIDEO;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        c1027860ckH.LJI = authorUid;
        c1027860ckH.LJJIIJ = "video_cart_tag";
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getFollowStatus());
        } else {
            numValueOf = null;
        }
        c1027860ckH.LJIILLIIL = numValueOf;
        HashMap map = new HashMap();
        map.put("anchor_type", String.valueOf(LIZ()));
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c70244.d5787", Boolean.FALSE);
        btmItemBuilder.withView(anchorView);
        String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
        if (strCreateBtmId != null) {
            map.put("btm_id", strCreateBtmId);
        }
        if (aweme != null) {
            try {
                AnchorInfo anchorInfo4 = aweme.getAnchorInfo();
                if (anchorInfo4 != null && (extra = anchorInfo4.getExtra()) != null && extra.length() > 0 && (jSONObjectOptJSONObject = new JSONArray(extra).optJSONObject(0)) != null) {
                    map.put("resource_id", jSONObjectOptJSONObject.optString("resource_id"));
                    map.put("shop_id", jSONObjectOptJSONObject.optString("shop_id"));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sto15.ecs22", "mancsrea1imp", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        c1027860ckH.LIZLLL = map;
        StringBuilder sb = new StringBuilder();
        if (aweme != null && (anchorInfo3 = aweme.getAnchorInfo()) != null) {
            titleTag = anchorInfo3.getTitleTag();
        } else {
            titleTag = null;
        }
        sb.append(titleTag);
        sb.append('|');
        if (aweme != null && (anchorInfo2 = aweme.getAnchorInfo()) != null) {
            title = anchorInfo2.getTitle();
        }
        sb.append(title);
        c1027860ckH.LJJIJLIJ = sb.toString();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            adType = awemeRawAdLIZIZ.getAdType();
        } else {
            adType = 0;
        }
        c1027860ckH.LJJJJL = String.valueOf(adType);
        String str2 = "";
        if (aweme == null || (ecomFriendBoughtLabel = aweme.getEcomFriendBoughtLabel()) == null || (str = ecomFriendBoughtLabel.labelText) == null) {
            str = "";
        }
        c1027860ckH.LJJJJLI = str;
        c1027860ckH.LJL = String.valueOf(CommonAdDataBaseUtils.LJIIIZ(aweme));
        if (aweme != null && (starAtlasInfo = aweme.getStarAtlasInfo()) != null && (starAtlasLogExtra = starAtlasInfo.getStarAtlasLogExtra()) != null) {
            str2 = starAtlasLogExtra;
        }
        c1027860ckH.LJJJLZIJ = str2;
        iCommerceServiceLIZIZ.logCommerceEvents("product_entrance_show", c1027860ckH);
        C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
        if (c1025120cfr != null && (interfaceC21562519Ka = (InterfaceC21562519Ka) C1328480kZ9.LIZ(c1025120cfr).getAbility(InterfaceC21562519Ka.class)) != null && (c1033390ctCLLLIIII = interfaceC21562519Ka.LLLIIII()) != null && c1033390ctCLLLIIII.LIZ) {
            LIZLLL(videoItemParams, anchorInfo, aweme);
        }
        LJIIIIZZ(anchorView, aweme, "show_store_entrance", eventType);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LIZIZ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, boolean z) {
        C946520ad5.LJIIJ(videoItemParams, view, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, String str) {
        C946520ad5.LJI(videoItemParams, view, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
        return false;
    }
}
