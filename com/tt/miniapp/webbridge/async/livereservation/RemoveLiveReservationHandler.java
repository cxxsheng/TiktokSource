package com.tt.miniapp.webbridge.async.livereservation;

import X.C0JQ4;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class RemoveLiveReservationHandler extends C0JQ4 {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // X.C0JQ4
    public String act() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("params: ");
        sb.append(this.mArgs);
        BdpLogger.i("RemoveLiveReservationHandler", StringBuilderCache.release(sb));
        BdpPool.postMain(new ALambdaS536S0200000_11(this, new JSONObject(this.mArgs), 153));
        String strEmpty = CharacterUtils.empty();
        Intrinsics.checkNotNullExpressionValue(strEmpty, "empty()");
        return strEmpty;
    }
}
