package com.ss.android.ugc.aweme.adjust;

import X.C1776250wDM;
import X.C1G59;
import X.C693740R2z;
import X.InterfaceC383470Ety;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.images.ImageAdjustInfo;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS6S2101000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ImageAdjustViewModel extends JediViewModel<ImageAdjustState> implements InterfaceC383470Ety {
    public final void hide() {
        setState(AFLambdaS373S0000000_17.get$arr$(2));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new ImageAdjustState(new C693740R2z(), null, null, null, null, null, null, new Pair(Float.valueOf(0.0f), Float.valueOf(0.0f)));
    }

    public final void Yk1(Pair<Float, Float> layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        setState(new ALambdaS901S0100000_17(layoutParams, (Pair<Float, Float>) 12));
    }

    public final void Zk1(int i, String creationId, ImageAdjustInfo adjustInfo, String currentEditPath) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(currentEditPath, "currentEditPath");
        Intrinsics.checkNotNullParameter(adjustInfo, "adjustInfo");
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageAdjust: panel open creationId:");
        sb.append(creationId);
        sb.append(", currentIndex:");
        sb.append(i);
        sb.append(", currentEditPath:");
        sb.append(currentEditPath);
        sb.append(", adjustInfo:");
        sb.append(adjustInfo);
        C1G59.LJIILIIL(c1776250wDM, StringBuilderCache.release(sb));
        setState(new ALambdaS6S2101000_17(i, currentEditPath, adjustInfo, creationId, 0));
    }
}
