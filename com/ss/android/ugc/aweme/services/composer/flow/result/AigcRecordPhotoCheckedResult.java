package com.ss.android.ugc.aweme.services.composer.flow.result;

import com.ss.android.ugc.aweme.aigc.model.AICreationCheckResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcRecordPhotoCheckedResult implements IFlowResult {
    public final List<AICreationCheckResult> result;

    public final List<AICreationCheckResult> getResult() {
        return this.result;
    }

    public AigcRecordPhotoCheckedResult(List<AICreationCheckResult> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.result = result;
    }
}
