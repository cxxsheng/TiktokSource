package com.ss.android.ugc.aweme.feed.share.command;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV1;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.share.improve.pkg.MixSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MixCommandParams extends ShareCommandParams {
    public static final MixCommandParams INSTANCE = new MixCommandParams();

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final List<String> LJIIZILJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String str = ((MixSharePackage) sharePackage).a.mixName;
        if (str == null) {
            str = "";
        }
        return CollectionsKt__CollectionsJVMKt.listOf(str);
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final CommandMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.improve.pkg.MixSharePackage");
        MixSharePackage mixSharePackage = (MixSharePackage) sharePackage;
        MixStruct mixStruct = mixSharePackage.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://mix_video/detail/");
        sb.append(mixStruct.mixId);
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.improve.pkg.MixSharePackage");
        String str = mixSharePackage.a.mixId;
        if (str == null) {
            str = "";
        }
        return new CommandMessageV1(str, new HashMap(), strRelease);
    }
}
