package com.ss.android.ugc.aweme.commerce.sdk.shopanchor.service;

import X.C015Q;
import X.C0YR2;
import X.C1027030ciw;
import X.C1027160cj9;
import X.C1027180cjB;
import X.C1027220cjF;
import X.C1027270cjK;
import X.C1027320cjP;
import X.C1027390cjW;
import X.C1027780ck9;
import X.C1027860ckH;
import X.C1028830clq;
import X.C1028900clx;
import X.C16EO;
import X.C1994307ko;
import X.C562730LvQ;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.bst.api.BstBindBuilder;
import com.bytedance.android.bst.api.BstBindItem;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.models.ShoppingMediaModel;
import com.bytedance.commerce.base.json.JsonUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.commerce.anchor.IShopAnchorService;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.commerce.service.models.ShopAnchorInfoExtra;
import com.ss.android.ugc.aweme.downgradeimpl.GrowthShoppingDowngradeImpl;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.ChildViewInfo;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService;
import com.ss.android.ugc.aweme.legou.biz.api.ILegouBizService;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommerceLabelStruct;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class FeedsAnchorAbilityImpl implements IShopFeedsAnchorAbilityService {
    public static volatile FeedsAnchorAbilityImpl LIZ;

    public static FeedsAnchorAbilityImpl LJIIIZ() {
        if (LIZ == null) {
            synchronized (FeedsAnchorAbilityImpl.class) {
                if (LIZ == null) {
                    LIZ = new FeedsAnchorAbilityImpl();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03b4 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0587  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x05bb  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x05e0 A[LOOP:3: B:265:0x05da->B:267:0x05e0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:268:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x05f7  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x05fe  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x06b9  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x06e7 A[LOOP:5: B:314:0x06e1->B:316:0x06e7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:319:0x06fd  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0706  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0715  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0731  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x073a  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0791  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x079e  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x07a7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0802  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0824  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0826  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0828  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0830  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0837  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0869  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0882  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x088e  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x08a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:408:0x08b9  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x02b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:451:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x025e  */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14, types: [android.app.Activity] */
    /* JADX WARN: Type inference failed for: r1v307 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [android.app.Activity] */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.shopanchor.service.IShopFeedsAnchorAbilityService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.android.ugc.aweme.base.ui.anchor.IAnchorsService r49, com.ss.android.ugc.aweme.feed.model.VideoItemParams r50, android.view.View r51, com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r52, com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene r53) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.shopanchor.service.FeedsAnchorAbilityImpl.LIZIZ(com.ss.android.ugc.aweme.base.ui.anchor.IAnchorsService, com.ss.android.ugc.aweme.feed.model.VideoItemParams, android.view.View, com.ss.ugc.aweme.CommonAnchorBasicInfoStruct, com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene):void");
    }

    public static String LJIIL(View view) {
        int id = view.getId();
        if (id == ChildViewInfo.ICON.getId()) {
            return "icon";
        }
        if (id == ChildViewInfo.TITLE.getId()) {
            return MiPushMessage.KEY_TITLE;
        }
        if (id == ChildViewInfo.DESC.getId()) {
            return "desc";
        }
        if (id == ChildViewInfo.SUBDESC.getId()) {
            return "second_text";
        }
        if (id == ChildViewInfo.SUFFIX.getId()) {
            return "suffix";
        }
        if (id == ChildViewInfo.FUNCDESC.getId()) {
            return "func_button";
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LJIILJJIL(com.ss.android.ugc.aweme.feed.model.Aweme r9) {
        /*
            java.lang.String r8 = "1"
            java.lang.String r7 = "com/google/gson/JsonSyntaxException"
            java.lang.String r6 = "gsho1anciandcon2"
            java.lang.String r5 = "c.s.a.u.aw.com2.sd.sho6.se.fee11"
            r1 = 0
            if (r9 == 0) goto L55
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r9.getAnchorInfo()
            if (r0 == 0) goto L55
            java.lang.String r3 = r0.getExtra()
            if (r3 == 0) goto L55
            com.google.gson.Gson r2 = new com.google.gson.Gson     // Catch: com.google.gson.JsonSyntaxException -> L4e
            r2.<init>()     // Catch: com.google.gson.JsonSyntaxException -> L4e
            X.0cit r0 = new X.0cit     // Catch: com.google.gson.JsonSyntaxException -> L4e
            r0.<init>()     // Catch: com.google.gson.JsonSyntaxException -> L4e
            java.lang.reflect.Type r0 = r0.getType()     // Catch: com.google.gson.JsonSyntaxException -> L4e
            java.lang.Object r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r2, r3, r0)     // Catch: com.google.gson.JsonSyntaxException -> L4e
            java.util.List r0 = (java.util.List) r0     // Catch: com.google.gson.JsonSyntaxException -> L4e
            if (r0 == 0) goto L55
            java.lang.Object r4 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.commerce.service.models.ShopAnchorInfoExtra r4 = (com.ss.android.ugc.aweme.commerce.service.models.ShopAnchorInfoExtra) r4
            if (r4 == 0) goto L5e
            java.lang.String r3 = r4.LIZ()
            if (r3 == 0) goto L5e
            com.google.gson.Gson r2 = new com.google.gson.Gson     // Catch: com.google.gson.JsonSyntaxException -> L57
            r2.<init>()     // Catch: com.google.gson.JsonSyntaxException -> L57
            X.0cjY r0 = new X.0cjY     // Catch: com.google.gson.JsonSyntaxException -> L57
            r0.<init>()     // Catch: com.google.gson.JsonSyntaxException -> L57
            java.lang.reflect.Type r0 = r0.getType()     // Catch: com.google.gson.JsonSyntaxException -> L57
            java.lang.Object r1 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r2, r3, r0)     // Catch: com.google.gson.JsonSyntaxException -> L57
            goto L5e
        L4e:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r8)
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)
        L55:
            r4 = r1
            goto L5e
        L57:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r8)
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)
        L5e:
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r4, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.shopanchor.service.FeedsAnchorAbilityImpl.LJIILJJIL(com.ss.android.ugc.aweme.feed.model.Aweme):kotlin.Pair");
    }

    public static FeedParam LJIILIIL(View view, VideoItemParams videoItemParams) {
        FeedParam feedParamLJJ = videoItemParams.LJJ();
        if (feedParamLJJ == null) {
            Context context = view.getContext();
            if (context != null) {
                C1994307ko.b.getClass();
                return C562730LvQ.LIZ(context);
            }
            return null;
        }
        return feedParamLJJ;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.shopanchor.service.IShopFeedsAnchorAbilityService
    public final boolean LJI(Aweme aweme, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        if (ABManager.getInstance().getIntValue(true, "ec_shop_anchor_new_ui_enable", 31744, 0) != 0) {
            return true;
        }
        videoItemParams.getClass();
        C1028900clx.LIZ.getClass();
        if (C1028900clx.LIZ(aweme)) {
            LJIILL(videoItemParams, "shop_feeds_anchor_gone", "HasProductShowInVideo");
            return true;
        }
        ILegouBizService iLegouBizServiceLJJIJLIJ = LegouBizServiceDefault.LJJIJLIJ();
        if (iLegouBizServiceLJJIJLIJ != null) {
            iLegouBizServiceLJJIJLIJ.LJII();
        }
        FeedParam feedParamLJJ = videoItemParams.LJJ();
        if (feedParamLJJ != null && feedParamLJJ.isCommerceMallVideoStyle()) {
            LJIILL(videoItemParams, "shop_feeds_anchor_gone", "isCommerceMallVideoStyle");
            return true;
        }
        FeedParam feedParamLJJ2 = videoItemParams.LJJ();
        if (feedParamLJJ2 != null && feedParamLJJ2.isCommerceNewProductCardStyle()) {
            LJIILL(videoItemParams, "shop_feeds_anchor_gone", "isCommerceNewProductCardStyle");
            return true;
        }
        IGrowthShoppingService iGrowthShoppingServiceLJIL = GrowthShoppingDowngradeImpl.LJIL();
        if (iGrowthShoppingServiceLJIL != null) {
            iGrowthShoppingServiceLJIL.LIZ();
        }
        IGrowthShoppingService iGrowthShoppingServiceLJIL2 = GrowthShoppingDowngradeImpl.LJIL();
        if (iGrowthShoppingServiceLJIL2 != null) {
            iGrowthShoppingServiceLJIL2.LJFF();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJIIJJI(android.view.View r4, com.ss.android.ugc.aweme.feed.model.Aweme r5, boolean r6) {
        /*
            if (r5 == 0) goto L33
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r5.getAnchorInfo()
            if (r0 == 0) goto L33
            java.lang.Integer r2 = r0.getType()
            com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType r0 = com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType.ORDER_SHOW_ANCHOR
            int r1 = r0.getTYPE()
            if (r2 == 0) goto L33
            int r0 = r2.intValue()
            if (r0 != r1) goto L33
            java.lang.String r3 = "c70244.d224027"
        L1c:
            com.bytedance.android.btm.api.BtmSDK r2 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            com.bytedance.android.btm.api.model.BtmItemBuilder r1 = new com.bytedance.android.btm.api.model.BtmItemBuilder
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            r1.<init>(r3, r0)
            r1.withView(r4)
            com.bytedance.android.btm.api.model.BtmItem r0 = r1.build()
            java.lang.String r0 = r2.createBtmId(r0)
            return r0
        L33:
            java.lang.String r3 = "c70244.d19180"
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.shopanchor.service.FeedsAnchorAbilityImpl.LJIIJJI(android.view.View, com.ss.android.ugc.aweme.feed.model.Aweme, boolean):java.lang.String");
    }

    public static void LJIILL(VideoItemParams videoItemParams, String str, String str2) {
        String strLJIILLIIL;
        if (!C015Q.LIZ()) {
            return;
        }
        Pair pairLJIILJJIL = LJIILJJIL(videoItemParams.getAweme());
        pairLJIILJJIL.getFirst();
        C1027160cj9 c1027160cj9 = (C1027160cj9) pairLJIILJJIL.getSecond();
        Aweme aweme = videoItemParams.getAweme();
        String eventType = videoItemParams.getEventType();
        JSONObject jSONObjectLJJIJIIJIL = videoItemParams.LJJIJIIJIL();
        if (c1027160cj9 == null || (strLJIILLIIL = c1027160cj9.LJIILLIIL()) == null) {
            strLJIILLIIL = "";
        }
        C1027780ck9.LIZ(str, aweme, eventType, jSONObjectLJJIJIIJIL, strLJIILLIIL, "2", str2);
    }

    public static JSONObject LJIIIIZZ(View view, FeedParam feedParam, Aweme aweme) throws JSONException {
        Context context;
        boolean z;
        Activity activity = null;
        if (aweme == null || feedParam == null) {
            return null;
        }
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        if (context instanceof Activity) {
            activity = (Activity) context;
        }
        JSONObject searchParamsFromPipeline = EventTrackingUtils.getSearchParamsFromPipeline(aweme, activity);
        Map<String, String> mapLIZLLL = C0YR2.LIZLLL(aweme, "product_entrance_click", feedParam.getEventType());
        if (searchParamsFromPipeline != null && !TextUtils.isEmpty(searchParamsFromPipeline.optString("search_id"))) {
            searchParamsFromPipeline = EventTrackingUtils.LIZJ(activity, aweme, "product_entrance_click");
            try {
                HashMap map = (HashMap) mapLIZLLL;
                CharSequence charSequence = (CharSequence) map.get("search_id");
                boolean z2 = false;
                if (charSequence != null && charSequence.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    searchParamsFromPipeline.put("search_id", map.get("search_id"));
                }
                if (TextUtils.isEmpty(searchParamsFromPipeline.optString("search_result_id"))) {
                    CharSequence charSequence2 = (CharSequence) map.get("search_result_id");
                    if (charSequence2 == null || charSequence2.length() == 0) {
                        z2 = true;
                    }
                    if (!z2) {
                        searchParamsFromPipeline.put("search_result_id", map.get("search_result_id"));
                    }
                }
                searchParamsFromPipeline.put("search_method", "video_anchor");
                return searchParamsFromPipeline;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sho6.se.fee11", "con6seapar", "org/json/JSONException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
        return searchParamsFromPipeline;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIILLIIL(com.ss.android.ugc.aweme.feed.model.Aweme r7, java.lang.String r8, java.lang.String r9) {
        /*
            if (r7 == 0) goto Lc2
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r7)
            if (r0 == 0) goto Lc2
            java.lang.Long r0 = r0.getCreativeId()
            if (r0 == 0) goto Lc2
            r0.longValue()
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r7.getAnchorInfo()
            java.lang.String r6 = "anchor_type"
            java.lang.String r5 = ""
            if (r0 == 0) goto Lc7
            java.lang.String r1 = r0.getLogExtra()
            if (r1 == 0) goto Lc7
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L2e
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r4 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r0, r6)     // Catch: java.lang.Throwable -> L2e
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L2e
            goto L41
        L2e:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.com2.sd.sho6.se.fee11"
            java.lang.String r2 = "senadm"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r4)
        L41:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r4)
            if (r0 == 0) goto Lc5
            r4 = r5
        L48:
            com.ss.android.ugc.aweme.commercialize.log.IAdLogService r2 = com.ss.android.ugc.aweme.commercialize.log.AdLogService.LJI()
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r1 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r7)
            java.lang.String r0 = "anchor"
            r3 = 0
            X.12Zc r2 = r2.LJ(r0, r1, r9, r3)
            java.lang.String r1 = "enter_method"
            java.lang.String r0 = "click_label"
            r2.LIZLLL(r0, r1)
            java.lang.String r0 = "enter_from"
            r2.LIZJ(r8, r0)
            java.lang.String r1 = r7.getAuthorUid()
            if (r1 != 0) goto L6a
            r1 = r5
        L6a:
            java.lang.String r0 = "author_id"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r7.getAnchorInfo()
            if (r0 == 0) goto L7b
            java.lang.String r1 = r0.getId()
            if (r1 != 0) goto L7c
        L7b:
            r1 = r5
        L7c:
            java.lang.String r0 = "anchor_id"
            r2.LIZJ(r1, r0)
            java.lang.String r0 = r7.getGroupId()
            if (r0 == 0) goto L88
            r5 = r0
        L88:
            java.lang.String r0 = "group_id"
            r2.LIZJ(r5, r0)
            r2.LIZJ(r4, r6)
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r7)
            if (r0 == 0) goto Lc3
            int r0 = r0.getStock_type()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L9e:
            java.lang.String r0 = "stock_type"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r7)
            if (r0 == 0) goto Lb3
            com.ss.android.ugc.aweme.commercialize.model.AdEventData r0 = r0.getAdEventData()
            if (r0 == 0) goto Lb3
            java.lang.String r3 = r0.getHardtosoft()
        Lb3:
            java.lang.String r0 = "hardtosoft"
            r2.LIZJ(r3, r0)
            java.lang.String r1 = "refer"
            java.lang.String r0 = "feed_anchor_ad"
            r2.LIZLLL(r0, r1)
            r2.LJIIIZ()
        Lc2:
            return
        Lc3:
            r1 = r3
            goto L9e
        Lc5:
            if (r4 != 0) goto L48
        Lc7:
            r4 = r5
            goto L48
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.shopanchor.service.FeedsAnchorAbilityImpl.LJIILLIIL(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.shopanchor.service.IShopFeedsAnchorAbilityService
    public final void LJFF(View anchorView, VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorInfo) {
        SimplePromotion promotion;
        String str;
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(commonAnchorInfo, "commonAnchorInfo");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Aweme aweme = videoItemParams.getAweme();
        JSONObject jSONObjectLJJIJIIJIL = videoItemParams.LJJIJIIJIL();
        Pair pairLJIILJJIL = LJIILJJIL(videoItemParams.getAweme());
        ShopAnchorInfoExtra shopAnchorInfoExtra = (ShopAnchorInfoExtra) pairLJIILJJIL.getFirst();
        C1027160cj9 c1027160cj9 = (C1027160cj9) pairLJIILJJIL.getSecond();
        if ((shopAnchorInfoExtra != null && shopAnchorInfoExtra.LJIIIIZZ() == 1) || aweme == null || (promotion = aweme.getPromotion()) == null || !BstSDK.getABPageControl().isBstBindEnable("feed")) {
            return;
        }
        Pair[] pairArr = new Pair[9];
        pairArr[0] = TuplesKt.to("author_id", aweme.getAuthorUid());
        pairArr[1] = TuplesKt.to("commodity_id", promotion.getPromotionId());
        pairArr[2] = TuplesKt.to("enter_from", videoItemParams.getEventType());
        pairArr[3] = TuplesKt.to("group_id", aweme.getAid());
        if (C1028830clq.LJ(jSONObjectLJJIJIIJIL)) {
            str = "comment_cart_tag";
        } else {
            str = "video_cart_tag";
        }
        pairArr[4] = TuplesKt.to("ecom_entrance_form", str);
        AnchorTextInfo anchorTextInfo = commonAnchorInfo.subDesc;
        if (anchorTextInfo != null) {
            str2 = anchorTextInfo.content;
        } else {
            str2 = null;
        }
        pairArr[5] = TuplesKt.to("product_detail", String.valueOf(str2));
        if (c1027160cj9 != null && Intrinsics.areEqual(c1027160cj9.LJIJ(), Boolean.TRUE)) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        pairArr[6] = TuplesKt.to("is_picture_show", str3);
        pairArr[7] = TuplesKt.to("request_id", aweme.getRequestId());
        if (aweme.getAwemeType() == 68) {
            str4 = "pic_word";
        } else {
            str4 = UGCMonitor.TYPE_VIDEO;
        }
        pairArr[8] = TuplesKt.to("content_type", str4);
        Map<? extends String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        String productId = promotion.getProductId();
        if (productId == null) {
            productId = "";
        }
        ShoppingMediaModel shoppingMediaModel = new ShoppingMediaModel(productId, 0, UGCMonitor.TYPE_VIDEO, 0);
        shoppingMediaModel.getExtraInfo().putAll(mapMapOf);
        BstBindBuilder bstBindBuilder = new BstBindBuilder();
        bstBindBuilder.setView(anchorView);
        bstBindBuilder.setBtm("c70244.d19180");
        bstBindBuilder.setModel(shoppingMediaModel);
        BstBindItem bstBindItemBuild = bstBindBuilder.build();
        if (bstBindItemBuild == null) {
            return;
        }
        BstSDK.bindView(bstBindItemBuild);
    }

    public static String LJIIJ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) throws JSONException {
        String str;
        String str2;
        String str3;
        JSONObject jSONObject = new JSONObject();
        StringBuilder sb = StringBuilderCache.get();
        AnchorTextInfo anchorTextInfo = commonAnchorBasicInfoStruct.title;
        String str4 = null;
        if (anchorTextInfo != null) {
            str = anchorTextInfo.content;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append('|');
        AnchorTextInfo anchorTextInfo2 = commonAnchorBasicInfoStruct.desc;
        if (anchorTextInfo2 != null) {
            str4 = anchorTextInfo2.content;
        }
        sb.append(str4);
        String strRelease = StringBuilderCache.release(sb);
        AnchorTextInfo anchorTextInfo3 = commonAnchorBasicInfoStruct.subDesc;
        String str5 = "";
        if (anchorTextInfo3 == null || (str2 = anchorTextInfo3.content) == null) {
            str2 = "";
        }
        AnchorTextInfo anchorTextInfo4 = commonAnchorBasicInfoStruct.funcDesc;
        if (anchorTextInfo4 != null && (str3 = anchorTextInfo4.content) != null) {
            str5 = str3;
        }
        jSONObject.put("title_info", strRelease);
        jSONObject.put("suffix_info", str2);
        jSONObject.put("func_text", str5);
        jSONObject.put("click_area", LJIIL(view));
        jSONObject.put("btm_id", LJIIJJI(view, videoItemParams.getAweme(), false));
        try {
            jSONObject.put("opt_code", String.valueOf(ABManager.getInstance().getIntValue(true, "ec_inflow_code_opt", 31744, 0)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sho6.se.fee11", "gancext6i", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
        if (qUIModuleBusinessScene == QUIModuleBusinessScene.COMMENT) {
            jSONObject.put("show_from", "comment_panel");
        }
        if (qUIModuleBusinessScene == QUIModuleBusinessScene.FEED_LAYER_MASK) {
            jSONObject.put("show_from", "title_toast");
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.shopanchor.service.IShopFeedsAnchorAbilityService
    public final void LIZJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorInfo) {
        String str;
        SimplePromotion promotion;
        String str2;
        String str3;
        String anchorContent;
        String anchorContent2;
        String strOptString;
        Map mapLIZ;
        String anchorContent3;
        String strOptString2;
        String str4;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(commonAnchorInfo, "commonAnchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        Pair pairLJIILJJIL = LJIILJJIL(videoItemParams.getAweme());
        ShopAnchorInfoExtra shopAnchorInfoExtra = (ShopAnchorInfoExtra) pairLJIILJJIL.getFirst();
        C1027160cj9 c1027160cj9 = (C1027160cj9) pairLJIILJJIL.getSecond();
        JSONObject jSONObjectLJJIJIIJIL = videoItemParams.LJJIJIIJIL();
        Aweme aweme = videoItemParams.getAweme();
        if (C1028830clq.LJ(jSONObjectLJJIJIIJIL)) {
            str = "comment_cart_tag";
        } else {
            str = "video_cart_tag";
        }
        if (aweme == null || (promotion = aweme.getPromotion()) == null) {
            return;
        }
        ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
        C1027860ckH c1027860ckH = new C1027860ckH();
        c1027860ckH.LJI = aweme.getAuthorUid();
        c1027860ckH.LJIIJJI = promotion.getPromotionId();
        c1027860ckH.LJ = videoItemParams.getEventType();
        c1027860ckH.LJFF = aweme.getAid();
        c1027860ckH.LJJII = promotion.getProductId();
        c1027860ckH.LJJIIJ = str;
        AnchorTextInfo anchorTextInfo = commonAnchorInfo.subDesc;
        String str5 = "";
        if (anchorTextInfo == null || (str2 = anchorTextInfo.content) == null) {
            str2 = "";
        }
        c1027860ckH.LJJIJIIJIL = str2;
        AnchorTextInfo anchorTextInfo2 = commonAnchorInfo.funcDesc;
        if (anchorTextInfo2 != null && (str4 = anchorTextInfo2.content) != null) {
            str5 = str4;
        }
        c1027860ckH.LJLJLLL = str5;
        if (c1027160cj9 != null && Intrinsics.areEqual(c1027160cj9.LJIJ(), Boolean.TRUE)) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        c1027860ckH.LJJLIIJ = str3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        SimplePromotion promotion2 = aweme.getPromotion();
        String strOptString3 = null;
        if (promotion2 != null) {
            anchorContent = promotion2.getAnchorContent();
        } else {
            anchorContent = null;
        }
        JSONObject jSONObjectLJ = C1027390cjW.LJ(anchorContent);
        if (jSONObjectLJ != null && (strOptString2 = jSONObjectLJ.optString("product_promise_info")) != null) {
            linkedHashMap.put("product_promise_info", strOptString2);
        }
        if (C1027030ciw.LIZ()) {
            C1027320cjP.LIZ.getClass();
            mapLIZ = C1027270cjK.LIZ(C1027180cjB.LIZ(C1027320cjP.LIZIZ(shopAnchorInfoExtra, c1027160cj9)));
        } else {
            SimplePromotion promotion3 = aweme.getPromotion();
            if (promotion3 != null) {
                anchorContent2 = promotion3.getAnchorContent();
            } else {
                anchorContent2 = null;
            }
            JSONObject jSONObjectLJ2 = C1027390cjW.LJ(anchorContent2);
            if (jSONObjectLJ2 != null) {
                strOptString = jSONObjectLJ2.optString("tag_extra_list");
            } else {
                strOptString = null;
            }
            mapLIZ = C1027270cjK.LIZ(C1027180cjB.LIZIZ(strOptString));
        }
        linkedHashMap.putAll(mapLIZ);
        c1027860ckH.LIZIZ = linkedHashMap;
        iCommerceServiceLIZIZ.logCommerceEvents("product_entrance_show_withdetail", c1027860ckH);
        SimplePromotion promotion4 = aweme.getPromotion();
        if (promotion4 != null) {
            anchorContent3 = promotion4.getAnchorContent();
        } else {
            anchorContent3 = null;
        }
        JSONObject jSONObjectLJ3 = C1027390cjW.LJ(anchorContent3);
        if (jSONObjectLJ3 != null) {
            strOptString3 = jSONObjectLJ3.optString("tag_extra_list");
        }
        List<String> list = C1027180cjB.LIZIZ(strOptString3).LIZJ;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C1027220cjF.LIZ().LIZ(aweme, promotion, (String) it.next(), str, UGCMonitor.TYPE_VIDEO, videoItemParams.getEventType(), LJIIJJI(anchorView, aweme, false), null);
            }
        }
        IShopAnchorService iShopAnchorServiceLIZ = C1027220cjF.LIZ();
        String eventType = videoItemParams.getEventType();
        LJIIJJI(anchorView, aweme, false);
        iShopAnchorServiceLIZ.LIZIZ(aweme, promotion, str, eventType);
    }

    public static String LJII(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorInfo) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObjectLJ;
        String strOptString;
        String strOptString2;
        String ecParams;
        String entranceInfo;
        String strOptString3;
        JSONObject jSONObject2;
        String requestId;
        Integer numValueOf;
        String enterMethodValue;
        Object type;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        JSONObject jSONObjectLJ2;
        Iterator<String> itKeys;
        boolean z6;
        boolean z7;
        boolean z8;
        int iOptInt;
        String groupId;
        String promotionId;
        String uid;
        String extra;
        JSONObject jSONObject3;
        Integer numValueOf2;
        String str;
        String str2;
        boolean z9;
        CommerceLabelStruct ecomFriendBoughtLabel;
        CommerceLabelStruct ecomFriendBoughtLabel2;
        AnchorInfo anchorInfo;
        User author;
        SimplePromotion promotion;
        AnchorInfo anchorInfo2;
        String logExtra;
        JSONObject jSONObjectLJ3;
        String commerceTracker;
        SimplePromotion promotion2;
        String sellingPtInfoStr;
        int adType;
        SimplePromotion promotion3;
        String sellingPtInfoStr2;
        AnchorInfo anchorInfo3;
        int adType2;
        String str3;
        String str4;
        Iterator<String> itKeys2;
        String str5;
        String str6;
        String str7;
        String str8;
        String commerceTracker2;
        String tracker;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(commonAnchorInfo, "commonAnchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        FeedParam feedParamLJIILIIL = LJIILIIL(anchorView, videoItemParams);
        Aweme aweme = videoItemParams.getAweme();
        if (feedParamLJIILIIL != null && (tracker = feedParamLJIILIIL.getTracker()) != null) {
            jSONObject = C1027390cjW.LJ(tracker);
        } else {
            jSONObject = null;
        }
        if (aweme != null && (commerceTracker2 = aweme.getCommerceTracker()) != null) {
            jSONObjectLJ = C1027390cjW.LJ(commerceTracker2);
        } else {
            jSONObjectLJ = null;
        }
        if (jSONObject == null || (strOptString = jSONObject.optString("ecom_entrance_form", "")) == null) {
            strOptString = "";
        }
        if (jSONObject == null || (strOptString2 = jSONObject.optString("ecom_scene_id", "")) == null) {
            strOptString2 = "";
        }
        String str9 = null;
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strOptString2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (!Intrinsics.areEqual(obj, "1002")) {
                arrayList.add(obj);
            }
        }
        arrayList.add("1002");
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        jSONObject.put("ecom_scene_id", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        if (feedParamLJIILIIL != null) {
            ecParams = feedParamLJIILIIL.getEcParams();
        } else {
            ecParams = null;
        }
        JSONObject jSONObjectLJ4 = C1027390cjW.LJ(ecParams);
        if (feedParamLJIILIIL != null) {
            entranceInfo = feedParamLJIILIIL.getEntranceInfo();
        } else {
            entranceInfo = null;
        }
        if (C1027390cjW.LIZ(entranceInfo)) {
            if (feedParamLJIILIIL != null) {
                strOptString3 = feedParamLJIILIIL.getEntranceInfo();
            } else {
                strOptString3 = null;
            }
        } else {
            strOptString3 = jSONObject.optString("entrance_info", "");
        }
        if (strOptString3 == null || (jSONObject2 = JsonUtilKt.toJsonObject(strOptString3)) == null) {
            jSONObject2 = new JSONObject();
        }
        jSONObject2.put("previous_page", videoItemParams.getEventType());
        if (C1027390cjW.LIZ(jSONObject2.optString("source_method"))) {
            jSONObject2.put("source_method", strOptString);
        }
        String strLJIIJ = LJIIJ(anchorView, videoItemParams, mUiModuleBusinessScene, commonAnchorInfo);
        if (strLJIIJ != null) {
            JSONObject jSONObject4 = new JSONObject(strLJIIJ);
            jSONObject2.put("anchor_extras_info", strLJIIJ);
            Object objOpt = jSONObject4.opt("ecom_entrance_form");
            if (objOpt instanceof String) {
                str5 = (String) objOpt;
            } else {
                str5 = null;
            }
            if (C1027390cjW.LIZ(str5)) {
                Intrinsics.checkNotNull(str5);
            }
            Object objOpt2 = jSONObject4.opt("user_type");
            if (objOpt2 instanceof String) {
                str6 = (String) objOpt2;
            } else {
                str6 = null;
            }
            Object objOpt3 = jSONObject4.opt("button_name");
            if (objOpt3 instanceof String) {
                str7 = (String) objOpt3;
            } else {
                str7 = null;
            }
            Object objOpt4 = jSONObject4.opt("coupon_name");
            if (objOpt4 instanceof String) {
                str8 = (String) objOpt4;
            } else {
                str8 = null;
            }
            if (C1027390cjW.LIZ(str6)) {
                jSONObject2.put("user_type", str6);
            }
            if (C1027390cjW.LIZ(str7)) {
                jSONObject2.put("button_name", str7);
            }
            if (C1027390cjW.LIZ(str8)) {
                jSONObject2.put("coupon_name", str8);
            }
        }
        if (jSONObjectLJ != null && (itKeys2 = jSONObjectLJ.keys()) != null) {
            while (itKeys2.hasNext()) {
                String next = itKeys2.next();
                jSONObject2.put(next, jSONObjectLJ.optString(next));
            }
        }
        Iterator<String> itKeys3 = jSONObject.keys();
        if (itKeys3 != null) {
            while (itKeys3.hasNext()) {
                String next2 = itKeys3.next();
                if (!Intrinsics.areEqual(next2, "entrance_info")) {
                    jSONObject2.put(next2, jSONObject.optString(next2));
                }
                if (TextUtils.equals(next2, "recommend_info")) {
                    if (aweme != null) {
                        str3 = aweme.recommendInfo;
                    } else {
                        str3 = null;
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        if (aweme != null) {
                            str4 = aweme.recommendInfo;
                        } else {
                            str4 = null;
                        }
                        jSONObject2.put(next2, str4);
                    }
                }
                String strOptString4 = jSONObject.optString("enter_from", "");
                if (strOptString4 == null) {
                    strOptString4 = "";
                }
                if (StringsKt__StringsJVMKt.startsWith$default(strOptString4, "order_center", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(strOptString4, "xtab_homepage", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(strOptString4, "guessyoulike_", false, 2, null)) {
                    if (TextUtils.equals(next2, "ecom_entrance_form")) {
                        jSONObject2.remove(next2);
                    }
                }
            }
        }
        if (!jSONObject2.has("ad_type")) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                adType2 = awemeRawAdLIZIZ.getAdType();
            } else {
                adType2 = 0;
            }
            jSONObject2.put("ad_type", adType2);
        }
        if (!jSONObject2.has("draw_order")) {
            jSONObject2.put("draw_order", "" + videoItemParams.LJIJ());
        }
        if (jSONObject2.has("outflow_order") && !jSONObject2.has("click_order")) {
            jSONObject2.put("click_order", jSONObject.optString("outflow_order", ""));
        }
        if (jSONObjectLJ4 != null && jSONObjectLJ4.optString("is_ec_shopping", "").equals(ProfileManager.VERSION)) {
            Iterator<String> itKeys4 = jSONObjectLJ4.keys();
            while (itKeys4.hasNext()) {
                String next3 = itKeys4.next();
                jSONObject2.put(next3, jSONObjectLJ4.optString(next3));
            }
        }
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        jSONObject2.put("request_id", requestId);
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf = null;
        }
        jSONObject2.put("aweme_type", numValueOf);
        jSONObject2.put("fast_type", C16EO.LJIILIIL(aweme));
        if (feedParamLJIILIIL != null) {
            enterMethodValue = feedParamLJIILIIL.getEnterMethodValue();
        } else {
            enterMethodValue = null;
        }
        jSONObject2.put("video_action_type", enterMethodValue);
        if (aweme == null || (anchorInfo3 = aweme.getAnchorInfo()) == null || (type = anchorInfo3.getType()) == null) {
            type = "";
        }
        jSONObject2.put("anchor_type", type);
        JSONObject jSONObjectLJIIIIZZ = LJIIIIZZ(anchorView, feedParamLJIILIIL, aweme);
        if (jSONObjectLJIIIIZZ != null) {
            jSONObject2.put("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIIIIZZ));
        }
        String strOptString5 = jSONObject.optString("enter_from", "");
        if (strOptString5 == null) {
            strOptString5 = "";
        }
        if (StringsKt__StringsJVMKt.startsWith$default(strOptString5, "order_center", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(strOptString5, "xtab_homepage", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(strOptString5, "guessyoulike_", false, 2, null)) {
            jSONObject2.put("source_method", "video_cart_tag");
        }
        String strOptString6 = jSONObject2.optString("ecom_group_type");
        if (strOptString6 != null && strOptString6.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            jSONObject2.put("ecom_group_type", UGCMonitor.TYPE_VIDEO);
        }
        if (aweme != null && (promotion3 = aweme.getPromotion()) != null && (sellingPtInfoStr2 = promotion3.getSellingPtInfoStr()) != null) {
            jSONObject2.put("selling_pt_info", sellingPtInfoStr2);
        }
        String strOptString7 = jSONObject2.optString("page_name");
        if (strOptString7 != null && strOptString7.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            jSONObject2.remove("page_name");
        }
        String strOptString8 = jSONObject2.optString("ad_type");
        if (strOptString8 != null && strOptString8.length() != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3) {
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null) {
                adType = awemeRawAdLIZIZ2.getAdType();
            } else {
                adType = 0;
            }
            jSONObject2.put("ad_type", adType);
        }
        if (StringsKt__StringsJVMKt.startsWith$default(strOptString5, "order_center", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(strOptString5, "xtab_homepage", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(strOptString5, "guessyoulike_", false, 2, null)) {
            String strOptString9 = jSONObject2.optString("draw_order");
            if (strOptString9 != null && strOptString9.length() != 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (!z4 && !Intrinsics.areEqual(strOptString9, "0")) {
                jSONObject2.put("action_type", "slide");
            } else {
                jSONObject2.put("action_type", "click");
                jSONObject2.put("draw_order", "0");
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        }
        JSONObject jSONObject5 = new JSONObject();
        if (jSONObjectLJIIIIZZ != null) {
            jSONObject5.put("search_params", jSONObjectLJIIIIZZ);
        }
        if (aweme != null && (promotion2 = aweme.getPromotion()) != null && (sellingPtInfoStr = promotion2.getSellingPtInfoStr()) != null) {
            jSONObject5.put("selling_pt_info", sellingPtInfoStr);
        }
        Iterator<String> itKeys5 = jSONObject.keys();
        while (true) {
            if (itKeys5 != null && itKeys5.hasNext()) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (!z5) {
                break;
            }
            String next4 = itKeys5.next();
            Intrinsics.checkNotNull(next4, "null cannot be cast to non-null type kotlin.String");
            String str10 = next4;
            String strOptString10 = jSONObject.optString(str10);
            if (strOptString10 == null) {
                strOptString10 = "";
            }
            if (!TextUtils.equals(str10, "entrance_info")) {
                jSONObject5.put(str10, strOptString10);
            }
        }
        if (aweme != null && (commerceTracker = aweme.getCommerceTracker()) != null) {
            jSONObjectLJ2 = C1027390cjW.LJ(commerceTracker);
        } else {
            jSONObjectLJ2 = null;
        }
        if (jSONObjectLJ2 != null) {
            itKeys = jSONObjectLJ2.keys();
        } else {
            itKeys = null;
        }
        while (true) {
            if (itKeys != null && itKeys.hasNext()) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z6) {
                String next5 = itKeys.next();
                Intrinsics.checkNotNull(next5, "null cannot be cast to non-null type kotlin.String");
                String str11 = next5;
                String strOptString11 = jSONObjectLJ2.optString(str11);
                if (strOptString11 == null) {
                    strOptString11 = "";
                }
                jSONObject5.put(str11, strOptString11);
            } else {
                try {
                    break;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sho6.se.fee11", "buenti", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        jSONObject2.put("carrier_source", videoItemParams.getEventType());
        String strOptString12 = jSONObject2.optString("ecom_group_type");
        if (strOptString12 != null && strOptString12.length() != 0) {
            z7 = false;
        } else {
            z7 = true;
        }
        if (z7) {
            jSONObject2.put("ecom_group_type", "");
        }
        String strOptString13 = jSONObject2.optString("search_params");
        if (strOptString13 != null && strOptString13.length() != 0) {
            z8 = false;
        } else {
            z8 = true;
        }
        if (z8) {
            jSONObject2.put("search_params", jSONObject5.optString("search_params"));
        }
        String strOptString14 = jSONObject5.optString("card_status");
        if (strOptString14 != null) {
            jSONObject2.put("card_status", strOptString14);
        }
        if (aweme == null || (anchorInfo2 = aweme.getAnchorInfo()) == null || (logExtra = anchorInfo2.getLogExtra()) == null || (jSONObjectLJ3 = C1027390cjW.LJ(logExtra)) == null) {
            iOptInt = 0;
        } else {
            iOptInt = jSONObjectLJ3.optInt("evaluation_icon", 0);
        }
        int iMin = Math.min(iOptInt, 3);
        if (aweme != null) {
            groupId = aweme.getGroupId();
        } else {
            groupId = null;
        }
        jSONObject2.put("group_id", groupId);
        if (aweme != null && (promotion = aweme.getPromotion()) != null) {
            promotionId = promotion.getPromotionId();
        } else {
            promotionId = null;
        }
        jSONObject2.put("promotion_id", promotionId);
        jSONObject2.put("ecom_icon", iMin);
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        jSONObject2.put("anchor_id", uid);
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
            extra = anchorInfo.getExtra();
        } else {
            extra = null;
        }
        Object objOpt5 = new JSONArray(extra).opt(0);
        if (objOpt5 instanceof JSONObject) {
            jSONObject3 = (JSONObject) objOpt5;
        } else {
            jSONObject3 = null;
        }
        if (jSONObject3 != null) {
            numValueOf2 = Integer.valueOf(jSONObject3.optInt("inflow_recommend_type"));
        } else {
            numValueOf2 = null;
        }
        if (numValueOf2 != null && numValueOf2.intValue() == 1) {
            str = "shop";
        } else if (numValueOf2 == null || numValueOf2.intValue() != 2) {
            str = "default";
        } else {
            str = "showcase";
        }
        jSONObject2.put("inflow_recommend_type", str);
        if (aweme != null && (ecomFriendBoughtLabel2 = aweme.getEcomFriendBoughtLabel()) != null) {
            str2 = ecomFriendBoughtLabel2.labelText;
        } else {
            str2 = null;
        }
        if (str2 != null && str2.length() != 0) {
            z9 = false;
        } else {
            z9 = true;
        }
        if (!z9) {
            if (aweme != null && (ecomFriendBoughtLabel = aweme.getEcomFriendBoughtLabel()) != null) {
                str9 = ecomFriendBoughtLabel.labelText;
            }
            jSONObject2.put("friends_ecom_tag", str9);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f6  */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.shopanchor.service.IShopFeedsAnchorAbilityService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(android.view.View r13, com.ss.android.ugc.aweme.feed.model.VideoItemParams r14, com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene r15, com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r16, java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.shopanchor.service.FeedsAnchorAbilityImpl.LIZLLL(android.view.View, com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene, com.ss.ugc.aweme.CommonAnchorBasicInfoStruct, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01cf  */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.shopanchor.service.IShopFeedsAnchorAbilityService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.View r36, com.ss.android.ugc.aweme.feed.model.VideoItemParams r37, com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene r38, com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r39, java.lang.String r40) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 974
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.shopanchor.service.FeedsAnchorAbilityImpl.LIZ(android.view.View, com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene, com.ss.ugc.aweme.CommonAnchorBasicInfoStruct, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0258 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:233:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f9  */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.shopanchor.service.IShopFeedsAnchorAbilityService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.ss.android.ugc.aweme.commerce.model.SimplePromotion r49, java.lang.String r50, boolean r51, com.ss.android.ugc.aweme.feed.model.Aweme r52, com.ss.android.ugc.aweme.feed.model.VideoItemParams r53, android.view.View r54, com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r55, com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene r56, java.lang.String r57) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 889
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.shopanchor.service.FeedsAnchorAbilityImpl.LJ(com.ss.android.ugc.aweme.commerce.model.SimplePromotion, java.lang.String, boolean, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.model.VideoItemParams, android.view.View, com.ss.ugc.aweme.CommonAnchorBasicInfoStruct, com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene, java.lang.String):void");
    }
}
