package com.bytedance.ies.ugc.aweme.classroom.course.video.copyright;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ClassroomCopyRightState implements Serializable {
    public final boolean continueShowCopyRightRaceInFullscreen;
    public final String epStudentUid;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.continueShowCopyRightRaceInFullscreen), this.epStudentUid};
    }

    public final ClassroomCopyRightState copy(boolean z, String epStudentUid) {
        Intrinsics.checkNotNullParameter(epStudentUid, "epStudentUid");
        return new ClassroomCopyRightState(z, epStudentUid);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ClassroomCopyRightState) {
            return CheckNpe.checkEqual(((ClassroomCopyRightState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ClassroomCopyRightState:%s,%s", getObjects());
    }

    public final boolean getContinueShowCopyRightRaceInFullscreen() {
        return this.continueShowCopyRightRaceInFullscreen;
    }

    public final String getEpStudentUid() {
        return this.epStudentUid;
    }

    public ClassroomCopyRightState() {
        this(false, "");
    }

    public ClassroomCopyRightState(boolean z, String epStudentUid) {
        Intrinsics.checkNotNullParameter(epStudentUid, "epStudentUid");
        this.continueShowCopyRightRaceInFullscreen = z;
        this.epStudentUid = epStudentUid;
    }
}
