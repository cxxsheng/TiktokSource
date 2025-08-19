package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentProtectionSettingItem {
    public final String describe;
    public final String mobMode;
    public final int mode;
    public final String title;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentProtectionSettingItem)) {
            return false;
        }
        CommentProtectionSettingItem commentProtectionSettingItem = (CommentProtectionSettingItem) obj;
        return this.mode == commentProtectionSettingItem.mode && Intrinsics.areEqual(this.mobMode, commentProtectionSettingItem.mobMode) && Intrinsics.areEqual(this.title, commentProtectionSettingItem.title) && Intrinsics.areEqual(this.describe, commentProtectionSettingItem.describe);
    }

    public final int hashCode() {
        int i = this.mode * 31;
        String str = this.mobMode;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.describe;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentProtectionSettingItem(mode=");
        sb.append(this.mode);
        sb.append(", mobMode=");
        sb.append(this.mobMode);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", describe=");
        sb.append(this.describe);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.describe;
    }

    public final String LIZIZ() {
        return this.mobMode;
    }

    public final int LIZJ() {
        return this.mode;
    }

    public final String LIZLLL() {
        return this.title;
    }

    public CommentProtectionSettingItem(int i, String str, String str2, String str3) {
        this.mode = i;
        this.mobMode = str;
        this.title = str2;
        this.describe = str3;
    }
}
