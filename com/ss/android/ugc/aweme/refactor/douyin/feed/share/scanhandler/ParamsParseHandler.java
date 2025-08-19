package com.ss.android.ugc.aweme.refactor.douyin.feed.share.scanhandler;

import X.AbstractC20703515t8;
import X.AbstractC942680aWt;
import X.C1344460kyv;
import X.C20703715tA;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@ScanHandler(desc = "分享相关:https://bytedance.feishu.cn/sheets/shtcnrlJHPA7ozZKWAAOM2yRKzc", owner = "wangxiaobo.hfly@bytedance.com", priority = 12000, uri = {"https?://.*?.*schema_type=.*object_id=.*", "https?://.*?.*object_id=.*schema_type=.*"})
/* loaded from: classes38.dex */
public final class ParamsParseHandler extends AbstractC20703515t8 {
    public static final C20703715tA Companion = new Object() { // from class: X.15tA
    };

    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        String strLIZJ;
        AbstractC942680aWt action = getAction();
        if (action == null || (strLIZJ = action.LIZJ()) == null) {
            return "others";
        }
        return strLIZJ;
    }

    private final Map<String, String> getLocalLifeShareReportParams(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        String strOptString;
        boolean z7;
        HashMap map = new HashMap();
        boolean z8 = false;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return map;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString2 = jSONObject.optString("life_extra_info");
            if (strOptString2 != null && strOptString2.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            String str2 = null;
            if (!(!z2)) {
                strOptString2 = null;
            }
            if (strOptString2 != null && (strOptString = new JSONObject(strOptString2).optString("life_share_ext")) != null) {
                if (strOptString.length() > 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (!z7) {
                    strOptString = null;
                }
                if (strOptString != null) {
                    map.put("life_share_ext", strOptString);
                }
            }
            String strOptString3 = jSONObject.optString("life_reflux_info");
            if (strOptString3 != null && strOptString3.length() != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (!(!z3)) {
                strOptString3 = null;
            }
            if (strOptString3 != null) {
                JSONObject jSONObject2 = new JSONObject(strOptString3);
                String strOptString4 = jSONObject2.optString("play_id");
                if (strOptString4 != null && strOptString4.length() != 0) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (!(!z4)) {
                    strOptString4 = null;
                }
                if (strOptString4 != null) {
                    map.put("play_id", strOptString4);
                }
                String strOptString5 = jSONObject2.optString("play_share_id");
                if (strOptString5 != null && strOptString5.length() != 0) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (!(!z5)) {
                    strOptString5 = null;
                }
                if (strOptString5 != null) {
                    map.put("play_share_id", strOptString5);
                }
                String strOptString6 = jSONObject2.optString("anchor_id");
                if (strOptString6 != null && strOptString6.length() != 0) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                if (!(!z6)) {
                    strOptString6 = null;
                }
                if (strOptString6 != null) {
                    map.put("author_id", strOptString6);
                }
                String strOptString7 = jSONObject.optString("room_id");
                if (strOptString7 == null || strOptString7.length() == 0) {
                    z8 = true;
                }
                if (!z8) {
                    str2 = strOptString7;
                }
                if (str2 != null) {
                    map.put("room_id", str2);
                    return map;
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.re.dou.f.sha.sca1.par13", "gloclifshrp", "org/json/JSONException", ProfileManager.VERSION);
        }
        return map;
    }

    private final void mobBackFlow(ScanResult scanResult) {
        Uri uri = Uri.parse(scanResult.getResult());
        Schema schema = new Schema();
        schema.setSchemaType(Integer.parseInt(scanResult.LJFF));
        String strLJ = CommandServiceImpl.LIZJ().LJ(schema, null);
        if (strLJ.length() == 0) {
            if (Integer.parseInt(scanResult.LJFF) == 4) {
                strLJ = "person";
            } else {
                strLJ = scanResult.LJFF;
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("token_type", strLJ);
        eventMapBuilderNewBuilder.appendParam("token_form", "pic");
        eventMapBuilderNewBuilder.appendParam("enter_method", "scan");
        eventMapBuilderNewBuilder.appendParam("token_from", "scan");
        eventMapBuilderNewBuilder.appendParam("object_id", scanResult.LJI);
        Intrinsics.checkNotNull(uri);
        eventMapBuilderNewBuilder.appendParam("sec_did", RouterServiceKt.getQueryParameterSafely(uri, "did"));
        eventMapBuilderNewBuilder.appendParam("to_user_id", AccountProxyService.userService().getCurUserId());
        eventMapBuilderNewBuilder.appendParam("schema_type", scanResult.LJFF);
        for (Map.Entry<String, String> entry : RelationService.INSTANCE.shareService().LIZ(null, scanResult.getResult()).entrySet()) {
            eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
        }
        Map<String, String> localLifeShareReportParams = getLocalLifeShareReportParams(RouterServiceKt.getQueryParameterSafely(uri, "meta_params"));
        if (!localLifeShareReportParams.isEmpty()) {
            for (String str : localLifeShareReportParams.keySet()) {
                String str2 = localLifeShareReportParams.get(str);
                if (str2 != null) {
                    eventMapBuilderNewBuilder.appendParam(str, str2);
                }
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("token_find", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.refactor.douyin.feed.share.scanhandler.ParamsParseHandler", "com.ss.android.ugc.aweme.refactor.douyin.feed.share.scanhandler.ParamsParseHandler", "mobBackFlow", "(Lcom/ss/android/ugc/aweme/qrcode/handler/ScanResult;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        if (Uri.parse(scanResult.getResult()) != null && !TextUtils.isEmpty(scanResult.LJI) && !TextUtils.isEmpty(scanResult.LJFF)) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            if (((Boolean) callScope.getCallResult().value).booleanValue()) {
                return true;
            }
            try {
                Class<?> cls = C1344460kyv.LIZ.get(Integer.valueOf(Integer.parseInt(scanResult.LJFF)));
                if (cls != null) {
                    setAction(C1344460kyv.LIZ(cls));
                    AbstractC942680aWt action = getAction();
                    if (action != null && (boolValueOf = Boolean.valueOf(action.LIZIZ(scanResult))) != null) {
                        return boolValueOf.booleanValue();
                    }
                    return false;
                }
                return false;
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.re.dou.f.sha.sca1.par13", "doh", "java/lang/NumberFormatException", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }
}
