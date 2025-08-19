package com.ss.ugc.android.cachalot.api;

import X.InterfaceC898080Z4x;
import com.google.gson.Gson;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

/* loaded from: classes20.dex */
public interface ICachalotInner {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<CachalotInnerDefault> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(1013));
    }

    InterfaceC898080Z4x LIZ(FeedModel feedModel);

    Gson getGson();
}
