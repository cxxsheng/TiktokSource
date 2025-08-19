package com.ss.android.ugc.aweme.commerce.sdk.anchor;

import X.C0G0D;
import X.C1025820cgz;
import X.C1027030ciw;
import X.C1027160cj9;
import X.C1027180cjB;
import X.C1027220cjF;
import X.C1027230cjG;
import X.C1027270cjK;
import X.C1027320cjP;
import X.C1027340cjR;
import X.C1027860ckH;
import X.C1028800cln;
import X.C1031970cqu;
import X.C1052020dNF;
import X.C1690690tzM;
import X.C193I;
import X.C19818112Zc;
import X.C1994307ko;
import X.C19L0;
import X.C1IUN;
import X.C2122708De;
import X.C21400218iD;
import X.C399901aE;
import X.C562730LvQ;
import X.C930310aCw;
import X.InterfaceC1028780cll;
import X.InterfaceC1028790clm;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorType;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorViewTag;
import com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService;
import com.ss.android.ugc.aweme.commerce.anchor.IShopAnchorService;
import com.ss.android.ugc.aweme.commerce.model.ExposedComment;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.commerce.service.models.PriceInfo;
import com.ss.android.ugc.aweme.commerce.service.models.ShopAnchorInfoExtra;
import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStarAtlas;
import com.ss.android.ugc.aweme.feed.model.SearchFeedParam;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class ShoppingCartCommentAnchorImpl implements ICommentAnchorService {
    public static volatile ShoppingCartCommentAnchorImpl LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(234));

    public static ShoppingCartCommentAnchorImpl LJIIJ() {
        if (LIZIZ == null) {
            synchronized (ShoppingCartCommentAnchorImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ShoppingCartCommentAnchorImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final void LIZIZ(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final boolean LJIIIIZZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final CommentAnchorType LIZ() {
        return CommentAnchorType.SHOP;
    }

    public final Aweme LJIIL(C1031970cqu serviceParam) {
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        CommentRoot<?> commentRoot = serviceParam.LIZ;
        if (commentRoot != null) {
            return C1052020dNF.LIZIZ(commentRoot);
        }
        return null;
    }

    public final String LJIILJJIL(C1031970cqu serviceParam) {
        VideoCommentPageParam videoCommentPageParam;
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        InterfaceC1028790clm interfaceC1028790clm = serviceParam.LIZJ;
        if (!(interfaceC1028790clm instanceof VideoCommentPageParam) || (videoCommentPageParam = (VideoCommentPageParam) interfaceC1028790clm) == null) {
            return null;
        }
        return videoCommentPageParam.getEnterFrom();
    }

    public final String LJIILL(C1031970cqu serviceParam) {
        VideoCommentPageParam videoCommentPageParam;
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        InterfaceC1028790clm interfaceC1028790clm = serviceParam.LIZJ;
        if (!(interfaceC1028790clm instanceof VideoCommentPageParam) || (videoCommentPageParam = (VideoCommentPageParam) interfaceC1028790clm) == null) {
            return null;
        }
        return videoCommentPageParam.getEventType();
    }

    public final Map<String, String> LJIILIIL(C1031970cqu c1031970cqu) {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(c1031970cqu.LJFF);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        HashMap<String, String> mapLIZ = C399901aE.LIZ(FormatExtensionKtKt.toJSONObject(btmSDK.createReportParams("c88666.d717995", pageFinderVia)));
        PageFinder pageFinderVia2 = PageFinder.via(c1031970cqu.LJFF);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
        String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken("c88666.d717995", pageFinderVia2, null);
        if (strCreateJumpSourceBtmToken != null) {
            mapLIZ.put("btm_id", strCreateJumpSourceBtmToken);
        }
        return mapLIZ;
    }

    public final JSONObject LJIIZILJ(String str) {
        try {
            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(str)) {
                return new JSONObject(str);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.sho18", "tjsonobornu", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionMonitor.ensureNotReachHere("json_format_error");
            return null;
        }
    }

    public final JSONObject LJIILLIIL(C1031970cqu c1031970cqu) throws JSONException {
        String strLJIILJJIL;
        Context context;
        String strLJIILL;
        String searchStyle;
        Activity activity;
        Activity activity2;
        String str;
        Long lValueOf;
        Long creativeId;
        Long creativeId2;
        String string;
        AdEventData adEventData;
        Aweme awemeLJIIL = LJIIL(c1031970cqu);
        String string2 = null;
        if (awemeLJIIL == null || (strLJIILJJIL = LJIILJJIL(c1031970cqu)) == null || (context = c1031970cqu.LIZIZ) == null || (strLJIILL = LJIILL(c1031970cqu)) == null) {
            return null;
        }
        C1994307ko.b.getClass();
        SearchFeedParam searchFeedParam = C562730LvQ.LIZ(context).getSearchFeedParam();
        if (searchFeedParam != null) {
            searchStyle = searchFeedParam.getSearchStyle();
        } else {
            searchStyle = null;
        }
        boolean z = context instanceof Activity;
        if (z) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        JSONObject searchParamsFromPipeline = EventTrackingUtils.getSearchParamsFromPipeline(awemeLJIIL, activity);
        if (!Intrinsics.areEqual(strLJIILL, "general_search") && !Intrinsics.areEqual(strLJIILL, "search_result") && !Intrinsics.areEqual(strLJIILJJIL, "general_search") && !Intrinsics.areEqual(strLJIILL, "search_ecommerce") && !Intrinsics.areEqual(strLJIILL, "search_order_center") && !Intrinsics.areEqual(searchStyle, "commodity_center") && searchParamsFromPipeline == null) {
            return null;
        }
        if (z) {
            activity2 = (Activity) context;
        } else {
            activity2 = null;
        }
        String str2 = "";
        JSONObject jSONObjectLIZJ = EventTrackingUtils.LIZJ(activity2, awemeLJIIL, "");
        String strOptString = jSONObjectLIZJ.optString("search_id");
        if (strOptString == null || strOptString.length() == 0) {
            ItemMobParam itemMobParamR = C1IUN.LIZJ.r();
            if (itemMobParamR == null || (str = itemMobParamR.LJIIL) == null) {
                str = "";
            }
            jSONObjectLIZJ.put("search_id", str);
        }
        String strOptString2 = jSONObjectLIZJ.optString("search_result_id");
        if (strOptString2 == null || strOptString2.length() == 0) {
            String aid = awemeLJIIL.getAid();
            if (aid == null) {
                aid = "";
            }
            jSONObjectLIZJ.put("search_result_id", aid);
        }
        if (awemeLJIIL.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJIIL);
            if (awemeRawAdLIZIZ != null && (adEventData = awemeRawAdLIZIZ.getAdEventData()) != null) {
                lValueOf = Long.valueOf(adEventData.getDocId());
            } else {
                lValueOf = null;
            }
            if (C0G0D.LJII(lValueOf) <= 0 || !C193I.LJIIJJI(strLJIILL)) {
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJIIL);
                if (awemeRawAdLIZIZ2 != null && (creativeId2 = awemeRawAdLIZIZ2.getCreativeId()) != null && (string = creativeId2.toString()) != null) {
                    str2 = string;
                }
                jSONObjectLIZJ.put("search_result_id", str2);
                String strOptString3 = jSONObjectLIZJ.optString("is_ad");
                if (strOptString3 == null || strOptString3.length() == 0) {
                    jSONObjectLIZJ.put("is_ad", "true");
                }
                String strOptString4 = jSONObjectLIZJ.optString("value");
                if (strOptString4 == null || strOptString4.length() == 0) {
                    AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(awemeLJIIL);
                    if (awemeRawAdLIZIZ3 != null && (creativeId = awemeRawAdLIZIZ3.getCreativeId()) != null) {
                        string2 = creativeId.toString();
                    }
                    jSONObjectLIZJ.put("value", string2);
                }
            }
        }
        jSONObjectLIZJ.put("enter_from", strLJIILL);
        return jSONObjectLIZJ.put("enter_method", "click_comment");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final void LJII(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        C1028800cln.LJFF(c1031970cqu, commonAnchorStruct);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LIZJ(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        C1028800cln.LIZ(c1031970cqu, commonAnchorStruct);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LIZLLL(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        C1028800cln.LIZIZ(c1031970cqu, commonAnchorStruct);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LJ(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        C1028800cln.LIZJ(c1031970cqu, commonAnchorStruct);
        return null;
    }

    public final String LJIIJJI(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) throws JSONException {
        String str;
        AnchorTextInfo anchorTextInfo;
        JSONObject jSONObject = new JSONObject();
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo;
        if (commonAnchorBasicInfoStruct != null && (anchorTextInfo = commonAnchorBasicInfoStruct.suffix) != null) {
            str = anchorTextInfo.content;
        } else {
            str = null;
        }
        jSONObject.put("suffix_info", str);
        for (Map.Entry entry : ((HashMap) LJIILIIL(c1031970cqu)).entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI(X.C1031970cqu r10, java.lang.String r11) {
        /*
            r9 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r8 = r9.LJIIL(r10)
            if (r8 != 0) goto L7
            return
        L7:
            java.lang.String r7 = r9.LJIILL(r10)
            if (r7 != 0) goto Le
            return
        Le:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r8)
            if (r0 != 0) goto L15
            return
        L15:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r8)
            if (r0 == 0) goto Ldf
            java.lang.Long r0 = r0.getCreativeId()
            if (r0 == 0) goto Ldf
            r0.longValue()
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r8.getAnchorInfo()
            java.lang.String r6 = "anchor_type"
            java.lang.String r5 = ""
            if (r0 == 0) goto Le4
            java.lang.String r1 = r0.getLogExtra()
            if (r1 == 0) goto Le4
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L41
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L41
            java.lang.String r4 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r0, r6)     // Catch: java.lang.Throwable -> L41
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L41
            goto L54
        L41:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.com2.sd.an.sho18"
            java.lang.String r2 = "trsenadm"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r4)
        L54:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r4)
            if (r0 == 0) goto Le2
            r4 = r5
        L5b:
            com.ss.android.ugc.aweme.commercialize.log.IAdLogService r2 = X.C21400218iD.LIZIZ()
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r1 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r8)
            java.lang.String r0 = "anchor"
            r3 = 0
            X.12Zc r2 = r2.LJ(r0, r1, r11, r3)
            java.lang.String r1 = "enter_method"
            java.lang.String r0 = "click_comment"
            r2.LIZLLL(r0, r1)
            java.lang.String r0 = "enter_from"
            r2.LIZJ(r7, r0)
            java.lang.String r1 = r8.getAuthorUid()
            if (r1 != 0) goto L7d
            r1 = r5
        L7d:
            java.lang.String r0 = "author_id"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r8.getAnchorInfo()
            if (r0 == 0) goto L8e
            java.lang.String r1 = r0.getId()
            if (r1 != 0) goto L8f
        L8e:
            r1 = r5
        L8f:
            java.lang.String r0 = "anchor_id"
            r2.LIZJ(r1, r0)
            java.lang.String r0 = r8.getGroupIdForMob()
            if (r0 == 0) goto L9b
            r5 = r0
        L9b:
            java.lang.String r0 = "group_id"
            r2.LIZJ(r5, r0)
            r2.LIZJ(r4, r6)
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r8)
            if (r0 == 0) goto Le0
            int r0 = r0.getStock_type()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        Lb1:
            java.lang.String r0 = "stock_type"
            r2.LIZJ(r1, r0)
            r0 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "cardcomment"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r8)
            if (r0 == 0) goto Ld0
            com.ss.android.ugc.aweme.commercialize.model.AdEventData r0 = r0.getAdEventData()
            if (r0 == 0) goto Ld0
            java.lang.String r3 = r0.getHardtosoft()
        Ld0:
            java.lang.String r0 = "hardtosoft"
            r2.LIZJ(r3, r0)
            java.lang.String r1 = "refer"
            java.lang.String r0 = "feed_anchor_ad"
            r2.LIZLLL(r0, r1)
            r2.LJIIIZ()
        Ldf:
            return
        Le0:
            r1 = r3
            goto Lb1
        Le2:
            if (r4 != 0) goto L5b
        Le4:
            r4 = r5
            goto L5b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.anchor.ShoppingCartCommentAnchorImpl.LJIJI(X.0cqu, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final void LJI(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo, boolean z) throws JSONException {
        SimplePromotion promotion;
        Aweme awemeLJIIL;
        String strLJIILJJIL;
        String anchorContent;
        String strOptString;
        String strLJIILJJIL2;
        String anchorContent2;
        String strOptString2;
        Integer type;
        String string;
        String strLJIILJJIL3;
        Context context;
        ShopAnchorInfoExtra shopAnchorInfoExtraLIZ;
        C1027160cj9 c1027160cj9LIZ;
        String string2;
        Integer numValueOf;
        String string3;
        String string4;
        int adType;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String starAtlasLogExtra;
        String string5;
        String string6;
        String anchorContent3;
        String strOptString3;
        String priceTrackingInfo;
        String strOptString4;
        String strOptString5;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        Integer type2;
        Map<String, String> mapLIZ;
        String string7;
        Long creativeId;
        String strLJIILL;
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Context context2 = serviceParam.LIZIZ;
        if (context2 == null) {
            return;
        }
        Aweme awemeLJIIL2 = LJIIL(serviceParam);
        if (awemeLJIIL2 != null && (strLJIILL = LJIILL(serviceParam)) != null) {
            LJIJI(serviceParam, "anchor_ad_entrance_show");
            if (CommonAdDataBaseUtils.LJJJJJL(strLJIILL) && CommonAdDataBaseUtils.LJJJJL(awemeLJIIL2)) {
                C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("comment_ad", AwemeRawAdExtensions.LIZIZ(awemeLJIIL2), "othershow", null);
                c19818112ZcLJ.LIZLLL("cart", "refer");
                c19818112ZcLJ.LJIIIZ();
            }
        }
        C1994307ko.b.getClass();
        FeedParam feedParamLIZ = C562730LvQ.LIZ(context2);
        Aweme awemeLJIIL3 = LJIIL(serviceParam);
        if (awemeLJIIL3 != null && (promotion = awemeLJIIL3.getPromotion()) != null) {
            String previousPage = C562730LvQ.LIZ(context2).getPreviousPage();
            Aweme awemeLJIIL4 = LJIIL(serviceParam);
            String str = "";
            if (awemeLJIIL4 != null && (strLJIILJJIL3 = LJIILJJIL(serviceParam)) != null && (context = serviceParam.LIZIZ) != null && (shopAnchorInfoExtraLIZ = C930310aCw.LIZ(awemeLJIIL4)) != null && (c1027160cj9LIZ = C1027340cjR.LIZ(shopAnchorInfoExtraLIZ)) != null) {
                ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
                C1027860ckH c1027860ckH = new C1027860ckH();
                c1027860ckH.LJI = awemeLJIIL4.getAuthorUid();
                c1027860ckH.LJIIJJI = promotion.getPromotionId();
                c1027860ckH.LJIIL = Long.valueOf(promotion.getPromotionSource());
                c1027860ckH.LJ = strLJIILJJIL3;
                c1027860ckH.LJIILLIIL = Integer.valueOf(awemeLJIIL4.getFollowStatus());
                c1027860ckH.LJFF = awemeLJIIL4.getAid();
                c1027860ckH.LJJIIJZLJL = previousPage;
                c1027860ckH.LJJII = promotion.getProductId();
                Long l = feedParamLIZ.drawOrderSearch;
                if (l == null || l.longValue() != -1) {
                    c1027860ckH.LJJZZI = String.valueOf(feedParamLIZ.drawOrderSearch);
                }
                c1027860ckH.LJJZ = feedParamLIZ.getEnterMethodValue();
                c1027860ckH.LJJIIJ = "comment_cart_tag";
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("product_id", promotion.getProductId());
                ExposedComment exposedComment = promotion.getExposedComment();
                if (exposedComment != null) {
                    string2 = Long.valueOf(exposedComment.getId()).toString();
                } else {
                    string2 = null;
                }
                linkedHashMap.put("comment_id", string2);
                ExposedComment exposedComment2 = promotion.getExposedComment();
                if (exposedComment2 != null) {
                    numValueOf = Integer.valueOf(exposedComment2.getRank());
                } else {
                    numValueOf = null;
                }
                linkedHashMap.put("comment_type", numValueOf);
                ExposedComment exposedComment3 = promotion.getExposedComment();
                if (exposedComment3 != null) {
                    string3 = Long.valueOf(exposedComment3.getCount()).toString();
                } else {
                    string3 = null;
                }
                linkedHashMap.put("comment_number", string3);
                ExposedComment exposedComment4 = promotion.getExposedComment();
                if (exposedComment4 != null) {
                    string4 = Long.valueOf(exposedComment4.getGoodRate()).toString();
                } else {
                    string4 = null;
                }
                linkedHashMap.put("good_comment_percentage", string4);
                c1027860ckH.LIZJ = linkedHashMap;
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJIIL4);
                if (awemeRawAdLIZIZ != null) {
                    adType = awemeRawAdLIZIZ.getAdType();
                } else {
                    adType = 0;
                }
                c1027860ckH.LJJJJL = String.valueOf(adType);
                if (awemeLJIIL4.isAd()) {
                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJIIL4);
                    if (awemeRawAdLIZIZ2 != null && (creativeId = awemeRawAdLIZIZ2.getCreativeId()) != null) {
                        string7 = creativeId.toString();
                    } else {
                        string7 = null;
                    }
                    c1027860ckH.LJJIIZI = string7;
                }
                JSONObject jSONObjectLJIILLIIL = LJIILLIIL(serviceParam);
                if (jSONObjectLJIILLIIL == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIILLIIL)) == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                }
                c1027860ckH.LJJIIZ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                c1027860ckH.LJJIL = UGCMonitor.TYPE_VIDEO;
                HashMap map = new HashMap();
                map.put("aweme_type", String.valueOf(awemeLJIIL4.getAwemeType()));
                String ecParams = C562730LvQ.LIZ(context).getEcParams();
                if (ecParams != null) {
                    try {
                        JSONObject jSONObject3 = new JSONObject(ecParams);
                        Iterator<String> itKeys = jSONObject3.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            map.put(next, jSONObject3.optString(next));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.sho18", "rpro5ents", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e);
                    }
                }
                if (Intrinsics.areEqual(strLJIILJJIL3, "homepage_learn") && (mapLIZ = C2122708De.LIZ(serviceParam.LJ)) != null) {
                    for (Map.Entry<String, String> entry : mapLIZ.entrySet()) {
                        map.put(entry.getKey(), entry.getValue());
                    }
                }
                c1027860ckH.LIZLLL = map;
                c1027860ckH.LJJJJLL = awemeLJIIL4.getAid();
                AwemeStarAtlas starAtlasInfo = awemeLJIIL4.getStarAtlasInfo();
                if (starAtlasInfo == null || (starAtlasLogExtra = starAtlasInfo.getStarAtlasLogExtra()) == null) {
                    starAtlasLogExtra = "";
                }
                c1027860ckH.LJJJLZIJ = starAtlasLogExtra;
                c1027860ckH.LJL = String.valueOf(CommonAdDataBaseUtils.LJIIIZ(awemeLJIIL4));
                List<String> listLJIILJJIL = c1027160cj9LIZ.LJIILJJIL();
                if (listLJIILJJIL != null) {
                    string5 = Integer.valueOf(listLJIILJJIL.size()).toString();
                } else {
                    string5 = null;
                }
                c1027860ckH.LJJLIIIJL = string5;
                HashMap map2 = new HashMap();
                for (Map.Entry entry2 : ((HashMap) LJIILIIL(serviceParam)).entrySet()) {
                    Object key = entry2.getKey();
                    Object value = entry2.getValue();
                    if (value == null) {
                        value = "";
                    }
                    map2.put(key, value);
                }
                AnchorInfo anchorInfo2 = awemeLJIIL4.getAnchorInfo();
                if (anchorInfo2 == null || (type2 = anchorInfo2.getType()) == null || (string6 = type2.toString()) == null) {
                    string6 = "";
                }
                map2.put("anchor_type", string6);
                SimplePromotion promotion2 = awemeLJIIL4.getPromotion();
                if (promotion2 != null) {
                    anchorContent3 = promotion2.getAnchorContent();
                } else {
                    anchorContent3 = null;
                }
                JSONObject jSONObjectLJIIZILJ = LJIIZILJ(anchorContent3);
                if (jSONObjectLJIIZILJ != null) {
                    strOptString3 = jSONObjectLJIIZILJ.optString("tag_extra_list");
                } else {
                    strOptString3 = null;
                }
                map2.putAll(C1027270cjK.LIZ(C1027180cjB.LIZIZ(strOptString3)));
                c1027860ckH.LIZIZ = map2;
                PriceInfo priceInfoLJFF = shopAnchorInfoExtraLIZ.LJFF();
                if (priceInfoLJFF != null) {
                    priceTrackingInfo = priceInfoLJFF.getPriceTrackingInfo();
                } else {
                    priceTrackingInfo = null;
                }
                c1027860ckH.LJLJJI = priceTrackingInfo;
                if (C1027030ciw.LIZ()) {
                    c1027860ckH.LJLJLJ = shopAnchorInfoExtraLIZ.LIZIZ();
                }
                String trackParam = promotion.getTrackParam();
                if (trackParam != null && (jSONObject2 = FormatExtensionKtKt.toJSONObject(trackParam)) != null) {
                    strOptString4 = jSONObject2.optString("standard_track_param");
                } else {
                    strOptString4 = null;
                }
                c1027860ckH.LJLJJLL = strOptString4;
                String trackParam2 = promotion.getTrackParam();
                if (trackParam2 != null && (jSONObject = FormatExtensionKtKt.toJSONObject(trackParam2)) != null) {
                    strOptString5 = jSONObject.optString("standard_product_marketing_param");
                } else {
                    strOptString5 = null;
                }
                c1027860ckH.LJLJL = strOptString5;
                iCommerceServiceLIZIZ.logCommerceEvents("product_entrance_show", c1027860ckH);
            }
            if (z && (awemeLJIIL = LJIIL(serviceParam)) != null && (strLJIILJJIL = LJIILJJIL(serviceParam)) != null && promotion.getCommentArea() != null) {
                String commentArea = promotion.getCommentArea();
                if (commentArea != null && commentArea.length() != 0) {
                    Intrinsics.checkNotNull(commentArea);
                    StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsJVMKt.replace$default(commentArea, " ", "", false, 4, (Object) null), new String[]{"|"}, false, 0, 6, (Object) null).toString();
                } else {
                    commentArea = null;
                }
                ICommerceService iCommerceServiceLIZIZ2 = C1027220cjF.LIZIZ();
                C1027860ckH c1027860ckH2 = new C1027860ckH();
                c1027860ckH2.LJJIJIIJIL = commentArea;
                c1027860ckH2.LJ = strLJIILJJIL;
                c1027860ckH2.LJIIJJI = promotion.getPromotionId();
                c1027860ckH2.LJFF = awemeLJIIL.getAid();
                c1027860ckH2.LJJII = promotion.getProductId();
                c1027860ckH2.LJJIIJ = "comment_cart_tag";
                c1027860ckH2.LJI = awemeLJIIL.getAuthorUid();
                HashMap map3 = new HashMap();
                map3.put("aweme_type", String.valueOf(awemeLJIIL.getAwemeType()));
                c1027860ckH2.LIZLLL = map3;
                HashMap map4 = new HashMap();
                for (Map.Entry entry3 : ((HashMap) LJIILIIL(serviceParam)).entrySet()) {
                    Object key2 = entry3.getKey();
                    Object value2 = entry3.getValue();
                    if (value2 == null) {
                        value2 = "";
                    }
                    map4.put(key2, value2);
                }
                AnchorInfo anchorInfo3 = awemeLJIIL.getAnchorInfo();
                if (anchorInfo3 != null && (type = anchorInfo3.getType()) != null && (string = type.toString()) != null) {
                    str = string;
                }
                map4.put("anchor_type", str);
                SimplePromotion promotion3 = awemeLJIIL.getPromotion();
                if (promotion3 != null) {
                    anchorContent = promotion3.getAnchorContent();
                } else {
                    anchorContent = null;
                }
                JSONObject jSONObjectLJIIZILJ2 = LJIIZILJ(anchorContent);
                if (jSONObjectLJIIZILJ2 != null) {
                    strOptString = jSONObjectLJIIZILJ2.optString("tag_extra_list");
                } else {
                    strOptString = null;
                }
                map4.putAll(C1027270cjK.LIZ(C1027180cjB.LIZIZ(strOptString)));
                c1027860ckH2.LIZIZ = map4;
                iCommerceServiceLIZIZ2.logCommerceEvents("product_entrance_show_withdetail", c1027860ckH2);
                IShopAnchorService iShopAnchorServiceLIZ = C1027220cjF.LIZ();
                LJIILIIL(serviceParam);
                iShopAnchorServiceLIZ.LIZIZ(awemeLJIIL, promotion, "comment_cart_tag", strLJIILJJIL);
                Aweme awemeLJIIL5 = LJIIL(serviceParam);
                if (awemeLJIIL5 != null && (strLJIILJJIL2 = LJIILJJIL(serviceParam)) != null) {
                    SimplePromotion promotion4 = awemeLJIIL5.getPromotion();
                    if (promotion4 != null) {
                        anchorContent2 = promotion4.getAnchorContent();
                    } else {
                        anchorContent2 = null;
                    }
                    JSONObject jSONObjectLJIIZILJ3 = LJIIZILJ(anchorContent2);
                    if (jSONObjectLJIIZILJ3 != null) {
                        strOptString2 = jSONObjectLJIIZILJ3.optString("tag_extra_list");
                    } else {
                        strOptString2 = null;
                    }
                    List<String> list = C1027180cjB.LIZIZ(strOptString2).LIZJ;
                    if (list != null) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            C1027220cjF.LIZ().LIZ(awemeLJIIL5, awemeLJIIL5.getPromotion(), (String) it.next(), "comment_cart_tag", UGCMonitor.TYPE_VIDEO, strLJIILJJIL2, null, LJIILIIL(serviceParam));
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(com.ss.android.ugc.aweme.feed.model.Aweme r11, X.C1031970cqu r12, boolean r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.anchor.ShoppingCartCommentAnchorImpl.LJIJ(com.ss.android.ugc.aweme.feed.model.Aweme, X.0cqu, boolean, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final boolean LJFF(C1031970cqu serviceParam, CommentAnchorViewTag viewTag, CommonAnchorStruct anchorInfo, InterfaceC1028780cll anchorAction) throws JSONException {
        String strLJIILJJIL;
        Context context;
        JSONObject jSONObject;
        String strOptString;
        boolean z;
        AwemeRawAd awemeRawAdLIZIZ;
        Pair<String, String> pairLJIILL;
        String productId;
        String first;
        JSONObject jSONObject2;
        String anchorContent;
        String strOptString2;
        Object type;
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(viewTag, "viewTag");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(anchorAction, "anchorAction");
        Aweme awemeLJIIL = LJIIL(serviceParam);
        boolean z2 = false;
        if (awemeLJIIL == null || (strLJIILJJIL = LJIILJJIL(serviceParam)) == null || (context = serviceParam.LIZIZ) == null) {
            return false;
        }
        C1994307ko.b.getClass();
        try {
            jSONObject = new JSONObject(C562730LvQ.LIZ(context).getTracker());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.sho18", "oanccl", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        C1994307ko.b.getClass();
        FeedParam feedParamLIZ = C562730LvQ.LIZ(context);
        if (StringUtilsKt.isNonNullOrEmpty(feedParamLIZ.getEntranceInfo())) {
            strOptString = feedParamLIZ.getEntranceInfo();
        } else {
            strOptString = jSONObject.optString("entrance_info");
        }
        jSONObject.optString("ecom_entrance_form", "");
        String strOptString3 = jSONObject.optString("ecom_scene_id");
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNull(strOptString3);
        if (strOptString3.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            z2 = false;
            Iterator it = StringsKt__StringsKt.split$default((CharSequence) strOptString3, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            arrayList.remove("1002");
        }
        arrayList.add("1002");
        String logExtra = null;
        String second = null;
        jSONObject.put("ecom_scene_id", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, z2 ? 1 : 0, null, null, 62, null));
        JSONObject jSONObjectLJIILLIIL = LJIILLIIL(serviceParam);
        if (jSONObjectLJIILLIIL != null) {
            try {
                JSONObject jSONObject3 = new JSONObject(strOptString);
                jSONObject3.put("search_params", jSONObjectLJIILLIIL);
                strOptString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.an.sho18", "aseapartenti", "org/json/JSONException", ProfileManager.VERSION);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("search_params", jSONObjectLJIILLIIL);
                strOptString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4);
            }
        }
        String str = null;
        try {
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() > 0) {
                jSONObject2 = new JSONObject(strOptString);
            } else {
                jSONObject2 = new JSONObject();
            }
            jSONObject2.put("anchor_extras_info", LJIIJJI(serviceParam, anchorInfo));
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNull(next, "null cannot be cast to non-null type kotlin.String");
                String str2 = next;
                if (!Intrinsics.areEqual(str2, "entrance_info")) {
                    jSONObject2.put(str2, jSONObject.optString(str2));
                }
            }
            C1994307ko.b.getClass();
            String ecParams = C562730LvQ.LIZ(context).getEcParams();
            if (ecParams != null) {
                try {
                    JSONObject jSONObject5 = new JSONObject(ecParams);
                    Iterator<String> itKeys2 = jSONObject5.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        jSONObject2.put(next2, jSONObject5.optString(next2));
                    }
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.an.sho18", "oanccl", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                }
            }
            SimplePromotion promotion = awemeLJIIL.getPromotion();
            if (promotion != null) {
                anchorContent = promotion.getAnchorContent();
            } else {
                anchorContent = null;
            }
            JSONObject jSONObjectLJIIZILJ = LJIIZILJ(anchorContent);
            if (jSONObjectLJIIZILJ != null) {
                strOptString2 = jSONObjectLJIIZILJ.optString("tag_extra_list");
            } else {
                strOptString2 = null;
            }
            C1027270cjK c1027270cjKLIZIZ = C1027180cjB.LIZIZ(strOptString2);
            String str3 = c1027270cjKLIZIZ.LIZ;
            if (str3 != null) {
                jSONObject2.put("anchor_detail_info", str3);
            }
            String str4 = c1027270cjKLIZIZ.LIZIZ;
            if (str4 != null) {
                jSONObject2.put("sellpoint_bp_video", str4);
            }
            jSONObject2.put("is_label_show", ProfileManager.VERSION);
            String strOptString4 = jSONObject2.optString("log_extra");
            if (strOptString4 == null || strOptString4.length() == 0) {
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJIIL);
                if (awemeRawAdLIZIZ2 != null) {
                    logExtra = awemeRawAdLIZIZ2.getLogExtra();
                }
                jSONObject2.put("log_extra", logExtra);
            }
            jSONObject2.put("aweme_type", String.valueOf(awemeLJIIL.getAwemeType()));
            AnchorInfo anchorInfo2 = awemeLJIIL.getAnchorInfo();
            if (anchorInfo2 == null || (type = anchorInfo2.getType()) == null) {
                type = "";
            }
            jSONObject2.put("anchor_type", type);
            strOptString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        } catch (JSONException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com2.sd.an.sho18", "oanccl", "org/json/JSONException", ProfileManager.VERSION);
        }
        ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
        SimplePromotion promotion2 = awemeLJIIL.getPromotion();
        long currentPosition = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
        C1025820cgz c1025820cgz = new C1025820cgz();
        CommentService.LIZ.getClass();
        c1025820cgz.LIZ = Integer.valueOf(CommentServiceImpl.LLLL().LJJLIL(context));
        c1025820cgz.LJ = true;
        if (Intrinsics.areEqual(strLJIILJJIL, "homepage_learn")) {
            c1025820cgz.LIZLLL = FormatExtensionKtKt.toJSONString(serviceParam.LJ);
        }
        iCommerceServiceLIZIZ.onFeedAnchorClick(context, awemeLJIIL, promotion2, z2, strLJIILJJIL, "click_comment_tag", "comment_cart_tag", currentPosition, strOptString, "comment_cart_tag", jSONObjectLJIILLIIL, null, c1025820cgz, new ALambdaS855S0100000_24(anchorAction, 414), null, -1, UGCMonitor.EVENT_COMMENT, null, Boolean.FALSE, serviceParam.LJFF, null);
        if (C1027230cjG.LIZ()) {
            C1027320cjP.LIZ.getClass();
            C1027160cj9 c1027160cj9LIZ = C1027320cjP.LIZ(awemeLJIIL);
            if (c1027160cj9LIZ != null) {
                pairLJIILL = c1027160cj9LIZ.LJIILL();
            } else {
                pairLJIILL = null;
            }
            IShopAnchorService iShopAnchorServiceLIZ = C1027220cjF.LIZ();
            String aid = awemeLJIIL.getAid();
            SimplePromotion promotion3 = awemeLJIIL.getPromotion();
            if (promotion3 != null) {
                productId = promotion3.getProductId();
            } else {
                productId = null;
            }
            String authorUid = awemeLJIIL.getAuthorUid();
            if (pairLJIILL != null) {
                first = pairLJIILL.getFirst();
                second = pairLJIILL.getSecond();
            } else {
                first = null;
            }
            iShopAnchorServiceLIZ.LJ(aid, productId, authorUid, strLJIILJJIL, "click_comment_tag", first, second, null);
        }
        C1027220cjF.LIZIZ().verifyABtestAnchor();
        LJIJI(serviceParam, "anchor_ad_entrance_click");
        if (((C19L0) this.LIZ.getValue()).LIZJ(awemeLJIIL)) {
            C19L0 c19l0 = (C19L0) this.LIZ.getValue();
            if (TextUtils.equals(strLJIILJJIL, "general_search")) {
                str = "comment_first_ad";
            }
            c19l0.LJIILIIL(context, awemeLJIIL, str);
        } else {
            if (CommonAdDataBaseUtils.LJJJJJL(LJIILL(serviceParam)) && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJIIL)) != null && awemeRawAdLIZIZ.getStock_type() == 1) {
                LJIJ(awemeLJIIL, serviceParam, true, "");
                return true;
            }
            if (CommonAdDataBaseUtils.LJJJJ(awemeLJIIL)) {
                LJIJ(awemeLJIIL, serviceParam, true, "comment_ad");
                return true;
            }
            if (((C19L0) this.LIZ.getValue()).LJIIIIZZ(awemeLJIIL) || ((C19L0) this.LIZ.getValue()).LJIJ(awemeLJIIL)) {
                ((C19L0) this.LIZ.getValue()).LJIL(context, awemeLJIIL);
                return true;
            }
        }
        return true;
    }
}
