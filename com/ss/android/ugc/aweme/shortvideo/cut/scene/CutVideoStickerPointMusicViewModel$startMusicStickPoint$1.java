package com.ss.android.ugc.aweme.shortvideo.cut.scene;

import com.bytedance.jedi.arch.JediTripeEvent;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes42.dex */
public final class CutVideoStickerPointMusicViewModel$startMusicStickPoint$1 extends Lambda implements Function1<CutVideoStickerPointMusicState, CutVideoStickerPointMusicState> {
    public final /* synthetic */ boolean $isAutoPlay;
    public final /* synthetic */ boolean $isFromCutMusic;
    public final /* synthetic */ int $musicStart;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CutVideoStickerPointMusicViewModel$startMusicStickPoint$1(boolean z, int i, boolean z2) {
        super(1);
        this.$isAutoPlay = z;
        this.$musicStart = i;
        this.$isFromCutMusic = z2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ CutVideoStickerPointMusicState invoke(CutVideoStickerPointMusicState cutVideoStickerPointMusicState) {
        CutVideoStickerPointMusicState setState = cutVideoStickerPointMusicState;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new JediTripeEvent<>(new Triple(Boolean.valueOf(this.$isAutoPlay), Integer.valueOf(this.$musicStart), Boolean.valueOf(this.$isFromCutMusic))), setState.showAnimateEvent, setState.dismissAnimateEvent, setState.musicDialogVisibleEvent, setState.musicViewVisible);
    }
}
