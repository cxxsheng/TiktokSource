package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.search.model.ColorModel;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class ViewLayoutModuleConfig implements Serializable {

    @SerializedName("background_color")
    public final ColorModel backgroundColor;

    public final ColorModel getBackgroundColor() {
        return this.backgroundColor;
    }
}
