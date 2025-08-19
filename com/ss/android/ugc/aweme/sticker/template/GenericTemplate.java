package com.ss.android.ugc.aweme.sticker.template;

import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class GenericTemplate extends Effect {

    @SerializedName("filePath")
    public String filePath;

    @SerializedName("generic_template_model")
    public CKGenericTemplateModel genericTemplateModel;

    @SerializedName("task")
    public volatile TaskStatus task;

    public final GenericTemplate copy(CKGenericTemplateModel cKGenericTemplateModel) {
        return new GenericTemplate(cKGenericTemplateModel);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.Effect
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GenericTemplate) && Intrinsics.areEqual(this.genericTemplateModel, ((GenericTemplate) obj).genericTemplateModel);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.Effect
    public int hashCode() {
        CKGenericTemplateModel cKGenericTemplateModel = this.genericTemplateModel;
        if (cKGenericTemplateModel == null) {
            return 0;
        }
        return cKGenericTemplateModel.hashCode();
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.Effect
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericTemplate(genericTemplateModel=");
        sb.append(this.genericTemplateModel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final CKGenericTemplateModel getGenericTemplateModel() {
        return this.genericTemplateModel;
    }

    public final TaskStatus getTask() {
        return this.task;
    }

    public GenericTemplate() {
        this(null);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.Effect
    public String getEffectId() {
        String template_id;
        CKGenericTemplateModel cKGenericTemplateModel = this.genericTemplateModel;
        if (cKGenericTemplateModel == null || (template_id = cKGenericTemplateModel.getTemplate_id()) == null) {
            return "";
        }
        return template_id;
    }

    public final boolean preprocessFailed() {
        TaskStatus taskStatus = this.task;
        if (taskStatus == null || !taskStatus.LJFF()) {
            return false;
        }
        return true;
    }

    public final boolean isApplying() {
        Status status;
        TaskStatus taskStatus = this.task;
        if (taskStatus != null) {
            status = taskStatus.getStatus();
        } else {
            status = null;
        }
        if (status == Status.APPLY_START) {
            return true;
        }
        return false;
    }

    public final void setGenericTemplateModel(CKGenericTemplateModel cKGenericTemplateModel) {
        this.genericTemplateModel = cKGenericTemplateModel;
    }

    public final void setTask(TaskStatus taskStatus) {
        this.task = taskStatus;
    }

    public final void setFilePath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.filePath = str;
    }

    @Override // com.ss.android.ugc.effectmanager.effect.model.Effect
    public void setEffectId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        CKGenericTemplateModel cKGenericTemplateModel = this.genericTemplateModel;
        if (cKGenericTemplateModel != null) {
            cKGenericTemplateModel.setTemplate_id(value);
        }
    }

    public GenericTemplate(CKGenericTemplateModel cKGenericTemplateModel) {
        super("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        this.genericTemplateModel = cKGenericTemplateModel;
        this.filePath = "";
    }
}
