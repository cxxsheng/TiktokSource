package com.bytedance.squirtle.security.network;

import X.C01UJ;
import X.C1239070iEw;
import X.C5633021k;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.classify.KeyPathClassifier;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class KeyPathClassifierHolder {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((KeyPathClassifierHolder$classifier$2) new Function0<KeyPathClassifier>() { // from class: com.bytedance.squirtle.security.network.KeyPathClassifierHolder$classifier$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ KeyPathClassifier invoke() {
            return new KeyPathClassifier(CollectionsKt__CollectionsKt.listOf((Object[]) new C01UJ[]{new C01UJ(1, (AnonymousClass1) new Function1<String, Pair>() { // from class: com.bytedance.squirtle.security.network.KeyPathClassifierHolder$classifier$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Pair invoke(String str) {
                    Lazy lazy = KeyPathClassifierHolder.LIZ;
                    return new Pair(Float.valueOf(KeyPathClassifierHolder.LIZIZ.invoke(str, (KeyPathClassifierHolder$classifier$2$1$confidence$1) new Function0<String>() { // from class: com.bytedance.squirtle.security.network.KeyPathClassifierHolder$classifier$2$1$confidence$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ String invoke() {
                            String strLIZLLL = C1239070iEw.LIZLLL("#local_did#", "");
                            if (StringsKt__StringsKt.isBlank(strLIZLLL)) {
                                return null;
                            }
                            return strLIZLLL;
                        }
                    }).floatValue()), null);
                }
            }), new C01UJ(0, (AnonymousClass2) new Function1<String, Pair>() { // from class: com.bytedance.squirtle.security.network.KeyPathClassifierHolder$classifier$2.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Pair invoke(String str) {
                    Lazy lazy = KeyPathClassifierHolder.LIZ;
                    return new Pair(Float.valueOf(KeyPathClassifierHolder.LIZIZ.invoke(str, (KeyPathClassifierHolder$classifier$2$2$confidence$1) new Function0<String>() { // from class: com.bytedance.squirtle.security.network.KeyPathClassifierHolder$classifier$2$2$confidence$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ String invoke() {
                            String strLIZLLL = C1239070iEw.LIZLLL("#local_uid#", "");
                            if (Intrinsics.areEqual(strLIZLLL, "0") || StringsKt__StringsKt.isBlank(strLIZLLL)) {
                                return null;
                            }
                            return strLIZLLL;
                        }
                    }).floatValue()), null);
                }
            }), new C01UJ(2, (AnonymousClass3) new Function1<String, Pair>() { // from class: com.bytedance.squirtle.security.network.KeyPathClassifierHolder$classifier$2.3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Pair invoke(String str) {
                    Lazy lazy = KeyPathClassifierHolder.LIZ;
                    return new Pair(Float.valueOf(KeyPathClassifierHolder.LIZIZ.invoke(str, (KeyPathClassifierHolder$classifier$2$3$confidence$1) new Function0<String>() { // from class: com.bytedance.squirtle.security.network.KeyPathClassifierHolder$classifier$2$3$confidence$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ String invoke() {
                            String strLIZLLL = C1239070iEw.LIZLLL("#local_session_id#", "");
                            if (StringsKt__StringsKt.isBlank(strLIZLLL)) {
                                return null;
                            }
                            return strLIZLLL;
                        }
                    }).floatValue()), null);
                }
            }), new C01UJ(3, (AnonymousClass4) new Function1<String, Pair>() { // from class: com.bytedance.squirtle.security.network.KeyPathClassifierHolder$classifier$2.4
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Pair invoke(String str) {
                    float f;
                    String str2 = str;
                    if (!StringsKt__StringsJVMKt.startsWith(str2, "http://", true) && !StringsKt__StringsJVMKt.startsWith(str2, "https://", true) && !StringsKt__StringsJVMKt.startsWith$default(str2, "/", false, 2, null)) {
                        f = -404.0f;
                    } else {
                        f = 0.8f;
                    }
                    return new Pair(Float.valueOf(f), null);
                }
            }), new C01UJ(5, (AnonymousClass5) new Function1<String, Pair<? extends Float, ? extends Object>>() { // from class: com.bytedance.squirtle.security.network.KeyPathClassifierHolder$classifier$2.5
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Pair<? extends Float, ? extends Object> invoke(String str) {
                    Object objCreateFailure;
                    try {
                        objCreateFailure = C5633021k.LIZ(str).LJFF();
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.n.KeyPathClassifierHolder$classifier$2$5", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    Uri uri = (Uri) objCreateFailure;
                    if (uri != null && uri.getScheme() != null && uri.getHost() != null) {
                        return new Pair<>(Float.valueOf(0.8f), uri);
                    }
                    return new Pair<>(Float.valueOf(-404.0f), null);
                }
            })}));
        }
    });
    public static final Function2<String, Function0<String>, Float> LIZIZ = (KeyPathClassifierHolder$containsCurry$1) new Function2<String, Function0<? extends String>, Float>() { // from class: com.bytedance.squirtle.security.network.KeyPathClassifierHolder$containsCurry$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Float invoke(String str, Function0<? extends String> function0) {
            String str2 = str;
            String strInvoke = function0.invoke();
            float f = -404.0f;
            if (strInvoke != null && StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) strInvoke, false, 2, (Object) null)) {
                f = 0.8f;
            }
            return Float.valueOf(f);
        }
    };
}
