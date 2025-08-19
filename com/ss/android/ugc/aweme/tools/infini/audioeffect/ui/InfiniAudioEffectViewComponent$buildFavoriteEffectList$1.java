package com.ss.android.ugc.aweme.tools.infini.audioeffect.ui;

import X.C0SKA;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS60S0200100_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniAudioEffectViewComponent$buildFavoriteEffectList$1 implements C0SKA {
    public final /* synthetic */ Function0<Unit> LIZ;
    public final /* synthetic */ InfiniAudioEffectViewComponent LIZIZ;
    public final /* synthetic */ long LIZJ;

    @Override // X.C0SKA
    public final void onFail(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0SKA
    public final void onSuccess(List<? extends Effect> favoriteList) {
        Intrinsics.checkNotNullParameter(favoriteList, "favoriteList");
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS60S0200100_17(this.LIZIZ, (InfiniAudioEffectViewComponent) this.LIZJ, (long) favoriteList, (List<? extends Effect>) 2));
        Function0<Unit> function0 = this.LIZ;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public InfiniAudioEffectViewComponent$buildFavoriteEffectList$1(Function0<Unit> function0, InfiniAudioEffectViewComponent infiniAudioEffectViewComponent, long j) {
        this.LIZ = function0;
        this.LIZIZ = infiniAudioEffectViewComponent;
        this.LIZJ = j;
    }
}
