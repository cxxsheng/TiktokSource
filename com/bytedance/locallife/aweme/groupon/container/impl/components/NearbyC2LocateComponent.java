package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C0CZG;
import X.C1000400c1z;
import X.C1006130cBE;
import X.C1643406Ov;
import X.C1B2O;
import X.C2015607oF;
import X.C507200Jo3;
import X.C973460bKX;
import X.C973600bKl;
import X.C979490bUG;
import X.C981220bX3;
import X.C981910bYA;
import X.C989920bl5;
import X.C989930bl6;
import X.C990220blZ;
import X.C990230bla;
import X.C990240blb;
import X.C990250blc;
import X.C990270ble;
import X.CountDownTimerC1770906ps;
import X.InterfaceC1643306Ou;
import X.InterfaceC973680bKt;
import X.InterfaceC980940bWb;
import X.InterfaceC990290blg;
import Y.ACallableS410S0100000_23;
import android.content.Context;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2LocateComponent;
import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.NearbyC2HomepageRequestViewModel;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.container.c2.c2_impl.experiment.GrouponLocationOptExperiment;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes17.dex */
public final class NearbyC2LocateComponent extends AbstractC981210bX2 {
    public ViewGroup i;
    public C1643406Ov j;
    public C990270ble k;
    public C990230bla l;

    /* renamed from: m, reason: collision with root package name */
    public String f7947m;
    public C990230bla n;
    public String o;
    public final C990240blb p;

    @Override // X.AbstractC981210bX2
    public final boolean LJIILL() {
        return true;
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onDestroy() {
        if (PoiServiceImpl.LLJJJJLIIL().LJLJLLL().LIZIZ()) {
            EventBusWrapper.unregister(this);
            LJIJ("on_destroy");
        }
    }

    public final void LJIJJLI() {
        Integer numLJ;
        C989920bl5 c989920bl5 = C989930bl6.LIZ;
        if (c989920bl5 != null && (numLJ = c989920bl5.LJ()) != null && numLJ.intValue() == 1) {
            Task.callInBackground(new ACallableS410S0100000_23(this, 1));
        } else {
            SimpleLocationHelper.Companion.getINSTANCE().tryToLocate(C1000400c1z.LIZJ, this.p);
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onCreate() {
        if (this.a.getPageType() == NearbyPageType.TAB_GROUP_BUY) {
            C990220blZ.LIZIZ(this.c);
        }
        if (PoiServiceImpl.LLJJJJLIIL().LJLJLLL().LIZIZ()) {
            EventBusWrapper.register(this);
        }
    }

    @Override // X.AbstractC981210bX2
    public final void LJIILJJIL(C981220bX3 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJIILJJIL(params);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAction(C990250blc event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            LJIJ("other_granted");
        } else {
            if (!event.LIZIZ) {
                return;
            }
            LJIJ("close_bar");
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void LIZJ(C981220bX3 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LIZJ(params);
        NearbyPageLifecycleType nearbyPageLifecycleType = params.LIZ;
        if ((nearbyPageLifecycleType == NearbyPageLifecycleType.TOP_TAB || nearbyPageLifecycleType == NearbyPageLifecycleType.BOTTOM_TAB || nearbyPageLifecycleType == NearbyPageLifecycleType.SIDE_BAR) && ((C2015607oF) GrouponLocationOptExperiment.LIZIZ.getValue()).LIZIZ()) {
            LJIJJLI();
        }
    }

    public final void LJIJ(String str) {
        InterfaceC990290blg interfaceC990290blg;
        CountDownTimerC1770906ps countDownTimerC1770906ps;
        ViewGroup viewGroup = this.i;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            C1643406Ov c1643406Ov = this.j;
            if (c1643406Ov != null && (countDownTimerC1770906ps = c1643406Ov.d) != null) {
                countDownTimerC1770906ps.cancel();
            }
            ViewGroup viewGroup2 = this.i;
            if (viewGroup2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
            }
            ViewGroup viewGroup3 = this.i;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(8);
            }
            C990270ble c990270ble = this.k;
            if (c990270ble != null && (interfaceC990290blg = c990270ble.a) != null) {
                interfaceC990290blg.onClose(str);
            }
            C990270ble c990270ble2 = this.k;
            if (c990270ble2 != null) {
                c990270ble2.a = null;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.06ps, android.os.CountDownTimer, java.lang.Object] */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onInAppPermissionEvent(C0CZG event) {
        InterfaceC990290blg interfaceC990290blg;
        int iDip2Px;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openInAppPermissionBanner event: ");
        sb.append(event);
        CrashlyticsWrapper.log("NearbyC2LocateComponent", StringBuilderCache.release(sb));
        int i = event.LIZIZ;
        if (i == 0) {
            Context contextLJIILIIL = LJIILIIL();
            if (contextLJIILIIL != null) {
                C1643406Ov c1643406Ov = this.j;
                if (c1643406Ov == null) {
                    C1643406Ov c1643406Ov2 = new C1643406Ov(contextLJIILIIL);
                    c1643406Ov2.setActionListener(new InterfaceC1643306Ou() { // from class: X.0bld
                        @Override // X.InterfaceC1643306Ou
                        public final void onClick() {
                            InterfaceC990290blg interfaceC990290blg2;
                            C990270ble c990270ble = this.LIZ.k;
                            if (c990270ble != null && (interfaceC990290blg2 = c990270ble.a) != null) {
                                interfaceC990290blg2.onClick();
                            }
                            this.LIZ.LJIJ("click");
                        }

                        @Override // X.InterfaceC1643306Ou
                        public final void onClose(String str) {
                            this.LIZ.LJIJ(str);
                        }
                    });
                    ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
                    if (this.e == NearbyPageType.TAB_GROUP_BUY) {
                        iDip2Px = 0;
                    } else {
                        iDip2Px = (int) UIUtils.dip2Px(contextLJIILIIL, 16.0f);
                    }
                    marginLayoutParams.bottomMargin = iDip2Px;
                    ViewGroup viewGroup = this.i;
                    if (viewGroup != null) {
                        viewGroup.addView(c1643406Ov2, marginLayoutParams);
                    }
                    this.j = c1643406Ov2;
                } else {
                    ViewGroup viewGroup2 = this.i;
                    if (viewGroup2 != null) {
                        ViewExtensionsKt.LJIIJ(c1643406Ov, viewGroup2);
                    }
                }
            }
            ViewGroup viewGroup3 = this.i;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(0);
            }
            final C1643406Ov c1643406Ov3 = this.j;
            if (c1643406Ov3 != null) {
                int iLIZ = PoiServiceImpl.LLJJJJLIIL().LJLJLLL().LIZ();
                CountDownTimerC1770906ps countDownTimerC1770906ps = c1643406Ov3.d;
                if (countDownTimerC1770906ps != null) {
                    countDownTimerC1770906ps.cancel();
                }
                final long j = iLIZ;
                ?? r2 = new CountDownTimer(j) { // from class: X.06ps
                    public AsyncContext _async_context;

                    @Override // android.os.CountDownTimer
                    public final void onTick(long j2) {
                    }

                    @Override // android.os.CountDownTimer
                    public final void onFinish() {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            InterfaceC1643306Ou interfaceC1643306Ou = c1643406Ov3.c;
                            if (interfaceC1643306Ou != null) {
                                interfaceC1643306Ou.onClose("auto");
                            }
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }
                };
                c1643406Ov3.d = r2;
                CallbackContextCarrier.captureAndSet(r2);
                r2.start();
            }
            C990270ble c990270ble = this.k;
            if (c990270ble != null && (interfaceC990290blg = c990270ble.a) != null) {
                interfaceC990290blg.onShow();
                return;
            }
            return;
        }
        if (i != 1) {
            return;
        }
        LJIJ(event.LIZJ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0blb] */
    public NearbyC2LocateComponent(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        super(nearbyC2Context, pageAbility);
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        this.p = new LocationCallback() { // from class: X.0blb
            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationError(LocationException locationException) {
                LocationCallback.DefaultImpls.onLocationError(this, locationException);
            }

            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationSuccess(LocationResult locationResult) {
                CrashlyticsWrapper.log(4, "NearbyC2LocateComponent", String.valueOf(locationResult));
                if (locationResult != null) {
                    NearbyC2LocateComponent nearbyC2LocateComponent = this.a;
                    nearbyC2LocateComponent.l = new C990230bla(locationResult.getLatitude(), locationResult.getLongitude());
                    nearbyC2LocateComponent.f7947m = locationResult.getCityCode();
                    nearbyC2LocateComponent.LJIIZILJ(nearbyC2LocateComponent.n, nearbyC2LocateComponent.l);
                }
            }
        };
    }

    public final void LJIIZILJ(C990230bla c990230bla, C990230bla c990230bla2) {
        if (!SimpleLocationHelper.Companion.isLocationPermissionsGranted()) {
            CrashlyticsWrapper.log("NearbyC2LocateComponent", " isLocationPermissionsGranted is false");
            return;
        }
        if (!AccountProxyService.userService().isLogin()) {
            CrashlyticsWrapper.log("NearbyC2LocateComponent", " isLogin is false");
            return;
        }
        if (c990230bla != null && c990230bla2 != null) {
            if (!TextUtils.isEmpty(this.f7947m) && !TextUtils.isEmpty(this.o) && !TextUtils.equals(this.f7947m, this.o)) {
                CrashlyticsWrapper.log("NearbyC2LocateComponent", " currentCityCode remoteCityCode is not equal");
                return;
            }
            double dLIZ = c990230bla.LIZ();
            double dLIZIZ = c990230bla.LIZIZ();
            if (!C1006130cBE.LIZLLL(dLIZ, dLIZIZ)) {
                CrashlyticsWrapper.log("NearbyC2LocateComponent", " remoteLocationInfo isValidLatLng false");
                return;
            }
            double dLIZ2 = c990230bla2.LIZ();
            double dLIZIZ2 = c990230bla2.LIZIZ();
            if (!C1006130cBE.LIZLLL(dLIZ2, dLIZIZ2)) {
                CrashlyticsWrapper.log("NearbyC2LocateComponent", " currentLocationInfo isValidLatLng false");
                return;
            }
            if (!this.f) {
                CrashlyticsWrapper.log("NearbyC2LocateComponent", " isPageVisible false");
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("remoteLocationInfo: ");
            sb.append(c990230bla);
            sb.append(" currentLocationInfo: ");
            sb.append(c990230bla2);
            CrashlyticsWrapper.log(4, "NearbyC2LocateComponent", StringBuilderCache.release(sb));
            double dLJLILLLLZI = PoiServiceImpl.LLJJJJLIIL().LJLILLLLZI(dLIZ2, dLIZIZ2, dLIZ, dLIZIZ) * 1000;
            C2015607oF c2015607oF = (C2015607oF) GrouponLocationOptExperiment.LIZIZ.getValue();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("distance: ");
            sb2.append(dLJLILLLLZI);
            sb2.append(" config.locationDistanceThreshold: ");
            sb2.append(c2015607oF.LIZ());
            CrashlyticsWrapper.log(4, "NearbyC2LocateComponent", StringBuilderCache.release(sb2));
            if (c2015607oF.LIZ() > 0.0d && dLJLILLLLZI > c2015607oF.LIZ()) {
                C979490bUG.LIZ(new C973600bKl(RefreshScene.NOW, RefreshType.REFRESH_FULL_AND_DUAL, null, null, null, null, false, null, 0, 508), this.e);
                this.n = null;
                return;
            }
            return;
        }
        CrashlyticsWrapper.log("NearbyC2LocateComponent", " remoteLocationInfo currentLocationInfo is null");
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onViewCreated(View view, Bundle bundle) {
        NearbyContainerViewModel nearbyContainerViewModelLJII;
        MutableLiveData<String> onC2FullPageClick;
        FragmentActivity activity;
        C990270ble c990270ble;
        MutableLiveData<C0CZG> mutableLiveData;
        MutableLiveData<C973460bKX> mutableLiveData2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        NearbyC2HomepageRequestViewModel nearbyC2HomepageRequestViewModelLIZ = C981910bYA.LIZ(this.c, this.e);
        if (nearbyC2HomepageRequestViewModelLIZ != null && (mutableLiveData2 = nearbyC2HomepageRequestViewModelLIZ.i) != null) {
            mutableLiveData2.observe(this.c, new C507200Jo3(new ALambdaS907S0100000_23(this, 130)));
        }
        LJIJJLI();
        this.i = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s_w_res_0x7f0a7ea7);
        C1B2O c1b2o = this.c;
        if (c1b2o != null && (activity = c1b2o.getActivity()) != null) {
            ViewModelProvider viewModelProviderOf = ViewModelProviders.of(activity);
            if (viewModelProviderOf != null) {
                c990270ble = (C990270ble) viewModelProviderOf.get("nearby_c2_location", C990270ble.class);
            } else {
                c990270ble = null;
            }
            this.k = c990270ble;
            if (c990270ble != null && (mutableLiveData = c990270ble.b) != null) {
                mutableLiveData.observe(this.c, new C507200Jo3(new ALambdaS907S0100000_23(this, 131)));
            }
        }
        InterfaceC973680bKt interfaceC973680bKt = this.a;
        if (interfaceC973680bKt != null && (nearbyContainerViewModelLJII = interfaceC973680bKt.LJII()) != null && (onC2FullPageClick = nearbyContainerViewModelLJII.getOnC2FullPageClick()) != null) {
            onC2FullPageClick.observe(this.c, new C507200Jo3(AFLambdaS381S0000000_23.get$arr$(75)));
        }
    }
}
