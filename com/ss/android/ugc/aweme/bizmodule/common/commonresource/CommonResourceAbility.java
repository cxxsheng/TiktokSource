package com.ss.android.ugc.aweme.bizmodule.common.commonresource;

import X.C08DC;
import X.C0US8;
import X.C781310Ue6;
import X.C787900Uoj;
import X.C960380azR;
import X.C972830bJW;
import X.C973600bKl;
import X.C979490bUG;
import X.C980000bV5;
import X.C980010bV6;
import X.C980040bV9;
import X.C982370bYu;
import X.C994690bsm;
import X.C994830bt0;
import X.InterfaceC980020bV7;
import X.InterfaceC980030bV8;
import X.InterfaceC981070bWo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfDialogManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.experiment.setting.NearbyDialogColdLaunchFrequency;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.GrouponAtomicTaskDialogExperiment;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.CommonResourceAbility;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes17.dex */
public final class CommonResourceAbility implements InterfaceC980030bV8 {
    public static final C972830bJW<CommonResourceAbility> LJIILL;
    public final NearbyPageType LIZ;
    public NearbyHalfDialogManager LIZIZ;
    public volatile boolean LIZJ;
    public volatile boolean LIZLLL;
    public volatile boolean LJ;
    public volatile String LJFF;
    public volatile C781310Ue6 LJI;
    public volatile boolean LJII;
    public final AtomicInteger LJIIIIZZ;
    public final int LJIIIZ;
    public volatile List<Integer> LJIIJ;
    public final CopyOnWriteArrayList<InterfaceC980020bV7> LJIIJJI;
    public final C980040bV9 LJIIL;
    public final C982370bYu LJIILIIL;
    public InterfaceC981070bWo LJIILJJIL;

    public /* synthetic */ CommonResourceAbility(NearbyPageType nearbyPageType, int i) {
        this(nearbyPageType);
    }

    static {
        new C980010bV6();
        LJIILL = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(138));
    }

    public final void LJFF() {
        Iterator<InterfaceC980020bV7> it = this.LJIIJJI.iterator();
        while (it.hasNext()) {
            it.next().onDialogShow();
        }
    }

    public final void LJI() {
        if (((Boolean) GrouponAtomicTaskDialogExperiment.LIZIZ.getValue()).booleanValue()) {
            C979490bUG.LIZ(new C973600bKl(RefreshScene.NOW, RefreshType.TRIGGER_RESOURCE, null, null, null, null, false, null, 0, 508), this.LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility
    public final void LIZLLL(C994690bsm c994690bsm) {
        this.LJIILJJIL = c994690bsm;
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility
    public final void LJ(List<Integer> list) {
        this.LJIIJ = list;
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility
    public final void LIZ(C994830bt0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIIJJI.remove(listener);
    }

    @Subscribe
    public final void handleLocationShowStatus(C0US8 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LJII = event.LIZ;
    }

    @Subscribe
    public final void switchCityDialogDismiss(C787900Uoj event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZJ = false;
    }

    @Subscribe
    public final void switchCityDialogShow(C08DC event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZJ = true;
        LJFF();
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility
    public final void LIZJ(C994830bt0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.LJIIJJI.contains(listener)) {
            this.LJIIJJI.add(listener);
        }
    }

    @Subscribe
    public final void c2Gesture(C960380azR even) {
        Intrinsics.checkNotNullParameter(even, "even");
        this.LJ = even.LIZ;
        if (this.LJ) {
            LJFF();
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0bV9] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0bYu] */
    public CommonResourceAbility(NearbyPageType nearbyPageType) {
        this.LIZ = nearbyPageType;
        this.LJIIIIZZ = new AtomicInteger(0);
        this.LJIIIZ = ((Number) NearbyDialogColdLaunchFrequency.LIZ.getValue()).intValue();
        this.LJIIJJI = new CopyOnWriteArrayList<>();
        this.LJIIL = new JsEventSubscriber() { // from class: X.0bV9
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    CommonResourceAbility commonResourceAbility = this.a;
                    try {
                        boolean z = true;
                        if (params.getInt("expose") != 1) {
                            z = false;
                        }
                        commonResourceAbility.LIZLLL = z;
                        if (commonResourceAbility.LIZLLL) {
                            commonResourceAbility.LJIIIIZZ.incrementAndGet();
                            commonResourceAbility.LJFF();
                        }
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.com.com16.CommonResourceAbility$exposureCardSubscriber$1", "orec1jse", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Result.m1865boximpl(objCreateFailure);
                }
            }
        };
        this.LJIILIIL = new JsEventSubscriber() { // from class: X.0bYu
            public boolean a;

            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    CommonResourceAbility commonResourceAbility = this.b;
                    try {
                        boolean zOptBoolean = XCollectionsKt.optBoolean(params, "show", false);
                        int iOptInt = XCollectionsKt.optInt(params, "popup_type", ICommonResourceAbility.DialogVoidType.COLD_START.getCode());
                        String strOptString = XCollectionsKt.optString(params, "inner_id_str", "");
                        String strOptString2 = XCollectionsKt.optString(params, "inner_resource_task_name", "");
                        if (this.a != zOptBoolean) {
                            ICommonResourceAbility.DialogVoidType.Companion.getClass();
                            C979490bUG.LIZ(new C980000bV5(zOptBoolean, C982360bYt.LIZ(iOptInt), new C781310Ue6(strOptString, strOptString2), 12), commonResourceAbility.LIZ);
                        }
                        this.a = zOptBoolean;
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.com.com16.CommonResourceAbility$lifeMallPopupShowSubscriber$1", "orec1jse", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Result.m1865boximpl(objCreateFailure);
                }
            }
        };
    }

    @Subscribe
    public final void onPopupEvent(C980000bV5 event) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        C781310Ue6 c781310Ue6 = null;
        if (Intrinsics.areEqual(event.LIZJ, "banner")) {
            if (event.LIZ) {
                this.LJIIJ = event.LIZLLL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPopupEvent: curShowBannerExclusiveCards 赋值 ");
                sb.append(event.LIZLLL);
                StringBuilderCache.release(sb);
            } else {
                this.LJIIJ = null;
            }
        }
        ICommonResourceAbility.DialogVoidType dialogVoidType = event.LIZIZ;
        if (dialogVoidType == ICommonResourceAbility.DialogVoidType.NONE) {
            return;
        }
        if (event.LIZ && dialogVoidType == ICommonResourceAbility.DialogVoidType.COLD_START) {
            this.LJIIIIZZ.incrementAndGet();
        }
        if (event.LIZ) {
            str = event.LIZJ;
        } else {
            str = null;
        }
        this.LJFF = str;
        if (event.LIZ) {
            c781310Ue6 = event.LJ;
        }
        this.LJI = c781310Ue6;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007e  */
    @Override // com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C781300Ue5 LIZIZ(com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility.DialogVoidType r15, java.lang.String r16, java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.common.commonresource.CommonResourceAbility.LIZIZ(com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility$DialogVoidType, java.lang.String, java.lang.String):X.0Ue5");
    }
}
