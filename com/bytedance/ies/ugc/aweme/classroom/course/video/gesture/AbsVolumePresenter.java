package com.bytedance.ies.ugc.aweme.classroom.course.video.gesture;

import X.AbstractC843410Ww4;
import android.media.AudioManager;
import androidx.lifecycle.ViewModelLazy;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes14.dex */
public abstract class AbsVolumePresenter extends AbstractC843410Ww4 {

    /* renamed from: m, reason: collision with root package name */
    public final ViewModelLazy f7612m = new ViewModelLazy(Reflection.getOrCreateKotlinClass(VideoPlayerPhysicalParametersViewModel.class), new ALambdaS851S0100000_20((QPresenter) this, 202), AFLambdaS318S0000000_20.get$arr$(85), 0);
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 86));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 87));

    public final int w0() {
        return ((Number) this.o.getValue()).intValue();
    }

    public final VideoPlayerPhysicalParametersViewModel x0() {
        return (VideoPlayerPhysicalParametersViewModel) this.f7612m.getValue();
    }

    public final int v0() {
        AudioManager audioManager = (AudioManager) this.n.getValue();
        if (audioManager == null) {
            return 0;
        }
        return Math.min(w0(), Math.max(GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 3), 0));
    }
}
