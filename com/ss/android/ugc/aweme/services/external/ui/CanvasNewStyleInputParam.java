package com.ss.android.ugc.aweme.services.external.ui;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CanvasNewStyleInputParam implements Serializable {
    public String awMeTitle;
    public List<String> backgroundPath;
    public String effectId;
    public String effectStyleIndex;
    public String userName;

    private Object[] getObjects() {
        return new Object[]{this.userName, this.awMeTitle};
    }

    public final CanvasNewStyleInputParam copy(String userName, String awMeTitle) {
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(awMeTitle, "awMeTitle");
        return new CanvasNewStyleInputParam(userName, awMeTitle);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CanvasNewStyleInputParam) {
            return CheckNpe.checkEqual(((CanvasNewStyleInputParam) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CanvasNewStyleInputParam:%s,%s", getObjects());
    }

    public final String getAwMeTitle() {
        return this.awMeTitle;
    }

    public final List<String> getBackgroundPath() {
        return this.backgroundPath;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final String getEffectStyleIndex() {
        return this.effectStyleIndex;
    }

    public final String getUserName() {
        return this.userName;
    }

    public CanvasNewStyleInputParam() {
        this("", "");
    }

    public final void setBackgroundPath(List<String> list) {
        this.backgroundPath = list;
    }

    public final void setEffectId(String str) {
        this.effectId = str;
    }

    public final void setEffectStyleIndex(String str) {
        this.effectStyleIndex = str;
    }

    public final void setAwMeTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.awMeTitle = str;
    }

    public final void setUserName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userName = str;
    }

    public CanvasNewStyleInputParam(String userName, String awMeTitle) {
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(awMeTitle, "awMeTitle");
        this.userName = userName;
        this.awMeTitle = awMeTitle;
        this.effectId = "";
    }
}
