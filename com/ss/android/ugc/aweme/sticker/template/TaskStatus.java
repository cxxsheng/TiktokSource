package com.ss.android.ugc.aweme.sticker.template;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class TaskStatus {

    @SerializedName("taskId")
    public final long LIZ;

    @SerializedName("templateId")
    public final String LIZIZ;

    @SerializedName("preprocessFailed")
    public final boolean LIZJ;

    @SerializedName("status")
    public final Status LIZLLL;

    @SerializedName("startTaskWithPreprocess")
    public final boolean LJ;

    @SerializedName("is_image_template")
    public final boolean LJFF;

    @SerializedName("progress_speed")
    public Float LJI;

    @SerializedName("fixed_delay_interval")
    public long LJII;

    @SerializedName("show_fail_toast")
    public boolean LJIIIIZZ;

    @SerializedName("pack")
    public String LJIIIZ;

    @SerializedName("is_aigc")
    public boolean LJIIJ;

    @SerializedName("async_in_cloud_edit")
    public boolean LJIIJJI;

    @SerializedName("from_edit")
    public boolean LJIIL;

    @SerializedName("from_memory")
    public boolean LJIILIIL;
    public final int LJIILJJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TaskStatus)) {
            return false;
        }
        TaskStatus taskStatus = (TaskStatus) obj;
        return this.LIZ == taskStatus.LIZ && Intrinsics.areEqual(this.LIZIZ, taskStatus.LIZIZ) && this.LIZJ == taskStatus.LIZJ && this.LIZLLL == taskStatus.LIZLLL && this.LJ == taskStatus.LJ && this.LJFF == taskStatus.LJFF && Intrinsics.areEqual((Object) this.LJI, (Object) taskStatus.LJI) && this.LJII == taskStatus.LJII && this.LJIIIIZZ == taskStatus.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, taskStatus.LJIIIZ) && this.LJIIJ == taskStatus.LJIIJ && this.LJIIJJI == taskStatus.LJIIJJI && this.LJIIL == taskStatus.LJIIL && this.LJIILIIL == taskStatus.LJIILIIL && this.LJIILJJIL == taskStatus.LJIILJJIL;
    }

    public int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = (((((((((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        Float f = this.LJI;
        int iHashCode2 = f == null ? 0 : f.hashCode();
        long j2 = this.LJII;
        int i2 = (((((iHashCode + iHashCode2) * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        String str2 = this.LJIIIZ;
        return ((((((((((i2 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31) + this.LJIILJJIL;
    }

    public final String toString() {
        return "TaskStatus(taskId=" + this.LIZ + ", templateId=" + this.LIZIZ + ", preprocessFailed=" + this.LIZJ + ", status=" + this.LIZLLL + ", startTaskWithPreprocess=" + this.LJ + ", isImageTemplate=" + this.LJFF + ", progressSpeed=" + this.LJI + ", fixedDelayInterval=" + this.LJII + ", showFailToast=" + this.LJIIIIZZ + ", pack=" + this.LJIIIZ + ", isAigc=" + this.LJIIJ + ", asyncAIEffect=" + this.LJIIJJI + ", fromEdit=" + this.LJIIL + ", fromMemory=" + this.LJIILIIL + ", progress=" + this.LJIILJJIL + ')';
    }

    public final boolean LIZIZ() {
        return this.LJIIJJI;
    }

    public final boolean LIZJ() {
        return this.LJIIL;
    }

    public final boolean LIZLLL() {
        return this.LJIILIIL;
    }

    public final String LJ() {
        return this.LJIIIZ;
    }

    public final boolean LJFF() {
        return this.LIZJ;
    }

    public final boolean LJI() {
        return this.LJIIIIZZ;
    }

    public final boolean LJII() {
        return this.LJIIJ;
    }

    public final long getFixedDelayInterval() {
        return this.LJII;
    }

    public final Float getProgressSpeed() {
        return this.LJI;
    }

    public final boolean getStartTaskWithPreprocess() {
        return this.LJ;
    }

    public final Status getStatus() {
        return this.LIZLLL;
    }

    public final long getTaskId() {
        return this.LIZ;
    }

    public final String getTemplateId() {
        return this.LIZIZ;
    }

    public final boolean isImageTemplate() {
        return this.LJFF;
    }

    public final boolean needRefresh() {
        if (this.LIZLLL != Status.APPLY_FAIL && !this.LIZJ) {
            return false;
        }
        return true;
    }

    public final boolean isRefreshState() {
        Status status = this.LIZLLL;
        if (status != Status.APPLY_FAIL) {
            if (this.LIZJ && status != Status.REMOVE_SUCCESS) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean isGenericPreprocessing() {
        if (this.LJFF) {
            if (this.LIZLLL.compareTo(Status.TASK_START) > 0 && this.LIZLLL.compareTo(Status.PREPROCESS_SUCCESS) < 0) {
                return true;
            }
            return false;
        }
        if (this.LIZLLL.compareTo(Status.TASK_START) > 0 && this.LIZLLL.compareTo(Status.PREPROCESS_TIMEOUT) < 0) {
            return true;
        }
        return false;
    }

    public static TaskStatus LIZ(TaskStatus taskStatus, long j, boolean z, Status status, boolean z2, boolean z3, Float f, long j2, boolean z4, String str, int i) {
        String str2;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        int i2;
        long j3 = j2;
        String str3 = str;
        Float f2 = f;
        boolean z9 = z4;
        boolean z10 = z3;
        boolean z11 = z2;
        long j4 = j;
        Status status2 = status;
        boolean z12 = z;
        if ((i & 1) != 0) {
            j4 = taskStatus.LIZ;
        }
        if ((i & 2) != 0) {
            str2 = taskStatus.LIZIZ;
        } else {
            str2 = null;
        }
        if ((i & 4) != 0) {
            z12 = taskStatus.LIZJ;
        }
        if ((i & 8) != 0) {
            status2 = taskStatus.LIZLLL;
        }
        if ((i & 16) != 0) {
            z11 = taskStatus.LJ;
        }
        if ((i & 32) != 0) {
            z10 = taskStatus.LJFF;
        }
        if ((i & 64) != 0) {
            f2 = taskStatus.LJI;
        }
        if ((i & 128) != 0) {
            j3 = taskStatus.LJII;
        }
        if ((i & 256) != 0) {
            z9 = taskStatus.LJIIIIZZ;
        }
        if ((i & 512) != 0) {
            str3 = taskStatus.LJIIIZ;
        }
        if ((i & 1024) != 0) {
            z5 = taskStatus.LJIIJ;
        } else {
            z5 = false;
        }
        if ((i & 2048) != 0) {
            z6 = taskStatus.LJIIJJI;
        } else {
            z6 = false;
        }
        if ((i & 4096) != 0) {
            z7 = taskStatus.LJIIL;
        } else {
            z7 = false;
        }
        if ((i & 8192) != 0) {
            z8 = taskStatus.LJIILIIL;
        } else {
            z8 = false;
        }
        if ((i & 16384) != 0) {
            i2 = taskStatus.LJIILJJIL;
        } else {
            i2 = 0;
        }
        taskStatus.getClass();
        Intrinsics.checkNotNullParameter(status2, "status");
        boolean z13 = z11;
        return new TaskStatus(j4, str2, z12, status2, z13, z10, f2, j3, z9, str3, z5, z6, z7, z8, i2);
    }

    public TaskStatus(long j, String str, boolean z, Status status, boolean z2, boolean z3, Float f, long j2, boolean z4, String str2, boolean z5, boolean z6, boolean z7, boolean z8, int i) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = status;
        this.LJ = z2;
        this.LJFF = z3;
        this.LJI = f;
        this.LJII = j2;
        this.LJIIIIZZ = z4;
        this.LJIIIZ = str2;
        this.LJIIJ = z5;
        this.LJIIJJI = z6;
        this.LJIIL = z7;
        this.LJIILIIL = z8;
        this.LJIILJJIL = i;
    }
}
