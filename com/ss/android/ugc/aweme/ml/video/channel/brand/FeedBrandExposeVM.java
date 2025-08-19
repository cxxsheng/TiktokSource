package com.ss.android.ugc.aweme.ml.video.channel.brand;

import X.AbstractC21647719h2;
import X.AbstractC2266481Dgh;
import X.C0M1D;
import X.C1080250e6m;
import X.C1878720ysd;
import X.C1BN0;
import X.C2266451Dge;
import X.C2266461Dgf;
import X.C2266471Dgg;
import X.C501340Jeb;
import X.C565630M0g;
import X.C788130Up6;
import X.InterfaceC1234520i7b;
import X.InterfaceC2209471BSs;
import Y.AObjectS183S0100000_48;
import Y.AObserverS274S0100000_48;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.ml.video.brand.JXBrandExposeService;
import com.ss.android.ugc.aweme.ml.video.channel.brand.FeedBrandExposeVM;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* loaded from: classes44.dex */
public final class FeedBrandExposeVM extends AbstractC2266481Dgh implements LifecycleEventObserver {
    public static final /* synthetic */ int q = 0;
    public boolean f;
    public String g;
    public boolean j;
    public final C501340Jeb a = new C501340Jeb(CoroutineExceptionHandler.Key);
    public final Map<String, Boolean> b = new LinkedHashMap();
    public final Map<String, C1878720ysd> c = new LinkedHashMap();
    public final Map<String, Long> d = new LinkedHashMap();
    public boolean e = true;
    public int h = -1;
    public int i = -1;
    public final C2266461Dgf k = new InterfaceC2209471BSs() { // from class: X.1Dgf
        public final void LIZ(String str, String str2, boolean z, boolean z2) {
            boolean zBooleanValue;
            FeedBrandExposeVM feedBrandExposeVM = this.a;
            if (!feedBrandExposeVM.e) {
                return;
            }
            boolean zAreEqual = Intrinsics.areEqual(str, feedBrandExposeVM.g);
            Boolean bool = (Boolean) ((LinkedHashMap) this.a.b).get("STATE_BOTTOM_TAB_CHANGE");
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = true;
            }
            if (zBooleanValue == zAreEqual) {
                return;
            }
            this.a.b.put("STATE_BOTTOM_TAB_CHANGE", Boolean.valueOf(zAreEqual));
            this.a.al1();
        }

        @Override // X.InterfaceC2209471BSs
        public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
            LIZ(str, str2, z, z2);
        }
    };
    public final C2266451Dge l = new InterfaceC1234520i7b() { // from class: X.1Dge
        @Override // X.InterfaceC1234520i7b
        public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
            boolean zBooleanValue;
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
            if (!this.a.e) {
                return;
            }
            boolean zAreEqual = Intrinsics.areEqual("homepage_hot", tabId);
            Boolean bool = (Boolean) ((LinkedHashMap) this.a.b).get("STATE_DUAL_FEED_CHANGE");
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = true;
            }
            if (zBooleanValue == zAreEqual) {
                return;
            }
            this.a.b.put("STATE_DUAL_FEED_CHANGE", Boolean.valueOf(zAreEqual));
            this.a.al1();
        }
    };

    /* renamed from: m, reason: collision with root package name */
    public final AObserverS274S0100000_48 f11327m = new AObserverS274S0100000_48(this, 24);
    public final AObserverS274S0100000_48 n = new AObserverS274S0100000_48(this, 23);
    public final AObjectS183S0100000_48 o = new AObjectS183S0100000_48(this, 55);
    public final AObjectS183S0100000_48 p = new AObjectS183S0100000_48(this, 56);

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.a, null, new FeedBrandExposeVM$clearAllHolder$1(this, null), 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void al1() {
        boolean z;
        long jLongValue;
        C2266471Dgg c2266471Dgg;
        Collection collectionValues = ((LinkedHashMap) this.b).values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            z = true;
        } else {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                if (!((Boolean) it.next()).booleanValue()) {
                    z = false;
                    break;
                }
            }
            z = true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (z != this.f) {
            if (z) {
                for (Object obj : ((LinkedHashMap) this.c).keySet()) {
                    Long l = (Long) ((LinkedHashMap) this.d).get(obj);
                    if (l == null || l.longValue() <= 0) {
                        this.d.put(obj, Long.valueOf(jElapsedRealtime));
                    }
                }
            } else {
                for (Object obj2 : ((LinkedHashMap) this.c).keySet()) {
                    Long l2 = (Long) ((LinkedHashMap) this.d).get(obj2);
                    if (l2 != null) {
                        jLongValue = l2.longValue();
                    } else {
                        jLongValue = -1;
                    }
                    C1878720ysd c1878720ysd = (C1878720ysd) ((LinkedHashMap) this.c).get(obj2);
                    if (c1878720ysd != null) {
                        c2266471Dgg = c1878720ysd.LIZIZ;
                    } else {
                        c2266471Dgg = null;
                    }
                    this.d.remove(obj2);
                    if (jLongValue > 0 && c2266471Dgg != null) {
                        Yk1(jElapsedRealtime - jLongValue, c2266471Dgg);
                    }
                }
            }
        }
        this.f = z;
    }

    public final void bl1(C2266471Dgg exposeParam) {
        Intrinsics.checkNotNullParameter(exposeParam, "exposeParam");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.a, null, new FeedBrandExposeVM$onViewHide$1(exposeParam, this, null), 2, null);
    }

    public static void Zk1(C2266471Dgg c2266471Dgg) {
        String aid;
        JXBrandExposeService jXBrandExposeServiceLJ = JXBrandExposeServiceImpl.LJ();
        if (jXBrandExposeServiceLJ != null) {
            String str = c2266471Dgg.LIZIZ;
            String str2 = c2266471Dgg.LIZJ;
            String str3 = c2266471Dgg.LIZLLL;
            String str4 = c2266471Dgg.LIZ;
            Aweme aweme = c2266471Dgg.LJ;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            jXBrandExposeServiceLJ.LIZLLL(str, str2, str3, str4, aid, C1080250e6m.LIZIZ(c2266471Dgg.LJ, c2266471Dgg.LIZ));
        }
    }

    public final void cl1(View view, C2266471Dgg exposeParam) {
        Intrinsics.checkNotNullParameter(exposeParam, "exposeParam");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.a, null, new FeedBrandExposeVM$onViewShowing$1(exposeParam, this, view, null), 2, null);
    }

    public static void Yk1(long j, C2266471Dgg c2266471Dgg) {
        String aid;
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("brand_type", c2266471Dgg.LIZIZ);
        pairArr[1] = TuplesKt.to("show_type", c2266471Dgg.LIZJ);
        pairArr[2] = TuplesKt.to("scene_type", c2266471Dgg.LIZLLL);
        pairArr[3] = TuplesKt.to("enter_from", c2266471Dgg.LIZ);
        pairArr[4] = TuplesKt.to("duration", String.valueOf(j));
        Aweme aweme = c2266471Dgg.LJ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        pairArr[5] = TuplesKt.to("item_id", aid);
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        mapHashMapOf.putAll(C1080250e6m.LIZIZ(c2266471Dgg.LJ, c2266471Dgg.LIZ).LIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("douyin_select_brand_show_time", mapHashMapOf, "com.ss.android.ugc.aweme.ml.video.channel.brand.FeedBrandExposeVM", "com.ss.android.ugc.aweme.ml.video.channel.brand.FeedBrandExposeVM", "mobExpose", "(JLcom/ss/android/ugc/aweme/ml/video/brand/JxFeedExposeParam;)V", "0");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zIsAtLeast = event.getTargetState().isAtLeast(Lifecycle.State.RESUMED);
        if (Intrinsics.areEqual(((LinkedHashMap) this.b).get("STATE_LIFECYCLE"), Boolean.valueOf(zIsAtLeast))) {
            return;
        }
        this.b.put("STATE_LIFECYCLE", Boolean.valueOf(zIsAtLeast));
        al1();
        if (event != Lifecycle.Event.ON_DESTROY) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.a, null, new FeedBrandExposeVM$clearAllHolder$1(this, null), 2, null);
    }

    public final void dl1(String str, Fragment fragment, Fragment fragment2) {
        if (!this.j) {
            return;
        }
        this.j = false;
        fragment.getLifecycle().removeObserver(this);
        FragmentActivity activity = fragment2.getActivity();
        if (activity == null) {
            return;
        }
        C0M1D.LIZ(activity).Wh(this.k);
        AbstractC21647719h2.w.getClass();
        AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
        if (activity instanceof IMainActivity) {
            C788130Up6.LIZ.getClass();
            C1BN0 c1bn0 = (C1BN0) C788130Up6.LJFF(C1BN0.class, activity);
            if (c1bn0 != null) {
                c1bn0.zM0(this.l, "homepage_hot_container");
            }
            abstractC21647719h2LIZ.Fl1(this.f11327m);
        }
        DialogShowingManager.Companion.getInstance(activity).removeObserver("any_panel", this.p);
        ICleanModeExecutor iCleanModeExecutorLJJIIJ = CleanModeServiceImpl.LJJIIJ();
        if (iCleanModeExecutorLJJIIJ != null) {
            iCleanModeExecutorLJJIIJ.removeHolderCleanObserver(fragment2, str, this.o);
        }
    }
}
