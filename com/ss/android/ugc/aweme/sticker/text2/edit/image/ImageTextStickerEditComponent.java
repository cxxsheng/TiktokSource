package com.ss.android.ugc.aweme.sticker.text2.edit.image;

import X.AbstractC2274651Dts;
import X.InterfaceC680210QfQ;
import X.InterfaceC738030SqU;
import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.sticker.text2.edit.DTextStickerEditViewModelV2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ImageTextStickerEditComponent extends UiComponent<DTextStickerEditViewModelV2> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final InterfaceC738030SqU j;
    public final Lazy k;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, DTextStickerEditViewModelV2> x0() {
        return new ALambdaS901S0100000_17(this, 235);
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        this.h.hide((Scene) this.k.getValue());
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() throws Resources.NotFoundException {
        if (!this.h.isAdded((Scene) this.k.getValue())) {
            this.h.add(this.i, (Scene) this.k.getValue(), "ImageTextStickerEditScene");
        } else {
            this.h.show((Scene) this.k.getValue());
        }
    }

    public ImageTextStickerEditComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, int i, InterfaceC738030SqU editCallback) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(editCallback, "editCallback");
        this.g = diContainer;
        this.h = parentScene;
        this.i = i;
        this.j = editCallback;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 279));
    }
}
