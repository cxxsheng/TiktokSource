package com.bytedance.ies.ugc.aweme.classroom.course;

import X.AbstractC374180Eez;
import X.C843670WwU;
import X.C843710WwY;
import X.C845180Wyv;
import X.C845580WzZ;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedCallback;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelLazy;
import com.GlobalProxyLancet;
import com.bytedance.classroom.classroom_base.performance.ClassroomPageMonitorEvent;
import com.bytedance.classroom.classroom_base.router.AbsContainerFragment;
import com.bytedance.classroom.classroom_base.router.model.AbsLessonRouterParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.base.AbstractDialog;
import com.bytedance.ies.ugc.aweme.classroom.course.AbsCourseContainerFragment;
import com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.feedback.ClassroomFeedbackViewModel;
import com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomCourseInfoViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.SwitchLessonPresenter;
import com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.initiative.SwitchLoadMoreFragmentPresenter;
import com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.page.SwitchLessonPageFragmentPresenter;
import com.bytedance.ies.ugc.aweme.classroom.manager.DeskShortcutManager;
import com.bytedance.ies.ugc.aweme.classroom.model.ClassroomEnterParams;
import com.bytedance.ies.ugc.aweme.classroom.vm.ClassroomPageState;
import com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONException;

/* loaded from: classes14.dex */
public abstract class AbsCourseContainerFragment<T extends AbsLessonRouterParam> extends AbsContainerFragment<T> {
    public final ViewModelLazy c;
    public final ViewModelLazy d;
    public final ViewModelLazy e;
    public final ViewModelLazy f;
    public final int g;
    public final QUIManager h;
    public boolean j;
    public final Lazy k;
    public AbstractDialog l;

    /* renamed from: m, reason: collision with root package name */
    public AbstractDialog f7603m;
    public final Function1<QGroupPresenter2, Unit> n;

    @Override // com.bytedance.classroom.classroom_base.router.AbsContainerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/classroom/course/AbsCourseContainerFragment";
    }

    @Override // com.bytedance.classroom.classroom_base.router.AbsContainerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AbsCourseContainerFragment";
    }

    public List<QIPresenter> subPresenters() {
        return null;
    }

    public List<QUIModule> vV() {
        return null;
    }

    public int getLayoutId() {
        return this.g;
    }

    public final class ContainerRootModule extends QUIModule {
        public final View a;
        public final /* synthetic */ AbsCourseContainerFragment<T> b;

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final String moduleName() {
            return "AbsCourseContainerFragment$ContainerRootModule";
        }

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final List<QUIModule> subModules() {
            return this.b.vV();
        }

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final QIPresenter presenter() {
            QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
            AbsCourseContainerFragment<T> absCourseContainerFragment = this.b;
            qGroupPresenter2.add(new SwitchLessonPresenter());
            qGroupPresenter2.add(new SwitchLoadMoreFragmentPresenter());
            qGroupPresenter2.add(new SwitchLessonPageFragmentPresenter());
            List<QIPresenter> listSubPresenters = absCourseContainerFragment.subPresenters();
            if (listSubPresenters != null && (!listSubPresenters.isEmpty())) {
                Iterator<T> it = listSubPresenters.iterator();
                while (it.hasNext()) {
                    qGroupPresenter2.add((QIPresenter) it.next());
                }
            }
            absCourseContainerFragment.n.invoke(qGroupPresenter2);
            return qGroupPresenter2;
        }

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final View onCreateView(Context context, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(context, "context");
            return this.a;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContainerRootModule(AbsCourseContainerFragment absCourseContainerFragment, View containerView) {
            super(containerView.getId());
            Intrinsics.checkNotNullParameter(containerView, "containerView");
            this.b = absCourseContainerFragment;
            this.a = containerView;
        }
    }

    public final C843710WwY getRootViewModel() {
        return (C843710WwY) this.d.getValue();
    }

    public final int getCourseType() {
        Integer courseType;
        ClassroomEnterParams classroomEnterParams = getRootViewModel().a;
        if (classroomEnterParams != null && (courseType = classroomEnterParams.getCourseType()) != null) {
            return courseType.intValue();
        }
        return -1;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() throws JSONException {
        FragmentManager supportFragmentManager;
        super.onDestroyView();
        if (this.j) {
            this.h.unbind(ContainerRootModule.class);
            this.j = false;
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
            supportFragmentManager.unregisterFragmentLifecycleCallbacks((FragmentManager.FragmentLifecycleCallbacks) this.k.getValue());
        }
    }

    public AbsCourseContainerFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(C843670WwU.class);
        ALambdaS851S0100000_20 aLambdaS851S0100000_20 = new ALambdaS851S0100000_20((Fragment) this, 199);
        AFLambdaS318S0000000_20 aFLambdaS318S0000000_20 = AFLambdaS318S0000000_20.get$arr$(81);
        this.c = C845580WzZ.LIZ(this, orCreateKotlinClass, aLambdaS851S0100000_20, aFLambdaS318S0000000_20);
        this.d = C845580WzZ.LIZ(this, Reflection.getOrCreateKotlinClass(C843710WwY.class), new ALambdaS851S0100000_20((Fragment) this, 199), aFLambdaS318S0000000_20);
        C845580WzZ.LIZ(this, Reflection.getOrCreateKotlinClass(ClassroomCourseInfoViewModel.class), new ALambdaS851S0100000_20((Fragment) this, 199), aFLambdaS318S0000000_20);
        this.e = C845580WzZ.LIZ(this, Reflection.getOrCreateKotlinClass(C845180Wyv.class), new ALambdaS851S0100000_20((Fragment) this, 199), aFLambdaS318S0000000_20);
        this.f = C845580WzZ.LIZ(this, Reflection.getOrCreateKotlinClass(ClassroomFeedbackViewModel.class), new ALambdaS851S0100000_20((Fragment) this, 199), aFLambdaS318S0000000_20);
        this.g = R.layout.__res_0x7f0d0684;
        this.h = new QUIManager();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20((AbsCourseContainerFragment) this, 68));
        this.n = AFLambdaS378S0000000_20.get$arr$(30);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        FragmentManager supportFragmentManager;
        long lessonId;
        String action;
        Long lValueOf;
        Long lValueOf2;
        Boolean boolValueOf;
        String sourcePage;
        int popupCard;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.j = false;
        final FragmentActivity activity = getActivity();
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            activity.getOnBackPressedDispatcher().addCallback(getViewLifecycleOwner(), new OnBackPressedCallback(this) { // from class: X.0Wxs
                public final /* synthetic */ AbsCourseContainerFragment<AbsLessonRouterParam> LIZ;

                @Override // androidx.activity.OnBackPressedCallback
                public final void handleOnBackPressed() {
                    String string;
                    List<ShortcutInfo> pinnedShortcuts;
                    String id;
                    DeskShortcutManager deskShortcutManager = DeskShortcutManager.LIZ;
                    FragmentActivity activity2 = this.LIZ.getActivity();
                    deskShortcutManager.getClass();
                    if (Build.VERSION.SDK_INT >= 26 && activity2 != null && DeskShortcutManager.LIZJ) {
                        ShortcutManager shortcutManager = (ShortcutManager) activity2.getSystemService(ShortcutManager.class);
                        if (shortcutManager != null && (pinnedShortcuts = shortcutManager.getPinnedShortcuts()) != null) {
                            Iterator<T> it = pinnedShortcuts.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                ShortcutInfo shortcutInfo = (ShortcutInfo) next;
                                if (shortcutInfo != null) {
                                    id = shortcutInfo.getId();
                                } else {
                                    id = null;
                                }
                                if (Intrinsics.areEqual(id, "aweme_classroom_pin")) {
                                    if (next != null) {
                                    }
                                }
                            }
                        }
                        C844080Wx9.LIZ("DeskShortcutManager", "tryShowAddShortcutDialog .... ");
                        try {
                            if (Build.VERSION.SDK_INT < 30) {
                                StringBuilder sb = new StringBuilder(DeskShortcutManager.LIZIZ);
                                sb.append("&compat_nav_bar_space=" + ((int) ((C842950WvK.LJFF(activity2) / GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f)));
                                string = sb.toString();
                            } else {
                                string = DeskShortcutManager.LIZIZ;
                            }
                            Intrinsics.checkNotNull(string);
                            SmartRouter.buildRoute(activity2, string).open();
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.man.des5", "trsasho8di", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                        DeskShortcutManager.LIZ.getClass();
                        DeskShortcutManager.LIZJ = false;
                    } else if (!activity.isFinishing() && !activity.isDestroyed()) {
                        activity.finish();
                    }
                    try {
                        C0XNK.LJII.LJIILIIL("onBackPressed", false, null);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.cou6.AbsCourseContainerFragment$handleBackPressed$1", "com_bytedance_ies_ugc_aweme_classroom_course_AbsCourseContainerFragment$handleBackPressed$1_com_bytedance_android_replay_business_viewinfo_ViewActionLancet_handleOnBackPressed", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(true);
                    this.LIZ = this;
                }
            });
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            Intent intent = activity2.getIntent();
            if (intent != null) {
                ((BaseStateViewModel) this.c.getValue()).il1(new ALambdaS901S0100000_17(activity2, 3));
                int intExtra = intent.getIntExtra("course_type", -1);
                ClassroomEnterParams classroomEnterParams = new ClassroomEnterParams();
                T tUV = uV();
                if (tUV != null) {
                    lessonId = tUV.getLessonId();
                } else {
                    lessonId = -1;
                }
                if (lessonId > 0) {
                    classroomEnterParams.setLessonId(Long.valueOf(lessonId));
                }
                T tUV2 = uV();
                if (tUV2 != null) {
                    long categoryId = tUV2.getCategoryId();
                    if (categoryId > 0) {
                        classroomEnterParams.setCategoryId(Long.valueOf(categoryId));
                    }
                }
                T tUV3 = uV();
                if (tUV3 != null) {
                    action = tUV3.getAction();
                } else {
                    action = null;
                }
                classroomEnterParams.setAction(action);
                T tUV4 = uV();
                if (tUV4 != null) {
                    lValueOf = Long.valueOf(tUV4.getCourseId());
                } else {
                    lValueOf = null;
                }
                classroomEnterParams.setCourseId(lValueOf);
                T tUV5 = uV();
                if (tUV5 != null) {
                    lValueOf2 = Long.valueOf(tUV5.getAuthorId());
                } else {
                    lValueOf2 = null;
                }
                classroomEnterParams.setAuthorId(lValueOf2);
                T tUV6 = uV();
                if (tUV6 != null) {
                    boolValueOf = Boolean.valueOf(tUV6.getEnterFromClass());
                } else {
                    boolValueOf = null;
                }
                classroomEnterParams.setEnterFromClass(boolValueOf);
                T tUV7 = uV();
                if (tUV7 == null || (sourcePage = tUV7.getSourcePage()) == null) {
                    sourcePage = "";
                }
                classroomEnterParams.setSourcePage(sourcePage);
                T tUV8 = uV();
                if (tUV8 != null) {
                    popupCard = tUV8.getPopupCard();
                } else {
                    popupCard = 0;
                }
                classroomEnterParams.setPopupCardType(popupCard);
                classroomEnterParams.setCourseType(Integer.valueOf(intExtra));
                if (intExtra != 1) {
                    if (intExtra != 3) {
                        if (intExtra != 4) {
                            str = UGCMonitor.TYPE_VIDEO;
                        } else {
                            str = "audio";
                        }
                    } else {
                        str = "combo";
                    }
                } else {
                    str = "live";
                }
                intent.putExtra("lesson_material_type", str);
                C843710WwY rootViewModel = getRootViewModel();
                rootViewModel.a = classroomEnterParams;
                rootViewModel.b.getClass();
                C843710WwY.bl1(getRootViewModel(), intent, null, null, "forestage", 46);
                ((BaseStateViewModel) this.e.getValue()).il1(new ALambdaS904S0100000_20(classroomEnterParams, 43));
                ClassroomPageMonitorEvent.Companion companion = ClassroomPageMonitorEvent.Companion;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                companion.getPageMonitorEvent(contextRequireContext).enterFrom(classroomEnterParams.getSourcePage());
            }
            LifecycleOwnerKt.getLifecycleScope(activity2).launchWhenCreated(new AbsCourseContainerFragment$registerMultiDeviceLogin$1(activity2, this, null));
        }
        AbstractC374180Eez abstractC374180Eez = (AbstractC374180Eez) this.e.getValue();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        AbstractC374180Eez.dl1(abstractC374180Eez, viewLifecycleOwner, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.AbsCourseContainerFragment$listenUserBanState$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((ClassroomPageState) obj).isUserBanned());
            }
        }, false, false, null, new AbsCourseContainerFragment$listenUserBanState$1$2(this, null), 62);
        Context context = getContext();
        if (context == null && (context = getActivity()) == null) {
            FragmentActivity activity3 = getActivity();
            if (activity3 != null && !activity3.isFinishing() && !activity3.isDestroyed()) {
                activity3.finish();
            }
        } else {
            this.j = true;
            this.h.init((QUIModule) new ContainerRootModule(this, view), context, false);
            this.h.setFragment(this);
            QUIManager qUIManager = this.h;
            final int courseType = getCourseType();
            qUIManager.bind(ContainerRootModule.class, new QModel(courseType) { // from class: X.032c
                public final int a;

                public final Object[] LIZ() {
                    return new Object[]{Integer.valueOf(this.a)};
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj instanceof C8199032c) {
                        return CheckNpe.checkEqual(((C8199032c) obj).LIZ(), LIZ());
                    }
                    return false;
                }

                public final int hashCode() {
                    return Objects.hash(LIZ());
                }

                @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
                public final int modelType() {
                    return 0;
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("CourseInfoModel:%s", LIZ());
                }

                {
                    this.a = courseType;
                }
            });
        }
        DeskShortcutManager.LIZ.getClass();
        DeskShortcutManager.LIZJ = false;
        FragmentActivity activity4 = getActivity();
        if (activity4 != null && (supportFragmentManager = activity4.getSupportFragmentManager()) != null) {
            supportFragmentManager.registerFragmentLifecycleCallbacks((FragmentManager.FragmentLifecycleCallbacks) this.k.getValue(), false);
        }
        AbstractC374180Eez abstractC374180Eez2 = (AbstractC374180Eez) this.e.getValue();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        AbstractC374180Eez.dl1(abstractC374180Eez2, viewLifecycleOwner2, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.AbsCourseContainerFragment$deskShortEnableState$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ClassroomPageState) obj).isTrialMode();
            }
        }, false, false, null, new AbsCourseContainerFragment$deskShortEnableState$1$2(null), 62);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutId(), viewGroup, false);
    }
}
