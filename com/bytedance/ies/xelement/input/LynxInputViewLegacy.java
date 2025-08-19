package com.bytedance.ies.xelement.input;

import com.lynx.tasm.LynxError;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.featurecount.LynxFeatureCounter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class LynxInputViewLegacy extends LynxInputView {
    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void initialize() {
        super.initialize();
        LynxFeatureCounter.count(76, this.mContext.getInstanceId());
        LynxError lynxError = new LynxError(220101, "A deprecated <input> is created!", "Please use <x-input> instead.", "error");
        lynxError.setLogBoxOnly(true);
        getLynxContext().handleLynxError(lynxError);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxInputViewLegacy(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
