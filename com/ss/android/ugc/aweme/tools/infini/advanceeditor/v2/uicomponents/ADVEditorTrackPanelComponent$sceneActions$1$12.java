package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.C0SOB;
import com.ss.ugc.android.editor.track.widget.ScrollState;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorTrackPanelComponent$sceneActions$1$12 extends FunctionReferenceImpl implements Function3<ScrollState, Integer, Integer, Unit> {
    public ADVEditorTrackPanelComponent$sceneActions$1$12(Object obj) {
        super(3, obj, ADVEditorTrackPanelComponent.class, "scrollStateListener", "scrollStateListener(Lcom/ss/ugc/android/editor/track/widget/ScrollState;II)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ScrollState scrollState, Integer num, Integer num2) {
        invoke(scrollState, num.intValue(), num2.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ScrollState p0, int i, int i2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ADVEditorTrackPanelComponent aDVEditorTrackPanelComponent = (ADVEditorTrackPanelComponent) this.receiver;
        aDVEditorTrackPanelComponent.getClass();
        if (p0 != ScrollState.SETTLING && p0 != ScrollState.DRAGGING) {
            if (p0 == ScrollState.IDLE) {
                ((C0SOB) aDVEditorTrackPanelComponent.c.getValue(aDVEditorTrackPanelComponent, ADVEditorTrackPanelComponent.D[1])).ZR0("ae_timeline_seek");
                return;
            }
            return;
        }
        ((C0SOB) aDVEditorTrackPanelComponent.c.getValue(aDVEditorTrackPanelComponent, ADVEditorTrackPanelComponent.D[1])).eT0("ae_timeline_seek");
    }
}
