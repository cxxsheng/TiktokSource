package com.bytedance.android.window.shop.home.presenter;

import X.C0NY8;
import X.C0NZ9;
import X.C0NZL;
import X.C0NZS;
import X.C0NZT;
import X.C0NZU;
import X.C337620D5h;
import X.C610860Nqr;
import X.C619770OCm;
import Y.AConsumerS101S0100000_14;
import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.view.MotionEvent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.window.shop.home.ECWindowDialogFragment;
import com.bytedance.android.window.shop.home.presenter.ECWindowFloatLayerPresenter;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS29S0200100_14;
import kotlin.jvm.internal.ALambdaS2S4500000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECWindowFloatLayerPresenter extends AbsECWindowPresenter implements ByteXGenericLifecycleObserver {
    public boolean h;
    public C0NZT i;
    public C0NZS j;
    public final AObjectS152S0100000_14 k = new AObjectS152S0100000_14(this, 299);
    public final C0NZU l = new IECJsEventSubscriber() { // from class: X.0NZU
        @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
        public void onReceiveJsEvent(JSONObject params) {
            Intrinsics.checkNotNullParameter(params, "params");
            C0NY6 c0ny6 = (C0NY6) GsonProtectorUtils.fromJson(new Gson(), params.optString("module"), C0NY6.class);
            Intrinsics.checkNotNull(c0ny6);
            C0NY8 c0ny8LIZ = C0NY7.LIZ(c0ny6);
            ECWindowFloatLayerPresenter eCWindowFloatLayerPresenter = this.LIZ;
            eCWindowFloatLayerPresenter.k0(c0ny8LIZ, eCWindowFloatLayerPresenter.a0().cl1());
        }
    };

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            unregisterJsv();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            registerJsb();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void registerJsb() {
        ECLiveHybridUtil.registerJsEventSubscriber("ecom.store.create_float_lynx_container", this.l);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void unregisterJsv() {
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.store.create_float_lynx_container", this.l);
    }

    public final void o0() {
        a0().D.LIZLLL(this.k);
        a0().D.LIZIZ(d0(), this.k, false);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        a0().f7345m.LIZJ(d0());
        a0().e.removeObservers(d0());
        d0().getLifecycle().removeObserver(this);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        a0().e.observe(d0(), new AObjectS152S0100000_14(this, 328), true);
        if (a0().i.isCroppedStyle()) {
            a0().e.observe(d0(), new AObjectS152S0100000_14(this, 330));
        }
        d0().getLifecycle().addObserver(this);
    }

    /* JADX WARN: Type inference failed for: r13v3, types: [X.0NZ9, X.0NZT] */
    public final void k0(final C0NY8 c0ny8, Map<String, ? extends Object> map) {
        C0NZL c0nzl;
        C0NZL c0nzl2;
        boolean z;
        String str;
        String strLIZLLL;
        Integer numLIZJ;
        Integer numLIZJ2;
        Object next;
        Object next2;
        List<C0NZL> listLJ = c0ny8.LJ();
        String strLIZLLL2 = null;
        if (listLJ != null) {
            Iterator<T> it = listLJ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    Integer numLIZ = ((C0NZL) next2).LIZ();
                    if (numLIZ != null && numLIZ.intValue() == 0) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            c0nzl = (C0NZL) next2;
        } else {
            c0nzl = null;
        }
        List<C0NZL> listLJ2 = c0ny8.LJ();
        if (listLJ2 != null) {
            Iterator<T> it2 = listLJ2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    Integer numLIZ2 = ((C0NZL) next).LIZ();
                    if (numLIZ2 != null && numLIZ2.intValue() == 1) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c0nzl2 = (C0NZL) next;
        } else {
            c0nzl2 = null;
        }
        if (c0nzl == null && c0nzl2 == null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            final Context context = getQContext().context();
            final ECWindowDialogFragment eCWindowDialogFragmentX = X();
            final JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(c0ny8.LIZIZ());
            final String strLIZLLL3 = c0ny8.LIZLLL();
            ?? r13 = new C0NZ9(context, eCWindowDialogFragmentX, jSONObjectOrNull, strLIZLLL3) { // from class: X.0NZT
                @Override // X.C0NZ9, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                @Override // X.C0NZF
                public final void LIZ(JSONObject params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    this.i.a0().c.setValue(Boolean.TRUE);
                    C0NZB.LIZ(c0ny8.LIZLLL());
                }

                @Override // X.C0NZF
                public final void LIZIZ(JSONObject params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    this.i.a0().c.setValue(Boolean.TRUE);
                    C0NZB.LIZ(c0ny8.LIZLLL());
                }

                @Override // X.C0NZ9, android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hom.pre.ECWindowFloatLayerPresenter$createDefaultFloatLayout$1", "com_bytedance_android_window_shop_home_presenter_ECWindowFloatLayerPresenter$createDefaultFloatLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            };
            this.i = r13;
            o0();
            r13.LIZJ(c0ny8.LIZJ(), MapsKt__MapsKt.mapOf(TuplesKt.to("metaInfo", map), TuplesKt.to("data", c0ny8.LIZIZ()), TuplesKt.to("name", c0ny8.LIZLLL()), TuplesKt.to("component", C337620D5h.LJIJ(c0ny8))), new ALambdaS29S0200100_14(this, c0ny8, jCurrentTimeMillis, 2));
            return;
        }
        String str2 = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        if (c0nzl != null && (numLIZJ2 = c0nzl.LIZJ()) != null && numLIZJ2.intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = "all";
        } else {
            str = str2;
        }
        if (c0nzl2 != null && (numLIZJ = c0nzl2.LIZJ()) != null && numLIZJ.intValue() == 0) {
            str2 = "all";
        }
        if (c0nzl != null) {
            strLIZLLL2 = c0nzl.LIZLLL();
        }
        String str3 = "shop";
        if (strLIZLLL2 == null) {
            strLIZLLL2 = "shop";
        }
        if (c0nzl2 != null && (strLIZLLL = c0nzl2.LIZLLL()) != null) {
            str3 = strLIZLLL;
        }
        String strLIZLLL4 = c0ny8.LIZLLL();
        String currentSecUserId = ECUserService.INSTANCE.getCurrentSecUserId();
        Intrinsics.checkNotNull(str);
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(C610860Nqr.LIZIZ(strLIZLLL4, currentSecUserId, str)).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS2S4500000_14(this, (ECWindowFloatLayerPresenter) strLIZLLL2, str3, (String) c0nzl, c0nzl2, (C0NZL) c0ny8, (C0NY8) str, (String) map, (Map<String, ? extends Object>) str2, (String) 0), 88));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, a0());
    }

    public final Map m0(int i, String str, List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C619770OCm c619770OCm = (C619770OCm) obj;
            if (Intrinsics.areEqual(c619770OCm.LIZLLL, str) && c619770OCm.LJ == i) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            linkedHashMap.put(((C619770OCm) next).LIZLLL, next);
        }
        return linkedHashMap;
    }

    public final void n0(C619770OCm c619770OCm, String str, String str2, int i, String str3) {
        if (c619770OCm != null) {
            c619770OCm.LJI++;
            SchedulerUtilKt.io2main(C610860Nqr.LIZJ(c619770OCm)).subscribe();
        } else {
            SchedulerUtilKt.io2main(C610860Nqr.LIZ(new C619770OCm(i, str, ECUserService.INSTANCE.getCurrentSecUserId(), 0L, str2, str3, 1))).subscribe();
        }
    }
}
