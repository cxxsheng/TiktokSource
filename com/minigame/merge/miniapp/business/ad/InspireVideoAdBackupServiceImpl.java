package com.minigame.merge.miniapp.business.ad;

import X.C1806310wzq;
import X.C1806320wzr;
import X.InterfaceC486690Iw4;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.minigame.merge.miniapp.business.ad.InspireVideoAdBackupServiceImpl;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class InspireVideoAdBackupServiceImpl extends InspireVideoAdBackupService {
    public static final C1806320wzr Companion = new Object() { // from class: X.0wzr
    };
    public final Map<String, JSONObject> a;
    public final Map<String, Function1<Integer, Unit>> b;
    public final C1806310wzq c;
    public String curUniqueId;
    public boolean hasCallbacked;
    public int removeType;
    public int rewardCount;

    public final void doCallback() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("callback count=");
        sb.append(this.rewardCount);
        BdpLogger.i("InspireVideoAdBackupService", StringBuilderCache.release(sb));
        String str = this.curUniqueId;
        if (str == null) {
            str = "";
        }
        Function1 function1 = (Function1) ((LinkedHashMap) this.b).get(str);
        if (function1 != null) {
            function1.invoke(Integer.valueOf(this.rewardCount));
        }
        this.hasCallbacked = true;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        String str = this.curUniqueId;
        if (str == null) {
            str = "";
        }
        if (getRewardConfig(str).optInt("reward_type") == 2) {
            ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getForeBackgroundManager().LJFF(this.c);
        }
    }

    @Override // com.minigame.merge.miniapp.business.ad.InspireVideoAdBackupService
    public void onVideoBecomeInspired(String uniqueId) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        this.rewardCount = 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0wzq] */
    public InspireVideoAdBackupServiceImpl(final BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = new LinkedHashMap();
        this.b = new LinkedHashMap();
        this.c = new InterfaceC486690Iw4() { // from class: X.0wzq
            @Override // X.InterfaceC486690Iw4
            public final void onBackground() {
            }

            @Override // X.InterfaceC486690Iw4
            public final void onBackgroundOverLimitTime() {
            }

            @Override // X.InterfaceC486690Iw4
            public final void onForeground() {
                SchemaInfo schemeInfo;
                InspireVideoAdBackupServiceImpl inspireVideoAdBackupServiceImpl = this.LIZ;
                String str = inspireVideoAdBackupServiceImpl.curUniqueId;
                if (str == null) {
                    str = "";
                }
                if (inspireVideoAdBackupServiceImpl.getRewardConfig(str).optInt("reward_type") == 2 && this.LIZ.removeType == 2 && (schemeInfo = appContext.getAppInfo().getSchemeInfo()) != null) {
                    InspireVideoAdBackupServiceImpl inspireVideoAdBackupServiceImpl2 = this.LIZ;
                    BdpAppContext bdpAppContext = appContext;
                    if (!inspireVideoAdBackupServiceImpl2.hasCallbacked && Intrinsics.areEqual(schemeInfo.getCustomField("bdp_launch_type"), "resume")) {
                        inspireVideoAdBackupServiceImpl2.rewardCount = inspireVideoAdBackupServiceImpl2.canRewardByFinishJumpAction(schemeInfo) ? 1 : 0;
                        C0IZ9.LIZ("mp_education_sidebar_task_finish", bdpAppContext, null, null).LIZ();
                        inspireVideoAdBackupServiceImpl2.doCallback();
                        inspireVideoAdBackupServiceImpl2.hasCallbacked = true;
                    }
                }
            }
        };
    }

    public final JSONObject getRewardConfig(String str) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject = (JSONObject) ((LinkedHashMap) this.a).get(str);
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("reward_config")) == null) {
            return new JSONObject();
        }
        return jSONObjectOptJSONObject;
    }

    public final boolean canRewardByFinishJumpAction(SchemaInfo schemaInfo) {
        String strOptString;
        JSONArray jSONArrayOptJSONArray;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        String str = this.curUniqueId;
        String strOptString2 = "";
        if (str == null) {
            str = "";
        }
        JSONObject jSONObjectOptJSONObject = getRewardConfig(str).optJSONObject("reward_condition");
        String launchFrom = schemaInfo.getLaunchFrom();
        String location = schemaInfo.getLocation();
        JSONObject jsonObjectCustomField = schemaInfo.getJsonObjectCustomField("origin_entrance");
        if (jsonObjectCustomField == null) {
            strOptString = "";
        } else {
            strOptString2 = jsonObjectCustomField.optString("oe_launch_from");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "it.optString(\"oe_launch_from\")");
            strOptString = jsonObjectCustomField.optString("oe_location");
            Intrinsics.checkNotNullExpressionValue(strOptString, "it.optString(\"oe_location\")");
        }
        if (jSONObjectOptJSONObject != null) {
            jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("launch_from_conditions");
        } else {
            jSONArrayOptJSONArray = null;
        }
        if (jSONArrayOptJSONArray == null) {
            return true;
        }
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
            Intrinsics.checkNotNullExpressionValue(jSONObject, "this.getJSONObject(i)");
            String strOptString3 = jSONObject.optString("launch_from");
            if (strOptString3 != null && strOptString3.length() != 0 && !Intrinsics.areEqual(strOptString3, launchFrom)) {
                z = false;
            } else {
                z = true;
            }
            String strOptString4 = jSONObject.optString("location");
            if (strOptString4 != null && strOptString4.length() != 0 && !Intrinsics.areEqual(strOptString4, location)) {
                z2 = false;
            } else {
                z2 = true;
            }
            String strOptString5 = jSONObject.optString("oe_launch_from");
            if (strOptString5 != null && strOptString5.length() != 0 && !Intrinsics.areEqual(strOptString5, strOptString2)) {
                z3 = false;
            } else {
                z3 = true;
            }
            String strOptString6 = jSONObject.optString("oe_location");
            if (strOptString6 != null && strOptString6.length() != 0 && !Intrinsics.areEqual(strOptString6, strOptString)) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (z && z2 && z3 && z4) {
                return true;
            }
        }
        return false;
    }

    @Override // com.minigame.merge.miniapp.business.ad.InspireVideoAdBackupService
    public void onLynxPageClose(String uniqueId, int i) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        this.removeType = i;
        if (i == 2) {
            if (getRewardConfig(uniqueId).optInt("reward_type") == 2) {
                ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZIZ(this.c);
            }
        } else if (!this.hasCallbacked) {
            doCallback();
            this.rewardCount = 0;
        }
    }

    @Override // com.minigame.merge.miniapp.business.ad.InspireVideoAdBackupService
    public void initInspireVideoAdBackupInfo(JSONObject config, String uniqueId, Function1<? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a.put(uniqueId, config);
        this.b.put(uniqueId, callback);
        this.hasCallbacked = false;
        this.rewardCount = 0;
        this.removeType = 0;
        this.curUniqueId = uniqueId;
    }
}
