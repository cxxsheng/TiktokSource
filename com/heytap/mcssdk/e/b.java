package com.heytap.mcssdk.e;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.heytap.msp.push.mode.BaseMode;
import com.heytap.msp.push.mode.DataMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class b extends c {
    @Override // com.heytap.mcssdk.e.d
    public BaseMode a(Context context, int i, Intent intent) {
        if (4103 != i && 4098 != i && 4108 != i) {
            return null;
        }
        BaseMode baseModeA = a(intent, i);
        com.heytap.mcssdk.g.a.a(context, "push_transmit", (DataMessage) baseModeA);
        return baseModeA;
    }

    @Override // com.heytap.mcssdk.e.c
    public BaseMode a(Intent intent, int i) {
        try {
            DataMessage dataMessage = new DataMessage();
            dataMessage.setMessageID(com.heytap.mcssdk.utils.b.d(intent.getStringExtra("messageID")));
            dataMessage.setTaskID(com.heytap.mcssdk.utils.b.d(intent.getStringExtra("taskID")));
            dataMessage.setGlobalId(com.heytap.mcssdk.utils.b.d(intent.getStringExtra("globalID")));
            dataMessage.setAppPackage(com.heytap.mcssdk.utils.b.d(intent.getStringExtra("appPackage")));
            dataMessage.setTitle(com.heytap.mcssdk.utils.b.d(intent.getStringExtra(MiPushMessage.KEY_TITLE)));
            dataMessage.setContent(com.heytap.mcssdk.utils.b.d(intent.getStringExtra(MiPushMessage.KEY_CONTENT)));
            dataMessage.setDescription(com.heytap.mcssdk.utils.b.d(intent.getStringExtra(MiPushMessage.KEY_DESC)));
            String strD = com.heytap.mcssdk.utils.b.d(intent.getStringExtra("notifyID"));
            dataMessage.setNotifyID(TextUtils.isEmpty(strD) ? 0 : Integer.parseInt(strD));
            dataMessage.setMiniProgramPkg(com.heytap.mcssdk.utils.b.d(intent.getStringExtra("miniProgramPkg")));
            dataMessage.setMessageType(i);
            dataMessage.setEventId(com.heytap.mcssdk.utils.b.d(intent.getStringExtra("eventId")));
            dataMessage.setStatisticsExtra(com.heytap.mcssdk.utils.b.d(intent.getStringExtra("statistics_extra")));
            String strD2 = com.heytap.mcssdk.utils.b.d(intent.getStringExtra("data_extra"));
            dataMessage.setDataExtra(strD2);
            String strA = a(strD2);
            dataMessage.setMsgCommand(TextUtils.isEmpty(strA) ? 0 : Integer.parseInt(strA));
            dataMessage.setBalanceTime(com.heytap.mcssdk.utils.b.d(intent.getStringExtra("balanceTime")));
            dataMessage.setStartDate(com.heytap.mcssdk.utils.b.d(intent.getStringExtra("startDate")));
            dataMessage.setEndDate(com.heytap.mcssdk.utils.b.d(intent.getStringExtra("endDate")));
            dataMessage.setTimeRanges(com.heytap.mcssdk.utils.b.d(intent.getStringExtra("timeRanges")));
            dataMessage.setRule(com.heytap.mcssdk.utils.b.d(intent.getStringExtra("rule")));
            dataMessage.setForcedDelivery(com.heytap.mcssdk.utils.b.d(intent.getStringExtra("forcedDelivery")));
            dataMessage.setDistinctContent(com.heytap.mcssdk.utils.b.d(intent.getStringExtra("distinctBycontent")));
            dataMessage.setAppId(com.heytap.mcssdk.utils.b.d(intent.getStringExtra("appID")));
            return dataMessage;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OnHandleIntent--");
            sb.append(e.getMessage());
            com.heytap.mcssdk.utils.d.b(StringBuilderCache.release(sb));
            return null;
        }
    }

    public String a(String str) {
        String strOptString = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            strOptString = new JSONObject(str).optString("msg_command");
            return strOptString;
        } catch (JSONException e) {
            com.heytap.mcssdk.utils.d.b(e.getMessage());
            return strOptString;
        }
    }
}
