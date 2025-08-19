package com.ss.android.ugc.aweme.enterprise.marketingtools.service;

import X.C16ZB;
import X.C16ZG;
import X.C16ZP;
import X.C20837416Zd;
import X.InterfaceC545250LJw;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.EnterpriseUserInfo;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.enterprise.marketingtools.publish.EnterpriseMarketingToolPublishExtension;
import com.ss.android.ugc.aweme.enterprise.markingtools.service.IEnterpriseMarketingToolsService;
import com.ss.android.ugc.aweme.enterprise.store.Scene;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.sticker.data.CreateAnchorInfo;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class EnterpriseMarketingToolsServiceImpl implements IEnterpriseMarketingToolsService {
    public static volatile EnterpriseMarketingToolsServiceImpl LIZ;

    public static EnterpriseMarketingToolsServiceImpl LJ() {
        if (LIZ == null) {
            synchronized (EnterpriseMarketingToolsServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new EnterpriseMarketingToolsServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IEnterpriseMarketingToolsService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IEnterpriseMarketingToolsService.class, false);
        if (serviceFromMap != null) {
            return (IEnterpriseMarketingToolsService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.enterprise.markingtools.service.IEnterpriseMarketingToolsService
    public final EnterpriseMarketingToolPublishExtension LIZ(C16ZP injection) {
        Intrinsics.checkNotNullParameter(injection, "injection");
        return new EnterpriseMarketingToolPublishExtension(injection);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.16ZG] */
    @Override // com.ss.android.ugc.aweme.enterprise.markingtools.service.IEnterpriseMarketingToolsService
    public final C16ZG LIZIZ(final C20837416Zd injection) {
        Intrinsics.checkNotNullParameter(injection, "injection");
        return new InterfaceC545250LJw(injection) { // from class: X.16ZG
            public final InterfaceC20838316Zm LIZ;

            {
                Intrinsics.checkNotNullParameter(injection, "injection");
                this.LIZ = injection;
            }

            public final void LIZIZ(C16ZF c16zf) {
                String str;
                String eRoleKey;
                EnterpriseUserInfo enterpriseUserInfo;
                if (Intrinsics.areEqual(c16zf.LJIIJ(), Boolean.TRUE)) {
                    str = "enterprise_marketing_tools_bubble_publish";
                } else {
                    str = "enterprise_marketing_tools_out_ofbubble_publish";
                }
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("enter_from", "publish_video");
                User curUser = AccountProxyService.userService().getCurUser();
                if (curUser != null && (enterpriseUserInfo = curUser.getEnterpriseUserInfo()) != null) {
                    eRoleKey = enterpriseUserInfo.getERoleKey();
                } else {
                    eRoleKey = null;
                }
                eventMapBuilder.appendParam("identity", eRoleKey);
                eventMapBuilder.appendParam("is_star", !this.LIZ.LIZ() ? 1 : 0);
                eventMapBuilder.appendParam("link_type", c16zf.LJ());
                eventMapBuilder.appendParam(MiPushMessage.KEY_TITLE, c16zf.LJIIIIZZ());
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.marketingtools.publish.EnterpriseMarketingToolPublishServiceExtension", "com.ss.android.ugc.aweme.enterprise.marketingtools.publish.EnterpriseMarketingToolPublishServiceExtension", "mobOnPublish", "(Lcom/ss/android/ugc/aweme/commerce/MarketingToolStruct;)V", "0");
            }

            @Override // X.InterfaceC545250LJw
            public final void LIZ(BaseShortVideoContext videoContext, LinkedHashMap<String, String> fieldMap, List<CreateAnchorInfo> list) throws JSONException {
                String enterpriseMarketingToolsData;
                String id;
                Object obj;
                C0AXQ c0axq;
                Intrinsics.checkNotNullParameter(videoContext, "videoContext");
                Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
                CommerceModel commerceModel = videoContext.getCommerceModel();
                if (commerceModel != null && (enterpriseMarketingToolsData = commerceModel.getEnterpriseMarketingToolsData()) != null) {
                    try {
                        List listLIZJ = C16ZB.LIZJ(enterpriseMarketingToolsData);
                        if (listLIZJ != null && !listLIZJ.isEmpty()) {
                            C16ZF c16zf = (C16ZF) listLIZJ.get(0);
                            Scene scene = Scene.MARKETING_TOOLS_PUBLISH;
                            if (C20232513zM.LIZ(scene, C0AXQ.class) == null) {
                                Integer numLJ = c16zf.LJIJ;
                                if (numLJ == null) {
                                    numLJ = c16zf.LJ();
                                }
                                HashMap map = (HashMap) C20232513zM.LIZ(Scene.MARKETING_TOOLS_TOAST_ALL, HashMap.class);
                                if (map != null) {
                                    obj = map.get(String.valueOf(numLJ));
                                } else {
                                    obj = null;
                                }
                                if (obj instanceof C0AXQ) {
                                    c0axq = (C0AXQ) obj;
                                    if (c0axq != null) {
                                        c0axq.LJFF = numLJ;
                                    }
                                } else {
                                    c0axq = null;
                                }
                                C20232513zM.LIZIZ(scene, c0axq);
                            }
                            String strLJI = c16zf.LJI();
                            if (strLJI != null) {
                                JSONObject jSONObject = new JSONObject(strLJI);
                                if (jSONObject.optBoolean("is_anchor")) {
                                    Anchor anchor = commerceModel.getAnchor();
                                    if (anchor == null || (id = anchor.getId()) == null || id.length() == 0) {
                                        fieldMap.put("anchor", this.LIZ.LIZIZ(Integer.valueOf(jSONObject.optInt("anchor_type")), Integer.valueOf(jSONObject.optInt("source")), Integer.valueOf(jSONObject.optInt("show_type")), jSONObject.optString("anchor_id"), jSONObject.optString(MiPushMessage.KEY_CONTENT), jSONObject.optString("anchor_title")));
                                    }
                                } else {
                                    Integer numLJ2 = c16zf.LJ();
                                    if (numLJ2 != null && numLJ2.intValue() == 7 && listLIZJ.size() > 1) {
                                        JSONArray jSONArray = new JSONArray();
                                        Iterator it = listLIZJ.iterator();
                                        while (it.hasNext()) {
                                            String strLJIIIZ = ((C16ZF) it.next()).LJIIIZ();
                                            if (strLJIIIZ == null) {
                                                strLJIIIZ = "";
                                            }
                                            jSONArray.put(new JSONObject(strLJIIIZ));
                                        }
                                        jSONObject.put("uri", jSONArray.toString());
                                        fieldMap.put("e_marketing_tool", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                    } else {
                                        fieldMap.put("e_marketing_tool", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                    }
                                }
                                LIZIZ(c16zf);
                            }
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mar9.pu.ent47", "wrfiema", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.enterprise.markingtools.service.IEnterpriseMarketingToolsService
    public final String LIZJ(String originSchema, Function0<Boolean> isNotStarAtlasUser) {
        Intrinsics.checkNotNullParameter(originSchema, "originSchema");
        Intrinsics.checkNotNullParameter(isNotStarAtlasUser, "isNotStarAtlasUser");
        return C16ZB.LIZ(originSchema, isNotStarAtlasUser);
    }
}
