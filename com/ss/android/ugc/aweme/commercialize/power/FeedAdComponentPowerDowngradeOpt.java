package com.ss.android.ugc.aweme.commercialize.power;

import X.C490801ot;
import X.C490901ou;
import X.C960540azh;
import X.InterfaceC899403Wr;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("feed_ad_component_power_downgrade_config")
/* loaded from: classes.dex */
public final class FeedAdComponentPowerDowngradeOpt {
    public static int LJ;
    public static C960540azh LJFF;

    @Group(isDefault = true, value = "默认")
    public static final C490801ot LIZ = new C490801ot(false, false, new ArrayList(), new JsonObject());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedAdComponentPowerDowngradeOpt$config$2) new Function0<C490801ot>() { // from class: com.ss.android.ugc.aweme.commercialize.power.FeedAdComponentPowerDowngradeOpt$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C490801ot invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = (C490801ot) ABManager.getInstance().getValueSafely(true, "feed_ad_component_power_downgrade_config", 31744, C490801ot.class, FeedAdComponentPowerDowngradeOpt.LIZ);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.pow.FeedAdComponentPowerDowngradeOpt$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            C490801ot c490801ot = (C490801ot) objCreateFailure;
            if (c490801ot == null) {
                return FeedAdComponentPowerDowngradeOpt.LIZ;
            }
            return c490801ot;
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((FeedAdComponentPowerDowngradeOpt$items$2) new Function0<List<C490901ou>>() { // from class: com.ss.android.ugc.aweme.commercialize.power.FeedAdComponentPowerDowngradeOpt$items$2
        /* JADX WARN: Removed duplicated region for block: B:17:0x007c  */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* bridge */ /* synthetic */ java.util.List<X.C490901ou> invoke() {
            /*
                r7 = this;
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>()
                kotlin.Lazy r0 = com.ss.android.ugc.aweme.commercialize.power.FeedAdComponentPowerDowngradeOpt.LIZIZ
                java.lang.Object r0 = r0.getValue()
                X.01ot r0 = (X.C490801ot) r0
                com.google.gson.JsonObject r0 = r0.LIZIZ()
                java.util.Set r1 = r0.entrySet()
                java.lang.String r0 = "entrySet(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                java.util.Iterator r6 = r1.iterator()
            L1e:
                boolean r0 = r6.hasNext()
                if (r0 == 0) goto L80
                java.lang.Object r2 = r6.next()
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                java.lang.Object r1 = r2.getValue()
                boolean r0 = r1 instanceof com.google.gson.JsonObject
                if (r0 == 0) goto L7e
                com.google.gson.JsonObject r1 = (com.google.gson.JsonObject) r1
            L34:
                if (r1 == 0) goto L7c
                java.lang.String r0 = "enable"
                com.google.gson.JsonElement r0 = r1.get(r0)
                if (r0 == 0) goto L7c
                boolean r1 = r0.getAsBoolean()
                r0 = 1
                if (r1 != r0) goto L7c
            L45:
                if (r0 == 0) goto L1e
                java.lang.Object r0 = r2.getValue()     // Catch: java.lang.Throwable -> L68
                com.google.gson.JsonElement r0 = (com.google.gson.JsonElement) r0     // Catch: java.lang.Throwable -> L68
                java.lang.String r1 = r0.toString()     // Catch: java.lang.Throwable -> L68
                java.lang.Class<X.01ou> r0 = X.C490901ou.class
                java.lang.Object r1 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Throwable -> L68
                java.lang.String r0 = "fromJson(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L68
                boolean r0 = r5.add(r1)     // Catch: java.lang.Throwable -> L68
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L68
                kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L68
                goto L1e
            L68:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.com1.pow.FeedAdComponentPowerDowngradeOpt$items$2"
                java.lang.String r2 = "inv1"
                java.lang.String r1 = "java/lang/Throwable"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
                kotlin.Result.m1866constructorimpl(r0)
                goto L1e
            L7c:
                r0 = 0
                goto L45
            L7e:
                r1 = 0
                goto L34
            L80:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.power.FeedAdComponentPowerDowngradeOpt$items$2.invoke():java.lang.Object");
        }
    });
    public static final List<InterfaceC899403Wr> LIZLLL = new ArrayList();
    public static final ConcurrentHashMap<Long, CopyOnWriteArrayList<String>> LJI = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Long, CopyOnWriteArrayList<String>> LJII = new ConcurrentHashMap<>();

    @JvmStatic
    public static final boolean LIZ() {
        return ((C490801ot) LIZIZ.getValue()).LIZJ();
    }

    @JvmStatic
    public static final boolean LIZIZ(Aweme aweme, String component) {
        Object next;
        boolean zLIZJ;
        boolean zLIZLLL;
        Intrinsics.checkNotNullParameter(component, "component");
        if (!LIZ() || aweme == null) {
            return false;
        }
        Iterator it = ((List) LIZJ.getValue()).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C490901ou c490901ou = (C490901ou) next;
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.pricingType == 2) {
                    zLIZJ = c490901ou.LIZJ();
                } else {
                    zLIZJ = true;
                }
                if (AwemeAdRankUtilsKt.LIZIZ(aweme)) {
                    zLIZLLL = c490901ou.LIZLLL();
                } else {
                    zLIZLLL = true;
                }
                if (c490901ou.LIZIZ() && zLIZJ && zLIZLLL && c490901ou.LIZ().contains(component)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C490901ou c490901ou2 = (C490901ou) next;
        if (c490901ou2 == null || LJ <= 0 || c490901ou2.LJ() > LJ) {
            return false;
        }
        return true;
    }
}
