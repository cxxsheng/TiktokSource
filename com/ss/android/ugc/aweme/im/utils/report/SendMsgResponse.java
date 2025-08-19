package com.ss.android.ugc.aweme.im.utils.report;

import X.C0FQE;
import X.C1723450uqC;
import X.C1724680usB;
import X.C1724690usC;
import X.C1729600v07;
import X.C1866710yZG;
import X.C559630LqQ;
import android.os.Handler;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.CheckMessage;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class SendMsgResponse {
    public static final /* synthetic */ int LIZJ = 0;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SendMsgResponse$waitingReportEventMap$2) new Function0<ConcurrentHashMap<String, Triple<? extends String, ? extends JSONObject, ? extends List<? extends String>>>>() { // from class: com.ss.android.ugc.aweme.im.utils.report.SendMsgResponse$waitingReportEventMap$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ConcurrentHashMap<String, Triple<? extends String, ? extends JSONObject, ? extends List<? extends String>>> invoke() {
            return new ConcurrentHashMap<>();
        }
    });
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 597));

    public static String LJFF(BaseContent baseContent) {
        String anchorType;
        if (baseContent instanceof StoryPictureContent) {
            StoryPictureContent.MicroGameData microGameData = ((StoryPictureContent) baseContent).getMicroGameData();
            if (microGameData != null) {
                anchorType = microGameData.getAnchorType();
            } else {
                anchorType = null;
            }
            if (Intrinsics.areEqual(anchorType, "2")) {
                return "hamlet_world";
            }
            return "";
        }
        return "";
    }

    public static String LJI(BaseContent baseContent) {
        StoryPictureContent.MicroGameData microGameData;
        String anchorSceneName;
        if (!(baseContent instanceof StoryPictureContent) || (microGameData = ((StoryPictureContent) baseContent).getMicroGameData()) == null || (anchorSceneName = microGameData.getAnchorSceneName()) == null) {
            return "";
        }
        return anchorSceneName;
    }

    public static void LIZJ(Message message, JSONObject jSONObject) throws JSONException {
        String str;
        String str2;
        String str3;
        Map<String, String> localKV;
        Map<String, String> localKV2;
        Map<String, String> localKV3;
        try {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
            IMUser iMUserFromUser = IMUser.Companion.fromUser(C0FQE.LIZIZ());
            String str4 = null;
            if (conversationLJII != null && (localKV3 = conversationLJII.getLocalKV()) != null) {
                str = localKV3.get("enterpriseUID");
            } else {
                str = null;
                if (conversationLJII != null) {
                }
                str2 = null;
                if (TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    String str5 = "";
                    if (TextUtils.equals(str, iMUserFromUser.getUid())) {
                        str5 = "enterprise";
                    } else if (TextUtils.equals(str2, iMUserFromUser.getUid())) {
                        str5 = "customer";
                    }
                    if (conversationLJII != null && (localKV2 = conversationLJII.getLocalKV()) != null) {
                        str3 = localKV2.get("last_business_message_id_send_method");
                    } else {
                        str3 = null;
                    }
                    if (conversationLJII != null && (localKV = conversationLJII.getLocalKV()) != null) {
                        str4 = localKV.get("last_business_message_id");
                    }
                    jSONObject.put("message_id", String.valueOf(message.getMsgId()));
                    jSONObject.put("send_method", "Cs_AwemeApp");
                    jSONObject.put("send_role", str5);
                    jSONObject.put("last_business_message_id_send_method", str3);
                    jSONObject.put("last_business_message_id", str4);
                    return;
                }
            }
            Map<String, String> localKV4 = conversationLJII.getLocalKV();
            if (localKV4 != null) {
                str2 = localKV4.get("customerUID");
            } else {
                str2 = null;
            }
            if (TextUtils.isEmpty(str)) {
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.rep1.sen2", "fillC2BParams", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZIZ(String str, JSONObject jSONObject, List list) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            ((ConcurrentHashMap) this.LIZ.getValue()).put(str, new Triple("send_message_response", jSONObject, list));
            android.os.Message message = new android.os.Message();
            message.what = 100;
            message.obj = str;
            ((Handler) this.LIZIZ.getValue()).sendMessageDelayed(message, 5000L);
            return;
        }
        C1866710yZG.LJI("send_message_response", jSONObject);
    }

    public static void LIZ(JSONObject jSONObject, Message message, int i) {
        String str;
        JsonObject asJsonObject;
        Set<Map.Entry<String, JsonElement>> setEntrySet;
        Map<String, String> localExt = message.getLocalExt();
        CheckMessage checkMessage = (CheckMessage) GsonUtil.LJ(CheckMessage.class, localExt.get("s:send_response_check_msg"));
        Intrinsics.checkNotNull(localExt);
        C1724680usB c1724680usBLIZ = C1724690usC.LIZ(localExt, checkMessage);
        int i2 = c1724680usBLIZ.LIZ;
        int i3 = c1724680usBLIZ.LIZLLL;
        int i4 = c1724680usBLIZ.LJ;
        int iLIZIZ = C1724690usC.LIZIZ(message, c1724680usBLIZ, i);
        if (CommonExtKt.LJJIJIIJI(message)) {
            str = "success";
        } else {
            str = "failure";
        }
        jSONObject.put("send_status", str);
        if (localExt.containsKey("s:err_msg")) {
            jSONObject.put("error_msg", localExt.get("s:err_msg"));
        }
        jSONObject.put("status_code", String.valueOf(i2));
        jSONObject.put("raw_check_code", String.valueOf(iLIZIZ));
        jSONObject.put("result_code", i3);
        jSONObject.put("status_code_int", i2);
        jSONObject.put("send_status_code", i4);
        try {
            if (C1729600v07.LJJIJIIJIL(message)) {
                jSONObject.put("is_risk_message", 1);
                jSONObject.put("message_risk_type", C1729600v07.LJIIL(message));
            } else {
                jSONObject.put("is_risk_message", 0);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.rep1.sen2", "apchmei", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
        }
        String str2 = null;
        if (checkMessage != null) {
            try {
                str2 = checkMessage.extra;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.ut.rep1.sen2", "apchmei", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e2, false, false, 14);
                return;
            }
        }
        JsonObject jsonObject = (JsonObject) GsonUtil.LJ(JsonObject.class, str2);
        if (jsonObject != null && (asJsonObject = jsonObject.getAsJsonObject("log_info")) != null && (setEntrySet = asJsonObject.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                jSONObject.put((String) entry.getKey(), ((JsonElement) entry.getValue()).getAsString());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01d6 A[Catch: Exception -> 0x053c, TryCatch #0 {Exception -> 0x053c, blocks: (B:3:0x0006, B:6:0x0012, B:8:0x001b, B:12:0x0024, B:13:0x0027, B:17:0x0033, B:19:0x0043, B:20:0x004d, B:22:0x0051, B:23:0x005f, B:25:0x0063, B:26:0x0071, B:29:0x0077, B:31:0x0082, B:34:0x0089, B:36:0x009e, B:39:0x00a9, B:42:0x00b2, B:43:0x00b5, B:46:0x00bb, B:48:0x00c6, B:49:0x00cb, B:51:0x00d6, B:52:0x00db, B:54:0x00e6, B:55:0x00eb, B:57:0x00f1, B:59:0x00fc, B:62:0x0117, B:67:0x0123, B:69:0x0127, B:71:0x0131, B:74:0x0143, B:77:0x014e, B:79:0x0154, B:82:0x015d, B:84:0x0161, B:87:0x016d, B:89:0x0171, B:93:0x0182, B:96:0x0191, B:99:0x01a0, B:101:0x01b0, B:103:0x01bb, B:105:0x01c6, B:106:0x01cb, B:108:0x01d6, B:110:0x01dd, B:112:0x01e1, B:113:0x01eb, B:115:0x01f1, B:116:0x0205, B:118:0x0213, B:120:0x0219, B:121:0x021c, B:124:0x0226, B:127:0x0233, B:90:0x017a, B:73:0x013e, B:61:0x0107, B:128:0x0236, B:131:0x0244, B:133:0x024c, B:135:0x0254, B:137:0x026d, B:139:0x028b, B:140:0x028f, B:142:0x02a3, B:144:0x02b8, B:145:0x02bc, B:146:0x02c2, B:148:0x02c6, B:152:0x02d2, B:154:0x02d6, B:155:0x02de, B:157:0x02e4, B:158:0x02f8, B:160:0x0300, B:164:0x0309, B:168:0x0313, B:169:0x0317, B:171:0x0322, B:175:0x0330, B:176:0x0338, B:178:0x0343, B:180:0x0347, B:182:0x034b, B:183:0x0353, B:185:0x0359, B:187:0x0369, B:188:0x0371, B:190:0x037d, B:192:0x038d, B:193:0x0391, B:195:0x039e, B:197:0x03ac, B:199:0x03b0, B:202:0x03bd, B:203:0x03cc, B:205:0x03d0, B:206:0x03d5, B:211:0x03e0, B:213:0x03e6, B:215:0x03ea, B:217:0x03f2, B:219:0x0408, B:221:0x040c, B:223:0x0419, B:224:0x0425, B:226:0x0429, B:228:0x0436, B:229:0x0440, B:231:0x0444, B:233:0x0451, B:234:0x045b, B:236:0x045f, B:237:0x0481, B:240:0x0487, B:244:0x0493, B:246:0x049c, B:247:0x04ae, B:249:0x04b2, B:252:0x04bc, B:253:0x04bf, B:255:0x04c5, B:256:0x04c7, B:258:0x04d4, B:259:0x04db, B:261:0x04e1, B:263:0x04ec, B:271:0x0504, B:275:0x051a, B:276:0x051e, B:270:0x04ff, B:277:0x0521, B:279:0x052d, B:281:0x0533, B:282:0x0538, B:218:0x03fe), top: B:287:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(org.json.JSONObject r16, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r17, com.bytedance.im.core.model.Message r18, X.C1724660us9 r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.utils.report.SendMsgResponse.LIZLLL(org.json.JSONObject, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent, com.bytedance.im.core.model.Message, X.0us9):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0561 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0432 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:346:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(final org.json.JSONObject r16, X.C1724660us9 r17, com.bytedance.im.core.model.Message r18, com.bytedance.im.core.model.Conversation r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.utils.report.SendMsgResponse.LJ(org.json.JSONObject, X.0us9, com.bytedance.im.core.model.Message, com.bytedance.im.core.model.Conversation):void");
    }
}
