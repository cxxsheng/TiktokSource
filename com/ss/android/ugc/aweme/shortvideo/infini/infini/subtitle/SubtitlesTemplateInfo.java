package com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SubtitlesTemplateInfo implements Serializable {

    @SerializedName("content_json")
    public final String contentJson;

    @SerializedName("depend_string")
    public final String dependString;

    @SerializedName("effect")
    public final Effect effect;

    @SerializedName("res_id")
    public final List<String> resId;

    @SerializedName("res_path")
    public final List<String> resPath;

    public final SubtitlesTemplateInfo copy(Effect effect, String dependString, List<String> resId, List<String> resPath, String str) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(dependString, "dependString");
        Intrinsics.checkNotNullParameter(resId, "resId");
        Intrinsics.checkNotNullParameter(resPath, "resPath");
        return new SubtitlesTemplateInfo(effect, dependString, resId, resPath, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubtitlesTemplateInfo)) {
            return false;
        }
        SubtitlesTemplateInfo subtitlesTemplateInfo = (SubtitlesTemplateInfo) obj;
        return Intrinsics.areEqual(this.effect, subtitlesTemplateInfo.effect) && Intrinsics.areEqual(this.dependString, subtitlesTemplateInfo.dependString) && Intrinsics.areEqual(this.resId, subtitlesTemplateInfo.resId) && Intrinsics.areEqual(this.resPath, subtitlesTemplateInfo.resPath) && Intrinsics.areEqual(this.contentJson, subtitlesTemplateInfo.contentJson);
    }

    public int hashCode() {
        int iHashCode = ((((((this.effect.hashCode() * 31) + this.dependString.hashCode()) * 31) + this.resId.hashCode()) * 31) + this.resPath.hashCode()) * 31;
        String str = this.contentJson;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubtitlesTemplateInfo(effect=");
        sb.append(this.effect);
        sb.append(", dependString=");
        sb.append(this.dependString);
        sb.append(", resId=");
        sb.append(this.resId);
        sb.append(", resPath=");
        sb.append(this.resPath);
        sb.append(", contentJson=");
        sb.append(this.contentJson);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getContentJson() {
        return this.contentJson;
    }

    public final String getDependString() {
        return this.dependString;
    }

    public final Effect getEffect() {
        return this.effect;
    }

    public final List<String> getResId() {
        return this.resId;
    }

    public final List<String> getResPath() {
        return this.resPath;
    }

    public SubtitlesTemplateInfo(Effect effect, String dependString, List<String> resId, List<String> resPath, String str) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(dependString, "dependString");
        Intrinsics.checkNotNullParameter(resId, "resId");
        Intrinsics.checkNotNullParameter(resPath, "resPath");
        this.effect = effect;
        this.dependString = dependString;
        this.resId = resId;
        this.resPath = resPath;
        this.contentJson = str;
    }
}
