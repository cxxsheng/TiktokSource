package com.bytedance.android.livesdkapi.depend.model.live.gamesticker;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class GameStickerInfo {
    public final GameStickerSource LIZ;
    public final int LIZIZ;
    public final GameStickerOpr LIZJ;
    public final GameRoomStickerSize LIZLLL;
    public final String LJ;
    public final String LJFF;
    public String LJI;
    public final long LJII;
    public final String LJIIIIZZ;
    public boolean LJIIIZ;

    public final String getStickerGameId() {
        return this.LJIIIIZZ;
    }

    public final long getStickerRecordId() {
        return this.LJII;
    }

    public final int getStickerType() {
        return this.LIZIZ;
    }

    public final boolean isValid() {
        return this.LJIIIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameStickerInfo(source=");
        sb.append(this.LIZ);
        sb.append(", stickerType=");
        sb.append(this.LIZIZ);
        sb.append(", stickerOpr=");
        sb.append(this.LIZJ);
        sb.append(", stickerSize=");
        sb.append(this.LIZLLL);
        sb.append(", stickerDigest='");
        sb.append(this.LJFF);
        sb.append(", stickerRecordId='");
        sb.append(this.LJII);
        sb.append("stickerGameId='");
        sb.append(this.LJIIIIZZ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public final void setValid(boolean z) {
        this.LJIIIZ = z;
    }

    public GameStickerInfo(GameStickerSource source, int i, GameStickerOpr stickerOpr, GameRoomStickerSize stickerSize, String stickerData, String stickerDigest, String stickerUrl, long j, String stickerGameId) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(stickerOpr, "stickerOpr");
        Intrinsics.checkNotNullParameter(stickerSize, "stickerSize");
        Intrinsics.checkNotNullParameter(stickerData, "stickerData");
        Intrinsics.checkNotNullParameter(stickerDigest, "stickerDigest");
        Intrinsics.checkNotNullParameter(stickerUrl, "stickerUrl");
        Intrinsics.checkNotNullParameter(stickerGameId, "stickerGameId");
        this.LIZ = source;
        this.LIZIZ = i;
        this.LIZJ = stickerOpr;
        this.LIZLLL = stickerSize;
        this.LJ = stickerData;
        this.LJFF = stickerDigest;
        this.LJI = stickerUrl;
        this.LJII = j;
        this.LJIIIIZZ = stickerGameId;
        this.LJIIIZ = true;
    }
}
