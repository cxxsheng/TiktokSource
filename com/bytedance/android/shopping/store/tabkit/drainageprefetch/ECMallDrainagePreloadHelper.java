package com.bytedance.android.shopping.store.tabkit.drainageprefetch;

import X.C603600Nf9;
import Y.AConsumerS101S0100000_14;
import android.net.Uri;
import com.bytedance.android.ec.core.utils.SchemaUtilsKt;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS65S1000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class ECMallDrainagePreloadHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ(String str) {
        Uri uriLJ = LJ(str);
        if (uriLJ != null) {
            return SchemaUtilsKt.getQueryParameterSafely(uriLJ, "delivery_prefetch_tag");
        }
        return null;
    }

    public static String LIZIZ(String str) {
        boolean z;
        Uri uriLIZIZ;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z || (uriLIZIZ = C603600Nf9.LIZIZ(str)) == null) {
            return null;
        }
        return SchemaUtilsKt.getQueryParameterSafely(uriLIZIZ, "biz_tag");
    }

    public static boolean LIZ(int i) {
        Object objCreateFailure;
        boolean z = true;
        if ((i & 1) <= 0) {
            z = false;
        }
        try {
            objCreateFailure = Boolean.valueOf(z);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.drainageprefetch.ECMallDrainagePreloadHelper", "enableMallPrefetchDrainage", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static int LIZLLL(String str) {
        Uri uriLIZIZ;
        String queryParameterSafely;
        Integer intOrNull;
        if (StringsKt__StringsKt.isBlank(str) || (uriLIZIZ = C603600Nf9.LIZIZ(str)) == null || (queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uriLIZIZ, "na_prefetch_strategy")) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameterSafely)) == null) {
            return 0;
        }
        return intOrNull.intValue();
    }

    public static Uri LJ(String str) {
        Uri uriLIZIZ;
        if (str != null && (uriLIZIZ = C603600Nf9.LIZIZ(str)) != null && Intrinsics.areEqual(uriLIZIZ.getHost(), "mall") && Intrinsics.areEqual(uriLIZIZ.getPath(), "/xtab")) {
            return uriLIZIZ;
        }
        return null;
    }

    public static boolean LJFF(String url) {
        int iIntValue;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(url, "url");
        String queryParameter = Uri.parse(url).getQueryParameter("na_prefetch_strategy");
        if (queryParameter != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        return LIZ(iIntValue);
    }

    public static void LJI(String url) {
        Observable<Boolean> liveInitObservable;
        Observable<Boolean> observableSubscribeOn;
        Intrinsics.checkNotNullParameter(url, "url");
        ECSdk eCSdk = ECSdk.INSTANCE;
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) eCSdk.getService(IEShoppingHostService.class);
        if (iEShoppingHostService != null) {
            iEShoppingHostService.registerExternalBrowserService();
        }
        IEShoppingHostService iEShoppingHostService2 = (IEShoppingHostService) eCSdk.getService(IEShoppingHostService.class);
        if (iEShoppingHostService2 != null && (liveInitObservable = iEShoppingHostService2.getLiveInitObservable()) != null && (observableSubscribeOn = liveInitObservable.subscribeOn(Schedulers.io())) != null) {
            observableSubscribeOn.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS65S1000000_14(url, 6), 77));
        }
    }
}
