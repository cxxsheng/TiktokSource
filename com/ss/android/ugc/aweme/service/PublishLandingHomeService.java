package com.ss.android.ugc.aweme.service;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes38.dex */
public interface PublishLandingHomeService {
    public static final Companion LIZ = Companion.LIZ;

    /* renamed from: com.ss.android.ugc.aweme.service.PublishLandingHomeService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        static {
            Companion companion = PublishLandingHomeService.LIZ;
        }

        public static PublishLandingHomeService getImpl() {
            PublishLandingHomeService.LIZ.getClass();
            return Companion.LIZ();
        }
    }

    void LIZ();

    void LIZIZ();

    void LIZJ();

    void LIZLLL();

    void LJ();

    void LJFF();

    /* loaded from: classes12.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<PublishLandingHomeService> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(842));

        public static PublishLandingHomeService LIZ() {
            return LIZIZ.getValue();
        }
    }
}
