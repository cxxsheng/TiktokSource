package com.ss.android.ugc.aweme.crossplatform.business.share;

import X.AbstractC20673315oG;
import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.WebSharePackage;
import com.ss.android.ugc.aweme.share.QrCodeSharePlatformChannel;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ext.QrCodeWrapperChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class H5QrCodeChannel extends QrCodeWrapperChannel {
    public final WebSharePackage b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H5QrCodeChannel(IntentChannel channel, WebSharePackage sharePackage) {
        super(channel);
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.b = sharePackage;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ext.QrCodeWrapperChannel
    public final void LJ(Context context, AbstractC20673315oG content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        WebSharePackage webSharePackage = this.b;
        if (StringsKt__StringsKt.isBlank(webSharePackage.getDescription())) {
            SharePackage.Builder builder = webSharePackage.toBuilder();
            builder.LIZ(webSharePackage.getTitle());
            webSharePackage = new WebSharePackage(builder);
        }
        if (context instanceof Activity) {
            new QrCodeSharePlatformChannel(webSharePackage, this.a).LJI(context, content);
        }
    }
}
