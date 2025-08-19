package com.ss.android.ugc.aweme.sticker.inteceptor;

import X.InterfaceC692370Qz2;
import X.InterfaceC697230RGk;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class StickerCheckStoragePermissionInterceptor implements InterfaceC692370Qz2 {
    public final FragmentActivity LIZ;
    public final InterfaceC697230RGk LIZIZ;
    public final Lazy LIZJ;

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    @Override // X.InterfaceC692370Qz2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> com.ss.android.ugc.aweme.sticker.dispatcher.inteceptor.InterceptResult LIZ(X.C0RVK<T> r11) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.inteceptor.StickerCheckStoragePermissionInterceptor.LIZ(X.0RVK):com.ss.android.ugc.aweme.sticker.dispatcher.inteceptor.InterceptResult");
    }

    public StickerCheckStoragePermissionInterceptor(AppCompatActivity activity, InterfaceC697230RGk stickerApiComponent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(stickerApiComponent, "stickerApiComponent");
        this.LIZ = activity;
        this.LIZIZ = stickerApiComponent;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(940));
    }
}
