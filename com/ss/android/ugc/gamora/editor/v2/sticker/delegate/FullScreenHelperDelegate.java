package com.ss.android.ugc.gamora.editor.v2.sticker.delegate;

import X.C23659098s;
import X.C711610Roy;
import X.InterfaceC680210QfQ;
import X.InterfaceC736620SoD;
import Y.AObjectS155S0100000_17;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class FullScreenHelperDelegate implements InterfaceC736620SoD, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final Lazy b;

    @Override // X.InterfaceC736620SoD
    public final void LIZ(LifecycleOwner owner, AObjectS155S0100000_17 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // X.InterfaceC736620SoD
    public final C711610Roy f9() {
        return null;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public FullScreenHelperDelegate(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1131));
    }

    @Override // X.InterfaceC736620SoD
    public final void LIZIZ(int i, int i2, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        Object objLIZ = C23659098s.LIZ(Boolean.valueOf(VideoPublishEditModelExtKt.LJIIJ((VideoPublishEditModel) this.b.getValue())), AVScreenAdaptPresenter.AdaptMODE.SINGLE_IMAGE);
        AVScreenAdaptPresenter.AdaptMODE adaptMODE = AVScreenAdaptPresenter.AdaptMODE.NONE;
        if (objLIZ == null) {
            objLIZ = adaptMODE;
        }
        aVScreenAdaptPresenter.LJIILL(view, i, i2, (AVScreenAdaptPresenter.AdaptMODE) objLIZ, VideoPublishEditModelExtKt.LJLJJLL((VideoPublishEditModel) this.b.getValue()));
    }
}
