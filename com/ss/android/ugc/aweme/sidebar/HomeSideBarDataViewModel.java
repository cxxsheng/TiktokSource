package com.ss.android.ugc.aweme.sidebar;

import X.C0XJ1;
import X.C0XJ5;
import X.C0XOL;
import X.InterfaceC1146810fq8;
import X.InterfaceC829820Wa9;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class HomeSideBarDataViewModel extends ViewModel {
    public static final /* synthetic */ int g = 0;
    public long d;
    public final Map<String, MutableLiveData<String>> a = new LinkedHashMap();
    public final MutableLiveData<String> b = new MutableLiveData<>();
    public final MutableLiveData<Boolean> c = new MutableLiveData<>();
    public final MutableLiveData<String> e = new MutableLiveData<>();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS318S0000000_20.get$arr$(587));

    public final Keva al1() {
        return (Keva) this.f.getValue();
    }

    public static String Zk1(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        return HomeSideBarServiceProxy.INSTANCE.getDynamicDataByBizId(businessId);
    }

    public final void Yk1(List<String> businessIds, boolean z) {
        InterfaceC1146810fq8 homeRouteAbility;
        Bundle routeParams;
        String string;
        Bundle routeParams2;
        Intrinsics.checkNotNullParameter(businessIds, "businessIds");
        if (businessIds.isEmpty()) {
            C0XJ1 c0xj1 = C0XJ1.LIZIZ;
            c0xj1.getClass();
            c0xj1.LIZ.LJIIIIZZ("HomeSideBarDataViewModel", "fetchSideBarDynamicData, empty ids.");
            C0XJ5.LIZLLL.LJIIIZ(3, MapsKt__MapsKt.mapOf(TuplesKt.to("businessIds", businessIds), TuplesKt.to(PushMessageHelper.ERROR_MESSAGE, "businessIds is empty")), false);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!z) {
            long j = jCurrentTimeMillis - this.d;
            C0XOL c0xol = C0XOL.LIZIZ;
            if (j < c0xol.LJIILJJIL() * 1000) {
                this.c.postValue(Boolean.TRUE);
                C0XJ1 c0xj12 = C0XJ1.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetchSideBarDynamicData,req in freeze. lastReqInterval:");
                sb.append(jCurrentTimeMillis - this.d);
                String msg = StringBuilderCache.release(sb);
                c0xj12.getClass();
                Intrinsics.checkNotNullParameter(msg, "msg");
                c0xj12.LIZ.LJIIIIZZ("HomeSideBarDataViewModel", msg);
                C0XJ5 c0xj5 = C0XJ5.LIZLLL;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("interval = ");
                sb2.append(c0xol.LJIILJJIL());
                c0xj5.LJIIIZ(2, MapsKt__MapsKt.mapOf(TuplesKt.to("businessIds", businessIds), TuplesKt.to(PushMessageHelper.ERROR_MESSAGE, StringBuilderCache.release(sb2))), false);
                return;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        InterfaceC829820Wa9 homeSideBarAbility = ezHomePage.getHomeSideBarAbility();
        if (homeSideBarAbility != null && homeSideBarAbility.LJJIIZI() && (homeRouteAbility = ezHomePage.getHomeRouteAbility()) != null && (routeParams = homeRouteAbility.getRouteParams()) != null && routeParams.containsKey("distribute_extra")) {
            InterfaceC1146810fq8 homeRouteAbility2 = ezHomePage.getHomeRouteAbility();
            if (homeRouteAbility2 == null || (routeParams2 = homeRouteAbility2.getRouteParams()) == null || (string = routeParams2.getString("distribute_extra")) == null) {
                string = "";
            }
            if (StringUtilsKt.isNonNullOrEmpty(string)) {
                linkedHashMap.put("distribute_extra", string);
            }
        }
        this.d = jCurrentTimeMillis;
        HomeSideBarServiceProxy.INSTANCE.getSideBarDynamicData(businessIds, linkedHashMap, new ALambdaS493S0200000_20((List) businessIds, (List<String>) this, (HomeSideBarDataViewModel) 84), new ALambdaS904S0100000_20(this, 305));
    }

    public final void bl1(String businessId, LifecycleOwner lifecycleOwner, Observer<String> observer) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (((LinkedHashMap) this.a).get(businessId) == null) {
            this.a.put(businessId, new MutableLiveData<>());
        }
        LiveData liveData = (LiveData) ((LinkedHashMap) this.a).get(businessId);
        if (liveData != null) {
            liveData.observe(lifecycleOwner, observer);
        }
    }
}
