package com.ss.android.ugc.aweme.feed.share.command;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV1;
import com.ss.android.ugc.aweme.share.improve.pkg.PlayLetSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PlayletCommandParams extends ShareCommandParams {
    public static final PlayletCommandParams INSTANCE = new PlayletCommandParams();

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final List<String> LJIIZILJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return CollectionsKt__CollectionsJVMKt.listOf(((PlayLetSharePackage) sharePackage).a.seriesName);
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final CommandMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.improve.pkg.PlayLetSharePackage");
        PlayLetSharePackage playLetSharePackage = (PlayLetSharePackage) sharePackage;
        SeriesStructV2 seriesStructV2 = playLetSharePackage.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://playlet/detail/");
        sb.append(seriesStructV2.seriesId);
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.improve.pkg.PlayLetSharePackage");
        String seriesId = playLetSharePackage.a.seriesId;
        Intrinsics.checkNotNullExpressionValue(seriesId, "seriesId");
        return new CommandMessageV1(seriesId, new HashMap(), strRelease);
    }
}
