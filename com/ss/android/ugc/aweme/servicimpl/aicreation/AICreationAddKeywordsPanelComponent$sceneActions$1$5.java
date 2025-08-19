package com.ss.android.ugc.aweme.servicimpl.aicreation;

import X.C421000GVz;
import X.C421110GWk;
import com.bytedance.als.ui.UIStateComponent;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class AICreationAddKeywordsPanelComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function0<Boolean> {
    public AICreationAddKeywordsPanelComponent$sceneActions$1$5(Object obj) {
        super(0, obj, AICreationAddKeywordsPanelComponent.class, "isEditingMode", "isEditingMode()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z;
        List<C421110GWk> list = ((C421000GVz) ((UIStateComponent) this.receiver).getState()).LIZIZ;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(!z);
    }
}
