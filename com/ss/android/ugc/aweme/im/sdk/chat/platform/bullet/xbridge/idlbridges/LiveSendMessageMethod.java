package com.ss.android.ugc.aweme.im.sdk.chat.platform.bullet.xbridge.idlbridges;

import X.AbstractC1412830mlC;
import X.C0FF8;
import X.C1723450uqC;
import X.C1728540uyP;
import X.C1754620veT;
import X.C1835810xlQ;
import X.C1837530xoC;
import X.C553401yz;
import android.app.Activity;
import android.os.Bundle;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.business.chat.platform.bullet.xbridge.idlbridges.CheckExtra;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.bullet.xbridge.idl.LiveSendMessageResultModel;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class LiveSendMessageMethod extends AbstractC1412830mlC<C1837530xoC, LiveSendMessageResultModel> {
    public long a;

    public LiveSendMessageMethod() {
        PlatformAbility.LIZIZ.getApplication().getApplicationContext();
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext callContext) {
        C1837530xoC params = (C1837530xoC) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        this.a = System.currentTimeMillis();
        String strLJIIIIZZ = params.LJIIIIZZ();
        if (strLJIIIIZZ == null) {
            strLJIIIIZZ = "";
        }
        LJIIIIZZ(strLJIIIIZZ, params);
    }

    public final void LJIIIIZZ(String str, final C1837530xoC c1837530xoC) {
        Map map;
        Map map2;
        final String strLIZ = c1837530xoC.LIZ();
        final String strLJIIJ = c1837530xoC.LJIIJ();
        Integer numLJ = c1837530xoC.LJ();
        if (numLJ == null) {
            finishWithFailure(new Throwable("null msgType"));
            return;
        }
        final Integer numLJIIIZ = c1837530xoC.LJIIIZ();
        if (numLJIIIZ == null) {
            finishWithFailure(new Throwable("null targetType"));
            return;
        }
        JsonObject jsonObjectLIZIZ = c1837530xoC.LIZIZ();
        Boolean boolLJFF = c1837530xoC.LJFF();
        Boolean bool = Boolean.TRUE;
        final boolean zAreEqual = Intrinsics.areEqual(boolLJFF, bool);
        final String strLJII = c1837530xoC.LJII();
        final boolean zAreEqual2 = Intrinsics.areEqual(c1837530xoC.LJI(), bool);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (c1837530xoC.LIZJ() != null && (map2 = (Map) GsonUtil.LIZ(c1837530xoC.LIZJ(), Map.class)) != null) {
            for (Map.Entry entry : map2.entrySet()) {
                linkedHashMap.put(String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
            }
        }
        linkedHashMap.put("a:jsb_source", str);
        if (c1837530xoC.LIZLLL() != null && (map = (Map) GsonUtil.LIZ(c1837530xoC.LIZLLL(), Map.class)) != null) {
            for (Map.Entry entry2 : map.entrySet()) {
                linkedHashMap2.put(String.valueOf(entry2.getKey()), String.valueOf(entry2.getValue()));
            }
        }
        IMInternalProxy.get().getMessageService().LJ(numLJIIIZ.intValue(), strLJIIJ, strLJII, strLIZ, numLJ.intValue(), String.valueOf(jsonObjectLIZIZ), linkedHashMap, linkedHashMap2, new Function1<C1835810xlQ, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.platform.bullet.xbridge.idlbridges.LiveSendMessageMethod$doSendMsg$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1835810xlQ c1835810xlQ) {
                String strLIZJ;
                C1835810xlQ c1835810xlQ2 = c1835810xlQ;
                int checkCode = 0;
                if (c1835810xlQ2 != null) {
                    IMModuleTag iMModuleTag = IMModuleTag.SendMsg;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("jsb error:");
                    sb.append(c1835810xlQ2);
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    if (zAreEqual) {
                        CheckExtra checkExtra = (CheckExtra) GsonUtil.LIZ(c1835810xlQ2.LJ, CheckExtra.class);
                        LiveSendMessageMethod liveSendMessageMethod = this;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("errorCode = ");
                        if (checkExtra != null) {
                            checkCode = checkExtra.getCheckCode();
                        }
                        sb2.append(checkCode);
                        sb2.append(", error = ");
                        sb2.append(c1835810xlQ2);
                        liveSendMessageMethod.finishWithFailure(new Throwable(StringBuilderCache.release(sb2)));
                    } else {
                        this.finishWithFailure(new Throwable(c1835810xlQ2.toString()));
                    }
                    C553401yz.LIZ(1, "sendMessage", System.currentTimeMillis() - this.a, String.valueOf(c1837530xoC), String.valueOf(c1835810xlQ2), null);
                } else {
                    if (zAreEqual2) {
                        Activity activityLIZ = C1728540uyP.LIZ();
                        Integer num = numLJIIIZ;
                        if (num != null && num.intValue() == 1) {
                            C0FF8 c0ff8 = new C0FF8();
                            String str2 = strLJIIJ;
                            UserRequestParam userRequestParam = c0ff8.LIZ;
                            userRequestParam.LIZ = str2;
                            userRequestParam.LIZIZ = strLJII;
                            UserRequestParam userRequestParam2 = c0ff8.LIZ;
                            userRequestParam2.LJ = "SendImMethodMethod-handle-1";
                            IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS892S0100000_8(activityLIZ, 229));
                        } else {
                            Conversation conversationLJII = C1723450uqC.LIZ().LJII(strLIZ);
                            if (conversationLJII != null) {
                                IMConversation iMConversationLLLF = ConversationExtKt.LLLF(conversationLJII);
                                Bundle bundle = new Bundle();
                                bundle.putString("enter_from", "SendImMessageMethod");
                                IMInternalProxy.get().getShareService().LJJLJ(activityLIZ, CollectionsKt__CollectionsJVMKt.listOf(iMConversationLLLF), null, bundle, null);
                            }
                        }
                    }
                    String str3 = strLJIIJ;
                    if (str3 != null && str3.length() != 0) {
                        strLIZJ = C1754620veT.LIZJ(strLJIIJ);
                    } else {
                        strLIZJ = strLIZ;
                    }
                    LiveSendMessageResultModel liveSendMessageResultModel = new LiveSendMessageResultModel();
                    liveSendMessageResultModel.LIZ(strLIZJ);
                    liveSendMessageResultModel.LIZJ("success");
                    liveSendMessageResultModel.LIZIZ(LiveSendMessageResultModel.Code.Success);
                    this.finishWithResult(liveSendMessageResultModel);
                    C553401yz.LIZ(0, "sendMessage", System.currentTimeMillis() - this.a, String.valueOf(c1837530xoC), String.valueOf(c1835810xlQ2), null);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
