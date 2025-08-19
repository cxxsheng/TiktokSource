package com.ss.android.ugc.aweme.tools.infini.text;

import X.C0SPH;
import X.C692300Qyv;
import com.ss.android.ugc.aweme.adveditor.ADVEditorExtKt;
import com.ss.android.ugc.aweme.tools.infini.text.util.TextMobUtilKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniEditTextPanelBottomAreaComponent$sceneActions$1$14 extends FunctionReferenceImpl implements Function2<String, String, Unit> {
    public InfiniEditTextPanelBottomAreaComponent$sceneActions$1$14(Object obj) {
        super(2, obj, InfiniEditTextPanelBottomAreaComponent.class, "mobChangeTextTemplateTab", "mobChangeTextTemplateTab(Ljava/lang/String;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
        invoke2(str, str2);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, String p1) {
        String str;
        C692300Qyv c692300QyvY6;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        InfiniEditTextPanelBottomAreaComponent infiniEditTextPanelBottomAreaComponent = (InfiniEditTextPanelBottomAreaComponent) this.receiver;
        C0SPH c0sphB0 = infiniEditTextPanelBottomAreaComponent.B0();
        if (c0sphB0 != null && (c692300QyvY6 = c0sphB0.Y6()) != null && Intrinsics.areEqual(c692300QyvY6.getValue(), Boolean.TRUE)) {
            str = "clip_edit_page";
        } else {
            str = "video_edit_page";
        }
        TextMobUtilKt.LIZJ(infiniEditTextPanelBottomAreaComponent.getCreationData(), str, p0, p1, ADVEditorExtKt.LJ(infiniEditTextPanelBottomAreaComponent.G));
    }
}
