package com.ss.android.ugc.aweme.commerce.sdk.mall;

import X.C586330MsO;
import X.InterfaceC20731915xi;
import android.content.Context;
import com.bytedance.android.shopping.api.mall.IECMallShareService;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class ECMallShareService implements IECMallShareService {
    public static volatile ECMallShareService LIZ;

    public static ECMallShareService LIZIZ() {
        if (LIZ == null) {
            synchronized (ECMallShareService.class) {
                if (LIZ == null) {
                    LIZ = new ECMallShareService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECMallShareService
    public final void LIZ(Context context, JSONObject params, final C586330MsO callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ShareDependServiceImpl.LJJLIIIJ().LJJJJL(new WeakReference<>(context), params, new InterfaceC20731915xi() { // from class: X.15rF
            @Override // X.InterfaceC20731915xi
            public final void onSuccess(JSONObject jSONObject) {
                callback.onSuccess(jSONObject);
            }

            @Override // X.InterfaceC20731915xi
            public final void onFailed(int i, String str, Object obj) {
                callback.onFailed(i, str, obj);
            }
        });
    }
}
