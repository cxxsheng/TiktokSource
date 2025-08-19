package com.ss.android.ugc.aweme.pitaya;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes3.dex */
public final class PoiPTYManager {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String business) {
        CoroutineDispatcher unconfined;
        Intrinsics.checkNotNullParameter(business, "business");
        GlobalScope globalScope = GlobalScope.INSTANCE;
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            unconfined = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
        } else {
            unconfined = Dispatchers.getUnconfined();
        }
        BuildersKt__Builders_commonKt.launch$default(globalScope, unconfined, null, new PoiPTYManager$removeApplogRunEventCallback$1(business, null), 2, null);
    }

    public static void LIZ(String business, PTYTaskResultCallback callback) {
        CoroutineDispatcher unconfined;
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(callback, "callback");
        GlobalScope globalScope = GlobalScope.INSTANCE;
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            unconfined = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
        } else {
            unconfined = Dispatchers.getUnconfined();
        }
        BuildersKt__Builders_commonKt.launch$default(globalScope, unconfined, null, new PoiPTYManager$registerApplogRunEventCallback$1(business, callback, null), 2, null);
    }
}
