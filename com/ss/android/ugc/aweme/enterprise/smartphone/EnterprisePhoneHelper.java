package com.ss.android.ugc.aweme.enterprise.smartphone;

import X.C1018240cUl;
import X.C819650Vyq;
import X.C819660Vyr;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.enterprise.settings.EnterpriseBtmChainConfigSetting;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class EnterprisePhoneHelper {
    public static final C1018240cUl LIZ = new JsEventSubscriber() { // from class: X.0cUl
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            XReadableMap params;
            String strOptString;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            if (!Intrinsics.areEqual(jsEvent.getEventName(), "life_governance_inlet_call_secret_num") || (params = jsEvent.getParams()) == null || (strOptString = XCollectionsKt.optString(params, "event_extra_params", "")) == null || strOptString.length() == 0) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(strOptString);
                String strOptString2 = jSONObject.optString("cid", "");
                String strOptString3 = jSONObject.optString("log_extra", "");
                String strOptString4 = jSONObject.optString("tag", "");
                if (StringUtilKt.isNotNullOrEmpty(strOptString2) && StringUtilKt.isNotNullOrEmpty(strOptString3) && StringUtilKt.isNotNullOrEmpty(strOptString4)) {
                    IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                    Intrinsics.checkNotNull(strOptString4);
                    Intrinsics.checkNotNull(strOptString2);
                    iAdLogServiceLJI.LIZ(strOptString4, "click_phone", strOptString2, strOptString3, null, null).LJIIIZ();
                }
                Result.m1866constructorimpl(jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.en.sma15.EnterprisePhoneHelper$onMakeCallPhone$1", "orec1jse", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    };

    /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a0 A[Catch: all -> 0x00c8, TRY_ENTER, TryCatch #0 {all -> 0x00c8, blocks: (B:26:0x00a0, B:32:0x00c4, B:27:0x00a6, B:29:0x00ac, B:31:0x00b4), top: B:46:0x00a6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(android.app.Activity r17, X.C819660Vyr r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.util.HashMap r22) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.enterprise.smartphone.EnterprisePhoneHelper.LIZJ(android.app.Activity, X.0Vyr, java.lang.String, java.lang.String, java.lang.String, java.util.HashMap):void");
    }

    public static void LIZ(final Activity activity, List list, final String str, final String str2, final String str3, final HashMap map, BtmItem btmItem) {
        List listFilterNotNull;
        Object objCreateFailure;
        JSONObject jSONObject;
        if (activity == null || list == null || (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list)) == null || listFilterNotNull.isEmpty()) {
            return;
        }
        final DmtLoadingDialog dmtLoadingDialog = new DmtLoadingDialog(activity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dmtLoadingDialog);
        if (btmItem != null) {
            try {
                JSONObject jSONObjectCreateBtmChain = BtmSDK.INSTANCE.createBtmChain(btmItem);
                if (EnterpriseBtmChainConfigSetting.LIZ().LIZJ()) {
                    JSONObject jSONObjectOptJSONObject = jSONObjectCreateBtmChain.optJSONObject("btm_chain");
                    if (jSONObjectOptJSONObject != null) {
                        jSONObjectOptJSONObject.remove("id");
                    }
                    jSONObjectCreateBtmChain.remove("btm_chain");
                    jSONObjectCreateBtmChain.put("btm_chain", jSONObjectOptJSONObject);
                }
                if (map == null || !map.containsKey("custom_fields") || !(map.get("custom_fields") instanceof String)) {
                    jSONObject = new JSONObject();
                } else {
                    Object obj = map.get("custom_fields");
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    jSONObject = new JSONObject((String) obj);
                }
                jSONObject.put("btm_tracking", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectCreateBtmChain));
                if (map == null) {
                    objCreateFailure = null;
                } else {
                    objCreateFailure = map.put("custom_fields", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.en.sma15.ent16", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        Function1<List<C819660Vyr>, Unit> function1 = new Function1<List<C819660Vyr>, Unit>() { // from class: com.ss.android.ugc.aweme.enterprise.smartphone.EnterprisePhoneHelper$call$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<C819660Vyr> list2) {
                Object next;
                Pair virtualNumberInfo;
                List<C819660Vyr> callPhoneList = list2;
                Intrinsics.checkNotNullParameter(callPhoneList, "callPhoneList");
                dmtLoadingDialog.dismiss();
                if (callPhoneList.isEmpty()) {
                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f112bdd).show();
                } else {
                    Iterator<T> it = callPhoneList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((C819660Vyr) next).LIZJ) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C819660Vyr c819660Vyr = (C819660Vyr) next;
                    if (c819660Vyr == null || (virtualNumberInfo = TuplesKt.to(Boolean.TRUE, c819660Vyr.LIZLLL)) == null) {
                        virtualNumberInfo = TuplesKt.to(Boolean.FALSE, null);
                    }
                    HashMap<String, Object> map2 = map;
                    if (map2 != null && map2.containsKey("skip_phone_list_panel") && (map2.get("skip_phone_list_panel") instanceof Integer) && Intrinsics.areEqual(map2.get("skip_phone_list_panel"), (Object) 1)) {
                        C819660Vyr c819660Vyr2 = callPhoneList.get(0);
                        if (c819660Vyr2 != null) {
                            EnterprisePhoneHelper.LIZJ(activity, c819660Vyr2, str, str2, str3, map);
                        }
                    } else {
                        HashMap<String, Object> map3 = map;
                        if (map3 != null && map3.containsKey("dialog_show_event") && (map3.get("dialog_show_event") instanceof String)) {
                            Object obj2 = map3.get("dialog_show_event");
                            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                            JSONObject jSONObject2 = new JSONObject((String) obj2);
                            String string = JSONObjectProtectorUtils.getString(jSONObject2, "event_name");
                            if (StringUtilKt.isNotNullOrEmpty(string)) {
                                TrackerAttributionWrapper.mobClickHelperOnEventV3(string, jSONObject2, "com.ss.android.ugc.aweme.enterprise.smartphone.EnterprisePhoneHelper", "com.ss.android.ugc.aweme.enterprise.smartphone.EnterprisePhoneHelper", "logShowDialogEvent", "(Ljava/util/HashMap;)V", "0");
                            }
                        }
                        C819650Vyq c819650Vyq = SmartPhoneDialog.Companion;
                        final Activity activity2 = activity;
                        final HashMap<String, Object> map4 = map;
                        final String str4 = str;
                        final String str5 = str2;
                        final String str6 = str3;
                        Function2<C819660Vyr, String, Unit> function2 = new Function2<C819660Vyr, String, Unit>() { // from class: com.ss.android.ugc.aweme.enterprise.smartphone.EnterprisePhoneHelper$call$1$2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(C819660Vyr c819660Vyr3, String str7) throws JSONException {
                                C819660Vyr c819660Vyr4 = c819660Vyr3;
                                String str8 = str7;
                                if (c819660Vyr4 != null) {
                                    EnterprisePhoneHelper.LIZJ(activity2, c819660Vyr4, str4, str5, str6, map4);
                                }
                                HashMap<String, Object> map5 = map4;
                                if (map5 != null && map5.containsKey("dialog_item_click_event") && (map5.get("dialog_item_click_event") instanceof String)) {
                                    Object obj3 = map5.get("dialog_item_click_event");
                                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                                    JSONObject jSONObject3 = new JSONObject((String) obj3);
                                    String string2 = JSONObjectProtectorUtils.getString(jSONObject3, "event_name");
                                    if (str8 != null) {
                                        jSONObject3.put("action_type", str8);
                                    }
                                    if (StringUtilKt.isNotNullOrEmpty(string2)) {
                                        TrackerAttributionWrapper.mobClickHelperOnEventV3(string2, jSONObject3, "com.ss.android.ugc.aweme.enterprise.smartphone.EnterprisePhoneHelper", "com.ss.android.ugc.aweme.enterprise.smartphone.EnterprisePhoneHelper", "logDialogItemClickEvent", "(Ljava/util/HashMap;Ljava/lang/String;)V", "0");
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        c819650Vyq.getClass();
                        Intrinsics.checkNotNullParameter(virtualNumberInfo, "virtualNumberInfo");
                        if (activity2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new SmartPhoneDialog(activity2, virtualNumberInfo, callPhoneList, function2));
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        };
        if (!listFilterNotNull.isEmpty()) {
            LIZIZ(activity, str3, map, listFilterNotNull, 0, new ArrayList(), function1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0067 A[Catch: all -> 0x00b3, TRY_ENTER, TryCatch #0 {all -> 0x00b3, blocks: (B:19:0x0067, B:25:0x008b, B:20:0x006d, B:22:0x0073, B:24:0x007b), top: B:43:0x006d }] */
    /* JADX WARN: Type inference failed for: r9v1, types: [X.0Vys] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(final android.app.Activity r12, final java.lang.String r13, final java.util.HashMap r14, final java.util.List r15, final int r16, final java.util.List r17, final kotlin.jvm.functions.Function1 r18) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.enterprise.smartphone.EnterprisePhoneHelper.LIZIZ(android.app.Activity, java.lang.String, java.util.HashMap, java.util.List, int, java.util.List, kotlin.jvm.functions.Function1):void");
    }
}
