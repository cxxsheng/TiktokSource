package com.ss.android.ugc.aweme.sticker.text2.edit.video;

import X.AbstractC2274651Dts;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.sticker.text2.edit.DTextStickerEditViewModelV2;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class VideoTextStickerEditComponent extends UiComponent<DTextStickerEditViewModelV2> implements InterfaceC680210QfQ, InterfaceC1882870yzK {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final Lazy j;
    public final String k;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.k;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        this.h.hide((Scene) this.j.getValue());
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, DTextStickerEditViewModelV2> x0() {
        return AFLambdaS371S0000000_16.get$arr$(388);
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() throws Resources.NotFoundException {
        if (!this.h.isAdded((Scene) this.j.getValue())) {
            this.h.add(this.i, (Scene) this.j.getValue(), "VideoTextStickerEditScene");
        } else {
            this.h.show((Scene) this.j.getValue());
        }
    }

    public VideoTextStickerEditComponent(int i, ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = i;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 879));
        this.k = "VideoTextStickerEditComponent";
    }
}
