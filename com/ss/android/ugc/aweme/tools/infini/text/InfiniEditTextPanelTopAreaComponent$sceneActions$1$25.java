package com.ss.android.ugc.aweme.tools.infini.text;

import X.C098S;
import X.C0SPH;
import X.C692300Qyv;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.text.util.TextMobUtilKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniEditTextPanelTopAreaComponent$sceneActions$1$25 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniEditTextPanelTopAreaComponent$sceneActions$1$25(Object obj) {
        super(0, obj, InfiniEditTextPanelTopAreaComponent.class, "onHashTagTabShow", "onHashTagTabShow()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Boolean bool;
        String str;
        C692300Qyv c692300QyvY6;
        InfiniEditTextPanelTopAreaComponent infiniEditTextPanelTopAreaComponent = (InfiniEditTextPanelTopAreaComponent) this.receiver;
        CreationData creationData = infiniEditTextPanelTopAreaComponent.getCreationData();
        C0SPH c0sphS0 = infiniEditTextPanelTopAreaComponent.s0();
        if (c0sphS0 != null && (c692300QyvY6 = c0sphS0.Y6()) != null) {
            bool = (Boolean) c692300QyvY6.getValue();
        } else {
            bool = null;
        }
        if (C098S.LIZIZ(bool)) {
            str = "clip_edit_page";
        } else {
            str = "video_edit_page";
        }
        TextMobUtilKt.LJIILJJIL(creationData, str);
    }
}
