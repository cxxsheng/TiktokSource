package com.ss.android.ugc.aweme.tools.infini.audioeffect.ui;

import X.C0SK9;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS35S0300100_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniAudioEffectViewComponent$buildCategoryEffectList$2 implements C0SK9 {
    public final /* synthetic */ InfiniAudioEffectViewComponent LIZ;
    public final /* synthetic */ long LIZIZ;

    @Override // X.C0SK9
    public final void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ.setState(AFLambdaS373S0000000_17.get$arr$(135));
    }

    public InfiniAudioEffectViewComponent$buildCategoryEffectList$2(InfiniAudioEffectViewComponent infiniAudioEffectViewComponent, long j) {
        this.LIZ = infiniAudioEffectViewComponent;
        this.LIZIZ = j;
    }

    @Override // X.C0SK9
    public final void LIZ(List<? extends EffectCategoryResponse> list, List<? extends Effect> list2) {
        if (list != null && !list.isEmpty() && list2 != null && !list2.isEmpty()) {
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS35S0300100_17(this.LIZ, (InfiniAudioEffectViewComponent) this.LIZIZ, (long) list2, (List<? extends Effect>) list, (List<? extends EffectCategoryResponse>) 0));
        } else {
            LIZIZ("catagory is empty");
        }
    }
}
