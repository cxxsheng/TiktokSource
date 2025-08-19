package com.bytedance.ttcjpaysdk.code.common.nfc;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class NfcRootViewItem {
    public final String tag;
    public final View view;

    private Object[] getObjects() {
        return new Object[]{this.tag, this.view};
    }

    public final NfcRootViewItem copy(String tag, View view) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(view, "view");
        return new NfcRootViewItem(tag, view);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NfcRootViewItem) {
            return CheckNpe.checkEqual(((NfcRootViewItem) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NfcRootViewItem:%s,%s", getObjects());
    }

    public final String getTag() {
        return this.tag;
    }

    public final View getView() {
        return this.view;
    }

    public NfcRootViewItem(String tag, View view) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(view, "view");
        this.tag = tag;
        this.view = view;
    }
}
