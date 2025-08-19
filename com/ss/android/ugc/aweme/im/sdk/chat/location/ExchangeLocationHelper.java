package com.ss.android.ugc.aweme.im.sdk.chat.location;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.amap.api.location.AMapLocationClient;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedane.aweme.map.api.OnMapScreenShotListener;
import com.bytedane.aweme.map.api.data.MyLocationConfig;
import com.bytedane.aweme.map.api.service.IMapService;
import com.bytedane.aweme.map.api.service.IMapStrategy;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.location.ExchangeLocationHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.location.utils.LocationPermissionUtil;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.map.impl.MapService;
import com.ss.android.ugc.aweme.poi.PoiRequestApiServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.camera.ExchangeLocationModel;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import java.math.BigDecimal;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ExchangeLocationHelper {
    public IMapStrategy LIZ;
    public long LIZIZ;

    public final void LIZ(final Activity activity, final ViewGroup viewGroup, final Function1<? super ExchangeLocationModel, Unit> locationCallBack, Function0<Unit> guideDismissCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(locationCallBack, "locationCallBack");
        Intrinsics.checkNotNullParameter(guideDismissCallback, "guideDismissCallback");
        LocationPermissionUtil locationPermissionUtil = LocationPermissionUtil.LIZ;
        Callback callback = new Callback() { // from class: X.161w
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(Object obj) {
                if (((Boolean) obj).booleanValue()) {
                    final ExchangeLocationHelper exchangeLocationHelper = this.LIZ;
                    Activity activity2 = activity;
                    ViewGroup viewGroup2 = viewGroup;
                    final Function1<ExchangeLocationModel, Unit> locationCallBack2 = locationCallBack;
                    exchangeLocationHelper.getClass();
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                    Intrinsics.checkNotNullParameter(locationCallBack2, "locationCallBack");
                    IMapStrategy iMapStrategyCreateMapStrategy = null;
                    if (viewGroup2 == null) {
                        locationCallBack2.invoke(null);
                        IMLog iMLog = IMLog.LIZ;
                        return;
                    }
                    exchangeLocationHelper.LIZIZ = System.currentTimeMillis();
                    AMapLocationClient.updatePrivacyShow(activity2, PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy(), PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy());
                    AMapLocationClient.updatePrivacyAgree(activity2, PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy());
                    IMapService iMapServiceLIZ = MapService.LIZ();
                    if (iMapServiceLIZ != null) {
                        iMapServiceLIZ.load3DMapPluginAndCheckUpgrade(activity2, true, null);
                        iMapStrategyCreateMapStrategy = iMapServiceLIZ.createMapStrategy(activity2);
                    }
                    exchangeLocationHelper.LIZ = iMapStrategyCreateMapStrategy;
                    PoiServiceImpl.LLJJJJLIIL().LJJJJLI();
                    IMapStrategy iMapStrategy = exchangeLocationHelper.LIZ;
                    if (iMapStrategy != null) {
                        IMapStrategy.DefaultImpls.init$default(iMapStrategy, null, Float.valueOf(16.9f), null, "im", 5, null);
                    }
                    IMapStrategy iMapStrategy2 = exchangeLocationHelper.LIZ;
                    if (iMapStrategy2 != null) {
                        iMapStrategy2.setMyLocationConfig(new MyLocationConfig(1, true, true, null, TuplesKt.to(Float.valueOf(0.5f), Float.valueOf(0.5f)), 0, 0, 0.0f, 60000L, null, false));
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("initMap: ");
                    sb.append(System.currentTimeMillis() - exchangeLocationHelper.LIZIZ);
                    IMLog.LIZ(StringBuilderCache.release(sb));
                    exchangeLocationHelper.LIZIZ = System.currentTimeMillis();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
                    IMapStrategy iMapStrategy3 = exchangeLocationHelper.LIZ;
                    if (iMapStrategy3 != null) {
                        iMapStrategy3.attachToParentView(viewGroup2);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("initMapView: ");
                    sb2.append(System.currentTimeMillis() - exchangeLocationHelper.LIZIZ);
                    IMLog.LIZ(StringBuilderCache.release(sb2));
                    boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-im_exchange_location_get_current_location", "wwac");
                    try {
                        exchangeLocationHelper.LIZIZ = System.currentTimeMillis();
                        SimpleLocationHelper instance = SimpleLocationHelper.Companion.getINSTANCE();
                        TokenCert tokenCertWith = TokenCert.Companion.with("bpea-im_exchange_location_get_current_location");
                        tokenCertWith.auth("wwac");
                        instance.tryToLocate(tokenCertWith, new LocationCallback() { // from class: X.1621
                            @Override // com.ss.android.ugc.aweme.location.LocationCallback
                            public final void onLocationError(LocationException locationException) {
                                Intrinsics.checkNotNullParameter(locationException, "locationException");
                                LocationCallback.DefaultImpls.onLocationError(this, locationException);
                                IMLog iMLog2 = IMLog.LIZ;
                                locationCallBack2.invoke(null);
                            }

                            @Override // com.ss.android.ugc.aweme.location.LocationCallback
                            public final void onLocationSuccess(LocationResult locationResult) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("onLocationSuccess: ");
                                sb3.append(System.currentTimeMillis() - exchangeLocationHelper.LIZIZ);
                                IMLog.LIZ(StringBuilderCache.release(sb3));
                                if (exchangeLocationHelper.LIZ == null) {
                                    locationCallBack2.invoke(null);
                                    return;
                                }
                                if (locationResult == null || (locationResult.getLongitude() == 0.0d && locationResult.getLatitude() == 0.0d)) {
                                    locationCallBack2.invoke(null);
                                    return;
                                }
                                C20796516Jk c20796516JkLJIIJJI = PoiRequestApiServiceImpl.LJIIL().LJIIJJI();
                                exchangeLocationHelper.getClass();
                                double dDoubleValue = new BigDecimal(locationResult.getLongitude()).setScale(6, 4).doubleValue();
                                double dDoubleValue2 = new BigDecimal(locationResult.getLatitude()).setScale(6, 4).doubleValue();
                                AnonymousClass1622 anonymousClass1622 = new AnonymousClass1622();
                                anonymousClass1622.LIZ = dDoubleValue;
                                anonymousClass1622.LIZIZ = dDoubleValue2;
                                anonymousClass1622.LIZJ = "";
                                anonymousClass1622.LIZLLL = 0L;
                                final AnonymousClass1623 anonymousClass1623 = new AnonymousClass1623();
                                anonymousClass1623.LIZJ = "";
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(anonymousClass1622.LIZ);
                                sb4.append(',');
                                sb4.append(anonymousClass1622.LIZIZ);
                                String strRelease = StringBuilderCache.release(sb4);
                                Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                                anonymousClass1623.LIZLLL = strRelease;
                                String strValueOf = String.valueOf(locationResult.getLongitude());
                                Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                                anonymousClass1623.LIZIZ = strValueOf;
                                String strValueOf2 = String.valueOf(locationResult.getLatitude());
                                Intrinsics.checkNotNullParameter(strValueOf2, "<set-?>");
                                anonymousClass1623.LIZ = strValueOf2;
                                exchangeLocationHelper.LIZIZ = System.currentTimeMillis();
                                final ExchangeLocationHelper exchangeLocationHelper2 = exchangeLocationHelper;
                                final Function1<ExchangeLocationModel, Unit> function1 = locationCallBack2;
                                exchangeLocationHelper2.getClass();
                                InterfaceC20797516Ju interfaceC20797516Ju = new InterfaceC20797516Ju() { // from class: X.161y
                                    @Override // X.InterfaceC20797516Ju
                                    public final void LIZIZ() {
                                    }

                                    @Override // X.InterfaceC20797516Ju
                                    public final void LIZLLL(List<? extends PoiStruct> list, boolean z) {
                                    }

                                    @Override // X.InterfaceC20797516Ju
                                    public final void LIZJ() {
                                        function1.invoke(null);
                                        IMLog iMLog2 = IMLog.LIZ;
                                    }

                                    @Override // X.InterfaceC20797516Ju
                                    public final void loadError() {
                                        function1.invoke(null);
                                        IMLog iMLog2 = IMLog.LIZ;
                                    }

                                    @Override // X.InterfaceC20797516Ju
                                    public final void LIZ(List<? extends PoiStruct> list, boolean z) {
                                        final PoiStruct poiStruct;
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("loadSuccess: ");
                                        sb5.append(System.currentTimeMillis() - exchangeLocationHelper2.LIZIZ);
                                        IMLog.LIZ(StringBuilderCache.release(sb5));
                                        if (list != null && (poiStruct = (PoiStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                                            StringBuilder sb6 = StringBuilderCache.get();
                                            sb6.append("poiItem: ");
                                            sb6.append(poiStruct.poiName);
                                            IMLog.LIZ(StringBuilderCache.release(sb6));
                                            Task<Void> taskDelay = Task.delay(200L);
                                            final ExchangeLocationHelper exchangeLocationHelper3 = exchangeLocationHelper2;
                                            final Function1<ExchangeLocationModel, Unit> function12 = function1;
                                            final AnonymousClass1623 anonymousClass16232 = anonymousClass1623;
                                            taskDelay.continueWith(new Continuation() { // from class: X.161z
                                                @Override // bolts.Continuation
                                                public final Object then(Task task) {
                                                    final ExchangeLocationHelper exchangeLocationHelper4 = exchangeLocationHelper3;
                                                    final PoiStruct poiStruct2 = poiStruct;
                                                    final Function1<ExchangeLocationModel, Unit> function13 = function12;
                                                    final AnonymousClass1623 anonymousClass16233 = anonymousClass16232;
                                                    exchangeLocationHelper4.getClass();
                                                    exchangeLocationHelper4.LIZIZ = System.currentTimeMillis();
                                                    IMapStrategy iMapStrategy4 = exchangeLocationHelper4.LIZ;
                                                    if (iMapStrategy4 != null) {
                                                        iMapStrategy4.getMapScreenShot(new OnMapScreenShotListener() { // from class: X.1620
                                                            @Override // com.bytedane.aweme.map.api.OnMapScreenShotListener
                                                            public final void onMapScreenShot(Bitmap bitmap) {
                                                                String str;
                                                                User curUser;
                                                                UrlModel avatarMedium;
                                                                List<String> urlList;
                                                                UrlModel avatarThumb;
                                                                List<String> urlList2;
                                                                UrlModel urlModel;
                                                                List<String> urlList3;
                                                                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                                                                StringBuilder sb7 = StringBuilderCache.get();
                                                                sb7.append("onMapScreenShot: ");
                                                                sb7.append(poiStruct2.poiName);
                                                                sb7.append(", bitmap: ");
                                                                sb7.append(bitmap.hashCode());
                                                                sb7.append(", cost: ");
                                                                sb7.append(System.currentTimeMillis() - exchangeLocationHelper4.LIZIZ);
                                                                IMLog.LIZ(StringBuilderCache.release(sb7));
                                                                ExchangeLocationHelper exchangeLocationHelper5 = exchangeLocationHelper4;
                                                                String str2 = null;
                                                                if (exchangeLocationHelper5.LIZ == null) {
                                                                    function13.invoke(null);
                                                                    return;
                                                                }
                                                                Function1<ExchangeLocationModel, Unit> function14 = function13;
                                                                exchangeLocationHelper5.getClass();
                                                                User curUser2 = AccountProxyService.userService().getCurUser();
                                                                if (curUser2 != null && (urlModel = curUser2.avatar168x168) != null && (urlList3 = urlModel.getUrlList()) != null) {
                                                                    str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList3);
                                                                } else {
                                                                    str = null;
                                                                }
                                                                if (((str == null || str.length() == 0) && ((curUser = AccountProxyService.userService().getCurUser()) == null || (avatarMedium = curUser.getAvatarMedium()) == null || (urlList = avatarMedium.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null)) || str.length() == 0) {
                                                                    User curUser3 = AccountProxyService.userService().getCurUser();
                                                                    if (curUser3 != null && (avatarThumb = curUser3.getAvatarThumb()) != null && (urlList2 = avatarThumb.getUrlList()) != null) {
                                                                        str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2);
                                                                    }
                                                                    str = str2;
                                                                }
                                                                PoiStruct poiStruct3 = poiStruct2;
                                                                function14.invoke(new ExchangeLocationModel(str, bitmap, poiStruct3.poiName, MapsKt__MapsKt.mapOf(TuplesKt.to("aweme_poi_id", poiStruct3.poiId), TuplesKt.to("poi_address", poiStruct2.getAddressStr()), TuplesKt.to("latitude", anonymousClass16233.LIZ), TuplesKt.to("longitude", anonymousClass16233.LIZIZ))));
                                                            }
                                                        });
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            }, Task.UI_THREAD_EXECUTOR);
                                        }
                                    }
                                };
                                if (c20796516JkLJIIJJI != null) {
                                    c20796516JkLJIIJJI.LIZ(anonymousClass1623, interfaceC20797516Ju);
                                }
                            }
                        });
                    } finally {
                        if (zTransmitTokenInfo) {
                            BPEATransmit.restore();
                        }
                    }
                }
            }
        };
        ALambdaS865S0100000_34 aLambdaS865S0100000_34 = new ALambdaS865S0100000_34(guideDismissCallback, (Function0<Unit>) 854);
        locationPermissionUtil.getClass();
        LocationPermissionUtil.LIZ(activity, "bpea-im_exchange_location_permission", callback, aLambdaS865S0100000_34);
    }
}
