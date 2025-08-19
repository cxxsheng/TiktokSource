package com.ss.android.ugc.aweme.fe.method.share;

import X.AbstractC20673315oG;
import android.content.Context;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.WebSharePackage;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ext.QrCodeWrapperChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class JsbSaveChannel extends QrCodeWrapperChannel {
    public final SharePackage b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsbSaveChannel(SharePackage sharePackage, IntentChannel channel) {
        super(channel);
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.b = sharePackage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sharer.ext.QrCodeWrapperChannel
    public final void LJ(Context context, AbstractC20673315oG content) {
        WebSharePackage webSharePackage;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        SharePackage sharePackage = this.b;
        if ((sharePackage instanceof WebSharePackage) && (webSharePackage = (WebSharePackage) sharePackage) != null) {
            if (StringsKt__StringsKt.isBlank(webSharePackage.getDescription())) {
                SharePackage.Builder builder = webSharePackage.toBuilder();
                builder.LIZ(webSharePackage.getTitle());
                webSharePackage = new WebSharePackage(builder);
            }
            new QrCodeSharePlatformAction(11, webSharePackage, null, 0 == true ? 1 : 0, 8).execute(context, webSharePackage);
        }
    }
}
