package com.ss.android.ugc.gamora.editor.v2.sticker.delegate;

import X.C0TWZ;
import X.InterfaceC680210QfQ;
import X.InterfaceC737310SpK;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class PublishEditModelProjTypeDelegate implements InterfaceC737310SpK, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final Lazy b;

    @Override // X.InterfaceC737310SpK
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LJI() {
        return false;
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LJIIIZ() {
        return false;
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LJIIJJI() {
        return false;
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LJIIL() {
        return false;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LJJI() {
        return LJIILJJIL().isTextMode;
    }

    @Override // X.InterfaceC737310SpK
    public final boolean Ai() {
        return LJIILJJIL().isSignatureStory();
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LIZ() {
        return LJIILJJIL().isImageDuet();
    }

    @Override // X.InterfaceC737310SpK
    public final void LJ() {
        Intrinsics.checkNotNullParameter(LJIILJJIL(), "<this>");
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LJFF() {
        return C0TWZ.LIZJ(LJIILJJIL().getLivePhotoDraftModel());
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LJII() {
        return LJIILJJIL().isMultiVideoEdit();
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LJIIIIZZ() {
        return VideoPublishEditModelExt.LJJIJLIJ(LJIILJJIL());
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LJIIJ() {
        return LJIILJJIL().isReaction();
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LJIILIIL() {
        return LJIILJJIL().isTimeEffectApply();
    }

    public final VideoPublishEditModel LJIILJJIL() {
        return (VideoPublishEditModel) this.b.getValue();
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LJIJ() {
        return LJIILJJIL().fromDraft();
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LJIJJ() {
        return LJIILJJIL().isKtvMode();
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LJIL() {
        return VideoPublishEditModelExtKt.LJJLIIIJLLLLLLLZ(LJIILJJIL());
    }

    @Override // X.InterfaceC737310SpK
    public final boolean LJJIIJ() {
        return LJIILJJIL().isDuet();
    }

    @Override // X.InterfaceC737310SpK
    public final boolean isImageEditMode() {
        return LJIILJJIL().isImageEditMode();
    }

    @Override // X.InterfaceC737310SpK
    public final boolean isMvThemeVideoType() {
        return LJIILJJIL().isMvThemeVideoType();
    }

    @Override // X.InterfaceC737310SpK
    public final boolean tf() {
        return LJIILJJIL().isRetakeVideo();
    }

    public PublishEditModelProjTypeDelegate(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1139));
    }
}
