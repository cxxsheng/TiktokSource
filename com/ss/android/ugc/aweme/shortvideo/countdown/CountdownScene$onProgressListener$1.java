package com.ss.android.ugc.aweme.shortvideo.countdown;

import X.C1473905j4;
import X.C1FT3;
import X.InterfaceC1780500wKD;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.widget.VolumeTapsView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS94S0201000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes47.dex */
public final class CountdownScene$onProgressListener$1 implements InterfaceC1780500wKD {
    public int LIZ;
    public final Lazy LIZIZ;
    public final /* synthetic */ CountdownScene LIZJ;

    @Override // X.InterfaceC1780500wKD
    public final void LIZ(int i) {
        CountdownScene countdownScene = this.LIZJ;
        countdownScene.withState(countdownScene.viewModel, new ALambdaS94S0201000_50(this, countdownScene, i, 6));
    }

    public CountdownScene$onProgressListener$1(CountdownScene countdownScene) {
        this.LIZJ = countdownScene;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(countdownScene, 261));
    }

    @Override // X.InterfaceC1780500wKD
    public final void LIZIZ(final int i, final int i2) {
        final CountdownScene countdownScene = this.LIZJ;
        countdownScene.withState(countdownScene.viewModel, new Function1<CountdownState, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.countdown.CountdownScene$onProgressListener$1$onUp$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CountdownState countdownState) {
                C1FT3 c1ft3;
                CountdownState state = countdownState;
                Intrinsics.checkNotNullParameter(state, "state");
                if (!countdownScene.getEnableCountdownSupportMusicLoop() && (c1ft3 = countdownScene.onClickRecordListener) != null) {
                    c1ft3.LIZ(i, i2, state.getMusicPath());
                }
                countdownScene.translateViews(i2, state.getStartTime(), state.getMaxDuration());
                countdownScene.mobAdjustCountdownShootTime(MathKt__MathJVMKt.roundToInt((i2 - state.getStartTime()) / 100.0f) / 10.0f);
                return Unit.INSTANCE;
            }
        });
        VolumeTapsView volumeTapsView = this.LIZJ.volumeTapsView;
        VolumeTapsView volumeTapsView2 = null;
        if (volumeTapsView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
            volumeTapsView = null;
        }
        CountdownScene countdownScene2 = this.LIZJ;
        Object[] objArr = new Object[1];
        VolumeTapsView volumeTapsView3 = countdownScene2.volumeTapsView;
        if (volumeTapsView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
        } else {
            volumeTapsView2 = volumeTapsView3;
        }
        objArr[0] = Float.valueOf(volumeTapsView2.getStopPosition() / 1000.0f);
        C1473905j4.LIZ(volumeTapsView, countdownScene2.getString(R.string.__res_0x7f111f43, objArr));
        this.LIZ = 0;
    }
}
