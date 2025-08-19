package com.ss.android.ugc.aweme.simkit.impl.bitrateselector;

import X.C01VX;
import X.C13N3;
import X.C13NO;
import X.C20101313eC;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.simkit.api.IDimensionBitrateFilterConfig;
import com.ss.android.ugc.aweme.video.simplayer.IBitrateFilter;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;

/* loaded from: classes36.dex */
public final class BitrateFilterWrapper implements IBitrateFilter {
    public final String TAG = "ClientFilter";
    public C13N3 bitrateFilter;

    public final String getTAG() {
        return this.TAG;
    }

    public BitrateFilterWrapper() {
        IDimensionBitrateFilterConfig dimensionBitrateFilterConfig = C01VX.LIZ().getConfig().getDimensionBitrateFilterConfig();
        if (dimensionBitrateFilterConfig != null && dimensionBitrateFilterConfig.enable()) {
            this.bitrateFilter = new C13N3();
        }
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.IBitrateFilter
    public <T extends C13NO> List<T> filter(List<? extends T> list, String str) {
        List<T> listLIZ;
        String strJoinToString$default;
        C13N3 c13n3 = this.bitrateFilter;
        String strJoinToString$default2 = null;
        if (c13n3 != null) {
            listLIZ = c13n3.LIZ(list, str);
        } else {
            listLIZ = null;
        }
        if (list != null) {
            String str2 = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sourceId = ");
            sb.append(str);
            sb.append(" ,input size = ");
            sb.append(Integer.valueOf(list.size()));
            C20101313eC.LIZ(str2, StringBuilderCache.release(sb));
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, AFLambdaS398S0000000_40.get$arr$(115), 31, null);
        } else {
            strJoinToString$default = null;
        }
        if (listLIZ != null) {
            String str3 = this.TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sourceId = ");
            sb2.append(str);
            sb2.append(" ,output size = ");
            sb2.append(Integer.valueOf(listLIZ.size()));
            C20101313eC.LIZ(str3, StringBuilderCache.release(sb2));
            strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(listLIZ, null, null, null, 0, null, AFLambdaS398S0000000_40.get$arr$(116), 31, null);
        }
        String str4 = this.TAG;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("sourceId = ");
        sb3.append(str);
        sb3.append(" ,input = ");
        sb3.append(strJoinToString$default);
        sb3.append(", filter result = ");
        sb3.append(strJoinToString$default2);
        C20101313eC.LIZ(str4, StringBuilderCache.release(sb3));
        return listLIZ;
    }
}
