package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorTrackPanelComponent$sceneActions$1$11 extends FunctionReferenceImpl implements Function2<String, Boolean, Unit> {
    public ADVEditorTrackPanelComponent$sceneActions$1$11(Object obj) {
        super(2, obj, ADVEditorTrackPanelComponent.class, "onTrackClipEnd", "onTrackClipEnd(Ljava/lang/String;Z)V", 0);
    }

    public final void invoke(String str, boolean z) {
        ((ADVEditorTrackPanelComponent) this.receiver).W0(z);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Boolean bool) {
        invoke(str, bool.booleanValue());
        return Unit.INSTANCE;
    }
}
