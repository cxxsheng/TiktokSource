package com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover;

import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class ImagesPublishCoverComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function2<Integer, Boolean, Unit> {
    public ImagesPublishCoverComponent$sceneActions$1$5(Object obj) {
        super(2, obj, ImagesPublishCoverComponent.class, "clickMediaAt", "clickMediaAt(IZ)V", 0);
    }

    public final void invoke(int i, boolean z) throws UnsupportedBranchException {
        ((ImagesPublishCoverComponent) this.receiver).u0(i, z);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Boolean bool) throws UnsupportedBranchException {
        invoke(num.intValue(), bool.booleanValue());
        return Unit.INSTANCE;
    }
}
