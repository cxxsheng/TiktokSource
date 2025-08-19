package com.bytedance.iesgurd.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes26.dex */
public final class CleanTask {

    @SerializedName("clean_packages")
    public final List<Long> cleanPackages;

    @SerializedName("close_packages")
    public final List<Long> closePackages;

    @SerializedName("forbidden_packages")
    public final List<Long> forbiddenPackages;

    @SerializedName("unforbidden_packages")
    public final List<Long> unforbiddenPackages;

    public final List<Long> getCleanPackages() {
        return this.cleanPackages;
    }

    public final List<Long> getClosePackages() {
        return this.closePackages;
    }

    public final List<Long> getForbiddenPackages() {
        return this.forbiddenPackages;
    }

    public final List<Long> getUnforbiddenPackages() {
        return this.unforbiddenPackages;
    }
}
