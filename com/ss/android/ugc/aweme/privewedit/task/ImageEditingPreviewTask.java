package com.ss.android.ugc.aweme.privewedit.task;

import X.C0SD8;
import X.C0SZX;
import X.InterfaceC721760SCt;
import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ImageEditingPreviewTask extends C0SD8 {
    public CallbackRunnable _d_p;
    public final boolean e;
    public final ImageEditBean f;
    public final Function1<Bitmap, Unit> g;

    @Override // X.AbstractRunnableC721740SCr
    public final Object LIZ() {
        return this.f;
    }

    @Override // X.AbstractRunnableC721740SCr
    public final void LIZIZ() {
        LJ(this.b, this.f, true, new ALambdaS954S0100000_17(this, 34));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageEditingPreviewTask(VideoPublishEditModel model, boolean z, ImageEditBean imageEditBean, C0SZX c0szx, Function1 previewBitmapExportSuccess) {
        super(model, (InterfaceC721760SCt) c0szx, false);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(imageEditBean, "imageEditBean");
        Intrinsics.checkNotNullParameter(previewBitmapExportSuccess, "previewBitmapExportSuccess");
        this.e = z;
        this.f = imageEditBean;
        this.g = previewBitmapExportSuccess;
    }
}
