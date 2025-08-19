package com.ss.android.ugc.aweme.im.service.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("im_once_view_text_experiment")
/* loaded from: classes.dex */
public final class IMSendOnceViewTextExperiment {
    public static final IMSendOnceViewTextExperiment INSTANCE = new IMSendOnceViewTextExperiment();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMSendOnceViewTextExperiment$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.im.service.experiment.IMSendOnceViewTextExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "im_once_view_text_experiment", 31744, "仅看一次");
        }
    });

    public final String getValue() {
        return (String) LIZ.getValue();
    }
}
