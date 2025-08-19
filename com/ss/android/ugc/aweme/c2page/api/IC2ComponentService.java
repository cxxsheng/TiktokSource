package com.ss.android.ugc.aweme.c2page.api;

import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.CommonParamComponent;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.FeatureUploadComponent;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.SlideOptComponent;
import com.ss.android.ugc.aweme.c2page.impl.trait.component.p019new.FeedTraitComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes42.dex */
public interface IC2ComponentService {
    public static final Companion LIZ = Companion.LIZ;

    FeatureUploadComponent LIZ();

    CommonParamComponent LIZIZ();

    SlideOptComponent LIZJ(String str);

    FeedTraitComponent LIZLLL();

    /* loaded from: classes12.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<IC2ComponentService> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(129));

        public static IC2ComponentService LIZ() {
            return LIZIZ.getValue();
        }
    }
}
