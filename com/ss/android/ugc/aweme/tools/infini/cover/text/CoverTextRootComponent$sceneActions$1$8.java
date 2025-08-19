package com.ss.android.ugc.aweme.tools.infini.cover.text;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class CoverTextRootComponent$sceneActions$1$8 extends FunctionReferenceImpl implements Function0<String> {
    public CoverTextRootComponent$sceneActions$1$8(Object obj) {
        super(0, obj, CoverTextRootComponent.class, "shootWay", "shootWay()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return ((CoverTextRootComponent) this.receiver).getCreationData().getEditReportModel().getShootWay();
    }
}
