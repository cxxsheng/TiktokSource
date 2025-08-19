package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.C722920SHf;
import X.C723910SLa;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS68S1000000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorTrackPanelComponent$sceneActions$1$6 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public ADVEditorTrackPanelComponent$sceneActions$1$6(Object obj) {
        super(1, obj, ADVEditorTrackPanelComponent.class, "onFingerScrollStopAccessibility", "onFingerScrollStopAccessibility(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ADVEditorTrackPanelComponent aDVEditorTrackPanelComponent = (ADVEditorTrackPanelComponent) this.receiver;
        C723910SLa c723910SLa = (C723910SLa) C722920SHf.LJIILIIL(aDVEditorTrackPanelComponent.I0().f40(), "panel_bounce_event");
        if (c723910SLa != null && c723910SLa.LIZ) {
            String string = ((Context) aDVEditorTrackPanelComponent.e.getValue(aDVEditorTrackPanelComponent, ADVEditorTrackPanelComponent.D[3])).getString(R.string.__res_0x7f110356, Float.valueOf(r1.getPlayer().LJ() / 1000));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            aDVEditorTrackPanelComponent.setState(new ALambdaS68S1000000_17(string, 6));
            return;
        }
        aDVEditorTrackPanelComponent.setState(AFLambdaS373S0000000_17.get$arr$(132));
    }
}
