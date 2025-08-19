package com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.page;

import X.AbstractC374180Eez;
import X.AbstractC843410Ww4;
import X.C845180Wyv;
import Y.ACListenerS33S0200000_20;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonOperationState;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.bytedance.ies.ugc.aweme.classroom.ui.view.CategorySwitchBanner;
import com.bytedance.ies.ugc.aweme.classroom.vm.ClassroomPageState;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes14.dex */
public final class LessonPageSwitchCategoryPresenter extends AbstractC843410Ww4 {

    /* renamed from: m, reason: collision with root package name */
    public final OrientationType f7631m;

    public LessonPageSwitchCategoryPresenter(OrientationType orientationType) {
        Intrinsics.checkNotNullParameter(orientationType, "orientationType");
        this.f7631m = orientationType;
    }

    @Override // X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        CategorySwitchBanner categorySwitchBanner = (CategorySwitchBanner) getQuery().view();
        C845180Wyv c845180WyvM0 = m0();
        LifecycleOwner lifecycleOwnerC0 = c0();
        AbstractC374180Eez.dl1(c845180WyvM0, lifecycleOwnerC0, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.page.LessonPageSwitchCategoryPresenter$initComponent$1$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ClassroomPageState) obj).getCurrentCategory();
            }
        }, false, false, null, new LessonPageSwitchCategoryPresenter$initComponent$1$1$2(categorySwitchBanner, null), 62);
        AbstractC374180Eez.dl1(c845180WyvM0, lifecycleOwnerC0, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.page.LessonPageSwitchCategoryPresenter$initComponent$1$1$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ClassroomPageState) obj).getCategories();
            }
        }, true, true, null, new LessonPageSwitchCategoryPresenter$initComponent$1$1$4(categorySwitchBanner, null), 56);
        AbstractC374180Eez.dl1(i0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.page.LessonPageSwitchCategoryPresenter$initComponent$2$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonOperationState) obj).getOpenCategory();
            }
        }, true, false, null, new LessonPageSwitchCategoryPresenter$initComponent$2$2(categorySwitchBanner, null), 56);
        AbstractC374180Eez.dl1(i0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.page.LessonPageSwitchCategoryPresenter$initComponent$3$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonOperationState) obj).getSelectCategory();
            }
        }, true, false, null, new LessonPageSwitchCategoryPresenter$initComponent$3$2(categorySwitchBanner, null), 56);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(categorySwitchBanner, new ACListenerS33S0200000_20(categorySwitchBanner, this, 18));
    }
}
