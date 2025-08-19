package com.bytedance.ies.ugc.aweme.classroom.lesson.vm;

import X.C374370EfI;
import X.C847670X7a;
import X.InterfaceC844280WxT;
import com.bytedance.ies.ezlist.paging.EzPagingConfig;
import com.bytedance.ies.ezlist.paging.EzPagingLoadType;
import com.bytedance.ies.ezlist.paging.IEzPagingConfig;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomEzLessonListPagingSource;
import com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomListViewModelMonitorHelper;
import com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomMonitor$Value$CourseType;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ClassroomEzLessonListViewModel extends EzListViewModel<String, InterfaceC844280WxT> {
    public static final /* synthetic */ int k = 0;
    public final long d;
    public final boolean e;
    public final long f;
    public final long g;
    public final int h;
    public final Long i;
    public final boolean j;

    @Override // com.bytedance.ies.ezviewmodel.list.EzListViewModel
    public final IEzPagingConfig<String, InterfaceC844280WxT> providePagingConfig() {
        return new EzPagingConfig(20, 20, new ClassroomEzLessonListPagingSource(this.d, this.e, this.f, this.g, this.h, this.i, this.j));
    }

    public final void bl1() {
        if (!getData().getData().isEmpty()) {
            getPaging().LIZJ().LIZIZ(null, getPaging().LIZJ().LIZIZ, getPaging().r().LIZIZ(), getPaging().r().LIZ());
            return;
        }
        if (isRefresh()) {
            return;
        }
        if ((getPaging().r().LIZIZ() || getPaging().r().LIZ()) && getPaging().r().LIZLLL != EzPagingLoadType.REFRESH) {
            return;
        }
        EzListViewModel.refresh$default(this, false, 1, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassroomEzLessonListViewModel(ClassroomMonitor$Value$CourseType courseType, long j, boolean z, long j2, long j3, int i, Long l, boolean z2) {
        super(new C374370EfI(CollectionsKt__CollectionsKt.emptyList(), new C847670X7a(), false, false, false, false, false));
        Intrinsics.checkNotNullParameter(courseType, "courseType");
        this.d = j;
        this.e = z;
        this.f = j2;
        this.g = j3;
        this.h = i;
        this.i = l;
        this.j = z2;
        new ClassroomListViewModelMonitorHelper(this, new ALambdaS851S0100000_20(courseType, 158), new ALambdaS904S0100000_20(this, 74)).LIZIZ();
    }
}
