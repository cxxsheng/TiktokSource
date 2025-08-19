package com.ss.android.ugc.aweme.watchlater.fragment;

import X.AbstractC564900Lyv;
import X.C034B;
import X.C1318404z5;
import X.C1456505gG;
import X.C1499105n8;
import X.C1501105nS;
import X.C1987907jm;
import X.C564840Lyp;
import X.C564870Lys;
import X.C565010Lz6;
import X.C565170LzM;
import X.C565300LzZ;
import X.RunnableC564970Lz2;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS151S0100000_13;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.pad_api.experiment.PadLongPressSpeedExperiment;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.watchlater.experiment.WatchLaterPageOptExperiment;
import com.ss.android.ugc.aweme.watchlater.quick.module.WatchLaterRootModule;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterRecommendVM;
import com.ss.ugc.aweme.WatchLaterInfoStruct;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes6.dex */
public class WatchLaterListFragment extends BaseListFragment {
    public static final /* synthetic */ int C = 0;
    public int B;
    public DmtStatusView w;
    public RelativeLayout x;
    public TextView y;
    public final QUIManager v = new QUIManager();
    public final AObjectS151S0100000_13 z = new AObjectS151S0100000_13(this, 112);
    public final AObjectS151S0100000_13 A = new AObjectS151S0100000_13(this, 111);

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BaseListFragment, com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/watchlater/fragment/WatchLaterListFragment";
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BaseListFragment, com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "WatchLaterListFragment";
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final Observer<C034B> getObserver() {
        return this.z;
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        XV();
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final void wV() {
        DmtStatusView dmtStatusViewLJIIJJI;
        C2Feed c2Feed = this.d;
        if (c2Feed != null && (dmtStatusViewLJIIJJI = c2Feed.LJIIJJI()) != null) {
            dmtStatusViewLJIIJJI.showError2();
        }
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final void AV() {
        if (this.g.LIZJ || !this.k) {
            FunctoolsKt.LIZIZ(this);
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new WatchLaterListFragment$doLoadMoreUpwards$1(this, null), 3, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final void BV() {
        List<Aweme> listBl1;
        boolean z = C1987907jm.LIZ;
        if (C1987907jm.LIZ) {
            WatchLaterDataFlow watchLaterDataFlow = getWatchLaterDataFlow();
            if (watchLaterDataFlow != null && (listBl1 = watchLaterDataFlow.bl1()) != null) {
                UV(listBl1);
                return;
            }
            return;
        }
        super.BV();
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final void JV() {
        DmtStatusView dmtStatusView;
        NextLiveData<Boolean> nextLiveData;
        C1499105n8 c1499105n8GV = GV();
        if (c1499105n8GV != null && (nextLiveData = c1499105n8GV.g) != null) {
            nextLiveData.setValue(Boolean.TRUE);
        }
        boolean z = C1987907jm.LIZ;
        if (C1987907jm.LIZ && (dmtStatusView = this.w) != null) {
            dmtStatusView.showError2();
        }
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final void KV() {
        NextLiveData<Boolean> nextLiveData;
        C1499105n8 c1499105n8GV = GV();
        if (c1499105n8GV != null && (nextLiveData = c1499105n8GV.g) != null) {
            nextLiveData.setValue(Boolean.TRUE);
        }
        DmtStatusView dmtStatusView = this.w;
        if (dmtStatusView != null) {
            dmtStatusView.showError2();
        }
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final void jC() {
        if (this.g.LIZ) {
            FunctoolsKt.LIZIZ(this);
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new WatchLaterListFragment$doRefresh$1(this, null), 3, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final void zV() {
        if (this.g.LIZIZ || !this.l) {
            FunctoolsKt.LIZIZ(this);
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new WatchLaterListFragment$doLoadMoreDownwards$1(this, null), 3, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final void NV() {
        boolean z;
        SmartRefreshLayout smartRefreshLayout;
        WatchLaterDataFlow watchLaterDataFlow = getWatchLaterDataFlow();
        if (watchLaterDataFlow != null) {
            AbstractC564900Lyv<T, K> abstractC564900Lyv = watchLaterDataFlow.p.LIZ;
            boolean z2 = false;
            if (abstractC564900Lyv.n) {
                z = true;
            } else {
                z = false;
            }
            this.l = z;
            if (abstractC564900Lyv.o) {
                z2 = true;
            }
            this.k = z2;
            C2Feed c2Feed = this.d;
            if (c2Feed != null && (smartRefreshLayout = c2Feed.f) != null) {
                smartRefreshLayout.setEnableRefresh(z2);
            }
        }
    }

    public final int VV() {
        int i;
        int size;
        Set<String> setKl1;
        WatchLaterDataFlow watchLaterDataFlow = getWatchLaterDataFlow();
        if (watchLaterDataFlow != null) {
            i = watchLaterDataFlow.y;
        } else {
            i = 0;
        }
        WatchLaterDataFlow watchLaterDataFlow2 = getWatchLaterDataFlow();
        if (watchLaterDataFlow2 != null && (setKl1 = watchLaterDataFlow2.kl1()) != null) {
            size = setKl1.size();
        } else {
            size = 0;
        }
        Integer numValueOf = Integer.valueOf(i - size);
        if (numValueOf.intValue() <= 0) {
            return 0;
        }
        return numValueOf.intValue();
    }

    public final void XV() {
        NextLiveData<Boolean> nextLiveData;
        Lazy lazy = WatchLaterPageOptExperiment.LIZ;
        if (WatchLaterPageOptExperiment.LIZIZ) {
            RelativeLayout relativeLayout = this.x;
            if (relativeLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout, new ACListenerS40S0100000_2(this, 4391));
            }
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new WatchLaterListFragment$showBottomBar$2(this, null), 3, null);
            C1499105n8 c1499105n8GV = GV();
            if (c1499105n8GV != null && (nextLiveData = c1499105n8GV.b) != null) {
                nextLiveData.observe(this, new C1318404z5(new ALambdaS886S0100000_2(this, 426)));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final void HV() {
        C1499105n8 c1499105n8GV;
        NextLiveData<Pair<Aweme, Integer>> nextLiveData;
        NextLiveData<List<C565010Lz6>> nextLiveData2;
        if (C1987907jm.LIZ) {
            C1499105n8 c1499105n8GV2 = GV();
            if (c1499105n8GV2 != null) {
                c1499105n8GV2.a = this.d;
            }
            this.v.bind(WatchLaterRootModule.class, null);
            C1499105n8 c1499105n8GV3 = GV();
            if (c1499105n8GV3 != null && (nextLiveData2 = c1499105n8GV3.p) != null) {
                nextLiveData2.observe(this, this.A);
            }
        }
        if (WatchLaterPageOptExperiment.LIZIZ && (c1499105n8GV = GV()) != null && (nextLiveData = c1499105n8GV.q) != null) {
            nextLiveData.observe(this, new C1318404z5(new ALambdaS886S0100000_2(this, 425)), false);
        }
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final void vV() {
        DmtStatusView dmtStatusViewLJIIJJI;
        NextLiveData<Integer> nextLiveData;
        Integer value;
        View viewFindViewById;
        DmtStatusView dmtStatusViewLJIIJJI2;
        C564870Lys shareVM = getShareVM();
        if (shareVM != null && (nextLiveData = shareVM.b) != null && (value = nextLiveData.getValue()) != null && value.intValue() > 0) {
            C2Feed c2Feed = this.d;
            if (c2Feed != null && (dmtStatusViewLJIIJJI2 = c2Feed.LJIIJJI()) != null) {
                dmtStatusViewLJIIJJI2.showError3();
            }
            FragmentActivity activity = getActivity();
            if (activity != null && (viewFindViewById = activity.findViewById(R.id.gcr)) != null) {
                ViewExtensionsKt.makeGone(viewFindViewById);
                return;
            }
            return;
        }
        C2Feed c2Feed2 = this.d;
        if (c2Feed2 == null || (dmtStatusViewLJIIJJI = c2Feed2.LJIIJJI()) == null) {
            return;
        }
        dmtStatusViewLJIIJJI.showEmpty();
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final void IV(boolean z) {
        NextLiveData<Boolean> nextLiveData;
        int i;
        NextLiveData<Boolean> nextLiveData2;
        NextLiveData<Boolean> nextLiveData3;
        Lazy lazy = WatchLaterPageOptExperiment.LIZ;
        if (WatchLaterPageOptExperiment.LIZIZ) {
            WatchLaterDataFlow watchLaterDataFlow = getWatchLaterDataFlow();
            if (watchLaterDataFlow != null) {
                i = watchLaterDataFlow.y;
            } else {
                i = 0;
            }
            if (z && i > 0) {
                C1499105n8 c1499105n8GV = GV();
                if (c1499105n8GV != null && (nextLiveData3 = c1499105n8GV.g) != null) {
                    nextLiveData3.setValue(Boolean.FALSE);
                    return;
                }
                return;
            }
            C1499105n8 c1499105n8GV2 = GV();
            if (c1499105n8GV2 == null || (nextLiveData2 = c1499105n8GV2.g) == null) {
                return;
            }
            nextLiveData2.setValue(Boolean.valueOf(z));
            return;
        }
        C1499105n8 c1499105n8GV3 = GV();
        if (c1499105n8GV3 == null || (nextLiveData = c1499105n8GV3.g) == null) {
            return;
        }
        nextLiveData.setValue(Boolean.valueOf(z));
    }

    @Subscribe
    public final void onClearEvent(C1456505gG event) {
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(event, "event");
        int i2 = event.LIZ;
        if (i2 == 1 || i2 == 2) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ox5)) != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
            if (event.LIZ == 1) {
                WatchLaterDataFlow watchLaterDataFlow = getWatchLaterDataFlow();
                if (watchLaterDataFlow == null || (i = watchLaterDataFlow.y - this.B) < 0) {
                    i = 0;
                }
                this.B = 0;
                WatchLaterDataFlow watchLaterDataFlow2 = getWatchLaterDataFlow();
                if (watchLaterDataFlow2 != null) {
                    watchLaterDataFlow2.y = i;
                }
            }
            WatchLaterDataFlow watchLaterDataFlow3 = getWatchLaterDataFlow();
            if (watchLaterDataFlow3 != null) {
                watchLaterDataFlow3.fl1();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment
    public final View EV(Context context) {
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        DuxVacantView duxVacantView = new DuxVacantView(context, null, null, 14);
        TextView titleView = duxVacantView.getTitleView();
        titleView.setText("暂无未看完内容");
        titleView.setPadding(0, 0, 0, 0);
        titleView.setTextSize(1, 17.0f);
        ViewGroup.LayoutParams layoutParams = titleView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(titleView, marginLayoutParams);
            TextView descView = duxVacantView.getDescView();
            descView.setText("看完的视频已自动移入最近看完列表");
            descView.setPadding(0, 0, 0, 0);
            descView.setTextSize(1, 14.0f);
            ViewGroup.LayoutParams layoutParams2 = descView.getLayoutParams();
            if (layoutParams2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(descView, marginLayoutParams2);
                ViewExtensionsKt.makeGone(duxVacantView.getBtnView());
                ViewExtensionsKt.makeGone(duxVacantView.getSolutionEntranceView());
                duxVacantView.disableAutoFitImageSize();
                duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.STANDARD);
                duxVacantView.setStatusImage(ContextCompat.getDrawable(duxVacantView.getRootView().getContext(), R.drawable.__res_0x7f083473));
                duxVacantView.setAlignment(DuxVacantView.Alignment.CENTER);
                duxVacantView.setOnGuideBtnClickListener(new ACListenerS40S0100000_2(this, 4390));
                return duxVacantView;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public final void UV(List<? extends Aweme> list) {
        boolean z;
        NextLiveData<Integer> nextLiveData;
        NextLiveData<Integer> nextLiveData2;
        WatchLaterRecommendVM watchLaterRecommendVMFV;
        WatchLaterRecommendVM watchLaterRecommendVMFV2;
        NextLiveData<Integer> nextLiveData3;
        NextLiveData<Integer> nextLiveData4;
        WatchLaterRecommendVM watchLaterRecommendVMFV3;
        List<Aweme> listZk1;
        WatchLaterRecommendVM watchLaterRecommendVMFV4;
        NextLiveData<Integer> nextLiveData5;
        NextLiveData<Integer> nextLiveData6;
        int size = list.size();
        WatchLaterRecommendVM watchLaterRecommendVMFV5 = FV();
        boolean z2 = true;
        if (watchLaterRecommendVMFV5 != null && watchLaterRecommendVMFV5.c) {
            z = true;
        } else {
            z = false;
        }
        if (z && (watchLaterRecommendVMFV3 = FV()) != null && (listZk1 = watchLaterRecommendVMFV3.Zk1()) != null && !listZk1.isEmpty() && (watchLaterRecommendVMFV4 = FV()) != null && watchLaterRecommendVMFV4.a) {
            if (size == 0) {
                C1499105n8 c1499105n8GV = GV();
                if (c1499105n8GV != null && (nextLiveData6 = c1499105n8GV.h) != null) {
                    nextLiveData6.setValue(4);
                }
                IV(true);
                this.g.LIZ();
                return;
            }
            C1499105n8 c1499105n8GV2 = GV();
            if (c1499105n8GV2 != null && (nextLiveData5 = c1499105n8GV2.h) != null) {
                nextLiveData5.setValue(5);
            }
            IV(false);
            this.g.LIZ();
            return;
        }
        WatchLaterRecommendVM watchLaterRecommendVMFV6 = FV();
        if (watchLaterRecommendVMFV6 != null && !watchLaterRecommendVMFV6.c && (((watchLaterRecommendVMFV = FV()) == null || !Intrinsics.areEqual(watchLaterRecommendVMFV.b, Boolean.FALSE)) && (watchLaterRecommendVMFV2 = FV()) != null && watchLaterRecommendVMFV2.a)) {
            if (size == 0) {
                C1499105n8 c1499105n8GV3 = GV();
                if (c1499105n8GV3 != null && (nextLiveData4 = c1499105n8GV3.h) != null) {
                    nextLiveData4.setValue(2);
                }
                IV(true);
                this.g.LIZ();
                return;
            }
            if (1 <= size && size < 4) {
                C1499105n8 c1499105n8GV4 = GV();
                if (c1499105n8GV4 != null && (nextLiveData3 = c1499105n8GV4.h) != null) {
                    nextLiveData3.setValue(3);
                }
                IV(false);
                this.g.LIZ();
                return;
            }
        } else {
            if (size == 0) {
                C1499105n8 c1499105n8GV5 = GV();
                if (c1499105n8GV5 != null && (nextLiveData = c1499105n8GV5.h) != null) {
                    nextLiveData.setValue(1);
                }
            }
            IV(z2);
            this.g.LIZ();
        }
        C1499105n8 c1499105n8GV6 = GV();
        if (c1499105n8GV6 != null && (nextLiveData2 = c1499105n8GV6.h) != null) {
            nextLiveData2.setValue(6);
        }
        z2 = false;
        IV(z2);
        this.g.LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void onAddWatchLaterEvent(C565170LzM event) {
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Aweme> nextLiveData2;
        SmartRefreshLayout smartRefreshLayout;
        List<Aweme> listBl1;
        Aweme aweme;
        WatchLaterInfoStruct watchLaterInfoStruct;
        WatchLaterDataFlow watchLaterDataFlow;
        boolean zBooleanValue;
        List<Aweme> listZk1;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZJ) {
            WatchLaterRecommendVM watchLaterRecommendVMFV = FV();
            Aweme aweme2 = null;
            if (watchLaterRecommendVMFV != null && (listZk1 = watchLaterRecommendVMFV.Zk1()) != null) {
                Iterator<T> it = listZk1.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((Aweme) next).getAid(), event.LIZ)) {
                        aweme2 = next;
                        break;
                    }
                }
                aweme2 = aweme2;
            }
            if (aweme2 == null) {
                this.k = true;
                WatchLaterDataFlow watchLaterDataFlow2 = getWatchLaterDataFlow();
                if (watchLaterDataFlow2 != null) {
                    Boolean boolValueOf = Boolean.valueOf(this.k);
                    if (boolValueOf != null) {
                        zBooleanValue = boolValueOf.booleanValue();
                    } else {
                        zBooleanValue = watchLaterDataFlow2.a.LIZJ;
                    }
                    watchLaterDataFlow2.o = zBooleanValue;
                    watchLaterDataFlow2.n = watchLaterDataFlow2.a.LIZIZ;
                }
                WatchLaterDataFlow watchLaterDataFlow3 = getWatchLaterDataFlow();
                if (watchLaterDataFlow3 != null && (listBl1 = watchLaterDataFlow3.bl1()) != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) listBl1)) != null && (watchLaterInfoStruct = aweme.watchLaterInfo) != null && (watchLaterDataFlow = getWatchLaterDataFlow()) != null) {
                    watchLaterDataFlow.w = watchLaterInfoStruct.addTimestamp;
                }
                C2Feed c2Feed = this.d;
                if (c2Feed != null && (smartRefreshLayout = c2Feed.f) != null) {
                    smartRefreshLayout.setEnableRefresh(this.k);
                    return;
                }
                return;
            }
            C564870Lys shareVM = getShareVM();
            if (shareVM != null && (nextLiveData2 = shareVM.e) != null) {
                nextLiveData2.setValue(aweme2);
            }
            WatchLaterRecommendVM watchLaterRecommendVMFV2 = FV();
            if (watchLaterRecommendVMFV2 != null) {
                String str = event.LIZ;
                if (str == null) {
                    str = "";
                }
                watchLaterRecommendVMFV2.bl1(str);
            }
            WatchLaterDataFlow watchLaterDataFlow4 = getWatchLaterDataFlow();
            if (watchLaterDataFlow4 != null) {
                watchLaterDataFlow4.y++;
                AbstractC564900Lyv.hl1(watchLaterDataFlow4, new C564840Lyp(0, CollectionsKt__CollectionsKt.mutableListOf(aweme2)));
            }
            WatchLaterDataFlow watchLaterDataFlow5 = getWatchLaterDataFlow();
            if (watchLaterDataFlow5 != null) {
                watchLaterDataFlow5.fl1();
            }
            if (C565300LzZ.LIZ(aweme2)) {
                WatchLaterDataFlow watchLaterDataFlow6 = getWatchLaterDataFlow();
                if (watchLaterDataFlow6 != null) {
                    watchLaterDataFlow6.A++;
                }
                C1499105n8 c1499105n8GV = GV();
                if (c1499105n8GV != null && (nextLiveData = c1499105n8GV.e) != null) {
                    nextLiveData.setValue(Boolean.TRUE);
                }
            }
            String aid = aweme2.getAid();
            if (aid == null) {
                return;
            }
            this.e = new RunnableC564970Lz2(this, aid);
        }
    }

    public final DuxVacantView WV(boolean z) throws Resources.NotFoundException {
        String string;
        String string2;
        Context context = getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        if (z) {
            string = getString(R.string.__res_0x7f11b850);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (PadLongPressSpeedExperiment.LIZ().LIZ()) {
                string2 = getString(R.string.__res_0x7f11b84e);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            } else {
                string2 = getString(R.string.__res_0x7f11b84d);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
        } else {
            string = getString(R.string.__res_0x7f11b85c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            string2 = getString(R.string.__res_0x7f11b852);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        }
        String string3 = getString(R.string.__res_0x7f11b855);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        DuxVacantView duxVacantView = new DuxVacantView(context, null, null, 14);
        TextView titleView = duxVacantView.getTitleView();
        titleView.setText(string);
        titleView.setPadding(0, 0, 0, 0);
        C1501105nS.LIZJ(titleView, 17.0f, 0.0f, 6);
        ViewGroup.LayoutParams layoutParams = titleView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(titleView, marginLayoutParams);
            TextView descView = duxVacantView.getDescView();
            descView.setText(string2);
            descView.setPadding(0, 0, 0, 0);
            C1501105nS.LIZJ(descView, 14.0f, 0.0f, 6);
            ViewGroup.LayoutParams layoutParams2 = descView.getLayoutParams();
            if (layoutParams2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(descView, marginLayoutParams2);
                DuxButton btnView = duxVacantView.getBtnView();
                if (z) {
                    ViewExtensionsKt.makeGone(btnView);
                } else {
                    btnView.setText(string3);
                    C1501105nS.LIZJ(btnView, 15.0f, 0.0f, 6);
                    btnView.LIZ(R.style.__res_0x7f120371);
                    ViewGroup.LayoutParams layoutParams3 = btnView.getLayoutParams();
                    if (layoutParams3 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                        marginLayoutParams3.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(btnView, marginLayoutParams3);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                }
                ViewExtensionsKt.makeGone(duxVacantView.getSolutionEntranceView());
                duxVacantView.disableAutoFitImageSize();
                duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.STANDARD);
                duxVacantView.setStatusImage(ContextCompat.getDrawable(duxVacantView.getRootView().getContext(), R.drawable.__res_0x7f083473));
                duxVacantView.setAlignment(DuxVacantView.Alignment.CENTER);
                duxVacantView.setOnGuideBtnClickListener(new ACListenerS40S0100000_2(this, 4393));
                return duxVacantView;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        TextView textView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Lazy lazy = WatchLaterPageOptExperiment.LIZ;
        if (WatchLaterPageOptExperiment.LIZIZ) {
            RelativeLayout relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ox5);
            this.x = relativeLayout;
            if (relativeLayout != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout, R.id._48o_res_0x7f0aca23);
            } else {
                textView = null;
            }
            this.y = textView;
        }
    }

    @Override // com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (C1987907jm.LIZ) {
            QUIManager qUIManager = this.v;
            WatchLaterRootModule watchLaterRootModule = new WatchLaterRootModule();
            Context context = inflater.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            qUIManager.init((QUIModule) watchLaterRootModule, context, true);
            View viewRootView = this.v.rootView();
            this.w = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRootView, R.id.oys);
            DuxVacantView duxVacantViewWV = WV(false);
            DuxVacantView duxVacantViewWV2 = WV(true);
            DmtStatusView dmtStatusView = this.w;
            if (dmtStatusView != null) {
                DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
                builderCreateDefaultBuilder.useDefaultLoadingView();
                builderCreateDefaultBuilder.setEmptyView(duxVacantViewWV2);
                builderCreateDefaultBuilder.LJFF(duxVacantViewWV);
                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            }
            return viewRootView;
        }
        if (WatchLaterPageOptExperiment.LIZIZ) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12ca, viewGroup, false);
        }
        return super.onCreateView(inflater, viewGroup, bundle);
    }
}
