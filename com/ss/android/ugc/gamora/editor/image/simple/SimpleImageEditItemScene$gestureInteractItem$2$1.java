package com.ss.android.ugc.gamora.editor.image.simple;

import X.C0SD9;
import com.ss.android.ugc.gamora.editor.image.ImageEditItemScene;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class SimpleImageEditItemScene$gestureInteractItem$2$1 extends FunctionReferenceImpl implements Function0<C0SD9> {
    public SimpleImageEditItemScene$gestureInteractItem$2$1(Object obj) {
        super(0, obj, SimpleImageEditItemScene.class, "getImageEditor", "getImageEditor()Lcom/ss/android/ugc/gamora/editor/image/editor/IImageEditor;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final C0SD9 invoke() {
        return ((ImageEditItemScene) this.receiver).R;
    }
}
