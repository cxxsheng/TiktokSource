package com.ss.android.ugc.aweme.im.sdk.chat.model.plog;

import com.bytedance.im.core.proto.ImDynamicPatch;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes29.dex */
public final class PlogItemBulletContent extends PlogNoStreamContent {

    @SerializedName("log_params")
    public Map<String, String> bulletLogParams;

    @SerializedName("ext")
    public Map<String, String> ext;

    @SerializedName("im_dynamic_patch")
    public ImDynamicPatch imDynamicPatch;

    public final Map<String, String> getBulletLogParams() {
        return this.bulletLogParams;
    }

    public final Map<String, String> getExt() {
        return this.ext;
    }

    public final ImDynamicPatch getImDynamicPatch() {
        return this.imDynamicPatch;
    }

    public final void setBulletLogParams(Map<String, String> map) {
        this.bulletLogParams = map;
    }

    public final void setExt(Map<String, String> map) {
        this.ext = map;
    }

    public final void setImDynamicPatch(ImDynamicPatch imDynamicPatch) {
        this.imDynamicPatch = imDynamicPatch;
    }
}
