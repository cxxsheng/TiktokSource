package com.bytedance.android.shopping.feed.utils;

import X.C0D9W;
import X.C0DAA;
import X.C0DAI;
import X.C0DAK;
import X.C0DAZ;
import X.C0DCO;
import X.C0DE8;
import X.C0DHV;
import X.C322300CdV;
import X.C336300D0f;
import X.C338740D9p;
import X.C338750D9q;
import X.C339470DCk;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.InnerFlowAdData;
import com.bytedance.android.ec.model.InnerFlowAdRawData;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.order.ECOrderTrackerData;
import com.bytedance.android.ec.model.order.ILogClickBuyButtonCallback;
import com.bytedance.android.ec.model.order.ProductDetailPageParams;
import com.bytedance.android.ec.model.order.ProductPurchaseInfo;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ProductFeedActionHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static AnchorV3Param LIZ(AnchorV3Param anchorV3Param, C0DE8 c0de8) throws JSONException {
        JSONObject jSONObjectOrNull;
        String string;
        String logExtra;
        String string2;
        String string3;
        Long awemeId;
        Long creativeId;
        InnerFlowAdData adData;
        Long creativeId2;
        Intrinsics.checkNotNullParameter(anchorV3Param, "<this>");
        if (c0de8 == null || c0de8.LJIILLIIL == null) {
            return anchorV3Param;
        }
        if (!c0de8.LJIJJLI && anchorV3Param.getRequestParam().getAggParams() != null) {
            return anchorV3Param;
        }
        String entranceInfo = anchorV3Param.getEntranceInfo();
        ECAdLogExtra eCAdLogExtraLIZIZ = null;
        if (entranceInfo != null) {
            jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo);
        } else {
            jSONObjectOrNull = null;
        }
        InnerFlowAdRawData innerFlowAdRawData = c0de8.LJIILLIIL;
        if (innerFlowAdRawData != null && (adData = innerFlowAdRawData.getAdData()) != null && (creativeId2 = adData.getCreativeId()) != null) {
            string = creativeId2.toString();
        } else {
            string = null;
        }
        InnerFlowAdRawData innerFlowAdRawData2 = c0de8.LJIILLIIL;
        if (innerFlowAdRawData2 != null) {
            logExtra = innerFlowAdRawData2.getLogExtra();
        } else {
            logExtra = null;
        }
        if (string != null && logExtra != null && jSONObjectOrNull != null) {
            jSONObjectOrNull.putOpt("cid", string);
            jSONObjectOrNull.putOpt("log_extra", logExtra);
        }
        InnerFlowAdRawData innerFlowAdRawData3 = c0de8.LJIILLIIL;
        if (innerFlowAdRawData3 != null) {
            C336300D0f c336300D0f = C336300D0f.LIZ;
            InnerFlowAdData adData2 = innerFlowAdRawData3.getAdData();
            if (adData2 != null && (creativeId = adData2.getCreativeId()) != null) {
                string2 = creativeId.toString();
            } else {
                string2 = null;
            }
            String logExtra2 = innerFlowAdRawData3.getLogExtra();
            InnerFlowAdData adData3 = innerFlowAdRawData3.getAdData();
            if (adData3 != null && (awemeId = adData3.getAwemeId()) != null) {
                string3 = awemeId.toString();
            } else {
                string3 = null;
            }
            c336300D0f.getClass();
            eCAdLogExtraLIZIZ = C336300D0f.LIZIZ(string2, logExtra2, null, string3);
        }
        return anchorV3Param.copy(anchorV3Param.requestParam, anchorV3Param.currentPromotion, anchorV3Param.productId, anchorV3Param.promotions, anchorV3Param.currentPromotionId, anchorV3Param.authorId, anchorV3Param.secAuthorId, eCAdLogExtraLIZIZ, anchorV3Param.boltParam, anchorV3Param.followStatus, anchorV3Param.enterMethod, String.valueOf(jSONObjectOrNull), anchorV3Param.sourceBtmToken, anchorV3Param.sourceMethod, anchorV3Param.searchId, anchorV3Param.isReceptor, anchorV3Param.isLuban, anchorV3Param.eComEntranceFrom, anchorV3Param.v3EventsAdditions, anchorV3Param.showSkuPanel, anchorV3Param.uiParam, anchorV3Param.applyCouponIds, anchorV3Param.whichAccount, anchorV3Param.monitorName, anchorV3Param.newMonitorName, anchorV3Param.fullPageMonitorName, anchorV3Param.commentMonitorName, anchorV3Param.isFullScreen, anchorV3Param.recommendInfo, anchorV3Param.anchorV3ExtraData, anchorV3Param.logExtraData, anchorV3Param.frameCoverImage, anchorV3Param.videoId, anchorV3Param.sellingPoint, anchorV3Param.activityType, anchorV3Param.activityLabel, anchorV3Param.commentEnterFrom, anchorV3Param.sessionId, anchorV3Param.adUiControlParams, anchorV3Param.taskInfo, anchorV3Param.pageInternalFlowStyle, anchorV3Param.adType, anchorV3Param.frontCategoryId, anchorV3Param.frontCategoryName, anchorV3Param.firstCategoryId, anchorV3Param.firstCategoryName, anchorV3Param.pageName, anchorV3Param.adInnerFlowLogExtra, anchorV3Param.rawCreativeId, anchorV3Param.authorOpenId, anchorV3Param.isOptInflowCode, anchorV3Param.innerLandingImageSearch, anchorV3Param.fullProductFlowConfig, anchorV3Param.enableInflowList);
    }

    public static void LJI(Context context, boolean z, boolean z2) {
        String string;
        if (z) {
            ResourceHelper.Companion companion = ResourceHelper.Companion;
            if (z2) {
                string = companion.getString(context, R.string.__res_0x7f11274a, new Object[0]);
            } else {
                string = companion.getString(context, R.string.__res_0x7f1115d0, new Object[0]);
            }
        } else {
            ResourceHelper.Companion companion2 = ResourceHelper.Companion;
            if (z2) {
                string = companion2.getString(context, R.string.__res_0x7f1117e0, new Object[0]);
            } else {
                string = companion2.getString(context, R.string.__res_0x7f1117e1, new Object[0]);
            }
        }
        UIUtils.displayToast(context, string);
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x0593  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x018a A[LOOP:0: B:54:0x0184->B:56:0x018a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e2  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJ(android.content.Context r63, X.C0DE8 r64, java.lang.String r65, java.lang.String r66) {
        /*
            Method dump skipped, instructions count: 2016
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.utils.ProductFeedActionHelper.LJ(android.content.Context, X.0DE8, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x024c A[LOOP:1: B:103:0x0246->B:105:0x024c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x038a A[Catch: Exception -> 0x039f, LOOP:2: B:275:0x0384->B:157:0x038a, LOOP_END, TRY_LEAVE, TryCatch #1 {Exception -> 0x039f, blocks: (B:155:0x0384, B:157:0x038a), top: B:275:0x0384 }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x05ba  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0212 A[LOOP:0: B:96:0x020c->B:98:0x0212, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x021c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJFF(android.content.Context r47, X.C0DE8 r48, final boolean r49, java.lang.String r50, java.lang.String r51) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.utils.ProductFeedActionHelper.LJFF(android.content.Context, X.0DE8, boolean, java.lang.String, java.lang.String):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x018c  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZJ(X.C0DE8 r44, android.view.View r45, androidx.fragment.app.Fragment r46, com.bytedance.android.btm.api.model.BtmModel r47, com.bytedance.android.shopping.data.api.AddCartListener r48, kotlin.jvm.functions.Function1<? super com.bytedance.android.ec.model.sku.SkuProductDetailInfo, kotlin.Unit> r49) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 909
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.utils.ProductFeedActionHelper.LIZJ(X.0DE8, android.view.View, androidx.fragment.app.Fragment, com.bytedance.android.btm.api.model.BtmModel, com.bytedance.android.shopping.data.api.AddCartListener, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d9 A[LOOP:0: B:43:0x00d3->B:45:0x00d9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e8 A[PHI: r27 r28
      0x00e8: PHI (r27v2 java.lang.String) = (r27v1 java.lang.String), (r27v10 java.lang.String) binds: [B:48:0x00e5, B:33:0x00a3] A[DONT_GENERATE, DONT_INLINE]
      0x00e8: PHI (r28v1 java.lang.String) = (r28v0 java.lang.String), (r28v9 java.lang.String) binds: [B:48:0x00e5, B:33:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ee A[PHI: r27 r28 r29 r30
      0x00ee: PHI (r27v3 java.lang.String) = (r27v2 java.lang.String), (r27v9 java.lang.String) binds: [B:52:0x00ec, B:36:0x00b1] A[DONT_GENERATE, DONT_INLINE]
      0x00ee: PHI (r28v2 java.lang.String) = (r28v1 java.lang.String), (r28v8 java.lang.String) binds: [B:52:0x00ec, B:36:0x00b1] A[DONT_GENERATE, DONT_INLINE]
      0x00ee: PHI (r29v1 java.lang.String) = (r29v0 java.lang.String), (r29v7 java.lang.String) binds: [B:52:0x00ec, B:36:0x00b1] A[DONT_GENERATE, DONT_INLINE]
      0x00ee: PHI (r30v1 java.lang.Integer) = (r30v0 java.lang.Integer), (r30v7 java.lang.Integer) binds: [B:52:0x00ec, B:36:0x00b1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f3 A[PHI: r27 r28 r29 r30 r31
      0x00f3: PHI (r27v4 java.lang.String) = (r27v3 java.lang.String), (r27v8 java.lang.String) binds: [B:54:0x00f0, B:39:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x00f3: PHI (r28v3 java.lang.String) = (r28v2 java.lang.String), (r28v7 java.lang.String) binds: [B:54:0x00f0, B:39:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x00f3: PHI (r29v2 java.lang.String) = (r29v1 java.lang.String), (r29v6 java.lang.String) binds: [B:54:0x00f0, B:39:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x00f3: PHI (r30v2 java.lang.Integer) = (r30v1 java.lang.Integer), (r30v6 java.lang.Integer) binds: [B:54:0x00f0, B:39:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x00f3: PHI (r31v1 java.lang.String) = (r31v0 java.lang.String), (r31v5 java.lang.String) binds: [B:54:0x00f0, B:39:0x00bb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0167  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(androidx.fragment.app.Fragment r45, com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r46, android.view.View r47, com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel r48, boolean r49, java.lang.String r50, java.lang.String r51) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 748
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.utils.ProductFeedActionHelper.LIZIZ(androidx.fragment.app.Fragment, com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct, android.view.View, com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel, boolean, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:200:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x060f  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x061c  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x061f  */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v5, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII(android.view.View r85, X.C0DE8 r86, java.lang.String r87, java.lang.String r88, java.lang.String r89, java.lang.String r90, int r91) {
        /*
            Method dump skipped, instructions count: 1644
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.utils.ProductFeedActionHelper.LJII(android.view.View, X.0DE8, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZLLL(View view, FragmentActivity fragmentActivity, C0DE8 c0de8, ILogClickBuyButtonCallback iLogClickBuyButtonCallback, Function1 function1, PromotionProductStruct promotionProductStruct, String str, BtmItemBuilder btmItemBuilder, BtmModel btmModel, boolean z, Function1 function12, String str2, String str3, int i) {
        PromotionProductStruct promotionInfo;
        ProductFeedViewModel productFeedViewModel;
        ActivityVO activityVOLIZJ;
        C338750D9q c338750D9qLIZ;
        AnchorV3Param anchorV3ParamLIZ;
        boolean z2;
        Integer numLJFF;
        JSONObject jSONObject;
        String enterFrom;
        IECAnchorV3Service anchorV3Service;
        String str4;
        ECLogExtraData logExtraData;
        JSONObject jSONObjectLIZ;
        JSONObject jSONObject2;
        C0DCO c0dcoLJIIJJI;
        BtmItemBuilder btmItemBuilder2 = btmItemBuilder;
        String str5 = str2;
        String str6 = str;
        Function1 function13 = function12;
        boolean z3 = z;
        String str7 = str3;
        Function1 function14 = function1;
        BtmModel btmModel2 = btmModel;
        ILogClickBuyButtonCallback iLogClickBuyButtonCallback2 = iLogClickBuyButtonCallback;
        if ((i & 8) != 0) {
            iLogClickBuyButtonCallback2 = null;
        }
        if ((i & 16) != 0) {
            function14 = null;
        }
        if ((i & 32) != 0) {
            promotionProductStruct = null;
        }
        if ((i & 64) != 0) {
            str6 = null;
        }
        if ((i & 128) != 0) {
            btmItemBuilder2 = null;
        }
        if ((i & 256) != 0) {
            btmModel2 = null;
        }
        if ((i & 512) != 0) {
            z3 = true;
        }
        if ((i & 1024) != 0) {
            function13 = null;
        }
        if ((i & 2048) != 0) {
            str5 = null;
        }
        if ((i & 4096) != 0) {
            str7 = null;
        }
        Intrinsics.checkNotNullParameter(view, "view");
        if (fragmentActivity != null) {
            if (promotionProductStruct == null) {
                if (c0de8 != null) {
                    Promotion promotionLJFF = c0de8.LJFF();
                    if (promotionLJFF != null) {
                        promotionInfo = promotionLJFF.getPromotionInfo();
                        productFeedViewModel = c0de8.LJIJ;
                        if (productFeedViewModel == null && !C322300CdV.LIZ(view.getId(), 800L)) {
                            if (promotionInfo != null) {
                                activityVOLIZJ = C339470DCk.LIZJ(promotionInfo);
                                c338750D9qLIZ = C338740D9p.LIZ(promotionInfo);
                            } else {
                                activityVOLIZJ = null;
                                c338750D9qLIZ = null;
                            }
                            if (activityVOLIZJ != null) {
                                if (activityVOLIZJ.getActivityType() != 5) {
                                    if (activityVOLIZJ != null && activityVOLIZJ.getActivityType() == 4) {
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            }
                            if (c338750D9qLIZ != null && c338750D9qLIZ.LIZ && (activityVOLIZJ == null || activityVOLIZJ.getActivityType() != 13)) {
                                return;
                            }
                            AnchorV3Param anchorV3ParamAl1 = productFeedViewModel.al1();
                            if (anchorV3ParamAl1 != null) {
                                anchorV3ParamLIZ = LIZ(anchorV3ParamAl1, c0de8);
                            } else {
                                anchorV3ParamLIZ = null;
                            }
                            if (C0DAA.LIZ(anchorV3ParamLIZ) && str5 != null && str5.length() != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!c0de8.LJIJJLI && anchorV3ParamLIZ != null && AnchorV3ParamKt.LIZIZ(anchorV3ParamLIZ)) {
                                JSONObject jSONObjectLIZ2 = AnchorV3ParamKt.LIZ(anchorV3ParamLIZ);
                                if (jSONObjectLIZ2 != null) {
                                    new C0DAI(jSONObjectLIZ2).post(null, null);
                                }
                            } else {
                                C0DAZ.LIZ(c0de8.LJIILLIIL);
                            }
                            ECOrderTrackerData eCOrderTrackerDataLJJIFFI = C0D9W.LJJIFFI(anchorV3ParamLIZ);
                            C0DHV c0dhvLJIIIIZZ = c0de8.LJIIIIZZ();
                            if (c0dhvLJIIIIZZ != null && (c0dcoLJIIJJI = c0dhvLJIIIIZZ.LJIIJJI()) != null) {
                                numLJFF = c0dcoLJIIJJI.LJFF();
                            } else {
                                numLJFF = null;
                            }
                            if (promotionProductStruct != null && numLJFF != null && (numLJFF.intValue() == 4 || numLJFF.intValue() == 3)) {
                                String entranceInfo = eCOrderTrackerDataLJJIFFI.getEntranceInfo();
                                if (entranceInfo != null && (jSONObject2 = StringExtensionsKt.toJSONObject(entranceInfo)) != null) {
                                    jSONObject2.put("inflow_coupon_type", ProfileManager.VERSION);
                                    jSONObject2.put("product_source_page", "product_flow_page");
                                    jSONObject2.put("carrier_source", "ecom_new_channel");
                                    jSONObject2.put("module_label", "guess_you_like_product");
                                    jSONObject2.put("recommend_info", str6);
                                    jSONObject2.put("click_area", "buynow");
                                } else {
                                    jSONObject2 = null;
                                }
                                eCOrderTrackerDataLJJIFFI.setEntranceInfo(String.valueOf(jSONObject2));
                            }
                            String entranceInfo2 = eCOrderTrackerDataLJJIFFI.getEntranceInfo();
                            if (entranceInfo2 != null && (jSONObject = StringExtensionsKt.toJSONObject(entranceInfo2)) != null) {
                                try {
                                    jSONObject.put("display_rank", c0de8.LJIL);
                                    if (str5 != null && AnchorV3ParamKt.isNotNullOrEmpty(str5)) {
                                        jSONObject.put("inflow_main_card_location", str5);
                                    }
                                    if (str7 != null && AnchorV3ParamKt.isNotNullOrEmpty(str7)) {
                                        jSONObject.put("search_id", str7);
                                    }
                                    for (Map.Entry entry : ((LinkedHashMap) c0de8.LJJIII).entrySet()) {
                                        jSONObject.put((String) entry.getKey(), entry.getValue());
                                    }
                                    if (anchorV3ParamLIZ != null && (jSONObjectLIZ = AnchorV3ParamKt.LIZ(anchorV3ParamLIZ)) != null) {
                                        jSONObject.put("creative_id", jSONObjectLIZ.optString("cid"));
                                    }
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.sh.f.ut.pro141", "doobuybutcli3", "org/json/JSONException", ProfileManager.VERSION);
                                    ECExceptionMonitor.ensureNotReachHere(e);
                                }
                            } else {
                                jSONObject = null;
                            }
                            eCOrderTrackerDataLJJIFFI.setEntranceInfo(String.valueOf(jSONObject));
                            Lazy lazy = DataChecker.LIZ;
                            AnchorV3Param anchorV3ParamAl12 = productFeedViewModel.al1();
                            String str8 = "";
                            if (anchorV3ParamAl12 == null || (logExtraData = anchorV3ParamAl12.getLogExtraData()) == null || (enterFrom = logExtraData.getEnterFrom()) == null) {
                                enterFrom = "";
                            }
                            String entranceInfo3 = eCOrderTrackerDataLJJIFFI.getEntranceInfo();
                            if (entranceInfo3 != null) {
                                str8 = entranceInfo3;
                            }
                            DataChecker.LIZ(fragmentActivity, enterFrom, "buy_now", str8);
                            IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
                            if (iEShoppingService == null || (anchorV3Service = iEShoppingService.getAnchorV3Service()) == 0) {
                                return;
                            }
                            SkuRestoreState skuRestoreState = productFeedViewModel.B;
                            if (promotionProductStruct != null && numLJFF != null && (numLJFF.intValue() == 4 || numLJFF.intValue() == 3)) {
                                str4 = "1002,1064";
                            } else {
                                str4 = productFeedViewModel.D;
                            }
                            anchorV3Service.jumpToPlaceOrder(fragmentActivity, eCOrderTrackerDataLJJIFFI, new ProductPurchaseInfo(z3, promotionInfo, "product_flow_page", function14, new ALambdaS281S0300000_7(promotionInfo, view, productFeedViewModel, 29), new ALambdaS281S0300000_7(productFeedViewModel, promotionInfo, view, 30), skuRestoreState, new ALambdaS891S0100000_7(productFeedViewModel, 354), C0DAK.LIZIZ(c0de8, str4, null)), new ProductDetailPageParams(null, null, null, false, false, null, null, null, 0L, null, null, productFeedViewModel.cl1(), null, null, null, null, Boolean.valueOf(z2)), btmItemBuilder2, btmModel2, iLogClickBuyButtonCallback2, function13);
                            return;
                        }
                    }
                    promotionInfo = null;
                } else {
                    return;
                }
            } else {
                promotionInfo = promotionProductStruct;
            }
            if (c0de8 == null) {
                return;
            }
            productFeedViewModel = c0de8.LJIJ;
            if (productFeedViewModel == null) {
            }
        }
    }
}
