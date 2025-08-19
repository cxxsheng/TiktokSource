package com.bytedance.kmp.live.service;

import X.C969060bDR;
import X.C969080bDT;
import X.C969090bDU;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.live.klivedataflow.KLiveDataFlow;
import com.bytedance.kmp.live.service.model.KmpFollowPair;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS74S1000000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.json.Json;

/* loaded from: classes17.dex */
public final class LiveKmpFollowService {
    public static final KLiveDataFlow<KmpFollowPair> LIZ;
    public static final KLiveDataFlow<KmpFollowPair> LIZIZ;

    static {
        String simpleName = Reflection.getOrCreateKotlinClass(KmpFollowPair.class).getSimpleName();
        String str = "";
        if (simpleName == null) {
            simpleName = "";
        }
        LIZ = new KLiveDataFlow<>(null, simpleName, new Function1<KmpFollowPair, String>() { // from class: X.0b3I
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final String invoke(KmpFollowPair kmpFollowPair) {
                String str2;
                String string = null;
                if (kmpFollowPair != null) {
                    try {
                        Json.Default r1 = Json.Default;
                        if (!(kmpFollowPair instanceof KmpFollowPair)) {
                            kmpFollowPair = null;
                        }
                        r1.getSerializersModule();
                        string = r1.encodeToJsonElement(BuiltinSerializersKt.getNullable(KmpFollowPair.Companion.serializer()), kmpFollowPair).toString();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.km.l.se.LiveKmpFollowService$special$$inlined$kLiveDataFlow$default$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        str2 = objCreateFailure;
                    }
                }
                Result.m1866constructorimpl(string);
                str2 = string;
                if (Result.m1869exceptionOrNullimpl(str2) != null) {
                    return "";
                }
                return str2;
            }
        }, new Function1<String, KmpFollowPair>() { // from class: X.0b3K
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final KmpFollowPair invoke(String str2) {
                KmpFollowPair kmpFollowPair;
                Object objDecodeFromString;
                String str3 = str2;
                if (str3 == null) {
                    objDecodeFromString = null;
                } else {
                    try {
                        Json.Default r1 = Json.Default;
                        r1.getSerializersModule();
                        objDecodeFromString = r1.decodeFromString(KmpFollowPair.Companion.serializer(), str3);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.km.l.se.LiveKmpFollowService$special$$inlined$kLiveDataFlow$default$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        kmpFollowPair = objCreateFailure;
                    }
                }
                Result.m1866constructorimpl(objDecodeFromString);
                kmpFollowPair = objDecodeFromString;
                if (Result.m1869exceptionOrNullimpl(kmpFollowPair) != null) {
                    return null;
                }
                return kmpFollowPair;
            }
        });
        String simpleName2 = Reflection.getOrCreateKotlinClass(KmpFollowPair.class).getSimpleName();
        if (simpleName2 != null) {
            str = simpleName2;
        }
        LIZIZ = new KLiveDataFlow<>(null, str, new Function1<KmpFollowPair, String>() { // from class: X.0b3J
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final String invoke(KmpFollowPair kmpFollowPair) {
                String str2;
                String string = null;
                if (kmpFollowPair != null) {
                    try {
                        Json.Default r1 = Json.Default;
                        if (!(kmpFollowPair instanceof KmpFollowPair)) {
                            kmpFollowPair = null;
                        }
                        r1.getSerializersModule();
                        string = r1.encodeToJsonElement(BuiltinSerializersKt.getNullable(KmpFollowPair.Companion.serializer()), kmpFollowPair).toString();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.km.l.se.LiveKmpFollowService$special$$inlined$kLiveDataFlow$default$3", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        str2 = objCreateFailure;
                    }
                }
                Result.m1866constructorimpl(string);
                str2 = string;
                if (Result.m1869exceptionOrNullimpl(str2) != null) {
                    return "";
                }
                return str2;
            }
        }, new Function1<String, KmpFollowPair>() { // from class: X.0b3L
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final KmpFollowPair invoke(String str2) {
                KmpFollowPair kmpFollowPair;
                Object objDecodeFromString;
                String str3 = str2;
                if (str3 == null) {
                    objDecodeFromString = null;
                } else {
                    try {
                        Json.Default r1 = Json.Default;
                        r1.getSerializersModule();
                        objDecodeFromString = r1.decodeFromString(KmpFollowPair.Companion.serializer(), str3);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.km.l.se.LiveKmpFollowService$special$$inlined$kLiveDataFlow$default$4", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        kmpFollowPair = objCreateFailure;
                    }
                }
                Result.m1866constructorimpl(objDecodeFromString);
                kmpFollowPair = objDecodeFromString;
                if (Result.m1869exceptionOrNullimpl(kmpFollowPair) != null) {
                    return null;
                }
                return kmpFollowPair;
            }
        });
    }

    public static void LIZ(int i, Boolean bool, String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        KmpFollowPair kmpFollowPair = new KmpFollowPair();
        kmpFollowPair.LIZ = userId;
        kmpFollowPair.LIZIZ = i;
        LIZ.LIZLLL(kmpFollowPair);
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            LIZIZ.LIZLLL(kmpFollowPair);
        }
    }

    public static void LIZIZ(String uid, C969060bDR owner, Function1 change) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(change, "change");
        KLiveDataFlow<KmpFollowPair> kLiveDataFlow = LIZ;
        ALambdaS907S0100000_23 aLambdaS907S0100000_23 = new ALambdaS907S0100000_23(change, (Function1<Object, ? extends Object>) 24);
        Boolean bool = Boolean.FALSE;
        kLiveDataFlow.getClass();
        System.out.println((Object) "xjm_bugobserve observe");
        String hashCode = String.valueOf(aLambdaS907S0100000_23.hashCode());
        Intrinsics.checkNotNullParameter(hashCode, "hashCode");
        System.out.println((Object) "xjm_bugremoveObservers removeObserver removeObserverByHashCode ");
        int size = ((ArrayList) kLiveDataFlow.LIZIZ).size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                C969090bDU c969090bDU = (C969090bDU) ((ArrayList) kLiveDataFlow.LIZIZ).get(size);
                if (Intrinsics.areEqual(c969090bDU.LIZ, hashCode)) {
                    c969090bDU.LIZ();
                    ((ArrayList) kLiveDataFlow.LIZIZ).remove(size);
                }
                if (i < 0) {
                    break;
                } else {
                    size = i;
                }
            }
        }
        C969090bDU<KmpFollowPair> c969090bDULIZIZ = kLiveDataFlow.LIZIZ(owner, new C969080bDT(aLambdaS907S0100000_23), bool);
        ALambdaS74S1000000_23 aLambdaS74S1000000_23 = new ALambdaS74S1000000_23(uid, 3);
        Intrinsics.checkNotNullParameter(c969090bDULIZIZ, "<this>");
        c969090bDULIZIZ.LJ = aLambdaS74S1000000_23;
    }
}
