package com.ss.android.ugc.aweme.shortvideo.infini;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniTodoData implements Serializable {
    public boolean isFromCreatorWeekly;
    public boolean isFromMemoriseMusicBeat;
    public boolean isRetryPublish;
    public boolean isSimpleShootMode;
    public boolean isSyncToDaily;
    public List<AVMusic> musicSyncMusicList;
    public String shopDraftId;
    public String stickerTabTypes;

    @Deprecated(message = "use RecordPropModel#propTabType instead, 这个字段废弃了")
    public static /* synthetic */ void getStickerTabTypes$annotations() {
    }

    public final InfiniTodoData copy(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, List<AVMusic> musicSyncMusicList, boolean z5) {
        Intrinsics.checkNotNullParameter(musicSyncMusicList, "musicSyncMusicList");
        return new InfiniTodoData(str, str2, z, z2, z3, z4, musicSyncMusicList, z5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniTodoData)) {
            return false;
        }
        InfiniTodoData infiniTodoData = (InfiniTodoData) obj;
        return Intrinsics.areEqual(this.stickerTabTypes, infiniTodoData.stickerTabTypes) && Intrinsics.areEqual(this.shopDraftId, infiniTodoData.shopDraftId) && this.isFromCreatorWeekly == infiniTodoData.isFromCreatorWeekly && this.isRetryPublish == infiniTodoData.isRetryPublish && this.isSyncToDaily == infiniTodoData.isSyncToDaily && this.isSimpleShootMode == infiniTodoData.isSimpleShootMode && Intrinsics.areEqual(this.musicSyncMusicList, infiniTodoData.musicSyncMusicList) && this.isFromMemoriseMusicBeat == infiniTodoData.isFromMemoriseMusicBeat;
    }

    public int hashCode() {
        String str = this.stickerTabTypes;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.shopDraftId;
        return ((((((((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.isFromCreatorWeekly ? 1231 : 1237)) * 31) + (this.isRetryPublish ? 1231 : 1237)) * 31) + (this.isSyncToDaily ? 1231 : 1237)) * 31) + (this.isSimpleShootMode ? 1231 : 1237)) * 31) + this.musicSyncMusicList.hashCode()) * 31) + (this.isFromMemoriseMusicBeat ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniTodoData(stickerTabTypes=");
        sb.append(this.stickerTabTypes);
        sb.append(", shopDraftId=");
        sb.append(this.shopDraftId);
        sb.append(", isFromCreatorWeekly=");
        sb.append(this.isFromCreatorWeekly);
        sb.append(", isRetryPublish=");
        sb.append(this.isRetryPublish);
        sb.append(", isSyncToDaily=");
        sb.append(this.isSyncToDaily);
        sb.append(", isSimpleShootMode=");
        sb.append(this.isSimpleShootMode);
        sb.append(", musicSyncMusicList=");
        sb.append(this.musicSyncMusicList);
        sb.append(", isFromMemoriseMusicBeat=");
        sb.append(this.isFromMemoriseMusicBeat);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<AVMusic> getMusicSyncMusicList() {
        return this.musicSyncMusicList;
    }

    public final String getShopDraftId() {
        return this.shopDraftId;
    }

    public final String getStickerTabTypes() {
        return this.stickerTabTypes;
    }

    public final boolean isFromCreatorWeekly() {
        return this.isFromCreatorWeekly;
    }

    public final boolean isFromMemoriseMusicBeat() {
        return this.isFromMemoriseMusicBeat;
    }

    public final boolean isRetryPublish() {
        return this.isRetryPublish;
    }

    public final boolean isSimpleShootMode() {
        return this.isSimpleShootMode;
    }

    public final boolean isSyncToDaily() {
        return this.isSyncToDaily;
    }

    public InfiniTodoData() {
        this(null, null, false, false, false, false, new ArrayList(), false);
    }

    public final void setFromCreatorWeekly(boolean z) {
        this.isFromCreatorWeekly = z;
    }

    public final void setFromMemoriseMusicBeat(boolean z) {
        this.isFromMemoriseMusicBeat = z;
    }

    public final void setRetryPublish(boolean z) {
        this.isRetryPublish = z;
    }

    public final void setShopDraftId(String str) {
        this.shopDraftId = str;
    }

    public final void setSimpleShootMode(boolean z) {
        this.isSimpleShootMode = z;
    }

    public final void setStickerTabTypes(String str) {
        this.stickerTabTypes = str;
    }

    public final void setSyncToDaily(boolean z) {
        this.isSyncToDaily = z;
    }

    public final void setMusicSyncMusicList(List<AVMusic> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.musicSyncMusicList = list;
    }

    public InfiniTodoData(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, List<AVMusic> musicSyncMusicList, boolean z5) {
        Intrinsics.checkNotNullParameter(musicSyncMusicList, "musicSyncMusicList");
        this.stickerTabTypes = str;
        this.shopDraftId = str2;
        this.isFromCreatorWeekly = z;
        this.isRetryPublish = z2;
        this.isSyncToDaily = z3;
        this.isSimpleShootMode = z4;
        this.musicSyncMusicList = musicSyncMusicList;
        this.isFromMemoriseMusicBeat = z5;
    }
}
