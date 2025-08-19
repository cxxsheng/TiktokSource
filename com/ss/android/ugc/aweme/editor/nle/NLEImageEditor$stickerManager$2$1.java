package com.ss.android.ugc.aweme.editor.nle;

import X.C1IG3;
import com.bytedance.ies.nleimage.jni.NLEImage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public /* synthetic */ class NLEImageEditor$stickerManager$2$1 extends FunctionReferenceImpl implements Function1<C1IG3, Unit> {
    public NLEImageEditor$stickerManager$2$1(Object obj) {
        super(1, obj, NLEImageEditor.class, "handleOperation", "handleOperation(Lcom/ss/android/ugc/aweme/editor/nle/operate/AbsOperation;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1IG3 c1ig3) {
        invoke2(c1ig3);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1IG3 p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        NLEImage nLEImage = ((NLEImageEditor) this.receiver).LIZLLL;
        if (nLEImage != null) {
            p0.getClass();
            p0.LIZ(nLEImage);
        }
    }
}
