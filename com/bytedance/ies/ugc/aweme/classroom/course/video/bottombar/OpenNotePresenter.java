package com.bytedance.ies.ugc.aweme.classroom.course.video.bottombar;

import X.AbstractC374180Eez;
import X.AbstractC843410Ww4;
import X.C844180WxJ;
import Y.ACListenerS33S0200000_20;
import android.view.View;
import androidx.lifecycle.ViewModelLazy;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NoteOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonOperationState;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes14.dex */
public final class OpenNotePresenter extends AbstractC843410Ww4 {

    /* renamed from: m, reason: collision with root package name */
    public final ViewModelLazy f7609m;
    public final ViewModelLazy n;
    public View o;

    public OpenNotePresenter() {
        AFLambdaS318S0000000_20 aFLambdaS318S0000000_20 = AFLambdaS318S0000000_20.get$arr$(82);
        this.f7609m = new ViewModelLazy(Reflection.getOrCreateKotlinClass(NoteOperationViewModel.class), new ALambdaS851S0100000_20((QPresenter) this, CameraPositionSearchWaitTime.DEFAULT), aFLambdaS318S0000000_20, 0);
        this.n = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C844180WxJ.class), new ALambdaS851S0100000_20((QPresenter) this, CameraPositionSearchWaitTime.DEFAULT), aFLambdaS318S0000000_20, 0);
    }

    @Override // X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.cle);
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS33S0200000_20(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 13));
        }
        AbstractC374180Eez.dl1(i0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.video.bottombar.OpenNotePresenter$initComponent$2$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonOperationState) obj).getSwitchLesson();
            }
        }, false, false, null, new OpenNotePresenter$initComponent$2$2(this, null), 56);
    }
}
