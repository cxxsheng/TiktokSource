package com.ss.android.ugc.aweme.goldbooster.taskpage;

import X.C039G;
import X.C0O4K;
import X.C1109750esM;
import X.InterfaceC1121660fBZ;
import android.app.Activity;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.ug.expore.BackTaskServiceImpl;
import com.example.ug.explore.api.IBackTaskService;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.dylite_assistant.DyTriggerGuideType;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class MPFCommonTaskPageComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(1);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFCommonTaskPageComponent";
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            CallResult callResult = callScope.getCallResult();
            IBackTaskService iBackTaskServiceLIZJ = BackTaskServiceImpl.LIZJ();
            iBackTaskServiceLIZJ.LIZ(new C1109750esM());
            iBackTaskServiceLIZJ.LIZ(new InterfaceC1121660fBZ() { // from class: X.0epf
                public String LIZ = "";

                @Override // X.InterfaceC1121660fBZ
                public final String getKey() {
                    return "DyCoinPendantGuideBackTask";
                }

                @Override // X.InterfaceC1121660fBZ
                public final int getPriority() {
                    return 3;
                }

                @Override // X.InterfaceC1121660fBZ
                public final boolean shouldShow() {
                    return C1107940epR.LIZIZ.containsTriggerGuideType(DyTriggerGuideType.BACK_APP_DETAIN.getType());
                }

                @Override // X.InterfaceC1121660fBZ
                public final void LIZ(Activity context, C1121670fBa c1121670fBa) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    ALog.i("DyCoinPendantGuideBackTask", "try show pendant guide");
                    C1107940epR c1107940epR = C1107940epR.LIZIZ;
                    ALambdaS909S0100000_25 aLambdaS909S0100000_25 = new ALambdaS909S0100000_25(c1121670fBa, 115);
                    ALambdaS909S0100000_25 aLambdaS909S0100000_252 = new ALambdaS909S0100000_25(c1121670fBa, 116);
                    if (this.LIZ.length() == 0) {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("trigger_guide_type", DyTriggerGuideType.BACK_APP_DETAIN.getType());
                        String string = jsonObject.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        this.LIZ = string;
                    }
                    c1107940epR.doRequest(aLambdaS909S0100000_25, aLambdaS909S0100000_252, this.LIZ);
                }
            });
            ?? r2 = Unit.INSTANCE;
            callResult.value = r2;
            callScope.setHasMatched(true);
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = r2;
            }
            callScope.getCallResult();
            LuckyBirdServiceImpl.LIZ().init(1);
        }
    }
}
