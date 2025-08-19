package com.bytedance.ies.ugc.aweme.classroom.lesson;

import X.AbstractC374180Eez;
import X.AbstractC843410Ww4;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonOperationState;
import com.bytedance.ies.ugc.aweme.classroom.outline.ClassroomOutlineFragment;
import com.bytedance.ies.ugc.aweme.classroom.vm.ClassroomPageState;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes14.dex */
public final class ClassroomOutlinePresenter extends AbstractC843410Ww4 {
    @Override // X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        FragmentTransaction fragmentTransactionBeginTransaction = b0().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.dt6, new ClassroomOutlineFragment(), "ClassroomOutlineFragment");
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        AbstractC374180Eez.dl1(i0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.ClassroomOutlinePresenter$initComponent$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonOperationState) obj).getOpenLessonPage();
            }
        }, false, false, null, new ClassroomOutlinePresenter$initComponent$1$2(this, null), 62);
        AbstractC374180Eez.dl1(m0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.ClassroomOutlinePresenter$initComponent$2$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ClassroomPageState) obj).getOrientationType();
            }
        }, false, false, null, new ClassroomOutlinePresenter$initComponent$2$2(this, null), 62);
    }
}
