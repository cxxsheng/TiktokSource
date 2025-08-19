package com.ss.android.ugc.aweme.im.business.sharemergepage;

import X.C574770MZk;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareMergeOpenPath implements Serializable {
    public static final C574770MZk Companion = new C574770MZk();

    @SerializedName("list")
    public final ArrayList<OpenPathItem> list;

    public final ShareMergeOpenPath copy(ArrayList<OpenPathItem> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return new ShareMergeOpenPath(list);
    }

    public final ArrayList<OpenPathItem> getList() {
        return this.list;
    }

    public int hashCode() {
        return Objects.hash(this.list);
    }

    public String toString() {
        return CheckNpe.toStringFormat("ShareMergeOpenPath:%s", this.list);
    }

    public ShareMergeOpenPath(ArrayList<OpenPathItem> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.list = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareMergeOpenPath)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((ShareMergeOpenPath) obj).list}, new Object[]{this.list});
    }
}
