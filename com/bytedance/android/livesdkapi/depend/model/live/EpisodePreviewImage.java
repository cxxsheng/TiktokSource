package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class EpisodePreviewImage extends FlexModelBase<IEpisodePreviewImage> implements IEpisodePreviewImage {

    @SerializedName("preview_uri_down")
    public IImageModel previewImageDown;

    @SerializedName("preview_uri_up")
    public IImageModel previewImageUp;

    @SerializedName("preview_type")
    public int previewType;

    @SerializedName("preview_word_down")
    public String previewWordDown;

    @SerializedName("preview_word_up")
    public String previewWordUp;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IEpisodePreviewImage
    public IImageModel getPreviewImageDown() {
        return this.previewImageDown;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IEpisodePreviewImage
    public IImageModel getPreviewImageUp() {
        return this.previewImageUp;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IEpisodePreviewImage
    public int getPreviewType() {
        return this.previewType;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IEpisodePreviewImage
    public String getPreviewWordDown() {
        return this.previewWordDown;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IEpisodePreviewImage
    public String getPreviewWordUp() {
        return this.previewWordUp;
    }

    public EpisodePreviewImage() {
        super(IEpisodePreviewImage.class);
    }
}
