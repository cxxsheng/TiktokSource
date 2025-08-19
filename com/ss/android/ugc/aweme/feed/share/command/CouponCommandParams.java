package com.ss.android.ugc.aweme.feed.share.command;

import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV1;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CouponCommandParams extends ShareCommandParams {
    public static final CouponCommandParams INSTANCE = new CouponCommandParams();

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final List<String> LJIIZILJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final CommandMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String url = sharePackage.getUrl();
        if (url == null) {
            url = "";
        }
        String string = sharePackage.getExtras().getString("item_id", "0");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new CommandMessageV1(string, new HashMap(), url);
    }
}
