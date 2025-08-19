package com.bytedance.android.shopping.mall.feed.ability;

import X.C592080N3z;
import X.InterfaceC588280MvX;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.shopping.mall.feed.jsb.ECMallOpenSchemaJsb;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECMallFeedLynxOpenSchema {
    public final String LIZ;
    public final Context LIZIZ;
    public final ECMallOpenSchemaJsb LIZJ;

    public final boolean LIZ() {
        InterfaceC588280MvX interfaceC588280MvXLIZ = C592080N3z.LIZ(this.LIZIZ, this.LIZ);
        if (interfaceC588280MvXLIZ != null) {
            interfaceC588280MvXLIZ.LJ("ec.wb.global.openSchema", new ALambdaS487S0200000_14(this, interfaceC588280MvXLIZ, 50));
            return true;
        }
        return false;
    }

    public ECMallFeedLynxOpenSchema(String sceneID, FragmentActivity context, ECMallOpenSchemaJsb openSchemaProxy) {
        Intrinsics.checkNotNullParameter(sceneID, "sceneID");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(openSchemaProxy, "openSchemaProxy");
        this.LIZ = sceneID;
        this.LIZIZ = context;
        this.LIZJ = openSchemaProxy;
    }
}
