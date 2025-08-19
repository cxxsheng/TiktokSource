package com.ss.ugc.effectplatform.model.net;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.Serializable;

/* loaded from: classes9.dex */
public final class EffectWithVideoURL implements Serializable {
    public Effect effect;
    public SimpleVideoInfo simple_video_info;

    public EffectWithVideoURL() {
        this(null, null);
    }

    public EffectWithVideoURL(Effect effect, SimpleVideoInfo simpleVideoInfo) {
        this.effect = effect;
        this.simple_video_info = simpleVideoInfo;
    }
}
