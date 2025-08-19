package com.bytedance.bdp.app.miniapp.business.security.task;

import X.AbstractC475370Ido;
import X.C475350Idm;
import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.bdp.appbase.chain.Chain;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class QRDecodeTask extends AbstractC475370Ido {
    public QRDecodeTask(double d) {
    }

    @Override // X.AbstractC475370Ido
    public final Chain<C475350Idm> LIZ(Context context, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnCPU();
        return chainCreate.map(new ALambdaS948S0100000_11(bitmap, 88));
    }
}
