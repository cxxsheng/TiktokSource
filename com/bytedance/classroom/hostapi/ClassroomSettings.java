package com.bytedance.classroom.hostapi;

import X.C527260KfJ;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("aweme_classroom")
/* loaded from: classes5.dex */
public final class ClassroomSettings {
    public static final ClassroomSettings INSTANCE = new ClassroomSettings();
    public static final C527260KfJ LIZ = (C527260KfJ) SettingsManager.getInstance().getValueSafely("aweme_classroom", C527260KfJ.class, new C527260KfJ(null, null, null));

    /* loaded from: classes.dex */
    public static final class AiSubtitle {

        @SerializedName("enable")
        public final boolean LIZ;

        @SerializedName("exclude_uids")
        public final List<String> LIZIZ;

        @SerializedName("exclude_course_ids")
        public final List<String> LIZJ;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AiSubtitle)) {
                return false;
            }
            AiSubtitle aiSubtitle = (AiSubtitle) obj;
            return this.LIZ == aiSubtitle.LIZ && Intrinsics.areEqual(this.LIZIZ, aiSubtitle.LIZIZ) && Intrinsics.areEqual(this.LIZJ, aiSubtitle.LIZJ);
        }

        public final int hashCode() {
            int i = (this.LIZ ? 1231 : 1237) * 31;
            List<String> list = this.LIZIZ;
            int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
            List<String> list2 = this.LIZJ;
            return iHashCode + (list2 != null ? list2.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AiSubtitle(enable=");
            sb.append(this.LIZ);
            sb.append(", excludeUids=");
            sb.append(this.LIZIZ);
            sb.append(", excludeCourseIds=");
            sb.append(this.LIZJ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final boolean getEnable() {
            return this.LIZ;
        }

        public final List<String> getExcludeCourseIds() {
            return this.LIZJ;
        }

        public final List<String> getExcludeUids() {
            return this.LIZIZ;
        }

        public AiSubtitle(boolean z, List<String> list, List<String> list2) {
            this.LIZ = z;
            this.LIZIZ = list;
            this.LIZJ = list2;
        }
    }

    /* loaded from: classes45.dex */
    public static final class KnowledgeSchema {

        @SerializedName("desk_schema")
        public final String deskSchema;

        @SerializedName("douyin_group_schema")
        public final String douyinGroupSchema;

        @SerializedName("note_schema")
        public final String noteSchema;

        @SerializedName("xuelang_group_schema")
        public final String xuelangGroupSchema;

        public final KnowledgeSchema copy(String str, String str2, String str3, String str4) {
            return new KnowledgeSchema(str, str2, str3, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof KnowledgeSchema)) {
                return false;
            }
            KnowledgeSchema knowledgeSchema = (KnowledgeSchema) obj;
            return Intrinsics.areEqual(this.noteSchema, knowledgeSchema.noteSchema) && Intrinsics.areEqual(this.douyinGroupSchema, knowledgeSchema.douyinGroupSchema) && Intrinsics.areEqual(this.xuelangGroupSchema, knowledgeSchema.xuelangGroupSchema) && Intrinsics.areEqual(this.deskSchema, knowledgeSchema.deskSchema);
        }

        public int hashCode() {
            String str = this.noteSchema;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.douyinGroupSchema;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.xuelangGroupSchema;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.deskSchema;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("KnowledgeSchema(noteSchema=");
            sb.append(this.noteSchema);
            sb.append(", douyinGroupSchema=");
            sb.append(this.douyinGroupSchema);
            sb.append(", xuelangGroupSchema=");
            sb.append(this.xuelangGroupSchema);
            sb.append(", deskSchema=");
            sb.append(this.deskSchema);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getDeskSchema() {
            return this.deskSchema;
        }

        public final String getDouyinGroupSchema() {
            return this.douyinGroupSchema;
        }

        public final String getNoteSchema() {
            return this.noteSchema;
        }

        public final String getXuelangGroupSchema() {
            return this.xuelangGroupSchema;
        }

        public KnowledgeSchema(String str, String str2, String str3, String str4) {
            this.noteSchema = str;
            this.douyinGroupSchema = str2;
            this.xuelangGroupSchema = str3;
            this.deskSchema = str4;
        }
    }

    public final AiSubtitle getAiSubtitle() {
        C527260KfJ c527260KfJ = LIZ;
        if (c527260KfJ != null) {
            return c527260KfJ.LIZ();
        }
        return null;
    }

    public final KnowledgeSchema getKnowledgeSchema() {
        C527260KfJ c527260KfJ = LIZ;
        if (c527260KfJ != null) {
            return c527260KfJ.LIZIZ();
        }
        return null;
    }
}
