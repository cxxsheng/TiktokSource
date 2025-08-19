package com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel.config;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

@ABKey("one_click_film_panel_entrance_show_limit_count")
/* loaded from: classes5.dex */
public final class OneClickFilmPanelEntranceShowLimitCount {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(505));

    @JvmStatic
    public static final boolean LIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Iterator<T> it = creationData.getEditorData().getPackData().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((InfiniPackData) it.next()).getOriginDataList().size();
        }
        if (Math.max(size, ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) creationData.getEditorData().getPackData())).getOriginDataList().size()) > ((Number) LIZ.getValue()).intValue()) {
            return false;
        }
        return true;
    }
}
