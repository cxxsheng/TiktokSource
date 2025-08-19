package com.bytedance.ies.ugc.aweme.commercialize.splash;

import X.C03HC;
import X.C1270060j2v;
import X.C1673830tYA;
import X.C21337218Vj;
import X.C21337318Vk;
import X.C21337418Vl;
import com.bytedance.ies.ugc.aweme.commercialize.splash.constant.TopViewSlideType;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SplashPublicLifecycleVM {
    public static final Lazy<SplashPublicLifecycleVM> LJFF = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS342S0000000_44.get$arr$(36));
    public final C1673830tYA<C21337218Vj> LIZ = new C1673830tYA<>("onSplashStateChange");
    public final C1673830tYA<C21337418Vl> LIZIZ = new C1673830tYA<>("isTopViewShowing");
    public final C1673830tYA<C21337318Vk> LIZJ = new C1673830tYA<>("isNormalSplashShowing");
    public final BehaviorSubject<TopViewSlideType> LIZLLL;
    public final C1673830tYA<C1270060j2v> LJ;

    @JvmStatic
    public static final SplashPublicLifecycleVM LIZ() {
        return C03HC.LIZ();
    }

    public SplashPublicLifecycleVM() {
        BehaviorSubject<TopViewSlideType> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(TopViewSlideType.DEFAULT);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.LIZLLL = behaviorSubjectCreateDefault;
        this.LJ = new C1673830tYA<>("onSplashAdPicked");
    }
}
