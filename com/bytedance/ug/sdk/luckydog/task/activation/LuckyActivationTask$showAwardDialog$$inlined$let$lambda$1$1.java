package com.bytedance.ug.sdk.luckydog.task.activation;

import X.AnonymousClass1502;
import X.C05NM;
import com.bytedance.ug.sdk.luckydog.api.task.activation.LuckyActivationState;
import com.bytedance.ug.sdk.luckydog.task.pendant.UIExtKt;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import org.json.JSONException;

/* loaded from: classes37.dex */
public final class LuckyActivationTask$showAwardDialog$$inlined$let$lambda$1$1 implements C05NM {
    public final /* synthetic */ ALambdaS566S0200000_41 LIZ;

    @Override // X.C05NM
    public final void LIZ() {
    }

    @Override // X.C05NM
    public final void LIZIZ() throws JSONException {
        ((LuckyActivationTask) this.LIZ.l1).LJIIZILJ();
        ((LuckyActivationTask) this.LIZ.l1).LJIJJ(LuckyActivationState.REWARD_FINISH);
        ((LuckyActivationTask) this.LIZ.l1).LJIL(false);
        AnonymousClass1502.LIZ.onActivationPopupOrPendantClickEvent(((LuckyActivationTask) this.LIZ.l1).LJIIJJI("reward_pop", "close"));
    }

    @Override // X.C05NM
    public final void onOpen() throws JSONException {
        ((LuckyActivationTask) this.LIZ.l1).LJIIZILJ();
        UIExtKt.ensureMainThread(new ALambdaS872S0100000_41(this, NitaOptAB.OPEN_ALL));
        ((LuckyActivationTask) this.LIZ.l1).LJIJJ(LuckyActivationState.REWARD_FINISH);
        ((LuckyActivationTask) this.LIZ.l1).LJIL(false);
        AnonymousClass1502.LIZ.onActivationPopupOrPendantClickEvent(((LuckyActivationTask) this.LIZ.l1).LJIIJJI("reward_pop", "main_button"));
    }

    public LuckyActivationTask$showAwardDialog$$inlined$let$lambda$1$1(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        this.LIZ = aLambdaS566S0200000_41;
    }
}
