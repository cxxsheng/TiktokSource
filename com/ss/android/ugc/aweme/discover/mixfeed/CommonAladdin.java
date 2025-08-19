package com.ss.android.ugc.aweme.discover.mixfeed;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class CommonAladdin implements Serializable {

    @SerializedName("attached_info")
    public AttachedInfo attachedInfo;

    @SerializedName("extended_displays")
    public List<String> extendedDisplays;

    @SerializedName("display")
    public String display = "";

    @SerializedName("ala_src")
    public String alaSrc = "";

    @SerializedName("doc_id")
    public String docId = "";

    public final String getAlaSrc() {
        return this.alaSrc;
    }

    public final AttachedInfo getAttachedInfo() {
        return this.attachedInfo;
    }

    public final String getDisplay() {
        return this.display;
    }

    public final String getDocId() {
        return this.docId;
    }

    public final List<String> getExtendedDisplays() {
        return this.extendedDisplays;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        String str = this.display;
        int iHashCode5 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.alaSrc;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str3 = this.docId;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        AttachedInfo attachedInfo = this.attachedInfo;
        if (attachedInfo != null) {
            iHashCode4 = attachedInfo.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        List<String> list = this.extendedDisplays;
        if (list != null) {
            iHashCode5 = list.hashCode();
        }
        return i4 + iHashCode5;
    }

    public final void setAlaSrc(String str) {
        this.alaSrc = str;
    }

    public final void setAttachedInfo(AttachedInfo attachedInfo) {
        this.attachedInfo = attachedInfo;
    }

    public final void setDisplay(String str) {
        this.display = str;
    }

    public final void setDocId(String str) {
        this.docId = str;
    }

    public final void setExtendedDisplays(List<String> list) {
        this.extendedDisplays = list;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(CommonAladdin.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.CommonAladdin");
        CommonAladdin commonAladdin = (CommonAladdin) obj;
        if (Intrinsics.areEqual(this.display, commonAladdin.display) && Intrinsics.areEqual(this.alaSrc, commonAladdin.alaSrc) && Intrinsics.areEqual(this.docId, commonAladdin.docId) && Intrinsics.areEqual(this.attachedInfo, commonAladdin.attachedInfo) && Intrinsics.areEqual(this.extendedDisplays, commonAladdin.extendedDisplays)) {
            return true;
        }
        return false;
    }
}
