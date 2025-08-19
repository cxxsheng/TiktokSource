package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.paramsprovider.impls;

import X.AbstractC1172060gUr;
import X.C1172020gUn;
import X.C1211300hW9;
import X.C896400YzL;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NewRequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.multi.SearchAutoColumnBoundaryHelper;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAutoMultiColumnExperiment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchParamsProvider_AutoMultiColumn extends AbstractC1172060gUr {
    public static final SearchParamsProvider_AutoMultiColumn LIZIZ = new SearchParamsProvider_AutoMultiColumn();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(327));

    @Override // X.AbstractC1172060gUr, X.InterfaceC1172110gUw
    public final String[] LIZ() {
        return new String[]{"double_column_mode"};
    }

    @Override // X.InterfaceC1172110gUw
    public final String[] LIZJ() {
        return new String[]{"layout_column_num", "container_page_name"};
    }

    @Override // X.InterfaceC1172110gUw
    public final String[] LIZLLL() {
        return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
    }

    @Override // X.InterfaceC1172110gUw
    public final Map LIZIZ(C1172020gUn env, Map dependParams) {
        int i;
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(dependParams, "dependParams");
        NewRequestType newRequestType = env.LJII;
        if ((newRequestType != NewRequestType.PULL_REFRESH && newRequestType != NewRequestType.FIRST_BRUSH && newRequestType != NewRequestType.LOAD_MORE) || !((Boolean) LIZJ.getValue()).booleanValue() || !SearchAutoMultiColumnExperiment.LIZ()) {
            return null;
        }
        Object obj = ((LinkedHashMap) dependParams).get("double_column_mode");
        if (obj == null) {
            obj = "2";
        }
        int iLIZ = C1211300hW9.LIZ(env.LJIIZILJ, null);
        if (Intrinsics.areEqual(obj, ProfileManager.VERSION)) {
            i = 1;
        } else {
            C896400YzL c896400YzLLIZ = SearchAutoColumnBoundaryHelper.LIZ(iLIZ);
            if (c896400YzLLIZ != null) {
                i = c896400YzLLIZ.LIZ;
            } else {
                i = 2;
            }
        }
        return MapsKt__MapsKt.mapOf(TuplesKt.to("container_page_name", "multi_column_waterfall"), TuplesKt.to("layout_column_num", String.valueOf(i)));
    }
}
