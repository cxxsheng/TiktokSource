package com.bytedance.android.livesdkapi.depend.model.live.audio;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes49.dex */
public class SpeakingImage extends FlexModelBase<ISpeakingImage> implements ISpeakingImage {

    @SerializedName("speaking_high_image")
    public IImageModel high;

    @SerializedName("speaking_low_image")
    public IImageModel low;

    @SerializedName("speaking_default_image")
    public IImageModel medium;

    public static boolean supportTalkEnum(int i) {
        if (i < 0) {
            i = 0;
        }
        return i == 0 || i == 1 || i == 2 || i == 3;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.ISpeakingImage
    public IImageModel getHigh() {
        return this.high;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.ISpeakingImage
    public IImageModel getLow() {
        return this.low;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.audio.ISpeakingImage
    public IImageModel getMedium() {
        return this.medium;
    }

    public SpeakingImage() {
        super(ISpeakingImage.class);
    }

    public boolean isMedimInvalide() {
        if (this.medium != null) {
            return true;
        }
        return false;
    }

    public boolean isInvalide() {
        if (this.low != null && this.medium != null && this.high != null) {
            return true;
        }
        return false;
    }
}
