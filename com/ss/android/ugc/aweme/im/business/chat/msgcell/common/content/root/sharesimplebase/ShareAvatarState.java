package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharesimplebase;

import X.C05I4;
import X.C0MFH;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareAvatarState extends C05I4 {
    public final String avatarUrl;
    public final UrlModel avatarUrlModel;
    public final C0MFH contentClick;
    public final Integer placeholerImage;
    public final Function0<Unit> reportListener;
    public final boolean show;

    public final ShareAvatarState copy(boolean z, Integer num, String str, UrlModel urlModel, C0MFH c0mfh, Function0<Unit> function0) {
        return new ShareAvatarState(z, num, str, urlModel, c0mfh, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareAvatarState)) {
            return false;
        }
        ShareAvatarState shareAvatarState = (ShareAvatarState) obj;
        return this.show == shareAvatarState.show && Intrinsics.areEqual(this.placeholerImage, shareAvatarState.placeholerImage) && Intrinsics.areEqual(this.avatarUrl, shareAvatarState.avatarUrl) && Intrinsics.areEqual(this.avatarUrlModel, shareAvatarState.avatarUrlModel) && Intrinsics.areEqual(this.contentClick, shareAvatarState.contentClick) && Intrinsics.areEqual(this.reportListener, shareAvatarState.reportListener);
    }

    public int hashCode() {
        int i = (this.show ? 1231 : 1237) * 31;
        Integer num = this.placeholerImage;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.avatarUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        UrlModel urlModel = this.avatarUrlModel;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        C0MFH c0mfh = this.contentClick;
        int iHashCode4 = (iHashCode3 + (c0mfh == null ? 0 : c0mfh.hashCode())) * 31;
        Function0<Unit> function0 = this.reportListener;
        return iHashCode4 + (function0 != null ? function0.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareAvatarState(show=");
        sb.append(this.show);
        sb.append(", placeholerImage=");
        sb.append(this.placeholerImage);
        sb.append(", avatarUrl=");
        sb.append(this.avatarUrl);
        sb.append(", avatarUrlModel=");
        sb.append(this.avatarUrlModel);
        sb.append(", contentClick=");
        sb.append(this.contentClick);
        sb.append(", reportListener=");
        sb.append(this.reportListener);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final UrlModel getAvatarUrlModel() {
        return this.avatarUrlModel;
    }

    public final C0MFH getContentClick() {
        return this.contentClick;
    }

    public final Integer getPlaceholerImage() {
        return this.placeholerImage;
    }

    public final Function0<Unit> getReportListener() {
        return this.reportListener;
    }

    public final boolean getShow() {
        return this.show;
    }

    public ShareAvatarState() {
        this(true, null, null, null, null, null);
    }

    public ShareAvatarState(boolean z, Integer num, String str, UrlModel urlModel, C0MFH c0mfh, Function0<Unit> function0) {
        this.show = z;
        this.placeholerImage = num;
        this.avatarUrl = str;
        this.avatarUrlModel = urlModel;
        this.contentClick = c0mfh;
        this.reportListener = function0;
    }
}
