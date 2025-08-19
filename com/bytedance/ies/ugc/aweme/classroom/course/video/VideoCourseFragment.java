package com.bytedance.ies.ugc.aweme.classroom.course.video;

import X.C842130Wu0;
import X.C842180Wu5;
import X.C843430Ww6;
import X.C843590WwM;
import X.C843770Wwe;
import X.C845580WzZ;
import X.InterfaceC843780Wwf;
import X.InterfaceC844030Wx4;
import X.InterfaceC844070Wx8;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelLazy;
import com.GlobalProxyLancet;
import com.bytedance.classroom.classroom_base.router.model.LessonRouterParam;
import com.bytedance.common.utility.android.BrightnessUtil;
import com.bytedance.ies.ugc.aweme.classroom.course.AbsCourseContainerFragment;
import com.bytedance.ies.ugc.aweme.classroom.course.audio.AudioLessonFullScreenModule;
import com.bytedance.ies.ugc.aweme.classroom.course.video.background.BackgroundPresenter;
import com.bytedance.ies.ugc.aweme.classroom.course.video.completed.live.LiveLessonPlayingUIModule;
import com.bytedance.ies.ugc.aweme.classroom.course.video.completed.video.VideoLessonCompletedModule;
import com.bytedance.ies.ugc.aweme.classroom.course.video.duration.LessonDurationReportPresenter;
import com.bytedance.ies.ugc.aweme.classroom.course.video.guide.ClassroomGuidePresenter;
import com.bytedance.ies.ugc.aweme.classroom.course.video.loading.error.VideoLessonErrorModule;
import com.bytedance.ies.ugc.aweme.classroom.course.video.loading.loading.VideoLessonLoadingModule;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NoteOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.VideoNoteController;
import com.bytedance.ies.ugc.aweme.classroom.course.video.play.LessonPlayPresenter;
import com.bytedance.ies.ugc.aweme.classroom.course.video.play.PlayingLayersUIModule;
import com.bytedance.ies.ugc.aweme.classroom.course.video.render.VideoRenderSizeChangePresenter;
import com.bytedance.ies.ugc.aweme.classroom.course.video.trial.TrailLessonModule;
import com.bytedance.ies.ugc.aweme.classroom.lesson.ClassroomOutlinePresenter;
import com.bytedance.ies.ugc.aweme.classroom.lesson.InitRequestPresenter;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomLessonOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.bytedance.ies.ugc.aweme.classroom.note.SwitchNotePageFragmentPresenter;
import com.bytedance.ies.ugc.aweme.classroom.player.EPVideoView;
import com.bytedance.ies.ugc.aweme.classroom.utils.hostutil.PadUtils;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KClass;

/* loaded from: classes14.dex */
public final class VideoCourseFragment extends AbsCourseContainerFragment<LessonRouterParam> implements InterfaceC844070Wx8 {
    public final int o = R.layout.__res_0x7f0d068d;
    public final ViewModelLazy p;
    public final ViewModelLazy q;

    @Override // com.bytedance.ies.ugc.aweme.classroom.course.AbsCourseContainerFragment, com.bytedance.classroom.classroom_base.router.AbsContainerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/classroom/course/video/VideoCourseFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.course.AbsCourseContainerFragment, com.bytedance.classroom.classroom_base.router.AbsContainerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VideoCourseFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.course.AbsCourseContainerFragment
    public final int getLayoutId() {
        return this.o;
    }

    @Override // X.InterfaceC844070Wx8
    public final InterfaceC844030Wx4 getVideoController() {
        if (getContext() == null) {
            return null;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return new VideoNoteController(contextRequireContext);
    }

    public VideoCourseFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ClassroomLessonOperationViewModel.class);
        ALambdaS851S0100000_20 aLambdaS851S0100000_20 = new ALambdaS851S0100000_20((Fragment) this, 199);
        AFLambdaS318S0000000_20 aFLambdaS318S0000000_20 = AFLambdaS318S0000000_20.get$arr$(81);
        this.p = C845580WzZ.LIZ(this, orCreateKotlinClass, aLambdaS851S0100000_20, aFLambdaS318S0000000_20);
        this.q = C845580WzZ.LIZ(this, Reflection.getOrCreateKotlinClass(NoteOperationViewModel.class), new ALambdaS851S0100000_20((Fragment) this, 199), aFLambdaS318S0000000_20);
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.course.AbsCourseContainerFragment
    public final List<QIPresenter> subPresenters() {
        boolean z = false;
        List<QIPresenter> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new InitRequestPresenter(), new LessonPlayPresenter(), new C843770Wwe(), new LessonDurationReportPresenter(), new ClassroomOutlinePresenter(), new C843430Ww6(), new BackgroundPresenter(), new ClassroomGuidePresenter());
        if (getCourseType() == 4) {
            z = true;
        }
        listMutableListOf.add(new VideoRenderSizeChangePresenter(z));
        if (getCourseType() != 4) {
            listMutableListOf.add(new SwitchNotePageFragmentPresenter());
        }
        return listMutableListOf;
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.course.AbsCourseContainerFragment
    public final List<QUIModule> vV() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PlayingLayersUIModule(getCourseType()));
        arrayList.add(new VideoLessonLoadingModule(0));
        if (getCourseType() != 4) {
            arrayList.add(new VideoLessonCompletedModule());
        }
        if (getCourseType() == 1 || getCourseType() == 3) {
            arrayList.add(new LiveLessonPlayingUIModule(0));
        }
        arrayList.add(new VideoLessonErrorModule(0));
        arrayList.add(new TrailLessonModule(0));
        if (getCourseType() == 4) {
            arrayList.add(new AudioLessonFullScreenModule(this));
        }
        return arrayList;
    }

    public final void wV() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        FrameLayout.LayoutParams layoutParams;
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dua)) != null) {
            Point point = new Point();
            Lazy lazy = PadUtils.LIZ;
            if (PadUtils.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext(), point) != null) {
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(r0.x * 0.6f);
                ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.width = iRoundToInt;
                    LinearLayout.LayoutParams layoutParams3 = null;
                    if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                        layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
                    }
                    if (layoutParams3 != null) {
                        layoutParams3.gravity = 17;
                    }
                    if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                        layoutParams.gravity = 17;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        }
    }

    @Override // com.bytedance.classroom.classroom_base.router.AbsContainerFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (PadUtils.LIZJ()) {
            wV();
            ClassroomLessonOperationViewModel classroomLessonOperationViewModel = (ClassroomLessonOperationViewModel) this.p.getValue();
            C843590WwM c843590WwM = OrientationType.Companion;
            InterfaceC843780Wwf interfaceC843780WwfLIZ = C842180Wu5.LIZ(this);
            c843590WwM.getClass();
            classroomLessonOperationViewModel.jl1(C843590WwM.LIZ(interfaceC843780WwfLIZ), false);
            ((NoteOperationViewModel) this.q.getValue()).gl1(C843590WwM.LIZ(C842180Wu5.LIZ(this)));
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.course.AbsCourseContainerFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Settings.SettingNotFoundException {
        float f;
        float f2;
        float f3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Lazy lazy = PadUtils.LIZ;
        PadUtils.LIZ(AFLambdaS318S0000000_20.get$arr$(56), new ALambdaS545S0200000_20(this, view, 19));
        Activity activityLJI = C842130Wu0.LJI(getContext());
        if (!RomUtils.isMiui() && activityLJI != null) {
            int brightness = BrightnessUtil.getBrightness(activityLJI);
            if (brightness >= 0 && brightness < 256) {
                f2 = brightness;
                f3 = 255.0f;
            } else if (RomUtils.isMiui() && BrightnessUtil.isAutoBrightness(activityLJI) && brightness > 255) {
                f2 = brightness;
                f3 = 4090.0f;
            } else {
                f = 1.0f;
                WindowManager.LayoutParams attributes = activityLJI.getWindow().getAttributes();
                attributes.screenBrightness = f;
                activityLJI.getWindow().setAttributes(attributes);
            }
            f = f2 / f3;
            WindowManager.LayoutParams attributes2 = activityLJI.getWindow().getAttributes();
            attributes2.screenBrightness = f;
            activityLJI.getWindow().setAttributes(attributes2);
        }
        EPVideoView ePVideoView = (EPVideoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.video_view);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.joj);
        Intrinsics.checkNotNull(viewGroup);
        ePVideoView.setFullScreenRoot(viewGroup);
    }
}
