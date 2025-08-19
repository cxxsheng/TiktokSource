package com.ss.android.ugc.aweme.im.business.chat.msgcell.utils;

import X.C0MRP;
import X.C1740710vI2;
import android.view.View;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class RealNameCertClickSpan extends C0MRP {
    @Override // X.C0MRP
    public final void LIZ(View widget, SystemContent.Key key) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(key, "key");
        PlatformAbility.LIZIZ.getXrtcAwemeService().LJIIJ(MapsKt__MapsKt.hashMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "im_chat"), TuplesKt.to("cert_app_id", String.valueOf(C1740710vI2.LIZ())), TuplesKt.to("flow", "webcast_common")), AFLambdaS367S0000000_13.get$arr$(109));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealNameCertClickSpan(int i, String uid, String secUid) {
        super(i, uid, secUid);
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
    }
}
