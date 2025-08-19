package com.ss.android.ugc.aweme.innerpush.api.ab;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes44.dex */
public final class OptConfig {

    @SerializedName("class_preload_opt")
    public Boolean classPreloadOpt;

    @SerializedName("content_and_element_view_opt")
    public Boolean contentViewOpt;

    @SerializedName("im_pre_request_thread_opt")
    public Boolean imPushThreadOpt;

    @SerializedName("nita_preload_opt")
    public Boolean nitaPreloadOpt;

    @SerializedName("repeat_bind_opt")
    public Boolean repeatBindOpt;

    public final Boolean getClassPreloadOpt() {
        return this.classPreloadOpt;
    }

    public final Boolean getContentViewOpt() {
        return this.contentViewOpt;
    }

    public final Boolean getImPushThreadOpt() {
        return this.imPushThreadOpt;
    }

    public final Boolean getNitaPreloadOpt() {
        return this.nitaPreloadOpt;
    }

    public final Boolean getRepeatBindOpt() {
        return this.repeatBindOpt;
    }

    public OptConfig() {
        Boolean bool = Boolean.FALSE;
        this.imPushThreadOpt = bool;
        this.contentViewOpt = bool;
        this.nitaPreloadOpt = bool;
        this.classPreloadOpt = bool;
        this.repeatBindOpt = bool;
    }

    public final void setClassPreloadOpt(Boolean bool) {
        this.classPreloadOpt = bool;
    }

    public final void setContentViewOpt(Boolean bool) {
        this.contentViewOpt = bool;
    }

    public final void setImPushThreadOpt(Boolean bool) {
        this.imPushThreadOpt = bool;
    }

    public final void setNitaPreloadOpt(Boolean bool) {
        this.nitaPreloadOpt = bool;
    }

    public final void setRepeatBindOpt(Boolean bool) {
        this.repeatBindOpt = bool;
    }
}
