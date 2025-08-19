package com.bytedance.android.xr.business.effect.panel.view;

import X.C0R3E;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class StickerPreferencesXRAdapter implements C0R3E {

    public static final class StoreStickerPreferencesXRAdapter {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(70));

        public static Keva LIZ() {
            Object value = LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Keva) value;
        }
    }

    @Override // X.C0R3E
    public final long getAutoApplyStickerTime(long j) {
        return StoreStickerPreferencesXRAdapter.LIZ().getLong("XrAutoApplyStickerTime", 0L);
    }

    @Override // X.C0R3E
    public final boolean getStickerFirst(boolean z) {
        return StoreStickerPreferencesXRAdapter.LIZ().getBoolean("XrStickerFirst", true);
    }

    @Override // X.C0R3E
    public final void setAutoApplyStickerTime(long j) {
        StoreStickerPreferencesXRAdapter.LIZ().storeLong("XrAutoApplyStickerTime", j);
    }

    @Override // X.C0R3E
    public final void setStickerFirst(boolean z) {
        StoreStickerPreferencesXRAdapter.LIZ().storeBoolean("XrStickerFirst", false);
    }
}
