package com.bytedance.cukaie.closet.internal;

import X.C0UDJ;
import X.C1I0N;
import android.content.Context;

/* loaded from: classes13.dex */
public final class SharedPreferencesStoreProvider implements C0UDJ {
    @Override // X.C0UDJ
    public C1I0N provider(Context context, String str) {
        return new SharedPreferencesStore(context, str);
    }
}
