package com.bytedance.android.xr.business.helper.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class XrDebugHelperConfig {
    public final ArrayList<String> email_list;

    private Object[] getObjects() {
        return new Object[]{this.email_list};
    }

    public final XrDebugHelperConfig copy(ArrayList<String> email_list) {
        Intrinsics.checkNotNullParameter(email_list, "email_list");
        return new XrDebugHelperConfig(email_list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof XrDebugHelperConfig) {
            return CheckNpe.checkEqual(((XrDebugHelperConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("XrDebugHelperConfig:%s", getObjects());
    }

    public final ArrayList<String> getEmail_list() {
        return this.email_list;
    }

    public XrDebugHelperConfig() {
        this(new ArrayList());
    }

    public XrDebugHelperConfig(ArrayList<String> email_list) {
        Intrinsics.checkNotNullParameter(email_list, "email_list");
        this.email_list = email_list;
    }
}
