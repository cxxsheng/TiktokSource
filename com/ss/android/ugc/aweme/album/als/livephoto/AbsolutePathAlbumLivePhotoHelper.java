package com.ss.android.ugc.aweme.album.als.livephoto;

import X.C0JX0;
import X.InterfaceC526050KdM;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.utils.AlbumUtilsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class AbsolutePathAlbumLivePhotoHelper implements InterfaceC526050KdM {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(54));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(55));

    @Override // X.InterfaceC526050KdM
    public final boolean LIZ(MyMediaModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (((Boolean) this.LIZIZ.getValue()).booleanValue()) {
            C0JX0 c0jx0 = (C0JX0) this.LIZ.getValue();
            if (c0jx0 == null) {
                return false;
            }
            String fileLocalUriPath = model.getFileLocalUriPath();
            Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
            return c0jx0.isLivePhoto(fileLocalUriPath);
        }
        String strLIZIZ = AlbumUtilsKt.LIZIZ(model);
        if (TextUtils.isEmpty(strLIZIZ)) {
            strLIZIZ = model.getFileLocalUriPath();
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getFileLocalUriPath(...)");
        }
        C0JX0 c0jx02 = (C0JX0) this.LIZ.getValue();
        if (c0jx02 == null || !c0jx02.isLivePhoto(strLIZIZ)) {
            return false;
        }
        return true;
    }
}
