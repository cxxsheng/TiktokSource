package com.ss.android.ugc.aweme.live.hostbusiness;

import X.C14NO;
import X.InterfaceC1094210eTI;
import Y.ACallableS15S1100000_24;
import Y.AContinuationS15S0500000_12;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Parcelable;
import bolts.Task;
import com.ss.android.ugc.aweme.share.DecorateQrChannel;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public final class QrDailyChannel extends DecorateQrChannel {
    public final SharePackage b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QrDailyChannel(SharePackage sharePackage, InterfaceC1094210eTI shareDailyChannel) {
        super(shareDailyChannel);
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(shareDailyChannel, "shareDailyChannel");
        this.b = sharePackage;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, com.bytedance.android.livehostapi.business.depend.share.ShareParams] */
    @Override // com.ss.android.ugc.aweme.share.DecorateQrChannel
    public final void LJ(ShareQrcodeConfig shareQrcodeConfig, Bitmap bitmap, Context context, Bitmap.CompressFormat compressFormat, Function1 listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (bitmap == null) {
            listener.invoke(Boolean.FALSE);
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Parcelable parcelable = this.b;
        if (parcelable instanceof C14NO) {
            objectRef.element = ((C14NO) parcelable).LIZIZ();
        }
        Task.call(new ACallableS15S1100000_24(bitmap, 1), Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS15S0500000_12(context, objectRef, this, bitmap, listener, 0), Task.UI_THREAD_EXECUTOR);
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x038d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(android.content.Context r98, android.graphics.Bitmap r99, bolts.Task<java.lang.String> r100, final com.bytedance.android.livehostapi.business.depend.share.ShareParams r101, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r102) {
        /*
            Method dump skipped, instructions count: 1016
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.hostbusiness.QrDailyChannel.LJIIIIZZ(android.content.Context, android.graphics.Bitmap, bolts.Task, com.bytedance.android.livehostapi.business.depend.share.ShareParams, kotlin.jvm.functions.Function1):void");
    }
}
