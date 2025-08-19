package com.bytedance.android.xr.xrsdk_api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ToastBody {
    public final String text;

    private Object[] getObjects() {
        return new Object[]{this.text};
    }

    public final ToastBody copy(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new ToastBody(text);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ToastBody) {
            return CheckNpe.checkEqual(((ToastBody) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ToastBody:%s", getObjects());
    }

    public final String getText() {
        return this.text;
    }

    public ToastBody(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
    }
}
