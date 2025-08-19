package com.ss.android.ugc.aweme.share;

import android.content.Context;
import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.service.IShareUtilService;
import com.ss.android.ugc.aweme.sharer.ext.SaveLocalChannel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS364S0300000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LocalQrChannel extends DecorateQrChannel {
    public final String b;

    @Override // com.ss.android.ugc.aweme.sharer.ForwardChannel, X.InterfaceC1094210eTI
    public final String label() {
        return "保存至相册";
    }

    public LocalQrChannel() {
        this(null);
    }

    public LocalQrChannel(String str) {
        super(new SaveLocalChannel());
        this.b = str;
    }

    @Override // com.ss.android.ugc.aweme.share.DecorateQrChannel
    public final void LJ(ShareQrcodeConfig shareQrcodeConfig, Bitmap bitmap, Context context, Bitmap.CompressFormat compressFormat, Function1 listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (bitmap == null) {
            listener.invoke(Boolean.FALSE);
            return;
        }
        IShareUtilService iShareUtilServiceLJJJLIIL = ShareUtilImpl.LJJJLIIL();
        if (compressFormat == null) {
            compressFormat = Bitmap.CompressFormat.JPEG;
        }
        iShareUtilServiceLJJJLIIL.LJIIL(shareQrcodeConfig, bitmap, compressFormat, new ALambdaS364S0300000_13(listener, (Function1<? super Boolean, Unit>) context, (Context) this, (LocalQrChannel) 3));
    }
}
