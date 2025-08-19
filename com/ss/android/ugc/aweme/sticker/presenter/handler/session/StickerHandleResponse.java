package com.ss.android.ugc.aweme.sticker.presenter.handler.session;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes5.dex */
public final class StickerHandleResponse {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof StickerHandleResponse) {
            return CheckNpe.checkEqual(((StickerHandleResponse) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StickerHandleResponse:%s", LIZ());
    }

    public StickerHandleResponse(int i) {
        this.LIZ = i;
    }
}
