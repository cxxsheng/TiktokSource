package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.onecard;

import X.C0FQE;
import X.C1723450uqC;
import X.C1754620veT;
import X.C1854550yFe;
import X.C20433414qf;
import X.C20464114vc;
import X.C397001Zl;
import X.C568800MCl;
import X.C580930Mjg;
import android.app.Activity;
import android.content.res.Resources;
import com.bytedance.bdp.app.onecard.card.CallHostMethodCallback;
import com.bytedance.bdp.app.onecard.card.CallHostMethodHandler;
import com.bytedance.commerce.base.serialize.SerializeUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.scene.Scene;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.ColorUnit;
import com.ss.android.ugc.aweme.im.abtest.RadiusUnit;
import com.ss.android.ugc.aweme.im.abtest.SettingsOneCardConfig;
import com.ss.android.ugc.aweme.im.abtest.ThemeColor;
import com.ss.android.ugc.aweme.im.abtest.ThemeRadius;
import com.ss.android.ugc.aweme.im.business.onecardpreviewpage.OneCardMethodStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class ImOneCardCallHostMethod implements CallHostMethodHandler {
    public final Message a;
    public final SessionInfo b;
    public final String c;
    public long d;

    public ImOneCardCallHostMethod(Message msg, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.a = msg;
        this.b = sessionInfo;
        this.c = "ImOneCardCallHostMethod";
    }

    public static void LIZ(Map.Entry entry, JSONObject jSONObject) throws JSONException, Resources.NotFoundException {
        String asString;
        ThemeRadius themeRadius;
        JsonElement jsonElement;
        JsonObject asJsonObject = ((JsonElement) entry.getValue()).getAsJsonObject();
        Object radius = null;
        if (asJsonObject != null && (jsonElement = asJsonObject.get("config_type")) != null) {
            asString = jsonElement.getAsString();
        } else {
            asString = null;
        }
        if (Intrinsics.areEqual(asString, "0")) {
            ThemeColor themeColor = (ThemeColor) GsonUtil.LJ(ThemeColor.class, C397001Zl.LIZ(((JsonElement) entry.getValue()).getAsJsonObject()));
            if (themeColor != null) {
                String str = (String) entry.getKey();
                ColorUnit colorUnit = themeColor.getColorUnit();
                if (colorUnit != null) {
                    radius = colorUnit.rgba();
                }
                jSONObject.put(str, radius);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(asString, ProfileManager.VERSION) || (themeRadius = (ThemeRadius) GsonUtil.LJ(ThemeRadius.class, C397001Zl.LIZ(((JsonElement) entry.getValue()).getAsJsonObject()))) == null) {
            return;
        }
        String str2 = (String) entry.getKey();
        RadiusUnit radiusUnit = themeRadius.getRadiusUnit();
        if (radiusUnit != null) {
            radius = radiusUnit.getRadius();
        }
        jSONObject.put(str2, radius);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.bdp.app.onecard.card.CallHostMethodHandler
    public final void callHostMethodAsync(Activity activity, String method, JSONObject jSONObject, CallHostMethodCallback callback) throws JSONException, Resources.NotFoundException {
        Pair pair;
        Object objValueOf;
        String string;
        JsonObject asJsonObject;
        JsonObject asJsonObject2;
        JsonObject asJsonObject3;
        String str;
        Member member;
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String str2 = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("callHostMethodAsync():method： ");
        sb.append(method);
        sb.append(" ,extra: ");
        sb.append(jSONObject);
        IMLog.i(str2, StringBuilderCache.release(sb));
        String str3 = "";
        String conversationId = null;
        switch (method.hashCode()) {
            case -1959889439:
                if (method.equals("aweme_getCurrentUserId")) {
                    C20464114vc.LIZ.getClass();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("uid", C0FQE.LIZ());
                    OneCardMethodStatus oneCardMethodStatus = OneCardMethodStatus.NORMAL;
                    Pair pair2 = new Pair(oneCardMethodStatus, jSONObject2);
                    if (pair2.getFirst() == oneCardMethodStatus) {
                        callback.onSuccess((JSONObject) pair2.getSecond());
                        break;
                    } else {
                        callback.LIZ(((OneCardMethodStatus) pair2.getFirst()).getStatusCode(), ((OneCardMethodStatus) pair2.getFirst()).getStatusMessage(), (JSONObject) pair2.getSecond());
                        break;
                    }
                }
                break;
            case -1659609500:
                if (method.equals("aweme_deleteMessage")) {
                    C20464114vc c20464114vc = C20464114vc.LIZ;
                    final Message msg = this.a;
                    c20464114vc.getClass();
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    C580930Mjg.LIZIZ(new Runnable() { // from class: X.0K4a
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Message message = msg;
                            C1736770vBg.LIZJ(message, message.isIndexLocal(), new IRequestListener<Message>() { // from class: X.0Jhy
                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                public final void onFailure(IMError iMError) {
                                }

                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                public final /* bridge */ /* synthetic */ void onSuccess(Message message2) {
                                }
                            });
                        }
                    });
                    OneCardMethodStatus oneCardMethodStatus2 = OneCardMethodStatus.NORMAL;
                    Pair pair3 = new Pair(oneCardMethodStatus2, null);
                    if (pair3.getFirst() == oneCardMethodStatus2) {
                        callback.onSuccess((JSONObject) pair3.getSecond());
                        break;
                    } else {
                        callback.LIZ(((OneCardMethodStatus) pair3.getFirst()).getStatusCode(), ((OneCardMethodStatus) pair3.getFirst()).getStatusMessage(), (JSONObject) pair3.getSecond());
                        break;
                    }
                }
                break;
            case -761563131:
                if (method.equals("aweme_getCurrentUserSecUid")) {
                    C20464114vc.LIZ.getClass();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("sec_uid", C568800MCl.LIZJ());
                    OneCardMethodStatus oneCardMethodStatus3 = OneCardMethodStatus.NORMAL;
                    Pair pair4 = new Pair(oneCardMethodStatus3, jSONObject3);
                    if (pair4.getFirst() == oneCardMethodStatus3) {
                        callback.onSuccess((JSONObject) pair4.getSecond());
                        break;
                    } else {
                        callback.LIZ(((OneCardMethodStatus) pair4.getFirst()).getStatusCode(), ((OneCardMethodStatus) pair4.getFirst()).getStatusMessage(), (JSONObject) pair4.getSecond());
                        break;
                    }
                }
                break;
            case -627636238:
                if (method.equals("aweme_getOneCardLogParams")) {
                    C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                    Message message = this.a;
                    if (message != null) {
                        conversationId = message.getConversationId();
                    }
                    Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
                    JSONObject jSONObject4 = new JSONObject();
                    int memberCount = 0;
                    if (conversationLJII != null && conversationLJII.isMember() && (member = conversationLJII.getMember()) != null && member.getRole() == GroupRole.OWNER.getValue()) {
                        str = "owner";
                    } else {
                        str = "member";
                    }
                    jSONObject4.put("show_to", str);
                    if (conversationLJII != null) {
                        memberCount = conversationLJII.getMemberCount();
                    }
                    jSONObject4.put("member_cnt", memberCount);
                    callback.onSuccess(jSONObject4);
                    break;
                }
                break;
            case -94060866:
                if (method.equals("aweme_getSkinMode")) {
                    C20464114vc.LIZ.getClass();
                    Pair pairLIZ = C20464114vc.LIZ();
                    if (pairLIZ.getFirst() == OneCardMethodStatus.NORMAL) {
                        callback.onSuccess((JSONObject) pairLIZ.getSecond());
                        break;
                    } else {
                        callback.LIZ(((OneCardMethodStatus) pairLIZ.getFirst()).getStatusCode(), ((OneCardMethodStatus) pairLIZ.getFirst()).getStatusMessage(), (JSONObject) pairLIZ.getSecond());
                        break;
                    }
                }
                break;
            case 83181130:
                if (method.equals("aweme_getTimestampStartBusiness")) {
                    C20464114vc c20464114vc2 = C20464114vc.LIZ;
                    long j = this.d;
                    c20464114vc2.getClass();
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("timestamp_start_business", j);
                    OneCardMethodStatus oneCardMethodStatus4 = OneCardMethodStatus.NORMAL;
                    Pair pair5 = new Pair(oneCardMethodStatus4, jSONObject5);
                    if (pair5.getFirst() == oneCardMethodStatus4) {
                        callback.onSuccess((JSONObject) pair5.getSecond());
                        break;
                    } else {
                        callback.LIZ(((OneCardMethodStatus) pair5.getFirst()).getStatusCode(), ((OneCardMethodStatus) pair5.getFirst()).getStatusMessage(), (JSONObject) pair5.getSecond());
                        break;
                    }
                }
                break;
            case 600602147:
                if (method.equals("aweme_sendImMessage")) {
                    C20464114vc c20464114vc3 = C20464114vc.LIZ;
                    ALambdaS925S0100000_41 aLambdaS925S0100000_41 = new ALambdaS925S0100000_41(callback, 38);
                    c20464114vc3.getClass();
                    C20464114vc.LIZIZ(aLambdaS925S0100000_41, jSONObject);
                    break;
                }
                break;
            case 1021681669:
                if (method.equals("aweme_getOneCardMessageUIConfig")) {
                    if (jSONObject != null && (string = JSONObjectProtectorUtils.getString(jSONObject, Scene.SCENE_SERVICE)) != null) {
                        JSONObject jSONObject6 = SettingsOneCardConfig.LIZJ.get(string);
                        if (jSONObject6 == null) {
                            Object value = SettingsOneCardConfig.LIZIZ.getValue();
                            if (value != null) {
                                jSONObject6 = new JSONObject();
                                JsonElement jsonTree = SerializeUtilKt.toJsonTree(value);
                                if (jsonTree != null) {
                                    asJsonObject = jsonTree.getAsJsonObject();
                                    if (asJsonObject != null) {
                                        asJsonObject2 = asJsonObject.getAsJsonObject(string);
                                        asJsonObject3 = asJsonObject.getAsJsonObject("base");
                                        if (asJsonObject2 != null && asJsonObject3 != null) {
                                            Set<Map.Entry<String, JsonElement>> setEntrySet = asJsonObject3.entrySet();
                                            if (setEntrySet != null) {
                                                Iterator<T> it = setEntrySet.iterator();
                                                while (it.hasNext()) {
                                                    Map.Entry entry = (Map.Entry) it.next();
                                                    Intrinsics.checkNotNull(entry);
                                                    LIZ(entry, jSONObject6);
                                                }
                                            }
                                            Set<Map.Entry<String, JsonElement>> setEntrySet2 = asJsonObject2.entrySet();
                                            if (setEntrySet2 != null) {
                                                Iterator<T> it2 = setEntrySet2.iterator();
                                                while (it2.hasNext()) {
                                                    Map.Entry entry2 = (Map.Entry) it2.next();
                                                    Intrinsics.checkNotNull(entry2);
                                                    LIZ(entry2, jSONObject6);
                                                }
                                            }
                                            String str4 = this.c;
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("generateUIConfig:");
                                            sb2.append(string);
                                            sb2.append(", rst:");
                                            sb2.append(jSONObject6);
                                            sb2.append(", thread: ");
                                            sb2.append(ThreadMethodProxy.currentThread());
                                            IMLog.i(str4, StringBuilderCache.release(sb2));
                                            SettingsOneCardConfig.LIZJ.put(string, jSONObject6);
                                        }
                                    }
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("rootJsonObject:");
                                    sb3.append(asJsonObject);
                                    sb3.append(", targetJSONObject:");
                                    sb3.append(asJsonObject2);
                                    sb3.append(", baseJSONObject:");
                                    sb3.append(asJsonObject3);
                                    IMLog.e("ImOneCardCallHostMethod", StringBuilderCache.release(sb3));
                                } else {
                                    asJsonObject = null;
                                }
                                asJsonObject2 = null;
                                asJsonObject3 = null;
                                StringBuilder sb32 = StringBuilderCache.get();
                                sb32.append("rootJsonObject:");
                                sb32.append(asJsonObject);
                                sb32.append(", targetJSONObject:");
                                sb32.append(asJsonObject2);
                                sb32.append(", baseJSONObject:");
                                sb32.append(asJsonObject3);
                                IMLog.e("ImOneCardCallHostMethod", StringBuilderCache.release(sb32));
                            } else {
                                IMLog.e(this.c, "SettingsOneCardConfig.CONFIG is null!");
                            }
                            callback.LIZ(100, "", null);
                            break;
                        }
                        callback.onSuccess(jSONObject6);
                        break;
                    } else {
                        IMLog.e(this.c, "getOneCardMessageUIConfig :extra is null!!!");
                        break;
                    }
                }
                break;
            case 1441861583:
                if (method.equals("aweme_getConversationInfo")) {
                    C20464114vc c20464114vc4 = C20464114vc.LIZ;
                    Message msg2 = this.a;
                    SessionInfo sessionInfo = this.b;
                    c20464114vc4.getClass();
                    Intrinsics.checkNotNullParameter(msg2, "msg");
                    String conversationId2 = msg2.getConversationId();
                    if (conversationId2 != null) {
                        JSONObject jSONObject7 = new JSONObject();
                        Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(conversationId2);
                        if (conversationLJII2 != null) {
                            jSONObject7.put("conversation_id", conversationId2);
                            jSONObject7.put("chat_type", conversationLJII2.getConversationType());
                            jSONObject7.put("group_create_type", ConversationExtKt.LJJJJ(conversationLJII2));
                            jSONObject7.put("from_uid", msg2.getSender());
                            long jLIZLLL = C568800MCl.LIZLLL();
                            if (!conversationLJII2.isSingleChat()) {
                                objValueOf = "";
                            } else {
                                if (jLIZLLL == msg2.getSender()) {
                                    jLIZLLL = C1754620veT.LJ(conversationLJII2.getConversationId());
                                }
                                objValueOf = Long.valueOf(jLIZLLL);
                            }
                            jSONObject7.put("private_type", C1854550yFe.LJJIIJZLJL(sessionInfo));
                            if (PlatformAbility.LIZIZ.getEnterprise().isEnterpriseVerified(C0FQE.LIZIZ())) {
                                str3 = "bluev";
                            }
                            jSONObject7.put("group_owner_type", str3);
                            jSONObject7.put("to_uid", objValueOf);
                            jSONObject7.put("is_sender", msg2.isSelf());
                            pair = new Pair(OneCardMethodStatus.NORMAL, jSONObject7);
                        } else {
                            IMLog.LIZJ("ONECARD_GET_CONVERSATION_INFO fail: no conversation");
                            pair = new Pair(OneCardMethodStatus.NO_CONVERSATION, null);
                        }
                    } else {
                        pair = new Pair(OneCardMethodStatus.MSG_HAS_NO_CONVERSATION, null);
                    }
                    if (pair.getFirst() == OneCardMethodStatus.NORMAL) {
                        callback.onSuccess((JSONObject) pair.getSecond());
                        break;
                    } else {
                        callback.LIZ(((OneCardMethodStatus) pair.getFirst()).getStatusCode(), ((OneCardMethodStatus) pair.getFirst()).getStatusMessage(), (JSONObject) pair.getSecond());
                        break;
                    }
                }
                break;
        }
    }
}
