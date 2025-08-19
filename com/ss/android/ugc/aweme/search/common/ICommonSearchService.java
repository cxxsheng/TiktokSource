package com.ss.android.ugc.aweme.search.common;

import X.C621330OIm;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.router.RouteIntent;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.impl.DownGradeECSearchService;
import com.ss.android.ugc.aweme.search.common.impl.ECSearchInterceptor;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public interface ICommonSearchService {
    public static final Companion LIZ = Companion.LIZ;

    void LIZ(C621330OIm c621330OIm);

    void LIZIZ(String str);

    void LIZJ();

    boolean LIZLLL(Context context, RouteIntent routeIntent);

    ECSearchInterceptor LJ();

    void addFractionListener(Function2<? super String, ? super Float, Unit> function2, Function2<? super String, ? super Integer, Unit> function22, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, Function1<? super String, Unit> function13, Function1<? super String, Unit> function14);

    boolean forbidMallLoadInAbSchema();

    Fragment getABFragment(ECSearchParam eCSearchParam, String str, Fragment fragment, Map<String, ? extends Object> map);

    String getUserId();

    boolean isSearchNewAbSchema(String str);

    boolean onInterceptRoute(Context context, RouteIntent routeIntent);

    ECSearchParam parseSearchParam(String str);

    void removeFractionListener(Function2<? super String, ? super Float, Unit> function2, Function2<? super String, ? super Integer, Unit> function22, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, Function1<? super String, Unit> function13, Function1<? super String, Unit> function14);

    boolean resumeMallAfterFinish();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<DownGradeECSearchService> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(651));

        public static ICommonSearchService LIZ(Companion companion) {
            companion.getClass();
            DownGradeECSearchService defaultValue = LIZIZ.getValue();
            companion.getClass();
            Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
            return (ICommonSearchService) ServiceManagerExt.getOrDefault((Class<DownGradeECSearchService>) ICommonSearchService.class, defaultValue);
        }
    }
}
