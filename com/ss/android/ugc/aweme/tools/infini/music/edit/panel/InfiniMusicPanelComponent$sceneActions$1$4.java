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
public /* synthetic */ class InfiniMusicPanelComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public InfiniMusicPanelComponent$sceneActions$1$4(Object obj) {
        super(1, obj, InfiniMusicPanelComponent.class, "onMusicCutVisibleChange", "onMusicCutVisibleChange(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        InfiniMusicPanelComponent infiniMusicPanelComponent = (InfiniMusicPanelComponent) this.receiver;
        if (z) {
            infiniMusicPanelComponent.getClass();
            infiniMusicPanelComponent.K = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new InfiniMusicPanelComponent$startWaveProgress$1(infiniMusicPanelComponent, null), 3, null);
        } else {
            Job job = infiniMusicPanelComponent.K;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            infiniMusicPanelComponent.withState(new ALambdaS901S0100000_17(infiniMusicPanelComponent, 575));
        }
    }
}
