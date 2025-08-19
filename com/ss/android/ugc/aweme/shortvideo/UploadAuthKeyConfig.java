package com.ss.android.ugc.aweme.shortvideo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.Required;
import com.ss.android.ugc.aweme.shortvideo.model.VideoCreation;

/* loaded from: classes11.dex */
public class UploadAuthKeyConfig extends VideoCreation {

    @SerializedName("video_config")
    @Required
    public UploadVideoConfig a;

    @SerializedName("settings_config")
    public UploadSettingConfig b;

    @SerializedName("img_config")
    public UploadImageConfig c;

    @SerializedName("vframe_config")
    public UploadImageConfig d;

    @SerializedName("upload_sticker_config")
    public UploadStickerConfig e;

    @SerializedName("aigc_img_config")
    public UploadAIGCConfig f;

    @SerializedName("save_time")
    public long g;

    @SerializedName("save_app_version_code")
    public long h;

    @SerializedName("mid_video_plan_config")
    public int i = MidVideoPlanStatus.NOT_JOINED.getValue();

    @SerializedName("mid_video_plan_author_permission")
    public MidVideoSyncPermissionStruct j;

    @SerializedName("custom_sticker_config")
    public UploadCustomizedPropConfig k;

    @SerializedName("audio_config")
    public UploadAudioConfig l;

    public final UploadAudioConfig LJLILLLLZI() {
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadAuthKeyConfig{videoConfig=");
        sb.append(this.a);
        sb.append(", uploadSettingConfig=");
        sb.append(this.b);
        sb.append(", imgConfig=");
        sb.append(this.c);
        sb.append(", frameUploadConfig=");
        sb.append(this.d);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
