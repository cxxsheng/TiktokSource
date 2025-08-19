package com.ss.android.ugc.aweme.location.permission.guide;

import X.C1439990nT0;
import com.ss.android.ugc.aweme.location.permission.guide.BlackListSetting;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;

/* loaded from: classes25.dex */
public final class BlackListManager {
    public static final C1439990nT0 LIZ = new C1439990nT0();
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(471));
        LIZIZ = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(473));
        LIZJ = lazy2;
        Lazy lazy3 = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(472));
        LIZLLL = lazy3;
        Lazy lazy4 = BlackListSetting.LIZIZ;
        List<String> brandList = ((BlackListSetting.BlackList) lazy4.getValue()).getBrandList();
        if (brandList != null) {
            ((Set) lazy.getValue()).addAll(brandList);
        }
        List<String> systemList = ((BlackListSetting.BlackList) lazy4.getValue()).getSystemList();
        if (systemList != null) {
            ((Set) lazy2.getValue()).addAll(systemList);
        }
        List<String> modelList = ((BlackListSetting.BlackList) lazy4.getValue()).getModelList();
        if (modelList != null) {
            ((Set) lazy3.getValue()).addAll(modelList);
        }
    }
}
