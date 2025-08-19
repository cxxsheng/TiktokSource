package com.ss.android.ugc.aweme.servicimpl.aicreation;

import X.C458570Hro;
import X.C458600Hrr;
import com.bytedance.iac.iacGen.api.IaCCreativeTools;
import com.ss.android.ugc.aweme.servicimpl.aicreation.base.BaseAICreationActivity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class AICreationAssignUIModelServiceDefaultImpl implements AICreationAssignUIModeService {
    public static volatile AICreationAssignUIModelServiceDefaultImpl LIZ;

    public static AICreationAssignUIModelServiceDefaultImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (AICreationAssignUIModelServiceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new AICreationAssignUIModelServiceDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationAssignUIModeService
    public final C458600Hrr LIZ(BaseAICreationActivity activity, int i, int i2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (IaCCreativeTools.get().getIntegration_control().getTools_plugin().getInternal()) {
            return new C458600Hrr(activity, i, i2);
        }
        return new C458570Hro(activity, i, i2);
    }
}
