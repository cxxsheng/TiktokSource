package com.ss.ugc.android.editor.track.fuctiontrack.video;

import X.C0STO;
import android.graphics.Bitmap;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final /* synthetic */ class VideoItemHolder$itemView$1$1 extends FunctionReferenceImpl implements Function2<String, Integer, Bitmap> {
    public VideoItemHolder$itemView$1$1(Object obj) {
        super(2, obj, C0STO.class, "getFrameBitmap", "getFrameBitmap(Ljava/lang/String;I)Landroid/graphics/Bitmap;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Bitmap invoke(String str, Integer num) {
        return invoke(str, num.intValue());
    }

    public final Bitmap invoke(String p0, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((C0STO) this.receiver).LIZ(i, p0);
    }
}
