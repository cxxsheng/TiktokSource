package com.ss.android.ugc.gamora.editor.v2.sticker.delegate;

import X.C719970S5w;
import X.InterfaceC680210QfQ;
import X.InterfaceC738290Squ;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.gamora.editor.toolbar.StaticImageVideoAutoMusicLoader;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class MusicDataDelegate implements InterfaceC738290Squ, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final Lazy b;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC738290Squ
    public final int Bi() {
        return LJIIIZ().mMusicStart;
    }

    @Override // X.InterfaceC738290Squ
    public final int LJIIL() {
        return LJIIIZ().mMusicEnd;
    }

    @Override // X.InterfaceC738290Squ
    public final String getMusicId() {
        return LJIIIZ().musicId;
    }

    @Override // X.InterfaceC738290Squ
    public final boolean LIZ() {
        return VideoPublishEditModelExt.LJIIL(LJIIIZ());
    }

    @Override // X.InterfaceC738290Squ
    public final boolean LIZLLL() {
        return C719970S5w.LIZ(LJIIIZ());
    }

    @Override // X.InterfaceC738290Squ
    public final boolean LJ() {
        return VideoPublishEditModelExt.LIZJ(LJIIIZ());
    }

    @Override // X.InterfaceC738290Squ
    public final boolean LJFF() {
        return LJIIIZ().useMusicBeatSticker();
    }

    @Override // X.InterfaceC738290Squ
    public final boolean LJI() {
        return LJIIIZ().isAllowClearMusic();
    }

    @Override // X.InterfaceC738290Squ
    public final boolean LJII() {
        return new StaticImageVideoAutoMusicLoader().LJI(LJIIIZ());
    }

    @Override // X.InterfaceC738290Squ
    public final boolean LJIIIIZZ() {
        return VideoPublishEditModelExtKt.LJJLIIIJILLIZJL(LJIIIZ());
    }

    public final VideoPublishEditModel LJIIIZ() {
        return (VideoPublishEditModel) this.b.getValue();
    }

    @Override // X.InterfaceC738290Squ
    public final EditMusicModel LJJIFFI() {
        return LJIIIZ().getEditMusicModel();
    }

    @Override // X.InterfaceC738290Squ
    public final boolean LIZJ() {
        VideoPublishEditModel videoPublishEditModelLJIIIZ = LJIIIZ();
        Intrinsics.checkNotNullParameter(videoPublishEditModelLJIIIZ, "<this>");
        if (!videoPublishEditModelLJIIIZ.isStaticImageVideo() && !videoPublishEditModelLJIIIZ.getEditContextModel().isPhotoMvMode() && !videoPublishEditModelLJIIIZ.isCanvas()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC738290Squ
    public final int LIZIZ(int i) {
        return VideoPublishEditModelExt.LIZIZ(i, LJIIIZ());
    }

    public MusicDataDelegate(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1137));
    }
}
