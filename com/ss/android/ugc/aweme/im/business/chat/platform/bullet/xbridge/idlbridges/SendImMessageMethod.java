package com.ss.android.ugc.aweme.im.business.chat.platform.bullet.xbridge.idlbridges;

import X.AbstractC1565830qjy;
import X.C0FF8;
import X.C1565820qjx;
import X.C1723450uqC;
import X.C1728540uyP;
import X.C1754620veT;
import X.C1835810xlQ;
import X.C553401yz;
import X.InterfaceC1565850qk0;
import android.app.Activity;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class SendImMessageMethod extends AbstractC1565830qjy {
    public long a;

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "sendMessage";
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendImMessageMethod(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        PlatformAbility.LIZIZ.getApplication().getApplicationContext();
    }

    @Override // X.AbstractC1565830qjy
    public final void LIZIZ(JSONObject params, C1565820qjx iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        this.a = System.currentTimeMillis();
        String strOptString = params.optString("source");
        Intrinsics.checkNotNull(strOptString);
        LIZJ(strOptString, params, iReturn);
    }

    public final void LIZJ(String str, final JSONObject jSONObject, final InterfaceC1565850qk0 interfaceC1565850qk0) {
        Map mapEmptyMap;
        final String strOptString = jSONObject.optString("cid");
        final String strOptString2 = jSONObject.optString("uid");
        int iOptInt = jSONObject.optInt("msg_type");
        final int iOptInt2 = jSONObject.optInt("type");
        String strOptString3 = jSONObject.optString(MiPushMessage.KEY_CONTENT);
        final boolean zOptBoolean = jSONObject.optBoolean("need_error_code");
        final String strOptString4 = jSONObject.optString("sec_uid");
        final boolean zOptBoolean2 = jSONObject.optBoolean("need_snack_bar");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ext");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                linkedHashMap.put(next, jSONObjectOptJSONObject.optString(next));
            }
        }
        String strOptString5 = jSONObject.optString("ext");
        Intrinsics.checkNotNull(strOptString5);
        if (strOptString5.length() > 0) {
            try {
                mapEmptyMap = (Map) new Gson().fromJson(strOptString5, new TypeToken<Map<String, ? extends String>>() { // from class: X.088Z
                }.getType());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.pla.bul.xb.idl.sen27", "dosenms", "java/lang/Exception", ProfileManager.VERSION);
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            Intrinsics.checkNotNull(mapEmptyMap);
            linkedHashMap.putAll(mapEmptyMap);
        }
        linkedHashMap.put("a:jsb_source", str);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("mobs");
        if (jSONObjectOptJSONObject2 != null) {
            Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                linkedHashMap2.put(next2, jSONObjectOptJSONObject2.optString(next2));
            }
        }
        IMInternalProxy.get().getMessageService().LJ(iOptInt2, strOptString2, strOptString4, strOptString, iOptInt, strOptString3, linkedHashMap, linkedHashMap2, new Function1<C1835810xlQ, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.platform.bullet.xbridge.idlbridges.SendImMessageMethod$doSendMsg$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1835810xlQ c1835810xlQ) throws JSONException {
                String strLIZJ;
                C1835810xlQ c1835810xlQ2 = c1835810xlQ;
                int checkCode = 0;
                if (c1835810xlQ2 != null) {
                    IMModuleTag iMModuleTag = IMModuleTag.SendMsg;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("jsb error:");
                    sb.append(c1835810xlQ2);
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    if (zOptBoolean) {
                        CheckExtra checkExtra = (CheckExtra) GsonUtil.LIZ(c1835810xlQ2.LJ, CheckExtra.class);
                        InterfaceC1565850qk0 interfaceC1565850qk02 = interfaceC1565850qk0;
                        if (checkExtra != null) {
                            checkCode = checkExtra.getCheckCode();
                        }
                        interfaceC1565850qk02.onFailed(checkCode, c1835810xlQ2.toString());
                    } else {
                        interfaceC1565850qk0.onFailed(0, c1835810xlQ2.toString());
                    }
                    C553401yz.LIZ(1, "sendMessage", System.currentTimeMillis() - this.a, String.valueOf(jSONObject), String.valueOf(c1835810xlQ2), null);
                } else {
                    if (zOptBoolean2) {
                        Activity activityLIZ = C1728540uyP.LIZ();
                        if (iOptInt2 == 1) {
                            C0FF8 c0ff8 = new C0FF8();
                            String str2 = strOptString2;
                            UserRequestParam userRequestParam = c0ff8.LIZ;
                            userRequestParam.LIZ = str2;
                            userRequestParam.LIZIZ = strOptString4;
                            UserRequestParam userRequestParam2 = c0ff8.LIZ;
                            userRequestParam2.LJ = "SendImMethodMethod-handle-1";
                            IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS892S0100000_8(activityLIZ, 185));
                        } else {
                            Conversation conversationLJII = C1723450uqC.LIZ().LJII(strOptString);
                            if (conversationLJII != null) {
                                IMConversation iMConversationLLLF = ConversationExtKt.LLLF(conversationLJII);
                                Bundle bundle = new Bundle();
                                bundle.putString("enter_from", "SendImMessageMethod");
                                IMInternalProxy.get().getShareService().LJJLJ(activityLIZ, CollectionsKt__CollectionsJVMKt.listOf(iMConversationLLLF), null, bundle, null);
                            }
                        }
                    }
                    String str3 = strOptString2;
                    if (str3 != null && str3.length() != 0) {
                        strLIZJ = C1754620veT.LIZJ(strOptString2);
                    } else {
                        strLIZJ = strOptString;
                    }
                    InterfaceC1565850qk0 interfaceC1565850qk03 = interfaceC1565850qk0;
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("code", 1);
                        jSONObject2.put("data", "success");
                        jSONObject2.put("cid", strLIZJ);
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.pla.bul.xb.idl.SendImMessageMethod$doSendMsg$5", "inv1", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    interfaceC1565850qk03.onRawSuccess(jSONObject2);
                    C553401yz.LIZ(0, "sendMessage", System.currentTimeMillis() - this.a, String.valueOf(jSONObject), String.valueOf(c1835810xlQ2), null);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
