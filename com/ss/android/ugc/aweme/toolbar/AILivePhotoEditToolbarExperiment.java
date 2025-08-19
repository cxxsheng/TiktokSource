package com.ss.android.ugc.aweme.toolbar;

import X.InterfaceC696350RDa;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("ai_live_photo_edit_toolbar_experiment")
/* loaded from: classes11.dex */
public final class AILivePhotoEditToolbarExperiment implements InterfaceC696350RDa {
    public static final AILivePhotoEditToolbarExperiment LIZ = new AILivePhotoEditToolbarExperiment();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(496));

    public static boolean LIZIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC696350RDa
    public final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "ai_live_photo_edit_toolbar_experiment", 31744, false);
    }
}
