package com.ss.android.ugc.aweme.tools.infini.voiceclone;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniVoiceCloneComponent$sceneActions$1$15 extends FunctionReferenceImpl implements Function0<List<Float>> {
    public InfiniVoiceCloneComponent$sceneActions$1$15(Object obj) {
        super(0, obj, InfiniVoiceCloneComponent.class, "getVoiceVolumeData", "getVoiceVolumeData()Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final List<Float> invoke() {
        InfiniVoiceCloneComponent infiniVoiceCloneComponent = (InfiniVoiceCloneComponent) this.receiver;
        infiniVoiceCloneComponent.getClass();
        ArrayList arrayList = new ArrayList(infiniVoiceCloneComponent.f13602t);
        ((ArrayList) infiniVoiceCloneComponent.f13602t).clear();
        return arrayList;
    }
}
