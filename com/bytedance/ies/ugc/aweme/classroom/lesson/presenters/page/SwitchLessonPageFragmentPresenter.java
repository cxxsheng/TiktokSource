package com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.page;

import X.AbstractC374180Eez;
import X.AbstractC843410Ww4;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonOperationState;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes14.dex */
public final class SwitchLessonPageFragmentPresenter extends AbstractC843410Ww4 {
    @Override // X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        AbstractC374180Eez.dl1(i0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.page.SwitchLessonPageFragmentPresenter$initComponent$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonOperationState) obj).getOpenLessonPage();
            }
        }, false, false, AFLambdaS360S0000000_8.get$arr$(134), new SwitchLessonPageFragmentPresenter$initComponent$1$3(this, null), 24);
    }
}
