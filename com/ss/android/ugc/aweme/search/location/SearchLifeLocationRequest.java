package com.ss.android.ugc.aweme.search.location;

import X.C15LT;
import X.C15LU;
import X.C15LZ;
import X.C177000fN;
import X.C177100fO;
import X.C20545915La;
import X.C776220UQf;
import X.C884430Yg2;
import X.InterfaceC884220Yfh;
import X.InterfaceC884440Yg3;
import X.InterfaceC884460Yg5;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.dux.tips.DuxTips;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.discover.absettings.SearchLifeLocationDialogAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchLifeLocationDialogConfig;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.bean.InAppDialogStyle;
import com.ss.android.ugc.aweme.search.location.SearchLifeLocationRequest;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class SearchLifeLocationRequest {
    public static volatile boolean LIZ;
    public static boolean LIZIZ = true;
    public static final Map<String, WeakReference<DuxTips>> LIZJ;
    public static WeakReference<InterfaceC884460Yg5> LIZLLL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes15.dex */
    public static final class ComponentType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ComponentType[] $VALUES;
        public static final ComponentType BOTTOM_BAR;
        public static final ComponentType TOP_BAR;
        public static final ComponentType WINDOW;

        public static EnumEntries<ComponentType> getEntries() {
            return $ENTRIES;
        }

        public static ComponentType[] values() {
            return (ComponentType[]) $VALUES.clone();
        }

        static {
            ComponentType componentType = new ComponentType("WINDOW", 0);
            WINDOW = componentType;
            ComponentType componentType2 = new ComponentType("BOTTOM_BAR", 1);
            BOTTOM_BAR = componentType2;
            ComponentType componentType3 = new ComponentType("TOP_BAR", 2);
            TOP_BAR = componentType3;
            ComponentType[] componentTypeArr = {componentType, componentType2, componentType3};
            $VALUES = componentTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(componentTypeArr);
        }

        public static ComponentType valueOf(String str) {
            return (ComponentType) Enum.valueOf(ComponentType.class, str);
        }

        public ComponentType(String str, int i) {
        }
    }

    static {
        ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0Yg7
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_START) {
                    switchToForeground();
                } else if (event == Lifecycle.Event.ON_STOP) {
                    switchToBackground();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            public final void switchToBackground() {
                boolean z = SearchLifeLocationRequest.LIZ;
                SearchLifeLocationRequest.LIZIZ = false;
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_START)
            public final void switchToForeground() {
                boolean z = SearchLifeLocationRequest.LIZ;
                SearchLifeLocationRequest.LIZIZ = true;
            }
        });
        LIZJ = new HashMap();
    }

    public static void LIZ(InterfaceC884220Yfh interfaceC884220Yfh, ComponentType componentType) {
        if (componentType == ComponentType.WINDOW) {
            if (interfaceC884220Yfh != null) {
                interfaceC884220Yfh.LIZ();
            }
            LIZ = false;
            boolean z = C884430Yg2.LIZ;
            return;
        }
        if (componentType != ComponentType.BOTTOM_BAR) {
            return;
        }
        LIZLLL = null;
    }

    public static JSONObject LIZIZ(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("search_id", str);
        if (Intrinsics.areEqual(str2, "ai_chat")) {
            jSONObject2.put("is_from_ai_search", 1);
        }
        jSONObject.put("search_params", jSONObject2);
        return jSONObject;
    }

    public static void LIZJ(String tabType, DuxTips duxTips, boolean z) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        if (duxTips == null) {
            return;
        }
        duxTips.setVisibility(8);
        LIZ(null, ComponentType.TOP_BAR);
        if (!z) {
            ((HashMap) LIZJ).put(tabType, null);
        }
    }

    public static void LIZLLL(String tabType, DuxTips duxTips, boolean z) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        if (duxTips == null) {
            return;
        }
        duxTips.setVisibility(0);
        if (!z) {
            ((HashMap) LIZJ).put(tabType, new WeakReference(duxTips));
        }
    }

    public static void LJ(FragmentActivity activity, Fragment fragment, String enterFrom, String str, String str2, C15LU c15lu, boolean z, boolean z2, TokenCert tokenCert, InterfaceC884440Yg3 interfaceC884440Yg3, int i) {
        C15LZ c15lz;
        InAppDialogStyle inAppDialogStyle;
        InAppDialogStyle inAppDialogStyle2;
        SearchLifeLocationDialogConfig.LocationRequest locationAuthorizationRequest;
        SearchLifeLocationDialogConfig.LocationRequest locationServiceRequest;
        TokenCert tokenCertWith = tokenCert;
        boolean z3 = false;
        if ((i & 64) != 0) {
            z = false;
        }
        if ((i & 128) == 0) {
            z3 = z2;
        }
        C15LT c15lt = null;
        if ((i & 256) != 0) {
            tokenCertWith = null;
        }
        if ((i & 512) != 0) {
            interfaceC884440Yg3 = null;
        }
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (SimpleLocationHelper.Companion.isLocationEnabled()) {
            if (interfaceC884440Yg3 != null) {
                interfaceC884440Yg3.LIZJ();
                return;
            }
            return;
        }
        if (((Number) SearchLifeLocationDialogAB.LIZ.getValue()).intValue() == 0) {
            return;
        }
        Lazy lazy = SearchLifeLocationDialogConfig.LIZIZ;
        SearchLifeLocationDialogConfig.PoiInfoRequestConfig poiInfoRequestConfig = (SearchLifeLocationDialogConfig.PoiInfoRequestConfig) lazy.getValue();
        if (poiInfoRequestConfig != null && (locationServiceRequest = poiInfoRequestConfig.getLocationServiceRequest()) != null) {
            c15lz = new C15LZ(locationServiceRequest.getTitle(), locationServiceRequest.getSubTitle(), locationServiceRequest.getActionText(), locationServiceRequest.getCancelText());
        } else {
            c15lz = null;
        }
        SearchLifeLocationDialogConfig.PoiInfoRequestConfig poiInfoRequestConfig2 = (SearchLifeLocationDialogConfig.PoiInfoRequestConfig) lazy.getValue();
        if (poiInfoRequestConfig2 != null && (locationAuthorizationRequest = poiInfoRequestConfig2.getLocationAuthorizationRequest()) != null) {
            c15lt = new C15LT(locationAuthorizationRequest.getTitle(), locationAuthorizationRequest.getSubTitle(), locationAuthorizationRequest.getActionText(), locationAuthorizationRequest.getCancelText(), null, 48);
        }
        if (c15lz != null) {
            if (C177100fO.LIZ) {
                inAppDialogStyle2 = InAppDialogStyle.BOTTOM;
            } else {
                inAppDialogStyle2 = InAppDialogStyle.MIDDLE;
            }
            c15lz.LJFF = inAppDialogStyle2;
        }
        if (c15lt != null) {
            if (C177100fO.LIZ) {
                inAppDialogStyle = InAppDialogStyle.BOTTOM;
            } else {
                inAppDialogStyle = InAppDialogStyle.MIDDLE;
            }
            c15lt.LJI = inAppDialogStyle;
        }
        if (c15lz != null) {
            c15lz.LJ = z3;
        }
        if (c15lt != null) {
            c15lt.LJII = z3;
        }
        if (tokenCertWith == null) {
            tokenCertWith = TokenCert.Companion.with("bpea-search_poi_info_location");
        }
        C20545915La c20545915La = new C20545915La(true, true, c15lt, c15lz);
        if (z) {
            c20545915La.LJ = true;
        }
        c20545915La.LJII = Boolean.valueOf(C177000fN.LIZ);
        c20545915La.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZIZ(str, str2));
        LIZ = true;
        if (C776220UQf.LIZ() && Intrinsics.areEqual(enterFrom, "general_search")) {
            RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertIdOnce("118748930", null, null);
        }
        PoiServiceImpl.LLJJJJLIIL().LJJJJL(activity, tokenCertWith, enterFrom, c15lu, c20545915La, Boolean.FALSE);
    }
}
