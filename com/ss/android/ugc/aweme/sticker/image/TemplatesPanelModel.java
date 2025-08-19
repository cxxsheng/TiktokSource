package com.ss.android.ugc.aweme.sticker.image;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TemplatesPanelModel implements Serializable {

    @SerializedName("default_data")
    public DefaultTemplates defaultTemplates;

    public final TemplatesPanelModel copy(DefaultTemplates defaultTemplates) {
        return new TemplatesPanelModel(defaultTemplates);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TemplatesPanelModel) && Intrinsics.areEqual(this.defaultTemplates, ((TemplatesPanelModel) obj).defaultTemplates);
    }

    public int hashCode() {
        DefaultTemplates defaultTemplates = this.defaultTemplates;
        if (defaultTemplates == null) {
            return 0;
        }
        return defaultTemplates.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplatesPanelModel(defaultTemplates=");
        sb.append(this.defaultTemplates);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final DefaultTemplates getDefaultTemplates() {
        return this.defaultTemplates;
    }

    public TemplatesPanelModel() {
        this(null);
    }

    public final void setDefaultTemplates(DefaultTemplates defaultTemplates) {
        this.defaultTemplates = defaultTemplates;
    }

    public TemplatesPanelModel(DefaultTemplates defaultTemplates) {
        this.defaultTemplates = defaultTemplates;
    }
}
