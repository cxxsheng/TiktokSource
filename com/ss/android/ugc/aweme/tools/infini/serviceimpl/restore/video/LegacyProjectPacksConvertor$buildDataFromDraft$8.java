package com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore.video;

import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAudioEffectData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.KMutableProperty0;

/* loaded from: classes11.dex */
public final /* synthetic */ class LegacyProjectPacksConvertor$buildDataFromDraft$8 extends FunctionReferenceImpl implements Function1<InfiniAudioEffectData, Unit> {
    public LegacyProjectPacksConvertor$buildDataFromDraft$8(Object obj) {
        super(1, obj, KMutableProperty0.class, "set", "set(Ljava/lang/Object;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InfiniAudioEffectData infiniAudioEffectData) {
        invoke2(infiniAudioEffectData);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InfiniAudioEffectData infiniAudioEffectData) {
        ((KMutableProperty0) this.receiver).set(infiniAudioEffectData);
    }
}
