package com.ss.android.ugc.aweme.poi.share.shareParams;

import X.C20689215qp;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV1;
import com.ss.android.ugc.aweme.poi.share.PoiRankSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiRankCommandParams extends ShareCommandParams {
    public static final PoiRankCommandParams INSTANCE = new PoiRankCommandParams();

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final List<String> LJIIZILJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return CollectionsKt__CollectionsJVMKt.listOf(((PoiRankSharePackage) sharePackage).a.LIZJ);
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final CommandMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.poi.share.PoiRankSharePackage");
        PoiRankSharePackage poiRankSharePackage = (PoiRankSharePackage) sharePackage;
        C20689215qp c20689215qp = poiRankSharePackage.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://poi/detail?id=");
        sb.append(c20689215qp.LIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.poi.share.PoiRankSharePackage");
        C20689215qp c20689215qp2 = poiRankSharePackage.a;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("POI_RANK_");
        sb2.append(c20689215qp2.LJI);
        sb2.append('_');
        sb2.append(c20689215qp2.LJII);
        return new CommandMessageV1(StringBuilderCache.release(sb2), new HashMap(), strRelease);
    }
}
