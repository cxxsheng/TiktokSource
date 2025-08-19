package com.bytedance.iesgurd.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class DeploymentsData {

    @SerializedName("target_channels")
    public List<String> channels;

    @SerializedName("group_names")
    public List<String> groups;

    private Object[] getObjects() {
        return new Object[]{this.groups, this.channels};
    }

    public final DeploymentsData copy(List<String> list, List<String> list2) {
        return new DeploymentsData(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DeploymentsData) {
            return CheckNpe.checkEqual(((DeploymentsData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DeploymentsData:%s,%s", getObjects());
    }

    public final List<String> getChannels() {
        return this.channels;
    }

    public final List<String> getGroups() {
        return this.groups;
    }

    public final String getSortString() {
        StringBuilder sb = new StringBuilder();
        List<String> list = this.groups;
        if (list != null) {
            sb.append(CollectionsKt___CollectionsKt.sorted(list).toString());
        }
        List<String> list2 = this.channels;
        if (list2 != null) {
            sb.append(CollectionsKt___CollectionsKt.sorted(list2).toString());
        }
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
        return string;
    }

    public final void setChannels(List<String> list) {
        this.channels = list;
    }

    public final void setGroups(List<String> list) {
        this.groups = list;
    }

    public DeploymentsData(List<String> list, List<String> list2) {
        this.groups = list;
        this.channels = list2;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isHit(java.util.List<java.lang.String> r5, java.lang.String r6) {
        /*
            r4 = this;
            java.util.List<java.lang.String> r0 = r4.groups
            r3 = 0
            if (r0 == 0) goto Lb
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L17
        Lb:
            java.util.List<java.lang.String> r0 = r4.channels
            if (r0 == 0) goto L15
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L17
        L15:
            r3 = 1
        L16:
            return r3
        L17:
            if (r6 == 0) goto L31
            java.util.List<java.lang.String> r0 = r4.channels
            if (r0 == 0) goto L31
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L31
            java.util.List<java.lang.String> r0 = r4.channels
            if (r0 != 0) goto L2a
            kotlin.jvm.internal.Intrinsics.throwNpe()
        L2a:
            boolean r0 = r0.contains(r6)
            if (r0 == 0) goto L31
            goto L15
        L31:
            if (r5 == 0) goto L16
            java.util.List<java.lang.String> r0 = r4.groups
            if (r0 == 0) goto L16
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L16
            java.util.List<java.lang.String> r0 = r4.groups
            if (r0 != 0) goto L44
            kotlin.jvm.internal.Intrinsics.throwNpe()
        L44:
            java.util.Iterator r2 = r0.iterator()
        L48:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L63
            java.lang.Object r1 = r2.next()
            boolean r0 = r5.contains(r1)
            if (r0 == 0) goto L48
        L58:
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            if (r1 == 0) goto L16
            int r0 = r1.length()
            if (r0 != 0) goto L15
            return r3
        L63:
            r1 = 0
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.iesgurd.model.DeploymentsData.isHit(java.util.List, java.lang.String):boolean");
    }
}
