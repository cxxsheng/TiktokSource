package com.ss.android.ugc.aweme.ai.voice;

import X.C1181120gjT;
import X.InterfaceC1214620hbV;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.speech.speechengine.SpeechEngine;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class ECSearchASRManager implements SpeechEngine.SpeechListener {
    public static final Lazy<ECSearchASRManager> LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS324S0000000_26.get$arr$(25));
    public SpeechEngine LIZ;
    public InterfaceC1214620hbV LIZIZ;

    public static JSONObject LIZ(byte[] bArr) {
        try {
            return new JSONObject(new String(bArr, Charsets.UTF_8));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ai.voi.ECSearchASRManager", "gasrres", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine.SpeechListener
    public final void onSpeechMessage(int i, byte[] bArr, int i2) {
        JSONObject jSONObjectLIZ;
        if (i != 1201) {
            if (i != 1204) {
                switch (i) {
                    case 1001:
                        C1181120gjT.LIZLLL("ECSearchASRManager", "引擎start");
                        InterfaceC1214620hbV interfaceC1214620hbV = this.LIZIZ;
                        if (interfaceC1214620hbV != null) {
                            interfaceC1214620hbV.LIZIZ();
                            break;
                        }
                        break;
                    case 1002:
                        C1181120gjT.LIZLLL("ECSearchASRManager", "引擎stop");
                        InterfaceC1214620hbV interfaceC1214620hbV2 = this.LIZIZ;
                        if (interfaceC1214620hbV2 != null) {
                            interfaceC1214620hbV2.LIZ();
                            break;
                        }
                        break;
                    case 1003:
                        if (bArr != null && i2 > 0) {
                            jSONObjectLIZ = LIZ(bArr);
                        } else {
                            jSONObjectLIZ = null;
                        }
                        InterfaceC1214620hbV interfaceC1214620hbV3 = this.LIZIZ;
                        if (interfaceC1214620hbV3 != null) {
                            interfaceC1214620hbV3.LIZJ(jSONObjectLIZ);
                            break;
                        }
                        break;
                }
                return;
            }
            if (bArr == null || i2 <= 0) {
                return;
            }
            JSONObject jSONObjectLIZ2 = LIZ(bArr);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("最终识别结果: ");
            sb.append(jSONObjectLIZ2);
            C1181120gjT.LIZLLL("ECSearchASRManager", StringBuilderCache.release(sb));
            InterfaceC1214620hbV interfaceC1214620hbV4 = this.LIZIZ;
            if (interfaceC1214620hbV4 == null) {
                return;
            }
            interfaceC1214620hbV4.LIZLLL(jSONObjectLIZ2);
            return;
        }
        if (bArr == null || i2 <= 0) {
            return;
        }
        JSONObject jSONObjectLIZ3 = LIZ(bArr);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("中间识别结果: ");
        sb2.append(jSONObjectLIZ3);
        C1181120gjT.LIZLLL("ECSearchASRManager", StringBuilderCache.release(sb2));
        InterfaceC1214620hbV interfaceC1214620hbV5 = this.LIZIZ;
        if (interfaceC1214620hbV5 == null) {
            return;
        }
        interfaceC1214620hbV5.LJ(jSONObjectLIZ3);
    }
}
