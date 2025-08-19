package com.ss.android.ugc.aweme.services.publish;

import android.widget.LinearLayout;

/* loaded from: classes38.dex */
public final class AVPublishExtensionUIContainer {
    public final LinearLayout extensionWidgetContainer;
    public final boolean useContainer;

    public final LinearLayout getExtensionWidgetContainer() {
        return this.extensionWidgetContainer;
    }

    public final boolean getUseContainer() {
        return this.useContainer;
    }

    public AVPublishExtensionUIContainer(boolean z, LinearLayout linearLayout) {
        this.useContainer = z;
        this.extensionWidgetContainer = linearLayout;
    }
}
