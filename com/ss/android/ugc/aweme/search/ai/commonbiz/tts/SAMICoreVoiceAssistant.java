package com.ss.android.ugc.aweme.search.ai.commonbiz.tts;

import X.C1200500hEj;
import X.C1210540hUv;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.memoryx.StringBuilderCache;
import com.mammon.speechsdk.SAMICore;
import com.mammon.speechsdk.SAMICoreCallBackListener;
import com.mammon.speechsdk.enums.SAMICoreDataType;
import com.mammon.speechsdk.enums.SAMICoreIdentify;
import com.mammon.speechsdk.enums.SAMICorePropertyId;
import com.mammon.speechsdk.enums.SAMICoreTokenType;
import com.mammon.speechsdk.structures.SAMICoreProperty;
import com.mammon.speechsdk.structures.SAMICoreVoiceAssistantContextCreateParameter;
import com.mammon.speechsdk.structures.SAMICoreVoiceAssistantPropertyParameter;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS139S0110000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SAMICoreVoiceAssistant {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final C1210540hUv LIZ;
    public final SAMICore LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public JSONObject LJ;
    public boolean LJFF;
    public boolean LJI;
    public long LJII;

    public final void LIZ() {
        if (this.LIZJ == null) {
            return;
        }
        SAMICoreVoiceAssistantPropertyParameter sAMICoreVoiceAssistantPropertyParameter = new SAMICoreVoiceAssistantPropertyParameter();
        sAMICoreVoiceAssistantPropertyParameter.taskId = this.LIZJ;
        SAMICoreProperty sAMICoreProperty = new SAMICoreProperty();
        sAMICoreProperty.id = SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant_Cancel_Session;
        sAMICoreProperty.type = SAMICoreDataType.SAMICoreDataType_Voice_Assistant_Property_Param;
        sAMICoreProperty.dataObjectArray = new SAMICoreVoiceAssistantPropertyParameter[]{sAMICoreVoiceAssistantPropertyParameter};
        sAMICoreProperty.dataArrayLen = 1;
        this.LIZJ = null;
        int iSAMICoreSetProperty = this.LIZIZ.SAMICoreSetProperty(SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant, sAMICoreProperty);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("发送cancelSession 记录的当前taskId：");
        sb.append(this.LIZLLL);
        sb.append(" 发送的结果：");
        sb.append(iSAMICoreSetProperty);
        C1200500hEj.LIZIZ("VoiceAssistant", StringBuilderCache.release(sb));
        if (iSAMICoreSetProperty != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("VoiceAssistant");
            sb2.append(" send CancelSession failed ret:");
            sb2.append(iSAMICoreSetProperty);
            sb2.append(" 记录的taskId:");
            sb2.append(this.LIZLLL);
            C1200500hEj.LIZLLL(StringBuilderCache.release(sb2));
        }
    }

    public final void LIZIZ() {
        SAMICoreVoiceAssistantContextCreateParameter sAMICoreVoiceAssistantContextCreateParameter = new SAMICoreVoiceAssistantContextCreateParameter();
        sAMICoreVoiceAssistantContextCreateParameter.url = "wss://sami.bytedance.com/internal/api/v1/ws";
        sAMICoreVoiceAssistantContextCreateParameter.appKey = "EQNIjWgcj6CzjSQ1";
        sAMICoreVoiceAssistantContextCreateParameter.tokenType = SAMICoreTokenType.TOKEN_TO_C_D;
        HashMap map = new HashMap();
        map.put("passport-auth", "session");
        map.put("sdk-version", AccountProxyService.get().getSDKVersion());
        map.put("x-tt-token", TTTokenManager.LJFF());
        LocalTestApi localTestApi = (LocalTestApi) ServiceManager.get().getService(LocalTestApi.class);
        if (localTestApi != null && localTestApi.enablePpe()) {
            map.put("x-use-ppe", ProfileManager.VERSION);
            map.put("x-tt-env", localTestApi.getPpeLane());
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        sAMICoreVoiceAssistantContextCreateParameter.header = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        sAMICoreVoiceAssistantContextCreateParameter.connectTimeout = 10000;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoiceAssistant");
        sb.append(" createSamiHandler");
        C1200500hEj.LIZ(StringBuilderCache.release(sb));
        int iSAMICoreCreateHandleByIdentify = this.LIZIZ.SAMICoreCreateHandleByIdentify(SAMICoreIdentify.SAMICoreIdentify_Voice_Assistant_Online, sAMICoreVoiceAssistantContextCreateParameter);
        if (iSAMICoreCreateHandleByIdentify != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("VoiceAssistant");
            sb2.append(" create handle failed ret:");
            sb2.append(iSAMICoreCreateHandleByIdentify);
            C1200500hEj.LIZLLL(StringBuilderCache.release(sb2));
        }
        SAMICoreProperty sAMICoreProperty = new SAMICoreProperty();
        sAMICoreProperty.id = SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant_Start_Ws_Connect;
        SAMICoreDataType sAMICoreDataType = SAMICoreDataType.SAMICoreDataType_Null;
        sAMICoreProperty.type = sAMICoreDataType;
        SAMICore sAMICore = this.LIZIZ;
        SAMICorePropertyId sAMICorePropertyId = SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant;
        int iSAMICoreSetProperty = sAMICore.SAMICoreSetProperty(sAMICorePropertyId, sAMICoreProperty);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("VoiceAssistant");
        sb3.append(" connectToNetwork");
        C1200500hEj.LIZ(StringBuilderCache.release(sb3));
        if (iSAMICoreSetProperty != 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("VoiceAssistant");
            sb4.append(" start WebSocket connect failed ret:");
            sb4.append(iSAMICoreSetProperty);
            C1200500hEj.LIZLLL(StringBuilderCache.release(sb4));
        }
        SAMICoreProperty sAMICoreProperty2 = new SAMICoreProperty();
        sAMICoreProperty2.id = SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant_Start_Task;
        sAMICoreProperty2.type = sAMICoreDataType;
        int iSAMICoreSetProperty2 = this.LIZIZ.SAMICoreSetProperty(sAMICorePropertyId, sAMICoreProperty2);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("VoiceAssistant");
        sb5.append(" startTask");
        C1200500hEj.LIZ(StringBuilderCache.release(sb5));
        if (iSAMICoreSetProperty2 != 0) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("VoiceAssistant");
            sb6.append(" send StartTask failed ret:");
            sb6.append(iSAMICoreSetProperty2);
            C1200500hEj.LIZLLL(StringBuilderCache.release(sb6));
        }
    }

    public SAMICoreVoiceAssistant(C1210540hUv audioTrackManager) {
        Intrinsics.checkNotNullParameter(audioTrackManager, "audioTrackManager");
        this.LIZ = audioTrackManager;
        SAMICoreCallBackListener sAMICoreCallBackListener = new SAMICoreCallBackListener() { // from class: X.0hOu
            /* JADX WARN: Removed duplicated region for block: B:131:0x028e  */
            @Override // com.mammon.speechsdk.SAMICoreCallBackListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onMessageReceived(com.mammon.speechsdk.enums.SAMICoreCallBackEventType r20, com.mammon.speechsdk.structures.SAMICoreBlock r21) {
                /*
                    Method dump skipped, instructions count: 870
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1206810hOu.onMessageReceived(com.mammon.speechsdk.enums.SAMICoreCallBackEventType, com.mammon.speechsdk.structures.SAMICoreBlock):void");
            }
        };
        SAMICore sAMICore = new SAMICore();
        sAMICore.setListener(sAMICoreCallBackListener);
        this.LIZIZ = sAMICore;
    }

    public final void LIZJ(boolean z) {
        final ALambdaS139S0110000_26 aLambdaS139S0110000_26 = new ALambdaS139S0110000_26(this, z, 4);
        if (z) {
            ThreadPlus.submitRunnable(new Runnable() { // from class: X.0Jc0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    aLambdaS139S0110000_26.invoke();
                }
            });
        } else {
            aLambdaS139S0110000_26.invoke();
        }
    }
}
