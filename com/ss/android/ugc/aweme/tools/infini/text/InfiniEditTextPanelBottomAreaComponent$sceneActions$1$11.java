package com.ss.android.ugc.aweme.tools.infini.text;

import X.C0SPH;
import X.C692300Qyv;
import com.ss.android.ugc.aweme.adveditor.ADVEditorExtKt;
import com.ss.android.ugc.aweme.tools.infini.text.util.TextMobUtilKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniEditTextPanelBottomAreaComponent$sceneActions$1$11 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniEditTextPanelBottomAreaComponent$sceneActions$1$11(Object obj) {
        super(0, obj, InfiniEditTextPanelBottomAreaComponent.class, "mobClickTextStyleEntrance", "mobClickTextStyleEntrance()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        String str;
        C692300Qyv c692300QyvY6;
        InfiniEditTextPanelBottomAreaComponent infiniEditTextPanelBottomAreaComponent = (InfiniEditTextPanelBottomAreaComponent) this.receiver;
        C0SPH c0sphB0 = infiniEditTextPanelBottomAreaComponent.B0();
        if (c0sphB0 != null && (c692300QyvY6 = c0sphB0.Y6()) != null && Intrinsics.areEqual(c692300QyvY6.getValue(), Boolean.TRUE)) {
            str = "clip_edit_page";
        } else {
            str = "video_edit_page";
        }
        TextMobUtilKt.LJFF(infiniEditTextPanelBottomAreaComponent.getCreationData(), str, infiniEditTextPanelBottomAreaComponent.w1(), ADVEditorExtKt.LJ(infiniEditTextPanelBottomAreaComponent.G));
    }
}
