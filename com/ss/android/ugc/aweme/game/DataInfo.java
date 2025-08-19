package com.ss.android.ugc.aweme.game;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DataInfo {

    @SerializedName("count")
    public final int count;

    @SerializedName("game_list")
    public final GameListInfo[] gameList;

    @SerializedName("limit")
    public final int limit;

    @SerializedName("offset")
    public final int offSet;

    public final DataInfo copy(int i, int i2, int i3, GameListInfo[] gameListInfoArr) {
        return new DataInfo(i, i2, i3, gameListInfoArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataInfo)) {
            return false;
        }
        DataInfo dataInfo = (DataInfo) obj;
        return this.offSet == dataInfo.offSet && this.limit == dataInfo.limit && this.count == dataInfo.count && Intrinsics.areEqual(this.gameList, dataInfo.gameList);
    }

    public int hashCode() {
        int i = ((((this.offSet * 31) + this.limit) * 31) + this.count) * 31;
        GameListInfo[] gameListInfoArr = this.gameList;
        return i + (gameListInfoArr == null ? 0 : Arrays.hashCode(gameListInfoArr));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataInfo(offSet=");
        sb.append(this.offSet);
        sb.append(", limit=");
        sb.append(this.limit);
        sb.append(", count=");
        sb.append(this.count);
        sb.append(", gameList=");
        sb.append(Arrays.toString(this.gameList));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCount() {
        return this.count;
    }

    public final GameListInfo[] getGameList() {
        return this.gameList;
    }

    public final int getLimit() {
        return this.limit;
    }

    public final int getOffSet() {
        return this.offSet;
    }

    public DataInfo() {
        this(0, 0, 0, null);
    }

    public DataInfo(int i, int i2, int i3, GameListInfo[] gameListInfoArr) {
        this.offSet = i;
        this.limit = i2;
        this.count = i3;
        this.gameList = gameListInfoArr;
    }
}
