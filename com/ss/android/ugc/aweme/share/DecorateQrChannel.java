package com.ss.android.ugc.aweme.share;

import X.C20696915s4;
import X.InterfaceC1094210eTI;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.Toast;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.service.IShareUtilService;
import com.ss.android.ugc.aweme.share.utils.ShareAppJumpUtils;
import com.ss.android.ugc.aweme.share.utils.ShareManager;
import com.ss.android.ugc.aweme.sharer.ForwardChannel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class DecorateQrChannel extends ForwardChannel {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DecorateQrChannel(InterfaceC1094210eTI channel) {
        super(channel);
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    public void LJ(final ShareQrcodeConfig shareQrcodeConfig, Bitmap bitmap, final Context context, Bitmap.CompressFormat compressFormat, final Function1 listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (bitmap == null) {
            listener.invoke(Boolean.FALSE);
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        IShareUtilService iShareUtilServiceLJJJLIIL = ShareUtilImpl.LJJJLIIL();
        if (compressFormat == null) {
            compressFormat = Bitmap.CompressFormat.JPEG;
        }
        iShareUtilServiceLJJJLIIL.LJIIL(shareQrcodeConfig, bitmap, compressFormat, new Function3<Boolean, String, String, Unit>() { // from class: com.ss.android.ugc.aweme.share.DecorateQrChannel$shareBitmap$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str, String str2) {
                int i;
                boolean zBooleanValue = bool.booleanValue();
                String path = str;
                String url = str2;
                Intrinsics.checkNotNullParameter(path, "path");
                Intrinsics.checkNotNullParameter(url, "url");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("saveBitmap time ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                CrashlyticsWrapper.log("ShareQrCodeUtils", StringBuilderCache.release(sb));
                if (!zBooleanValue) {
                    listener.invoke(Boolean.FALSE);
                } else {
                    listener.invoke(Boolean.TRUE);
                    IShareUtilService iShareUtilServiceLJJJLIIL2 = ShareUtilImpl.LJJJLIIL();
                    Map<Integer, TokenCert> map = C20696915s4.LIZ;
                    ShareQrcodeConfig shareQrcodeConfig2 = shareQrcodeConfig;
                    if (shareQrcodeConfig2 != null) {
                        i = shareQrcodeConfig2.LIZIZ;
                    } else {
                        i = -1;
                    }
                    iShareUtilServiceLJJJLIIL2.LJJ(url, C20696915s4.LIZ(Integer.valueOf(i)));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("markImageLocal time ");
                    sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    CrashlyticsWrapper.log("ShareQrCodeUtils", StringBuilderCache.release(sb2));
                    Toast toast = DuxToast.lastShownToast.get();
                    if (toast != null) {
                        toast.cancel();
                    }
                    DuxToast.showToast(context, "图片已保存，正在跳转...", (Drawable) null);
                    final DecorateQrChannel decorateQrChannel = this;
                    final Context context2 = context;
                    ThreadUtils.LIZJ(2000L, new Runnable() { // from class: X.0eTv
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ShareAppJumpUtils.LIZ(ShareManager.inst().getShareItem(decorateQrChannel.a.key()), context2, TokenCert.Companion.with("bpea-ug_appjump_out_app_share_image"), true);
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        });
    }
}
