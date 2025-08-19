package com.ss.android.ugc.aweme.shortvideo.cut.scene;

import androidx.lifecycle.LiveData;
import com.bytedance.jedi.arch.BaseJediViewModel;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.tools.RecordingSpeed;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CutVideoSpeedViewModel extends BaseJediViewModel<CutVideoSpeedState> {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(498));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(908));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(907));

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new CutVideoSpeedState(null, null);
    }

    public final void dl1(boolean z) {
        setState(new ALambdaS26S0010000_16(z, 23));
    }

    public final void cl1(RecordingSpeed value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ((LiveData) this.a.getValue()).setValue(value);
    }
}
