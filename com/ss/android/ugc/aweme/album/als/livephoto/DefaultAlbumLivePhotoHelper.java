package com.ss.android.ugc.aweme.album.als.livephoto;

import X.C0JX0;
import X.InterfaceC526050KdM;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class DefaultAlbumLivePhotoHelper implements InterfaceC526050KdM {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(57));

    @Override // X.InterfaceC526050KdM
    public final boolean LIZ(MyMediaModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        C0JX0 c0jx0 = (C0JX0) this.LIZ.getValue();
        if (c0jx0 != null) {
            String fileLocalUriPath = model.getFileLocalUriPath();
            Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
            return c0jx0.isLivePhoto(fileLocalUriPath);
        }
        return false;
    }
}
