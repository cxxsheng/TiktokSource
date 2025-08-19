package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.event;

import X.C585360Mqp;
import X.InterfaceC583500Mnp;
import X.InterfaceC584730Mpo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class EventActionImpl implements InterfaceC584730Mpo {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(322));
    public InterfaceC583500Mnp LIZIZ;

    @Override // X.InterfaceC584730Mpo
    public final void LIZ(final String eventName, Map<String, ? extends Object> params, boolean z) {
        String str;
        Map<String, Object> mapK0;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll((Map) this.LIZ.getValue());
        linkedHashMap.putAll(params);
        if (z) {
            Object obj = params.get("btm");
            if ((obj instanceof String) && (str = (String) obj) != null && str.length() != 0) {
                if (this.LIZIZ == null) {
                    this.LIZIZ = C585360Mqp.LIZLLL();
                }
                InterfaceC583500Mnp interfaceC583500Mnp = this.LIZIZ;
                if (interfaceC583500Mnp != null && (mapK0 = interfaceC583500Mnp.k0(params, false)) != null) {
                    linkedHashMap.putAll(mapK0);
                }
            }
        }
        Single.fromCallable(new Callable() { // from class: X.01ap
            @Override // java.util.concurrent.Callable
            public final Object call() {
                try {
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3(eventName, new JSONObject(linkedHashMap), "com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.event.EventActionImpl", "com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.event.EventActionImpl$doEventAction$2", "call", "()V", "0");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.cat1.ev.EventActionImpl$doEventAction$2", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(th);
                }
                return Unit.INSTANCE;
            }
        }).subscribeOn(Schedulers.io()).subscribe();
    }
}
