package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class EpisodeHighLight extends FlexModelBase<IEpisodeHighLight> implements IEpisodeHighLight {

    @SerializedName("collection_id")
    public long collectionId;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description;

    @SerializedName("hot")
    public boolean hot;

    @SerializedName("image")
    public IImageModel image;

    @SerializedName("location")
    public long location;

    @SerializedName("location_end")
    public long locationEnd;

    @SerializedName("pid")
    public String pid;

    @SerializedName("small_image")
    public IImageModel smallImage;
    public int type;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeHighLight
    public long getCollectionId() {
        return this.collectionId;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeHighLight
    public String getDescription() {
        return this.description;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeHighLight
    public IImageModel getImage() {
        return this.image;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeHighLight
    public long getLocation() {
        return this.location;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeHighLight
    public long getLocationEnd() {
        return this.locationEnd;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeHighLight
    public IImageModel getSmallImage() {
        return this.smallImage;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeHighLight
    public boolean isHot() {
        return this.hot;
    }

    public EpisodeHighLight() {
        super(IEpisodeHighLight.class);
        this.type = 1;
    }
}
