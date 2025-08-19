package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorTrackPanelComponent$sceneActions$1$8 extends FunctionReferenceImpl implements Function2<String, Map<String, ? extends String>, Unit> {
    public ADVEditorTrackPanelComponent$sceneActions$1$8(Object obj) {
        super(2, obj, ADVEditorTrackPanelComponent.class, "sendMob", "sendMob(Ljava/lang/String;Ljava/util/Map;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends String> map) {
        invoke2(str, (Map<String, String>) map);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, Map<String, String> p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ADVEditorTrackPanelComponent aDVEditorTrackPanelComponent = (ADVEditorTrackPanelComponent) this.receiver;
        aDVEditorTrackPanelComponent.getClass();
        CreativeMonitorExperiment.LJII(p0, new ALambdaS490S0200000_17(aDVEditorTrackPanelComponent, (ADVEditorTrackPanelComponent) p1, (Map<String, String>) 129));
    }
}
