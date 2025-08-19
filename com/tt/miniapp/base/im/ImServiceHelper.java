package com.tt.miniapp.base.im;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ImServiceHelper {
    public static final ImServiceHelper INSTANCE = new ImServiceHelper();

    private final String parseRoomId(SchemaInfo schemaInfo) {
        if (parseField(schemaInfo, "room_id").length() > 0) {
            return parseField(schemaInfo, "room_id");
        }
        if (parseField(schemaInfo, "live_room_id").length() > 0) {
            return parseField(schemaInfo, "live_room_id");
        }
        return "";
    }

    private final String parseVideoId(SchemaInfo schemaInfo) {
        if (parseField(schemaInfo, "item_id").length() > 0) {
            return parseField(schemaInfo, "item_id");
        }
        if (parseField(schemaInfo, "group_id").length() > 0) {
            return parseField(schemaInfo, "group_id");
        }
        if (parseField(schemaInfo, "groupId").length() > 0) {
            return parseField(schemaInfo, "groupId");
        }
        return "";
    }

    public final HashMap<String, String> getImAuthAttMob(BdpAppContext context) {
        String entranceForm;
        String strOptString;
        String strOptString2;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String anchorId;
        String authorId;
        JSONObject bdpLog;
        JSONObject bdpLog2;
        JSONObject bdpLog3;
        Intrinsics.checkNotNullParameter(context, "context");
        HashMap<String, String> map = new HashMap<>();
        String appId = context.getAppInfo().getAppId();
        String str = "";
        if (appId == null) {
            appId = "";
        }
        map.put("mp_id", appId);
        map.put("mp_name", context.getAppInfo().getAppName());
        SchemaInfo schemeInfo = context.getAppInfo().getSchemeInfo();
        if (schemeInfo == null || (entranceForm = schemeInfo.getEntranceForm()) == null) {
            entranceForm = "";
        }
        map.put("entrance_form", entranceForm);
        SchemaInfo schemeInfo2 = context.getAppInfo().getSchemeInfo();
        if (schemeInfo2 == null || (bdpLog3 = schemeInfo2.getBdpLog()) == null || (strOptString = bdpLog3.optString("enter_from_merge")) == null) {
            strOptString = "";
        }
        map.put("enter_from_merge", strOptString);
        SchemaInfo schemeInfo3 = context.getAppInfo().getSchemeInfo();
        if (schemeInfo3 == null || (bdpLog2 = schemeInfo3.getBdpLog()) == null || (strOptString2 = bdpLog2.optString("enter_position")) == null) {
            strOptString2 = "";
        }
        map.put("enter_position", strOptString2);
        SchemaInfo schemeInfo4 = context.getAppInfo().getSchemeInfo();
        if (schemeInfo4 == null || (bdpLog = schemeInfo4.getBdpLog()) == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(bdpLog)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject());
        }
        map.put("mp_bdp_log", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        SchemaInfo schemeInfo5 = context.getAppInfo().getSchemeInfo();
        if (schemeInfo5 == null || (anchorId = schemeInfo5.getAnchorId()) == null) {
            anchorId = "";
        }
        map.put("anchor_id", anchorId);
        map.put("room_id", parseRoomId(context.getAppInfo().getSchemeInfo()));
        SchemaInfo schemeInfo6 = context.getAppInfo().getSchemeInfo();
        if (schemeInfo6 != null && (authorId = schemeInfo6.getAuthorId()) != null) {
            str = authorId;
        }
        map.put("author_id", str);
        map.put("group_id", parseVideoId(context.getAppInfo().getSchemeInfo()));
        return map;
    }

    private final String parseField(SchemaInfo schemaInfo, String str) {
        String customField;
        JSONObject bdpLog;
        String strOptString;
        if (schemaInfo == null || (customField = schemaInfo.getCustomField(str)) == null) {
            customField = "";
        }
        if (customField.length() == 0) {
            if (schemaInfo == null || (bdpLog = schemaInfo.getBdpLog()) == null || (strOptString = bdpLog.optString(str)) == null) {
                return "";
            }
            return strOptString;
        }
        return customField;
    }
}
