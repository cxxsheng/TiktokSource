package com.ss.android.ugc.aweme.feed.share.command;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV1;
import com.ss.android.ugc.aweme.share.improve.pkg.StickerSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class StickerShareCommandParams extends ShareCommandParams {
    public static final StickerShareCommandParams INSTANCE = new StickerShareCommandParams();

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final List<String> LJIIZILJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String str = ((StickerSharePackage) sharePackage).a.name;
        if (str == null) {
            str = "";
        }
        return CollectionsKt__CollectionsJVMKt.listOf(str);
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final CommandMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.improve.pkg.StickerSharePackage");
        StickerSharePackage stickerSharePackage = (StickerSharePackage) sharePackage;
        NewFaceStickerBean newFaceStickerBean = stickerSharePackage.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://stickers/detail/");
        sb.append(newFaceStickerBean.id);
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.improve.pkg.StickerSharePackage");
        String str = stickerSharePackage.a.id;
        if (str == null) {
            str = "";
        }
        return new CommandMessageV1(str, new HashMap(), strRelease);
    }
}
