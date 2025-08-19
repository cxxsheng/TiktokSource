package com.bytedance.classroom.classroom_base.performance;

import X.C844720WyB;
import android.content.Context;
import com.bytedance.classroom.classroom_base.tools.constant.LessonType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ClassroomPageMonitorEvent {
    public static final Companion Companion = new Companion();
    public static final Map<String, ClassroomPageMonitorEvent> LJJIII = new LinkedHashMap();
    public static final ClassroomPageMonitorEvent LJJIIJ = new ClassroomPageMonitorEvent();
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public long LJIILJJIL;
    public long LJIILL;
    public final LinkedList<C844720WyB> LJIILLIIL = new LinkedList<>();
    public int LJIIZILJ = -1;
    public String LJIJ = "";
    public String LJIJI;
    public Integer LJIJJ;
    public LessonType LJIJJLI;
    public String LJIL;
    public String LJJ;
    public String LJJI;
    public int LJJIFFI;
    public int LJJII;

    public final ClassroomPageMonitorEvent markCanceled() {
        if (Intrinsics.areEqual(this, LJJIIJ)) {
            return this;
        }
        this.LJIIZILJ = -1000;
        return this;
    }

    public final ClassroomPageMonitorEvent markCategoryNetStart() {
        if (Intrinsics.areEqual(this, LJJIIJ)) {
            return this;
        }
        this.LIZJ = System.currentTimeMillis();
        return this;
    }

    public final ClassroomPageMonitorEvent markLessonNetStart() {
        if (Intrinsics.areEqual(this, LJJIIJ)) {
            return this;
        }
        this.LIZLLL = System.currentTimeMillis();
        return this;
    }

    public final ClassroomPageMonitorEvent markNetStart() {
        if (Intrinsics.areEqual(this, LJJIIJ)) {
            return this;
        }
        this.LIZIZ = System.currentTimeMillis();
        return this;
    }

    public final ClassroomPageMonitorEvent markSuccess() {
        if (Intrinsics.areEqual(this, LJJIIJ)) {
            return this;
        }
        this.LJIIZILJ = 0;
        return this;
    }

    public final ClassroomPageMonitorEvent markAllEnd() {
        if (Intrinsics.areEqual(this, LJJIIJ)) {
            return this;
        }
        this.LJII = System.currentTimeMillis() - this.LIZ;
        return this;
    }

    public final ClassroomPageMonitorEvent markCategoryNetEnd() {
        if (Intrinsics.areEqual(this, LJJIIJ)) {
            return this;
        }
        this.LJIILIIL = System.currentTimeMillis() - this.LIZJ;
        return this;
    }

    public final ClassroomPageMonitorEvent markCourseNetEnd() {
        if (Intrinsics.areEqual(this, LJJIIJ)) {
            return this;
        }
        this.LJIIL = System.currentTimeMillis() - this.LIZIZ;
        return this;
    }

    public final ClassroomPageMonitorEvent markFragmentCreateEnd() {
        if (Intrinsics.areEqual(this, LJJIIJ)) {
            return this;
        }
        this.LJIIJ = System.currentTimeMillis() - this.LJI;
        return this;
    }

    public final ClassroomPageMonitorEvent markLessonNetEnd() {
        if (Intrinsics.areEqual(this, LJJIIJ)) {
            return this;
        }
        this.LJIILJJIL = System.currentTimeMillis() - this.LIZLLL;
        return this;
    }

    public final ClassroomPageMonitorEvent markNetEnd() {
        if (Intrinsics.areEqual(this, LJJIIJ)) {
            return this;
        }
        this.LJIIJJI = System.currentTimeMillis() - this.LIZIZ;
        return this;
    }

    public final ClassroomPageMonitorEvent markPlayEnd() {
        if (Intrinsics.areEqual(this, LJJIIJ)) {
            return this;
        }
        this.LJIILL = System.currentTimeMillis() - this.LJ;
        return this;
    }

    public final ClassroomPageMonitorEvent markUIEnd() {
        if (Intrinsics.areEqual(this, LJJIIJ)) {
            return this;
        }
        this.LJIIIIZZ = System.currentTimeMillis() - this.LIZ;
        return this;
    }

    public final ClassroomPageMonitorEvent markIsTrailLesson(boolean z) {
        this.LJJIFFI = z ? 1 : 0;
        return this;
    }

    public final ClassroomPageMonitorEvent markLessonType(LessonType lessonType) {
        this.LJIJJLI = lessonType;
        return this;
    }

    public final ClassroomPageMonitorEvent markCourseStatus(Integer num) {
        Intrinsics.areEqual(this, LJJIIJ);
        return this;
    }

    public final ClassroomPageMonitorEvent courseId(String str) {
        if (Intrinsics.areEqual(this, LJJIIJ)) {
            return this;
        }
        this.LJIL = str;
        return this;
    }

    public final ClassroomPageMonitorEvent courseType(Integer num) {
        if (Intrinsics.areEqual(this, LJJIIJ)) {
            return this;
        }
        this.LJIJJ = num;
        return this;
    }

    public final ClassroomPageMonitorEvent markCodecType(int i) {
        if (Intrinsics.areEqual(this, LJJIIJ)) {
            return this;
        }
        this.LJJII = i;
        return this;
    }

    public static final class Companion {
        public static String LIZ(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            int iIdentityHashCode = System.identityHashCode(context);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iIdentityHashCode);
            sb.append("classroom_page_monitor");
            return StringBuilderCache.release(sb);
        }

        public final ClassroomPageMonitorEvent getPageMonitorEvent(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            ClassroomPageMonitorEvent classroomPageMonitorEvent = (ClassroomPageMonitorEvent) ((LinkedHashMap) ClassroomPageMonitorEvent.LJJIII).get(LIZ(context));
            if (classroomPageMonitorEvent == null) {
                return ClassroomPageMonitorEvent.LJJIIJ;
            }
            return classroomPageMonitorEvent;
        }
    }

    public final ClassroomPageMonitorEvent enterFrom(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (Intrinsics.areEqual(this, LJJIIJ)) {
            return this;
        }
        this.LJIJI = enterFrom;
        return this;
    }

    public final ClassroomPageMonitorEvent markNetError(int i, String str) {
        if (Intrinsics.areEqual(this, LJJIIJ)) {
            return this;
        }
        this.LJIIZILJ = i;
        if (str != null) {
            this.LJIJ = str;
        }
        return this;
    }

    public final ClassroomPageMonitorEvent markPlayFailed(int i, String str) {
        if (Intrinsics.areEqual(this, LJJIIJ)) {
            return this;
        }
        this.LJIIZILJ = i;
        if (str != null) {
            this.LJIJ = str;
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ClassroomPageMonitorEvent markPlayStart(String lessonId, String vid) {
        Intrinsics.checkNotNullParameter(lessonId, "lessonId");
        Intrinsics.checkNotNullParameter(vid, "vid");
        if (Intrinsics.areEqual(this, LJJIIJ)) {
            return this;
        }
        if (this.LJ > 0) {
            final long jCurrentTimeMillis = System.currentTimeMillis() - this.LJFF;
            LinkedList<C844720WyB> linkedList = this.LJIILLIIL;
            final String str = this.LJJ;
            final String str2 = this.LJJI;
            linkedList.add(new Object(str, str2, jCurrentTimeMillis) { // from class: X.0WyB
                public final String LIZ;
                public final String LIZIZ;
                public final long LIZJ;

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C844720WyB)) {
                        return false;
                    }
                    C844720WyB c844720WyB = (C844720WyB) obj;
                    return Intrinsics.areEqual(this.LIZ, c844720WyB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c844720WyB.LIZIZ) && this.LIZJ == c844720WyB.LIZJ;
                }

                public final int hashCode() {
                    String str3 = this.LIZ;
                    int iHashCode = (str3 == null ? 0 : str3.hashCode()) * 31;
                    String str4 = this.LIZIZ;
                    int iHashCode2 = (iHashCode + (str4 != null ? str4.hashCode() : 0)) * 31;
                    long j = this.LIZJ;
                    return iHashCode2 + ((int) (j ^ (j >>> 32)));
                }

                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("lessonId=");
                    sb.append(this.LIZ);
                    sb.append(" , vid=");
                    sb.append(this.LIZIZ);
                    sb.append(" , duration=");
                    sb.append(this.LIZJ);
                    return StringBuilderCache.release(sb);
                }

                {
                    this.LIZ = str;
                    this.LIZIZ = str2;
                    this.LIZJ = jCurrentTimeMillis;
                }
            });
            this.LJFF = this.LJ;
        } else {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            this.LJ = jCurrentTimeMillis2;
            this.LJFF = jCurrentTimeMillis2;
        }
        this.LJJ = lessonId;
        this.LJJI = vid;
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void reportEvent(android.content.Context r6, kotlin.jvm.functions.Function1<? super java.util.HashMap<java.lang.String, java.lang.Object>, kotlin.Unit> r7) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.classroom.classroom_base.performance.ClassroomPageMonitorEvent.reportEvent(android.content.Context, kotlin.jvm.functions.Function1):void");
    }
}
