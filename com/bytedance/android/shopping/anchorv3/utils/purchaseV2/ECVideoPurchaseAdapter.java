package com.bytedance.android.shopping.anchorv3.utils.purchaseV2;

import X.C0D9P;
import X.C339170DBg;
import X.C339210DBk;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.common.api.ISkuPanelService;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuCheckPayNotificationResponse;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.shopping.anchorv3.sku.SkuParam;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.data.api.ChainPoint;
import com.bytedance.android.shopping.data.api.IChainMonitor;
import com.bytedance.android.shopping.data.api.IECBuyNowService;
import com.bytedance.memoryx.StringBuilderCache;
import com.heytap.mcssdk.constant.MessageConstant;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ECVideoPurchaseAdapter {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:102:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0189  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(final int r16, final com.bytedance.android.ec.model.sku.SkuParams r17, java.lang.String r18, java.lang.String r19, final java.lang.String r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.utils.purchaseV2.ECVideoPurchaseAdapter.LIZIZ(int, com.bytedance.android.ec.model.sku.SkuParams, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:0x02bd, code lost:
    
        if (r15 != null) goto L141;
     */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0297  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.ec.model.order.IOrderSchema LIZ(final int r16, final com.bytedance.android.btm.api.model.BtmModel r17, final com.bytedance.android.ec.model.sku.SkuParams r18, java.lang.String r19, java.lang.String r20, final java.lang.String r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 760
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.utils.purchaseV2.ECVideoPurchaseAdapter.LIZ(int, com.bytedance.android.btm.api.model.BtmModel, com.bytedance.android.ec.model.sku.SkuParams, java.lang.String, java.lang.String, java.lang.String):com.bytedance.android.ec.model.order.IOrderSchema");
    }

    public static ISkuPanelService LIZJ(FragmentManager fragmentManager, SkuParams skuParams, BtmModel btmModel, SkuParam skuParam, Function1 function1, Function1 function12, Function1 function13, int i, IChainMonitor iChainMonitor) {
        if (iChainMonitor != null) {
            iChainMonitor.addPoint(ChainPoint.CREATE_SCHEMA_END, Long.valueOf(System.currentTimeMillis()));
        }
        IECCommonService iECCommonService = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class);
        if (iECCommonService != null) {
            return IECCommonService.DefaultImpls.showSkuPanel$default(iECCommonService, fragmentManager, skuParams, null, btmModel, null, new ALambdaS944S0100000_7(skuParam, 15), null, new ALambdaS891S0100000_7(function1, (Function1<? super SkuCheckPayNotificationResponse, Unit>) 90), new ALambdaS891S0100000_7(function12, (Function1<? super SkuCheckPayNotificationResponse, Unit>) 91), new ALambdaS891S0100000_7(function13, (Function1<? super SkuCheckPayNotificationResponse, Unit>) 92), null, i, null, null, MessageConstant.CommandId.COMMAND_BASE, null);
        }
        return null;
    }

    public static ISkuPanelService LIZLLL(int i, PromotionProductStruct promotionProductStruct, Context context, SkuParams skuParams, SkuParam skuMobParam, Function1 function1, Function1 function12, Function1 function13, FragmentManager fragmentManager, BtmModel btmModel, boolean z, IChainMonitor iChainMonitor) throws JSONException {
        String strCreateJumpSourceBtmToken;
        String strOptString;
        ISkuPanelService iSkuPanelService;
        IECBuyNowService buyNowService;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        Intrinsics.checkNotNullParameter(skuMobParam, "skuMobParam");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        if (btmModel != null) {
            strCreateJumpSourceBtmToken = BtmSDK.INSTANCE.createJumpSourceBtmToken(btmModel);
        } else {
            strCreateJumpSourceBtmToken = null;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strLIZ = C0D9P.LIZ(promotionProductStruct, i, z);
        if (C339210DBk.LJI() && ((C339210DBk.LJII() || C339210DBk.LJIIIIZZ()) && !TextUtils.isEmpty(strLIZ))) {
            JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(skuParams.getEntranceInfo());
            if (jSONObjectOrNull != null) {
                strOptString = jSONObjectOrNull.optString("product_source_page", "");
            } else {
                strOptString = null;
            }
            if (TextUtils.equals(strOptString, "product_flow_page")) {
                if (i > 0 && skuParams.getActionType() == 1 && C339210DBk.LJII()) {
                    iSkuPanelService = null;
                    IOrderSchema iOrderSchemaLIZ = LIZ(i, btmModel, skuParams, strCreateJumpSourceBtmToken, string, strLIZ);
                    if (iOrderSchemaLIZ == null) {
                        ILogger.DefaultImpls.w$default(ECLogService.INSTANCE.tag("ECVideoPurchaseAdapter"), "build newClientOrderSchema is empty", null, 2, null);
                        return LIZJ(fragmentManager, skuParams, btmModel, skuMobParam, function1, function12, function13, i, iChainMonitor);
                    }
                    ALambdaS480S0200000_7 aLambdaS480S0200000_7 = new ALambdaS480S0200000_7(skuParams, skuMobParam, 27);
                    ALambdaS891S0100000_7 aLambdaS891S0100000_7 = new ALambdaS891S0100000_7(function1, (Function1<? super SkuCheckPayNotificationResponse, Unit>) 93);
                    new ALambdaS891S0100000_7(function12, (Function1<? super SkuCheckPayNotificationResponse, Unit>) 94);
                    ECVideoPurchaseCallback.LIZ.LIZ(string, aLambdaS480S0200000_7, aLambdaS891S0100000_7);
                    ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ECVideoPurchaseAbility");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("videoMultiSkuUltimateBuy, skuSessionId is: ");
                    sb.append(string);
                    eCLoggerTag.i(StringBuilderCache.release(sb));
                    if (iChainMonitor != null) {
                        IChainMonitor.DefaultImpls.addPoint$default(iChainMonitor, ChainPoint.CREATE_SCHEMA_END, null, 2, null);
                        iChainMonitor.checkSchema(iOrderSchemaLIZ);
                    }
                    IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
                    if (iEShoppingService != null && (buyNowService = iEShoppingService.getBuyNowService()) != null) {
                        buyNowService.openBuyNowPage(context, iOrderSchemaLIZ);
                    }
                } else {
                    iSkuPanelService = null;
                    if (C339210DBk.LJIIIIZZ()) {
                        String newClientOrderUrl = LIZIZ(i, skuParams, strCreateJumpSourceBtmToken, string, strLIZ);
                        if (newClientOrderUrl != null && newClientOrderUrl.length() != 0) {
                            ALambdaS480S0200000_7 aLambdaS480S0200000_72 = new ALambdaS480S0200000_7(skuParams, skuMobParam, 28);
                            ALambdaS891S0100000_7 aLambdaS891S0100000_72 = new ALambdaS891S0100000_7(function1, (Function1<? super SkuCheckPayNotificationResponse, Unit>) 95);
                            new ALambdaS891S0100000_7(function12, (Function1<? super SkuCheckPayNotificationResponse, Unit>) 96);
                            Intrinsics.checkNotNullParameter(newClientOrderUrl, "newClientOrderUrl");
                            ECVideoPurchaseCallback.LIZ.LIZ(string, aLambdaS480S0200000_72, aLambdaS891S0100000_72);
                            ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("ECVideoPurchaseAbility");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("videoMultiSkuUnUltimateBuy, skuSessionId is: ");
                            sb2.append(string);
                            eCLoggerTag2.i(StringBuilderCache.release(sb2));
                            ECRouterService.INSTANCE.openSchema(context, newClientOrderUrl);
                            return null;
                        }
                        ILogger.DefaultImpls.w$default(ECLogService.INSTANCE.tag("ECVideoPurchaseAdapter"), "build newClientOrderUrl is empty", null, 2, null);
                        return LIZJ(fragmentManager, skuParams, btmModel, skuMobParam, function1, function12, function13, i, iChainMonitor);
                    }
                }
                return iSkuPanelService;
            }
        }
        String strLIZ2 = C0D9P.LIZ(promotionProductStruct, i, z);
        if (!TextUtils.isEmpty(strLIZ2)) {
            if (i > 0 && skuParams.getActionType() == 1) {
                LIZ(i, btmModel, skuParams, strCreateJumpSourceBtmToken, string, strLIZ2);
            } else {
                LIZIZ(i, skuParams, strCreateJumpSourceBtmToken, string, strLIZ2);
            }
        } else {
            C339170DBg.LIZ(i);
        }
        return LIZJ(fragmentManager, skuParams, btmModel, skuMobParam, function1, function12, function13, i, iChainMonitor);
    }
}
