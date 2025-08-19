package com.ss.android.ugc.aweme.tools.infini.audioeffect.ui;

import X.C0SK6;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectManager;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniAudioEffectViewComponent$sceneActions$1$14 extends FunctionReferenceImpl implements Function1<Function0<? extends Unit>, Unit> {
    public InfiniAudioEffectViewComponent$sceneActions$1$14(Object obj) {
        super(1, obj, InfiniAudioEffectViewComponent.class, "buildFavoriteEffectList", "buildFavoriteEffectList(Lkotlin/jvm/functions/Function0;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0) {
        invoke2((Function0<Unit>) function0);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Function0<Unit> function0) {
        InfiniAudioEffectViewComponent infiniAudioEffectViewComponent = (InfiniAudioEffectViewComponent) this.receiver;
        infiniAudioEffectViewComponent.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Lazy<AudioEffectManager> lazy = AudioEffectManager.LIZ;
        AudioEffectManager audioEffectManagerLIZ = C0SK6.LIZ();
        InfiniAudioEffectViewComponent$buildFavoriteEffectList$1 infiniAudioEffectViewComponent$buildFavoriteEffectList$1 = new InfiniAudioEffectViewComponent$buildFavoriteEffectList$1(function0, infiniAudioEffectViewComponent, jElapsedRealtime);
        audioEffectManagerLIZ.getClass();
        AudioEffectManager.LIZIZ(infiniAudioEffectViewComponent$buildFavoriteEffectList$1);
    }
}
