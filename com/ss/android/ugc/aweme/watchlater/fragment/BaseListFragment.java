package com.ss.android.ugc.aweme.watchlater.fragment;

import X.AbstractC564800Lyl;
import X.AbstractC564900Lyv;
import X.C0XNL;
import X.C1230970i1s;
import X.C1499105n8;
import X.C1503905nu;
import X.C1B9D;
import X.C564770Lyi;
import X.C564850Lyq;
import X.C564870Lys;
import X.C565300LzZ;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.pad_api.experiment.PadLongPressSpeedExperiment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.watchlater.experiment.WatchLaterPageOptExperiment;
import com.ss.android.ugc.aweme.watchlater.experiment.WatchLaterRemoveFix;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS589S0200000_13;
import kotlin.jvm.internal.ALambdaS65S0201000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* loaded from: classes6.dex */
public abstract class BaseListFragment extends BasePanelFragment {
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public Job f13699t;
    public final CopyOnWriteArrayList<Aweme> u;

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/watchlater/fragment/BaseListFragment";
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseListFragment";
    }

    public BaseListFragment() {
        super(null);
        this.u = new CopyOnWriteArrayList<>();
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final void MV() {
        int size;
        Set<String> setKl1;
        final C1503905nu c1503905nu = this.f;
        if (c1503905nu == null) {
            return;
        }
        c1503905nu.setListener(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.watchlater.fragment.BaseListFragment$showInvalidFooter$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, BaseListFragment$showInvalidFooter$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(BaseListFragment$showInvalidFooter$1 baseListFragment$showInvalidFooter$1, View view) {
                String simpleName;
                baseListFragment$showInvalidFooter$1.getClass();
                if (!NoDoubleClickUtils.isDoubleClick(view)) {
                    BaseListFragment baseListFragment = this;
                    baseListFragment.OV(new ALambdaS475S0200000_2(c1503905nu, baseListFragment, 62));
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(baseListFragment$showInvalidFooter$1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wat1.fra.BaseListFragment$showInvalidFooter$1", "com_ss_android_ugc_aweme_watchlater_fragment_BaseListFragment$showInvalidFooter$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        WatchLaterDataFlow watchLaterDataFlow = getWatchLaterDataFlow();
        if (watchLaterDataFlow != null && (setKl1 = watchLaterDataFlow.kl1()) != null) {
            size = setKl1.size();
        } else {
            size = 0;
        }
        c1503905nu.LJIJ(size, false);
        c1503905nu.setInvalid(true);
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final void xV(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        OV(new ALambdaS897S0100000_13(this, 660));
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public View CV(Context context) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCV = super.CV(context);
        if (PadLongPressSpeedExperiment.LIZ().LIZ() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCV, R.id.uvg)) != null) {
            ViewExtensionsKt.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        return viewCV;
    }

    public final void TV(List<? extends Aweme> list) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new BaseListFragment$resetWatchLaterInfo$1(list, this, null), 2, null);
    }

    public final void OV(Function1<? super Boolean, Unit> function1) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.message("确认清空所有失效视频");
        duxAlertDialogBuilder.negativeButton("取消", AFLambdaS417S0000000_4.get$arr$(115));
        duxAlertDialogBuilder.positiveButton("确认", new ALambdaS589S0200000_13(this, (BaseListFragment) function1, (Function1<? super Boolean, Unit>) 17));
        duxAlertDialogBuilder.show();
    }

    public static void PV(long j, String str, List list) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "watch_later_list");
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        eventMapBuilderNewBuilder.appendParam("item_num", j);
        eventMapBuilderNewBuilder.appendParam("item_info", list);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("watch_later_delete", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.watchlater.fragment.BaseListFragment", "com.ss.android.ugc.aweme.watchlater.fragment.BaseListFragment", "logDelete", "(Ljava/lang/String;Ljava/util/List;J)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [androidx.fragment.app.Fragment, androidx.lifecycle.LifecycleOwner, com.ss.android.ugc.aweme.watchlater.fragment.BaseListFragment, com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.util.ArrayList] */
    public static void RV(BaseListFragment baseListFragment, int i, boolean z, Function1 function1, int i2) {
        ?? EmptyList;
        HashMap<Aweme, Boolean> map;
        ?? EmptyList2;
        List<C2Model> mDataList;
        C1B9D c1b9d;
        Aweme aweme;
        ?? EmptyList3;
        Set set;
        Set<String> setKl1;
        Set<String> setKl12;
        HashMap<Aweme, Boolean> map2;
        Set set2;
        Set<String> setKl13;
        Set<String> setKl14;
        HashMap<Aweme, Boolean> map3;
        Boolean bool;
        NextLiveData<Integer> nextLiveData;
        Function1 function12 = function1;
        if ((i2 & 2) != 0) {
            z = true;
        }
        if ((i2 & 4) != 0) {
            function12 = null;
        }
        WatchLaterDataFlow watchLaterDataFlow = baseListFragment.getWatchLaterDataFlow();
        if (watchLaterDataFlow != null) {
            C564870Lys shareVM = baseListFragment.getShareVM();
            if (shareVM != null && (nextLiveData = shareVM.d) != null) {
                nextLiveData.setValue(0);
            }
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        baseListFragment.u.clear();
                        List<Aweme> listBl1 = watchLaterDataFlow.bl1();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listBl1) {
                            C1499105n8 c1499105n8GV = baseListFragment.GV();
                            if (c1499105n8GV == null || (map3 = c1499105n8GV.k) == null || (bool = map3.get(obj)) == null || bool.booleanValue()) {
                                arrayList.add(obj);
                            }
                        }
                        baseListFragment.TV(arrayList);
                        if (WatchLaterPageOptExperiment.LIZIZ) {
                            watchLaterDataFlow.y = 0;
                            AbstractC564900Lyv.hl1(watchLaterDataFlow, new AbstractC564800Lyl<T>() { // from class: X.0Lyh
                            });
                            WatchLaterDataFlow watchLaterDataFlow2 = baseListFragment.getWatchLaterDataFlow();
                            if (watchLaterDataFlow2 != null && (setKl14 = watchLaterDataFlow2.kl1()) != null) {
                                set2 = CollectionsKt___CollectionsKt.toSet(setKl14);
                            } else {
                                set2 = null;
                            }
                            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(baseListFragment), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new BaseListFragment$resetWatchLaterInfoByIds$1(set2, baseListFragment, null), 2, null);
                            WatchLaterDataFlow watchLaterDataFlow3 = baseListFragment.getWatchLaterDataFlow();
                            if (watchLaterDataFlow3 != null && (setKl13 = watchLaterDataFlow3.kl1()) != null) {
                                setKl13.clear();
                            }
                            watchLaterDataFlow.fl1();
                            SV(baseListFragment, i, null, null, function12, 6);
                        } else {
                            C1499105n8 c1499105n8GV2 = baseListFragment.GV();
                            if (c1499105n8GV2 != null && (map2 = c1499105n8GV2.k) != null) {
                                EmptyList3 = new ArrayList();
                                for (Map.Entry<Aweme, Boolean> entry : map2.entrySet()) {
                                    if (!entry.getValue().booleanValue()) {
                                        EmptyList3.add(entry.getKey());
                                    }
                                }
                            } else {
                                EmptyList3 = CollectionsKt__CollectionsKt.emptyList();
                            }
                            watchLaterDataFlow.y = EmptyList3.size();
                            AbstractC564900Lyv.hl1(watchLaterDataFlow, new C564850Lyq(CollectionsKt___CollectionsKt.toMutableList((Collection) EmptyList3)));
                            if (EmptyList3.isEmpty()) {
                                WatchLaterDataFlow watchLaterDataFlow4 = baseListFragment.getWatchLaterDataFlow();
                                if (watchLaterDataFlow4 != null && (setKl12 = watchLaterDataFlow4.kl1()) != null) {
                                    set = CollectionsKt___CollectionsKt.toSet(setKl12);
                                } else {
                                    set = null;
                                }
                                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(baseListFragment), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new BaseListFragment$resetWatchLaterInfoByIds$1(set, baseListFragment, null), 2, null);
                                WatchLaterDataFlow watchLaterDataFlow5 = baseListFragment.getWatchLaterDataFlow();
                                if (watchLaterDataFlow5 != null && (setKl1 = watchLaterDataFlow5.kl1()) != null) {
                                    setKl1.clear();
                                }
                            }
                            watchLaterDataFlow.fl1();
                            SV(baseListFragment, i, EmptyList3, null, function12, 4);
                        }
                    }
                } else {
                    baseListFragment.u.clear();
                    C2Feed c2Feed = baseListFragment.d;
                    if (c2Feed != null && (mDataList = c2Feed.getMDataList()) != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (C2Model c2Model : mDataList) {
                            if ((c2Model instanceof C1B9D) && (c1b9d = (C1B9D) c2Model) != null && (aweme = c1b9d.b) != null) {
                                arrayList2.add(aweme);
                            }
                        }
                        EmptyList2 = new ArrayList();
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            if (C565300LzZ.LIZ((Aweme) next)) {
                                EmptyList2.add(next);
                            }
                        }
                    } else {
                        EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    baseListFragment.TV(EmptyList2);
                    AbstractC564900Lyv.hl1(watchLaterDataFlow, new C564770Lyi(EmptyList2));
                    watchLaterDataFlow.fl1();
                    SV(baseListFragment, i, EmptyList2, null, function12, 4);
                }
            } else {
                C1499105n8 c1499105n8GV3 = baseListFragment.GV();
                if (c1499105n8GV3 != null && (map = c1499105n8GV3.k) != null) {
                    EmptyList = new ArrayList();
                    for (Map.Entry<Aweme, Boolean> entry2 : map.entrySet()) {
                        if (entry2.getValue().booleanValue()) {
                            EmptyList.add(entry2.getKey());
                        }
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                AbstractC564900Lyv.hl1(watchLaterDataFlow, new C564770Lyi(EmptyList));
                if (z) {
                    watchLaterDataFlow.y -= EmptyList.size();
                    baseListFragment.TV(EmptyList);
                    if (((Boolean) WatchLaterRemoveFix.LIZIZ.getValue()).booleanValue()) {
                        Job job = baseListFragment.f13699t;
                        if (job != null && job.isActive()) {
                            baseListFragment.u.addAll(EmptyList);
                            Job job2 = baseListFragment.f13699t;
                            if (job2 != null) {
                                job2.invokeOnCompletion(new ALambdaS65S0201000_13((BaseListFragment) baseListFragment, (BaseListFragment) i, (int) function12, (Function1<? super Boolean, Unit>) 5));
                            }
                        } else {
                            baseListFragment.u.clear();
                            SV(baseListFragment, i, EmptyList, null, function12, 4);
                        }
                    } else {
                        SV(baseListFragment, i, EmptyList, null, function12, 4);
                    }
                }
                watchLaterDataFlow.fl1();
            }
            FragmentActivity activity = baseListFragment.getActivity();
            if (activity != null) {
                Class<? extends FragmentActivity> cls = C1230970i1s.LIZ;
                C1230970i1s.LIZ(activity, DetailActivity.class);
            }
        }
    }

    public static void SV(BaseListFragment baseListFragment, int i, List list, List list2, Function1 function1, int i2) {
        List list3 = list2;
        List list4 = list;
        Function1 function12 = null;
        if ((i2 & 2) != 0) {
            list4 = null;
        }
        if ((i2 & 4) != 0) {
            list3 = null;
        }
        if ((i2 & 8) == 0) {
            function12 = function1;
        }
        if (!baseListFragment.s) {
            baseListFragment.s = true;
            baseListFragment.f13699t = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(baseListFragment), null, null, new BaseListFragment$requestRemoveVideo$1(baseListFragment, function12, i, list4, list3, null), 3, null);
        }
    }
}
