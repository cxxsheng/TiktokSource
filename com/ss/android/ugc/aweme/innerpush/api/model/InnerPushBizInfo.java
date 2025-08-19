package com.ss.android.ugc.aweme.innerpush.api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class InnerPushBizInfo {
    public String imcGroup;
    public String imcType;
    public long templateID;
    public String templateTag;

    private Object[] getObjects() {
        return new Object[]{this.templateTag, Long.valueOf(this.templateID), this.imcGroup, this.imcType};
    }

    public final InnerPushBizInfo copy(String templateTag, long j, String imcGroup, String imcType) {
        Intrinsics.checkNotNullParameter(templateTag, "templateTag");
        Intrinsics.checkNotNullParameter(imcGroup, "imcGroup");
        Intrinsics.checkNotNullParameter(imcType, "imcType");
        return new InnerPushBizInfo(templateTag, j, imcGroup, imcType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InnerPushBizInfo) {
            return CheckNpe.checkEqual(((InnerPushBizInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("InnerPushBizInfo:%s,%s,%s,%s", getObjects());
    }

    public final String getImcGroup() {
        return this.imcGroup;
    }

    public final String getImcType() {
        return this.imcType;
    }

    public final long getTemplateID() {
        return this.templateID;
    }

    public final String getTemplateTag() {
        return this.templateTag;
    }

    public InnerPushBizInfo() {
        this("", 0L, "", "");
    }

    public final void setTemplateID(long j) {
        this.templateID = j;
    }

    public final void setImcGroup(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imcGroup = str;
    }

    public final void setImcType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imcType = str;
    }

    public final void setTemplateTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.templateTag = str;
    }

    public InnerPushBizInfo(String templateTag, long j, String imcGroup, String imcType) {
        Intrinsics.checkNotNullParameter(templateTag, "templateTag");
        Intrinsics.checkNotNullParameter(imcGroup, "imcGroup");
        Intrinsics.checkNotNullParameter(imcType, "imcType");
        this.templateTag = templateTag;
        this.templateID = j;
        this.imcGroup = imcGroup;
        this.imcType = imcType;
    }
}
