package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorTrackPanelComponent$sceneActions$1$9 extends FunctionReferenceImpl implements Function5<String, Boolean, Integer, Integer, Integer, Unit> {
    public ADVEditorTrackPanelComponent$sceneActions$1$9(Object obj) {
        super(5, obj, ADVEditorTrackPanelComponent.class, "onTrackClipping", "onTrackClipping(Ljava/lang/String;ZIII)V", 0);
    }

    public final void invoke(String p0, boolean z, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((ADVEditorTrackPanelComponent) this.receiver).Z0(i, i2, i3, p0, z);
    }

    @Override // kotlin.jvm.functions.Function5
    public /* bridge */ /* synthetic */ Unit invoke(String str, Boolean bool, Integer num, Integer num2, Integer num3) {
        invoke(str, bool.booleanValue(), num.intValue(), num2.intValue(), num3.intValue());
        return Unit.INSTANCE;
    }
}
