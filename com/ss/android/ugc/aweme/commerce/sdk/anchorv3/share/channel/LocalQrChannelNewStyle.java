package com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.channel;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.Toast;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.DecorateQrChannel;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LocalQrChannelNewStyle extends DecorateQrChannel {
    @Override // com.ss.android.ugc.aweme.sharer.ForwardChannel, X.InterfaceC1094210eTI
    public final String label() {
        return "保存至相册";
    }

    public LocalQrChannelNewStyle() {
        super(new SaveLocalChannelNewStyle());
    }

    @Override // com.ss.android.ugc.aweme.share.DecorateQrChannel
    public final void LJ(ShareQrcodeConfig shareQrcodeConfig, Bitmap bitmap, final Context context, Bitmap.CompressFormat compressFormat, final Function1 listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (bitmap == null) {
            listener.invoke(Boolean.FALSE);
        } else {
            ShareUtilImpl.LJJJLIIL().LJJJJ(shareQrcodeConfig, bitmap, true, new Function3<Boolean, String, String, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.channel.LocalQrChannelNewStyle$shareBitmap$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str, String str2) {
                    boolean zBooleanValue = bool.booleanValue();
                    String path = str;
                    String url = str2;
                    Intrinsics.checkNotNullParameter(path, "path");
                    Intrinsics.checkNotNullParameter(url, "url");
                    if (!zBooleanValue) {
                        listener.invoke(Boolean.FALSE);
                    } else {
                        Toast toast = DuxToast.lastShownToast.get();
                        if (toast != null) {
                            toast.cancel();
                        }
                        DuxToast.showToast(context, "图片已保存，快去分享吧~", (Drawable) null);
                        listener.invoke(Boolean.TRUE);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
