package com.ss.android.ugc.aweme.share;

import android.content.Context;
import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.channel.InnerImQrChannel;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS639S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class InnerImChannel extends DecorateQrChannel {
    public InnerImChannel() {
        super(new InnerImQrChannel());
    }

    @Override // com.ss.android.ugc.aweme.share.DecorateQrChannel
    public final void LJ(ShareQrcodeConfig shareQrcodeConfig, Bitmap bitmap, Context context, Bitmap.CompressFormat compressFormat, Function1 listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (bitmap == null) {
            return;
        }
        ShareUtilImpl.LJJJLIIL().LJJJJ(shareQrcodeConfig, bitmap, false, new ALambdaS639S0200000_24(context, (Context) listener, (Function1<? super Boolean, Unit>) 6));
    }
}
