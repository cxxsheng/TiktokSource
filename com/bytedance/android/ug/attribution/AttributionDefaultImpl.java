package com.bytedance.android.ug.attribution;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AttributionDefaultImpl implements AttributionService {
    public static volatile AttributionDefaultImpl LIZ;

    public static AttributionDefaultImpl LIZJ() {
        if (LIZ == null) {
            synchronized (AttributionDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new AttributionDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.ug.attribution.AttributionService
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.ug.attribution.AttributionService
    public final void LIZIZ() {
    }
}
