package com.ss.texturerender.effect;

/* loaded from: classes47.dex */
public class EmptyEffect extends AbsEffect {
    @Override // com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        return null;
    }

    public EmptyEffect(int i) {
        super(i, 6);
        this.mOrder = 101;
    }
}
