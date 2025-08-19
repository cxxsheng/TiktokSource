package com.ss.android.ugc.aweme.dpf.scenario;

import X.AbstractC1268480j0N;
import Y.AConsumerS114S0100000_27;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxViewClient;
import io.reactivex.Observable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS911S0100000_27;

/* loaded from: classes21.dex */
public final class LynxScenario extends AbstractC1268480j0N {
    public final String a = "LynxScenario";
    public boolean b;
    public int c;

    @Override // X.InterfaceC1268310j06
    public final String name() {
        return this.a;
    }

    public LynxScenario() {
        LynxEnv.inst().addLynxViewClient(new LynxViewClient() { // from class: com.ss.android.ugc.aweme.dpf.scenario.LynxScenario.1
            @Override // com.lynx.tasm.LynxViewClient
            public final void onDestroy() {
                super.onDestroy();
                LynxScenario lynxScenario = LynxScenario.this;
                int i = lynxScenario.c - 1;
                lynxScenario.c = i;
                if (i == 0) {
                    lynxScenario.LJJJIL().LJ("on_lynx_page_all_destroy", null);
                    LynxScenario lynxScenario2 = LynxScenario.this;
                    lynxScenario2.onEvent(lynxScenario2.a, 0, "onLynxPageAllDestroy", null);
                }
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onPageStart(String str) {
                super.onPageStart(str);
                LynxScenario lynxScenario = LynxScenario.this;
                lynxScenario.c++;
                if (lynxScenario.b) {
                    return;
                }
                Observable.just(1).delay(((Number) LynxPageStartBoostDuration.LIZ.getValue()).longValue(), TimeUnit.MILLISECONDS).subscribe(new AConsumerS114S0100000_27((Function1) new ALambdaS911S0100000_27(LynxScenario.this, 32), 34));
                LynxScenario lynxScenario2 = LynxScenario.this;
                lynxScenario2.b = true;
                lynxScenario2.LJJJIL().LJ("on_lynx_page_start_boost", null);
            }
        });
    }
}
