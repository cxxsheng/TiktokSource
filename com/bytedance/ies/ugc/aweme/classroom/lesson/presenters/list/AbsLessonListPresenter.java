package com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list;

import X.C843420Ww5;
import X.C845610Wzc;
import android.widget.LinearLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomEzLessonListViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomLessonListScrollViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonListSourceType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS294S0300000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes14.dex */
public abstract class AbsLessonListPresenter extends C843420Ww5 {
    public final LessonListPresenterParams o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final C845610Wzc s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7629t;
    public final ViewModelLazy u;

    public final OrientationType y0() {
        return this.o.getOrientationType();
    }

    public final LessonListSourceType z0() {
        return this.o.getSourceType();
    }

    public final ClassroomEzLessonListViewModel v0() {
        return (ClassroomEzLessonListViewModel) this.s.getValue();
    }

    public final RecyclerView w0() {
        return (RecyclerView) this.f7629t.getValue();
    }

    public final LinearLayout x0() {
        return (LinearLayout) this.p.getValue();
    }

    @Override // X.C843420Ww5, X.AbstractC843410Ww4
    public void s0(QModel qModel) {
        super.s0(qModel);
    }

    public AbsLessonListPresenter(LessonListPresenterParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.o = params;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 143));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 145));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 144));
        this.s = new C845610Wzc(Reflection.getOrCreateKotlinClass(ClassroomEzLessonListViewModel.class), new ALambdaS294S0300000_20(new ALambdaS851S0100000_20(this, 139), ClassroomEzLessonListViewModel.class, this, 7), new ALambdaS851S0100000_20((QPresenter) this, 205), new ALambdaS851S0100000_20(this, 141));
        this.f7629t = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 142));
        this.u = new ViewModelLazy(Reflection.getOrCreateKotlinClass(ClassroomLessonListScrollViewModel.class), new ALambdaS851S0100000_20((QPresenter) this, CameraPositionSearchWaitTime.DEFAULT), AFLambdaS318S0000000_20.get$arr$(82), 0);
    }
}
