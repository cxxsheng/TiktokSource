package com.bytedance.ies.ugc.aweme.classroom.outline;

import X.C374370EfI;
import X.C847670X7a;
import X.InterfaceC780500Ucn;
import X.InterfaceC850150XGo;
import com.bytedance.ies.ezlist.paging.EzPagingConfig;
import com.bytedance.ies.ezlist.paging.IEzPagingConfig;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomRecommendPagingSource;
import com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomListViewModelMonitorHelper;
import com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomMonitor$Value$CourseType;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ClassroomRecommendListViewModel extends EzListViewModel<String, InterfaceC780500Ucn> {
    public final Long d;
    public final ClassroomMonitor$Value$CourseType e;
    public final String f;

    @Override // com.bytedance.ies.ezviewmodel.list.EzListViewModel
    public final InterfaceC850150XGo<String, InterfaceC780500Ucn> provideEzPaging() {
        InterfaceC850150XGo<String, InterfaceC780500Ucn> interfaceC850150XGoProvideEzPaging = super.provideEzPaging();
        interfaceC850150XGoProvideEzPaging.r().LIZ = "";
        return interfaceC850150XGoProvideEzPaging;
    }

    @Override // com.bytedance.ies.ezviewmodel.list.EzListViewModel
    public final IEzPagingConfig<String, InterfaceC780500Ucn> providePagingConfig() {
        return new EzPagingConfig(20, 20, new ClassroomRecommendPagingSource(this.d, this.f, new ALambdaS851S0100000_20(this, 184)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassroomRecommendListViewModel(Long l, ClassroomMonitor$Value$CourseType monitorCourseType, String sourcePage) {
        super(new C374370EfI(CollectionsKt__CollectionsKt.emptyList(), new C847670X7a(), false, false, false, false, false));
        Intrinsics.checkNotNullParameter(monitorCourseType, "monitorCourseType");
        Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
        this.d = l;
        this.e = monitorCourseType;
        this.f = sourcePage;
        new ClassroomListViewModelMonitorHelper(this, new ALambdaS851S0100000_20(this, 183), new ALambdaS904S0100000_20(this, 79)).LIZIZ();
    }
}
