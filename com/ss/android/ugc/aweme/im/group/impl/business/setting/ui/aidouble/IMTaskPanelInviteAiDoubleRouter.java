package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble;

import X.C0MPL;
import X.C16ET;
import X.C1723450uqC;
import X.C1726060uuP;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class IMTaskPanelInviteAiDoubleRouter implements IRouteAction {
    public static final C0MPL Companion = new Object() { // from class: X.0MPL
    };

    private final String getStringSafely(JSONObject jSONObject, String str) {
        try {
            String string = JSONObjectProtectorUtils.getString(jSONObject, str);
            Intrinsics.checkNotNull(string);
            return string;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.aid.imt2", "gstrsaf1", "org/json/JSONException", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        long jLongValue;
        String string;
        Integer numValueOf;
        String stringSafely;
        String stringSafely2;
        String str2;
        String conversationId;
        String conversationId2;
        Long longOrNull;
        IMModuleTag iMModuleTag = IMModuleTag.MANGO_AI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open IMTaskPanelInviteAiDoubleRouter, url=");
        sb.append(str);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (context == null) {
            IMLog2.LIZJ(iMModuleTag, "IMTaskPanelInviteAiDoubleRouter context is null");
            return Boolean.FALSE;
        }
        if (bundle != null) {
            String string2 = bundle.getString("bot_uid");
            if (string2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(string2)) != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = bundle.getLong("bot_uid");
            }
        } else {
            jLongValue = 0;
        }
        String str3 = "";
        if (bundle == null || (string = bundle.getString("creator_sec_uid")) == null) {
            string = "";
        }
        if (bundle != null) {
            String string3 = bundle.getString("type");
            if (string3 == null || (numValueOf = StringsKt__StringNumberConversionsKt.toIntOrNull(string3)) == null) {
                numValueOf = Integer.valueOf(bundle.getInt("type"));
            }
            String string4 = bundle.getString("conversation_id");
            if (string4 != null && string4.length() != 0 && jLongValue != 0) {
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(string4);
                String string5 = bundle.getString("source");
                if (string5 == null) {
                    string5 = "";
                }
                String string6 = bundle.getString(MiPushMessage.KEY_CONTENT);
                if (string6 == null) {
                    string6 = "";
                }
                String string7 = bundle.getString("task_info");
                if (string7 == null || !StringExtKt.isNotNullOrEmpty(string7)) {
                    stringSafely = "";
                    stringSafely2 = "";
                    str2 = "";
                } else {
                    JSONObject jSONObject = new JSONObject(string7);
                    stringSafely2 = getStringSafely(jSONObject, "task_token");
                    String stringSafely3 = getStringSafely(jSONObject, "task_id");
                    stringSafely = getStringSafely(jSONObject, "task_group");
                    str2 = "";
                    str3 = stringSafely3;
                }
                String string8 = bundle.getString("enter_from");
                if (string8 == null) {
                    string8 = str2;
                }
                String string9 = bundle.getString("enter_method");
                if (string9 == null) {
                    string9 = str2;
                }
                if (numValueOf != null) {
                    if (numValueOf.intValue() != 0 && numValueOf.intValue() != 2) {
                        if (numValueOf.intValue() == 1) {
                            if (conversationLJII != null && (conversationId2 = conversationLJII.getConversationId()) != null) {
                                str2 = conversationId2;
                            }
                            openIncentiveGroupTask(str2, jLongValue, string, string5, numValueOf.intValue(), string6, string8, string9);
                        }
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("botId = ");
                        sb2.append(jLongValue);
                        sb2.append(" in group! jump to incentive invite! type = ");
                        sb2.append(numValueOf);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                        if (conversationLJII != null && (conversationId = conversationLJII.getConversationId()) != null) {
                            str2 = conversationId;
                        }
                        int iIntValue = numValueOf.intValue();
                        HashMap map = new HashMap();
                        map.put("task_token", stringSafely2);
                        map.put("task_id", str3);
                        map.put("task_group", stringSafely);
                        jumpToInviteAIDoubleDialog(str2, jLongValue, string, string5, iIntValue, string8, string9, map, null);
                    }
                }
                return Boolean.TRUE;
            }
        }
        IMLog2.LIZJ(IMModuleTag.GROUP_AI, "IMTaskPanelInviteAiDoubleRouter conversationId is null or botId is null");
        return Boolean.FALSE;
    }

    private final void openIncentiveGroupTask(String str, long j, String str2, String str3, int i, String str4, String str5, String str6) {
        if (ConversationExtKt.LJLJJLL(j, C1723450uqC.LIZ().LJII(str))) {
            IMModuleTag iMModuleTag = IMModuleTag.MANGO_AI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("botId = ");
            sb.append(j);
            sb.append(" in group! jump to input~");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            AIDoubleManageUtils.LJIIIIZZ(String.valueOf(j), str4, str, str3);
            return;
        }
        IMModuleTag iMModuleTag2 = IMModuleTag.MANGO_AI;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("botId = ");
        sb2.append(j);
        sb2.append(" not in group! jump to invite panel");
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        jumpToInviteAIDoubleDialog(str, j, str2, str3, i, str5, str6, null, str4);
    }

    private final void jumpToInviteAIDoubleDialog(String str, long j, String str2, String str3, int i, String str4, String str5, Map<String, String> map, String str6) {
        int i2;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        if (i != 0) {
            i2 = 2;
            if (i != 1) {
                if (i != 2) {
                    i2 = -1;
                } else {
                    i2 = 1;
                }
            }
        } else {
            i2 = 3;
        }
        C16ET c16etLIZ = C1726060uuP.LIZ("aweme://im/aidouble_profile", "ai_double_detail");
        c16etLIZ.LJFF = "smart_router";
        c16etLIZ.LIZJ.putExtra("bot_uid", String.valueOf(j));
        c16etLIZ.LIZJ.putExtra("creator_sec_uid", str2);
        c16etLIZ.LIZJ.putExtra("type", String.valueOf(i2));
        c16etLIZ.LIZJ.putExtra("conversation_id", str);
        c16etLIZ.LIZJ.putExtra("source", str3);
        c16etLIZ.LIZJ.putExtra("enter_from", str4);
        c16etLIZ.LIZJ.putExtra("enter_method", str5);
        String str12 = null;
        if (map != null) {
            str7 = map.get("task_token");
        } else {
            str7 = null;
        }
        if (StringExtKt.isNotNullOrEmpty(str7)) {
            if (map != null) {
                str11 = map.get("task_token");
            } else {
                str11 = null;
            }
            c16etLIZ.LJ("task_token", str11);
        }
        if (map != null) {
            str8 = map.get("task_id");
        } else {
            str8 = null;
        }
        if (StringExtKt.isNotNullOrEmpty(str8)) {
            if (map != null) {
                str10 = map.get("task_id");
            } else {
                str10 = null;
            }
            c16etLIZ.LJ("task_id", str10);
        }
        if (map != null) {
            str9 = map.get("task_group");
        } else {
            str9 = null;
        }
        if (StringExtKt.isNotNullOrEmpty(str9)) {
            if (map != null) {
                str12 = map.get("task_group");
            }
            c16etLIZ.LJ("task_group", str12);
        }
        if (StringExtKt.isNotNullOrEmpty(str6)) {
            c16etLIZ.LJ(MiPushMessage.KEY_CONTENT, str6);
        }
        c16etLIZ.LIZIZ();
    }
}
