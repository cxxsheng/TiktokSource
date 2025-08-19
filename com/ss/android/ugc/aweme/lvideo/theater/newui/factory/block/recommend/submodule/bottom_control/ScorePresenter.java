package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.bottom_control;

import X.C09FV;
import X.C2383509Fm;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.exp.LVTheaterLargeFontAdaptationExp;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes45.dex */
public final class ScorePresenter extends C09FV {
    public final DuxTextView b0() {
        return (DuxTextView) getQuery().find(R.id.sru).viewNullable();
    }

    public final DuxTextView c0() {
        return (DuxTextView) getQuery().find(R.id.wxg).viewNullable();
    }

    @Override // X.C09FV
    public final void Y(C2383509Fm model) {
        StateFlow<Boolean> stateFlow;
        Intrinsics.checkNotNullParameter(model, "model");
        HolderRootVM holderRootVMU = U();
        if (holderRootVMU != null) {
            stateFlow = holderRootVMU.f;
        } else {
            stateFlow = null;
        }
        Z(stateFlow, new ScorePresenter$onBindInner$1(this, null));
        if (LVTheaterLargeFontAdaptationExp.LIZ()) {
            DuxTextView duxTextViewC0 = c0();
            if (duxTextViewC0 != null) {
                duxTextViewC0.setTextSize(2, 17.0f);
            }
            DuxTextView duxTextViewB0 = b0();
            if (duxTextViewB0 != null) {
                duxTextViewB0.setTextSize(2, 12.0f);
            }
        }
    }
}
