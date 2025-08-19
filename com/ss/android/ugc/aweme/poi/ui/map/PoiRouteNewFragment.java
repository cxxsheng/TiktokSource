package com.ss.android.ugc.aweme.poi.ui.map;

import X.AnonymousClass1610;
import X.C0XUD;
import X.C160F;
import X.C160J;
import X.C1907110zcQ;
import X.C207483160w;
import X.C453810Hk8;
import X.InterfaceC453820Hk9;
import android.content.Context;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedane.aweme.map.api.data.RoutePlan;
import com.bytedane.aweme.map.api.service.IMapStrategy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.metrics.StayTimeEvent;
import com.ss.android.ugc.aweme.poi.adapter.viewholder.PoiMapNearbyRecommendViewHolder;
import com.ss.android.ugc.aweme.poi.viewmodel.PoiMapParams;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* loaded from: classes38.dex */
public final class PoiRouteNewFragment extends AmeBaseFragment {
    public C160F d;
    public boolean f;
    public boolean g;
    public int h;
    public C1907110zcQ j;
    public Map<Integer, View> c = new LinkedHashMap();
    public long e = -1;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/poi/ui/map/PoiRouteNewFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PoiRouteNewFragment";
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
    }

    public PoiRouteNewFragment() {
        RoutePlan routePlan = RoutePlan.RouteWalk;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        int i;
        super.onResume();
        if (getUserVisibleHint() && this.e == -1) {
            this.e = System.currentTimeMillis();
        }
        SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
        if (companion.isLocationEnabled()) {
            i = 1;
        } else {
            i = -1;
        }
        int i2 = this.h;
        if (i2 != 0 && i2 != i) {
            if (companion.isLocationEnabled()) {
                C160J.LIZIZ(this.d);
            } else {
                C160F c160f = this.d;
                if (c160f != null) {
                    c160f.d = null;
                    MutableLiveData<Boolean> mutableLiveData = c160f.n;
                    if (mutableLiveData != null) {
                        mutableLiveData.setValue(Boolean.FALSE);
                    }
                }
                uV(false);
            }
        }
        this.h = i;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        PoiMapLayoutOptimize poiMapLayoutOptimize = (PoiMapLayoutOptimize) _$_findCachedViewById(R.id.t91);
        IMapStrategy iMapStrategy = poiMapLayoutOptimize.a;
        if (iMapStrategy != null) {
            iMapStrategy.onDestroy();
        }
        C453810Hk8 c453810Hk8 = C453810Hk8.a;
        C207483160w listener = poiMapLayoutOptimize.w;
        Intrinsics.checkNotNullParameter(listener, "listener");
        CopyOnWriteArraySet<InterfaceC453820Hk9> copyOnWriteArraySet = C453810Hk8.d;
        copyOnWriteArraySet.remove(listener);
        if (copyOnWriteArraySet.isEmpty() && C453810Hk8.c.get()) {
            try {
                SensorManager sensorManager = C453810Hk8.e;
                if (sensorManager != null) {
                    sensorManager.unregisterListener(c453810Hk8, C453810Hk8.f);
                }
                C453810Hk8.e = null;
                C453810Hk8.f = null;
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ui.map.h.sen10", "unr1syslis", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            C453810Hk8.c.set(false);
        }
        AnonymousClass1610 anonymousClass1610 = ((PoiMapNewBottomLayout) _$_findCachedViewById(R.id.t6p)).f;
        if (anonymousClass1610 != null) {
            Iterator it = ((ArrayList) anonymousClass1610.C).iterator();
            while (it.hasNext()) {
                RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) it.next();
                if (viewHolder instanceof PoiMapNearbyRecommendViewHolder) {
                    PoiMapNearbyRecommendViewHolder poiMapNearbyRecommendViewHolder = (PoiMapNearbyRecommendViewHolder) viewHolder;
                    poiMapNearbyRecommendViewHolder.getClass();
                    ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
                    Cube.LJIIL(poiMapNearbyRecommendViewHolder.d);
                }
            }
            ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet2 = Cube.LIZ;
            Cube.LJIIJ(anonymousClass1610.D);
            ((ArrayList) anonymousClass1610.C).clear();
        }
        C1907110zcQ c1907110zcQ = this.j;
        if (c1907110zcQ != null) {
            c1907110zcQ.LIZ.setCallback(c1907110zcQ.LJFF);
        }
        super.onDestroyView();
        ((LinkedHashMap) this.c).clear();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        String enterFrom;
        String enterFrom2;
        String enterFrom3;
        String poiId;
        PoiMapParams poiMapParams;
        PoiMapParams poiMapParams2;
        PoiMapParams poiMapParams3;
        PoiMapParams poiMapParams4;
        PoiMapParams poiMapParams5;
        super.onPause();
        if (getUserVisibleHint() && this.e != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.e;
            if (jCurrentTimeMillis > 0) {
                C160F c160f = this.d;
                String aid = null;
                if (c160f != null && (poiMapParams5 = c160f.c) != null) {
                    enterFrom = poiMapParams5.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                if (!TextUtils.isEmpty(enterFrom)) {
                    Context context = getContext();
                    C160F c160f2 = this.d;
                    if (c160f2 != null && (poiMapParams4 = c160f2.c) != null) {
                        enterFrom2 = poiMapParams4.getEnterFrom();
                    } else {
                        enterFrom2 = null;
                    }
                    MobClickHelper.onEvent(context, "stay_time", enterFrom2, jCurrentTimeMillis, 0L);
                    StayTimeEvent stayTimeEvent = new StayTimeEvent();
                    stayTimeEvent.LJJJJZ = String.valueOf(jCurrentTimeMillis);
                    C160F c160f3 = this.d;
                    if (c160f3 != null && (poiMapParams3 = c160f3.c) != null) {
                        enterFrom3 = poiMapParams3.getEnterFrom();
                    } else {
                        enterFrom3 = null;
                    }
                    stayTimeEvent.LIZJ = enterFrom3;
                    C160F c160f4 = this.d;
                    if (c160f4 != null && (poiMapParams2 = c160f4.c) != null) {
                        poiId = poiMapParams2.getPoiId();
                    } else {
                        poiId = null;
                    }
                    stayTimeEvent.LJ.LIZ = poiId;
                    stayTimeEvent.LJJJJZI = "map";
                    C160F c160f5 = this.d;
                    if (c160f5 != null && (poiMapParams = c160f5.c) != null) {
                        aid = poiMapParams.getAid();
                    }
                    stayTimeEvent.LJJIIJZLJL = aid;
                    stayTimeEvent.post();
                }
            }
            this.e = -1L;
        }
    }

    public final void uV(boolean z) {
        C160F c160f;
        MutableLiveData<Boolean> mutableLiveData;
        this.g = z;
        if (z && this.f && (c160f = this.d) != null && (mutableLiveData = c160f.s) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x01a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0133  */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r18, android.os.Bundle r19) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 679
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.ui.map.PoiRouteNewFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        double dDoubleValue;
        PoiMapParams poiMapParams;
        String poiLongitude;
        Double doubleOrNull;
        PoiMapParams poiMapParams2;
        String poiLatitude;
        Double doubleOrNull2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d28f8, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        C160F c160f = (C160F) C0XUD.LIZ(getContext(), C160F.class);
        this.d = c160f;
        double dDoubleValue2 = 0.0d;
        if (c160f != null && (poiMapParams2 = c160f.c) != null && (poiLatitude = poiMapParams2.getPoiLatitude()) != null && (doubleOrNull2 = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(poiLatitude)) != null) {
            dDoubleValue = doubleOrNull2.doubleValue();
        } else {
            dDoubleValue = 0.0d;
        }
        C160F c160f2 = this.d;
        if (c160f2 != null && (poiMapParams = c160f2.c) != null && (poiLongitude = poiMapParams.getPoiLongitude()) != null && (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(poiLongitude)) != null) {
            dDoubleValue2 = doubleOrNull.doubleValue();
        }
        C160F c160f3 = this.d;
        if (c160f3 != null) {
            c160f3.l = C160J.LIZ(dDoubleValue, dDoubleValue2, c160f3.d);
        }
        if (SimpleLocationHelper.Companion.isLocationEnabled()) {
            C160J.LIZIZ(this.d);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        uV(true);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
