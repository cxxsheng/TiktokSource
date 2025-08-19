package com.ss.android.ugc.aweme.tools.imagetemplate.bean;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class TemplateData implements Serializable {
    public final String mediaId;
    public final String templateId;

    public final Object[] LIZ() {
        return new Object[]{this.templateId, this.mediaId};
    }

    public final TemplateData copy(String templateId, String mediaId) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        return new TemplateData(templateId, mediaId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TemplateData) {
            return CheckNpe.checkEqual(((TemplateData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TemplateData:%s,%s", LIZ());
    }

    public final String getMediaId() {
        return this.mediaId;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public TemplateData(String templateId, String mediaId) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        this.templateId = templateId;
        this.mediaId = mediaId;
    }
}
