package com.ss.android.ugc.aweme.sticker.text2.edit.video;

import X.C733910Sjq;
import X.C733920Sjr;
import X.InterfaceC732900SiD;
import X.InterfaceC734040Sk3;
import X.InterfaceC734140SkD;
import X.InterfaceC734300SkT;
import X.InterfaceC737490Spc;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.reflect.KMutableProperty0;

/* loaded from: classes10.dex */
public final class VideoTextStickerEditScene$textTemplateController$2$1 implements InterfaceC734040Sk3 {
    public final InterfaceC734140SkD LIZ;
    public final InterfaceC734300SkT LIZIZ;
    public final Function0<Boolean> LIZJ;
    public final KMutableProperty0<String> LIZLLL;
    public final Function0<Pair<Integer, Integer>> LJ;
    public final Function0<C733910Sjq> LJFF;
    public final Function0<C733920Sjr> LJI;
    public final Function0<Boolean> LJII;
    public final Function0<Boolean> LJIIIIZZ;
    public final Function0<Boolean> LJIIIZ;
    public final /* synthetic */ VideoTextStickerEditScene LJIIJ;

    @Override // X.InterfaceC734040Sk3
    public final Function0 LIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC734040Sk3
    public final Function0<Boolean> LIZIZ() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC734040Sk3
    public final Function0<Boolean> LIZJ() {
        return this.LJII;
    }

    @Override // X.InterfaceC734040Sk3
    public final Function0<Boolean> LIZLLL() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC734040Sk3
    public final Function0<C733910Sjq> LJ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC734040Sk3
    public final Function0<Pair<Integer, Integer>> LJFF() {
        return this.LJ;
    }

    @Override // X.InterfaceC734040Sk3
    public final InterfaceC734300SkT LJI() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC734040Sk3
    public final Function0<C733920Sjr> LJII() {
        return this.LJI;
    }

    @Override // X.InterfaceC734040Sk3
    public final Function0<Boolean> LJLJJLL() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC734040Sk3
    public final InterfaceC734140SkD getTextStickerApi() {
        return this.LIZ;
    }

    public final InterfaceC737490Spc LJIIIIZZ() {
        return this.LJIIJ.jy().LJIIJ();
    }

    @Override // X.InterfaceC734040Sk3
    public final InterfaceC732900SiD getEditor() {
        return this.LJIIJ.jy().getEditor();
    }

    public VideoTextStickerEditScene$textTemplateController$2$1(final VideoTextStickerEditScene videoTextStickerEditScene) {
        this.LJIIJ = videoTextStickerEditScene;
        this.LIZ = videoTextStickerEditScene.LLL();
        this.LIZIZ = (InterfaceC734300SkT) videoTextStickerEditScene.k.getValue();
        this.LIZJ = new ALambdaS848S0100000_17(videoTextStickerEditScene, 289);
        this.LIZLLL = new MutablePropertyReference0Impl(videoTextStickerEditScene) { // from class: com.ss.android.ugc.aweme.sticker.text2.edit.video.VideoTextStickerEditScene$textTemplateController$2$1$workingPack$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((VideoTextStickerEditScene) this.receiver).s;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((VideoTextStickerEditScene) this.receiver).s = (String) obj;
            }
        };
        this.LJ = new ALambdaS848S0100000_17(videoTextStickerEditScene, 290);
        this.LJFF = new ALambdaS848S0100000_17(videoTextStickerEditScene, 292);
        new ALambdaS848S0100000_17(videoTextStickerEditScene, 291);
        this.LJI = new ALambdaS848S0100000_17(videoTextStickerEditScene, 293);
        this.LJII = new ALambdaS848S0100000_17(videoTextStickerEditScene, 295);
        this.LJIIIIZZ = new ALambdaS848S0100000_17(videoTextStickerEditScene, 296);
        this.LJIIIZ = new ALambdaS848S0100000_17(videoTextStickerEditScene, 294);
    }
}
