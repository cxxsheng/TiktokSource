package com.ss.android.ugc.aweme.feed.feature;

import X.C00CB;
import X.C02FP;
import X.C02HS;
import X.C02HT;
import X.C030C;
import X.InterfaceC803402yD;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.experiment.FeedSingleFeatureReportConfig;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class SingleFeatureCenter {
    public static final SingleFeatureCenter LIZ = new SingleFeatureCenter();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(323));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((SingleFeatureCenter$repoSettings$2) new Function0<Map<String, ? extends Function1<? super C02FP, ? extends Set<? extends String>>>>() { // from class: com.ss.android.ugc.aweme.feed.feature.SingleFeatureCenter$repoSettings$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends Function1<? super C02FP, ? extends Set<? extends String>>> invoke() {
            return MapsKt__MapsKt.mapOf(TuplesKt.to("recommend_api", (AnonymousClass1) new Function1<C02FP, Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.feed.feature.SingleFeatureCenter$repoSettings$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Set<? extends String> invoke(C02FP c02fp) {
                    Integer num;
                    C02FP c02fp2 = c02fp;
                    C02HT c02ht = FeedSingleFeatureReportConfig.LIZ;
                    if (c02fp2 != null && (num = c02fp2.LIZ) != null && num.intValue() == 1) {
                        return (Set) FeedSingleFeatureReportConfig.LIZLLL.getValue();
                    }
                    return (Set) FeedSingleFeatureReportConfig.LIZJ.getValue();
                }
            }), TuplesKt.to("comment_api", (AnonymousClass2) new Function1<C02FP, Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.feed.feature.SingleFeatureCenter$repoSettings$2.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Set<? extends String> invoke(C02FP c02fp) {
                    String[] strArr = C02HS.LIZ;
                    return ArraysKt___ArraysKt.toSet(C02HS.LIZ);
                }
            }), TuplesKt.to("live_api", (AnonymousClass3) new Function1<C02FP, Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.feed.feature.SingleFeatureCenter$repoSettings$2.3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Set<? extends String> invoke(C02FP c02fp) {
                    String[] strArr = C00CB.LIZ;
                    return ArraysKt___ArraysKt.toSet(C00CB.LIZ);
                }
            }));
        }
    });

    public final void LIZ(String name, InterfaceC803402yD provider) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (!StringsKt__StringsKt.isBlank(name)) {
            ((Map) LIZIZ.getValue()).put(name, provider);
        }
        C030C.LIZ.LIZ(name, provider);
    }

    public final JSONObject LIZIZ(String repoName, C02FP c02fp) {
        Set set;
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        Function1 function1 = (Function1) ((Map) LIZJ.getValue()).get(repoName);
        if (function1 != null) {
            set = (Set) function1.invoke(c02fp);
        } else {
            set = null;
        }
        return LIZJ(set, c02fp);
    }

    public static JSONObject LIZJ(Set set, C02FP c02fp) {
        boolean z;
        Object objLIZ;
        if (set != null && !set.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            InterfaceC803402yD interfaceC803402yD = (InterfaceC803402yD) ((Map) LIZIZ.getValue()).get(str);
            if (interfaceC803402yD != null) {
                try {
                    objLIZ = interfaceC803402yD.LIZ(str, c02fp);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.fea.sin21", "gfea1bnase", "java/lang/Throwable", ProfileManager.VERSION);
                    objLIZ = null;
                }
                if (objLIZ != null && (!(objLIZ instanceof String) || !StringsKt__StringsKt.isBlank((CharSequence) objLIZ))) {
                    jSONObject.put(str, objLIZ);
                }
            }
        }
        return jSONObject;
    }
}
