package com.bytedance.ies.ugc.aweme.classroom.outline;

import X.AbstractC374180Eez;
import X.C0XNL;
import X.C373940Eeb;
import X.C780490Ucm;
import X.C780510Uco;
import X.C780520Ucp;
import X.C842370WuO;
import X.C842380WuP;
import X.C842390WuQ;
import X.C842410WuS;
import X.C843710WwY;
import X.C844180WxJ;
import X.C844310WxW;
import X.C844320WxX;
import X.C844330WxY;
import X.C844370Wxc;
import X.C844380Wxd;
import X.C844390Wxe;
import X.C844430Wxi;
import X.C844640Wy3;
import X.C845170Wyu;
import X.C845180Wyv;
import X.C845580WzZ;
import X.InterfaceC780500Ucn;
import X.InterfaceC847830X7q;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.classroom.bean.ServiceEntrance;
import com.bytedance.ies.ugc.aweme.classroom.bean.ServiceEntranceType;
import com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomCourseInfoViewModel;
import com.bytedance.ies.ugc.aweme.classroom.datasource.InitialRequestEvent;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.outline.CourseInfoViewHolder;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.outline.CourseServiceViewHolder;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.outline.LessonListContainerViewHolder;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.outline.TrialCourseServiceViewHolder;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.outline.recommend.CommonTitleViewHolder;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.outline.recommend.RecommendGoodsViewHolder;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.outline.skeleton.CourseInfoSkeletonViewHolder;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.outline.skeleton.RecommendListSkeletonViewHolder;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomInitialRequestResultViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomLessonOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonOperationState;
import com.bytedance.ies.ugc.aweme.classroom.model.ClassroomEnterParams;
import com.bytedance.ies.ugc.aweme.classroom.utils.ItemImpressionHelper;
import com.bytedance.ies.ugc.aweme.classroom.utils.hostutil.PadUtils;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes14.dex */
public final class ClassroomOutlineFragment extends AbsFragment {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 179));
    public final ViewModelLazy d;
    public final ViewModelLazy e;
    public final ViewModelLazy f;
    public final ItemImpressionHelper g;
    public final ViewModelLazy h;
    public final ViewModelLazy j;
    public final ViewModelLazy k;
    public final ViewModelLazy l;

    /* renamed from: m, reason: collision with root package name */
    public final ViewModelLazy f7640m;
    public final ViewModelLazy n;
    public final ViewModelLazy o;
    public final C844310WxW p;

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/classroom/outline/ClassroomOutlineFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ClassroomOutlineFragment";
    }

    public final C844430Wxi AV() {
        return (C844430Wxi) this.k.getValue();
    }

    public final View BV() {
        View view = getView();
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ssx);
        }
        return null;
    }

    public final C843710WwY getRootViewModel() {
        return (C843710WwY) this.d.getValue();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        EventCenter.unregisterJsEventSubscriber("classroom_notify_paper_finish", this.p);
    }

    public final InterfaceC847830X7q<InterfaceC780500Ucn> wV() {
        return zV().getData();
    }

    public final EzListAdapter<String, InterfaceC780500Ucn> xV() {
        return (EzListAdapter) this.c.getValue();
    }

    public final ClassroomRecommendListViewModel zV() {
        return (ClassroomRecommendListViewModel) this.f.getValue();
    }

    public final RecyclerView getRecyclerView() {
        View view = getView();
        if (view != null) {
            return (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ssy);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v36, types: [X.0WxW] */
    public ClassroomOutlineFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(C843710WwY.class);
        ALambdaS851S0100000_20 aLambdaS851S0100000_20 = new ALambdaS851S0100000_20((Fragment) this, 199);
        AFLambdaS318S0000000_20 aFLambdaS318S0000000_20 = AFLambdaS318S0000000_20.get$arr$(81);
        this.d = C845580WzZ.LIZ(this, orCreateKotlinClass, aLambdaS851S0100000_20, aFLambdaS318S0000000_20);
        this.e = C845580WzZ.LIZ(this, Reflection.getOrCreateKotlinClass(ClassroomLessonOperationViewModel.class), new ALambdaS851S0100000_20((Fragment) this, 199), aFLambdaS318S0000000_20);
        this.f = C845580WzZ.LIZ(this, Reflection.getOrCreateKotlinClass(ClassroomRecommendListViewModel.class), new ALambdaS851S0100000_20(new ALambdaS851S0100000_20((Fragment) this, 203), (Function0<? extends ViewModelStoreOwner>) 204), new ALambdaS851S0100000_20(this, 181));
        this.g = new ItemImpressionHelper();
        this.h = C845580WzZ.LIZ(this, Reflection.getOrCreateKotlinClass(ClassroomCourseInfoViewModel.class), new ALambdaS851S0100000_20((Fragment) this, 199), aFLambdaS318S0000000_20);
        this.j = C845580WzZ.LIZ(this, Reflection.getOrCreateKotlinClass(OutlineOperationViewModel.class), new ALambdaS851S0100000_20((Fragment) this, 199), aFLambdaS318S0000000_20);
        this.k = C845580WzZ.LIZ(this, Reflection.getOrCreateKotlinClass(C844430Wxi.class), new ALambdaS851S0100000_20((Fragment) this, 199), aFLambdaS318S0000000_20);
        this.l = C845580WzZ.LIZ(this, Reflection.getOrCreateKotlinClass(ClassroomInitialRequestResultViewModel.class), new ALambdaS851S0100000_20((Fragment) this, 199), aFLambdaS318S0000000_20);
        this.f7640m = C845580WzZ.LIZ(this, Reflection.getOrCreateKotlinClass(C844390Wxe.class), new ALambdaS851S0100000_20((Fragment) this, 199), aFLambdaS318S0000000_20);
        this.n = C845580WzZ.LIZ(this, Reflection.getOrCreateKotlinClass(C845180Wyv.class), new ALambdaS851S0100000_20((Fragment) this, 199), aFLambdaS318S0000000_20);
        this.o = C845580WzZ.LIZ(this, Reflection.getOrCreateKotlinClass(C844180WxJ.class), new ALambdaS851S0100000_20((Fragment) this, 199), aFLambdaS318S0000000_20);
        this.p = new JsEventSubscriber() { // from class: X.0WxW
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                String string2;
                List<ServiceEntrance> list;
                Object next;
                int iIntValue;
                Long courseId;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null && (string = params.getString("course_id")) != null) {
                    ClassroomEnterParams classroomEnterParams = this.a.getRootViewModel().a;
                    Integer numValueOf = null;
                    if (classroomEnterParams != null && (courseId = classroomEnterParams.getCourseId()) != null) {
                        string2 = courseId.toString();
                    } else {
                        string2 = null;
                    }
                    if (Intrinsics.areEqual(string, string2)) {
                        Iterator<InterfaceC780500Ucn> it = this.a.wV().getData().iterator();
                        int i = 0;
                        while (true) {
                            if (it.hasNext()) {
                                if (it.next() instanceof C844320WxX) {
                                    break;
                                } else {
                                    i++;
                                }
                            } else {
                                i = -1;
                                break;
                            }
                        }
                        Integer numValueOf2 = Integer.valueOf(i);
                        if (numValueOf2.intValue() != -1) {
                            int iIntValue2 = numValueOf2.intValue();
                            InterfaceC780500Ucn interfaceC780500Ucn = this.a.wV().getData().get(iIntValue2);
                            if (!(interfaceC780500Ucn instanceof C844320WxX)) {
                                interfaceC780500Ucn = null;
                            }
                            C844320WxX c844320WxX = (C844320WxX) interfaceC780500Ucn;
                            if (c844320WxX != null && (list = c844320WxX.LIZ) != null) {
                                Iterator<T> it2 = list.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        next = it2.next();
                                        if (Intrinsics.areEqual(((ServiceEntrance) next).getServiceType(), ServiceEntranceType.HOMEWORK.getValue())) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                ServiceEntrance serviceEntrance = (ServiceEntrance) next;
                                if (serviceEntrance == null) {
                                    return;
                                }
                                Integer badgeNumber = serviceEntrance.getBadgeNumber();
                                if (badgeNumber != null && (iIntValue = badgeNumber.intValue()) > 1) {
                                    numValueOf = Integer.valueOf(iIntValue - 1);
                                }
                                serviceEntrance.setBadgeNumber(numValueOf);
                                this.a.wV().LIZLLL(iIntValue2, new C844320WxX(list));
                            }
                        }
                    }
                }
            }
        };
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (newConfig.orientation != 0) {
            for (Object obj : wV().getData()) {
                if (obj instanceof C844320WxX) {
                    if (obj != null) {
                        xV().notifyItemChanged(wV().getData().indexOf(obj));
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0126 A[PHI: r5
      0x0126: PHI (r5v4 java.lang.Integer) = (r5v3 java.lang.Integer), (r5v2 java.lang.Integer) binds: [B:60:0x0161, B:48:0x0124] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void CV(com.bytedance.ies.ugc.aweme.classroom.model.LessonState r16) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.outline.ClassroomOutlineFragment.CV(com.bytedance.ies.ugc.aweme.classroom.model.LessonState):void");
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (PadUtils.LIZJ() && (view2 = getView()) != null) {
            view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.BGPrimary));
        }
        xV().getTypePool().getRealPool().register(C780520Ucp.class, CommonTitleViewHolder.class, null);
        xV().getTypePool().getRealPool().register(C845170Wyu.class, RecommendGoodsViewHolder.class, null);
        xV().getTypePool().getRealPool().register(C780510Uco.class, RecommendListSkeletonViewHolder.class, null);
        xV().getTypePool().getRealPool().register(C842370WuO.class, CourseInfoViewHolder.class, null);
        xV().getTypePool().getRealPool().register(C844320WxX.class, CourseServiceViewHolder.class, null);
        xV().getTypePool().getRealPool().register(C844330WxY.class, TrialCourseServiceViewHolder.class, null);
        xV().getTypePool().getRealPool().register(C780490Ucm.class, CourseInfoSkeletonViewHolder.class, null);
        xV().getTypePool().getRealPool().register(C844380Wxd.class, LessonListContainerViewHolder.class, null);
        xV().getTypePool().getRealPool().register(C844370Wxc.class, C842410WuS.class, null);
        xV().getTypePool().getRealPool().register(C842390WuQ.class, C842380WuP.class, null);
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        }
        RecyclerView recyclerView2 = getRecyclerView();
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(xV());
        }
        RecyclerView recyclerView3 = getRecyclerView();
        if (recyclerView3 != null) {
            this.g.LIZ(recyclerView3);
        }
        View viewBV = BV();
        if (viewBV != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewBV, R.id.bq0)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: com.bytedance.ies.ugc.aweme.classroom.outline.ClassroomOutlineFragment$initView$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, ClassroomOutlineFragment$initView$2.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(ClassroomOutlineFragment$initView$2 classroomOutlineFragment$initView$2, View view3) {
                    ((AbstractC374180Eez) classroomOutlineFragment$initView$2.a.f7640m.getValue()).el1(new ALambdaS851S0100000_20(classroomOutlineFragment$initView$2.a, 182));
                    String simpleName = null;
                    EzListViewModel.loadMore$default(classroomOutlineFragment$initView$2.a.zV(), false, 0, 3, null);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(classroomOutlineFragment$initView$2.toString());
                            sb.append(',');
                            if (view3 != null) {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.out9.ClassroomOutlineFragment$initView$2", "com_bytedance_ies_ugc_aweme_classroom_outline_ClassroomOutlineFragment$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        wV().LJII(CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC780500Ucn[]{new C780490Ucm(true), new C780520Ucp(), new C780510Uco(true)}));
        xV().observeViewModel(zV());
        AbstractC374180Eez abstractC374180Eez = (AbstractC374180Eez) this.f7640m.getValue();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        AbstractC374180Eez.dl1(abstractC374180Eez, viewLifecycleOwner, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.outline.ClassroomOutlineFragment$initObserver$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((InitialRequestEvent) obj).getType();
            }
        }, false, false, null, new ClassroomOutlineFragment$initObserver$1$2(this, null), 62);
        AbstractC374180Eez abstractC374180Eez2 = (AbstractC374180Eez) this.l.getValue();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        AbstractC374180Eez.dl1(abstractC374180Eez2, viewLifecycleOwner2, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.outline.ClassroomOutlineFragment$initObserver$2$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C844640Wy3) obj).LIZ;
            }
        }, false, false, null, new ClassroomOutlineFragment$initObserver$2$2(this, null), 62);
        zV().observeLoadSuccess(new ClassroomOutlineFragment$initObserver$3(this, null));
        zV().observeLoadError(new ClassroomOutlineFragment$initObserver$4(this, null));
        zV().observeLoadingMore(new ClassroomOutlineFragment$initObserver$5(this, null));
        C844430Wxi c844430WxiAV = AV();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        ClassroomOutlineFragment$initObserver$6$1 classroomOutlineFragment$initObserver$6$1 = new ClassroomOutlineFragment$initObserver$6$1(this, null);
        Lifecycle.State state = Lifecycle.State.CREATED;
        c844430WxiAV.getClass();
        Intrinsics.checkNotNullParameter(state, "state");
        C373940Eeb.LIZ(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner3), Dispatchers.getMain().getImmediate(), new ALambdaS945S0100000_8((Function1) null, (Function1<? super Throwable, Unit>) 18), new OutlineLoadStateViewModel$subscribeLoadState$2(viewLifecycleOwner3, state, c844430WxiAV, classroomOutlineFragment$initObserver$6$1, null), 2);
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        AbstractC374180Eez.dl1(c844430WxiAV, viewLifecycleOwner4, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.outline.ClassroomOutlineFragment$initObserver$6$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((OutlineLoadState) obj).getCourseAndLessonLoadState();
            }
        }, false, false, null, new ClassroomOutlineFragment$initObserver$6$3(this, null), 62);
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        AbstractC374180Eez.dl1(c844430WxiAV, viewLifecycleOwner5, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.outline.ClassroomOutlineFragment$initObserver$6$4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((OutlineLoadState) obj).getRecommendListLoadState();
            }
        }, false, false, null, new ClassroomOutlineFragment$initObserver$6$5(this, null), 62);
        AbstractC374180Eez abstractC374180Eez3 = (AbstractC374180Eez) this.j.getValue();
        LifecycleOwner viewLifecycleOwner6 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        AbstractC374180Eez.dl1(abstractC374180Eez3, viewLifecycleOwner6, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.outline.ClassroomOutlineFragment$initObserver$7$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((OutlineOperationState) obj).getLogRecommendCardsShowEvent();
            }
        }, false, false, null, new ClassroomOutlineFragment$initObserver$7$2(this, null), 62);
        AbstractC374180Eez abstractC374180Eez4 = (AbstractC374180Eez) this.j.getValue();
        LifecycleOwner viewLifecycleOwner7 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner7, "getViewLifecycleOwner(...)");
        AbstractC374180Eez.dl1(abstractC374180Eez4, viewLifecycleOwner7, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.outline.ClassroomOutlineFragment$initObserver$8$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((OutlineOperationState) obj).getRefreshServiceEntrance();
            }
        }, false, false, null, new ClassroomOutlineFragment$initObserver$8$2(this, null), 56);
        AbstractC374180Eez abstractC374180Eez5 = (AbstractC374180Eez) this.e.getValue();
        LifecycleOwner viewLifecycleOwner8 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner8, "getViewLifecycleOwner(...)");
        AbstractC374180Eez.dl1(abstractC374180Eez5, viewLifecycleOwner8, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.outline.ClassroomOutlineFragment$initObserver$9$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonOperationState) obj).getSwitchLesson();
            }
        }, true, false, null, new ClassroomOutlineFragment$initObserver$9$2(this, null), 56);
        EventCenter.registerJsEventSubscriber("classroom_notify_paper_finish", this.p);
        EzListViewModel.loadMore$default(zV(), false, 0, 3, null);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d068a, viewGroup, false);
    }

    public final void vV(int i, List<? extends InterfaceC780500Ucn> list, boolean z) {
        if (((ArrayList) list).isEmpty()) {
            return;
        }
        int i2 = 0;
        for (IndexedValue indexedValue : CollectionsKt___CollectionsKt.withIndex(list)) {
            int index = indexedValue.getIndex();
            if (!uV((i - i2) + index, (InterfaceC780500Ucn) indexedValue.getValue(), z)) {
                i2++;
            }
        }
    }

    public final boolean uV(int i, InterfaceC780500Ucn interfaceC780500Ucn, boolean z) {
        Iterator<InterfaceC780500Ucn> it = wV().getData().iterator();
        int i2 = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(interfaceC780500Ucn.getClass(), it.next().getClass())) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        List<InterfaceC780500Ucn> data = wV().getData();
        if (i2 < 0) {
            if (!data.isEmpty() && i >= 0 && i < data.size()) {
                wV().LJIIIIZZ(i, interfaceC780500Ucn);
                return true;
            }
            wV().add(interfaceC780500Ucn);
            return true;
        }
        if (z && i != i2) {
            if ((!data.isEmpty()) && i >= 0 && i < data.size()) {
                wV().LJIIIIZZ(i, interfaceC780500Ucn);
                if ((i2 <= i || (i2 = i2 + 1) >= 0) && i2 < wV().getData().size()) {
                    wV().LIZJ(i2);
                }
                return false;
            }
            wV().LIZJ(i2);
            wV().add(interfaceC780500Ucn);
            return false;
        }
        wV().LIZLLL(i2, interfaceC780500Ucn);
        return false;
    }
}
