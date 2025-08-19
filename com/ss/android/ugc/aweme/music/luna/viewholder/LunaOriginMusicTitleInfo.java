package com.ss.android.ugc.aweme.music.luna.viewholder;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LunaOriginMusicTitleInfo {
    public final String subtitle;
    public final String title;

    public final LunaOriginMusicTitleInfo copy(String title, String str) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new LunaOriginMusicTitleInfo(title, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LunaOriginMusicTitleInfo)) {
            return false;
        }
        LunaOriginMusicTitleInfo lunaOriginMusicTitleInfo = (LunaOriginMusicTitleInfo) obj;
        return Intrinsics.areEqual(this.title, lunaOriginMusicTitleInfo.title) && Intrinsics.areEqual(this.subtitle, lunaOriginMusicTitleInfo.subtitle);
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.subtitle;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LunaOriginMusicTitleInfo(title=");
        sb.append(this.title);
        sb.append(", subtitle=");
        sb.append(this.subtitle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public LunaOriginMusicTitleInfo(String title, String str) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        this.subtitle = str;
    }
}
