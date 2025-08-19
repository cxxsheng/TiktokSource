package com.ss.ugc.android.editor.components.base.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SelectedMusicInfo {
    public final String musicId;
    public final String path;
    public final String title;
    public final MusicType type;

    public final SelectedMusicInfo copy(String title, String path, String str, MusicType type) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(type, "type");
        return new SelectedMusicInfo(title, path, str, type);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelectedMusicInfo)) {
            return false;
        }
        SelectedMusicInfo selectedMusicInfo = (SelectedMusicInfo) obj;
        return Intrinsics.areEqual(this.title, selectedMusicInfo.title) && Intrinsics.areEqual(this.path, selectedMusicInfo.path) && Intrinsics.areEqual(this.musicId, selectedMusicInfo.musicId) && this.type == selectedMusicInfo.type;
    }

    public int hashCode() {
        int iHashCode = ((this.title.hashCode() * 31) + this.path.hashCode()) * 31;
        String str = this.musicId;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.type.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SelectedMusicInfo(title=");
        sb.append(this.title);
        sb.append(", path=");
        sb.append(this.path);
        sb.append(", musicId=");
        sb.append(this.musicId);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getTitle() {
        return this.title;
    }

    public final MusicType getType() {
        return this.type;
    }

    public SelectedMusicInfo(String title, String path, String str, MusicType type) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(type, "type");
        this.title = title;
        this.path = path;
        this.musicId = str;
        this.type = type;
    }
}
