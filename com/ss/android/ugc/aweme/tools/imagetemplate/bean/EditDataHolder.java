package com.ss.android.ugc.aweme.tools.imagetemplate.bean;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class EditDataHolder implements Serializable {
    public final String editDataPath;
    public final String originImgPath;
    public final TemplateData template;

    public final Object[] LIZ() {
        return new Object[]{this.editDataPath, this.template, this.originImgPath};
    }

    public final EditDataHolder copy(String editDataPath, TemplateData template, String originImgPath) {
        Intrinsics.checkNotNullParameter(editDataPath, "editDataPath");
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(originImgPath, "originImgPath");
        return new EditDataHolder(editDataPath, template, originImgPath);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EditDataHolder) {
            return CheckNpe.checkEqual(((EditDataHolder) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EditDataHolder:%s,%s,%s", LIZ());
    }

    public final String getEditDataPath() {
        return this.editDataPath;
    }

    public final String getOriginImgPath() {
        return this.originImgPath;
    }

    public final TemplateData getTemplate() {
        return this.template;
    }

    public EditDataHolder(String editDataPath, TemplateData template, String originImgPath) {
        Intrinsics.checkNotNullParameter(editDataPath, "editDataPath");
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(originImgPath, "originImgPath");
        this.editDataPath = editDataPath;
        this.template = template;
        this.originImgPath = originImgPath;
    }
}
