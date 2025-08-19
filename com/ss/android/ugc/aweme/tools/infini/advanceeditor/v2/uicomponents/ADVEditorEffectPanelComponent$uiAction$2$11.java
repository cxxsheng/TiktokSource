package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.InterfaceC1826070xVi;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public /* synthetic */ class ADVEditorEffectPanelComponent$uiAction$2$11 extends FunctionReferenceImpl implements Function1<GenericEffectPanelModel, Boolean> {
    public ADVEditorEffectPanelComponent$uiAction$2$11(Object obj) {
        super(1, obj, InterfaceC1826070xVi.class, "filter", "filter(Lcom/ss/android/ugc/aweme/sticker/generic/model/GenericEffectPanelModel;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(GenericEffectPanelModel p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(((InterfaceC1826070xVi) this.receiver).nC0(p0));
    }
}
