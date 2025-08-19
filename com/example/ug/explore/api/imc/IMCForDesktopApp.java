package com.example.ug.explore.api.imc;

import O.O;
import X.C1095780eVp;
import X.C1113400eyF;
import X.C1113420eyH;
import X.C1113440eyJ;
import X.C1117860f5R;
import X.C1EJT;
import X.C464620I3t;
import X.InterfaceC19929012rV;
import android.graphics.Bitmap;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.imc.resource.impl.IMCResourceManager;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.imc.IMCForDesktopApp;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes19.dex */
public final class IMCForDesktopApp {
    public static final IMCForDesktopApp LIZ = new IMCForDesktopApp();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(140));
    public static volatile long LIZJ = LIZIZ().getLong("last_request_timestamp", 0);
    public static volatile List<? extends C1113420eyH> LIZLLL;
    public static volatile List<String> LJ;
    public static volatile Map<String, String> LJFF;

    public static Keva LIZIZ() {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public static Map LIZJ() {
        C1113440eyJ[] c1113440eyJArrLIZ = C1095780eVp.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getResourceKeyAndIdMap() IconConfigForIMC: ");
        String string = Arrays.toString(c1113440eyJArrLIZ);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(string);
        ALog.i("IMCForDesktopApp", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (C1113440eyJ c1113440eyJ : c1113440eyJArrLIZ) {
            if (c1113440eyJ != null) {
                linkedHashMap.put(c1113440eyJ.LIZJ(), c1113440eyJ.LIZIZ());
            }
        }
        return linkedHashMap;
    }

    static {
        List<? extends C1113420eyH> arrayList;
        List<String> arrayList2;
        String string;
        String string2;
        try {
            string2 = LIZIZ().getString("last_request_resource", "[]");
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLastRequestResource: ");
            sb.append(e);
            ALog.e("IMCForDesktopApp", StringBuilderCache.release(sb));
        }
        if (string2 != null) {
            arrayList = JsonParseUtils.LIZIZ(string2, C1113420eyH.class);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
        } else {
            arrayList = new ArrayList<>();
        }
        LIZLLL = arrayList;
        try {
            string = LIZIZ().getString("last_request_resource_key", "[]");
        } catch (Exception e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getLastRequestResourceKeys: ");
            sb2.append(e2);
            ALog.e("IMCForDesktopApp", StringBuilderCache.release(sb2));
        }
        if (string != null) {
            arrayList2 = JsonParseUtils.LIZIZ(string, String.class);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<>();
            }
        } else {
            arrayList2 = new ArrayList<>();
        }
        LJ = arrayList2;
        LJFF = LIZJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Bitmap LIZLLL(String str) throws InterruptedException {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadBitmap():警告：请勿在主线程中调用该方法！");
            sb.append(Arrays.toString(new IllegalStateException().getStackTrace()));
            sb.append(' ');
            ALog.e("IMCForDesktopApp", StringBuilderCache.release(sb));
            return null;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
        lightenImageRequestBuilderLoad.with(AppContextManager.INSTANCE.getApplicationContext());
        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0KJx
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                objectRef.element = bitmap;
                countDownLatch.countDown();
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onFailed: ");
                sb2.append(th);
                ALog.e("IMCForDesktopApp", StringBuilderCache.release(sb2));
                countDownLatch.countDown();
            }
        });
        countDownLatch.await(20L, TimeUnit.SECONDS);
        return (Bitmap) objectRef.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [X.0eyI, java.lang.Object] */
    public final void LJ(boolean z) {
        try {
            if (!SettingsManager.getInstance().getBooleanValue("enable_desktop_app_icon_config_for_imc", true)) {
                return;
            }
        } catch (Throwable unused) {
        }
        synchronized (this) {
            if (Math.abs(System.currentTimeMillis() - LIZJ) < 1800000 && !z) {
                ALog.i("IMCForDesktopApp", "refreshDesktopAppIconConfigByIMC: reject request icon config by frequency");
                return;
            }
            LIZJ = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshDesktopAppIconConfigByIMC() called with: isClodLaunch = ");
            sb.append(z);
            ALog.i("IMCForDesktopApp", StringBuilderCache.release(sb));
            C1113440eyJ[] c1113440eyJArrLIZ = C1095780eVp.LIZ();
            ArrayList arrayList = new ArrayList(c1113440eyJArrLIZ.length);
            for (C1113440eyJ c1113440eyJ : c1113440eyJArrLIZ) {
                arrayList.add(c1113440eyJ.LIZIZ());
            }
            C1113440eyJ[] c1113440eyJArrLIZ2 = C1095780eVp.LIZ();
            final ArrayList arrayList2 = new ArrayList(c1113440eyJArrLIZ2.length);
            for (C1113440eyJ c1113440eyJ2 : c1113440eyJArrLIZ2) {
                arrayList2.add(c1113440eyJ2.LIZJ());
            }
            if (arrayList.isEmpty()) {
                LIZ(arrayList2, CollectionsKt__CollectionsKt.emptyList());
                return;
            }
            int i = C1EJT.LIZ;
            ?? r3 = new InterfaceC19929012rV() { // from class: X.0eyI
                @Override // X.InterfaceC19929012rV
                public final void onSucceed(List<? extends C1113420eyH> resources) {
                    Intrinsics.checkNotNullParameter(resources, "resources");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("requestResourceData() onSucceed() called with: resources = ");
                    sb2.append(FormatExtensionKtKt.toJSONString(resources));
                    ALog.i("IMCForDesktopApp", StringBuilderCache.release(sb2));
                    IMCForDesktopApp iMCForDesktopApp = IMCForDesktopApp.LIZ;
                    IMCForDesktopApp.LIZ(arrayList2, resources);
                }

                @Override // X.InterfaceC19929012rV
                public final void onFailed(int i2, String errorMsg) {
                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("requestResourceData() onFailed() called with: errorCode = ");
                    sb2.append(i2);
                    sb2.append(", errorMsg = ");
                    sb2.append(errorMsg);
                    ALog.e("IMCForDesktopApp", StringBuilderCache.release(sb2));
                    IMCForDesktopApp iMCForDesktopApp = IMCForDesktopApp.LIZ;
                    IMCForDesktopApp.LIZJ = IMCForDesktopApp.LIZIZ().getLong("last_request_timestamp", 0L);
                }
            };
            Map extraMaps = MapsKt__MapsKt.emptyMap();
            Intrinsics.checkNotNullParameter(extraMaps, "extraMaps");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("requestResourceData() called with: ids = ");
            sb2.append(arrayList);
            sb2.append(", callBack = ");
            sb2.append((Object) r3);
            sb2.append(", extraMaps = ");
            sb2.append(extraMaps);
            ALog.i("IMCResourceSDKManager", StringBuilderCache.release(sb2));
            IMCResourceManager.LIZ(arrayList, extraMaps, r3);
        }
    }

    public static void LIZ(List list, List list2) {
        Object next;
        List<C1113400eyF> list3;
        C1113400eyF c1113400eyF;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(LJ);
        linkedHashSet.addAll(list);
        LIZIZ().storeLong("last_request_timestamp", LIZJ);
        LJFF = LIZJ();
        LIZIZ().storeString("last_request_resource", FormatExtensionKtKt.toJSONString(list2));
        LIZIZ().storeString("last_request_resource_key", FormatExtensionKtKt.toJSONString(list));
        LIZLLL = list2;
        LJ = list;
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            AppWidgetKey appWidgetKeyLIZIZ = C1117860f5R.LIZIZ((String) it.next());
            if (appWidgetKeyLIZIZ != null) {
                AppWidgetUtils appWidgetUtils = AppWidgetUtils.LIZ;
                AppWidgetUtils.LIZIZ();
                if (InstallStatusUtil.LJIIIIZZ(appWidgetKeyLIZIZ)) {
                    Object obj = ((LinkedHashMap) LJFF).get(appWidgetKeyLIZIZ.getValue());
                    if (obj != null) {
                        Iterator<T> it2 = LIZLLL.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                if (Intrinsics.areEqual(((C1113420eyH) next).LIZ, obj)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        C1113420eyH c1113420eyH = (C1113420eyH) next;
                        if (c1113420eyH != null && (list3 = c1113420eyH.LIZIZ) != null && (c1113400eyF = list3.get(0)) != null) {
                            int i = C1EJT.LIZ;
                            String str = c1113400eyF.LIZ;
                            if (str == null) {
                                str = "";
                            }
                            String str2 = c1113400eyF.LIZIZ;
                            if (str2 == null) {
                                str2 = "";
                            }
                            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Constants.APP_ID, String.valueOf(AppContextManager.INSTANCE.getAppId())), TuplesKt.to("or_id", str), TuplesKt.to("asset_id", str2), TuplesKt.to("business_id", ""), TuplesKt.to(MiPushMessage.KEY_EXTRA, ""));
                            ALog.i("IMCResourceSDKManager", O.C("uploadIMCShowEvent() called with: orId = ", str, ", assetId = ", str2, ", businessId = , extra = "));
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("imc_or_show", (Map<String, String>) mapMutableMapOf, "com.example.ug.explore.api.imc.IMCResourceSDKManager", "com.example.ug.explore.api.imc.IMCResourceSDKManager", "uploadIMCShowEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
                        }
                    }
                    C464620I3t.LIZJ(AppContextManager.INSTANCE.getApplicationContext(), null, appWidgetKeyLIZIZ);
                }
            }
        }
    }
}
