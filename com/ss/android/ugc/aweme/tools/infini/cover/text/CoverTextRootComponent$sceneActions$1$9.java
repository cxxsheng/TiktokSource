package com.ss.android.ugc.aweme.tools.infini.cover.text;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class CoverTextRootComponent$sceneActions$1$9 extends FunctionReferenceImpl implements Function0<String> {
    public CoverTextRootComponent$sceneActions$1$9(Object obj) {
        super(0, obj, CoverTextRootComponent.class, "contentType", "contentType()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return CreationReviewerExtKt.LJJIL(((CoverTextRootComponent) this.receiver).getCreationData());
    }
}
