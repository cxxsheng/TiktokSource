package com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.initiative;

import X.AbstractC374180Eez;
import X.AbstractC843410Ww4;
import X.C373940Eeb;
import X.C845610Wzc;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomEzLessonListViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.InitiativeLoad;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS294S0300000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes14.dex */
public final class InitiativeLoadMorePresenter extends AbstractC843410Ww4 {

    /* renamed from: m, reason: collision with root package name */
    public final int f7627m;
    public final Long n;
    public final Long o;
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 138));
    public final C845610Wzc q = new C845610Wzc(Reflection.getOrCreateKotlinClass(ClassroomEzLessonListViewModel.class), new ALambdaS294S0300000_20(new ALambdaS851S0100000_20(this, 135), ClassroomEzLessonListViewModel.class, this, 6), new ALambdaS851S0100000_20((QPresenter) this, 205), new ALambdaS851S0100000_20(this, 137));

    public final ClassroomEzLessonListViewModel v0() {
        return (ClassroomEzLessonListViewModel) this.q.getValue();
    }

    @Override // X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        AbstractC374180Eez.dl1((AbstractC374180Eez) this.e.getValue(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.initiative.InitiativeLoadMorePresenter$initComponent$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((InitiativeLoad) obj).getType();
            }
        }, false, false, null, new InitiativeLoadMorePresenter$initComponent$1$2(this, null), 56);
        C373940Eeb.LIZ(LifecycleOwnerKt.getLifecycleScope(c0()), null, null, new InitiativeLoadMorePresenter$initComponent$2(this, null), 7);
    }

    public InitiativeLoadMorePresenter(int i, Long l, Long l2) {
        this.f7627m = i;
        this.n = l;
        this.o = l2;
    }
}
