package com.bytedance.android.shopping.feed.event;

import X.C0D4L;
import X.C0D93;
import X.C0D9W;
import X.C0DAJ;
import X.C0DBP;
import X.C0DDK;
import X.C0DDL;
import X.C0DE8;
import X.C0DF8;
import X.C0DFE;
import X.C0DHW;
import X.C0DI1;
import X.C0DI6;
import X.C0DIE;
import X.C330200CqF;
import X.C337190D3q;
import X.C338690D9k;
import X.C338740D9p;
import X.C339470DCk;
import X.C340260DFl;
import X.C340720DHf;
import X.C340730DHg;
import X.C340770DHk;
import X.C340800DHn;
import X.C340870DHu;
import X.C340900DHx;
import X.C340920DHz;
import X.InterfaceC330220CqH;
import Y.ACallableS0S1221000_7;
import Y.ACallableS0S1310000_7;
import Y.ACallableS0S1510000_7;
import Y.ACallableS0S2300000_7;
import Y.ACallableS0S6100000_7;
import Y.ACallableS105S0200000_7;
import Y.ACallableS11S1300000_7;
import Y.ACallableS27S0400000_7;
import Y.ACallableS9S0500000_7;
import Y.AConsumerS95S0100000_7;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.InnerFlowAdData;
import com.bytedance.android.ec.model.InnerFlowAdRawData;
import com.bytedance.android.ec.model.PromotionDepositPresaleActivity;
import com.bytedance.android.ec.model.PromotionDepositPresaleActivityKt;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.GroupInfo;
import com.bytedance.android.ec.model.response.anchorv3.ProductLeaderBoardEntryStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabelKt;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductAuthorEntriesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCouponsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductLogisticsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPriceStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductServiceStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductShopEntryStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.SalesInfoStruct;
import com.bytedance.android.ec.model.response.anchorv3.ShopBindAuthorDTO;
import com.bytedance.android.ec.model.response.anchorv3.TopicItemInfo;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.dto.InnerFlowPageStyleDTO;
import com.bytedance.android.shopping.anchorv3.repository.dto.PageStyle;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.api.model.ECAnchorV3ExtraData;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.resourcecard.model.SearchItem;
import com.bytedance.android.shopping.feed.utils.CommerceButtonUtil;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class FeedProductEventTracker {
    public static final FeedProductEventTracker LIZ = new FeedProductEventTracker();

    public static boolean LJII(PromotionProductStruct promotionProductStruct) {
        PromotionProductPrivilegesStruct privilegeInfo;
        PromotionProductActivitiesStruct activities;
        GroupInfo groupInfoActivity;
        if (promotionProductStruct != null && (privilegeInfo = promotionProductStruct.getPrivilegeInfo()) != null && (activities = privilegeInfo.getActivities()) != null && (groupInfoActivity = activities.getGroupInfoActivity()) != null) {
            return groupInfoActivity.isInGroup();
        }
        return false;
    }

    public static void LJJIJLIJ(C0DE8 c0de8) {
        AnchorV3Param anchorV3ParamAl1;
        PromotionProductStruct promotionInfo;
        PromotionProductPrivilegesStruct privilegeInfo;
        List<JSONObject> tagInfoShowList;
        if (c0de8 != null) {
            ProductFeedViewModel productFeedViewModel = c0de8.LJIJ;
            if (productFeedViewModel != null) {
                anchorV3ParamAl1 = productFeedViewModel.al1();
            } else {
                anchorV3ParamAl1 = null;
                if (c0de8 == null) {
                    return;
                }
            }
            Promotion promotionLJFF = c0de8.LJFF();
            if (promotionLJFF != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (privilegeInfo = promotionInfo.getPrivilegeInfo()) != null && (tagInfoShowList = privilegeInfo.getTagInfoShowList()) != null) {
                Iterator<T> it = tagInfoShowList.iterator();
                while (it.hasNext()) {
                    Single.fromCallable(new ACallableS27S0400000_7(2, (JSONObject) it.next(), c0de8, anchorV3ParamAl1, 4)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x006e A[PHI: r8
      0x006e: PHI (r8v2 java.lang.String) = (r8v0 java.lang.String), (r8v3 java.lang.String) binds: [B:46:0x006c, B:44:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0095 A[PHI: r10
      0x0095: PHI (r10v3 java.lang.String) = (r10v0 java.lang.String), (r10v4 java.lang.String) binds: [B:61:0x0093, B:59:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x009b A[PHI: r10
      0x009b: PHI (r10v2 java.lang.String) = (r10v0 java.lang.String), (r10v3 java.lang.String) binds: [B:61:0x0093, B:63:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIILL(X.C0DE8 r14) {
        /*
            r3 = 0
            if (r14 == 0) goto Lbd
            com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel r0 = r14.LJIJ
            if (r0 == 0) goto Lbd
            com.bytedance.android.shopping.anchorv3.AnchorV3Param r2 = r0.al1()
        Lb:
            java.lang.String r13 = ""
            if (r2 == 0) goto Lba
            java.lang.String r0 = r2.getEntranceInfo()
            if (r0 == 0) goto Lba
            org.json.JSONObject r1 = com.bytedance.android.ec.core.utils.StringExtensionsKt.toJSONObjectOrNull(r0)
            if (r1 == 0) goto Lba
            java.lang.String r0 = "product_source_page"
            java.lang.String r12 = r1.optString(r0, r13)
            if (r12 != 0) goto L24
            r12 = r13
        L24:
            int r0 = X.C337190D3q.LIZ
            X.0DE7 r4 = new X.0DE7
            if (r14 == 0) goto L42
            com.bytedance.android.ec.model.inflowfeed.Promotion r0 = r14.LJFF()
            if (r0 == 0) goto L42
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r0 = r0.getPromotionInfo()
            if (r0 == 0) goto L42
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct r0 = r0.getBaseInfo()
            if (r0 == 0) goto L42
            java.lang.String r5 = r0.getProductId()
            if (r5 != 0) goto L43
        L42:
            r5 = r13
        L43:
            r1 = 1
            if (r14 == 0) goto Lb8
            boolean r0 = r14.LJIJJLI
            if (r0 != r1) goto Lb8
            java.lang.String r6 = "guess_you_like_product"
        L4c:
            if (r2 == 0) goto L54
            java.lang.String r7 = r2.getAuthorId()
            if (r7 != 0) goto L55
        L54:
            r7 = r13
        L55:
            if (r14 == 0) goto L6b
            com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel r0 = r14.LJIJ
            if (r0 == 0) goto L6b
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r0 = r0.j
            if (r0 == 0) goto L6b
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct r0 = r0.getBaseInfo()
            if (r0 == 0) goto L6b
            java.lang.String r8 = r0.getPromotionId()
            if (r8 != 0) goto L6e
        L6b:
            r8 = r13
            if (r14 == 0) goto L80
        L6e:
            com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel r0 = r14.LJIJ
            if (r0 == 0) goto L80
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r0 = r0.j
            if (r0 == 0) goto L80
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct r0 = r0.getBaseInfo()
            if (r0 == 0) goto L80
            java.lang.Integer r3 = r0.getPromotionSource()
        L80:
            java.lang.String r9 = java.lang.String.valueOf(r3)
            if (r2 == 0) goto L92
            java.lang.Integer r0 = r2.getFollowStatus()
            if (r0 == 0) goto L92
            java.lang.String r10 = r0.toString()
            if (r10 != 0) goto L95
        L92:
            r10 = r13
            if (r2 == 0) goto L9b
        L95:
            java.lang.String r11 = r2.getVideoId()
            if (r11 != 0) goto L9c
        L9b:
            r11 = r13
        L9c:
            if (r14 == 0) goto La8
            boolean r0 = r14.LJIJJLI
            if (r0 != r1) goto La8
            java.lang.String r13 = "guess_you_like"
        La4:
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
        La8:
            if (r2 == 0) goto La4
            com.bytedance.android.shopping.api.anchorv3.ECLogExtraData r0 = r2.getLogExtraData()
            if (r0 == 0) goto La4
            java.lang.String r0 = r0.getEComEntranceForm()
            if (r0 == 0) goto La4
            r13 = r0
            goto La4
        Lb8:
            r6 = r13
            goto L4c
        Lba:
            r12 = r13
            goto L24
        Lbd:
            r2 = r3
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.event.FeedProductEventTracker.LJIILL(X.0DE8):void");
    }

    public static String LJFF(C0DE8 c0de8, String btmPoint) {
        int i;
        Intrinsics.checkNotNullParameter(btmPoint, "btmPoint");
        if (c0de8 != null) {
            i = c0de8.LJIL;
        } else {
            i = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(btmPoint);
        sb.append("_i");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public static void LIZ(C340730DHg c340730DHg, PromotionProductStruct promotionProductStruct) {
        PromotionProductExtraStruct extraInfo;
        String logExtra;
        JSONObject jSONObjectOrNull;
        if (ECSettingKeys.getENABLE_STANDARD_TRACK_PARAMS_REFACTOR() && promotionProductStruct != null && (extraInfo = promotionProductStruct.getExtraInfo()) != null && (logExtra = extraInfo.getLogExtra()) != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(logExtra)) != null) {
            c340730DHg.H2 = jSONObjectOrNull.optString("standard_track_param");
            c340730DHg.P2 = jSONObjectOrNull.optString("standard_product_marketing_param");
        }
    }

    public static Map LJI(C0DE8 c0de8, String str) {
        AnchorV3Param anchorV3ParamAl1;
        String videoId;
        String creativeId;
        String adType;
        String authorId;
        ProductFeedViewModel productFeedViewModel;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str2 = null;
        if (c0de8 != null && (productFeedViewModel = c0de8.LJIJ) != null) {
            anchorV3ParamAl1 = productFeedViewModel.al1();
        } else {
            anchorV3ParamAl1 = null;
        }
        String str3 = "";
        if (anchorV3ParamAl1 == null || (videoId = anchorV3ParamAl1.getVideoId()) == null) {
            videoId = "";
        }
        linkedHashMap.put("group_id", videoId);
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("request_id", str);
        if (anchorV3ParamAl1 != null && (authorId = anchorV3ParamAl1.getAuthorId()) != null) {
            str3 = authorId;
        }
        linkedHashMap.put("author_id", str3);
        if (anchorV3ParamAl1 != null) {
            ECAdLogExtra adLogExtra = anchorV3ParamAl1.getAdLogExtra();
            if (adLogExtra != null) {
                creativeId = adLogExtra.getCreativeId();
            } else {
                creativeId = null;
            }
            if (creativeId != null && creativeId.length() != 0) {
                linkedHashMap.put("cid", creativeId);
            }
            if (anchorV3ParamAl1 != null && (adType = anchorV3ParamAl1.getAdType()) != null && adType.length() != 0) {
                str2 = adType;
            }
        }
        if (str2 != null) {
            linkedHashMap.put("ad_type", str2);
            return linkedHashMap;
        }
        linkedHashMap.put("ad_type", "0");
        return linkedHashMap;
    }

    public static void LJIIIIZZ(Context context, C0DE8 c0de8) {
        PromotionProductStruct promotionInfo;
        Promotion promotionLJFF;
        Boolean boolValueOf = null;
        if (c0de8 != null && (promotionLJFF = c0de8.LJFF()) != null) {
            promotionInfo = promotionLJFF.getPromotionInfo();
        } else {
            promotionInfo = null;
            if (c0de8 != null) {
            }
            Single.fromCallable(new ACallableS9S0500000_7(2, context, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ecom_group_type", "product_id"}), promotionInfo, boolValueOf, 0)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
        }
        boolValueOf = Boolean.valueOf(c0de8.LJIJJLI);
        Single.fromCallable(new ACallableS9S0500000_7(2, context, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ecom_group_type", "product_id"}), promotionInfo, boolValueOf, 0)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
    }

    public static void LJJIIJZLJL(Context context, C0DE8 c0de8) {
        Single.fromCallable(new ACallableS27S0400000_7(2, context, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"product_id", "commodity_id", "commodity_type"}), c0de8, 3)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0043 A[PHI: r5
      0x0043: PHI (r5v3 java.lang.String) = (r5v0 java.lang.String), (r5v4 java.lang.String) binds: [B:27:0x0041, B:25:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x006c A[PHI: r8
      0x006c: PHI (r8v3 java.lang.String) = (r8v0 java.lang.String), (r8v4 java.lang.String) binds: [B:45:0x006a, B:43:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x008d A[PHI: r10
      0x008d: PHI (r10v2 java.lang.String) = (r10v0 java.lang.String), (r10v3 java.lang.String) binds: [B:58:0x008b, B:56:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00a1 A[PHI: r8
      0x00a1: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v3 java.lang.String), (r8v3 java.lang.String), (r8v3 java.lang.String) binds: [B:45:0x006a, B:47:0x006e, B:49:0x0072, B:51:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00a3 A[PHI: r5
      0x00a3: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String) binds: [B:27:0x0041, B:29:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJJIL(android.content.Context r13, X.C0DE8 r14) {
        /*
            r1 = 0
            if (r14 == 0) goto La8
            com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel r0 = r14.LJIJ
            if (r0 == 0) goto La8
            com.bytedance.android.shopping.anchorv3.AnchorV3Param r3 = r0.al1()
        Lb:
            java.lang.String r12 = ""
            if (r3 == 0) goto La5
            java.lang.String r0 = r3.getEntranceInfo()
            if (r0 == 0) goto La5
            org.json.JSONObject r2 = com.bytedance.android.ec.core.utils.StringExtensionsKt.toJSONObjectOrNull(r0)
            if (r2 == 0) goto La5
            java.lang.String r0 = "product_source_page"
            java.lang.String r11 = r2.optString(r0, r12)
            if (r11 != 0) goto L24
            r11 = r12
        L24:
            X.0DHy r4 = new X.0DHy
            if (r14 == 0) goto L40
            com.bytedance.android.ec.model.inflowfeed.Promotion r0 = r14.LJFF()
            if (r0 == 0) goto L40
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r0 = r0.getPromotionInfo()
            if (r0 == 0) goto L40
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct r0 = r0.getBaseInfo()
            if (r0 == 0) goto L40
            java.lang.String r5 = r0.getProductId()
            if (r5 != 0) goto L43
        L40:
            r5 = r12
            if (r14 == 0) goto La3
        L43:
            boolean r2 = r14.LJIJJLI
            r0 = 1
            if (r2 != r0) goto La3
            java.lang.String r6 = "guess_you_like_product"
        L4a:
            if (r3 == 0) goto L52
            java.lang.String r7 = r3.getAuthorId()
            if (r7 != 0) goto L53
        L52:
            r7 = r12
        L53:
            if (r14 == 0) goto L69
            com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel r0 = r14.LJIJ
            if (r0 == 0) goto L69
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r0 = r0.j
            if (r0 == 0) goto L69
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct r0 = r0.getBaseInfo()
            if (r0 == 0) goto L69
            java.lang.String r8 = r0.getPromotionId()
            if (r8 != 0) goto L6c
        L69:
            r8 = r12
            if (r14 == 0) goto La1
        L6c:
            com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel r0 = r14.LJIJ
            if (r0 == 0) goto La1
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r0 = r0.j
            if (r0 == 0) goto La1
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct r0 = r0.getBaseInfo()
            if (r0 == 0) goto La1
            java.lang.Integer r0 = r0.getPromotionSource()
        L7e:
            java.lang.String r9 = java.lang.String.valueOf(r0)
            if (r3 == 0) goto L8a
            java.lang.String r10 = r3.getVideoId()
            if (r10 != 0) goto L8d
        L8a:
            r10 = r12
            if (r3 == 0) goto L9a
        L8d:
            com.bytedance.android.shopping.api.anchorv3.ECLogExtraData r0 = r3.getLogExtraData()
            if (r0 == 0) goto L9a
            java.lang.String r0 = r0.getEnterFrom()
            if (r0 == 0) goto L9a
            r12 = r0
        L9a:
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            X.C0D93.LIZJ(r4, r13, r1)
            return
        La1:
            r0 = r1
            goto L7e
        La3:
            r6 = r12
            goto L4a
        La5:
            r11 = r12
            goto L24
        La8:
            r3 = r1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.event.FeedProductEventTracker.LJJJIL(android.content.Context, X.0DE8):void");
    }

    public static void LJJIJIL(Context context, C0DE8 c0de8) {
        AnchorV3Param anchorV3ParamAl1;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String eComEntranceForm;
        ECLogExtraData logExtraData;
        Integer numValueOf;
        String promotionId;
        Integer promotionSource;
        String str;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        String productId;
        Promotion promotionLJFF2;
        PromotionProductStruct promotionInfo2;
        PromotionProductAuthorEntriesStruct entryInfo;
        ProductLeaderBoardEntryStruct leaderBoardEntry;
        Integer rank;
        Promotion promotionLJFF3;
        PromotionProductStruct promotionInfo3;
        PromotionProductBaseStruct baseInfo2;
        Promotion promotionLJFF4;
        PromotionProductStruct promotionInfo4;
        PromotionProductBaseStruct baseInfo3;
        Promotion promotionLJFF5;
        PromotionProductStruct promotionInfo5;
        PromotionProductExtraStruct extraInfo;
        String logExtra;
        JSONObject jSONObjectOrNull;
        String entranceInfo;
        JSONObject jSONObjectOrNull2;
        ProductFeedViewModel productFeedViewModel;
        String string = null;
        if (c0de8 != null && (productFeedViewModel = c0de8.LJIJ) != null) {
            anchorV3ParamAl1 = productFeedViewModel.al1();
        } else {
            anchorV3ParamAl1 = null;
        }
        String str2 = "";
        if (anchorV3ParamAl1 == null || (entranceInfo = anchorV3ParamAl1.getEntranceInfo()) == null || (jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(entranceInfo)) == null || (strOptString = jSONObjectOrNull2.optString("product_source_page", "")) == null) {
            strOptString = "";
        }
        if (c0de8 == null || (promotionLJFF5 = c0de8.LJFF()) == null || (promotionInfo5 = promotionLJFF5.getPromotionInfo()) == null || (extraInfo = promotionInfo5.getExtraInfo()) == null || (logExtra = extraInfo.getLogExtra()) == null || (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(logExtra)) == null) {
            strOptString2 = "";
            strOptString3 = "";
        } else {
            strOptString3 = jSONObjectOrNull.optString("inflow_list_type", "");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            strOptString2 = jSONObjectOrNull.optString("rank_id", "");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        }
        C0DDL c0ddl = new C0DDL();
        c0ddl.a = "product_flow_page";
        if (c0de8 != null && c0de8.LJIJJLI) {
            eComEntranceForm = "guess_you_like";
        } else if (anchorV3ParamAl1 == null || (logExtraData = anchorV3ParamAl1.getLogExtraData()) == null || (eComEntranceForm = logExtraData.getEComEntranceForm()) == null) {
            eComEntranceForm = "";
        }
        c0ddl.b = eComEntranceForm;
        if (c0de8 != null) {
            numValueOf = Integer.valueOf(c0de8.LJIL);
        } else {
            numValueOf = null;
        }
        c0ddl.c = String.valueOf(numValueOf);
        if (c0de8 == null || (promotionLJFF4 = c0de8.LJFF()) == null || (promotionInfo4 = promotionLJFF4.getPromotionInfo()) == null || (baseInfo3 = promotionInfo4.getBaseInfo()) == null || (promotionId = baseInfo3.getPromotionId()) == null) {
            promotionId = "";
        }
        c0ddl.d = promotionId;
        if (c0de8 != null && (promotionLJFF3 = c0de8.LJFF()) != null && (promotionInfo3 = promotionLJFF3.getPromotionInfo()) != null && (baseInfo2 = promotionInfo3.getBaseInfo()) != null) {
            promotionSource = baseInfo2.getPromotionSource();
        } else {
            promotionSource = null;
        }
        c0ddl.e = String.valueOf(promotionSource);
        c0ddl.f = strOptString;
        if (c0de8 == null || !c0de8.LJIJJLI) {
            str = "";
        } else {
            str = "guess_you_like_product";
        }
        c0ddl.g = str;
        c0ddl.h = "product_card";
        if (c0de8 != null && (promotionLJFF2 = c0de8.LJFF()) != null && (promotionInfo2 = promotionLJFF2.getPromotionInfo()) != null && (entryInfo = promotionInfo2.getEntryInfo()) != null && (leaderBoardEntry = entryInfo.getLeaderBoardEntry()) != null && (rank = leaderBoardEntry.getRank()) != null) {
            string = rank.toString();
        }
        c0ddl.i = string;
        c0ddl.j = strOptString3;
        c0ddl.k = strOptString2;
        if (c0de8 != null && (promotionLJFF = c0de8.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null && (productId = baseInfo.getProductId()) != null) {
            str2 = productId;
        }
        c0ddl.l = str2;
        C0D93.LIZJ(c0ddl, context, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"product_id", "commodity_id"}));
    }

    public static void LJJIJL(Context context, C0DE8 c0de8) {
        AnchorV3Param anchorV3ParamAl1;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String eComEntranceForm;
        ECLogExtraData logExtraData;
        Integer numValueOf;
        String promotionId;
        Integer promotionSource;
        String str;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        String productId;
        Promotion promotionLJFF2;
        PromotionProductStruct promotionInfo2;
        PromotionProductAuthorEntriesStruct entryInfo;
        ProductLeaderBoardEntryStruct leaderBoardEntry;
        Integer rank;
        Promotion promotionLJFF3;
        PromotionProductStruct promotionInfo3;
        PromotionProductBaseStruct baseInfo2;
        Promotion promotionLJFF4;
        PromotionProductStruct promotionInfo4;
        PromotionProductBaseStruct baseInfo3;
        Promotion promotionLJFF5;
        PromotionProductStruct promotionInfo5;
        PromotionProductExtraStruct extraInfo;
        String logExtra;
        JSONObject jSONObjectOrNull;
        String entranceInfo;
        JSONObject jSONObjectOrNull2;
        ProductFeedViewModel productFeedViewModel;
        String string = null;
        if (c0de8 != null && (productFeedViewModel = c0de8.LJIJ) != null) {
            anchorV3ParamAl1 = productFeedViewModel.al1();
        } else {
            anchorV3ParamAl1 = null;
        }
        String str2 = "";
        if (anchorV3ParamAl1 == null || (entranceInfo = anchorV3ParamAl1.getEntranceInfo()) == null || (jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(entranceInfo)) == null || (strOptString = jSONObjectOrNull2.optString("product_source_page", "")) == null) {
            strOptString = "";
        }
        if (c0de8 == null || (promotionLJFF5 = c0de8.LJFF()) == null || (promotionInfo5 = promotionLJFF5.getPromotionInfo()) == null || (extraInfo = promotionInfo5.getExtraInfo()) == null || (logExtra = extraInfo.getLogExtra()) == null || (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(logExtra)) == null) {
            strOptString2 = "";
            strOptString3 = "";
        } else {
            strOptString3 = jSONObjectOrNull.optString("inflow_list_type", "");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            strOptString2 = jSONObjectOrNull.optString("rank_id", "");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        }
        C0DDK c0ddk = new C0DDK();
        c0ddk.a = "product_flow_page";
        if (c0de8 != null && c0de8.LJIJJLI) {
            eComEntranceForm = "guess_you_like";
        } else if (anchorV3ParamAl1 == null || (logExtraData = anchorV3ParamAl1.getLogExtraData()) == null || (eComEntranceForm = logExtraData.getEComEntranceForm()) == null) {
            eComEntranceForm = "";
        }
        c0ddk.b = eComEntranceForm;
        if (c0de8 != null) {
            numValueOf = Integer.valueOf(c0de8.LJIL);
        } else {
            numValueOf = null;
        }
        c0ddk.c = String.valueOf(numValueOf);
        if (c0de8 == null || (promotionLJFF4 = c0de8.LJFF()) == null || (promotionInfo4 = promotionLJFF4.getPromotionInfo()) == null || (baseInfo3 = promotionInfo4.getBaseInfo()) == null || (promotionId = baseInfo3.getPromotionId()) == null) {
            promotionId = "";
        }
        c0ddk.d = promotionId;
        if (c0de8 != null && (promotionLJFF3 = c0de8.LJFF()) != null && (promotionInfo3 = promotionLJFF3.getPromotionInfo()) != null && (baseInfo2 = promotionInfo3.getBaseInfo()) != null) {
            promotionSource = baseInfo2.getPromotionSource();
        } else {
            promotionSource = null;
        }
        c0ddk.e = String.valueOf(promotionSource);
        c0ddk.f = strOptString;
        if (c0de8 == null || !c0de8.LJIJJLI) {
            str = "";
        } else {
            str = "guess_you_like_product";
        }
        c0ddk.g = str;
        c0ddk.h = "product_card";
        if (c0de8 != null && (promotionLJFF2 = c0de8.LJFF()) != null && (promotionInfo2 = promotionLJFF2.getPromotionInfo()) != null && (entryInfo = promotionInfo2.getEntryInfo()) != null && (leaderBoardEntry = entryInfo.getLeaderBoardEntry()) != null && (rank = leaderBoardEntry.getRank()) != null) {
            string = rank.toString();
        }
        c0ddk.i = string;
        c0ddk.j = strOptString3;
        c0ddk.k = strOptString2;
        if (c0de8 != null && (promotionLJFF = c0de8.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null && (productId = baseInfo.getProductId()) != null) {
            str2 = productId;
        }
        c0ddk.l = str2;
        C0D93.LIZJ(c0ddk, context, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"product_id", "commodity_id"}));
    }

    public static void LJJIJIIJIL(Context context, String eventName, TopicItemInfo topicItemInfo) {
        String id;
        String name;
        String labelInfo;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C0DI1 c0di1 = new C0DI1(eventName);
        if (topicItemInfo != null) {
            id = topicItemInfo.getId();
        } else {
            id = null;
        }
        c0di1.a = id;
        if (topicItemInfo != null) {
            name = topicItemInfo.getName();
        } else {
            name = null;
        }
        c0di1.b = name;
        if (topicItemInfo != null) {
            labelInfo = topicItemInfo.getLabelInfo();
        } else {
            labelInfo = null;
        }
        c0di1.c = labelInfo;
        C0D93.LIZJ(c0di1, context, null);
    }

    public static void LJJII(final Context context, final C0DE8 c0de8, final SearchItem searchItem) {
        Intrinsics.checkNotNullParameter(searchItem, "searchItem");
        final int i = 4;
        Single.fromCallable(new Callable() { // from class: X.0DJd
            public final /* synthetic */ String c = "trending_words_show";

            @Override // java.util.concurrent.Callable
            public final Object call() {
                Integer numValueOf;
                String str;
                String str2;
                String sourcePage;
                String str3;
                String str4;
                Long productId;
                ProductFeedViewModel productFeedViewModel;
                AnchorV3Param anchorV3ParamAl1;
                AnchorV3PromotionRequestParam requestParam;
                ProductFeedViewModel productFeedViewModel2;
                InnerFlowPageStyleDTO innerFlowPageStyleDTO;
                PageStyle pageStyle;
                C0DHV c0dhvLJIIIIZZ;
                C0DK2 c0dk2LJIILJJIL;
                ArrayList<SearchItem> arrayListLIZJ;
                C341300DJl c341300DJl = new C341300DJl(this.c);
                C0DE8 c0de82 = c0de8;
                if (c0de82 != null && (c0dhvLJIIIIZZ = c0de82.LJIIIIZZ()) != null && (c0dk2LJIILJJIL = c0dhvLJIIIIZZ.LJIILJJIL()) != null && (arrayListLIZJ = c0dk2LJIILJJIL.LIZJ()) != null) {
                    numValueOf = Integer.valueOf(arrayListLIZJ.indexOf(searchItem));
                } else {
                    numValueOf = null;
                }
                c341300DJl.a = numValueOf;
                c341300DJl.b = searchItem.getKeyword();
                C0DE8 c0de83 = c0de8;
                if (c0de83 != null && (productFeedViewModel2 = c0de83.LJIJ) != null && (innerFlowPageStyleDTO = productFeedViewModel2.z) != null && (pageStyle = innerFlowPageStyleDTO.getPageStyle()) != null && pageStyle.searchCardWithPicture()) {
                    str = "inflow_search_product_trending";
                } else {
                    str = "inflow_search_product_trending_tag";
                }
                c341300DJl.d = str;
                C0DE8 c0de84 = c0de8;
                if (c0de84 != null) {
                    str2 = c0de84.LJJII;
                } else {
                    str2 = null;
                }
                c341300DJl.c = str2;
                String queryId = searchItem.getQueryId();
                if (queryId == null) {
                    queryId = "";
                }
                c341300DJl.e = queryId;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("product_flow_page_");
                C0DE8 c0de85 = c0de8;
                if (c0de85 != null && (productFeedViewModel = c0de85.LJIJ) != null && (anchorV3ParamAl1 = productFeedViewModel.al1()) != null && (requestParam = anchorV3ParamAl1.getRequestParam()) != null) {
                    sourcePage = requestParam.getSourcePage();
                } else {
                    sourcePage = null;
                }
                sb.append(sourcePage);
                c341300DJl.f = StringBuilderCache.release(sb);
                C0DE8 c0de86 = c0de8;
                if (c0de86 != null) {
                    str3 = c0de86.LJJI;
                } else {
                    str3 = null;
                }
                c341300DJl.g = str3;
                if (c0de86 != null) {
                    str4 = c0de86.LJJIFFI;
                } else {
                    str4 = null;
                }
                c341300DJl.h = str4;
                SearchItem searchItem2 = searchItem;
                if (searchItem2 != null) {
                    productId = searchItem2.getProductId();
                } else {
                    productId = null;
                }
                c341300DJl.i = String.valueOf(productId);
                Integer num = i;
                if (num != null) {
                    if (num.intValue() == 2) {
                        C0D93.LIZ(c341300DJl, context, null);
                    } else if (num.intValue() == 0) {
                        C0D93.LIZIZ(c341300DJl, context);
                    }
                }
                c341300DJl.buildLogParams();
                InterfaceC330220CqH.LIZ.getClass();
                c341300DJl.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                return c341300DJl;
            }
        }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
    }

    public static void LJJIJIIJI(Context context, C0DE8 c0de8, String str) {
        Single.fromCallable(new ACallableS11S1300000_7(context, c0de8, 2, str, 0)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
    }

    public static void LJJJJI(C0DE8 c0de8, Boolean bool, Context context) {
        ProductFeedViewModel productFeedViewModel;
        if (c0de8 != null && (productFeedViewModel = c0de8.LJIJ) != null) {
            Single.fromCallable(new ACallableS9S0500000_7(2, context, productFeedViewModel, c0de8, bool, 2)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
        }
    }

    public static void LJIJ(Context context, AnchorV3Param anchorV3Param, String str) {
        PromotionProductStruct currentPromotion;
        String promotionLogId;
        String inflowRecommendType;
        boolean z;
        String str2;
        String promotionLogId2;
        String inflowRecommendType2;
        ECLogExtraData logExtraData;
        ECAnchorV3ExtraData anchorV3ExtraData;
        String rawCreativeId;
        ECLogExtraData logExtraData2;
        ECAnchorV3ExtraData anchorV3ExtraData2;
        if (anchorV3Param != null) {
            currentPromotion = anchorV3Param.getCurrentPromotion();
        } else {
            currentPromotion = null;
        }
        C0DF8 c0df8 = new C0DF8();
        if (anchorV3Param != null && (anchorV3ExtraData2 = anchorV3Param.getAnchorV3ExtraData()) != null) {
            promotionLogId = anchorV3ExtraData2.getPromotionLogId();
        } else {
            promotionLogId = null;
        }
        c0df8.a = promotionLogId;
        if (anchorV3Param != null && (logExtraData2 = anchorV3Param.getLogExtraData()) != null) {
            inflowRecommendType = logExtraData2.getInflowRecommendType();
        } else {
            inflowRecommendType = null;
        }
        c0df8.b = String.valueOf(inflowRecommendType);
        c0df8.c = str;
        if (currentPromotion != null && C338740D9p.LIZ(currentPromotion).LIZ) {
            z = true;
        } else {
            z = false;
        }
        String str3 = ProfileManager.VERSION;
        if (!z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        c0df8.e = str2;
        if (anchorV3Param != null && (rawCreativeId = anchorV3Param.getRawCreativeId()) != null) {
            c0df8.f = rawCreativeId;
        }
        C0D93.LIZJ(c0df8, context, null);
        IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
        if (iECMonitorService != null) {
            JSONObject jSONObject = new JSONObject();
            if (anchorV3Param != null && (anchorV3ExtraData = anchorV3Param.getAnchorV3ExtraData()) != null) {
                promotionLogId2 = anchorV3ExtraData.getPromotionLogId();
            } else {
                promotionLogId2 = null;
            }
            jSONObject.put("log_id", promotionLogId2);
            jSONObject.put("status", 0);
            if (anchorV3Param != null && (logExtraData = anchorV3Param.getLogExtraData()) != null) {
                inflowRecommendType2 = logExtraData.getInflowRecommendType();
            } else {
                inflowRecommendType2 = null;
            }
            jSONObject.put("inflow_recommend_type", String.valueOf(inflowRecommendType2));
            jSONObject.put("inflow_product_card_mode", str);
            if (currentPromotion == null || !C338740D9p.LIZ(currentPromotion).LIZ) {
                str3 = "0";
            }
            jSONObject.put("video_product_is_unsale", str3);
            iECMonitorService.monitorEvent("ec_perf_page_show_video_product_flow", jSONObject, null, null);
        }
    }

    public static void LJJIII(Context context, C0DE8 c0de8, SearchItem searchItem) {
        Intrinsics.checkNotNullParameter(searchItem, "searchItem");
        Single singleObserveOn = Single.fromCallable(new ACallableS27S0400000_7(4, context, c0de8, searchItem, 2)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io());
        AFLambdaS359S0000000_7 aFLambdaS359S0000000_7 = AFLambdaS359S0000000_7.get$arr$(182);
        AConsumerS95S0100000_7 aConsumerS95S0100000_7 = new AConsumerS95S0100000_7((Function1) aFLambdaS359S0000000_7, 60);
        AFLambdaS359S0000000_7 aFLambdaS359S0000000_72 = AFLambdaS359S0000000_7.get$arr$(183);
        singleObserveOn.subscribe(aConsumerS95S0100000_7, new AConsumerS95S0100000_7((Function1) aFLambdaS359S0000000_72, 60));
        Single.fromCallable(new ACallableS9S0500000_7(2, context, CollectionsKt__CollectionsJVMKt.listOf("product_id"), c0de8, searchItem, 1)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) aFLambdaS359S0000000_7, 60), new AConsumerS95S0100000_7((Function1) aFLambdaS359S0000000_72, 60));
    }

    public static void LJJJJLI(final Context context, final C0DE8 c0de8, final String eventName) throws JSONException {
        ProductFeedViewModel productFeedViewModel;
        final AnchorV3Param anchorV3ParamAl1;
        String strOptString;
        String str;
        String productId;
        String str2;
        PromotionProductPriceStruct productPrice;
        PromotionProductPriceStruct productPrice2;
        PromotionProductPriceStruct productPrice3;
        PromotionProductPriceStruct productPrice4;
        String str3;
        PromotionProductStruct promotionInfo;
        PromotionProductStruct promotionInfo2;
        PromotionProductStruct promotionInfo3;
        PromotionProductStruct promotionInfo4;
        PromotionProductStruct promotionInfo5;
        PromotionProductBaseStruct baseInfo;
        JSONObject jSONObjectOrNull;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(context, "context");
        if (c0de8 != null) {
            final boolean z = true;
            if (!c0de8.LJIJJLI) {
                z = false;
            }
            if (c0de8 != null && (productFeedViewModel = c0de8.LJIJ) != null && (anchorV3ParamAl1 = productFeedViewModel.al1()) != null) {
                if (anchorV3ParamAl1.isOptInflowCode()) {
                    final int i = 2;
                    Single.fromCallable(new Callable() { // from class: X.0DHe
                        @Override // java.util.concurrent.Callable
                        public final Object call() throws JSONException {
                            String strOptString2;
                            String str4;
                            String productId2;
                            String str5;
                            PromotionProductPriceStruct productPrice5;
                            PromotionProductPriceStruct productPrice6;
                            PromotionProductPriceStruct productPrice7;
                            PromotionProductPriceStruct productPrice8;
                            Fragment fragment;
                            String str6;
                            PromotionProductStruct promotionInfo6;
                            PromotionProductStruct promotionInfo7;
                            PromotionProductStruct promotionInfo8;
                            PromotionProductStruct promotionInfo9;
                            PromotionProductStruct promotionInfo10;
                            PromotionProductBaseStruct baseInfo2;
                            JSONObject jSONObjectOrNull2;
                            C340800DHn c340800DHn = new C340800DHn(eventName);
                            c340800DHn.a = c0de8.LJIJJ;
                            String entranceInfo = anchorV3ParamAl1.getEntranceInfo();
                            if (entranceInfo != null && (jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(entranceInfo)) != null) {
                                strOptString2 = jSONObjectOrNull2.optString("carrier_source");
                            } else {
                                strOptString2 = null;
                            }
                            c340800DHn.f = strOptString2;
                            c340800DHn.d = anchorV3ParamAl1.getRequestParam().getItemId();
                            c340800DHn.b = "product_flow_page";
                            if (z) {
                                str4 = "guess_you_like_product";
                            } else {
                                str4 = null;
                            }
                            c340800DHn.e = str4;
                            Promotion promotionLJFF = c0de8.LJFF();
                            if (promotionLJFF != null && (promotionInfo10 = promotionLJFF.getPromotionInfo()) != null && (baseInfo2 = promotionInfo10.getBaseInfo()) != null) {
                                productId2 = baseInfo2.getProductId();
                            } else {
                                productId2 = null;
                            }
                            c340800DHn.c = productId2;
                            if (z) {
                                str5 = "product_card";
                            } else {
                                str5 = UGCMonitor.TYPE_VIDEO;
                            }
                            c340800DHn.g = str5;
                            C0DE8 c0de82 = c0de8;
                            c340800DHn.h = c0de82.LJJIIJZLJL;
                            Promotion promotionLJFF2 = c0de82.LJFF();
                            if (promotionLJFF2 != null && (promotionInfo9 = promotionLJFF2.getPromotionInfo()) != null) {
                                productPrice5 = promotionInfo9.getProductPrice();
                            } else {
                                productPrice5 = null;
                            }
                            c340800DHn.i = String.valueOf(C0DAJ.LJFF(productPrice5));
                            Promotion promotionLJFF3 = c0de8.LJFF();
                            if (promotionLJFF3 != null && (promotionInfo8 = promotionLJFF3.getPromotionInfo()) != null) {
                                productPrice6 = promotionInfo8.getProductPrice();
                            } else {
                                productPrice6 = null;
                            }
                            c340800DHn.j = String.valueOf(C0DAJ.LJIIJ(productPrice6));
                            Promotion promotionLJFF4 = c0de8.LJFF();
                            if (promotionLJFF4 != null && (promotionInfo7 = promotionLJFF4.getPromotionInfo()) != null) {
                                productPrice7 = promotionInfo7.getProductPrice();
                            } else {
                                productPrice7 = null;
                            }
                            c340800DHn.k = String.valueOf(C0DAJ.LJIIIZ(productPrice7));
                            Promotion promotionLJFF5 = c0de8.LJFF();
                            if (promotionLJFF5 != null && (promotionInfo6 = promotionLJFF5.getPromotionInfo()) != null) {
                                productPrice8 = promotionInfo6.getProductPrice();
                            } else {
                                productPrice8 = null;
                            }
                            c340800DHn.l = String.valueOf(C0DAJ.LJI(productPrice8));
                            JSONObject jSONObject = new JSONObject();
                            String strRelease = "";
                            if (Intrinsics.areEqual(eventName, "click_wish_button")) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("");
                                if (c0de8.LJIJJLI) {
                                    str6 = "c3865.d90626";
                                } else {
                                    str6 = "c4701.d43041";
                                }
                                sb.append(str6);
                                strRelease = StringBuilderCache.release(sb);
                            }
                            ProductFeedViewModel productFeedViewModel2 = c0de8.LJIJ;
                            if (productFeedViewModel2 != null) {
                                fragment = productFeedViewModel2.g;
                            } else {
                                fragment = null;
                            }
                            BtmSDK btmSDK = BtmSDK.INSTANCE;
                            PageFinder pageFinderVia = PageFinder.via(fragment);
                            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                            for (Map.Entry<String, Object> entry : btmSDK.createReportParams(strRelease, pageFinderVia).entrySet()) {
                                jSONObject.put(entry.getKey(), entry.getValue());
                            }
                            c340800DHn.appendParam(StringExtensionsKt.toMap(jSONObject));
                            Integer num = i;
                            if (num != null) {
                                if (num.intValue() == 2) {
                                    C0D93.LIZ(c340800DHn, context, null);
                                } else if (num.intValue() == 0) {
                                    C0D93.LIZIZ(c340800DHn, context);
                                }
                            }
                            c340800DHn.buildLogParams();
                            InterfaceC330220CqH.LIZ.getClass();
                            c340800DHn.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                            return c340800DHn;
                        }
                    }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
                    return;
                }
                C340800DHn c340800DHn = new C340800DHn(eventName);
                c340800DHn.a = c0de8.LJIJJ;
                String entranceInfo = anchorV3ParamAl1.getEntranceInfo();
                Fragment fragment = null;
                if (entranceInfo != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo)) != null) {
                    strOptString = jSONObjectOrNull.optString("carrier_source");
                } else {
                    strOptString = null;
                }
                c340800DHn.f = strOptString;
                c340800DHn.d = anchorV3ParamAl1.getRequestParam().getItemId();
                c340800DHn.b = "product_flow_page";
                if (z) {
                    str = "guess_you_like_product";
                } else {
                    str = null;
                }
                c340800DHn.e = str;
                Promotion promotionLJFF = c0de8.LJFF();
                if (promotionLJFF != null && (promotionInfo5 = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo5.getBaseInfo()) != null) {
                    productId = baseInfo.getProductId();
                } else {
                    productId = null;
                }
                c340800DHn.c = productId;
                if (z) {
                    str2 = "product_card";
                } else {
                    str2 = UGCMonitor.TYPE_VIDEO;
                }
                c340800DHn.g = str2;
                c340800DHn.h = c0de8.LJJIIJZLJL;
                Promotion promotionLJFF2 = c0de8.LJFF();
                if (promotionLJFF2 != null && (promotionInfo4 = promotionLJFF2.getPromotionInfo()) != null) {
                    productPrice = promotionInfo4.getProductPrice();
                } else {
                    productPrice = null;
                }
                c340800DHn.i = String.valueOf(C0DAJ.LJFF(productPrice));
                Promotion promotionLJFF3 = c0de8.LJFF();
                if (promotionLJFF3 != null && (promotionInfo3 = promotionLJFF3.getPromotionInfo()) != null) {
                    productPrice2 = promotionInfo3.getProductPrice();
                } else {
                    productPrice2 = null;
                }
                c340800DHn.j = String.valueOf(C0DAJ.LJIIJ(productPrice2));
                Promotion promotionLJFF4 = c0de8.LJFF();
                if (promotionLJFF4 != null && (promotionInfo2 = promotionLJFF4.getPromotionInfo()) != null) {
                    productPrice3 = promotionInfo2.getProductPrice();
                } else {
                    productPrice3 = null;
                }
                c340800DHn.k = String.valueOf(C0DAJ.LJIIIZ(productPrice3));
                Promotion promotionLJFF5 = c0de8.LJFF();
                if (promotionLJFF5 != null && (promotionInfo = promotionLJFF5.getPromotionInfo()) != null) {
                    productPrice4 = promotionInfo.getProductPrice();
                } else {
                    productPrice4 = null;
                }
                c340800DHn.l = String.valueOf(C0DAJ.LJI(productPrice4));
                JSONObject jSONObject = new JSONObject();
                String strRelease = "";
                if (Intrinsics.areEqual(eventName, "click_wish_button")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("");
                    if (c0de8.LJIJJLI) {
                        str3 = "c3865.d90626";
                    } else {
                        str3 = "c4701.d43041";
                    }
                    sb.append(str3);
                    strRelease = StringBuilderCache.release(sb);
                }
                ProductFeedViewModel productFeedViewModel2 = c0de8.LJIJ;
                if (productFeedViewModel2 != null) {
                    fragment = productFeedViewModel2.g;
                }
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageFinder pageFinderVia = PageFinder.via(fragment);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                for (Map.Entry<String, Object> entry : btmSDK.createReportParams(strRelease, pageFinderVia).entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
                c340800DHn.appendParam(StringExtensionsKt.toMap(jSONObject));
                C0D93.LIZLLL(c340800DHn, context);
            }
        }
    }

    public static void LJJIIJ(Context context, String eventName, String str, boolean z) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C340920DHz c340920DHz = new C340920DHz(eventName);
        c340920DHz.a = z;
        c340920DHz.b = str;
        C0D93.LIZJ(c340920DHz, context, null);
    }

    public static void LJIILLIIL(Context context, ProductFeedViewModel productFeedViewModel, String str, String str2) {
        C340770DHk c340770DHk = new C340770DHk(str);
        AnchorV3Param anchorV3ParamAl1 = productFeedViewModel.al1();
        if (anchorV3ParamAl1 != null) {
            C0D4L c0d4l = C0D4L.LIZ;
            String sourcePage = anchorV3ParamAl1.getRequestParam().getSourcePage();
            c0d4l.getClass();
            c340770DHk.d = C0D4L.LIZ(sourcePage);
        }
        c340770DHk.e = productFeedViewModel.cl1();
        c340770DHk.a = String.valueOf(System.currentTimeMillis() - productFeedViewModel.A);
        c340770DHk.f = str2;
        JSONObject jSONObject = new JSONObject();
        PageFinder pageFinderVia = PageFinder.via(productFeedViewModel.g);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        Intrinsics.checkNotNull(pageFinderVia);
        for (Map.Entry<String, Object> entry : btmSDK.createReportParams("a1.b7365.c0.d0", pageFinderVia).entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        c340770DHk.appendParam(StringExtensionsKt.toMap(jSONObject));
        C0D93.LIZJ(c340770DHk, context, null);
    }

    public static void LJJIJ(Context context, C0DE8 c0de8, boolean z, String str) {
        Single.fromCallable(new ACallableS0S1310000_7(2, context, c0de8, z, str, 0)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
    }

    public static void LJJJ(Context context, C0DE8 c0de8, String str, String str2) {
        Single.fromCallable(new ACallableS0S2300000_7(context, c0de8, (Integer) 2, str, str2, 0)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
    }

    public static void LJJJI(Context context, C0DE8 c0de8, String str, String str2) {
        Single.fromCallable(new ACallableS0S2300000_7(context, c0de8, (Integer) 2, str, str2, 1)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
    }

    public static void LJJJJJ(Context context, ProductFeedViewModel productFeedViewModel, String eventName, String str) {
        String inflowRecommendType;
        Integer numValueOf;
        AnchorV3Param anchorV3ParamAl1;
        ECLogExtraData logExtraData;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C0DFE c0dfe = new C0DFE(eventName);
        if (productFeedViewModel != null && (anchorV3ParamAl1 = productFeedViewModel.al1()) != null && (logExtraData = anchorV3ParamAl1.getLogExtraData()) != null) {
            inflowRecommendType = logExtraData.getInflowRecommendType();
        } else {
            inflowRecommendType = null;
        }
        c0dfe.a = String.valueOf(inflowRecommendType);
        c0dfe.b = str;
        if (productFeedViewModel != null) {
            numValueOf = Integer.valueOf(productFeedViewModel.u);
        } else {
            numValueOf = null;
        }
        c0dfe.c = numValueOf;
        if (BusinessSample.getAB_DETAIL_EVENT_ASYNC_POST() == 1) {
            Single.fromCallable(new ACallableS105S0200000_7(c0dfe, context, 3)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(180), 5), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(181), 5));
        } else {
            C0D93.LIZJ(c0dfe, context, null);
        }
    }

    public static void LJIJI(Context context, Integer num, String str, String str2, String str3) {
        C340900DHx c340900DHx = new C340900DHx();
        c340900DHx.c = str;
        c340900DHx.a = num;
        c340900DHx.b = str2;
        c340900DHx.d = str3;
        C0D93.LIZJ(c340900DHx, context, null);
        IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
        if (iECMonitorService != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("log_id", str);
            jSONObject.put("status", num);
            jSONObject.put("status_msg", str2);
            jSONObject.put("is_preload", str3);
            iECMonitorService.monitorEvent("ec_perf_page_show_video_product_flow", jSONObject, null, null);
        }
    }

    public static void LJIIJ(FeedProductEventTracker feedProductEventTracker, Context context, String str, String str2, int i) {
        String str3;
        if ((i & 2) != 0) {
            str3 = "";
        } else {
            str3 = null;
        }
        if ((i & 4) != 0) {
            str = "";
        }
        if ((i & 8) != 0) {
            str2 = "full_screen";
        }
        feedProductEventTracker.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        C0DIE c0die = new C0DIE();
        c0die.a = str3;
        if (str != null && StringUtilsKt.takeIfNotEmpty(str) != null) {
            InterfaceC330220CqH.LIZ.getClass();
            c0die.appendParam("btm_id", str, C330200CqF.LIZIZ);
        }
        c0die.appendParam("inflow_cart_type", str2);
        C0D93.LIZJ(c0die, context, null);
    }

    public static void LJJIIZ(String eventName, ProductFeedViewModel vm, String str, Integer num, String str2) {
        String authorId;
        String productId;
        String currentPromotionId;
        String enterFrom;
        String itemId;
        AnchorV3PromotionRequestParam requestParam;
        AnchorV3PromotionRequestParam requestParam2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(vm, "vm");
        C340870DHu c340870DHu = new C340870DHu(eventName);
        AnchorV3Param anchorV3ParamAl1 = vm.al1();
        if (anchorV3ParamAl1 != null) {
            authorId = anchorV3ParamAl1.getAuthorId();
        } else {
            authorId = null;
        }
        c340870DHu.a = authorId;
        AnchorV3Param anchorV3ParamAl12 = vm.al1();
        if (anchorV3ParamAl12 != null) {
            productId = anchorV3ParamAl12.getProductId();
        } else {
            productId = null;
        }
        c340870DHu.b = productId;
        AnchorV3Param anchorV3ParamAl13 = vm.al1();
        if (anchorV3ParamAl13 != null) {
            currentPromotionId = anchorV3ParamAl13.getCurrentPromotionId();
        } else {
            currentPromotionId = null;
        }
        c340870DHu.c = currentPromotionId;
        AnchorV3Param anchorV3ParamAl14 = vm.al1();
        if (anchorV3ParamAl14 != null && (requestParam2 = anchorV3ParamAl14.getRequestParam()) != null) {
            enterFrom = requestParam2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        c340870DHu.d = enterFrom;
        AnchorV3Param anchorV3ParamAl15 = vm.al1();
        if (anchorV3ParamAl15 != null && (requestParam = anchorV3ParamAl15.getRequestParam()) != null) {
            itemId = requestParam.getItemId();
        } else {
            itemId = null;
        }
        c340870DHu.e = itemId;
        c340870DHu.f = str;
        c340870DHu.g = num;
        c340870DHu.h = str2;
        c340870DHu.post(null, null);
    }

    public static void LJJIL(Context context, boolean z, boolean z2, String text, int i) {
        Intrinsics.checkNotNullParameter(text, "text");
        Single.fromCallable(new ACallableS0S1221000_7(4, context, z, text, i, z2, 0)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
    }

    public static void LJJIZ(Context context, boolean z, boolean z2, String text, int i) {
        Intrinsics.checkNotNullParameter(text, "text");
        Single.fromCallable(new ACallableS0S1221000_7(4, context, z, text, i, z2, 1)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
    }

    public static void LJJJJ(FeedProductEventTracker feedProductEventTracker, Context context, String str, String str2, int i) {
        String str3;
        if ((i & 2) != 0) {
            str3 = "";
        } else {
            str3 = null;
        }
        if ((i & 4) != 0) {
            str = "";
        }
        if ((i & 8) != 0) {
            str2 = "full_screen";
        }
        feedProductEventTracker.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        C340260DFl c340260DFl = new C340260DFl();
        c340260DFl.a = str3;
        if (str != null && StringUtilsKt.takeIfNotEmpty(str) != null) {
            InterfaceC330220CqH.LIZ.getClass();
            c340260DFl.appendParam("btm_id", str, C330200CqF.LIZIZ);
        }
        c340260DFl.appendParam("inflow_cart_type", str2);
        C0D93.LIZJ(c340260DFl, context, null);
    }

    public static void LJJJJL(final C0DE8 c0de8, final Context context, final String str, final String str2, String str3) {
        final ProductFeedViewModel productFeedViewModel;
        final PromotionProductStruct promotionInfo;
        PromotionProductAuthorEntriesStruct entryInfo;
        final String str4 = str3;
        if (c0de8 != null && (productFeedViewModel = c0de8.LJIJ) != null) {
            Promotion promotionLJFF = c0de8.LJFF();
            if (promotionLJFF != null) {
                promotionInfo = promotionLJFF.getPromotionInfo();
            } else {
                promotionInfo = null;
            }
            if (!StringUtilKt.isNotNullOrEmpty(str4)) {
                if (promotionInfo != null && (entryInfo = promotionInfo.getEntryInfo()) != null && entryInfo.getShopEntry() != null) {
                    str4 = "window";
                } else {
                    str4 = "shop";
                }
            }
            final int i = 2;
            Single.fromCallable(new Callable() { // from class: X.0DAi
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String shopId;
                    String authorId;
                    String str5;
                    PromotionProductAuthorEntriesStruct entryInfo2;
                    PromotionProductShopEntryStruct shopEntry;
                    ShopBindAuthorDTO shopBindAuthor;
                    PromotionProductExtraStruct extraInfo;
                    C338940DAj c338940DAj = new C338940DAj("show_store_entrance");
                    AnchorV3Param anchorV3ParamAl1 = productFeedViewModel.al1();
                    if (anchorV3ParamAl1 != null) {
                        C0D4L c0d4l = C0D4L.LIZ;
                        String sourcePage = anchorV3ParamAl1.getRequestParam().getSourcePage();
                        c0d4l.getClass();
                        c338940DAj.e = C0D4L.LIZ(sourcePage);
                    }
                    ProductFeedViewModel productFeedViewModel2 = productFeedViewModel;
                    productFeedViewModel2.getClass();
                    c338940DAj.a = String.valueOf(System.currentTimeMillis() - productFeedViewModel2.A);
                    c338940DAj.f = C0D9W.LIZLLL(promotionInfo);
                    PromotionProductStruct promotionProductStruct = promotionInfo;
                    if (promotionProductStruct != null && (extraInfo = promotionProductStruct.getExtraInfo()) != null) {
                        shopId = extraInfo.getShopId();
                    } else {
                        shopId = null;
                    }
                    c338940DAj.g = shopId;
                    c338940DAj.h = str4;
                    PromotionProductStruct promotionProductStruct2 = promotionInfo;
                    if (promotionProductStruct2 == null || (entryInfo2 = promotionProductStruct2.getEntryInfo()) == null || (((shopEntry = entryInfo2.getShopEntry()) == null || (authorId = shopEntry.getShopAuthorId()) == null) && ((shopBindAuthor = entryInfo2.getShopBindAuthor()) == null || (authorId = shopBindAuthor.getAuthorId()) == null))) {
                        authorId = "";
                    }
                    c338940DAj.b = authorId;
                    c338940DAj.i = c0de8.LJJIIJZLJL;
                    if (StringUtilKt.isNotNullOrEmpty(str2)) {
                        str5 = str2;
                    } else if (c0de8.LJIJJLI) {
                        str5 = "product_flow_page_102";
                    } else {
                        str5 = "product_flow_page_101";
                    }
                    c338940DAj.d = str5;
                    String str6 = str;
                    if (str6 != null && StringUtilsKt.takeIfNotEmpty(str6) != null) {
                        String str7 = str;
                        InterfaceC330220CqH.LIZ.getClass();
                        c338940DAj.appendParam("btm_id", str7, C330200CqF.LIZIZ);
                    }
                    AnchorV3Param anchorV3ParamAl12 = productFeedViewModel.al1();
                    if (anchorV3ParamAl12 != null) {
                        c338940DAj.j = anchorV3ParamAl12.getRequestParam().getSourcePage();
                    }
                    Integer num = i;
                    if (num != null) {
                        if (num.intValue() == 2) {
                            C0D93.LIZ(c338940DAj, context, null);
                        } else if (num.intValue() == 0) {
                            C0D93.LIZIZ(c338940DAj, context);
                        }
                    }
                    c338940DAj.buildLogParams();
                    InterfaceC330220CqH.LIZ.getClass();
                    c338940DAj.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                    return c338940DAj;
                }
            }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJJJIZL(android.content.Context r13, X.C0DE8 r14, com.bytedance.android.ec.model.inflowfeed.Promotion r15, java.lang.String r16, java.util.Map r17) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.event.FeedProductEventTracker.LJJJJIZL(android.content.Context, X.0DE8, com.bytedance.android.ec.model.inflowfeed.Promotion, java.lang.String, java.util.Map):void");
    }

    public static C340720DHf LJ(PromotionProductStruct promotion, C0DE8 anchorInflowFeedItem, String str, boolean z, Map map) {
        String priceTrackingInfo;
        JSONObject jSONObjectOrNull;
        String strJoinToString$default;
        boolean zAreEqual;
        String str2;
        String inflowRecommendType;
        String sourcePage;
        String entranceInfo;
        PromotionProductPriceStruct productPrice;
        PromotionProductPriceStruct productPrice2;
        PromotionProductPriceStruct productPrice3;
        PromotionProductPriceStruct productPrice4;
        String entranceInfo2;
        String strLIZIZ;
        String strLIZ;
        String activityLabel;
        List<String> tagCodeList;
        PromotionProductStruct promotionInfo;
        PromotionProductStruct promotionInfo2;
        PromotionProductStruct promotionInfo3;
        AnchorV3Param anchorV3ParamAl1;
        InnerFlowAdData adData;
        Long creativeId;
        PromotionProductStruct promotionInfo4;
        PromotionProductStruct promotionInfo5;
        PromotionProductStruct promotionInfo6;
        PromotionProductStruct promotionInfo7;
        AnchorV3Param anchorV3ParamAl12;
        AnchorV3PromotionRequestParam requestParam;
        SalesInfoStruct salesInfo;
        Integer type;
        PromotionProductStruct promotionInfo8;
        PromotionProductExtraStruct extraInfo;
        AnchorV3Param anchorV3ParamAl13;
        ECLogExtraData logExtraData;
        List<PromotionProductServiceStruct> services;
        PromotionProductActivitiesStruct activities;
        PromotionDepositPresaleActivity depositPresaleActivity;
        String logExtra;
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        Intrinsics.checkNotNullParameter(anchorInflowFeedItem, "anchorInflowFeedItem");
        C340720DHf c340720DHf = new C340720DHf();
        PromotionProductPriceStruct productPrice5 = promotion.getProductPrice();
        String strJoinToString$default2 = null;
        if (productPrice5 != null) {
            priceTrackingInfo = productPrice5.getPriceTrackingInfo();
        } else {
            priceTrackingInfo = null;
        }
        c340720DHf.F = priceTrackingInfo;
        PromotionProductExtraStruct extraInfo2 = promotion.getExtraInfo();
        if (extraInfo2 != null && (logExtra = extraInfo2.getLogExtra()) != null) {
            jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(logExtra);
            if (jSONObjectOrNull != null) {
                String strOptString = jSONObjectOrNull.optString("user_type");
                if (strOptString != null && StringUtilKt.isNotNullOrEmpty(strOptString)) {
                    c340720DHf.u = strOptString;
                }
                String strOptString2 = jSONObjectOrNull.optString("coupon_name");
                if (strOptString2 != null && StringUtilKt.isNotNullOrEmpty(strOptString2)) {
                    c340720DHf.v = strOptString2;
                }
                String strOptString3 = jSONObjectOrNull.optString("new_gift_type");
                if (strOptString3 != null && StringUtilKt.isNotNullOrEmpty(strOptString3)) {
                    c340720DHf.y = strOptString3;
                }
            }
        } else {
            jSONObjectOrNull = null;
        }
        if (ECSettingKeys.getENABLE_STANDARD_TRACK_PARAMS_REFACTOR() && jSONObjectOrNull != null) {
            String strOptString4 = jSONObjectOrNull.optString("standard_track_param");
            if (strOptString4 != null && StringUtilKt.isNotNullOrEmpty(strOptString4)) {
                c340720DHf.G = strOptString4;
            }
            String strOptString5 = jSONObjectOrNull.optString("standard_product_marketing_param");
            if (strOptString5 != null && StringUtilKt.isNotNullOrEmpty(strOptString5)) {
                c340720DHf.H = strOptString5;
            }
        }
        String strValueOf = String.valueOf(anchorInflowFeedItem.LJIL);
        String str3 = "";
        if (strValueOf == null) {
            strValueOf = "";
        }
        c340720DHf.f = strValueOf;
        PromotionProductPrivilegesStruct privilegeInfo = promotion.getPrivilegeInfo();
        if (privilegeInfo != null && (activities = privilegeInfo.getActivities()) != null && (depositPresaleActivity = activities.getDepositPresaleActivity()) != null) {
            c340720DHf.b = PromotionDepositPresaleActivityKt.getStatus(depositPresaleActivity);
        }
        c340720DHf.a = C338690D9k.LIZ(promotion);
        c340720DHf.c = C339470DCk.LIZJ(promotion).getActivityName();
        PromotionProductPrivilegesStruct privilegeInfo2 = promotion.getPrivilegeInfo();
        if (privilegeInfo2 != null && (services = privilegeInfo2.getServices()) != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(services, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS359S0000000_7.get$arr$(176), 30, null);
        } else {
            strJoinToString$default = null;
        }
        c340720DHf.d = strJoinToString$default;
        PromotionProductExtraStruct extraInfo3 = promotion.getExtraInfo();
        if (extraInfo3 != null) {
            zAreEqual = Intrinsics.areEqual(extraInfo3.getNeedCheck(), Boolean.FALSE);
        } else {
            zAreEqual = false;
        }
        String str4 = "0";
        if (zAreEqual) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        c340720DHf.x = str2;
        c340720DHf.e = C0D9W.LJIIIIZZ(promotion);
        c340720DHf.g = anchorInflowFeedItem.LIZJ();
        ProductFeedViewModel productFeedViewModel = anchorInflowFeedItem.LJIJ;
        if (productFeedViewModel != null && (anchorV3ParamAl13 = productFeedViewModel.al1()) != null && (logExtraData = anchorV3ParamAl13.getLogExtraData()) != null) {
            inflowRecommendType = logExtraData.getInflowRecommendType();
        } else {
            inflowRecommendType = null;
        }
        c340720DHf.j = String.valueOf(inflowRecommendType);
        Promotion promotionLJFF = anchorInflowFeedItem.LJFF();
        if (promotionLJFF != null && (promotionInfo8 = promotionLJFF.getPromotionInfo()) != null && (extraInfo = promotionInfo8.getExtraInfo()) != null && extraInfo.getProductVideo() != null) {
            str4 = ProfileManager.VERSION;
        }
        c340720DHf.h = str4;
        PromotionProductBaseStruct baseInfo = promotion.getBaseInfo();
        if (baseInfo != null && (salesInfo = baseInfo.getSalesInfo()) != null && (type = salesInfo.getType()) != null) {
            if (type.intValue() == 0) {
                str3 = "sales";
            } else if (type.intValue() == 1) {
                str3 = "repeat";
            }
        }
        c340720DHf.i = str3;
        c340720DHf.w = UGCMonitor.TYPE_VIDEO;
        ProductFeedViewModel productFeedViewModel2 = anchorInflowFeedItem.LJIJ;
        if (productFeedViewModel2 != null && (anchorV3ParamAl12 = productFeedViewModel2.al1()) != null && (requestParam = anchorV3ParamAl12.getRequestParam()) != null) {
            sourcePage = requestParam.getSourcePage();
        } else {
            sourcePage = null;
        }
        c340720DHf.k = sourcePage;
        PromotionProductExtraStruct extraInfo4 = promotion.getExtraInfo();
        if (extraInfo4 != null) {
            entranceInfo = extraInfo4.getEntranceInfo();
        } else {
            entranceInfo = null;
        }
        C0DHW.LIZ(c340720DHf, entranceInfo);
        c340720DHf.l = anchorInflowFeedItem.LJJIIJZLJL;
        Promotion promotionLJFF2 = anchorInflowFeedItem.LJFF();
        if (promotionLJFF2 != null && (promotionInfo7 = promotionLJFF2.getPromotionInfo()) != null) {
            productPrice = promotionInfo7.getProductPrice();
        } else {
            productPrice = null;
        }
        c340720DHf.f1497m = String.valueOf(C0DAJ.LJFF(productPrice));
        Promotion promotionLJFF3 = anchorInflowFeedItem.LJFF();
        if (promotionLJFF3 != null && (promotionInfo6 = promotionLJFF3.getPromotionInfo()) != null) {
            productPrice2 = promotionInfo6.getProductPrice();
        } else {
            productPrice2 = null;
        }
        c340720DHf.n = String.valueOf(C0DAJ.LJIIJ(productPrice2));
        Promotion promotionLJFF4 = anchorInflowFeedItem.LJFF();
        if (promotionLJFF4 != null && (promotionInfo5 = promotionLJFF4.getPromotionInfo()) != null) {
            productPrice3 = promotionInfo5.getProductPrice();
        } else {
            productPrice3 = null;
        }
        c340720DHf.o = String.valueOf(C0DAJ.LJIIIZ(productPrice3));
        Promotion promotionLJFF5 = anchorInflowFeedItem.LJFF();
        if (promotionLJFF5 != null && (promotionInfo4 = promotionLJFF5.getPromotionInfo()) != null) {
            productPrice4 = promotionInfo4.getProductPrice();
        } else {
            productPrice4 = null;
        }
        c340720DHf.p = String.valueOf(C0DAJ.LJI(productPrice4));
        if (str != null && StringUtilsKt.takeIfNotEmpty(str) != null) {
            InterfaceC330220CqH.LIZ.getClass();
            c340720DHf.appendParam("btm_id", str, C330200CqF.LIZIZ);
        }
        if (z) {
            c340720DHf.appendParam("bst_tag", BstSDK.getBstTag("video_product_list"));
        }
        InnerFlowAdRawData innerFlowAdRawData = anchorInflowFeedItem.LJIILLIIL;
        if (innerFlowAdRawData != null && (adData = innerFlowAdRawData.getAdData()) != null && (creativeId = adData.getCreativeId()) != null) {
            c340720DHf.B = String.valueOf(creativeId.longValue());
        }
        ProductFeedViewModel productFeedViewModel3 = anchorInflowFeedItem.LJIJ;
        if (productFeedViewModel3 != null && (anchorV3ParamAl1 = productFeedViewModel3.al1()) != null) {
            entranceInfo2 = anchorV3ParamAl1.getEntranceInfo();
        } else {
            entranceInfo2 = null;
        }
        c340720DHf.appendParam(C0DHW.LIZIZ(entranceInfo2));
        Promotion promotionLJFF6 = anchorInflowFeedItem.LJFF();
        if (promotionLJFF6 != null && (promotionInfo3 = promotionLJFF6.getPromotionInfo()) != null) {
            strLIZIZ = C0DI6.LIZIZ(promotionInfo3);
        } else {
            strLIZIZ = null;
        }
        c340720DHf.C = strLIZIZ;
        Promotion promotionLJFF7 = anchorInflowFeedItem.LJFF();
        if (promotionLJFF7 != null && (promotionInfo2 = promotionLJFF7.getPromotionInfo()) != null) {
            strLIZ = C0DI6.LIZ(promotionInfo2);
        } else {
            strLIZ = null;
        }
        c340720DHf.D = strLIZ;
        Promotion promotionLJFF8 = anchorInflowFeedItem.LJFF();
        if (promotionLJFF8 != null && (promotionInfo = promotionLJFF8.getPromotionInfo()) != null) {
            activityLabel = promotionInfo.getActivityLabel();
        } else {
            activityLabel = null;
        }
        c340720DHf.E = activityLabel;
        c340720DHf.appendParam(anchorInflowFeedItem.LJJIII);
        PromotionProductPrivilegesStruct privilegeInfo3 = promotion.getPrivilegeInfo();
        if (privilegeInfo3 != null && (tagCodeList = privilegeInfo3.getTagCodeList()) != null) {
            strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(tagCodeList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        c340720DHf.appendParam("tag_code_list", strJoinToString$default2);
        if (map != null) {
            c340720DHf.appendParam(map);
        }
        return c340720DHf;
    }

    public static void LJIIZILJ(String str, String str2, String str3, String str4, String str5, String str6) {
        Single.fromCallable(new ACallableS0S6100000_7(4, str, str2, str3, str4, str5, str6, 0)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0161 A[PHI: r3
      0x0161: PHI (r3v3 java.lang.String) = (r3v2 java.lang.String), (r3v7 java.lang.String) binds: [B:60:0x015d, B:33:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJI(java.lang.String r12, X.C0DE8 r13, java.lang.String r14, java.lang.String r15, java.util.Map r16, java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.event.FeedProductEventTracker.LJJI(java.lang.String, X.0DE8, java.lang.String, java.lang.String, java.util.Map, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C340730DHg LIZJ(C0DE8 itemAnchor, String str, String str2, boolean z, Map map, Map map2) {
        PromotionProductStruct promotionInfo;
        String priceTrackingInfo;
        boolean zAreEqual;
        String str3;
        String string;
        String str4;
        String promotionId;
        Integer promotionSource;
        String productId;
        String sourceMethod;
        String strOptString;
        String authorId;
        String itemId;
        PromotionDiscountLabel promotionDiscountLabel;
        String id;
        String str5;
        String strLIZ;
        String creativeId;
        String videoId;
        String strLIZ2;
        String strJoinToString$default;
        String inflowRecommendType;
        PromotionProductPriceStruct productPrice;
        PromotionProductPriceStruct productPrice2;
        PromotionProductPriceStruct productPrice3;
        PromotionProductPriceStruct productPrice4;
        String strLIZIZ;
        String strLIZ3;
        String activityLabel;
        String entranceInfo;
        String entranceInfo2;
        AnchorV3Param anchorV3ParamAl1;
        PromotionProductExtraStruct extraInfo;
        PromotionProductStruct promotionInfo2;
        PromotionProductStruct promotionInfo3;
        PromotionProductStruct promotionInfo4;
        PromotionProductStruct promotionInfo5;
        ECLogExtraData logExtraData;
        PromotionProductStruct promotionInfo6;
        PromotionProductExtraStruct extraInfo2;
        String entranceInfo3;
        JSONObject jSONObjectOrNull;
        PromotionProductPrivilegesStruct privilegeInfo;
        List<PromotionProductServiceStruct> services;
        InnerFlowAdData adData;
        Long creativeId2;
        ECAdLogExtra adLogExtra;
        PromotionProductPrivilegesStruct privilegeInfo2;
        PromotionProductCouponsStruct coupons;
        List<PromotionDiscountLabel> discountLabels;
        PromotionDiscountLabel promotionDiscountLabel2;
        PromotionProductPrivilegesStruct privilegeInfo3;
        PromotionProductCouponsStruct coupons2;
        List<PromotionDiscountLabel> discountLabels2;
        AnchorV3PromotionRequestParam requestParam;
        AnchorV3PromotionRequestParam requestParam2;
        String entranceInfo4;
        JSONObject jSONObjectOrNull2;
        PromotionProductBaseStruct baseInfo;
        PromotionProductBaseStruct baseInfo2;
        PromotionProductBaseStruct baseInfo3;
        PromotionProductExtraStruct extraInfo3;
        String logExtra;
        JSONObject jSONObjectOrNull3;
        String strOptString2;
        PromotionProductExtraStruct extraInfo4;
        PromotionProductPriceStruct productPrice5;
        Intrinsics.checkNotNullParameter(itemAnchor, "itemAnchor");
        ProductFeedViewModel productFeedViewModel = itemAnchor.LJIJ;
        String entranceInfo5 = null;
        if (productFeedViewModel == null) {
            return null;
        }
        AnchorV3Param anchorV3ParamAl12 = productFeedViewModel.al1();
        C340730DHg c340730DHg = new C340730DHg(itemAnchor.LIZJ());
        c340730DHg.G2 = Integer.valueOf(productFeedViewModel.u);
        Promotion promotionLJFF = itemAnchor.LJFF();
        if (promotionLJFF != null) {
            promotionInfo = promotionLJFF.getPromotionInfo();
        } else {
            promotionInfo = null;
        }
        LIZ.getClass();
        LIZ(c340730DHg, promotionInfo);
        if (promotionInfo != null && (productPrice5 = promotionInfo.getProductPrice()) != null) {
            priceTrackingInfo = productPrice5.getPriceTrackingInfo();
        } else {
            priceTrackingInfo = null;
        }
        c340730DHg.v1 = priceTrackingInfo;
        Gson gson = new Gson();
        if (anchorV3ParamAl12 != null) {
            entranceInfo5 = anchorV3ParamAl12.getEntranceInfo();
        }
        JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(gson, entranceInfo5, JsonObject.class);
        if (jsonObject != null) {
            jsonObject.addProperty("display_rank", String.valueOf(itemAnchor.LJIL));
            jsonObject.addProperty("inflow_product_card_mode", itemAnchor.LJJIIJZLJL);
            jsonObject.addProperty("ecom_type", itemAnchor.LIZJ());
        }
        if (jsonObject != null) {
            jsonObject.remove("ecom_group_type");
        }
        if (jsonObject != null) {
            jsonObject.addProperty("ecom_group_type", "product_card");
        }
        if (jsonObject != null) {
            jsonObject.addProperty("module_label", "guess_you_like_product");
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (jsonObject != null) {
                    jsonObject.addProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
        int iAreEqual = 0;
        if (promotionInfo != null && (extraInfo4 = promotionInfo.getExtraInfo()) != null) {
            zAreEqual = Intrinsics.areEqual(extraInfo4.getNeedCheck(), Boolean.FALSE);
        } else {
            zAreEqual = false;
        }
        String str6 = "0";
        if (zAreEqual) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        c340730DHg.E = str3;
        if (promotionInfo != null && (extraInfo3 = promotionInfo.getExtraInfo()) != null && (logExtra = extraInfo3.getLogExtra()) != null && (jSONObjectOrNull3 = StringExtensionsKt.toJSONObjectOrNull(logExtra)) != null && (strOptString2 = jSONObjectOrNull3.optString("new_gift_type")) != null && StringUtilKt.isNotNullOrEmpty(strOptString2)) {
            c340730DHg.v2 = strOptString2;
        }
        if (jsonObject != null) {
            string = jsonObject.toString();
        } else {
            string = null;
        }
        c340730DHg.o = string;
        if (promotionInfo == null || !promotionInfo.hasCoupon()) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        c340730DHg.g = str4;
        C0DBP c0dbpLIZLLL = itemAnchor.LIZLLL();
        if (c0dbpLIZLLL != null) {
            iAreEqual = Intrinsics.areEqual(c0dbpLIZLLL.LIZIZ(), Boolean.TRUE);
        }
        c340730DHg.k = Integer.valueOf(iAreEqual);
        if (promotionInfo != null && (baseInfo3 = promotionInfo.getBaseInfo()) != null) {
            promotionId = baseInfo3.getPromotionId();
        } else {
            promotionId = null;
        }
        c340730DHg.c = promotionId;
        if (promotionInfo != null && (baseInfo2 = promotionInfo.getBaseInfo()) != null) {
            promotionSource = baseInfo2.getPromotionSource();
        } else {
            promotionSource = null;
        }
        c340730DHg.d = String.valueOf(promotionSource);
        if (promotionInfo != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
            productId = baseInfo.getProductId();
        } else {
            productId = null;
        }
        c340730DHg.f1492t = productId;
        if (anchorV3ParamAl12 != null) {
            sourceMethod = anchorV3ParamAl12.getSourceMethod();
        } else {
            sourceMethod = null;
        }
        c340730DHg.p = sourceMethod;
        if (anchorV3ParamAl12 != null && (entranceInfo4 = anchorV3ParamAl12.getEntranceInfo()) != null && (jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(entranceInfo4)) != null) {
            strOptString = jSONObjectOrNull2.optString("carrier_source");
        } else {
            strOptString = null;
        }
        c340730DHg.q = strOptString;
        c340730DHg.v = "guess_you_like_product";
        if (anchorV3ParamAl12 != null && (requestParam2 = anchorV3ParamAl12.getRequestParam()) != null) {
            authorId = requestParam2.getAuthorId();
        } else {
            authorId = null;
        }
        c340730DHg.b = authorId;
        if (anchorV3ParamAl12 != null && (requestParam = anchorV3ParamAl12.getRequestParam()) != null) {
            itemId = requestParam.getItemId();
        } else {
            itemId = null;
        }
        c340730DHg.a = itemId;
        String strValueOf = String.valueOf(itemAnchor.LJIL);
        if (strValueOf == null) {
            strValueOf = "";
        }
        c340730DHg.w = strValueOf;
        if (promotionInfo != null && (privilegeInfo3 = promotionInfo.getPrivilegeInfo()) != null && (coupons2 = privilegeInfo3.getCoupons()) != null && (discountLabels2 = coupons2.getDiscountLabels()) != null) {
            promotionDiscountLabel = (PromotionDiscountLabel) CollectionsKt___CollectionsKt.firstOrNull((List) discountLabels2);
        } else {
            promotionDiscountLabel = null;
        }
        c340730DHg.y = String.valueOf(PromotionDiscountLabelKt.getCashRebate(promotionDiscountLabel));
        if (promotionInfo != null && (privilegeInfo2 = promotionInfo.getPrivilegeInfo()) != null && (coupons = privilegeInfo2.getCoupons()) != null && (discountLabels = coupons.getDiscountLabels()) != null && (promotionDiscountLabel2 = (PromotionDiscountLabel) CollectionsKt___CollectionsKt.firstOrNull((List) discountLabels)) != null) {
            id = promotionDiscountLabel2.getId();
        } else {
            id = null;
        }
        c340730DHg.x = id;
        if (promotionInfo == null || promotionInfo.getProductPrice() == null) {
            str5 = "0";
        } else {
            str5 = ProfileManager.VERSION;
        }
        c340730DHg.B = str5;
        C0DBP c0dbpLIZLLL2 = itemAnchor.LIZLLL();
        if (c0dbpLIZLLL2 != null) {
            strLIZ = c0dbpLIZLLL2.LIZ();
        } else {
            strLIZ = null;
        }
        c340730DHg.F = strLIZ;
        if (anchorV3ParamAl12 == null || (adLogExtra = anchorV3ParamAl12.getAdLogExtra()) == null || (creativeId = adLogExtra.getCreativeId()) == null) {
            creativeId = null;
        }
        c340730DHg.G = creativeId;
        InnerFlowAdRawData innerFlowAdRawData = itemAnchor.LJIILLIIL;
        if (innerFlowAdRawData != null && (adData = innerFlowAdRawData.getAdData()) != null && (creativeId2 = adData.getCreativeId()) != null) {
            long jLongValue = creativeId2.longValue();
            if (jsonObject != null) {
                jsonObject.remove("cid");
                jsonObject.addProperty("cid", String.valueOf(jLongValue));
            }
            c340730DHg.G = String.valueOf(jLongValue);
        }
        c340730DHg.S = itemAnchor.LJIJJ;
        c340730DHg.T = "guess_you_like_product";
        c340730DHg.v = "guess_you_like_product";
        c340730DHg.r = "product_flow_page";
        c340730DHg.U = str;
        if (promotionInfo != null) {
            c340730DHg.W = CommerceButtonUtil.LIZ(promotionInfo).getType();
        }
        if (anchorV3ParamAl12 != null) {
            videoId = anchorV3ParamAl12.getVideoId();
        } else {
            videoId = null;
        }
        c340730DHg.f1490Y = videoId;
        if (promotionInfo != null) {
            strLIZ2 = C338690D9k.LIZ(promotionInfo);
        } else {
            strLIZ2 = null;
        }
        c340730DHg.L0 = strLIZ2;
        if (promotionInfo != null && (privilegeInfo = promotionInfo.getPrivilegeInfo()) != null && (services = privilegeInfo.getServices()) != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(services, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS359S0000000_7.get$arr$(174), 30, null);
        } else {
            strJoinToString$default = null;
        }
        c340730DHg.H0 = strJoinToString$default;
        if (anchorV3ParamAl12 != null && (entranceInfo3 = anchorV3ParamAl12.getEntranceInfo()) != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo3)) != null) {
            c340730DHg.b1 = jSONObjectOrNull.optString("product_source_page", "");
        }
        c340730DHg.M = "product_flow_page";
        c340730DHg.u = productFeedViewModel.cl1();
        c340730DHg.g1 = "product_card";
        Promotion promotionLJFF2 = itemAnchor.LJFF();
        if (promotionLJFF2 != null && (promotionInfo6 = promotionLJFF2.getPromotionInfo()) != null && (extraInfo2 = promotionInfo6.getExtraInfo()) != null && extraInfo2.getProductVideo() != null) {
            str6 = ProfileManager.VERSION;
        }
        c340730DHg.H1 = str6;
        if (anchorV3ParamAl12 != null && (logExtraData = anchorV3ParamAl12.getLogExtraData()) != null) {
            inflowRecommendType = logExtraData.getInflowRecommendType();
        } else {
            inflowRecommendType = null;
        }
        c340730DHg.L1 = inflowRecommendType;
        c340730DHg.P1 = itemAnchor.LJJIIJZLJL;
        Promotion promotionLJFF3 = itemAnchor.LJFF();
        if (promotionLJFF3 != null && (promotionInfo5 = promotionLJFF3.getPromotionInfo()) != null) {
            productPrice = promotionInfo5.getProductPrice();
        } else {
            productPrice = null;
        }
        c340730DHg.T1 = String.valueOf(C0DAJ.LJFF(productPrice));
        Promotion promotionLJFF4 = itemAnchor.LJFF();
        if (promotionLJFF4 != null && (promotionInfo4 = promotionLJFF4.getPromotionInfo()) != null) {
            productPrice2 = promotionInfo4.getProductPrice();
        } else {
            productPrice2 = null;
        }
        c340730DHg.V1 = String.valueOf(C0DAJ.LJIIJ(productPrice2));
        Promotion promotionLJFF5 = itemAnchor.LJFF();
        if (promotionLJFF5 != null && (promotionInfo3 = promotionLJFF5.getPromotionInfo()) != null) {
            productPrice3 = promotionInfo3.getProductPrice();
        } else {
            productPrice3 = null;
        }
        c340730DHg.b2 = String.valueOf(C0DAJ.LJIIIZ(productPrice3));
        Promotion promotionLJFF6 = itemAnchor.LJFF();
        if (promotionLJFF6 != null && (promotionInfo2 = promotionLJFF6.getPromotionInfo()) != null) {
            productPrice4 = promotionInfo2.getProductPrice();
        } else {
            productPrice4 = null;
        }
        c340730DHg.g2 = String.valueOf(C0DAJ.LJI(productPrice4));
        c340730DHg.p1 = "product";
        if (promotionInfo != null) {
            strLIZIZ = C0DI6.LIZIZ(promotionInfo);
        } else {
            strLIZIZ = null;
        }
        c340730DHg.x2 = strLIZIZ;
        if (promotionInfo != null) {
            strLIZ3 = C0DI6.LIZ(promotionInfo);
        } else {
            strLIZ3 = null;
        }
        c340730DHg.y2 = strLIZ3;
        if (promotionInfo != null) {
            activityLabel = promotionInfo.getActivityLabel();
        } else {
            activityLabel = null;
        }
        c340730DHg.C2 = activityLabel;
        if (str2 != null && StringUtilsKt.takeIfNotEmpty(str2) != null) {
            InterfaceC330220CqH.LIZ.getClass();
            c340730DHg.appendParam("btm_id", str2, C330200CqF.LIZIZ);
        }
        if (z) {
            c340730DHg.appendParam("bst_tag", BstSDK.getBstTag("video_product_list"));
        }
        if (promotionInfo != null && (extraInfo = promotionInfo.getExtraInfo()) != null) {
            entranceInfo = extraInfo.getEntranceInfo();
        } else {
            entranceInfo = null;
        }
        C0DHW.LIZ(c340730DHg, entranceInfo);
        ProductFeedViewModel productFeedViewModel2 = itemAnchor.LJIJ;
        if (productFeedViewModel2 != null && (anchorV3ParamAl1 = productFeedViewModel2.al1()) != null) {
            entranceInfo2 = anchorV3ParamAl1.getEntranceInfo();
        } else {
            entranceInfo2 = null;
        }
        c340730DHg.appendParam(C0DHW.LIZIZ(entranceInfo2));
        if (map != null) {
            c340730DHg.appendParam(map);
        }
        if (map2 != null) {
            c340730DHg.appendParam(map2);
        }
        return c340730DHg;
    }

    /* JADX WARN: Removed duplicated region for block: B:195:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIZ(android.content.Context r17, com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel r18, X.C0DE8 r19, com.bytedance.android.ec.model.inflowfeed.Promotion r20, java.lang.String r21, java.util.Map r22) {
        /*
            Method dump skipped, instructions count: 762
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.event.FeedProductEventTracker.LJIIIZ(android.content.Context, com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel, X.0DE8, com.bytedance.android.ec.model.inflowfeed.Promotion, java.lang.String, java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:251:0x03b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C340700DHd LIZLLL(com.bytedance.android.shopping.anchorv3.AnchorV3Param r15, X.C0DE8 r16, com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r17, java.lang.String r18, boolean r19, java.util.Map r20) {
        /*
            Method dump skipped, instructions count: 1033
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.event.FeedProductEventTracker.LIZLLL(com.bytedance.android.shopping.anchorv3.AnchorV3Param, X.0DE8, com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct, java.lang.String, boolean, java.util.Map):X.0DHd");
    }

    /* JADX WARN: Removed duplicated region for block: B:208:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0414  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIILIIL(com.bytedance.android.shopping.feed.event.FeedProductEventTracker r16, X.C0DE8 r17, android.content.Context r18, java.lang.String r19, java.lang.String r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 1048
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.event.FeedProductEventTracker.LJIILIIL(com.bytedance.android.shopping.feed.event.FeedProductEventTracker, X.0DE8, android.content.Context, java.lang.String, java.lang.String, java.lang.String):void");
    }

    public static void LJIL(FeedProductEventTracker feedProductEventTracker, final Context context, final C0DE8 anchorInflowFeedItem, String str, boolean z, Map map, int i) {
        final Map map2 = map;
        final boolean z2 = z;
        final String str2 = str;
        if ((i & 4) != 0) {
            str2 = "";
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        final PromotionProductStruct promotionInfo = null;
        if ((i & 16) != 0) {
            map2 = null;
        }
        feedProductEventTracker.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorInflowFeedItem, "anchorInflowFeedItem");
        ProductFeedViewModel productFeedViewModel = anchorInflowFeedItem.LJIJ;
        if (productFeedViewModel != null) {
            final AnchorV3Param anchorV3ParamAl1 = productFeedViewModel.al1();
            Promotion promotionLJFF = anchorInflowFeedItem.LJFF();
            if (promotionLJFF != null) {
                promotionInfo = promotionLJFF.getPromotionInfo();
            }
            final int i2 = 0;
            Single.fromCallable(new Callable() { // from class: X.0DHp
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    FeedProductEventTracker feedProductEventTracker2 = FeedProductEventTracker.LIZ;
                    AnchorV3Param anchorV3Param = anchorV3ParamAl1;
                    C0DE8 c0de8 = anchorInflowFeedItem;
                    PromotionProductStruct promotionProductStruct = promotionInfo;
                    String str3 = str2;
                    boolean z3 = z2;
                    Map map3 = map2;
                    feedProductEventTracker2.getClass();
                    C340700DHd c340700DHdLIZLLL = FeedProductEventTracker.LIZLLL(anchorV3Param, c0de8, promotionProductStruct, str3, z3, map3);
                    Integer num = i2;
                    if (num != null) {
                        if (num.intValue() == 2) {
                            C0D93.LIZ(c340700DHdLIZLLL, context, null);
                        } else if (num.intValue() == 0) {
                            C0D93.LIZIZ(c340700DHdLIZLLL, context);
                        }
                    }
                    c340700DHdLIZLLL.buildLogParams();
                    InterfaceC330220CqH.LIZ.getClass();
                    c340700DHdLIZLLL.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                    return c340700DHdLIZLLL;
                }
            }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
        }
    }

    public static void LJJIIZI(FeedProductEventTracker feedProductEventTracker, Context context, C0DE8 c0de8, String str, boolean z, Map map, int i) {
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        boolean z2 = z;
        String str2 = str;
        C0DE8 c0de82 = c0de8;
        Map map2 = null;
        if ((i & 2) != 0) {
            c0de82 = null;
        }
        if ((i & 4) != 0) {
            str2 = "";
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        if ((i & 16) == 0) {
            map2 = map;
        }
        feedProductEventTracker.getClass();
        if (c0de82 != null && (promotionLJFF = c0de82.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null) {
            int i2 = C337190D3q.LIZ;
            Single.fromCallable(new ACallableS0S1510000_7(2, context, promotionInfo, c0de82, str2, z2, map2, 0)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0180 A[PHI: r13
      0x0180: PHI (r13v1 java.lang.String) = (r13v0 java.lang.String), (r13v7 java.lang.String) binds: [B:59:0x017c, B:34:0x00a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0185 A[PHI: r13 r14
      0x0185: PHI (r13v2 java.lang.String) = (r13v1 java.lang.String), (r13v6 java.lang.String) binds: [B:62:0x0181, B:37:0x00b3] A[DONT_GENERATE, DONT_INLINE]
      0x0185: PHI (r14v1 java.lang.String) = (r14v0 java.lang.String), (r14v5 java.lang.String) binds: [B:62:0x0181, B:37:0x00b3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x018b A[PHI: r13 r14 r17
      0x018b: PHI (r13v3 java.lang.String) = (r13v2 java.lang.String), (r13v5 java.lang.String) binds: [B:65:0x0187, B:40:0x00bd] A[DONT_GENERATE, DONT_INLINE]
      0x018b: PHI (r14v2 java.lang.String) = (r14v1 java.lang.String), (r14v4 java.lang.String) binds: [B:65:0x0187, B:40:0x00bd] A[DONT_GENERATE, DONT_INLINE]
      0x018b: PHI (r17v2 java.lang.String) = (r17v1 java.lang.String), (r17v4 java.lang.String) binds: [B:65:0x0187, B:40:0x00bd] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJ(java.lang.String r16, X.C0DE8 r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.event.FeedProductEventTracker.LJJ(java.lang.String, X.0DE8, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0173 A[PHI: r24
      0x0173: PHI (r24v1 java.lang.String) = (r24v0 java.lang.String), (r24v0 java.lang.String), (r24v0 java.lang.String), (r24v10 java.lang.String) binds: [B:111:0x014d, B:113:0x0153, B:115:0x015b, B:122:0x016f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0175 A[PHI: r24
      0x0175: PHI (r24v8 java.lang.String) = (r24v1 java.lang.String), (r24v9 java.lang.String) binds: [B:123:0x0173, B:179:0x0223] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x019f A[PHI: r23 r24
      0x019f: PHI (r23v6 java.lang.String) = (r23v1 java.lang.String), (r23v0 java.lang.String) binds: [B:173:0x0217, B:136:0x019d] A[DONT_GENERATE, DONT_INLINE]
      0x019f: PHI (r24v7 java.lang.String) = (r24v2 java.lang.String), (r24v8 java.lang.String) binds: [B:173:0x0217, B:136:0x019d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01b3 A[PHI: r23 r24 r25 r26
      0x01b3: PHI (r23v5 java.lang.String) = (r23v2 java.lang.String), (r23v6 java.lang.String) binds: [B:176:0x021d, B:141:0x01af] A[DONT_GENERATE, DONT_INLINE]
      0x01b3: PHI (r24v6 java.lang.String) = (r24v3 java.lang.String), (r24v7 java.lang.String) binds: [B:176:0x021d, B:141:0x01af] A[DONT_GENERATE, DONT_INLINE]
      0x01b3: PHI (r25v4 java.lang.String) = (r25v1 java.lang.String), (r25v5 java.lang.String) binds: [B:176:0x021d, B:141:0x01af] A[DONT_GENERATE, DONT_INLINE]
      0x01b3: PHI (r26v3 java.lang.String) = (r26v0 java.lang.String), (r26v4 java.lang.String) binds: [B:176:0x021d, B:141:0x01af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0210 A[PHI: r28
      0x0210: PHI (r28v1 java.lang.String) = 
      (r28v0 java.lang.String)
      (r28v3 java.lang.String)
      (r28v3 java.lang.String)
      (r28v3 java.lang.String)
      (r28v3 java.lang.String)
     binds: [B:168:0x020d, B:157:0x01e1, B:159:0x01e7, B:161:0x01ed, B:163:0x01f3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0215 A[PHI: r24
      0x0215: PHI (r24v2 java.lang.String) = (r24v1 java.lang.String), (r24v8 java.lang.String), (r24v8 java.lang.String), (r24v8 java.lang.String) binds: [B:123:0x0173, B:125:0x0179, B:127:0x0181, B:136:0x019d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0220 A[PHI: r23 r24 r25 r26
      0x0220: PHI (r23v3 java.lang.String) = (r23v2 java.lang.String), (r23v5 java.lang.String) binds: [B:176:0x021d, B:143:0x01b5] A[DONT_GENERATE, DONT_INLINE]
      0x0220: PHI (r24v4 java.lang.String) = (r24v3 java.lang.String), (r24v6 java.lang.String) binds: [B:176:0x021d, B:143:0x01b5] A[DONT_GENERATE, DONT_INLINE]
      0x0220: PHI (r25v2 java.lang.String) = (r25v1 java.lang.String), (r25v4 java.lang.String) binds: [B:176:0x021d, B:143:0x01b5] A[DONT_GENERATE, DONT_INLINE]
      0x0220: PHI (r26v1 java.lang.String) = (r26v0 java.lang.String), (r26v3 java.lang.String) binds: [B:176:0x021d, B:143:0x01b5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0238 A[PHI: r12 r13
      0x0238: PHI (r12v2 java.lang.String) = (r12v1 java.lang.String), (r12v10 java.lang.String), (r12v10 java.lang.String), (r12v10 java.lang.String) binds: [B:185:0x0234, B:69:0x00c0, B:71:0x00c6, B:73:0x00cc] A[DONT_GENERATE, DONT_INLINE]
      0x0238: PHI (r13v1 java.lang.String) = (r13v0 java.lang.String), (r13v9 java.lang.String), (r13v9 java.lang.String), (r13v9 java.lang.String) binds: [B:185:0x0234, B:69:0x00c0, B:71:0x00c6, B:73:0x00cc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x023d A[PHI: r12 r13 r15
      0x023d: PHI (r12v3 java.lang.String) = (r12v2 java.lang.String), (r12v9 java.lang.String), (r12v9 java.lang.String) binds: [B:188:0x0239, B:76:0x00d4, B:78:0x00da] A[DONT_GENERATE, DONT_INLINE]
      0x023d: PHI (r13v2 java.lang.String) = (r13v1 java.lang.String), (r13v8 java.lang.String), (r13v8 java.lang.String) binds: [B:188:0x0239, B:76:0x00d4, B:78:0x00da] A[DONT_GENERATE, DONT_INLINE]
      0x023d: PHI (r15v1 java.lang.String) = (r15v0 java.lang.String), (r15v7 java.lang.String), (r15v7 java.lang.String) binds: [B:188:0x0239, B:76:0x00d4, B:78:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0243 A[PHI: r12 r13 r15 r16
      0x0243: PHI (r12v4 java.lang.String) = (r12v3 java.lang.String), (r12v8 java.lang.String), (r12v8 java.lang.String), (r12v8 java.lang.String) binds: [B:191:0x023f, B:81:0x00e4, B:83:0x00ea, B:85:0x00f0] A[DONT_GENERATE, DONT_INLINE]
      0x0243: PHI (r13v3 java.lang.String) = (r13v2 java.lang.String), (r13v7 java.lang.String), (r13v7 java.lang.String), (r13v7 java.lang.String) binds: [B:191:0x023f, B:81:0x00e4, B:83:0x00ea, B:85:0x00f0] A[DONT_GENERATE, DONT_INLINE]
      0x0243: PHI (r15v2 java.lang.String) = (r15v1 java.lang.String), (r15v6 java.lang.String), (r15v6 java.lang.String), (r15v6 java.lang.String) binds: [B:191:0x023f, B:81:0x00e4, B:83:0x00ea, B:85:0x00f0] A[DONT_GENERATE, DONT_INLINE]
      0x0243: PHI (r16v1 java.lang.String) = (r16v0 java.lang.String), (r16v5 java.lang.String), (r16v5 java.lang.String), (r16v5 java.lang.String) binds: [B:191:0x023f, B:81:0x00e4, B:83:0x00ea, B:85:0x00f0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0249 A[PHI: r12 r13 r15 r16 r18
      0x0249: PHI (r12v5 java.lang.String) = (r12v4 java.lang.String), (r12v7 java.lang.String), (r12v7 java.lang.String), (r12v7 java.lang.String) binds: [B:194:0x0245, B:87:0x00f6, B:89:0x00fc, B:91:0x0102] A[DONT_GENERATE, DONT_INLINE]
      0x0249: PHI (r13v4 java.lang.String) = (r13v3 java.lang.String), (r13v6 java.lang.String), (r13v6 java.lang.String), (r13v6 java.lang.String) binds: [B:194:0x0245, B:87:0x00f6, B:89:0x00fc, B:91:0x0102] A[DONT_GENERATE, DONT_INLINE]
      0x0249: PHI (r15v3 java.lang.String) = (r15v2 java.lang.String), (r15v5 java.lang.String), (r15v5 java.lang.String), (r15v5 java.lang.String) binds: [B:194:0x0245, B:87:0x00f6, B:89:0x00fc, B:91:0x0102] A[DONT_GENERATE, DONT_INLINE]
      0x0249: PHI (r16v2 java.lang.String) = (r16v1 java.lang.String), (r16v4 java.lang.String), (r16v4 java.lang.String), (r16v4 java.lang.String) binds: [B:194:0x0245, B:87:0x00f6, B:89:0x00fc, B:91:0x0102] A[DONT_GENERATE, DONT_INLINE]
      0x0249: PHI (r18v1 java.lang.String) = (r18v0 java.lang.String), (r18v3 java.lang.String), (r18v3 java.lang.String), (r18v3 java.lang.String) binds: [B:194:0x0245, B:87:0x00f6, B:89:0x00fc, B:91:0x0102] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x027d A[PHI: r8
      0x027d: PHI (r8v2 java.lang.String) = (r8v0 java.lang.String), (r8v4 java.lang.String), (r8v4 java.lang.String), (r8v8 java.lang.String) binds: [B:210:0x027b, B:38:0x0068, B:40:0x006e, B:36:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0281 A[PHI: r7
      0x0281: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v3 java.lang.String) binds: [B:27:0x0044, B:29:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0046 A[PHI: r7
      0x0046: PHI (r7v3 java.lang.String) = (r7v0 java.lang.String), (r7v4 java.lang.String) binds: [B:27:0x0044, B:25:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e0 A[PHI: r12 r13 r15 r16
      0x00e0: PHI (r12v8 java.lang.String) = (r12v3 java.lang.String), (r12v9 java.lang.String) binds: [B:191:0x023f, B:79:0x00dc] A[DONT_GENERATE, DONT_INLINE]
      0x00e0: PHI (r13v7 java.lang.String) = (r13v2 java.lang.String), (r13v8 java.lang.String) binds: [B:191:0x023f, B:79:0x00dc] A[DONT_GENERATE, DONT_INLINE]
      0x00e0: PHI (r15v6 java.lang.String) = (r15v1 java.lang.String), (r15v7 java.lang.String) binds: [B:191:0x023f, B:79:0x00dc] A[DONT_GENERATE, DONT_INLINE]
      0x00e0: PHI (r16v5 java.lang.String) = (r16v0 java.lang.String), (r16v6 java.lang.String) binds: [B:191:0x023f, B:79:0x00dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f2 A[PHI: r12 r13 r15 r16 r18
      0x00f2: PHI (r12v7 java.lang.String) = (r12v4 java.lang.String), (r12v8 java.lang.String) binds: [B:194:0x0245, B:85:0x00f0] A[DONT_GENERATE, DONT_INLINE]
      0x00f2: PHI (r13v6 java.lang.String) = (r13v3 java.lang.String), (r13v7 java.lang.String) binds: [B:194:0x0245, B:85:0x00f0] A[DONT_GENERATE, DONT_INLINE]
      0x00f2: PHI (r15v5 java.lang.String) = (r15v2 java.lang.String), (r15v6 java.lang.String) binds: [B:194:0x0245, B:85:0x00f0] A[DONT_GENERATE, DONT_INLINE]
      0x00f2: PHI (r16v4 java.lang.String) = (r16v1 java.lang.String), (r16v5 java.lang.String) binds: [B:194:0x0245, B:85:0x00f0] A[DONT_GENERATE, DONT_INLINE]
      0x00f2: PHI (r18v3 java.lang.String) = (r18v0 java.lang.String), (r18v4 java.lang.String) binds: [B:194:0x0245, B:85:0x00f0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJJI(X.C0DE8 r29, java.lang.String r30, java.lang.String r31, com.bytedance.android.ec.model.inflowfeed.Promotion r32, java.lang.Boolean r33, android.content.Context r34, java.lang.String r35) {
        /*
            Method dump skipped, instructions count: 661
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.event.FeedProductEventTracker.LJIIJJI(X.0DE8, java.lang.String, java.lang.String, com.bytedance.android.ec.model.inflowfeed.Promotion, java.lang.Boolean, android.content.Context, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIJJ(FeedProductEventTracker feedProductEventTracker, Context context, C0DE8 c0de8, String str, String str2, Map map, int i) {
        ProductFeedViewModel productFeedViewModel;
        AnchorV3Param anchorV3ParamAl1;
        PromotionProductStruct promotionInfo;
        Integer numValueOf;
        String priceTrackingInfo;
        String logExtra;
        boolean zAreEqual;
        String str3;
        String str4;
        String shopId;
        String str5;
        Integer fastDispatch;
        JSONObject jSONObjectOrNull;
        String str6;
        int iAreEqual;
        String promotionId;
        Integer promotionSource;
        String productId;
        PromotionDiscountLabel promotionDiscountLabel;
        String id;
        String str7;
        String strLIZ;
        String creativeId;
        String inflowRecommendType;
        String strOptString;
        String strLIZ2;
        String activityName;
        String strJoinToString$default;
        String entranceInfo;
        PromotionProductPriceStruct productPrice;
        PromotionProductPriceStruct productPrice2;
        PromotionProductPriceStruct productPrice3;
        PromotionProductPriceStruct productPrice4;
        String str8;
        PromotionProductPrivilegesStruct privilegeInfo;
        List<String> tagCodeList;
        PromotionProductStruct promotionInfo2;
        PromotionProductStruct promotionInfo3;
        PromotionProductStruct promotionInfo4;
        PromotionProductStruct promotionInfo5;
        PromotionProductStruct promotionInfo6;
        PromotionProductExtraStruct extraInfo;
        JSONObject jSONObjectOrNull2;
        PromotionProductExtraStruct extraInfo2;
        PromotionProductPrivilegesStruct privilegeInfo2;
        List<PromotionProductServiceStruct> services;
        ActivityVO activityVOLIZJ;
        JSONObject jSONObjectOrNull3;
        JSONObject jSONObjectOrNull4;
        AnchorV3Param anchorV3ParamAl12;
        ECLogExtraData logExtraData;
        PromotionProductBaseStruct baseInfo;
        PromotionProductPrivilegesStruct privilegeInfo3;
        PromotionProductCouponsStruct coupons;
        List<PromotionDiscountLabel> discountLabels;
        PromotionDiscountLabel promotionDiscountLabel2;
        PromotionProductPrivilegesStruct privilegeInfo4;
        PromotionProductCouponsStruct coupons2;
        List<PromotionDiscountLabel> discountLabels2;
        PromotionProductBaseStruct baseInfo2;
        PromotionProductBaseStruct baseInfo3;
        PromotionProductBaseStruct baseInfo4;
        InnerFlowAdData adData;
        Long creativeId2;
        PromotionProductPrivilegesStruct privilegeInfo5;
        PromotionProductLogisticsStruct logistics;
        PromotionProductExtraStruct extraInfo3;
        PromotionProductExtraStruct extraInfo4;
        PromotionProductExtraStruct extraInfo5;
        Integer applyCoupon;
        PromotionProductExtraStruct extraInfo6;
        String logExtra2;
        JSONObject jSONObjectOrNull5;
        String strOptString2;
        PromotionProductPriceStruct productPrice5;
        Map map2 = map;
        String str9 = str2;
        String str10 = str;
        if ((i & 4) != 0) {
            str10 = null;
        }
        if ((i & 16) != 0) {
            str9 = "";
        }
        if ((i & 32) != 0) {
            map2 = null;
        }
        feedProductEventTracker.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        if (c0de8 != null && (productFeedViewModel = c0de8.LJIJ) != null && (anchorV3ParamAl1 = productFeedViewModel.al1()) != null) {
            Promotion promotionLJFF = c0de8.LJFF();
            if (promotionLJFF != null) {
                promotionInfo = promotionLJFF.getPromotionInfo();
            } else {
                promotionInfo = null;
            }
            C340730DHg c340730DHg = new C340730DHg(c0de8.LIZJ());
            ProductFeedViewModel productFeedViewModel2 = c0de8.LJIJ;
            if (productFeedViewModel2 != null) {
                numValueOf = Integer.valueOf(productFeedViewModel2.u);
            } else {
                numValueOf = null;
            }
            c340730DHg.G2 = numValueOf;
            LIZ.getClass();
            LIZ(c340730DHg, promotionInfo);
            if (promotionInfo != null && (productPrice5 = promotionInfo.getProductPrice()) != null) {
                priceTrackingInfo = productPrice5.getPriceTrackingInfo();
            } else {
                priceTrackingInfo = null;
            }
            c340730DHg.v1 = priceTrackingInfo;
            if (promotionInfo != null && (extraInfo6 = promotionInfo.getExtraInfo()) != null && (logExtra2 = extraInfo6.getLogExtra()) != null && (jSONObjectOrNull5 = StringExtensionsKt.toJSONObjectOrNull(logExtra2)) != null && (strOptString2 = jSONObjectOrNull5.optString("new_gift_type")) != null && StringUtilKt.isNotNullOrEmpty(strOptString2)) {
                c340730DHg.v2 = strOptString2;
            }
            C0D4L c0d4l = C0D4L.LIZ;
            String sourcePage = anchorV3ParamAl1.getRequestParam().getSourcePage();
            c0d4l.getClass();
            c340730DHg.n = C0D4L.LIZ(sourcePage);
            if (promotionInfo != null && (extraInfo5 = promotionInfo.getExtraInfo()) != null && (applyCoupon = extraInfo5.getApplyCoupon()) != null) {
                c340730DHg.A = applyCoupon.intValue();
            }
            if (map2 != null) {
                c340730DHg.appendParam(map2);
            }
            c340730DHg.z = anchorV3ParamAl1.getWhichAccount();
            ECAdLogExtra adLogExtra = anchorV3ParamAl1.getAdLogExtra();
            if (adLogExtra != null) {
                logExtra = adLogExtra.getLogExtra();
            } else {
                logExtra = null;
            }
            c340730DHg.D = logExtra;
            if (promotionInfo != null && (extraInfo4 = promotionInfo.getExtraInfo()) != null) {
                zAreEqual = Intrinsics.areEqual(extraInfo4.getNeedCheck(), Boolean.FALSE);
            } else {
                zAreEqual = false;
            }
            String str11 = ProfileManager.VERSION;
            if (zAreEqual) {
                str3 = "0";
            } else {
                str3 = ProfileManager.VERSION;
            }
            c340730DHg.E = str3;
            if (LJII(promotionInfo)) {
                str4 = "0";
            } else {
                str4 = ProfileManager.VERSION;
            }
            c340730DHg.H = str4;
            if (promotionInfo != null && (extraInfo3 = promotionInfo.getExtraInfo()) != null) {
                shopId = extraInfo3.getShopId();
            } else {
                shopId = null;
            }
            c340730DHg.f1487J = shopId;
            if (LJII(promotionInfo)) {
                str5 = "directbuying";
            } else {
                str5 = "GROUP_BUYING";
            }
            c340730DHg.L = str5;
            c340730DHg.K = C0D9W.LIZLLL(promotionInfo);
            c340730DHg.N = str10;
            c340730DHg.P = C0D9W.LJIJI(promotionInfo);
            c340730DHg.f1488O = C0D9W.LJIIIIZZ(promotionInfo);
            if (promotionInfo != null && (privilegeInfo5 = promotionInfo.getPrivilegeInfo()) != null && (logistics = privilegeInfo5.getLogistics()) != null) {
                fastDispatch = logistics.getFastDispatch();
            } else {
                fastDispatch = null;
            }
            c340730DHg.Q = fastDispatch;
            c340730DHg.T = "product_fullscreen_card";
            String string = Integer.valueOf(c0de8.LJIL).toString();
            if (string == null) {
                string = "";
            }
            c340730DHg.w = string;
            c340730DHg.U = null;
            c340730DHg.M = "product_flow_page";
            c340730DHg.e = "full_screen_card";
            String entranceInfo2 = anchorV3ParamAl1.getEntranceInfo();
            if (entranceInfo2 != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo2)) != null) {
                jSONObjectOrNull.put("display_rank", String.valueOf(c0de8.LJIL));
                jSONObjectOrNull.put("ecom_group_type", "product_card");
                jSONObjectOrNull.put("inflow_product_card_mode", c0de8.LJJIIJZLJL);
                jSONObjectOrNull.put("module_label", "guess_you_like_product");
                if (map2 != null) {
                    for (Map.Entry entry : map2.entrySet()) {
                        jSONObjectOrNull.put((String) entry.getKey(), entry.getValue());
                    }
                }
                for (Map.Entry entry2 : ((LinkedHashMap) c0de8.LJJIII).entrySet()) {
                    jSONObjectOrNull.put((String) entry2.getKey(), entry2.getValue());
                }
                InnerFlowAdRawData innerFlowAdRawData = c0de8.LJIILLIIL;
                if (innerFlowAdRawData != null && (adData = innerFlowAdRawData.getAdData()) != null && (creativeId2 = adData.getCreativeId()) != null) {
                    long jLongValue = creativeId2.longValue();
                    jSONObjectOrNull.remove("cid");
                    jSONObjectOrNull.put("cid", String.valueOf(jLongValue));
                }
            } else {
                jSONObjectOrNull = null;
            }
            c340730DHg.o = String.valueOf(jSONObjectOrNull);
            if (promotionInfo == null || !promotionInfo.hasCoupon()) {
                str6 = "0";
            } else {
                str6 = ProfileManager.VERSION;
            }
            c340730DHg.g = str6;
            C0DBP c0dbpLIZLLL = c0de8.LIZLLL();
            if (c0dbpLIZLLL != null) {
                iAreEqual = Intrinsics.areEqual(c0dbpLIZLLL.LIZIZ(), Boolean.TRUE);
            } else {
                iAreEqual = 0;
            }
            c340730DHg.k = Integer.valueOf(iAreEqual);
            if (promotionInfo != null && (baseInfo4 = promotionInfo.getBaseInfo()) != null) {
                promotionId = baseInfo4.getPromotionId();
            } else {
                promotionId = null;
            }
            c340730DHg.c = promotionId;
            if (promotionInfo != null && (baseInfo3 = promotionInfo.getBaseInfo()) != null) {
                promotionSource = baseInfo3.getPromotionSource();
            } else {
                promotionSource = null;
            }
            c340730DHg.d = String.valueOf(promotionSource);
            if (promotionInfo != null && (baseInfo2 = promotionInfo.getBaseInfo()) != null) {
                productId = baseInfo2.getProductId();
            } else {
                productId = null;
            }
            c340730DHg.f1492t = productId;
            c340730DHg.p = anchorV3ParamAl1.getSourceMethod();
            c340730DHg.v = "guess_you_like_product";
            c340730DHg.b = anchorV3ParamAl1.getRequestParam().getAuthorId();
            c340730DHg.a = anchorV3ParamAl1.getRequestParam().getItemId();
            if (promotionInfo != null && (privilegeInfo4 = promotionInfo.getPrivilegeInfo()) != null && (coupons2 = privilegeInfo4.getCoupons()) != null && (discountLabels2 = coupons2.getDiscountLabels()) != null) {
                promotionDiscountLabel = (PromotionDiscountLabel) CollectionsKt___CollectionsKt.firstOrNull((List) discountLabels2);
            } else {
                promotionDiscountLabel = null;
            }
            c340730DHg.y = String.valueOf(PromotionDiscountLabelKt.getCashRebate(promotionDiscountLabel));
            if (promotionInfo != null && (privilegeInfo3 = promotionInfo.getPrivilegeInfo()) != null && (coupons = privilegeInfo3.getCoupons()) != null && (discountLabels = coupons.getDiscountLabels()) != null && (promotionDiscountLabel2 = (PromotionDiscountLabel) CollectionsKt___CollectionsKt.firstOrNull((List) discountLabels)) != null) {
                id = promotionDiscountLabel2.getId();
            } else {
                id = null;
            }
            c340730DHg.x = id;
            if (promotionInfo == null || (baseInfo = promotionInfo.getBaseInfo()) == null || baseInfo.getPrice() == null) {
                str7 = "0";
            } else {
                str7 = ProfileManager.VERSION;
            }
            c340730DHg.B = str7;
            C0DBP c0dbpLIZLLL2 = c0de8.LIZLLL();
            if (c0dbpLIZLLL2 != null) {
                strLIZ = c0dbpLIZLLL2.LIZ();
            } else {
                strLIZ = null;
            }
            c340730DHg.F = strLIZ;
            ECAdLogExtra adLogExtra2 = anchorV3ParamAl1.getAdLogExtra();
            if (adLogExtra2 == null || (creativeId = adLogExtra2.getCreativeId()) == null) {
                creativeId = null;
            }
            c340730DHg.G = creativeId;
            c340730DHg.S = c0de8.LJIJJ;
            c340730DHg.T = "guess_you_like_product";
            c340730DHg.v = "guess_you_like_product";
            c340730DHg.r = "product_flow_page";
            String strJoinToString$default2 = null;
            c340730DHg.U = null;
            ProductFeedViewModel productFeedViewModel3 = c0de8.LJIJ;
            if (productFeedViewModel3 != null && (anchorV3ParamAl12 = productFeedViewModel3.al1()) != null && (logExtraData = anchorV3ParamAl12.getLogExtraData()) != null) {
                inflowRecommendType = logExtraData.getInflowRecommendType();
            } else {
                inflowRecommendType = null;
            }
            c340730DHg.L1 = String.valueOf(inflowRecommendType);
            String entranceInfo3 = anchorV3ParamAl1.getEntranceInfo();
            if (entranceInfo3 != null && (jSONObjectOrNull4 = StringExtensionsKt.toJSONObjectOrNull(entranceInfo3)) != null) {
                c340730DHg.q = jSONObjectOrNull4.optString("carrier_source", "");
                c340730DHg.p = jSONObjectOrNull4.optString("source_method", "");
                c340730DHg.R = jSONObjectOrNull4.optString("search_params", "");
                c340730DHg.b1 = jSONObjectOrNull4.optString("product_source_page", "");
            }
            c340730DHg.appendParam(C0DHW.LIZIZ(anchorV3ParamAl1.getEntranceInfo()));
            c340730DHg.g1 = "product_card";
            String entranceInfo4 = anchorV3ParamAl1.getEntranceInfo();
            if (entranceInfo4 != null && (jSONObjectOrNull3 = StringExtensionsKt.toJSONObjectOrNull(entranceInfo4)) != null) {
                strOptString = jSONObjectOrNull3.optString("carrier_source");
            } else {
                strOptString = null;
            }
            c340730DHg.q = strOptString;
            c340730DHg.f1490Y = anchorV3ParamAl1.getVideoId();
            if (promotionInfo != null) {
                strLIZ2 = C338690D9k.LIZ(promotionInfo);
            } else {
                strLIZ2 = null;
            }
            c340730DHg.L0 = strLIZ2;
            if (promotionInfo != null && (activityVOLIZJ = C339470DCk.LIZJ(promotionInfo)) != null) {
                activityName = activityVOLIZJ.getActivityName();
            } else {
                activityName = null;
            }
            c340730DHg.Z = activityName;
            if (promotionInfo != null && (privilegeInfo2 = promotionInfo.getPrivilegeInfo()) != null && (services = privilegeInfo2.getServices()) != null) {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(services, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS359S0000000_7.get$arr$(179), 30, null);
            } else {
                strJoinToString$default = null;
            }
            c340730DHg.H0 = strJoinToString$default;
            c340730DHg.u = productFeedViewModel.cl1();
            C0DHW.LIZ(c340730DHg, anchorV3ParamAl1.getEntranceInfo());
            if (promotionInfo != null && (extraInfo2 = promotionInfo.getExtraInfo()) != null) {
                entranceInfo = extraInfo2.getEntranceInfo();
            } else {
                entranceInfo = null;
            }
            C0DHW.LIZ(c340730DHg, entranceInfo);
            String entranceInfo5 = anchorV3ParamAl1.getEntranceInfo();
            if (entranceInfo5 != null && (jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(entranceInfo5)) != null) {
                c340730DHg.y1 = jSONObjectOrNull2.optString("share_object");
                c340730DHg.C1 = jSONObjectOrNull2.optString("share_content");
            }
            Promotion promotionLJFF2 = c0de8.LJFF();
            if (promotionLJFF2 == null || (promotionInfo6 = promotionLJFF2.getPromotionInfo()) == null || (extraInfo = promotionInfo6.getExtraInfo()) == null || extraInfo.getProductVideo() == null) {
                str11 = "0";
            }
            c340730DHg.H1 = str11;
            c340730DHg.P1 = c0de8.LJJIIJZLJL;
            if (str9 != null && StringUtilsKt.takeIfNotEmpty(str9) != null) {
                InterfaceC330220CqH.LIZ.getClass();
                c340730DHg.appendParam("btm_id", str9, C330200CqF.LIZIZ);
            }
            Promotion promotionLJFF3 = c0de8.LJFF();
            if (promotionLJFF3 != null && (promotionInfo5 = promotionLJFF3.getPromotionInfo()) != null) {
                productPrice = promotionInfo5.getProductPrice();
            } else {
                productPrice = null;
            }
            c340730DHg.T1 = String.valueOf(C0DAJ.LJFF(productPrice));
            Promotion promotionLJFF4 = c0de8.LJFF();
            if (promotionLJFF4 != null && (promotionInfo4 = promotionLJFF4.getPromotionInfo()) != null) {
                productPrice2 = promotionInfo4.getProductPrice();
            } else {
                productPrice2 = null;
            }
            c340730DHg.V1 = String.valueOf(C0DAJ.LJIIJ(productPrice2));
            Promotion promotionLJFF5 = c0de8.LJFF();
            if (promotionLJFF5 != null && (promotionInfo3 = promotionLJFF5.getPromotionInfo()) != null) {
                productPrice3 = promotionInfo3.getProductPrice();
            } else {
                productPrice3 = null;
            }
            c340730DHg.b2 = String.valueOf(C0DAJ.LJIIIZ(productPrice3));
            Promotion promotionLJFF6 = c0de8.LJFF();
            if (promotionLJFF6 != null && (promotionInfo2 = promotionLJFF6.getPromotionInfo()) != null) {
                productPrice4 = promotionInfo2.getProductPrice();
            } else {
                productPrice4 = null;
            }
            c340730DHg.g2 = String.valueOf(C0DAJ.LJI(productPrice4));
            if (c0de8.LJIJJLI) {
                str8 = "product";
            } else {
                str8 = UGCMonitor.TYPE_VIDEO;
            }
            c340730DHg.p1 = str8;
            c340730DHg.appendParam(c0de8.LJJIII);
            if (promotionInfo != null && (privilegeInfo = promotionInfo.getPrivilegeInfo()) != null && (tagCodeList = privilegeInfo.getTagCodeList()) != null) {
                strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(tagCodeList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            }
            c340730DHg.appendParam("tag_code_list", strJoinToString$default2);
            C0D93.LIZLLL(c340730DHg, context);
        }
    }

    public static void LJIJJLI(FeedProductEventTracker feedProductEventTracker, Context context, C0DE8 itemAnchor, String str, String str2, boolean z, Map map, int i) {
        Map map2 = map;
        boolean z2 = z;
        String str3 = str2;
        String str4 = str;
        if ((i & 4) != 0) {
            str4 = null;
        }
        if ((i & 8) != 0) {
            str3 = "";
        }
        if ((i & 16) != 0) {
            z2 = false;
        }
        if ((i & 32) != 0) {
            map2 = null;
        }
        feedProductEventTracker.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemAnchor, "itemAnchor");
        C340730DHg c340730DHgLIZJ = LIZJ(itemAnchor, str4, str3, z2, map2, null);
        if (c340730DHgLIZJ != null) {
            C0D93.LIZLLL(c340730DHgLIZJ, context);
        }
    }

    public static void LJJIFFI(final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8) {
        final int i = 4;
        Single.fromCallable(new Callable() { // from class: X.0DTP
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C0DTQ c0dtq = new C0DTQ();
                String str9 = str;
                String str10 = "";
                if (str9 == null) {
                    str9 = "";
                }
                c0dtq.a = str9;
                String str11 = str2;
                if (str11 == null) {
                    str11 = "";
                }
                c0dtq.b = str11;
                String str12 = str3;
                if (str12 == null) {
                    str12 = "";
                }
                c0dtq.c = str12;
                String str13 = str4;
                if (str13 == null) {
                    str13 = "";
                }
                c0dtq.d = str13;
                String str14 = str5;
                if (str14 == null) {
                    str14 = "";
                }
                c0dtq.e = str14;
                String str15 = str6;
                if (str15 == null) {
                    str15 = "";
                }
                c0dtq.f = str15;
                String str16 = str7;
                if (str16 == null) {
                    str16 = "";
                }
                c0dtq.g = str16;
                String str17 = str8;
                if (str17 != null) {
                    str10 = str17;
                }
                c0dtq.h = str10;
                Integer num = i;
                if (num != null) {
                    if (num.intValue() == 2) {
                        C0D93.LIZ(c0dtq, null, null);
                    } else if (num.intValue() == 0) {
                        C0D93.LIZIZ(c0dtq, null);
                    }
                }
                c0dtq.buildLogParams();
                InterfaceC330220CqH.LIZ.getClass();
                c0dtq.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                return c0dtq;
            }
        }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
    }

    public static void LJJJJJL(final C0DE8 c0de8, final Context context, final String str, final String str2, final String str3, final String str4, String str5, final String str6) {
        final ProductFeedViewModel productFeedViewModel;
        final PromotionProductStruct promotionInfo;
        PromotionProductAuthorEntriesStruct entryInfo;
        final String str7 = str5;
        if (c0de8 != null && (productFeedViewModel = c0de8.LJIJ) != null) {
            Promotion promotionLJFF = c0de8.LJFF();
            if (promotionLJFF != null) {
                promotionInfo = promotionLJFF.getPromotionInfo();
            } else {
                promotionInfo = null;
            }
            if (!StringUtilKt.isNotNullOrEmpty(str7)) {
                if (promotionInfo != null && (entryInfo = promotionInfo.getEntryInfo()) != null && entryInfo.getShopEntry() != null) {
                    str7 = "window";
                } else {
                    str7 = "shop";
                }
            }
            final int i = 2;
            final List listListOf = CollectionsKt__CollectionsJVMKt.listOf("product_id");
            Single.fromCallable(new Callable() { // from class: X.0DAh
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String authorId;
                    String str8;
                    PromotionProductAuthorEntriesStruct entryInfo2;
                    PromotionProductShopEntryStruct shopEntry;
                    ShopBindAuthorDTO shopBindAuthor;
                    PromotionProductExtraStruct extraInfo;
                    C338940DAj c338940DAj = new C338940DAj("click_store_entrance");
                    AnchorV3Param anchorV3ParamAl1 = productFeedViewModel.al1();
                    if (anchorV3ParamAl1 != null) {
                        C0D4L c0d4l = C0D4L.LIZ;
                        String sourcePage = anchorV3ParamAl1.getRequestParam().getSourcePage();
                        c0d4l.getClass();
                        c338940DAj.e = C0D4L.LIZ(sourcePage);
                    }
                    ProductFeedViewModel productFeedViewModel2 = productFeedViewModel;
                    productFeedViewModel2.getClass();
                    c338940DAj.a = String.valueOf(System.currentTimeMillis() - productFeedViewModel2.A);
                    c338940DAj.f = C0D9W.LIZLLL(promotionInfo);
                    PromotionProductStruct promotionProductStruct = promotionInfo;
                    String shopId = null;
                    if (promotionProductStruct != null && (extraInfo = promotionProductStruct.getExtraInfo()) != null) {
                        shopId = extraInfo.getShopId();
                    }
                    c338940DAj.g = shopId;
                    c338940DAj.h = str7;
                    PromotionProductStruct promotionProductStruct2 = promotionInfo;
                    if (promotionProductStruct2 == null || (entryInfo2 = promotionProductStruct2.getEntryInfo()) == null || (((shopEntry = entryInfo2.getShopEntry()) == null || (authorId = shopEntry.getShopAuthorId()) == null) && ((shopBindAuthor = entryInfo2.getShopBindAuthor()) == null || (authorId = shopBindAuthor.getAuthorId()) == null))) {
                        authorId = "";
                    }
                    c338940DAj.b = authorId;
                    c338940DAj.i = c0de8.LJJIIJZLJL;
                    if (StringUtilKt.isNotNullOrEmpty(str2)) {
                        str8 = str2;
                    } else if (c0de8.LJIJJLI) {
                        str8 = "product_flow_page_102";
                    } else {
                        str8 = "product_flow_page_101";
                    }
                    c338940DAj.d = str8;
                    String str9 = str;
                    if (str9 != null && StringUtilsKt.takeIfNotEmpty(str9) != null) {
                        String str10 = str;
                        InterfaceC330220CqH.LIZ.getClass();
                        c338940DAj.appendParam("btm_id", str10, C330200CqF.LIZIZ);
                    }
                    c338940DAj.c = str6;
                    c338940DAj.k = str4;
                    c338940DAj.l = str3;
                    AnchorV3Param anchorV3ParamAl12 = productFeedViewModel.al1();
                    if (anchorV3ParamAl12 != null) {
                        c338940DAj.j = anchorV3ParamAl12.getRequestParam().getSourcePage();
                    }
                    Integer num = i;
                    if (num != null) {
                        if (num.intValue() == 2) {
                            C0D93.LIZ(c338940DAj, context, listListOf);
                        } else if (num.intValue() == 0) {
                            C0D93.LIZIZ(c338940DAj, context);
                        }
                    }
                    c338940DAj.buildLogParams();
                    InterfaceC330220CqH.LIZ.getClass();
                    c338940DAj.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                    return c338940DAj;
                }
            }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0206  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C340730DHg LIZIZ(com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel r13, com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r14, java.lang.String r15, java.lang.String r16, boolean r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, boolean r21, java.util.Map r22, java.util.Map r23) {
        /*
            Method dump skipped, instructions count: 1003
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.event.FeedProductEventTracker.LIZIZ(com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel, com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, boolean, java.util.Map, java.util.Map):X.0DHg");
    }

    public static void LJIILJJIL(FeedProductEventTracker feedProductEventTracker, ProductFeedViewModel vm, Context context, PromotionProductStruct promotionProductStruct, String str, String str2, boolean z, String inflowProductCardMode, String str3, String str4, boolean z2, Map map, Map map2, int i) {
        Map map3 = map2;
        boolean z3 = z2;
        Map map4 = map;
        String str5 = str3;
        boolean z4 = z;
        String str6 = str2;
        String str7 = str4;
        String str8 = str;
        if ((i & 8) != 0) {
            str8 = null;
        }
        if ((i & 16) != 0) {
            str6 = null;
        }
        if ((i & 32) != 0) {
            z4 = false;
        }
        if ((i & 128) != 0) {
            str5 = "";
        }
        if ((i & 256) != 0) {
            str7 = null;
        }
        if ((i & 512) != 0) {
            z3 = false;
        }
        if ((i & 1024) != 0) {
            map4 = null;
        }
        if ((i & 2048) != 0) {
            map3 = null;
        }
        feedProductEventTracker.getClass();
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(inflowProductCardMode, "inflowProductCardMode");
        C340730DHg c340730DHgLIZIZ = LIZIZ(vm, promotionProductStruct, str8, str6, z4, inflowProductCardMode, str5, str7, z3, map4, map3);
        if (c340730DHgLIZIZ != null) {
            C0D93.LIZJ(c340730DHgLIZIZ, context, null);
        }
    }
}
