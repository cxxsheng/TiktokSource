package com.ss.android.ugc.aweme.poi.content.task;

import X.C0SD8;
import X.InterfaceC721760SCt;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class VEImagePreloadTask extends C0SD8 {
    public CallbackRunnable _d_p;
    public final ImageEditBean e;

    @Override // X.AbstractRunnableC721740SCr
    public final void LIZIZ() {
        LJ(this.b, this.e, true, new ALambdaS954S0100000_17(this, 29));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VEImagePreloadTask(VideoPublishEditModel model, ImageEditBean imageEditBean) {
        super(model, (InterfaceC721760SCt) null, 6);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(imageEditBean, "imageEditBean");
        this.e = imageEditBean;
    }
}
