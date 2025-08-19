package com.bytedance.android.shopping.anchorv4.voavhs.base.extensions;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes53.dex */
public final class ImageExtensionsKt$asGeckoBitmap$1 extends Lambda implements Function1<byte[], Unit> {
    public final /* synthetic */ Function1<Bitmap, Unit> $bmpCB;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ImageExtensionsKt$asGeckoBitmap$1(Function1<? super Bitmap, Unit> function1) {
        super(1);
        this.$bmpCB = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(byte[] bArr) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray;
        byte[] bArr2 = bArr;
        Function1<Bitmap, Unit> function1 = this.$bmpCB;
        if (bArr2 != null) {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArr2, 0, bArr2.length);
        } else {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = null;
        }
        function1.invoke(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray);
        return Unit.INSTANCE;
    }
}
