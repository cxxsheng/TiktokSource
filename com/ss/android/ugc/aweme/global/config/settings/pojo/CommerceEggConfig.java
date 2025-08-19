package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public class CommerceEggConfig {

    @SerializedName("enable_comment_egg_refactor")
    public Boolean enableCommentEggRefactor;

    @SerializedName("enable_digg_egg_refactor")
    public Boolean enableDiggEggRefactor;

    @SerializedName("enable_search_egg_refactor")
    public Boolean enableSearchEggRefactor;

    public CommerceEggConfig() {
        Boolean bool = Boolean.FALSE;
        this.enableDiggEggRefactor = bool;
        this.enableCommentEggRefactor = bool;
        this.enableSearchEggRefactor = bool;
    }

    public Boolean getEnableCommentEggRefactor() throws NullValueException {
        Boolean bool = this.enableCommentEggRefactor;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public Boolean getEnableDiggEggRefactor() throws NullValueException {
        Boolean bool = this.enableDiggEggRefactor;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public Boolean getEnableSearchEggRefactor() throws NullValueException {
        Boolean bool = this.enableSearchEggRefactor;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }
}
