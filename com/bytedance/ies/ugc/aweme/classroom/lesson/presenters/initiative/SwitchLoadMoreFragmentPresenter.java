package com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.initiative;

import X.AbstractC374180Eez;
import X.AbstractC844270WxS;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonOperationState;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes14.dex */
public final class SwitchLoadMoreFragmentPresenter extends AbstractC844270WxS {

    /* renamed from: m, reason: collision with root package name */
    public WeakReference<Fragment> f7628m = new WeakReference<>(null);

    @Override // X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        AbstractC374180Eez.dl1(i0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.initiative.SwitchLoadMoreFragmentPresenter$initComponent$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonOperationState) obj).getSwitchLesson();
            }
        }, false, false, null, new SwitchLoadMoreFragmentPresenter$initComponent$1$2(this, null), 56);
    }
}
