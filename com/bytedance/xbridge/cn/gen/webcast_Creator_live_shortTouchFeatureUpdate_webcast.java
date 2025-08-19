package com.bytedance.xbridge.cn.gen;

import X.AbstractC1429360nBr;
import X.C0Q01;
import X.C646240PGh;
import com.bytedance.android.annie.xbridge.mix.JSB2ConvertUtilsKt;
import com.bytedance.android.live.browser.UtilsKt;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.internal.LazilyParsedNumber;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class webcast_Creator_live_shortTouchFeatureUpdate_webcast {
    public static AbstractC1429360nBr create(ContextProviderFactory contextProviderFactory) {
        return JSB2ConvertUtilsKt.getStatefulMethodV2(new C0Q01<C646240PGh, Object>() { // from class: X.0PGg
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
            public final void invoke(Object obj, CallContext context) {
                String string;
                final Map mapEmptyMap;
                Unit unit;
                C646240PGh params = (C646240PGh) obj;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context, "context");
                try {
                    JsonObject jsonObjectLIZ = params.LIZ();
                    if (jsonObjectLIZ == null || (string = jsonObjectLIZ.toString()) == null) {
                        string = "";
                    }
                    ALogger.i("HOT_PACKAGE_TERM", "LiveShortTouchFeatureUpdateMethod params ".concat(string));
                    JsonObject jsonObjectLIZ2 = params.LIZ();
                    if (jsonObjectLIZ2 != null) {
                        mapEmptyMap = UtilsKt.LIZLLL(jsonObjectLIZ2);
                    } else {
                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    ALogger.d("HOT_PACKAGE_TERM", new InterfaceC212618182j() { // from class: X.06kz
                        @Override // X.InterfaceC212618182j
                        public final String generate() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("JSB 发送 ");
                            sb.append(mapEmptyMap);
                            return StringBuilderCache.release(sb);
                        }
                    });
                    HashMap map = new HashMap();
                    if (mapEmptyMap != null) {
                        try {
                            for (Map.Entry entry : mapEmptyMap.entrySet()) {
                                Object value = entry.getValue();
                                if (value != null) {
                                    if (value instanceof LazilyParsedNumber) {
                                        map.put(entry.getKey(), Long.valueOf(((LazilyParsedNumber) value).longValue()));
                                        ALogger.d("HOT_PACKAGE_TERM", "存在类型非Int类型的数据 key = " + ((String) entry.getKey()) + "   value = " + value);
                                    } else {
                                        map.put(entry.getKey(), value);
                                    }
                                }
                            }
                            unit = Unit.INSTANCE;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.new.liv336", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    } else {
                        unit = null;
                    }
                    Result.m1866constructorimpl(unit);
                    RxBus.LIZJ().LIZ(new C03U7(map));
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.l.bro1.j.new.liv336", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }
        }, "live.shortTouchFeatureUpdate", contextProviderFactory);
    }
}
