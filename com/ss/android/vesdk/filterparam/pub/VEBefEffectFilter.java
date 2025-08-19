package com.ss.android.vesdk.filterparam.pub;

import X.AbstractC1761770vq0;
import com.ss.android.ttve.common.TEDefine$TEPublicFilter;

/* loaded from: classes30.dex */
public final class VEBefEffectFilter extends AbstractC1761770vq0 {
    public final String LIZIZ = "";
    public final String LIZJ = "";
    public final EffectFilterType LIZLLL = EffectFilterType.DEFAULT;

    /* loaded from: classes11.dex */
    public enum EffectFilterType {
        DEFAULT,
        MUSIC,
        AUDIO_SPEED,
        MIMO
    }

    public VEBefEffectFilter() {
        this.LIZ = TEDefine$TEPublicFilter.BefEffect;
    }
}
