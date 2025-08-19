package com.ss.android.ugc.aweme.shortvideo.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ImShareContactListStruct implements Serializable {
    public final ArrayList<ImShareContactStruct> data;

    public final ImShareContactListStruct copy(ArrayList<ImShareContactStruct> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new ImShareContactListStruct(data);
    }

    public final ArrayList<ImShareContactStruct> getData() {
        return this.data;
    }

    public int hashCode() {
        return Objects.hash(this.data);
    }

    public String toString() {
        return CheckNpe.toStringFormat("ImShareContactListStruct:%s", this.data);
    }

    public ImShareContactListStruct(ArrayList<ImShareContactStruct> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImShareContactListStruct)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((ImShareContactListStruct) obj).data}, new Object[]{this.data});
    }
}
