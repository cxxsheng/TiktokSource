package com.ss.android.ugc.aweme.fund.base.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MaterialResult implements Serializable {

    @SerializedName("biz")
    public String biz;

    @SerializedName("put_scene")
    public String put_scene;

    @SerializedName("survey")
    public String survey;

    @SerializedName("survey_schema")
    public String survey_schema;

    @SerializedName("task_id")
    public String taskId;

    @SerializedName("token")
    public String token;

    @SerializedName("unique_id")
    public String uniqueId;

    @SerializedName("task_version")
    public String version;

    public final MaterialResult copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        return new MaterialResult(str, str2, str3, str4, str5, str6, str7, str8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaterialResult)) {
            return false;
        }
        MaterialResult materialResult = (MaterialResult) obj;
        return Intrinsics.areEqual(this.biz, materialResult.biz) && Intrinsics.areEqual(this.put_scene, materialResult.put_scene) && Intrinsics.areEqual(this.survey, materialResult.survey) && Intrinsics.areEqual(this.survey_schema, materialResult.survey_schema) && Intrinsics.areEqual(this.taskId, materialResult.taskId) && Intrinsics.areEqual(this.version, materialResult.version) && Intrinsics.areEqual(this.token, materialResult.token) && Intrinsics.areEqual(this.uniqueId, materialResult.uniqueId);
    }

    public int hashCode() {
        String str = this.biz;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.put_scene;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.survey;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.survey_schema;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.taskId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.version;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.token;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.uniqueId;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String getBiz() {
        return this.biz;
    }

    public final String getPut_scene() {
        return this.put_scene;
    }

    public final String getSurvey() {
        return this.survey;
    }

    public final String getSurvey_schema() {
        return this.survey_schema;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getUniqueId() {
        return this.uniqueId;
    }

    public final String getVersion() {
        return this.version;
    }

    public MaterialResult() {
        this(null, null, null, null, null, null, null, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MaterialResult(biz=");
        sb.append(this.biz);
        sb.append(", put_scene=");
        sb.append(this.put_scene);
        sb.append(", survey=");
        sb.append(this.survey);
        sb.append(", survey_schema=");
        sb.append(this.survey_schema);
        sb.append(", taskId=");
        sb.append(this.taskId);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(", token=");
        sb.append(this.token);
        sb.append(", uniqueId=");
        sb.append(this.uniqueId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setBiz(String str) {
        this.biz = str;
    }

    public final void setPut_scene(String str) {
        this.put_scene = str;
    }

    public final void setSurvey(String str) {
        this.survey = str;
    }

    public final void setSurvey_schema(String str) {
        this.survey_schema = str;
    }

    public final void setTaskId(String str) {
        this.taskId = str;
    }

    public final void setToken(String str) {
        this.token = str;
    }

    public final void setUniqueId(String str) {
        this.uniqueId = str;
    }

    public final void setVersion(String str) {
        this.version = str;
    }

    public MaterialResult(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.biz = str;
        this.put_scene = str2;
        this.survey = str3;
        this.survey_schema = str4;
        this.taskId = str5;
        this.version = str6;
        this.token = str7;
        this.uniqueId = str8;
    }
}
