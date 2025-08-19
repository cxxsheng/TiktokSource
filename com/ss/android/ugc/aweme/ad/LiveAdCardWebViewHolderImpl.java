package com.ss.android.ugc.aweme.ad;

import X.C19FM;
import android.os.Bundle;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.ss.android.ugc.aweme.live.IAdSupportService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LiveAdCardWebViewHolderImpl implements C19FM {
    public final Lazy LIZ;

    @Override // X.C19FM
    public final void onDestory() {
    }

    public final IAdSupportService LIZIZ() {
        Object value = this.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IAdSupportService) value;
    }

    public LiveAdCardWebViewHolderImpl() {
        new Bundle();
        new BulletWebViewClient();
        this.LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(686));
    }

    @Override // X.C19FM
    public final void LIZJ(int i) {
        LIZIZ().LIZJ(i);
    }

    @Override // X.C19FM
    public final void LIZLLL(int i, JSONObject jSONObject) {
        LIZIZ().LIZLLL(i, jSONObject);
    }

    @Override // X.C19FM
    public final void LIZ(String code, String str) {
        Intrinsics.checkNotNullParameter(code, "code");
        if (str == null) {
            LIZIZ().LJII().remove(code);
        } else {
            LIZIZ().LJII().put(code, str);
        }
    }
}
