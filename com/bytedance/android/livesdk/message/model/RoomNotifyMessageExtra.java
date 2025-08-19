package com.bytedance.android.livesdk.message.model;

import X.C2456109d6;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@ProtoMessage("webcast.im.NotifyMessage.Extra")
/* loaded from: classes51.dex */
public final class RoomNotifyMessageExtra {

    @SerializedName("background")
    public Background LIZ;

    @SerializedName("content_list")
    public C2456109d6 LIZIZ;

    @SerializedName("duration")
    public long LIZJ;

    @SerializedName("params")
    public Map<String, String> LIZLLL;

    @SerializedName("need_gift_frequency")
    public boolean LJ;

    public final Background LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final Map<String, String> LIZJ() {
        return this.LIZLLL;
    }

    public final void LJ(long j) {
        this.LIZJ = j;
    }

    public final void LIZLLL(ImageModel imageModel) {
        this.LIZ = Background.fromImageModel(imageModel);
    }

    @IgnoreProtoFieldCheck
    @ProtoMessage("webcast.im.NotifyMessage.Background")
    public static class Background extends ImageModel {
        public static Background fromImageModel(ImageModel imageModel) {
            Background background = new Background();
            if (imageModel == null) {
                return background;
            }
            background.width = imageModel.width;
            background.height = imageModel.height;
            background.setUrls(imageModel.getUrls());
            background.setUri(imageModel.getUri());
            return background;
        }
    }
}
