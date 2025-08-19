package com.ss.android.ugc.aweme.musicdsp;

import X.C2199541Aw1;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FoldMusicInfo {
    public static final C2199541Aw1 Companion = new Object() { // from class: X.1Aw1
    };
    public String FoldMusicType;
    public boolean inPlayList;
    public boolean isExpend;
    public boolean isMainData;
    public List<MDMediaStruct> subMusics;

    public final FoldMusicInfo copy(List<MDMediaStruct> list, String FoldMusicType, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(FoldMusicType, "FoldMusicType");
        return new FoldMusicInfo(list, FoldMusicType, z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FoldMusicInfo)) {
            return false;
        }
        FoldMusicInfo foldMusicInfo = (FoldMusicInfo) obj;
        return Intrinsics.areEqual(this.subMusics, foldMusicInfo.subMusics) && Intrinsics.areEqual(this.FoldMusicType, foldMusicInfo.FoldMusicType) && this.isExpend == foldMusicInfo.isExpend && this.inPlayList == foldMusicInfo.inPlayList && this.isMainData == foldMusicInfo.isMainData;
    }

    public int hashCode() {
        List<MDMediaStruct> list = this.subMusics;
        return ((((((((list == null ? 0 : list.hashCode()) * 31) + this.FoldMusicType.hashCode()) * 31) + (this.isExpend ? 1231 : 1237)) * 31) + (this.inPlayList ? 1231 : 1237)) * 31) + (this.isMainData ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FoldMusicInfo(subMusics=");
        sb.append(this.subMusics);
        sb.append(", FoldMusicType=");
        sb.append(this.FoldMusicType);
        sb.append(", isExpend=");
        sb.append(this.isExpend);
        sb.append(", inPlayList=");
        sb.append(this.inPlayList);
        sb.append(", isMainData=");
        sb.append(this.isMainData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getFoldMusicType() {
        return this.FoldMusicType;
    }

    public final boolean getInPlayList() {
        return this.inPlayList;
    }

    public final List<MDMediaStruct> getSubMusics() {
        return this.subMusics;
    }

    public final boolean isExpend() {
        return this.isExpend;
    }

    public final boolean isMainData() {
        return this.isMainData;
    }

    public FoldMusicInfo() {
        this(null, "UnKnow", false, false, false);
    }

    public final void setExpend(boolean z) {
        this.isExpend = z;
    }

    public final void setInPlayList(boolean z) {
        this.inPlayList = z;
    }

    public final void setMainData(boolean z) {
        this.isMainData = z;
    }

    public final void setSubMusics(List<MDMediaStruct> list) {
        this.subMusics = list;
    }

    public final void setFoldMusicType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.FoldMusicType = str;
    }

    public FoldMusicInfo(List<MDMediaStruct> list, String FoldMusicType, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(FoldMusicType, "FoldMusicType");
        this.subMusics = list;
        this.FoldMusicType = FoldMusicType;
        this.isExpend = z;
        this.inPlayList = z2;
        this.isMainData = z3;
    }
}
