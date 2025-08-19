package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.achievefriendavatar;

import X.C05I4;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AchieveFriendAvatarState extends C05I4 {
    public final boolean animated;
    public final UrlModel meAvatar;
    public final boolean newStyle;
    public final UrlModel peerAvatar;
    public final CharSequence subTips;
    public final String tips;

    public final AchieveFriendAvatarState copy(UrlModel urlModel, UrlModel urlModel2, String str, CharSequence charSequence, boolean z, boolean z2) {
        return new AchieveFriendAvatarState(urlModel, urlModel2, str, charSequence, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AchieveFriendAvatarState)) {
            return false;
        }
        AchieveFriendAvatarState achieveFriendAvatarState = (AchieveFriendAvatarState) obj;
        return Intrinsics.areEqual(this.peerAvatar, achieveFriendAvatarState.peerAvatar) && Intrinsics.areEqual(this.meAvatar, achieveFriendAvatarState.meAvatar) && Intrinsics.areEqual(this.tips, achieveFriendAvatarState.tips) && Intrinsics.areEqual(this.subTips, achieveFriendAvatarState.subTips) && this.animated == achieveFriendAvatarState.animated && this.newStyle == achieveFriendAvatarState.newStyle;
    }

    public int hashCode() {
        UrlModel urlModel = this.peerAvatar;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        UrlModel urlModel2 = this.meAvatar;
        int iHashCode2 = (iHashCode + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        String str = this.tips;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        CharSequence charSequence = this.subTips;
        return ((((iHashCode3 + (charSequence != null ? charSequence.hashCode() : 0)) * 31) + (this.animated ? 1231 : 1237)) * 31) + (this.newStyle ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AchieveFriendAvatarState(peerAvatar=");
        sb.append(this.peerAvatar);
        sb.append(", meAvatar=");
        sb.append(this.meAvatar);
        sb.append(", tips=");
        sb.append(this.tips);
        sb.append(", subTips=");
        sb.append((Object) this.subTips);
        sb.append(", animated=");
        sb.append(this.animated);
        sb.append(", newStyle=");
        sb.append(this.newStyle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getAnimated() {
        return this.animated;
    }

    public final UrlModel getMeAvatar() {
        return this.meAvatar;
    }

    public final boolean getNewStyle() {
        return this.newStyle;
    }

    public final UrlModel getPeerAvatar() {
        return this.peerAvatar;
    }

    public final CharSequence getSubTips() {
        return this.subTips;
    }

    public final String getTips() {
        return this.tips;
    }

    public AchieveFriendAvatarState() {
        this(null, null, null, null, false, false);
    }

    public AchieveFriendAvatarState(UrlModel urlModel, UrlModel urlModel2, String str, CharSequence charSequence, boolean z, boolean z2) {
        this.peerAvatar = urlModel;
        this.meAvatar = urlModel2;
        this.tips = str;
        this.subTips = charSequence;
        this.animated = z;
        this.newStyle = z2;
    }
}
