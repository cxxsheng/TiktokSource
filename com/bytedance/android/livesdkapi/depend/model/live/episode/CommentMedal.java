package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C07SQ;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.paas.HostInfoPresenter;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes51.dex */
public class CommentMedal implements Serializable, C07SQ {

    @SerializedName("image")
    public IImageModel mImage;

    @SerializedName("jump_schema")
    public Map<String, String> mJumpSchema;

    @SerializedName("keyboard_image")
    public IImageModel mKeyBoardImage;

    @SerializedName("name")
    public String mMedalName;

    @Override // X.C07SQ
    public String getMedalJumpSchema() {
        Map<String, String> map = this.mJumpSchema;
        if (map == null || map.size() == 0) {
            return "";
        }
        HostInfoPresenter hostInfoPresenter = HostInfoPresenter.INSTANCE;
        if (hostInfoPresenter.isDouyin()) {
            return this.mJumpSchema.get("douyin");
        }
        if (hostInfoPresenter.isDouyinLite()) {
            return this.mJumpSchema.get("doulite");
        }
        if (!hostInfoPresenter.isDouyinLite()) {
            return "";
        }
        return this.mJumpSchema.get("huoshan");
    }
}
