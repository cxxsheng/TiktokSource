package com.bytedance.android.shopping.collect.repo.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CollectParams implements Serializable {

    @SerializedName("collect_experiment_value")
    public int collectExperimentValue;

    @SerializedName("ecom_scene_id")
    public final String ecomSceneId;

    @SerializedName("guest_uid")
    public final String guestUid;

    @SerializedName("is_from_personal")
    public boolean isFromPersonal;

    @SerializedName("monitor_id")
    public String monitorId;

    @SerializedName("previous_page")
    public String previousPage;

    @SerializedName("sec_uid")
    public final String secUid;

    @SerializedName("session_id")
    public String session_id;

    @SerializedName("uid")
    public final String uid;

    public final CollectParams copy(String secUid, String uid, String guestUid, String ecomSceneId, String monitorId, String previousPage, boolean z, String str, int i) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(guestUid, "guestUid");
        Intrinsics.checkNotNullParameter(ecomSceneId, "ecomSceneId");
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        return new CollectParams(secUid, uid, guestUid, ecomSceneId, monitorId, previousPage, z, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectParams)) {
            return false;
        }
        CollectParams collectParams = (CollectParams) obj;
        return Intrinsics.areEqual(this.secUid, collectParams.secUid) && Intrinsics.areEqual(this.uid, collectParams.uid) && Intrinsics.areEqual(this.guestUid, collectParams.guestUid) && Intrinsics.areEqual(this.ecomSceneId, collectParams.ecomSceneId) && Intrinsics.areEqual(this.monitorId, collectParams.monitorId) && Intrinsics.areEqual(this.previousPage, collectParams.previousPage) && this.isFromPersonal == collectParams.isFromPersonal && Intrinsics.areEqual(this.session_id, collectParams.session_id) && this.collectExperimentValue == collectParams.collectExperimentValue;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.secUid.hashCode() * 31) + this.uid.hashCode()) * 31) + this.guestUid.hashCode()) * 31) + this.ecomSceneId.hashCode()) * 31) + this.monitorId.hashCode()) * 31) + this.previousPage.hashCode()) * 31) + (this.isFromPersonal ? 1231 : 1237)) * 31;
        String str = this.session_id;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.collectExperimentValue;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollectParams(secUid=");
        sb.append(this.secUid);
        sb.append(", uid=");
        sb.append(this.uid);
        sb.append(", guestUid=");
        sb.append(this.guestUid);
        sb.append(", ecomSceneId=");
        sb.append(this.ecomSceneId);
        sb.append(", monitorId=");
        sb.append(this.monitorId);
        sb.append(", previousPage=");
        sb.append(this.previousPage);
        sb.append(", isFromPersonal=");
        sb.append(this.isFromPersonal);
        sb.append(", session_id=");
        sb.append(this.session_id);
        sb.append(", collectExperimentValue=");
        sb.append(this.collectExperimentValue);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCollectExperimentValue() {
        return this.collectExperimentValue;
    }

    public final String getEcomSceneId() {
        return this.ecomSceneId;
    }

    public final String getGuestUid() {
        return this.guestUid;
    }

    public final String getMonitorId() {
        return this.monitorId;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final String getSession_id() {
        return this.session_id;
    }

    public final String getUid() {
        return this.uid;
    }

    public final boolean isFromPersonal() {
        return this.isFromPersonal;
    }

    public CollectParams() {
        this("", "", "", "", "", "", false, "none", 0);
    }

    public final void setCollectExperimentValue(int i) {
        this.collectExperimentValue = i;
    }

    public final void setFromPersonal(boolean z) {
        this.isFromPersonal = z;
    }

    public final void setSession_id(String str) {
        this.session_id = str;
    }

    public final void setMonitorId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.monitorId = str;
    }

    public final void setPreviousPage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.previousPage = str;
    }

    public CollectParams(String secUid, String uid, String guestUid, String ecomSceneId, String monitorId, String previousPage, boolean z, String str, int i) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(guestUid, "guestUid");
        Intrinsics.checkNotNullParameter(ecomSceneId, "ecomSceneId");
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        this.secUid = secUid;
        this.uid = uid;
        this.guestUid = guestUid;
        this.ecomSceneId = ecomSceneId;
        this.monitorId = monitorId;
        this.previousPage = previousPage;
        this.isFromPersonal = z;
        this.session_id = str;
        this.collectExperimentValue = i;
    }
}
