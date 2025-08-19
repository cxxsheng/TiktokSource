package com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson;

import X.C845280Wz5;
import X.C845320Wz9;
import X.InterfaceC845340WzB;
import X.InterfaceC845520WzT;
import X.InterfaceC845550WzW;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.DefaultNoMoreLessonComponentBinder;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes14.dex */
public final class ClassroomNoMoreLessonViewHolder extends AbsLessonCellViewHolder<C845280Wz5, InterfaceC845550WzW, InterfaceC845340WzB> {
    public final C845280Wz5 defaultState;

    @Override // com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.AbsLessonCellViewHolder
    public C845280Wz5 getDefaultState() {
        return this.defaultState;
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.AbsLessonCellViewHolder
    public int layoutId() {
        if (getInHorizontal()) {
            return R.layout.__res_0x7f0d06a7;
        }
        return R.layout.__res_0x7f0d06aa;
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.AbsLessonCellViewHolder
    public void bind(InterfaceC845340WzB interfaceC845340WzB) {
        Intrinsics.checkNotNullParameter(interfaceC845340WzB, "<this>");
        interfaceC845340WzB.LJIIJJI();
        interfaceC845340WzB.LIZIZ(new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomNoMoreLessonViewHolder.bind.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((InterfaceC845520WzT) obj).getTitleView();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomNoMoreLessonViewHolder.bind.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C845280Wz5) obj).b;
            }
        });
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.AbsLessonCellViewHolder
    public InterfaceC845340WzB createBinder(View view, final C845280Wz5 data) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(data, "data");
        final C845320Wz9 c845320Wz9 = new C845320Wz9(view, getInHorizontal(), getInLandscape(), getInFullScreen());
        if (getCourseType() == 4 && getInFullScreen()) {
            return new DefaultNoMoreLessonComponentBinder(data, c845320Wz9) { // from class: X.0WzA
                @Override // com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.DefaultNoMoreLessonComponentBinder
                public final Integer LJIILLIIL() {
                    if (this.LIZIZ.LIZJ()) {
                        return Integer.valueOf(R.drawable.__res_0x7f081004);
                    }
                    return null;
                }

                @Override // com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.DefaultNoMoreLessonComponentBinder
                public final int LJIIZILJ() {
                    if (this.LIZIZ.LIZJ()) {
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZIZ.getRootView().getContext(), R.color.__res_0x7f06008e);
                    }
                    return this.LIZJ;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(data, c845320Wz9);
                    Intrinsics.checkNotNullParameter(data, "s");
                    Intrinsics.checkNotNullParameter(c845320Wz9, "c");
                }
            };
        }
        return new DefaultNoMoreLessonComponentBinder(data, c845320Wz9);
    }

    public ClassroomNoMoreLessonViewHolder(int i, boolean z, boolean z2, boolean z3) {
        super(i, z, z2, z3);
        this.defaultState = new C845280Wz5(null, null, false, 15);
    }
}
