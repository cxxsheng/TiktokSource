package com.ss.android.ugc.aweme.ml.feature.producer.memory;

import X.AnonymousClass1356;
import X.C1268490j0O;
import Y.AConsumerS127S0100000_40;
import com.bytedance.ies.abmock.ABManager;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class JavaMemoryLevelSignal {
    public static boolean LIZIZ;
    public static final CompositeDisposable LIZ = new CompositeDisposable();
    public static String LIZJ = "DEFAULT";

    public static int LIZ() {
        if (!LIZIZ) {
            LIZIZ();
            LIZIZ = true;
        }
        String str = LIZJ;
        switch (str.hashCode()) {
            case -2024701067:
                if (!str.equals("MEDIUM")) {
                    return -1;
                }
                return 2;
            case -587302772:
                if (!str.equals("EXTREME")) {
                    return -1;
                }
                return 4;
            case 75572:
                if (str.equals("LOW")) {
                    return 1;
                }
                return -1;
            case 2217378:
                if (!str.equals("HIGH")) {
                    return -1;
                }
                return 3;
            default:
                return -1;
        }
    }

    public static void LIZIZ() {
        JSONObject pitayaBusinessConfig;
        if (!LIZIZ) {
            if (!AnonymousClass1356.LIZJ) {
                ABManager aBManager = ABManager.getInstance();
                JavaMemorySignalConfig javaMemorySignalConfig = AnonymousClass1356.LIZ;
                JavaMemorySignalConfig javaMemorySignalConfig2 = (JavaMemorySignalConfig) aBManager.getValueSafely(true, "java_memory_signal_listener_experiment", 31744, JavaMemorySignalConfig.class, javaMemorySignalConfig);
                if (javaMemorySignalConfig2 != null) {
                    javaMemorySignalConfig = javaMemorySignalConfig2;
                }
                AnonymousClass1356.LIZIZ = javaMemorySignalConfig;
                if (javaMemorySignalConfig != null && (pitayaBusinessConfig = javaMemorySignalConfig.getPitayaBusinessConfig()) != null) {
                    AnonymousClass1356.LIZLLL = new HashSet<>();
                    Iterator<String> itKeys = pitayaBusinessConfig.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        HashSet<String> hashSet = AnonymousClass1356.LIZLLL;
                        if (hashSet != null) {
                            hashSet.add(next);
                        }
                    }
                }
                AnonymousClass1356.LIZJ = true;
            }
            JavaMemorySignalConfig javaMemorySignalConfig3 = AnonymousClass1356.LIZIZ;
            if (javaMemorySignalConfig3 != null && javaMemorySignalConfig3.getEnable()) {
                CompositeDisposable compositeDisposable = LIZ;
                C1268490j0O.LIZ.getClass();
                compositeDisposable.add(C1268490j0O.LIZIZ.LJI(CollectionsKt__CollectionsJVMKt.listOf("on_java_memory_level")).subscribe(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(82), 60)));
            }
            LIZIZ = true;
        }
    }
}
