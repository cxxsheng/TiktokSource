package com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson;

import X.C845480WzP;
import X.C847700X7d;
import X.InterfaceC844280WxT;
import X.InterfaceC845230Wz0;
import X.InterfaceC845300Wz7;
import X.InterfaceC845520WzT;
import X.InterfaceC845540WzV;
import android.view.View;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.DefaultLessonCategoryComponentBinder;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomLessonOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonListSourceType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonCategoryState;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes14.dex */
public final class ClassroomCategoryViewHolder extends AbsLessonCellViewHolder<LessonCategoryState, InterfaceC845540WzV, InterfaceC845300Wz7> {
    public final LessonCategoryState defaultState;
    public final boolean inHybridList;

    @Override // com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.AbsLessonCellViewHolder
    public int layoutId() {
        return R.layout.__res_0x7f0d06a9;
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.AbsLessonCellViewHolder
    public LessonCategoryState getDefaultState() {
        return this.defaultState;
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.AbsLessonCellViewHolder
    public void bind(InterfaceC845300Wz7 interfaceC845300Wz7) {
        Intrinsics.checkNotNullParameter(interfaceC845300Wz7, "<this>");
        interfaceC845300Wz7.LIZ(new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomCategoryViewHolder.bind.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((LessonCategoryState) obj).getCurrent());
            }
        });
        interfaceC845300Wz7.LIZIZ(new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomCategoryViewHolder.bind.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((InterfaceC845520WzT) obj).getTitleView();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomCategoryViewHolder.bind.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonCategoryState) obj).getTitle();
            }
        });
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.AbsLessonCellViewHolder
    public void onClick(LessonCategoryState state) {
        OrientationType orientationTypeLLLFF;
        C847700X7d c847700X7d;
        Intrinsics.checkNotNullParameter(state, "state");
        super.onClick((ClassroomCategoryViewHolder) state);
        if (getSourceType() == LessonListSourceType.ONLY_CATEGORY) {
            getPageViewModel().il1(new ALambdaS904S0100000_20(state, 69));
            ClassroomLessonOperationViewModel operationViewModel = getOperationViewModel();
            LessonListSourceType lessonListSourceType = LessonListSourceType.FILTER_CATEGORY;
            EzListAdapter<Object, InterfaceC844280WxT> adapter = getAdapter();
            Object objLLLLLLLLLL = null;
            if ((adapter instanceof C847700X7d) && (c847700X7d = (C847700X7d) adapter) != null) {
                objLLLLLLLLLL = c847700X7d.LLLLLLLLLL(InterfaceC845230Wz0.class);
            }
            InterfaceC845230Wz0 interfaceC845230Wz0 = (InterfaceC845230Wz0) objLLLLLLLLLL;
            if (interfaceC845230Wz0 == null || (orientationTypeLLLFF = interfaceC845230Wz0.LLLFF()) == null) {
                orientationTypeLLLFF = OrientationType.HALF_SCREEN;
            }
            operationViewModel.hl1(state, orientationTypeLLLFF, lessonListSourceType);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.AbsLessonCellViewHolder
    public InterfaceC845300Wz7 createBinder(View view, LessonCategoryState data) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(data, "data");
        return new DefaultLessonCategoryComponentBinder(data, new C845480WzP(view, getInHorizontal(), getInFullScreen(), getInLandscape(), this.inHybridList));
    }

    public ClassroomCategoryViewHolder(int i, boolean z, boolean z2, boolean z3) {
        super(i, false, z, z2);
        this.inHybridList = z3;
        this.defaultState = new LessonCategoryState("", "", -1L, false);
    }
}
