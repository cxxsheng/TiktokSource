package com.ss.ugc.effectplatform.task;

import X.C2317341FgX;
import X.InterfaceC2315181Fd3;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ReadUpdateTagTask extends BaseTask {
    public final EffectConfig LJIIIZ;
    public final String LJIIJ;

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LJFF() {
        LJIIIIZZ(new ALambdaS881S0100000_50(this, 491));
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LIZLLL() {
        String strQueryToValue;
        HashMap map;
        InterfaceC2315181Fd3 interfaceC2315181Fd3 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(this.LJIIIZ.LJJIII);
        if (interfaceC2315181Fd3 != null && (strQueryToValue = interfaceC2315181Fd3.queryToValue("updatetime")) != null) {
            try {
                IJsonConverter iJsonConverter = this.LJIIIZ.LJIJJLI;
                if (iJsonConverter != null && (map = (HashMap) iJsonConverter.LIZ.convertJsonToObj(strQueryToValue, HashMap.class)) != null) {
                    LJIIIIZZ(new ALambdaS575S0200000_50(this, (ReadUpdateTagTask) map, (HashMap<String, String>) 126));
                    return;
                } else {
                    LJIIIIZZ(new ALambdaS575S0200000_50(this, new ExceptionResult(new IllegalStateException("local file destroy")), 125));
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.eff1.ta.ReadUpdateTagTask", "exe", "java/lang/Exception", ProfileManager.VERSION);
                LJIIIIZZ(new ALambdaS575S0200000_50(this, new ExceptionResult(e), 125));
                return;
            }
        }
        LJIIIIZZ(new ALambdaS575S0200000_50(this, new ExceptionResult(10009), 125));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReadUpdateTagTask(EffectConfig effectConfig, String taskId) {
        super(taskId, null);
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        this.LJIIIZ = effectConfig;
        this.LJIIJ = taskId;
    }
}
