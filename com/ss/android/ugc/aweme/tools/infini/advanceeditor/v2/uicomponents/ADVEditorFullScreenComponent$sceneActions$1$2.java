package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.C1373100lj7;
import X.C711600Rox;
import X.InterfaceC744940T3x;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorFullScreenComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public ADVEditorFullScreenComponent$sceneActions$1$2(Object obj) {
        super(0, obj, ADVEditorFullScreenComponent.class, "onClickPlay", "onClickPlay()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        String str;
        ADVEditorFullScreenComponent aDVEditorFullScreenComponent = (ADVEditorFullScreenComponent) this.receiver;
        NLEEditorContext nLEEditorContextF40 = aDVEditorFullScreenComponent.t0().f40();
        InterfaceC744940T3x editModel = aDVEditorFullScreenComponent.t0().getEditModel();
        if (editModel != null) {
            Map<String, String> mapLIZ = C711600Rox.LIZ(nLEEditorContextF40);
            if (aDVEditorFullScreenComponent.getState().LIZ) {
                str = "play";
            } else {
                str = "stop";
            }
            mapLIZ.put("click_type", str);
            mapLIZ.put("is_full_screen", ProfileManager.VERSION);
            mapLIZ.put("enter_from", "full_screen");
            AdvancedEditMobHelperKt.LJJJJ(editModel, mapLIZ);
        }
        if (aDVEditorFullScreenComponent.getState().LIZ) {
            aDVEditorFullScreenComponent.s0().mj(C1373100lj7.LIZIZ);
            aDVEditorFullScreenComponent.setState(AFLambdaS373S0000000_17.get$arr$(114));
        } else {
            aDVEditorFullScreenComponent.s0().rW(C1373100lj7.LIZIZ);
            aDVEditorFullScreenComponent.setState(AFLambdaS373S0000000_17.get$arr$(115));
        }
    }
}
