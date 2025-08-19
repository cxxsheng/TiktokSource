package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.crop;

import X.C767620Tx7;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class UnifyEditorCropPanelComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function2<Integer, C767620Tx7, Unit> {
    public UnifyEditorCropPanelComponent$sceneActions$1$1(Object obj) {
        super(2, obj, UnifyEditorCropPanelComponent.class, "onCropRatioItemSelected", "onCropRatioItemSelected(ILcom/ss/android/ugc/aweme/tools/infini/unifyeditor/panel/editpanel/crop/IUnifyCropRatioItem;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, C767620Tx7 c767620Tx7) {
        invoke(num.intValue(), c767620Tx7);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, C767620Tx7 p1) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        UnifyEditorCropPanelComponent unifyEditorCropPanelComponent = (UnifyEditorCropPanelComponent) this.receiver;
        unifyEditorCropPanelComponent.A0().ik1(p1);
        unifyEditorCropPanelComponent.setState(new ALambdaS902S0100000_18(p1, 842));
    }
}
