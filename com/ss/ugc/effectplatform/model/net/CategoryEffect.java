package com.ss.ugc.effectplatform.model.net;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes9.dex */
public final class CategoryEffect implements Serializable {
    public List<? extends Effect> bind_effects;
    public String category_key;
    public List<? extends Effect> collection;
    public EffectWithVideoURL effect_with_video_url;
    public List<EffectWithVideoURL> effect_with_video_url_list;
    public Effect effects;
    public String version;
    public VideoInfo video_info;

    public CategoryEffect() {
        this(null, null, null, null, null, null, null, null);
    }

    public CategoryEffect(String str, String str2, Effect effect, EffectWithVideoURL effectWithVideoURL, List<EffectWithVideoURL> list, List<? extends Effect> list2, List<? extends Effect> list3, VideoInfo videoInfo) {
        this.category_key = str;
        this.version = str2;
        this.effects = effect;
        this.effect_with_video_url = effectWithVideoURL;
        this.effect_with_video_url_list = list;
        this.collection = list2;
        this.bind_effects = list3;
        this.video_info = videoInfo;
    }
}
