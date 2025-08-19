package com.bytedance.android.shopping.searchsimilar.utils;

import X.C0DO0;
import X.C0DO1;
import X.C0DOI;
import X.C337620D5h;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.ec.core.utils.CheckValidBeforeActivityLauncherHelperKt;
import com.bytedance.android.ec.core.utils.SchemaUtilsKt;
import com.bytedance.android.shopping.searchsimilar.SimilarProductFragment;
import com.bytedance.android.shopping.searchsimilar.model.SimilarProductParam;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SimilarProductHelper {
    public Activity LIZ;
    public String LIZIZ = "";

    public final void LIZ(Context context, Uri uri, boolean z) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (context != null) {
            CheckValidBeforeActivityLauncherHelperKt.tryWaitValidActivityCreated(context, z, null, new ALambdaS891S0100000_7(this, 456), AFLambdaS303S0000000_7.get$arr$(647));
            String strLIZJ = C0DOI.LIZJ("ec_similar_product_page_duration");
            Intrinsics.checkNotNullExpressionValue(strLIZJ, "create(...)");
            this.LIZIZ = strLIZJ;
            C0DOI.LJFF(strLIZJ).LIZ("duration");
            C0DOI.LJFF(this.LIZIZ).LIZ("api_duration");
            Activity activity = this.LIZ;
            if (activity != null) {
                C0DO0 c0do0 = SimilarProductParam.Companion;
                String mCurMonitorName = this.LIZIZ;
                c0do0.getClass();
                Intrinsics.checkNotNullParameter(mCurMonitorName, "mCurMonitorName");
                String queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri, "aweme_id");
                String str = "";
                if (queryParameterSafely == null) {
                    queryParameterSafely = "";
                }
                String queryParameterSafely2 = SchemaUtilsKt.getQueryParameterSafely(uri, "enter_from");
                if (queryParameterSafely2 == null) {
                    queryParameterSafely2 = "";
                }
                String queryParameterSafely3 = SchemaUtilsKt.getQueryParameterSafely(uri, "author_id");
                if (queryParameterSafely3 != null) {
                    str = queryParameterSafely3;
                }
                SimilarProductParam similarProductParam = new SimilarProductParam(queryParameterSafely, queryParameterSafely2, str, Integer.valueOf(C337620D5h.LJIILJJIL(SchemaUtilsKt.getQueryParameterSafely(uri, "total_panel_height"), 0)), mCurMonitorName);
                C0DO1 c0do1 = SimilarProductFragment.Companion;
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
                c0do1.getClass();
                SimilarProductFragment similarProductFragment = new SimilarProductFragment();
                Bundle bundle = new Bundle();
                bundle.putSerializable("param_key", similarProductParam);
                similarProductFragment.setArguments(bundle);
                similarProductFragment.showFragment(activity, supportFragmentManager);
            }
        }
    }
}
