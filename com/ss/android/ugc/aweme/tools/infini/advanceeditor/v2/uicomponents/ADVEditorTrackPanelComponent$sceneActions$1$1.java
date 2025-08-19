package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import com.ss.ugc.android.editor.track.TrackPanel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorTrackPanelComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function1<TrackPanel, Unit> {
    public ADVEditorTrackPanelComponent$sceneActions$1$1(Object obj) {
        super(1, obj, ADVEditorTrackPanelComponent.class, "registerToEditorPlayground", "registerToEditorPlayground(Lcom/ss/ugc/android/editor/track/TrackPanel;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(TrackPanel trackPanel) {
        invoke2(trackPanel);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(TrackPanel p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((ADVEditorTrackPanelComponent) this.receiver).I0().TB0(p0);
    }
}
