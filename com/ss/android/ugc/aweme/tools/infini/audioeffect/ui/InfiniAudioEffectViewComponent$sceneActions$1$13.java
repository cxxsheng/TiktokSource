package com.ss.android.ugc.aweme.tools.infini.audioeffect.ui;

import X.C0GU1;
import X.C0SK6;
import X.C0SK7;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectManager;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniAudioEffectViewComponent$sceneActions$1$13 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniAudioEffectViewComponent$sceneActions$1$13(Object obj) {
        super(0, obj, InfiniAudioEffectViewComponent.class, "buildCategoryEffectList", "buildCategoryEffectList()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniAudioEffectViewComponent infiniAudioEffectViewComponent = (InfiniAudioEffectViewComponent) this.receiver;
        infiniAudioEffectViewComponent.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        infiniAudioEffectViewComponent.setState(AFLambdaS373S0000000_17.get$arr$(134));
        Lazy<AudioEffectManager> lazy = AudioEffectManager.LIZ;
        AudioEffectManager audioEffectManagerLIZ = C0SK6.LIZ();
        InfiniAudioEffectViewComponent$buildCategoryEffectList$2 infiniAudioEffectViewComponent$buildCategoryEffectList$2 = new InfiniAudioEffectViewComponent$buildCategoryEffectList$2(infiniAudioEffectViewComponent, jElapsedRealtime);
        audioEffectManagerLIZ.getClass();
        C0GU1 c0gu1LIZIZ = C0SK6.LIZIZ();
        if (c0gu1LIZIZ != null) {
            c0gu1LIZIZ.LJJJIL(new C0SK7(infiniAudioEffectViewComponent$buildCategoryEffectList$2), "voicechanger", false, false);
        }
    }
}
