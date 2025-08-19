package com.bytedance.android.marketing.sdk.impl.data;

import X.C2339071GaU;
import X.C2339091GaW;
import X.C2339251Gam;
import X.C616710O0s;
import android.app.Activity;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.marketing.sdk.api.ServiceBuilder;
import com.bytedance.android.marketing.sdk.impl.MarketingServiceImplV2;
import com.bytedance.android.marketing.sdk.impl.data.ECMarketingConfigData;
import com.bytedance.android.marketing.sdk.impl.data.ECMarketingDataCenter;
import com.bytedance.android.marketing.sdk.impl.hybrid.AppStateRegister;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class ECMarketingDataCenter {
    public static final Map<String, C2339091GaW> LIZ = new LinkedHashMap();
    public static final Map<String, ServiceBuilder> LIZIZ = new LinkedHashMap();
    public static final Map<String, Function0<Unit>> LIZJ = new LinkedHashMap();
    public static final Set<String> LIZLLL = SetsKt__SetsJVMKt.setOf("ecom.marketing.event.scrolling");
    public static final Map<String, Map<String, Long>> LJ = new LinkedHashMap();
    public static final Map<String, JSONObject> LJFF = new LinkedHashMap();
    public static final Map<String, Set<String>> LJI = new LinkedHashMap();

    static {
        AppStateRegister.LIZ(AFLambdaS349S0000000_51.get$arr$(52), AFLambdaS349S0000000_51.get$arr$(53));
    }

    public static boolean LIZJ(String pageId) {
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        return LIZ.containsKey(pageId);
    }

    public static C2339091GaW LIZ(String str) {
        if (!C2339251Gam.LIZ(str)) {
            Activity activityLIZJ = C616710O0s.LIZJ();
            if (activityLIZJ != null) {
                str = Integer.valueOf(activityLIZJ.hashCode()).toString();
                if (str == null) {
                }
            }
            str = "";
        } else if (str == null) {
            str = "";
        }
        Map<String, C2339091GaW> map = LIZ;
        C2339091GaW c2339091GaW = (C2339091GaW) ((LinkedHashMap) map).get(str);
        if (c2339091GaW == null) {
            C2339091GaW c2339091GaW2 = new C2339091GaW(str);
            map.put(str, c2339091GaW2);
            return c2339091GaW2;
        }
        return c2339091GaW;
    }

    public static void LIZLLL(int i) {
        Iterator it = ((LinkedHashMap) LIZ).entrySet().iterator();
        while (it.hasNext()) {
            String str = (String) ((Map.Entry) it.next()).getKey();
            MarketingServiceImplV2 marketingServiceImplV2 = new MarketingServiceImplV2();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("visible", Integer.valueOf(i));
            jsonObject.addProperty("source", "app");
            marketingServiceImplV2.LIZLLL(null, "ecom.marketing.event.pageVisibilityChange", jsonObject, null, null, str);
        }
    }

    public static void LJFF(final ServiceBuilder serviceBuilder) {
        ComponentActivity componentActivity;
        final Lifecycle lifecycle;
        ComponentActivity componentActivity2;
        Intrinsics.checkNotNullParameter(serviceBuilder, "serviceBuilder");
        final String strLIZLLL = C2339071GaU.LIZLLL(serviceBuilder);
        final String pageData = serviceBuilder.getPageData();
        Fragment fragment = serviceBuilder.LIZIZ;
        if (fragment != null) {
            lifecycle = fragment.getLifecycle();
        } else if (serviceBuilder.getActivity() != null) {
            Activity activity = serviceBuilder.getActivity();
            if (!(activity instanceof FragmentActivity) || (componentActivity2 = (ComponentActivity) activity) == null) {
                return;
            } else {
                lifecycle = componentActivity2.getLifecycle();
            }
        } else {
            Activity activityLIZJ = C616710O0s.LIZJ();
            if (!(activityLIZJ instanceof FragmentActivity) || (componentActivity = (ComponentActivity) activityLIZJ) == null) {
                return;
            } else {
                lifecycle = componentActivity.getLifecycle();
            }
        }
        if (lifecycle != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.1GaV
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_START) {
                        onStart();
                    } else if (event == Lifecycle.Event.ON_STOP) {
                        onStop();
                    } else if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_START)
                public final void onStart() {
                    ECMarketingConfigData eCMarketingConfigDataLIZ = C431501fK.LIZ();
                    if (eCMarketingConfigDataLIZ != null && eCMarketingConfigDataLIZ.getEcMarketingLifecycleFallback()) {
                        Map<String, C2339091GaW> map = ECMarketingDataCenter.LIZ;
                        ECMarketingDataCenter.LJ(1, strLIZLLL);
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
                public final void onStop() {
                    ECMarketingConfigData eCMarketingConfigDataLIZ = C431501fK.LIZ();
                    if (eCMarketingConfigDataLIZ != null && eCMarketingConfigDataLIZ.getEcMarketingLifecycleFallback()) {
                        Map<String, C2339091GaW> map = ECMarketingDataCenter.LIZ;
                        ECMarketingDataCenter.LJ(0, strLIZLLL);
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    String pageId = strLIZLLL;
                    String str = pageData;
                    ServiceBuilder serviceBuilder2 = serviceBuilder;
                    Lifecycle lifecycle2 = lifecycle;
                    try {
                        Map<String, C2339091GaW> map = ECMarketingDataCenter.LIZ;
                        C2339091GaW c2339091GaW = (C2339091GaW) ((LinkedHashMap) map).get(pageId);
                        if (c2339091GaW != null) {
                            c2339091GaW.LIZLLL = null;
                        }
                        C2339091GaW c2339091GaW2 = (C2339091GaW) ((LinkedHashMap) map).get(pageId);
                        if (c2339091GaW2 != null) {
                            c2339091GaW2.LJI(str);
                        }
                        C2339091GaW c2339091GaWRemove = map.remove(pageId);
                        if (c2339091GaWRemove != null) {
                            ((LinkedHashMap) c2339091GaWRemove.LIZIZ).clear();
                        }
                        ECMarketingDataCenter.LIZIZ.remove(pageId);
                        Set set = (Set) ((LinkedHashMap) ECMarketingDataCenter.LJI).get(C2339071GaU.LIZ(serviceBuilder2));
                        if (set != null) {
                            set.remove(pageId);
                            if (set.size() == 0) {
                                ECMarketingDataCenter.LJFF.remove(C2339071GaU.LIZ(serviceBuilder2));
                            }
                        }
                        Intrinsics.checkNotNullParameter(pageId, "pageId");
                        Map<String, InterfaceC2339261Gan> map2 = C11I0.LIZ;
                        if (map2.containsKey(pageId)) {
                            map2.remove(pageId);
                        }
                        lifecycle2.removeObserver(this);
                        C2339241Gal.LIZIZ("[LIFECYCLE][REMOVE]");
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.mar.sd.im.dat.ECMarketingDataCenter$setLifeObserver$1", "odes", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            });
        }
    }

    public static void LJ(int i, String pageId) {
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        MarketingServiceImplV2 marketingServiceImplV2 = new MarketingServiceImplV2();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("visible", Integer.valueOf(i));
        jsonObject.addProperty("source", "page");
        marketingServiceImplV2.LIZLLL(null, "ecom.marketing.event.pageVisibilityChange", jsonObject, null, null, pageId);
    }

    public static boolean LIZIZ(String pageId, String eventName) {
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (!LIZLLL.contains(eventName)) {
            return true;
        }
        Map<String, Map<String, Long>> map = LJ;
        if (!map.containsKey(pageId)) {
            map.put(pageId, MapsKt__MapsKt.mutableMapOf(TuplesKt.to(eventName, Long.valueOf(System.currentTimeMillis()))));
        }
        Map map2 = (Map) ((LinkedHashMap) map).get(pageId);
        if (map2 == null) {
            return true;
        }
        if (!map2.containsKey(eventName)) {
            map2.put(eventName, Long.valueOf(System.currentTimeMillis()));
        }
        Long l = (Long) map2.get(eventName);
        if (l != null) {
            if (System.currentTimeMillis() - l.longValue() < 1000) {
                return false;
            }
            map2.put(eventName, Long.valueOf(System.currentTimeMillis()));
        }
        return true;
    }
}
