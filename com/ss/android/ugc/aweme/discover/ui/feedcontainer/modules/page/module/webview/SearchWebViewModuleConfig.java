package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.webview;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class SearchWebViewModuleConfig implements Serializable {

    @SerializedName("is_handle_web_view_scroll_conflict")
    public Boolean isHandleScrollConflict = Boolean.FALSE;

    public final Boolean isHandleScrollConflict() {
        return this.isHandleScrollConflict;
    }

    public final void setHandleScrollConflict(Boolean bool) {
        this.isHandleScrollConflict = bool;
    }
}
