package com.ss.android.ugc.aweme.ad.feed.summercharge;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

/* loaded from: classes40.dex */
public interface IAdSummerChargeService {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<IAdSummerChargeService> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(156));
    }

    void LIZ(Aweme aweme, String str);

    void LIZIZ(Context context, Aweme aweme, int i);
}
