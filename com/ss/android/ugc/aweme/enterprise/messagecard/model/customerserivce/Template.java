package com.ss.android.ugc.aweme.enterprise.messagecard.model.customerserivce;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class Template implements Serializable {

    @SerializedName("modules")
    public final List<Module> modules;

    @SerializedName("template_key")
    public final String templateKey;

    public final Template copy(String str, List<Module> list) {
        return new Template(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Template)) {
            return false;
        }
        Template template = (Template) obj;
        return Intrinsics.areEqual(this.templateKey, template.templateKey) && Intrinsics.areEqual(this.modules, template.modules);
    }

    public int hashCode() {
        String str = this.templateKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Module> list = this.modules;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Template(templateKey=");
        sb.append(this.templateKey);
        sb.append(", modules=");
        sb.append(this.modules);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Module> getModules() {
        return this.modules;
    }

    public final String getTemplateKey() {
        return this.templateKey;
    }

    public Template() {
        this(null, null);
    }

    public Template(String str, List<Module> list) {
        this.templateKey = str;
        this.modules = list;
    }
}
