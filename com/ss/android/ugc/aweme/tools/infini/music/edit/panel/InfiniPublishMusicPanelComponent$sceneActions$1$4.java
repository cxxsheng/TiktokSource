package com.ss.android.ugc.aweme.tools.infini.music.edit.panel;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniPublishMusicPanelComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public InfiniPublishMusicPanelComponent$sceneActions$1$4(Object obj) {
        super(1, obj, InfiniPublishMusicPanelComponent.class, "onMusicCutVisibleChange", "onMusicCutVisibleChange(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        InfiniPublishMusicPanelComponent infiniPublishMusicPanelComponent = (InfiniPublishMusicPanelComponent) this.receiver;
        if (z) {
            infiniPublishMusicPanelComponent.getClass();
            infiniPublishMusicPanelComponent.s = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new InfiniPublishMusicPanelComponent$startWaveProgress$1(infiniPublishMusicPanelComponent, null), 3, null);
        } else {
            Job job = infiniPublishMusicPanelComponent.s;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            infiniPublishMusicPanelComponent.withState(new ALambdaS901S0100000_17(infiniPublishMusicPanelComponent, 616));
        }
    }
}
