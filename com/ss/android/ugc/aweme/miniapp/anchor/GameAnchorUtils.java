package com.ss.android.ugc.aweme.miniapp.anchor;

import X.C01Z8;
import X.C028L;
import X.C029F;
import X.C029G;
import X.C0VMG;
import X.C1027220cjF;
import X.C20834716Yc;
import X.C20836516Yu;
import X.C20846016b1;
import X.C2249061Cth;
import X.C759920Tkh;
import X.InterfaceC1042690d8C;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.anchor.AnchorBaseActivity;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.commerce.EnterpriseUserInfo;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorToast;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.enterprise.marketingtools.service.EnterpriseMarketingToolsServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.shortvideo.model.BusinessGoodsPublishModel;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.Mission;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class GameAnchorUtils {
    public static final GameAnchorUtils LIZ = new GameAnchorUtils();

    public static String LIZLLL() {
        String schema;
        GameDetailUtils.LIZ.getClass();
        try {
            schema = C01Z8.LIZIZ.LIZ.getFeConfigCollection().getGameDetail().getSchema();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.an.gam108", "ggadetpagur", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (schema == null) {
            return "aweme://webview/?url=https%3A%2F%2Faweme.snssdk.com%2Ffalcon%2Fdouyin%2Fgame_detail%2F%3Fhide_nav_bar%3D1&hide_nav_bar=1&rn_schema=aweme%3A%2F%2Freactnative%2F%3Fchannel%3Dfe_lynx_game_detail%26bundle%3Dindex.js%26module_name%3Dpage_game_detail%26hide_nav_bar%3D1%26loading_bgcolor%3D%2523161823";
        }
        return schema;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0034  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.ugc.aweme.commerce.CommerceModel LIZJ(java.lang.String r4) {
        /*
            if (r4 == 0) goto Ld
            int r0 = r4.length()
            if (r0 == 0) goto Ld
            r0 = 0
        L9:
            r3 = 0
            if (r0 == 0) goto Lf
            return r3
        Ld:
            r0 = 1
            goto L9
        Lf:
            java.lang.Class<com.ss.android.ugc.aweme.services.IExternalService> r0 = com.ss.android.ugc.aweme.services.IExternalService.class
            java.lang.Object r0 = com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt.getOrNull(r0)
            com.ss.android.ugc.aweme.services.IExternalService r0 = (com.ss.android.ugc.aweme.services.IExternalService) r0
            if (r0 == 0) goto L3d
            X.0JWz r2 = r0.commerceService()
            if (r2 == 0) goto L3d
            if (r4 == 0) goto L34
            com.ss.android.ugc.aweme.commercialize.model.PublishExtensionModel r1 = com.ss.android.ugc.aweme.commercialize.model.PublishExtensionModel.fromString(r4)
            if (r1 == 0) goto L3b
            int r0 = r1.source
            if (r0 != 0) goto L2e
            r0 = 3
            r1.source = r0
        L2e:
            java.lang.String r0 = com.ss.android.ugc.aweme.commercialize.model.PublishExtensionModel.toString(r1)
            if (r0 != 0) goto L36
        L34:
            java.lang.String r0 = ""
        L36:
            com.ss.ugc.aweme.commerce.CommerceModel r0 = r2.buildCommerceModel(r0, r3)
            return r0
        L3b:
            r1 = r3
            goto L2e
        L3d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp.anchor.GameAnchorUtils.LIZJ(java.lang.String):com.ss.ugc.aweme.commerce.CommerceModel");
    }

    public static boolean LJ(Integer num) {
        if (num != null) {
            if (num.intValue() == 1 || num.intValue() == 2 || num.intValue() == 3 || num.intValue() == 4 || num.intValue() == 21) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static String LIZ(CommerceModel commerceModel) {
        String taskId;
        String taskId2;
        String str = "";
        if (commerceModel == null) {
            return "";
        }
        Mission mission = commerceModel.getMission();
        String type = null;
        if (mission != null) {
            taskId = mission.getId();
        } else {
            taskId = null;
        }
        Mission mission2 = commerceModel.getMission();
        if (mission2 != null) {
            type = mission2.getType();
        }
        if ((taskId == null || taskId.length() == 0) && ((type == null || type.length() == 0) && commerceModel.getCommerceChallengeWithNationalTask() && (taskId2 = commerceModel.getTaskId()) != null && taskId2.length() != 0)) {
            taskId = commerceModel.getTaskId();
            type = "3";
        }
        JSONObject jSONObject = new JSONObject();
        if (taskId == null) {
            taskId = "";
        }
        jSONObject.put("mission_id", taskId);
        if (type == null) {
            type = "";
        }
        jSONObject.put("mission_type", type);
        String taskId3 = commerceModel.getTaskId();
        if (taskId3 != null) {
            str = taskId3;
        }
        jSONObject.put("national_task_id", str);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static boolean LJFF(AnchorTransData anchorTransData) {
        Integer source;
        if (anchorTransData != null && (source = anchorTransData.getSource()) != null) {
            if (source.intValue() == 0 || source.intValue() == 3 || source.intValue() == 5 || source.intValue() == 6 || source.intValue() == 4 || source.intValue() == 999 || ((source.intValue() == 1 && C759920Tkh.LIZ(Integer.valueOf(anchorTransData.getBusinessType()))) || (source.intValue() == 1 && anchorTransData.getBusinessType() == AnchorBusinessType.HUBBLE_AI_SEARCH.getTYPE()))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LJI(int i, List list) {
        Object next;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((AnchorPublishStruct) next).getType() == i) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AnchorPublishStruct anchorPublishStruct = (AnchorPublishStruct) next;
            if (anchorPublishStruct != null) {
                C2249061Cth.LIZLLL();
                C2249061Cth.LJFF.LJIIIZ(anchorPublishStruct.LJIIIIZZ());
            }
        }
    }

    public static void LJIIJ(Activity activity, final CommerceModel commerceModel) {
        if (activity == null) {
            return;
        }
        if (!AccountProxyService.userService().isLarkEnterpriseEmployee() && !AccountProxyService.userService().isAccountHasSafeMobile() && !AccountProxyService.userService().isAccountHasOperatorMobile().booleanValue() && TextUtils.isEmpty(AccountProxyService.userService().getCurUser().getBindPhone())) {
            ((C0VMG) AccountProxyService.bindService()).LIZIZ(activity, "", null, null);
        } else {
            C1027220cjF.LIZIZ().tryCheckRealName(activity, "video_post_page", "click_add_product", new InterfaceC1042690d8C() { // from class: com.ss.android.ugc.aweme.miniapp.anchor.GameAnchorUtils$jumpToSelectGoods$1
                @Override // X.InterfaceC1042690d8C
                public final void LIZ() {
                    String content;
                    String content2;
                    String cache = SharePrefCache.inst().getReactAddShopUrl().getCache();
                    Intrinsics.checkNotNullExpressionValue(cache, "getCache(...)");
                    C029F c029fLIZ = C029G.LIZ(cache);
                    CommerceModel commerceModel2 = commerceModel;
                    String str = ProfileManager.VERSION;
                    if (commerceModel2 != null && C20836516Yu.LIZ(commerceModel2) == AnchorBusinessType.SHOP.getTYPE()) {
                        Anchor anchor = commerceModel2.getAnchor();
                        String str2 = "";
                        if (anchor == null || (content = anchor.getContent()) == null) {
                            content = "";
                        }
                        BusinessGoodsPublishModel businessGoodsPublishModel = (BusinessGoodsPublishModel) GsonProtectorUtils.fromJson(new Gson(), content, BusinessGoodsPublishModel.class);
                        try {
                            Anchor anchor2 = commerceModel2.getAnchor();
                            if (anchor2 != null && (content2 = anchor2.getContent()) != null) {
                                str2 = content2;
                            }
                            JSONObject jSONObject = new JSONObject(str2);
                            String strLIZ = businessGoodsPublishModel.LIZ();
                            if (strLIZ == null) {
                                strLIZ = jSONObject.optString("shop_draft_id");
                            }
                            Intrinsics.checkNotNull(strLIZ);
                            c029fLIZ.LIZ("draftId", strLIZ);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.an.GameAnchorUtils$jumpToSelectGoods$1", "onVerified", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            if (businessGoodsPublishModel == null) {
                            }
                        }
                    } else {
                        str = "0";
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "video_post_page");
                    eventMapBuilderNewBuilder.appendParam("product_status", str);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_add_product_bar", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.miniapp.anchor.GameAnchorUtils", "com.ss.android.ugc.aweme.miniapp.anchor.GameAnchorUtils$jumpToSelectGoods$1", "onVerified", "()V", "0");
                    c029fLIZ.LIZ("enterFrom", "videoWindow");
                    String string = c029fLIZ.LIZIZ().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    if (C1027220cjF.LIZIZ().getCommerceBulletExperiment()) {
                        string = BulletUriBuilder.LIZ(string, null);
                    }
                    C2249061Cth.LIZLLL();
                    C2249061Cth.LJFF.LJIIIZ(string);
                }
            });
        }
    }

    public static void LJIIIZ(Context context, String str) {
        Object next;
        String strLJIIIIZZ;
        if (context == null) {
            return;
        }
        List<AnchorPublishStruct> anchorList = C20846016b1.LIZIZ.getAnchorList();
        String eRoleKey = null;
        if (anchorList != null) {
            Iterator<T> it = anchorList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((AnchorPublishStruct) next).getType() == AnchorBusinessType.COUPON.getTYPE()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AnchorPublishStruct anchorPublishStruct = (AnchorPublishStruct) next;
            if (anchorPublishStruct != null && (strLJIIIIZZ = anchorPublishStruct.LJIIIIZZ()) != null) {
                String strLIZJ = EnterpriseMarketingToolsServiceImpl.LIZLLL().LIZJ(strLJIIIIZZ, AFLambdaS340S0000000_42.get$arr$(218));
                if (str != null && strLIZJ != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("top_spu_id", str);
                    strLIZJ = C028L.LIZ(strLIZJ, linkedHashMap, null, 12);
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, strLIZJ);
                smartRouteBuildRoute.withParam("need_bottom_out", true);
                smartRouteBuildRoute.withAnimation(R.anim.bottom_in, 0);
                smartRouteBuildRoute.open();
            }
        }
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser == null) {
            return;
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "publish_video");
        EnterpriseUserInfo enterpriseUserInfo = curUser.getEnterpriseUserInfo();
        if (enterpriseUserInfo != null) {
            eRoleKey = enterpriseUserInfo.getERoleKey();
        }
        eventMapBuilder.appendParam("identity", eRoleKey);
        eventMapBuilder.appendParam("is_star", !C20834716Yc.LIZ() ? 1 : 0);
        eventMapBuilder.appendParam("from_anchor_list", 1);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("company_coupon_entrance_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.miniapp.anchor.GameAnchorUtils", "com.ss.android.ugc.aweme.miniapp.anchor.GameAnchorUtils", "jumpToSelectCoupon", "(Landroid/content/Context;Ljava/lang/String;)V", "0");
    }

    @JvmStatic
    public static final void LJII(Context context, AnchorBusinessType anchorBusinessType, AnchorToast anchorToast) {
        LJIIIIZZ(context, anchorBusinessType, null, anchorToast, -1, "", 0, null, null, null, false);
    }

    public static void LJIIJJI(Context context, String str, Map map) {
        List<AnchorPublishStruct> anchorList;
        Object next;
        String strLJIIIIZZ;
        if (context != null && (anchorList = C20846016b1.LIZIZ.getAnchorList()) != null) {
            Iterator<T> it = anchorList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((AnchorPublishStruct) next).getType() == AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AnchorPublishStruct anchorPublishStruct = (AnchorPublishStruct) next;
            if (anchorPublishStruct != null && (strLJIIIIZZ = anchorPublishStruct.LJIIIIZZ()) != null) {
                String strLIZJ = EnterpriseMarketingToolsServiceImpl.LIZLLL().LIZJ(strLJIIIIZZ, AFLambdaS340S0000000_42.get$arr$(219));
                if (str != null && strLIZJ != null) {
                    map.put("top_spu_id", str);
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, C028L.LIZ(strLIZJ, null, map, 10));
                smartRouteBuildRoute.withParam("need_bottom_out", true);
                smartRouteBuildRoute.withAnimation(R.anim.bottom_in, 0);
                smartRouteBuildRoute.open();
            }
        }
    }

    public static String LIZIZ(Integer num, Integer num2, Integer num3, String str, String str2, String str3) throws JSONException {
        int type;
        int iIntValue;
        JSONObject jSONObject = new JSONObject();
        try {
            if (num != null) {
                type = num.intValue();
            } else {
                type = AnchorBusinessType.NO_TYPE.getTYPE();
            }
            jSONObject.put("type", type);
            if (str == null) {
                str = "";
            }
            jSONObject.put("id", str);
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put(MiPushMessage.KEY_CONTENT, str2);
            if (num2 == null) {
                iIntValue = 0;
            } else {
                iIntValue = num2.intValue();
            }
            jSONObject.put("source", iIntValue);
            if (num2 != null && num2.intValue() == 999) {
                jSONObject.put("source", 5);
            } else if (num2 == null) {
                jSONObject.put("source", 0);
            } else {
                jSONObject.put("source", num2.intValue());
            }
            if (str3 != null) {
                jSONObject.put("anchor_title", str3);
            }
            if (num3 != null) {
                num3.intValue();
                jSONObject.put("show_type", num3.intValue());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.an.gam142", "gancpubd", "java/lang/Exception", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @JvmStatic
    public static final void LJIIIIZZ(Context context, AnchorBusinessType anchorBusinessType, String str, AnchorToast anchorToast, int i, String taskParams, int i2, String str2, String str3, String str4, boolean z) {
        Intrinsics.checkNotNullParameter(taskParams, "taskParams");
        if (context != null) {
            Intent intent = new Intent(context, (Class<?>) AnchorBaseActivity.class);
            if (anchorBusinessType == null) {
                anchorBusinessType = AnchorBusinessType.NO_TYPE;
            }
            intent.putExtra("anchor_type", anchorBusinessType);
            if (str == null) {
                str = "";
            }
            intent.putExtra("shoot_way", str);
            intent.putExtra("creation_id", "");
            if (anchorToast != null) {
                intent.putExtra("toast_content", anchorToast);
            }
            if (i != -1) {
                intent.putExtra("publish_media_type", i);
            }
            intent.putExtra("task_params", taskParams);
            intent.putExtra("pai_douyin_test", i2);
            if (str2 == null) {
                str2 = "";
            }
            intent.putExtra("pai_douyin_source_app_id", str2);
            if (str3 == null) {
                str3 = "";
            }
            intent.putExtra("channel", str3);
            if (str4 == null) {
                str4 = "";
            }
            intent.putExtra("from", str4);
            intent.putExtra("is_from_draft", z);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            if (context instanceof Activity) {
                ((Activity) context).overridePendingTransition(R.anim.__res_0x7f0101d4, R.anim.__res_0x7f0101d5);
            }
        }
    }
}
