package com.ss.android.ugc.aweme.ad.feed.vibrator;

import X.C21399918iA;
import X.C21400018iB;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes40.dex */
public final class VibrateAdDependManager {
    public static final C21400018iB LIZIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZJ;
    public static final Lazy<VibrateAdDependManager> LIZLLL;
    public final C21399918iA LIZ = new C21399918iA();

    /* JADX WARN: Type inference failed for: r0v2, types: [X.18iB] */
    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(VibrateAdDependManager.class, "maskDepend", "getMaskDepend()Lcom/ss/android/ugc/aweme/ad/feed/vibrator/IVibrateAdDepend;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZJ = new KProperty[]{mutablePropertyReference1Impl};
        LIZIZ = new Object() { // from class: X.18iB
        };
        LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS342S0000000_44.get$arr$(159));
    }
}
