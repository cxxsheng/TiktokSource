package com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class ImagesPublishCoverComponent$sceneActions$1$8 extends FunctionReferenceImpl implements Function0<Boolean> {
    public ImagesPublishCoverComponent$sceneActions$1$8(Object obj) {
        super(0, obj, ImagesPublishCoverComponent.class, "isSkipEditToPublish", "isSkipEditToPublish()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(CreationReviewerExtKt.i(((ImagesPublishCoverComponent) this.receiver).a1()));
    }
}
