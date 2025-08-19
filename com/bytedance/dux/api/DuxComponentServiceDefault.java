package com.bytedance.dux.api;

import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.dux.token.FontModeToken;
import com.google.gson.JsonObject;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class DuxComponentServiceDefault implements IDuxComponentService {
    @Override // com.bytedance.dux.api.IDuxComponentService
    public final int LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return 0;
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final boolean LIZJ() {
        return true;
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final boolean LJFF() {
        return false;
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final boolean LJI(String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        return true;
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final Activity getActivity() {
        return null;
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final String getHostGeckoAccessKey() {
        return "";
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final boolean isPad() {
        return false;
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final FontModeToken getFontMode() {
        return FontModeToken.NORMAL;
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final boolean isDebugMode() {
        return false;
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final Pair<Boolean, Boolean> LJ(String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        return TuplesKt.to(Boolean.FALSE, Boolean.TRUE);
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final Pair<Boolean, JsonObject> LJII(String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        return TuplesKt.to(Boolean.FALSE, null);
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final int LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 58, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
