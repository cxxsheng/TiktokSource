package com.ss.android.ugc.aweme.closefriends.moment.dialog;

import androidx.core.view.ViewCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ShareCommandDialogCloseFriendParams implements Serializable {
    public Aweme aweme;
    public int bgColor;
    public String desc;
    public String enterMethod;
    public String shareChannel;
    public int shareType;

    public final ShareCommandDialogCloseFriendParams copy(int i, String str, String str2, Aweme aweme, int i2, String str3) {
        return new ShareCommandDialogCloseFriendParams(i, str, str2, aweme, i2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareCommandDialogCloseFriendParams)) {
            return false;
        }
        ShareCommandDialogCloseFriendParams shareCommandDialogCloseFriendParams = (ShareCommandDialogCloseFriendParams) obj;
        return this.shareType == shareCommandDialogCloseFriendParams.shareType && Intrinsics.areEqual(this.shareChannel, shareCommandDialogCloseFriendParams.shareChannel) && Intrinsics.areEqual(this.desc, shareCommandDialogCloseFriendParams.desc) && Intrinsics.areEqual(this.aweme, shareCommandDialogCloseFriendParams.aweme) && this.bgColor == shareCommandDialogCloseFriendParams.bgColor && Intrinsics.areEqual(this.enterMethod, shareCommandDialogCloseFriendParams.enterMethod);
    }

    public int hashCode() {
        int i = this.shareType * 31;
        String str = this.shareChannel;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.desc;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Aweme aweme = this.aweme;
        int iHashCode3 = (((iHashCode2 + (aweme == null ? 0 : aweme.hashCode())) * 31) + this.bgColor) * 31;
        String str3 = this.enterMethod;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareCommandDialogCloseFriendParams(shareType=");
        sb.append(this.shareType);
        sb.append(", shareChannel=");
        sb.append(this.shareChannel);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(", aweme=");
        sb.append(this.aweme);
        sb.append(", bgColor=");
        sb.append(this.bgColor);
        sb.append(", enterMethod=");
        sb.append(this.enterMethod);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final int getBgColor() {
        return this.bgColor;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getShareChannel() {
        return this.shareChannel;
    }

    public final int getShareType() {
        return this.shareType;
    }

    public ShareCommandDialogCloseFriendParams() {
        this(7, null, null, null, ViewCompat.MEASURED_STATE_MASK, null);
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setBgColor(int i) {
        this.bgColor = i;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setShareChannel(String str) {
        this.shareChannel = str;
    }

    public final void setShareType(int i) {
        this.shareType = i;
    }

    public ShareCommandDialogCloseFriendParams(int i, String str, String str2, Aweme aweme, int i2, String str3) {
        this.shareType = i;
        this.shareChannel = str;
        this.desc = str2;
        this.aweme = aweme;
        this.bgColor = i2;
        this.enterMethod = str3;
    }
}
