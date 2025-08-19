package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.C711600Rox;
import X.InterfaceC744940T3x;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorFullScreenComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public ADVEditorFullScreenComponent$sceneActions$1$1(Object obj) {
        super(0, obj, ADVEditorFullScreenComponent.class, "onClickFullScreen", "onClickFullScreen()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ADVEditorFullScreenComponent aDVEditorFullScreenComponent = (ADVEditorFullScreenComponent) this.receiver;
        NLEEditorContext nLEEditorContextF40 = aDVEditorFullScreenComponent.t0().f40();
        InterfaceC744940T3x editModel = aDVEditorFullScreenComponent.t0().getEditModel();
        if (editModel != null) {
            Map<String, String> mapLIZ = C711600Rox.LIZ(nLEEditorContextF40);
            mapLIZ.put("to_status", "off");
            AdvancedEditMobHelperKt.LJJJIL(editModel, mapLIZ);
        }
        aDVEditorFullScreenComponent.DO();
    }
}
