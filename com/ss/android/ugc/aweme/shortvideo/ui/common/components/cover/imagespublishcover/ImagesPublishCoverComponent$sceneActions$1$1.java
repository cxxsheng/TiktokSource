package com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover;

import com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class ImagesPublishCoverComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public ImagesPublishCoverComponent$sceneActions$1$1(Object obj) {
        super(1, obj, ImagesPublishCoverComponent.class, "onDragStart", "onDragStart(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ImagesPublishCoverComponent imagesPublishCoverComponent = (ImagesPublishCoverComponent) this.receiver;
        if (!imagesPublishCoverComponent.A) {
            imagesPublishCoverComponent.hideKeyboard();
        }
        PublishMobHelper.LJJ(imagesPublishCoverComponent.F0(), i + 1, false, true, 8);
    }
}
