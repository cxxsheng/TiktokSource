package com.ss.android.ugc.aweme.services.external.ui;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class LiveParams implements Serializable {
    public Boolean clearDialogShowNeed;
    public Boolean disablePreFetch;
    public String fromType;
    public Boolean onlyShowLiveTab;
    public String sourceParams;

    public final Boolean getClearDialogShowNeed() {
        return this.clearDialogShowNeed;
    }

    public final Boolean getDisablePreFetch() {
        return this.disablePreFetch;
    }

    public final String getFromType() {
        return this.fromType;
    }

    public final Boolean getOnlyShowLiveTab() {
        return this.onlyShowLiveTab;
    }

    public final String getSourceParams() {
        return this.sourceParams;
    }

    public final void setClearDialogShowNeed(Boolean bool) {
        this.clearDialogShowNeed = bool;
    }

    public final void setDisablePreFetch(Boolean bool) {
        this.disablePreFetch = bool;
    }

    public final void setOnlyShowLiveTab(Boolean bool) {
        this.onlyShowLiveTab = bool;
    }

    public final void setSourceParams(String str) {
        this.sourceParams = str;
    }

    public final void setFromType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fromType = str;
    }

    public LiveParams(String str, Boolean bool) {
        this(str, bool, null, "", Boolean.FALSE);
    }

    public LiveParams(String str, Boolean bool, Boolean bool2) {
        this(str, bool, bool2, "", Boolean.FALSE);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveParams(String str, Boolean bool, Boolean bool2, String fromType) {
        this(str, bool, bool2, fromType, Boolean.FALSE);
        Intrinsics.checkNotNullParameter(fromType, "fromType");
    }

    public LiveParams(String str, Boolean bool, Boolean bool2, String fromType, Boolean bool3) {
        Intrinsics.checkNotNullParameter(fromType, "fromType");
        this.sourceParams = str;
        this.onlyShowLiveTab = bool;
        this.clearDialogShowNeed = bool2;
        this.fromType = fromType;
        this.disablePreFetch = bool3;
    }
}
