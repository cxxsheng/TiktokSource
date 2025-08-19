package com.bytedance.ies.ugc.aweme.classroom.datasource;

import X.AbstractC844610Wy0;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.classroom.bean.Course;
import com.bytedance.ies.ugc.aweme.classroom.bean.CourseResponse;
import com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomMonitor$Value$CourseType;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes6.dex */
public final class ClassroomCourseInfoViewModel extends QViewModel {
    public final ClassroomCourseDataSource a = new ClassroomCourseDataSource();
    public final QLiveData<CourseResponse> b = new QLiveData<>();
    public final QLiveData<Course> c = new QLiveData<>();
    public final QLiveData<String> d = new QLiveData<>();

    public final String Yk1() {
        CourseResponse value = this.b.getValue();
        if (value != null) {
            return value.getEpStudentUidStr();
        }
        return null;
    }

    public final Object Zk1(long j, boolean z, ClassroomMonitor$Value$CourseType classroomMonitor$Value$CourseType, String str, Continuation<? super AbstractC844610Wy0> continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new ClassroomCourseInfoViewModel$requestCourseInfo$2(this, j, z, classroomMonitor$Value$CourseType, str, null), continuation);
    }
}
