package com.ss.android.ugc.aweme.commerce.sdk.mall.preload;

import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.shopping.api.mall.IECNativeHomeHost;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MallDrainageUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MallDrainageUtil {
    public static volatile boolean LIZ;
    public static volatile boolean LIZJ;
    public static volatile IECNativeHomeHost LIZLLL;
    public static volatile String LIZIZ = "";
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(571));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(572));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(573));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(574));

    public static Map LIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (!((Boolean) LJII.getValue()).booleanValue()) {
            return null;
        }
        String queryParameter = uri.getQueryParameter("enter_from");
        String queryParameter2 = uri.getQueryParameter("enter_method");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZJ(linkedHashMap, "schema", uri.toString());
        LIZJ(linkedHashMap, "routerParams", uri.getQuery());
        LIZJ(linkedHashMap, "enter_from", queryParameter);
        LIZJ(linkedHashMap, "enter_method", queryParameter2);
        String queryParameterSafely = RouterServiceKt.getQueryParameterSafely(uri, "recovery_target");
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        if (loaderUtil.isNotNullOrEmpty(queryParameterSafely)) {
            LIZJ(linkedHashMap, "recovery_target", queryParameterSafely);
        }
        String queryParameterSafely2 = RouterServiceKt.getQueryParameterSafely(uri, "recovery_target_params");
        if (loaderUtil.isNotNullOrEmpty(queryParameterSafely2)) {
            LIZJ(linkedHashMap, "recovery_target_params", queryParameterSafely2);
        }
        String queryParameterSafely3 = RouterServiceKt.getQueryParameterSafely(uri, "small_window_room_path");
        if (loaderUtil.isNotNullOrEmpty(queryParameterSafely3)) {
            LIZJ(linkedHashMap, "small_window_room_path", queryParameterSafely3);
        }
        return linkedHashMap;
    }

    public static void LIZIZ(IECNativeHomeHost host, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (Intrinsics.areEqual(LIZLLL, host)) {
            return;
        }
        LIZLLL = host;
        LIZJ = true;
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0NDQ
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                boolean z = MallDrainageUtil.LIZ;
                MallDrainageUtil.LIZLLL = null;
            }
        });
    }

    public static void LIZJ(Map map, String key, Object obj) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj == null) {
            return;
        }
        map.put(key, obj);
    }
}
