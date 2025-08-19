package com.ss.ugc.effectplatform.task;

import X.C2316701FfV;
import X.C2317341FgX;
import X.C2318031Fhe;
import X.InterfaceC2315181Fd3;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class WriteUpdateTagTask extends BaseTask {
    public final EffectConfig LJIIIZ;
    public final String LJIIJ;
    public final C2316701FfV<String, String> LJIIJJI;

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LJFF() {
        LJIIIIZZ(new ALambdaS881S0100000_50(this, 492));
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LIZLLL() {
        String strConvertObjToJson;
        InterfaceC2315181Fd3 interfaceC2315181Fd3;
        HashMap map = new HashMap();
        C2316701FfV<String, String> c2316701FfV = this.LJIIJJI;
        if (c2316701FfV != null) {
            map.putAll(c2316701FfV);
        }
        try {
            IJsonConverter iJsonConverter = this.LJIIIZ.LJIJJLI;
            if (iJsonConverter != null && (strConvertObjToJson = iJsonConverter.LIZ.convertObjToJson(map)) != null && (interfaceC2315181Fd3 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(this.LJIIIZ.LJJIII)) != null) {
                interfaceC2315181Fd3.save("updatetime", strConvertObjToJson);
            }
            LJIIIIZZ(new ALambdaS881S0100000_50(this, 493));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.eff1.ta.WriteUpdateTagTask", "exe", "java/lang/Exception", ProfileManager.VERSION);
            LJIIIIZZ(new ALambdaS575S0200000_50(this, new ExceptionResult(e), NitaOptAB.OPEN_ALL));
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            String strValueOf = String.valueOf(e);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZIZ("WriteUpdateTagTask", strValueOf, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WriteUpdateTagTask(EffectConfig effectConfig, String mTaskId, C2316701FfV<String, String> c2316701FfV) {
        super(mTaskId, null);
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(mTaskId, "mTaskId");
        this.LJIIIZ = effectConfig;
        this.LJIIJ = mTaskId;
        this.LJIIJJI = c2316701FfV;
    }
}
