package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive;

import X.C05I4;
import X.C1746200vQt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class LiveAnchorInfoState extends C05I4 {
    public final String anchorName;
    public final UrlModel avatarUrlModel;
    public final String callId;
    public final boolean canShow;
    public final C1746200vQt preloadAvatarData;
    public final boolean showLivePendantInfo;

    public final LiveAnchorInfoState copy(String str, C1746200vQt c1746200vQt, UrlModel urlModel, String str2, boolean z, boolean z2) {
        return new LiveAnchorInfoState(str, c1746200vQt, urlModel, str2, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveAnchorInfoState)) {
            return false;
        }
        LiveAnchorInfoState liveAnchorInfoState = (LiveAnchorInfoState) obj;
        return Intrinsics.areEqual(this.anchorName, liveAnchorInfoState.anchorName) && Intrinsics.areEqual(this.preloadAvatarData, liveAnchorInfoState.preloadAvatarData) && Intrinsics.areEqual(this.avatarUrlModel, liveAnchorInfoState.avatarUrlModel) && Intrinsics.areEqual(this.callId, liveAnchorInfoState.callId) && this.canShow == liveAnchorInfoState.canShow && this.showLivePendantInfo == liveAnchorInfoState.showLivePendantInfo;
    }

    public int hashCode() {
        String str = this.anchorName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C1746200vQt c1746200vQt = this.preloadAvatarData;
        int iHashCode2 = (iHashCode + (c1746200vQt == null ? 0 : c1746200vQt.hashCode())) * 31;
        UrlModel urlModel = this.avatarUrlModel;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str2 = this.callId;
        return ((((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.canShow ? 1231 : 1237)) * 31) + (this.showLivePendantInfo ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveAnchorInfoState(anchorName=");
        sb.append(this.anchorName);
        sb.append(", preloadAvatarData=");
        sb.append(this.preloadAvatarData);
        sb.append(", avatarUrlModel=");
        sb.append(this.avatarUrlModel);
        sb.append(", callId=");
        sb.append(this.callId);
        sb.append(", canShow=");
        sb.append(this.canShow);
        sb.append(", showLivePendantInfo=");
        sb.append(this.showLivePendantInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAnchorName() {
        return this.anchorName;
    }

    public final UrlModel getAvatarUrlModel() {
        return this.avatarUrlModel;
    }

    public final String getCallId() {
        return this.callId;
    }

    public final boolean getCanShow() {
        return this.canShow;
    }

    public final C1746200vQt getPreloadAvatarData() {
        return this.preloadAvatarData;
    }

    public final boolean getShowLivePendantInfo() {
        return this.showLivePendantInfo;
    }

    public LiveAnchorInfoState() {
        this(null, null, null, "", true, false);
    }

    public LiveAnchorInfoState(String str, C1746200vQt c1746200vQt, UrlModel urlModel, String str2, boolean z, boolean z2) {
        this.anchorName = str;
        this.preloadAvatarData = c1746200vQt;
        this.avatarUrlModel = urlModel;
        this.callId = str2;
        this.canShow = z;
        this.showLivePendantInfo = z2;
    }
}
