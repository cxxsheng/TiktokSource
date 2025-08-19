package com.ss.android.ugc.aweme.bizmodule.common.pendant;

import X.AbstractC1128580fMj;
import X.C1002040c4d;
import X.C1127740fLN;
import X.C1128120fLz;
import X.C1129130fNc;
import X.C1677560teB;
import X.C2002107m4;
import X.C3138013l;
import X.C507690Joq;
import X.C982170bYa;
import X.InterfaceC1128610fMm;
import Y.AObjectS161S0100000_23;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import bytekn.foundation.concurrent.CurrentThreadKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyPendantStruct;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyPendantFloatLayer extends AbstractC1128580fMj {
    public LifecycleOwner d;
    public final NearbyFeedStyle e;
    public final String f;
    public final NearbyPageType g;
    public C1002040c4d h;
    public NearbyPendantStruct i;
    public C1128120fLz j;
    public final Lazy k;
    public final MutableLiveData<Pair<Float, Float>> l;

    /* renamed from: m, reason: collision with root package name */
    public AnimatorSet f8730m;
    public AnimatorSet n;

    public final void LLZZLLIL() {
        MutableLiveData<NearbyPendantAction> pendantAction;
        C1002040c4d c1002040c4d = this.h;
        if (c1002040c4d != null && (pendantAction = c1002040c4d.getPendantAction()) != null) {
            pendantAction.postValue(NearbyPendantAction.HIDE);
        }
    }

    public final void LLZZZIL() {
        MutableLiveData<NearbyPendantAction> pendantAction;
        C1002040c4d c1002040c4d = this.h;
        if (c1002040c4d != null && (pendantAction = c1002040c4d.getPendantAction()) != null) {
            pendantAction.postValue(NearbyPendantAction.SHOW);
        }
    }

    @Override // X.AbstractC1128570fMi, X.InterfaceC1129150fNe
    public final void onDestroy() {
        super.onDestroy();
        if (C982170bYa.LIZ()) {
            this.d = null;
        }
    }

    public final void LLZZ() {
        MutableLiveData<NearbyPendantAction> pendantAction;
        MutableLiveData<NearbyPendantAction> pendantAction2;
        if (CurrentThreadKt.LIZ()) {
            C1002040c4d c1002040c4d = this.h;
            if (c1002040c4d != null && (pendantAction2 = c1002040c4d.getPendantAction()) != null) {
                pendantAction2.setValue(NearbyPendantAction.EXPAND);
                return;
            }
            return;
        }
        C1002040c4d c1002040c4d2 = this.h;
        if (c1002040c4d2 == null || (pendantAction = c1002040c4d2.getPendantAction()) == null) {
            return;
        }
        pendantAction.postValue(NearbyPendantAction.EXPAND);
    }

    public final void LLZZJLIL() {
        MutableLiveData<NearbyPendantAction> pendantAction;
        MutableLiveData<NearbyPendantAction> pendantAction2;
        if (CurrentThreadKt.LIZ()) {
            C1002040c4d c1002040c4d = this.h;
            if (c1002040c4d != null && (pendantAction2 = c1002040c4d.getPendantAction()) != null) {
                pendantAction2.setValue(NearbyPendantAction.FOLD);
                return;
            }
            return;
        }
        C1002040c4d c1002040c4d2 = this.h;
        if (c1002040c4d2 == null || (pendantAction = c1002040c4d2.getPendantAction()) == null) {
            return;
        }
        pendantAction.postValue(NearbyPendantAction.FOLD);
    }

    @Override // X.InterfaceC1129150fNe
    public final boolean LIZLLL(InterfaceC1128610fMm layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        C1002040c4d c1002040c4d = this.h;
        if (c1002040c4d != null && c1002040c4d.LIZ()) {
            CrashlyticsWrapper.log("pendant is closed. no show");
            return false;
        }
        C1127740fLN c1127740fLNLIZ = layerContext.LIZ();
        if (c1127740fLNLIZ != null && Intrinsics.areEqual(c1127740fLNLIZ.LIZ("PinchMode"), Boolean.TRUE)) {
            CrashlyticsWrapper.log("[banned] 当前是清屏模式");
            return false;
        }
        if (TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn()) {
            CrashlyticsWrapper.log("[banned] 当前是未成年人模式");
            return false;
        }
        Activity activity = layerContext.getActivity().get();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        Aweme awemeAl1 = C2002107m4.al1((FragmentActivity) activity);
        if (awemeAl1 != null) {
            if (PadCommonServiceImpl.LIZJ().LIZIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[banned] 当前是横屏模式 ");
                sb.append(awemeAl1.getAwemeType());
                CrashlyticsWrapper.log(StringBuilderCache.release(sb));
                return false;
            }
            if (C1677560teB.LIZ(awemeAl1)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[banned] 当前是防沉迷视频 type ");
                sb2.append(awemeAl1.getAwemeType());
                CrashlyticsWrapper.log(StringBuilderCache.release(sb2));
                return false;
            }
            if (awemeAl1.isAd()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[granted] 当前是广告视频 ");
                sb3.append(awemeAl1.getAwemeType());
                CrashlyticsWrapper.log(StringBuilderCache.release(sb3));
                return true;
            }
            if (((Set) this.k.getValue()).contains(Integer.valueOf(awemeAl1.getAwemeType()))) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[banned] by aweme type list for ");
                sb4.append(awemeAl1.getAwemeType());
                CrashlyticsWrapper.log(StringBuilderCache.release(sb4));
                return false;
            }
        }
        return true;
    }

    @Override // X.AbstractC1128580fMj
    public final View LLZ(Context context, C1129130fNc layerInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layerInfo, "layerInfo");
        CrashlyticsWrapper.log("createViewInner: nearby pendant");
        LifecycleOwner lifecycleOwner = this.d;
        if (lifecycleOwner == null) {
            return new View(context);
        }
        C1002040c4d c1002040c4d = new C1002040c4d(context, this.f, this.g, this.e);
        NearbyPendantStruct nearbyPendantStruct = this.i;
        CrashlyticsWrapper.log("initView: NearbyPendantView");
        c1002040c4d.setContentDescription(c1002040c4d.getResources().getString(R.string.__res_0x7f1161c3));
        c1002040c4d.f2782t = true;
        if (nearbyPendantStruct != null) {
            c1002040c4d.LIZJ(nearbyPendantStruct, true);
        }
        this.i = null;
        c1002040c4d.j.observe(lifecycleOwner, new C507690Joq(new ALambdaS907S0100000_23(c1002040c4d, 263)));
        this.l.observe(lifecycleOwner, new AObjectS161S0100000_23(this, 25));
        this.h = c1002040c4d;
        return c1002040c4d;
    }

    @Override // X.AbstractC1128580fMj, X.AbstractC1128570fMi, X.InterfaceC1129150fNe
    public final void LLLLJ(InterfaceC1128610fMm layerContext, C1128120fLz viewHolder, Function0<Unit> hideCallback) {
        MutableLiveData<NearbyPendantAction> pendantAction;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(hideCallback, "hideCallback");
        super.LLLLJ(layerContext, viewHolder, hideCallback);
        C1002040c4d c1002040c4d = this.h;
        if (c1002040c4d != null && (pendantAction = c1002040c4d.getPendantAction()) != null) {
            pendantAction.postValue(NearbyPendantAction.HIDE);
        }
    }

    @Override // X.AbstractC1128580fMj, X.AbstractC1128570fMi, X.InterfaceC1129150fNe
    public final void LLLLLIL(InterfaceC1128610fMm layerContext, C1128120fLz viewHolder, Function0<Unit> showCallback) {
        MutableLiveData<NearbyPendantAction> pendantAction;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(showCallback, "showCallback");
        super.LLLLLIL(layerContext, viewHolder, showCallback);
        C1002040c4d c1002040c4d = this.h;
        if (c1002040c4d != null && (pendantAction = c1002040c4d.getPendantAction()) != null) {
            pendantAction.postValue(NearbyPendantAction.SHOW);
        }
        this.j = viewHolder;
    }

    public NearbyPendantFloatLayer(LifecycleOwner lifecycleOwner, NearbyFeedStyle feedStyle, String feedMode, NearbyPageType pageType, Pair<Float, Float> initPos) {
        Intrinsics.checkNotNullParameter(feedStyle, "feedStyle");
        Intrinsics.checkNotNullParameter(feedMode, "feedMode");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(initPos, "initPos");
        this.d = lifecycleOwner;
        this.e = feedStyle;
        this.f = feedMode;
        this.g = pageType;
        this.k = LazyKt__LazyJVMKt.lazy((NearbyPendantFloatLayer$denyAwemeType$2) new Function0<Set<? extends Integer>>() { // from class: com.ss.android.ugc.aweme.bizmodule.common.pendant.NearbyPendantFloatLayer$denyAwemeType$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Set<? extends Integer> invoke() {
                Object objCreateFailure;
                ArrayList<Integer> arrayList = C3138013l.LIZ;
                try {
                    SettingsManager settingsManager = SettingsManager.getInstance();
                    ArrayList<Integer> arrayList2 = C3138013l.LIZ;
                    ArrayList arrayList3 = (ArrayList) settingsManager.getValueSafely("nearby_widget_avoid_aweme_type", ArrayList.class, arrayList2);
                    if (arrayList3 != null) {
                        arrayList2 = new ArrayList<>(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(Integer.valueOf(((Number) it.next()).intValue()));
                        }
                    }
                    objCreateFailure = CollectionsKt___CollectionsKt.toSet(arrayList2);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.com.pen1.awe93", "g", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Set set = CollectionsKt___CollectionsKt.toSet(C3138013l.LIZ);
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = set;
                }
                return (Set) objCreateFailure;
            }
        });
        this.l = new MutableLiveData<>(initPos);
    }
}
