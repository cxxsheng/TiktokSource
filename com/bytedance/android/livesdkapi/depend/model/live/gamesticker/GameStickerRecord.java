package com.bytedance.android.livesdkapi.depend.model.live.gamesticker;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class GameStickerRecord {
    public final int LIZ;
    public final int LIZIZ;
    public final long LIZJ;

    public final long getId() {
        return this.LIZJ;
    }

    public final int getType() {
        return this.LIZIZ;
    }

    public final int getVer() {
        return this.LIZ;
    }

    public final int hashCode() {
        int i = this.LIZIZ * 31;
        long j = this.LIZJ;
        return i + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameStickerRecord(ver=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", id=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(GameStickerRecord.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerRecord");
        GameStickerRecord gameStickerRecord = (GameStickerRecord) obj;
        if (this.LIZIZ == gameStickerRecord.LIZIZ && this.LIZJ == gameStickerRecord.LIZJ) {
            return true;
        }
        return false;
    }

    public GameStickerRecord(int i, int i2, long j) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
    }
}
