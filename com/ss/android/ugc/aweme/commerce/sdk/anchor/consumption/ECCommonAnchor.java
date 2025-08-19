package com.ss.android.ugc.aweme.commerce.sdk.anchor.consumption;

import X.C01B3;
import X.C03DA;
import X.C1027220cjF;
import X.C1027860ckH;
import X.C1028830clq;
import X.C1029250cmW;
import X.C1029260cmX;
import X.C1029270cmY;
import X.C1029280cmZ;
import X.C1029290cma;
import X.C1029300cmb;
import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionManager;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.consumption.ECCommonAnchor;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.commerce.service.models.ShopTitleStyle;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStarAtlas;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.CommerceLabelStruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class ECCommonAnchor extends BaseFeedsAnchor {
    public final OnShowHeightChangeListener A;
    public final DmtTextView B;
    public final View C;
    public C1029290cma D;
    public final Activity x;
    public final String y;
    public final int z;

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJ() {
        super.LJ();
        LJJIFFI(this.l);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LIZLLL() {
        Aweme aweme;
        Video video;
        int iLIZ;
        C1029300cmb c1029300cmbLIZIZ;
        List<String> listLIZIZ;
        super.LIZLLL();
        C1029290cma c1029290cma = this.D;
        if (c1029290cma != null && c1029290cma.LIZJ() == ShopTitleStyle.ShopTitleStyleSubTitle.ordinal()) {
            C1029290cma c1029290cma2 = this.D;
            if ((c1029290cma2 != null && (c1029300cmbLIZIZ = c1029290cma2.LIZIZ()) != null && (listLIZIZ = c1029300cmbLIZIZ.LIZIZ()) != null && listLIZIZ.isEmpty()) || (aweme = this.l) == null || (video = aweme.getVideo()) == null) {
                return;
            }
            int duration = video.getDuration();
            C1029290cma c1029290cma3 = this.D;
            if (c1029290cma3 == null || (iLIZ = (int) c1029290cma3.LIZ(duration)) <= 0) {
                return;
            }
            registerTask(duration, new Runnable() { // from class: X.0cmV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    C1029300cmb c1029300cmbLIZIZ2;
                    List<String> listLIZIZ2;
                    ECCommonAnchor eCCommonAnchor = this.a;
                    ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(eCCommonAnchor.a, R.id.t5__res_0x7f0a8427);
                    QUIModuleBusinessScene qUIModuleBusinessScene = eCCommonAnchor.v;
                    if (qUIModuleBusinessScene != QUIModuleBusinessScene.FEED_LAYER_MASK && qUIModuleBusinessScene != QUIModuleBusinessScene.FEED_PLAYER_CTRL) {
                        AutoTransition autoTransition = new AutoTransition();
                        autoTransition.excludeTarget((View) eCCommonAnchor.j, true);
                        autoTransition.setDuration(300L);
                        TransitionManager.beginDelayedTransition(viewGroup, autoTransition);
                        ViewGroup viewGroup2 = eCCommonAnchor.j;
                        viewGroup2.setVisibility(0);
                        View view = eCCommonAnchor.C;
                        if (view != null) {
                            view.setVisibility(8);
                        }
                        viewGroup2.setAlpha(0.0f);
                        viewGroup2.animate().alpha(1.0f).setDuration(300L);
                    }
                    ECCommonAnchor eCCommonAnchor2 = this.a;
                    Aweme aweme2 = eCCommonAnchor2.l;
                    eCCommonAnchor2.getClass();
                    if (aweme2 != null) {
                        ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
                        C1027860ckH c1027860ckH = new C1027860ckH();
                        c1027860ckH.LJI = aweme2.getAuthorUid();
                        c1027860ckH.LJ = eCCommonAnchor2.y;
                        c1027860ckH.LJFF = aweme2.getAid();
                        c1027860ckH.LJJIIJ = "video_cart_tag";
                        C1029290cma c1029290cma4 = eCCommonAnchor2.D;
                        if (c1029290cma4 == null || (c1029300cmbLIZIZ2 = c1029290cma4.LIZIZ()) == null || (listLIZIZ2 = c1029300cmbLIZIZ2.LIZIZ()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ2)) == null) {
                            str = "";
                        }
                        c1027860ckH.LJJIJIL = str;
                        iCommerceServiceLIZIZ.logCommerceEvents("product_entrance_show_withdetail", c1027860ckH);
                    }
                }
            }, Integer.valueOf(iLIZ), Boolean.FALSE);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void LJJ() throws JSONException {
        String groupIdForMob;
        String requestId;
        String strOptString;
        String authorUid;
        String aid;
        String requestId2;
        String title;
        String string;
        int adType;
        String authorUid2;
        String groupIdForMob2;
        String title2;
        String titleTag;
        String requestId3;
        String string2;
        int adType2;
        String aid2;
        String authorUid3;
        Integer numValueOf;
        String titleTag2;
        String title3;
        String str;
        String starAtlasLogExtra;
        AwemeStarAtlas starAtlasInfo;
        AnchorInfo anchorInfo;
        CommerceLabelStruct ecomFriendBoughtLabel;
        AwemeRawAd awemeRawAdLIZIZ;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        AnchorInfo anchorInfo4;
        String extra;
        JSONObject jSONObjectOptJSONObject;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        Long creativeId;
        AnchorInfo anchorInfo5;
        AnchorInfo anchorInfo6;
        AwemeRawAd awemeRawAdLIZIZ4;
        AwemeRawAd awemeRawAdLIZIZ5;
        Long creativeId2;
        AnchorInfo anchorInfo7;
        Aweme aweme;
        AnchorInfo anchorInfo8;
        String extra2;
        JSONObject jSONObjectOptJSONObject2;
        String aid3;
        String authorUid4;
        Integer numValueOf2;
        String titleTag3;
        String title4;
        String str2;
        String starAtlasLogExtra2;
        AwemeStarAtlas starAtlasInfo2;
        CommerceLabelStruct ecomFriendBoughtLabel2;
        AwemeRawAd awemeRawAdLIZIZ6;
        AnchorInfo anchorInfo9;
        AnchorInfo anchorInfo10;
        AnchorInfo anchorInfo11;
        String extra3;
        JSONObject jSONObjectOptJSONObject3;
        String aid4;
        String authorUid5;
        String authorUid6;
        String aid5;
        if (C01B3.LIZ()) {
            PageFinder pageFinderVia = PageFinder.via((View) this.a);
            BcmParams bcmParams = new BcmParams();
            Aweme aweme2 = this.l;
            if (aweme2 != null) {
                authorUid6 = aweme2.getAuthorUid();
            } else {
                authorUid6 = null;
            }
            bcmParams.put("author_id", authorUid6);
            Aweme aweme3 = this.l;
            if (aweme3 != null) {
                aid5 = aweme3.getAid();
            } else {
                aid5 = null;
            }
            bcmParams.put("group_id", aid5);
            BcmSDK.setPageParams(pageFinderVia, "ecom_sec", bcmParams);
        }
        PageFinder pageFinderVia2 = PageFinder.via((View) this.a);
        BcmParams bcmParams2 = new BcmParams();
        Aweme aweme4 = this.l;
        if (aweme4 != null) {
            groupIdForMob = aweme4.getGroupIdForMob();
        } else {
            groupIdForMob = null;
        }
        bcmParams2.put("group_id", groupIdForMob);
        Aweme aweme5 = this.l;
        if (aweme5 != null) {
            requestId = aweme5.getRequestId();
        } else {
            requestId = null;
        }
        bcmParams2.put("request_id", requestId);
        bcmParams2.put("enter_from", this.y);
        BcmSDK.appendPageParams(pageFinderVia2, "video_guide_mall", bcmParams2);
        if (this.z == AnchorBusinessType.AR_ANCHOR.getTYPE()) {
            ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
            C1027860ckH c1027860ckH = new C1027860ckH();
            c1027860ckH.LJ = this.y;
            Aweme aweme6 = this.l;
            if (aweme6 != null) {
                aid4 = aweme6.getAid();
            } else {
                aid4 = null;
            }
            c1027860ckH.LJFF = aid4;
            c1027860ckH.LJJIL = UGCMonitor.TYPE_VIDEO;
            Aweme aweme7 = this.l;
            if (aweme7 != null) {
                authorUid5 = aweme7.getAuthorUid();
            } else {
                authorUid5 = null;
            }
            c1027860ckH.LJI = authorUid5;
            c1027860ckH.LJJIZ = "video_tag";
            iCommerceServiceLIZIZ.logCommerceEvents("ar_model_entrance_show", c1027860ckH);
            return;
        }
        int adType3 = 0;
        if (this.z == AnchorBusinessType.EC_BOOK_ANCHOR.getTYPE()) {
            try {
                aweme = this.l;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.con16.ecc", "mancsrea1imp", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (aweme != null && (anchorInfo8 = aweme.getAnchorInfo()) != null && (extra2 = anchorInfo8.getExtra()) != null && extra2.length() > 0 && (jSONObjectOptJSONObject2 = new JSONArray(extra2).optJSONObject(0)) != null) {
                strOptString = jSONObjectOptJSONObject2.optString("book_list_id");
            } else {
                strOptString = null;
            }
            C1029260cmX c1029260cmX = new C1029260cmX();
            Aweme aweme8 = this.l;
            if (aweme8 != null) {
                authorUid = aweme8.getAuthorUid();
            } else {
                authorUid = null;
            }
            c1029260cmX.LJFF = authorUid;
            Aweme aweme9 = this.l;
            if (aweme9 != null) {
                aid = aweme9.getAid();
            } else {
                aid = null;
            }
            c1029260cmX.LJ = aid;
            c1029260cmX.LJI = this.y;
            Aweme aweme10 = this.l;
            if (aweme10 != null) {
                requestId2 = aweme10.getRequestId();
            } else {
                requestId2 = null;
            }
            c1029260cmX.LJII = requestId2;
            c1029260cmX.LJIIJJI = strOptString;
            Aweme aweme11 = this.l;
            if (aweme11 != null && (anchorInfo7 = aweme11.getAnchorInfo()) != null) {
                title = anchorInfo7.getTitle();
            } else {
                title = null;
            }
            c1029260cmX.LJIIJ = title;
            c1029260cmX.LJIIL = "101";
            Aweme aweme12 = this.l;
            if (aweme12 != null && (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme12)) != null && (creativeId2 = awemeRawAdLIZIZ5.getCreativeId()) != null) {
                string = creativeId2.toString();
            } else {
                string = null;
            }
            c1029260cmX.LJIIIIZZ = string;
            Aweme aweme13 = this.l;
            if (aweme13 != null && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme13)) != null) {
                adType = awemeRawAdLIZIZ4.getAdType();
            } else {
                adType = 0;
            }
            c1029260cmX.LJIIIZ = String.valueOf(adType);
            c1029260cmX.LJI();
            C1029280cmZ c1029280cmZ = new C1029280cmZ();
            Aweme aweme14 = this.l;
            if (aweme14 != null) {
                authorUid2 = aweme14.getAuthorUid();
            } else {
                authorUid2 = null;
            }
            c1029280cmZ.LJFF = authorUid2;
            c1029280cmZ.LJ = AccountProxyService.userService().getCurUserId();
            c1029280cmZ.LJI = this.y;
            Aweme aweme15 = this.l;
            if (aweme15 != null) {
                groupIdForMob2 = aweme15.getGroupIdForMob();
            } else {
                groupIdForMob2 = null;
            }
            c1029280cmZ.LJII = groupIdForMob2;
            Aweme aweme16 = this.l;
            if (aweme16 != null && (anchorInfo6 = aweme16.getAnchorInfo()) != null) {
                title2 = anchorInfo6.getTitle();
            } else {
                title2 = null;
            }
            c1029280cmZ.LJIIIIZZ = title2;
            Aweme aweme17 = this.l;
            if (aweme17 != null && (anchorInfo5 = aweme17.getAnchorInfo()) != null) {
                titleTag = anchorInfo5.getTitleTag();
            } else {
                titleTag = null;
            }
            c1029280cmZ.LJIIIZ = titleTag;
            c1029280cmZ.LJIIJ = "book_list";
            Aweme aweme18 = this.l;
            if (aweme18 != null) {
                requestId3 = aweme18.getRequestId();
            } else {
                requestId3 = null;
            }
            c1029280cmZ.LJIIJJI = requestId3;
            Aweme aweme19 = this.l;
            if (aweme19 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme19)) != null && (creativeId = awemeRawAdLIZIZ3.getCreativeId()) != null) {
                string2 = creativeId.toString();
            } else {
                string2 = null;
            }
            c1029280cmZ.LJIIL = string2;
            Aweme aweme20 = this.l;
            if (aweme20 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme20)) != null) {
                adType2 = awemeRawAdLIZIZ2.getAdType();
            } else {
                adType2 = 0;
            }
            c1029280cmZ.LJIILIIL = String.valueOf(adType2);
            c1029280cmZ.LJI();
            ICommerceService iCommerceServiceLIZIZ2 = C1027220cjF.LIZIZ();
            C1027860ckH c1027860ckH2 = new C1027860ckH();
            c1027860ckH2.LJ = this.y;
            Aweme aweme21 = this.l;
            if (aweme21 != null) {
                aid2 = aweme21.getAid();
            } else {
                aid2 = null;
            }
            c1027860ckH2.LJFF = aid2;
            c1027860ckH2.LJJIL = UGCMonitor.TYPE_VIDEO;
            Aweme aweme22 = this.l;
            if (aweme22 != null) {
                authorUid3 = aweme22.getAuthorUid();
            } else {
                authorUid3 = null;
            }
            c1027860ckH2.LJI = authorUid3;
            c1027860ckH2.LJJIIJ = "video_cart_tag";
            Aweme aweme23 = this.l;
            if (aweme23 != null) {
                numValueOf = Integer.valueOf(aweme23.getFollowStatus());
            } else {
                numValueOf = null;
            }
            c1027860ckH2.LJIILLIIL = numValueOf;
            HashMap map = new HashMap();
            map.put("anchor_type", String.valueOf(this.z));
            String strLJJI = LJJI(false);
            if (strLJJI != null) {
                map.put("btm_id", strLJJI);
            }
            try {
                Aweme aweme24 = this.l;
                if (aweme24 != null && (anchorInfo4 = aweme24.getAnchorInfo()) != null && (extra = anchorInfo4.getExtra()) != null && extra.length() > 0 && (jSONObjectOptJSONObject = new JSONArray(extra).optJSONObject(0)) != null) {
                    map.put("resource_id", jSONObjectOptJSONObject.optString("resource_id"));
                    map.put("shop_id", jSONObjectOptJSONObject.optString("shop_id"));
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.an.con16.ecc", "mancsrea1imp", "java/lang/Exception", ProfileManager.VERSION);
            }
            c1027860ckH2.LIZLLL = map;
            StringBuilder sb = new StringBuilder();
            Aweme aweme25 = this.l;
            if (aweme25 != null && (anchorInfo3 = aweme25.getAnchorInfo()) != null) {
                titleTag2 = anchorInfo3.getTitleTag();
            } else {
                titleTag2 = null;
            }
            sb.append(titleTag2);
            sb.append('|');
            Aweme aweme26 = this.l;
            if (aweme26 != null && (anchorInfo2 = aweme26.getAnchorInfo()) != null) {
                title3 = anchorInfo2.getTitle();
            } else {
                title3 = null;
            }
            sb.append(title3);
            c1027860ckH2.LJJIJLIJ = sb.toString();
            Aweme aweme27 = this.l;
            if (aweme27 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme27)) != null) {
                adType3 = awemeRawAdLIZIZ.getAdType();
            }
            c1027860ckH2.LJJJJL = String.valueOf(adType3);
            Aweme aweme28 = this.l;
            if (aweme28 == null || (ecomFriendBoughtLabel = aweme28.getEcomFriendBoughtLabel()) == null || (str = ecomFriendBoughtLabel.labelText) == null) {
                str = "";
            }
            c1027860ckH2.LJJJJLI = str;
            Aweme aweme29 = this.l;
            if (aweme29 != null && (anchorInfo = aweme29.getAnchorInfo()) != null) {
                anchorInfo.getTitle();
            }
            c1027860ckH2.LJL = String.valueOf(CommonAdDataBaseUtils.LJIIIZ(this.l));
            Aweme aweme30 = this.l;
            if (aweme30 == null || (starAtlasInfo = aweme30.getStarAtlasInfo()) == null || (starAtlasLogExtra = starAtlasInfo.getStarAtlasLogExtra()) == null) {
                starAtlasLogExtra = "";
            }
            c1027860ckH2.LJJJLZIJ = starAtlasLogExtra;
            iCommerceServiceLIZIZ2.logCommerceEvents("product_entrance_show", c1027860ckH2);
            return;
        }
        ICommerceService iCommerceServiceLIZIZ3 = C1027220cjF.LIZIZ();
        C1027860ckH c1027860ckH3 = new C1027860ckH();
        c1027860ckH3.LJ = this.y;
        Aweme aweme31 = this.l;
        if (aweme31 != null) {
            aid3 = aweme31.getAid();
        } else {
            aid3 = null;
        }
        c1027860ckH3.LJFF = aid3;
        c1027860ckH3.LJJIL = UGCMonitor.TYPE_VIDEO;
        Aweme aweme32 = this.l;
        if (aweme32 != null) {
            authorUid4 = aweme32.getAuthorUid();
        } else {
            authorUid4 = null;
        }
        c1027860ckH3.LJI = authorUid4;
        c1027860ckH3.LJJIIJ = "video_cart_tag";
        Aweme aweme33 = this.l;
        if (aweme33 != null) {
            numValueOf2 = Integer.valueOf(aweme33.getFollowStatus());
        } else {
            numValueOf2 = null;
        }
        c1027860ckH3.LJIILLIIL = numValueOf2;
        HashMap map2 = new HashMap();
        map2.put("anchor_type", String.valueOf(this.z));
        String strLJJI2 = LJJI(false);
        if (strLJJI2 != null) {
            map2.put("btm_id", strLJJI2);
        }
        try {
            Aweme aweme34 = this.l;
            if (aweme34 != null && (anchorInfo11 = aweme34.getAnchorInfo()) != null && (extra3 = anchorInfo11.getExtra()) != null && extra3.length() > 0 && (jSONObjectOptJSONObject3 = new JSONArray(extra3).optJSONObject(0)) != null) {
                map2.put("resource_id", jSONObjectOptJSONObject3.optString("resource_id"));
                map2.put("shop_id", jSONObjectOptJSONObject3.optString("shop_id"));
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.an.con16.ecc", "mancsrea1imp", "java/lang/Exception", ProfileManager.VERSION);
        }
        c1027860ckH3.LIZLLL = map2;
        StringBuilder sb2 = new StringBuilder();
        Aweme aweme35 = this.l;
        if (aweme35 != null && (anchorInfo10 = aweme35.getAnchorInfo()) != null) {
            titleTag3 = anchorInfo10.getTitleTag();
        } else {
            titleTag3 = null;
        }
        sb2.append(titleTag3);
        sb2.append('|');
        Aweme aweme36 = this.l;
        if (aweme36 != null && (anchorInfo9 = aweme36.getAnchorInfo()) != null) {
            title4 = anchorInfo9.getTitle();
        } else {
            title4 = null;
        }
        sb2.append(title4);
        c1027860ckH3.LJJIJLIJ = sb2.toString();
        Aweme aweme37 = this.l;
        if (aweme37 != null && (awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(aweme37)) != null) {
            adType3 = awemeRawAdLIZIZ6.getAdType();
        }
        c1027860ckH3.LJJJJL = String.valueOf(adType3);
        Aweme aweme38 = this.l;
        if (aweme38 == null || (ecomFriendBoughtLabel2 = aweme38.getEcomFriendBoughtLabel()) == null || (str2 = ecomFriendBoughtLabel2.labelText) == null) {
            str2 = "";
        }
        c1027860ckH3.LJJJJLI = str2;
        c1027860ckH3.LJL = String.valueOf(CommonAdDataBaseUtils.LJIIIZ(this.l));
        Aweme aweme39 = this.l;
        if (aweme39 == null || (starAtlasInfo2 = aweme39.getStarAtlasInfo()) == null || (starAtlasLogExtra2 = starAtlasInfo2.getStarAtlasLogExtra()) == null) {
            starAtlasLogExtra2 = "";
        }
        c1027860ckH3.LJJJLZIJ = starAtlasLogExtra2;
        iCommerceServiceLIZIZ3.logCommerceEvents("product_entrance_show", c1027860ckH3);
        LJJII("show_store_entrance");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onClick(View view) throws JSONException {
        super.onClick(view);
        C1028830clq.LIZIZ(this.z, this.l, this.y, this.x, this.a, this.A);
    }

    public final void LJJIFFI(Aweme aweme) {
        String str;
        C1029300cmb c1029300cmbLIZIZ;
        List<String> listLIZIZ;
        C1029290cma c1029290cma = this.D;
        if (c1029290cma != null && c1029290cma.LIZJ() == ShopTitleStyle.ShopTitleStyleSubTitle.ordinal()) {
            this.j.setVisibility(8);
            DmtTextView dmtTextView = this.B;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
            }
            DmtTextView dmtTextView2 = this.B;
            if (dmtTextView2 != null) {
                C1029290cma c1029290cma2 = this.D;
                if (c1029290cma2 != null && (c1029300cmbLIZIZ = c1029290cma2.LIZIZ()) != null && (listLIZIZ = c1029300cmbLIZIZ.LIZIZ()) != null) {
                    str = (String) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, 0);
                } else {
                    str = null;
                }
                dmtTextView2.setText(str);
            }
        }
    }

    public final String LJJI(boolean z) {
        String str;
        int i = this.z;
        if (i == AnchorBusinessType.EC_MALL_ANCHOR.getTYPE()) {
            str = "c70244.d1712";
        } else if (i == AnchorBusinessType.EC_STORE_ANCHOR.getTYPE()) {
            str = "c70244.d5686";
        } else if (i == AnchorBusinessType.EC_SHOP_STORE_ANCHOR.getTYPE()) {
            str = "c70244.d5787";
        } else if (i == AnchorBusinessType.EC_BOOK_ANCHOR.getTYPE()) {
            str = "c70244.d61962";
        } else if (i == AnchorBusinessType.EC_SEARCH_ANCHOR.getTYPE()) {
            str = "";
        } else {
            return null;
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(str, Boolean.FALSE);
        btmItemBuilder.withView(this.a);
        return btmSDK.createBtmId(btmItemBuilder.build());
    }

    public final void LJJII(String str) throws JSONException {
        Map<String, String> mapLIZIZ;
        String authorUid;
        AnchorInfo anchorInfo;
        String extra;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        String authorUid2;
        String authorUid3;
        AnchorInfo anchorInfo2;
        String extra2;
        JSONObject jSONObjectOptJSONObject2;
        String str2;
        String groupIdForMob = null;
        if (Intrinsics.areEqual(str, "click_store_entrance")) {
            JSONObject jSONObject = new JSONObject();
            PageFinder pageFinderVia = PageFinder.via((View) this.a);
            if (this.z == AnchorBusinessType.EC_STORE_ANCHOR.getTYPE()) {
                str2 = "c70244.d5686";
            } else {
                if (this.z == AnchorBusinessType.EC_SHOP_STORE_ANCHOR.getTYPE()) {
                    str2 = "c70244.d5787";
                }
                mapLIZIZ = null;
            }
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            Intrinsics.checkNotNull(pageFinderVia);
            for (Map.Entry<String, Object> entry : btmSDK.createReportParams(str2, pageFinderVia).entrySet()) {
                jSONObject.putOpt(entry.getKey(), entry.getValue());
            }
            mapLIZIZ = C03DA.LIZIZ(jSONObject);
        } else {
            mapLIZIZ = null;
        }
        if (this.z == AnchorBusinessType.EC_STORE_ANCHOR.getTYPE()) {
            ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
            C1027860ckH c1027860ckH = new C1027860ckH();
            c1027860ckH.LJIIJ = "shop";
            Aweme aweme = this.l;
            if (aweme != null) {
                authorUid2 = aweme.getAuthorUid();
            } else {
                authorUid2 = null;
            }
            c1027860ckH.LJI = authorUid2;
            Aweme aweme2 = this.l;
            if (aweme2 != null) {
                authorUid3 = aweme2.getAuthorUid();
            } else {
                authorUid3 = null;
            }
            c1027860ckH.LJIIIIZZ = authorUid3;
            try {
                Aweme aweme3 = this.l;
                if (aweme3 != null && (anchorInfo2 = aweme3.getAnchorInfo()) != null && (extra2 = anchorInfo2.getExtra()) != null && extra2.length() > 0 && (jSONObjectOptJSONObject2 = new JSONArray(extra2).optJSONObject(0)) != null) {
                    c1027860ckH.LJJLIIIJILLIZJL = jSONObjectOptJSONObject2.optString("shop_id");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.con16.ecc", "posto1ente", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (mapLIZIZ != null) {
                c1027860ckH.LIZIZ = mapLIZIZ;
            }
            c1027860ckH.LJIIIZ = "video_bind_store";
            c1027860ckH.LJJLIIIJJI = this.y;
            c1027860ckH.LJJLIIIJJIZ = UGCMonitor.TYPE_VIDEO;
            Aweme aweme4 = this.l;
            if (aweme4 != null) {
                groupIdForMob = aweme4.getGroupIdForMob();
            }
            c1027860ckH.LJFF = groupIdForMob;
            iCommerceServiceLIZIZ.logCommerceEvents(str, c1027860ckH);
            return;
        }
        if (this.z == AnchorBusinessType.EC_SHOP_STORE_ANCHOR.getTYPE()) {
            ICommerceService iCommerceServiceLIZIZ2 = C1027220cjF.LIZIZ();
            C1027860ckH c1027860ckH2 = new C1027860ckH();
            c1027860ckH2.LJIIJ = "window";
            Aweme aweme5 = this.l;
            if (aweme5 != null) {
                authorUid = aweme5.getAuthorUid();
            } else {
                authorUid = null;
            }
            c1027860ckH2.LJIIIIZZ = authorUid;
            c1027860ckH2.LJIIIZ = "video_bind_store";
            c1027860ckH2.LJJLIIIJJI = this.y;
            c1027860ckH2.LJJLIIIJJIZ = UGCMonitor.TYPE_VIDEO;
            Aweme aweme6 = this.l;
            if (aweme6 != null) {
                groupIdForMob = aweme6.getGroupIdForMob();
            }
            c1027860ckH2.LJFF = groupIdForMob;
            if (mapLIZIZ != null) {
                c1027860ckH2.LIZIZ = mapLIZIZ;
            }
            try {
                Aweme aweme7 = this.l;
                if (aweme7 != null && (anchorInfo = aweme7.getAnchorInfo()) != null && (extra = anchorInfo.getExtra()) != null && extra.length() > 0 && (jSONObjectOptJSONObject = new JSONArray(extra).optJSONObject(0)) != null && (strOptString = jSONObjectOptJSONObject.optString("anchor_content")) != null) {
                    c1027860ckH2.LJI = new JSONObject(strOptString).optString("window_author_id");
                    Map<String, String> mapLIZIZ2 = C03DA.LIZIZ(new JSONObject(strOptString));
                    if (mapLIZIZ2 == null) {
                        mapLIZIZ2 = MapsKt__MapsKt.emptyMap();
                    }
                    Intrinsics.checkNotNullParameter(mapLIZIZ2, "<set-?>");
                    c1027860ckH2.LJII = mapLIZIZ2;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.an.con16.ecc", "posto1ente", "java/lang/Exception", ProfileManager.VERSION);
            }
            iCommerceServiceLIZIZ2.logCommerceEvents(str, c1027860ckH2);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void mobAnchorClickRealImpl(Integer num) throws JSONException {
        String strOptString;
        String authorUid;
        String aid;
        String requestId;
        String title;
        String string;
        int adType;
        String authorUid2;
        String groupIdForMob;
        String title2;
        String titleTag;
        String requestId2;
        String string2;
        int adType2;
        String aid2;
        String authorUid3;
        Integer numValueOf;
        String titleTag2;
        String title3;
        String str;
        String starAtlasLogExtra;
        AwemeStarAtlas starAtlasInfo;
        AnchorInfo anchorInfo;
        CommerceLabelStruct ecomFriendBoughtLabel;
        AwemeRawAd awemeRawAdLIZIZ;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        AnchorInfo anchorInfo4;
        String extra;
        JSONObject jSONObjectOptJSONObject;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        Long creativeId;
        AnchorInfo anchorInfo5;
        AnchorInfo anchorInfo6;
        AwemeRawAd awemeRawAdLIZIZ4;
        AwemeRawAd awemeRawAdLIZIZ5;
        Long creativeId2;
        AnchorInfo anchorInfo7;
        Aweme aweme;
        AnchorInfo anchorInfo8;
        String extra2;
        JSONObject jSONObjectOptJSONObject2;
        String aid3;
        String authorUid4;
        Integer numValueOf2;
        String titleTag3;
        String title4;
        String str2;
        String starAtlasLogExtra2;
        AwemeStarAtlas starAtlasInfo2;
        CommerceLabelStruct ecomFriendBoughtLabel2;
        AwemeRawAd awemeRawAdLIZIZ6;
        AnchorInfo anchorInfo9;
        AnchorInfo anchorInfo10;
        AnchorInfo anchorInfo11;
        String extra3;
        JSONObject jSONObjectOptJSONObject3;
        String aid4;
        String authorUid5;
        if (CommonAdDataBaseUtils.LJJJJ(this.l)) {
            C1028830clq.LJFF(this.l);
        }
        if (this.z == AnchorBusinessType.AR_ANCHOR.getTYPE()) {
            ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
            C1027860ckH c1027860ckH = new C1027860ckH();
            c1027860ckH.LJ = this.y;
            Aweme aweme2 = this.l;
            if (aweme2 != null) {
                aid4 = aweme2.getAid();
            } else {
                aid4 = null;
            }
            c1027860ckH.LJFF = aid4;
            c1027860ckH.LJJIL = UGCMonitor.TYPE_VIDEO;
            Aweme aweme3 = this.l;
            if (aweme3 != null) {
                authorUid5 = aweme3.getAuthorUid();
            } else {
                authorUid5 = null;
            }
            c1027860ckH.LJI = authorUid5;
            c1027860ckH.LJJIZ = "video_tag";
            iCommerceServiceLIZIZ.logCommerceEvents("ar_model_entrance_click", c1027860ckH);
            return;
        }
        int adType3 = 0;
        if (this.z == AnchorBusinessType.EC_BOOK_ANCHOR.getTYPE()) {
            try {
                aweme = this.l;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.con16.ecc", "mancclrea1imp", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (aweme != null && (anchorInfo8 = aweme.getAnchorInfo()) != null && (extra2 = anchorInfo8.getExtra()) != null && extra2.length() > 0 && (jSONObjectOptJSONObject2 = new JSONArray(extra2).optJSONObject(0)) != null) {
                strOptString = jSONObjectOptJSONObject2.optString("book_list_id");
            } else {
                strOptString = null;
            }
            C1029250cmW c1029250cmW = new C1029250cmW();
            Aweme aweme4 = this.l;
            if (aweme4 != null) {
                authorUid = aweme4.getAuthorUid();
            } else {
                authorUid = null;
            }
            c1029250cmW.LJFF = authorUid;
            Aweme aweme5 = this.l;
            if (aweme5 != null) {
                aid = aweme5.getAid();
            } else {
                aid = null;
            }
            c1029250cmW.LJ = aid;
            c1029250cmW.LJI = this.y;
            Aweme aweme6 = this.l;
            if (aweme6 != null) {
                requestId = aweme6.getRequestId();
            } else {
                requestId = null;
            }
            c1029250cmW.LJII = requestId;
            c1029250cmW.LJIIJ = strOptString;
            Aweme aweme7 = this.l;
            if (aweme7 != null && (anchorInfo7 = aweme7.getAnchorInfo()) != null) {
                title = anchorInfo7.getTitle();
            } else {
                title = null;
            }
            c1029250cmW.LJIIIZ = title;
            c1029250cmW.LJIIJJI = "101";
            Aweme aweme8 = this.l;
            if (aweme8 != null && (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme8)) != null && (creativeId2 = awemeRawAdLIZIZ5.getCreativeId()) != null) {
                string = creativeId2.toString();
            } else {
                string = null;
            }
            c1029250cmW.LJIIIIZZ = string;
            Aweme aweme9 = this.l;
            if (aweme9 != null && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme9)) != null) {
                adType = awemeRawAdLIZIZ4.getAdType();
            } else {
                adType = 0;
            }
            c1029250cmW.LJIIL = String.valueOf(adType);
            c1029250cmW.LJI();
            C1029270cmY c1029270cmY = new C1029270cmY();
            Aweme aweme10 = this.l;
            if (aweme10 != null) {
                authorUid2 = aweme10.getAuthorUid();
            } else {
                authorUid2 = null;
            }
            c1029270cmY.LJFF = authorUid2;
            c1029270cmY.LJ = AccountProxyService.userService().getCurUserId();
            c1029270cmY.LJI = this.y;
            Aweme aweme11 = this.l;
            if (aweme11 != null) {
                groupIdForMob = aweme11.getGroupIdForMob();
            } else {
                groupIdForMob = null;
            }
            c1029270cmY.LJII = groupIdForMob;
            Aweme aweme12 = this.l;
            if (aweme12 != null && (anchorInfo6 = aweme12.getAnchorInfo()) != null) {
                title2 = anchorInfo6.getTitle();
            } else {
                title2 = null;
            }
            c1029270cmY.LJIIIIZZ = title2;
            Aweme aweme13 = this.l;
            if (aweme13 != null && (anchorInfo5 = aweme13.getAnchorInfo()) != null) {
                titleTag = anchorInfo5.getTitleTag();
            } else {
                titleTag = null;
            }
            c1029270cmY.LJIIIZ = titleTag;
            c1029270cmY.LJIIJ = "book_list";
            Aweme aweme14 = this.l;
            if (aweme14 != null) {
                requestId2 = aweme14.getRequestId();
            } else {
                requestId2 = null;
            }
            c1029270cmY.LJIIJJI = requestId2;
            Aweme aweme15 = this.l;
            if (aweme15 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme15)) != null && (creativeId = awemeRawAdLIZIZ3.getCreativeId()) != null) {
                string2 = creativeId.toString();
            } else {
                string2 = null;
            }
            c1029270cmY.LJIIL = string2;
            Aweme aweme16 = this.l;
            if (aweme16 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme16)) != null) {
                adType2 = awemeRawAdLIZIZ2.getAdType();
            } else {
                adType2 = 0;
            }
            c1029270cmY.LJIILIIL = String.valueOf(adType2);
            c1029270cmY.LJI();
            ICommerceService iCommerceServiceLIZIZ2 = C1027220cjF.LIZIZ();
            C1027860ckH c1027860ckH2 = new C1027860ckH();
            c1027860ckH2.LJ = this.y;
            Aweme aweme17 = this.l;
            if (aweme17 != null) {
                aid2 = aweme17.getAid();
            } else {
                aid2 = null;
            }
            c1027860ckH2.LJFF = aid2;
            c1027860ckH2.LJJIL = UGCMonitor.TYPE_VIDEO;
            Aweme aweme18 = this.l;
            if (aweme18 != null) {
                authorUid3 = aweme18.getAuthorUid();
            } else {
                authorUid3 = null;
            }
            c1027860ckH2.LJI = authorUid3;
            c1027860ckH2.LJJIIJ = "video_cart_tag";
            Aweme aweme19 = this.l;
            if (aweme19 != null) {
                numValueOf = Integer.valueOf(aweme19.getFollowStatus());
            } else {
                numValueOf = null;
            }
            c1027860ckH2.LJIILLIIL = numValueOf;
            HashMap map = new HashMap();
            map.put("anchor_type", String.valueOf(this.z));
            String strLJJI = LJJI(false);
            if (strLJJI != null) {
                map.put("btm_id", strLJJI);
            }
            try {
                Aweme aweme20 = this.l;
                if (aweme20 != null && (anchorInfo4 = aweme20.getAnchorInfo()) != null && (extra = anchorInfo4.getExtra()) != null && extra.length() > 0 && (jSONObjectOptJSONObject = new JSONArray(extra).optJSONObject(0)) != null) {
                    map.put("resource_id", jSONObjectOptJSONObject.optString("resource_id"));
                    map.put("shop_id", jSONObjectOptJSONObject.optString("shop_id"));
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.an.con16.ecc", "mancclrea1imp", "java/lang/Exception", ProfileManager.VERSION);
            }
            c1027860ckH2.LIZLLL = map;
            StringBuilder sb = new StringBuilder();
            Aweme aweme21 = this.l;
            if (aweme21 != null && (anchorInfo3 = aweme21.getAnchorInfo()) != null) {
                titleTag2 = anchorInfo3.getTitleTag();
            } else {
                titleTag2 = null;
            }
            sb.append(titleTag2);
            sb.append('|');
            Aweme aweme22 = this.l;
            if (aweme22 != null && (anchorInfo2 = aweme22.getAnchorInfo()) != null) {
                title3 = anchorInfo2.getTitle();
            } else {
                title3 = null;
            }
            sb.append(title3);
            c1027860ckH2.LJJIJLIJ = sb.toString();
            Aweme aweme23 = this.l;
            if (aweme23 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme23)) != null) {
                adType3 = awemeRawAdLIZIZ.getAdType();
            }
            c1027860ckH2.LJJJJL = String.valueOf(adType3);
            Aweme aweme24 = this.l;
            if (aweme24 == null || (ecomFriendBoughtLabel = aweme24.getEcomFriendBoughtLabel()) == null || (str = ecomFriendBoughtLabel.labelText) == null) {
                str = "";
            }
            c1027860ckH2.LJJJJLI = str;
            Aweme aweme25 = this.l;
            if (aweme25 != null && (anchorInfo = aweme25.getAnchorInfo()) != null) {
                anchorInfo.getTitle();
            }
            c1027860ckH2.LJL = String.valueOf(CommonAdDataBaseUtils.LJIIIZ(this.l));
            Aweme aweme26 = this.l;
            if (aweme26 == null || (starAtlasInfo = aweme26.getStarAtlasInfo()) == null || (starAtlasLogExtra = starAtlasInfo.getStarAtlasLogExtra()) == null) {
                starAtlasLogExtra = "";
            }
            c1027860ckH2.LJJJLZIJ = starAtlasLogExtra;
            iCommerceServiceLIZIZ2.logCommerceEvents("product_entrance_click", c1027860ckH2);
            return;
        }
        ICommerceService iCommerceServiceLIZIZ3 = C1027220cjF.LIZIZ();
        C1027860ckH c1027860ckH3 = new C1027860ckH();
        c1027860ckH3.LJ = this.y;
        Aweme aweme27 = this.l;
        if (aweme27 != null) {
            aid3 = aweme27.getAid();
        } else {
            aid3 = null;
        }
        c1027860ckH3.LJFF = aid3;
        c1027860ckH3.LJJIL = UGCMonitor.TYPE_VIDEO;
        Aweme aweme28 = this.l;
        if (aweme28 != null) {
            authorUid4 = aweme28.getAuthorUid();
        } else {
            authorUid4 = null;
        }
        c1027860ckH3.LJI = authorUid4;
        c1027860ckH3.LJJIIJ = "video_cart_tag";
        Aweme aweme29 = this.l;
        if (aweme29 != null) {
            numValueOf2 = Integer.valueOf(aweme29.getFollowStatus());
        } else {
            numValueOf2 = null;
        }
        c1027860ckH3.LJIILLIIL = numValueOf2;
        HashMap map2 = new HashMap();
        map2.put("anchor_type", String.valueOf(this.z));
        String strLJJI2 = LJJI(false);
        if (strLJJI2 != null) {
            map2.put("btm_id", strLJJI2);
        }
        try {
            Aweme aweme30 = this.l;
            if (aweme30 != null && (anchorInfo11 = aweme30.getAnchorInfo()) != null && (extra3 = anchorInfo11.getExtra()) != null && extra3.length() > 0 && (jSONObjectOptJSONObject3 = new JSONArray(extra3).optJSONObject(0)) != null) {
                map2.put("resource_id", jSONObjectOptJSONObject3.optString("resource_id"));
                map2.put("shop_id", jSONObjectOptJSONObject3.optString("shop_id"));
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.an.con16.ecc", "mancclrea1imp", "java/lang/Exception", ProfileManager.VERSION);
        }
        c1027860ckH3.LIZLLL = map2;
        StringBuilder sb2 = new StringBuilder();
        Aweme aweme31 = this.l;
        if (aweme31 != null && (anchorInfo10 = aweme31.getAnchorInfo()) != null) {
            titleTag3 = anchorInfo10.getTitleTag();
        } else {
            titleTag3 = null;
        }
        sb2.append(titleTag3);
        sb2.append('|');
        Aweme aweme32 = this.l;
        if (aweme32 != null && (anchorInfo9 = aweme32.getAnchorInfo()) != null) {
            title4 = anchorInfo9.getTitle();
        } else {
            title4 = null;
        }
        sb2.append(title4);
        c1027860ckH3.LJJIJLIJ = sb2.toString();
        Aweme aweme33 = this.l;
        if (aweme33 != null && (awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(aweme33)) != null) {
            adType3 = awemeRawAdLIZIZ6.getAdType();
        }
        c1027860ckH3.LJJJJL = String.valueOf(adType3);
        Aweme aweme34 = this.l;
        if (aweme34 == null || (ecomFriendBoughtLabel2 = aweme34.getEcomFriendBoughtLabel()) == null || (str2 = ecomFriendBoughtLabel2.labelText) == null) {
            str2 = "";
        }
        c1027860ckH3.LJJJJLI = str2;
        c1027860ckH3.LJL = String.valueOf(CommonAdDataBaseUtils.LJIIIZ(this.l));
        Aweme aweme35 = this.l;
        if (aweme35 == null || (starAtlasInfo2 = aweme35.getStarAtlasInfo()) == null || (starAtlasLogExtra2 = starAtlasInfo2.getStarAtlasLogExtra()) == null) {
            starAtlasLogExtra2 = "";
        }
        c1027860ckH3.LJJJLZIJ = starAtlasLogExtra2;
        iCommerceServiceLIZIZ3.logCommerceEvents("product_entrance_click", c1027860ckH3);
        LJJII("click_store_entrance");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJIILLIIL(JSONObject jSONObject, Aweme aweme) throws Resources.NotFoundException {
        AnchorInfo anchorInfo;
        String extra;
        super.LJIILLIIL(jSONObject, aweme);
        C1029290cma c1029290cma = null;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (extra = anchorInfo.getExtra()) != null) {
            try {
                List list = (List) GsonProtectorUtils.fromJson(new Gson(), extra, new TypeToken<List<? extends C1029290cma>>() { // from class: X.08A9
                }.getType());
                if (list != null) {
                    c1029290cma = (C1029290cma) CollectionsKt___CollectionsKt.firstOrNull(list);
                }
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.con16.ecc", "bi", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
        this.D = c1029290cma;
        LJJIFFI(aweme);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECCommonAnchor(ViewGroup parent, Activity activity, String str, int i, OnShowHeightChangeListener onShowHeightChangeListener) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.x = activity;
        this.y = str;
        this.z = i;
        this.A = onShowHeightChangeListener;
        this.B = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.tsr);
        this.C = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.t_v);
    }
}
