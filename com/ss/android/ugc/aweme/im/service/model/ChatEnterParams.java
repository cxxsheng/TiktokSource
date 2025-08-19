package com.ss.android.ugc.aweme.im.service.model;

import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ChatEnterParams implements Serializable {
    public boolean autoFocus;
    public boolean enterChatWithFloatMode;
    public Map<String, String> mobParams = new LinkedHashMap();
    public boolean searchAutoFocus;
    public boolean withFastEmoji;

    public final boolean getAutoFocus() {
        return this.autoFocus;
    }

    public final boolean getEnterChatWithFloatMode() {
        return this.enterChatWithFloatMode;
    }

    public final Map<String, String> getMobParams() {
        return this.mobParams;
    }

    public final boolean getSearchAutoFocus() {
        return this.searchAutoFocus;
    }

    public final boolean getWithFastEmoji() {
        return this.withFastEmoji;
    }

    public final void setAutoFocus(boolean z) {
        this.autoFocus = z;
    }

    public final void setEnterChatWithFloatMode(boolean z) {
        this.enterChatWithFloatMode = z;
    }

    public final void setSearchAutoFocus(boolean z) {
        this.searchAutoFocus = z;
    }

    public final void setWithFastEmoji(boolean z) {
        this.withFastEmoji = z;
    }

    public final void setMobParams(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.mobParams = map;
    }
}
