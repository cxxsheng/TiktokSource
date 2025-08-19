package com.bytedance.android.shopping.mall.homepage.pagecard.monitor;

import X.C0N3M;
import X.C0N86;
import X.C5643021u;
import X.C595080NFn;
import android.app.Activity;
import android.app.Application;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS133S1200000_1;
import kotlin.jvm.internal.ALambdaS190S1100000_14;
import kotlin.jvm.internal.ALambdaS20S1210000_14;
import kotlin.jvm.internal.ALambdaS288S0300000_14;
import kotlin.jvm.internal.ALambdaS38S2200000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class MallDeliveryMonitor implements C0N86 {
    public final Map<String, Map<String, Object>> LIZ = new LinkedHashMap();
    public final Map<String, Map<String, Object>> LIZIZ = new LinkedHashMap();
    public final Map<String, Set<String>> LIZJ = new LinkedHashMap();
    public final Map<String, Integer> LIZLLL = new LinkedHashMap();

    @Override // X.C0N86
    public final Map<String, Object> LIZLLL(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return (Map) ((LinkedHashMap) this.LIZIZ).get(uuid);
    }

    @Override // X.C0N86
    public final void LJ(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.LIZLLL.put(uuid, 1);
    }

    public final void LJI(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C5643021u.LIZIZ(new ALambdaS190S1100000_14(this, uuid, 24));
    }

    public final void LJIIIIZZ(C595080NFn params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C5643021u.LIZIZ(new ALambdaS539S0200000_14(params, this, 77));
    }

    public final class MallDeliveryLifecycleCallback implements Application.ActivityLifecycleCallbacks {
        public final String a;
        public Integer b;
        public boolean c;
        public final MallDeliveryMonitor$MallDeliveryLifecycleCallback$unregisterRunnable$1 d;
        public final /* synthetic */ MallDeliveryMonitor e;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Integer num = this.b;
            int iHashCode = activity.hashCode();
            if (num != null && num.intValue() == iHashCode) {
                this.d.run();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Integer num = this.b;
            int iHashCode = activity.hashCode();
            if (num != null && num.intValue() == iHashCode) {
                C5643021u.LIZIZ(new ALambdaS288S0300000_14(this.e, this, activity, 23));
            }
        }

        public MallDeliveryLifecycleCallback(MallDeliveryMonitor mallDeliveryMonitor, String uuid) {
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            this.e = mallDeliveryMonitor;
            this.a = uuid;
            MallDeliveryMonitor$MallDeliveryLifecycleCallback$unregisterRunnable$1 mallDeliveryMonitor$MallDeliveryLifecycleCallback$unregisterRunnable$1 = new MallDeliveryMonitor$MallDeliveryLifecycleCallback$unregisterRunnable$1(this);
            this.d = mallDeliveryMonitor$MallDeliveryLifecycleCallback$unregisterRunnable$1;
            C0N3M.LIZIZ().postDelayed(mallDeliveryMonitor$MallDeliveryLifecycleCallback$unregisterRunnable$1, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (this.b == null) {
                this.b = Integer.valueOf(activity.hashCode());
            }
        }
    }

    @Override // X.C0N86
    public final void LIZ(String uuid, Map<String, ? extends Object> lynxRecord) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(lynxRecord, "lynxRecord");
        C5643021u.LIZIZ(new ALambdaS133S1200000_1(this, (MallDeliveryMonitor) uuid, (String) lynxRecord, (Map<String, ? extends Object>) 1));
    }

    @Override // X.C0N86
    public final void LIZJ(String uuid, Map actionParams) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(actionParams, "actionParams");
        C5643021u.LIZIZ(new ALambdaS38S2200000_14(this, (MallDeliveryMonitor) uuid, "tti", (String) actionParams, (Map<String, ? extends Object>) 4));
    }

    public final void LJIIIZ(String uuid, Map<String, ? extends Object> record) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(record, "record");
        C5643021u.LIZIZ(new ALambdaS133S1200000_1((Map) record, (Map<String, ? extends Object>) this, (MallDeliveryMonitor) uuid, (String) 2));
    }

    public final void LJFF(String uuid, String timing) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(timing, "timing");
        Map map = (Map) ((LinkedHashMap) this.LIZIZ).get(uuid);
        if (map != null) {
            map.put(timing, Long.valueOf(System.currentTimeMillis()));
        }
        if (Intrinsics.areEqual(timing, "mall_enter_time")) {
            LJIIIIZZ(new C595080NFn("mall_enter", uuid));
        }
    }

    @Override // X.C0N86
    public final void LIZIZ(String uuid, Map map, boolean z) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C5643021u.LIZIZ(new ALambdaS20S1210000_14(this, (MallDeliveryMonitor) uuid, (String) z, (boolean) map, (Map<String, ? extends Object>) 1));
    }

    public final void LJII(final String uuid, final Uri uri, final int i, final int i2, final long j) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(uri, "uri");
        C5643021u.LIZIZ(new Function0<Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.pagecard.monitor.MallDeliveryMonitor$onStartMonitor$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                Unit unit;
                String queryParameter;
                String queryParameter2;
                String queryParameter3;
                String queryParameter4;
                String str;
                Set<String> queryParameterNames;
                MallDeliveryMonitor mallDeliveryMonitor = this.this$0;
                Iterator it = ((LinkedHashMap) mallDeliveryMonitor.LIZJ).entrySet().iterator();
                while (true) {
                    unit = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!((Set) entry.getValue()).contains("delivery_end")) {
                        JSONObject jSONObject = new JSONObject();
                        C5643021u.LIZIZ(new ALambdaS38S2200000_14(jSONObject, (String) entry.getKey(), (String) null, mallDeliveryMonitor, 3));
                        C5643021u.LIZIZ(new ALambdaS20S1210000_14(mallDeliveryMonitor, (String) entry.getKey(), jSONObject, false, 0));
                    }
                }
                ((LinkedHashMap) this.this$0.LIZ).clear();
                ((LinkedHashMap) this.this$0.LIZIZ).clear();
                ((LinkedHashMap) this.this$0.LIZJ).clear();
                Uri uri2 = uri;
                if (!uri2.isHierarchical()) {
                    uri2 = null;
                }
                Pair[] pairArr = new Pair[9];
                pairArr[0] = TuplesKt.to("delivery_identify_time", Long.valueOf(System.currentTimeMillis()));
                pairArr[1] = TuplesKt.to("delivery_schema", uri.toString());
                pairArr[2] = TuplesKt.to("is_delivery_outer", Integer.valueOf(i));
                pairArr[3] = TuplesKt.to("launch_type", Integer.valueOf(i2));
                pairArr[4] = TuplesKt.to("app_launch_start_time", Long.valueOf(j));
                if (uri2 != null) {
                    queryParameter = uri2.getQueryParameter("enter_from");
                } else {
                    queryParameter = null;
                }
                if (queryParameter == null) {
                    queryParameter = "";
                }
                pairArr[5] = TuplesKt.to("enter_from", queryParameter);
                if (uri2 == null || (queryParameter2 = uri2.getQueryParameter("delivery_type")) == null) {
                    queryParameter2 = "";
                }
                pairArr[6] = TuplesKt.to("delivery_type", queryParameter2);
                if (uri2 == null || (queryParameter3 = uri2.getQueryParameter("delivery_value")) == null) {
                    queryParameter3 = "";
                }
                pairArr[7] = TuplesKt.to("delivery_value", queryParameter3);
                if (uri2 == null || (queryParameter4 = uri2.getQueryParameter("delivery_channel_tag")) == null) {
                    queryParameter4 = "";
                }
                pairArr[8] = TuplesKt.to("delivery_channel_tag", queryParameter4);
                Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                if (uri2 != null && (queryParameterNames = uri2.getQueryParameterNames()) != null) {
                    for (String str2 : queryParameterNames) {
                        String queryParameter5 = uri2.getQueryParameter(str2);
                        if (queryParameter5 == null) {
                            queryParameter5 = "";
                        }
                        mapMutableMapOf.put(str2, queryParameter5);
                    }
                }
                try {
                    Object obj = mapMutableMapOf.get("delivery_start_time");
                    if ((obj instanceof String) && (str = (String) obj) != null) {
                        mapMutableMapOf.put("delivery_start_time", Long.valueOf(Long.parseLong(str)));
                        unit = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.pag1.mon.MallDeliveryMonitor$onStartMonitor$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                this.this$0.LIZ.put(uuid, mapMutableMapOf);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(mapMutableMapOf);
                this.this$0.LIZIZ.put(uuid, linkedHashMap);
                this.this$0.LJIIIIZZ(new C595080NFn("delivery_identify", uuid));
                return Unit.INSTANCE;
            }
        });
    }
}
