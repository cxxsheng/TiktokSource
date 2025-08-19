package com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover;

import com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class ImagesPublishCoverComponent$sceneActions$1$9 extends FunctionReferenceImpl implements Function2<Integer, Integer, Unit> {
    public ImagesPublishCoverComponent$sceneActions$1$9(Object obj) {
        super(2, obj, ImagesPublishCoverComponent.class, "onMediaSlide", "onMediaSlide(II)V", 0);
    }

    public final void invoke(int i, int i2) {
        ImagesPublishCoverComponent imagesPublishCoverComponent = (ImagesPublishCoverComponent) this.receiver;
        imagesPublishCoverComponent.v = i2;
        if (i > i2) {
            PublishMobHelper.LJIJJ(imagesPublishCoverComponent.F0(), "left");
        } else {
            if (i >= i2) {
                return;
            }
            PublishMobHelper.LJIJJ(imagesPublishCoverComponent.F0(), "right");
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
        invoke(num.intValue(), num2.intValue());
        return Unit.INSTANCE;
    }
}
