package com.ss.android.ugc.aweme.effect;

import X.C0S1H;
import X.C0S1J;
import X.C713310Rri;
import X.C714970RuO;
import X.C715290Ruu;
import X.C908020Zcz;
import X.InterfaceC716300RwX;
import X.InterfaceC741440Svz;
import android.graphics.Bitmap;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EffectDataConfig implements InterfaceC741440Svz {
    public final FragmentActivity LIZ;
    public final Lazy LIZIZ;
    public final MutableLiveData<Boolean> LIZJ;

    @Override // X.InterfaceC741440Svz
    public final MutableLiveData<Boolean> ii() {
        return this.LIZJ;
    }

    public final InterfaceC716300RwX LIZ() {
        return (InterfaceC716300RwX) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC741440Svz
    public final MutableLiveData<Boolean> Sh() {
        return LIZ().Sh();
    }

    @Override // X.InterfaceC741440Svz
    public final ArrayList<EffectPointModel> ci() {
        return LIZ().ci();
    }

    @Override // X.InterfaceC741440Svz
    public final C0S1J<C714970RuO> ei() {
        return LIZ().sg1();
    }

    @Override // X.InterfaceC741440Svz
    public final LiveData<Boolean> fi() {
        return LIZ().pQ0();
    }

    @Override // X.InterfaceC741440Svz
    public final MutableLiveData<Bitmap> getFirstFrameBitmap() {
        return LIZ().getFirstFrameBitmap();
    }

    @Override // X.InterfaceC741440Svz
    public final MutableLiveData<C715290Ruu> getPreviewControl() {
        return LIZ().Z31();
    }

    @Override // X.InterfaceC741440Svz
    public final MutableLiveData<Integer> getTrackType() {
        return LIZ().Oz();
    }

    @Override // X.InterfaceC741440Svz
    public final LiveData<C0S1H> gi() {
        return LIZ().Ll();
    }

    @Override // X.InterfaceC741440Svz
    public final C908020Zcz<C713310Rri> hi() {
        return LIZ().s20();
    }

    @Override // X.InterfaceC741440Svz
    public final LiveData<C714970RuO> n4() {
        return LIZ().n4();
    }

    @Override // X.InterfaceC741440Svz
    public final void di(VEVolumeChangeOp veVolumeChangeOp) {
        Intrinsics.checkNotNullParameter(veVolumeChangeOp, "veVolumeChangeOp");
        LIZ().XL0(veVolumeChangeOp);
    }

    public EffectDataConfig(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS848S0100000_17(this, 105));
        this.LIZJ = new MutableLiveData<>();
    }
}
