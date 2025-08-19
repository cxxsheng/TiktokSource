package com.ss.android.ugc.gamora.editor.sticker.core.image;

import X.AbstractC2274651Dts;
import X.InterfaceC680210QfQ;
import X.InterfaceC726790SWc;
import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.gamora.editor.sticker.core.EditStickerViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ImageEditStickerComponent extends UiComponent<EditStickerViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final String i;
    public final Function1<Lifecycle, EditStickerViewModel> j;
    public final Lazy k;

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, EditStickerViewModel> x0() {
        return this.j;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function0<String> s0() {
        return new ALambdaS848S0100000_17(this, 1011);
    }

    public ImageEditStickerComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, int i) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = "";
        this.j = AFLambdaS373S0000000_17.get$arr$(291);
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1010));
        this.k = lazy;
        ImageEditStickerScene imageEditStickerScene = (ImageEditStickerScene) lazy.getValue();
        InterfaceC726790SWc interfaceC726790SWc = (InterfaceC726790SWc) diContainer.LJII(null, InterfaceC726790SWc.class);
        imageEditStickerScene.getClass();
        Intrinsics.checkNotNullParameter(interfaceC726790SWc, "<set-?>");
        imageEditStickerScene.c = interfaceC726790SWc;
        parentScene.add(i, imageEditStickerScene, "ImageEditStickerScene");
    }
}
