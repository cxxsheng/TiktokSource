package com.bytedance.bdp.serviceapi.defaults.ui.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CustomDialogContentData {
    public final String desc;
    public final String icon;
    public final String id;

    private Object[] getObjects() {
        return new Object[]{this.id, this.icon, this.desc};
    }

    public final CustomDialogContentData copy(String id, String icon, String desc) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(desc, "desc");
        return new CustomDialogContentData(id, icon, desc);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CustomDialogContentData) {
            return CheckNpe.checkEqual(((CustomDialogContentData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CustomDialogContentData:%s,%s,%s", getObjects());
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getId() {
        return this.id;
    }

    public CustomDialogContentData(String id, String icon, String desc) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.id = id;
        this.icon = icon;
        this.desc = desc;
    }
}
