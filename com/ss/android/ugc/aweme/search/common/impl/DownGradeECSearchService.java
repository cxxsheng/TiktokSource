package com.ss.android.ugc.aweme.search.common.impl;

import X.C621330OIm;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.router.RouteIntent;
import com.ss.android.ugc.aweme.search.common.ICommonSearchService;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class DownGradeECSearchService implements ICommonSearchService {
    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final void LIZ(C621330OIm holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final void LIZIZ(String str) {
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final boolean LIZLLL(Context context, RouteIntent routeIntent) {
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final void addFractionListener(Function2<? super String, ? super Float, Unit> listener, Function2<? super String, ? super Integer, Unit> function2, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, Function1<? super String, Unit> function13, Function1<? super String, Unit> function14) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final boolean forbidMallLoadInAbSchema() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final String getUserId() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final boolean isSearchNewAbSchema(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final void removeFractionListener(Function2<? super String, ? super Float, Unit> listener, Function2<? super String, ? super Integer, Unit> function2, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, Function1<? super String, Unit> function13, Function1<? super String, Unit> function14) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final boolean resumeMallAfterFinish() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final ECSearchInterceptor LJ() {
        return new ECSearchInterceptor();
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final ECSearchParam parseSearchParam(String param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return new ECSearchParam.Builder().build();
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchService
    public final Fragment getABFragment(ECSearchParam params, String schema, Fragment mallFragment, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(mallFragment, "mallFragment");
        return new Fragment();
    }
}
