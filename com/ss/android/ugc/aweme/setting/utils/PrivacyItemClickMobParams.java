package com.ss.android.ugc.aweme.setting.utils;

import X.C820250Vzo;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes13.dex */
public final class PrivacyItemClickMobParams implements Serializable {
    public String enterFrom;
    public String enterMethod = null;
    public Boolean fromStatus;
    public String previousPage;
    public Boolean toStatus;

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final Boolean getFromStatus() {
        return this.fromStatus;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final Boolean getToStatus() {
        return this.toStatus;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setFromStatus(Boolean bool) {
        this.fromStatus = bool;
    }

    public final void setPreviousPage(String str) {
        this.previousPage = str;
    }

    public final void setToStatus(Boolean bool) {
        this.toStatus = bool;
    }

    public PrivacyItemClickMobParams(C820250Vzo c820250Vzo, DefaultConstructorMarker defaultConstructorMarker) {
        this.enterFrom = c820250Vzo.LIZ;
        this.previousPage = c820250Vzo.LIZIZ;
        this.fromStatus = c820250Vzo.LIZJ;
        this.toStatus = c820250Vzo.LIZLLL;
    }
}
