package com.bytedance.android.lotus.service;

import X.C490310J4o;
import X.C490390J4w;
import android.content.Context;
import com.bytedance.android.lotus.LotusService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class LotusServiceImpl implements LotusService {
    public static volatile LotusServiceImpl LIZ;

    public static LotusServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (LotusServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LotusServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.lotus.LotusService
    public final String getStorageItem(Context context, String biz, String key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(key, "key");
        return ((C490310J4o) C490390J4w.LIZ(context)).LIZJ(biz, key);
    }

    @Override // com.bytedance.android.lotus.LotusService
    public final void removeStorageItem(Context context, String biz, String key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(key, "key");
        ((C490310J4o) C490390J4w.LIZ(context)).LIZLLL(biz, key);
    }

    @Override // com.bytedance.android.lotus.LotusService
    public final void setStorageItem(Context context, String biz, String key, String data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        ((C490310J4o) C490390J4w.LIZ(context)).LJ(biz, key, data);
    }
}
