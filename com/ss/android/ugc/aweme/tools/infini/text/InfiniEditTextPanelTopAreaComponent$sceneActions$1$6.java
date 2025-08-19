package com.ss.android.ugc.aweme.tools.infini.text;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class InfiniEditTextPanelTopAreaComponent$sceneActions$1$6 extends FunctionReferenceImpl implements Function0<String> {
    public InfiniEditTextPanelTopAreaComponent$sceneActions$1$6(Object obj) {
        super(0, obj, InfiniEditTextPanelTopAreaComponent.class, "getContentType", "getContentType()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        String contentType = ((InfiniEditTextPanelTopAreaComponent) this.receiver).getCreationData().getEditReportModel().getContentType();
        if (contentType == null) {
            return "";
        }
        return contentType;
    }
}
