package com.ss.android.ugc.gamora.editor.v2.sticker.delegate;

import X.C0S02;
import X.C740230Su2;
import X.C763080Tpn;
import X.InterfaceC680210QfQ;
import X.InterfaceC737360SpP;
import X.InterfaceC737820Sq9;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.InfiniProjectStickerData;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class StickerDataDelegate implements InterfaceC737360SpP, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;

    @Override // X.InterfaceC737360SpP
    public final InfiniPackStickerData LIZLLL(String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        return null;
    }

    @Override // X.InterfaceC737360SpP
    public final boolean LJFF() {
        return false;
    }

    @Override // X.InterfaceC737360SpP
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // X.InterfaceC737360SpP
    public final InfiniProjectStickerData LJIIL() {
        return null;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC737360SpP
    public final List<InteractStickerStruct> LJIIJJI() {
        return LJIILIIL().extraInteractArea;
    }

    @Override // X.InterfaceC737360SpP
    public final C0S02 K6() {
        return (C0S02) this.f.getValue();
    }

    @Override // X.InterfaceC737360SpP
    public final void LIZ() {
        LJIILIIL().setHashtagStruct(null);
    }

    @Override // X.InterfaceC737360SpP
    public final EditInfoStickerConfigure LIZIZ() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (EditInfoStickerConfigure) value;
    }

    @Override // X.InterfaceC737360SpP
    public final InteractStickerStruct LJ() {
        return LJIILIIL().getFlashMobStruct();
    }

    @Override // X.InterfaceC737360SpP
    public final InteractStickerStruct LJIIJ() {
        return LJIILIIL().getLiveTagStruct();
    }

    public final VideoPublishEditModel LJIILIIL() {
        return (VideoPublishEditModel) this.b.getValue();
    }

    @Override // X.InterfaceC737360SpP
    public final InteractStickerStruct LJJ() {
        return LJIILIIL().getHashtagStruct();
    }

    @Override // X.InterfaceC737360SpP
    public final void LJI(InteractStickerStruct interactStickerStruct) {
        LJIILIIL().setFlashMobStruct(interactStickerStruct);
    }

    @Override // X.InterfaceC737360SpP
    public final InfoStickerModel LJIIIIZZ(String str) {
        return LJIILIIL().infoStickerModel;
    }

    @Override // X.InterfaceC737360SpP
    public final InterfaceC737820Sq9 LJII(String str) {
        return (C740230Su2) this.c.getValue();
    }

    @Override // X.InterfaceC737360SpP
    public final List<InteractStickerStruct> LIZJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return C763080Tpn.LIZ(activity, LJIILIIL().canvasVideoData, LJIILIIL());
    }

    public StickerDataDelegate(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1144));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1143));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1142));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1141));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1145));
    }
}
