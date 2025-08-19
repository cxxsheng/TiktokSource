package com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore;

import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class LegacyShareStoryDraftRestorer$processRestore$5 extends FunctionReferenceImpl implements Function1<InfiniAudioModel, Unit> {
    public LegacyShareStoryDraftRestorer$processRestore$5(Object obj) {
        super(1, obj, InfiniProjectData.class, "syncAudioData", "syncAudioData(Lcom/ss/android/ugc/aweme/shortvideo/infini/music/InfiniAudioModel;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InfiniAudioModel infiniAudioModel) {
        invoke2(infiniAudioModel);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InfiniAudioModel infiniAudioModel) {
        ((InfiniProjectData) this.receiver).syncAudioData(infiniAudioModel);
    }
}
