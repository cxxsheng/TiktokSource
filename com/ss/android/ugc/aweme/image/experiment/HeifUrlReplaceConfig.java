package com.ss.android.ugc.aweme.image.experiment;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes32.dex */
public final class HeifUrlReplaceConfig {

    @SerializedName("image_fmt_transform_status")
    public Boolean enable = Boolean.FALSE;

    @SerializedName("image_fmt_transform_prefer")
    public String extension = "";

    @SerializedName("image_fmt_templates")
    public List<String> imageTemplates = new ArrayList();

    @SerializedName("replaced_extensions")
    public List<String> replacedExtensions = new ArrayList();

    public final Boolean getEnable() {
        return this.enable;
    }

    public final String getExtension() {
        return this.extension;
    }

    public final List<String> getImageTemplates() {
        return this.imageTemplates;
    }

    public final List<String> getReplacedExtensions() {
        return this.replacedExtensions;
    }

    public final void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public final void setExtension(String str) {
        this.extension = str;
    }

    public final void setImageTemplates(List<String> list) {
        this.imageTemplates = list;
    }

    public final void setReplacedExtensions(List<String> list) {
        this.replacedExtensions = list;
    }
}
