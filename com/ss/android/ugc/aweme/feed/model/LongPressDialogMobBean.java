package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LongPressDialogMobBean {
    public String btmPageId;
    public int contentCount;
    public int currentIndex;
    public String fromGroupId;
    public int fromIndex;
    public boolean isAutoPlay;
    public String searchId;
    public String searchKeyword;
    public String searchResultId;

    public LongPressDialogMobBean() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LongPressDialogMobBean)) {
            return false;
        }
        LongPressDialogMobBean longPressDialogMobBean = (LongPressDialogMobBean) obj;
        return this.contentCount == longPressDialogMobBean.contentCount && this.currentIndex == longPressDialogMobBean.currentIndex && this.fromIndex == longPressDialogMobBean.fromIndex && this.isAutoPlay == longPressDialogMobBean.isAutoPlay && Intrinsics.areEqual(this.searchId, longPressDialogMobBean.searchId);
    }

    public final int hashCode() {
        int i = ((((((this.contentCount * 31) + this.currentIndex) * 31) + this.fromIndex) * 31) + (this.isAutoPlay ? 1231 : 1237)) * 31;
        String str = this.searchId;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LongPressDialogMobBean(contentCount=");
        sb.append(this.contentCount);
        sb.append(", currentIndex=");
        sb.append(this.currentIndex);
        sb.append(", fromIndex=");
        sb.append(this.fromIndex);
        sb.append(", isAutoPlay=");
        sb.append(this.isAutoPlay);
        sb.append(", searchId=");
        sb.append(this.searchId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.btmPageId;
    }

    public final String LIZIZ() {
        return this.fromGroupId;
    }

    public final String LIZJ() {
        return this.searchId;
    }

    public final String LIZLLL() {
        return this.searchKeyword;
    }

    public final String LJ() {
        return this.searchResultId;
    }

    public final void LJFF(String str) {
        this.btmPageId = str;
    }

    public final void LJI(String str) {
        this.fromGroupId = str;
    }

    public final void LJII(String str) {
        this.searchId = str;
    }

    public final void LJIIIIZZ(String str) {
        this.searchKeyword = str;
    }

    public final void LJIIIZ(String str) {
        this.searchResultId = str;
    }

    public /* synthetic */ LongPressDialogMobBean(int i) {
        this(0, 0, 0, "", true);
    }

    public LongPressDialogMobBean(int i, int i2, int i3, String str, boolean z) {
        this.contentCount = i;
        this.currentIndex = i2;
        this.fromIndex = i3;
        this.isAutoPlay = z;
        this.searchId = str;
        this.fromGroupId = "";
        this.searchKeyword = "";
        this.searchResultId = "";
        this.btmPageId = "";
    }
}
