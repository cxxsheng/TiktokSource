package com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager;

import java.util.List;

/* loaded from: classes4.dex */
public final class GamesInfo {
    public List<GameInfo> games;
    public long lastAccessTime;

    public final List<GameInfo> getGames() {
        return this.games;
    }

    public final long getLastAccessTime() {
        return this.lastAccessTime;
    }

    public final void setGames(List<GameInfo> list) {
        this.games = list;
    }

    public final void setLastAccessTime(long j) {
        this.lastAccessTime = j;
    }
}
