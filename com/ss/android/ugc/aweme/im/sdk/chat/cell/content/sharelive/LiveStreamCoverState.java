package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive;

import X.C05I4;
import X.C0MXR;
import X.C1746200vQt;
import X.InterfaceC909240Zex;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class LiveStreamCoverState extends C05I4 {
    public final ShareLiveContent content;
    public final C1746200vQt coverPreloadData;
    public final UrlModel coverUrlModel;
    public final C0MXR<? extends BaseContent> data;
    public final InterfaceC909240Zex livePlayHelper;
    public final SessionInfo mSessionInfo;
    public final Message msg;
    public final Integer typeForMob;

    public final LiveStreamCoverState copy(Message message, ShareLiveContent shareLiveContent, C0MXR<? extends BaseContent> c0mxr, SessionInfo sessionInfo, C1746200vQt c1746200vQt, UrlModel urlModel, Integer num, InterfaceC909240Zex interfaceC909240Zex) {
        return new LiveStreamCoverState(message, shareLiveContent, c0mxr, sessionInfo, c1746200vQt, urlModel, num, interfaceC909240Zex);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveStreamCoverState)) {
            return false;
        }
        LiveStreamCoverState liveStreamCoverState = (LiveStreamCoverState) obj;
        return Intrinsics.areEqual(this.msg, liveStreamCoverState.msg) && Intrinsics.areEqual(this.content, liveStreamCoverState.content) && Intrinsics.areEqual(this.data, liveStreamCoverState.data) && Intrinsics.areEqual(this.mSessionInfo, liveStreamCoverState.mSessionInfo) && Intrinsics.areEqual(this.coverPreloadData, liveStreamCoverState.coverPreloadData) && Intrinsics.areEqual(this.coverUrlModel, liveStreamCoverState.coverUrlModel) && Intrinsics.areEqual(this.typeForMob, liveStreamCoverState.typeForMob) && Intrinsics.areEqual(this.livePlayHelper, liveStreamCoverState.livePlayHelper);
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        ShareLiveContent shareLiveContent = this.content;
        int iHashCode2 = (iHashCode + (shareLiveContent == null ? 0 : shareLiveContent.hashCode())) * 31;
        C0MXR<? extends BaseContent> c0mxr = this.data;
        int iHashCode3 = (iHashCode2 + (c0mxr == null ? 0 : c0mxr.hashCode())) * 31;
        SessionInfo sessionInfo = this.mSessionInfo;
        int iHashCode4 = (iHashCode3 + (sessionInfo == null ? 0 : sessionInfo.hashCode())) * 31;
        C1746200vQt c1746200vQt = this.coverPreloadData;
        int iHashCode5 = (iHashCode4 + (c1746200vQt == null ? 0 : c1746200vQt.hashCode())) * 31;
        UrlModel urlModel = this.coverUrlModel;
        int iHashCode6 = (iHashCode5 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        Integer num = this.typeForMob;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        InterfaceC909240Zex interfaceC909240Zex = this.livePlayHelper;
        return iHashCode7 + (interfaceC909240Zex != null ? interfaceC909240Zex.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamCoverState(msg=");
        sb.append(this.msg);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", mSessionInfo=");
        sb.append(this.mSessionInfo);
        sb.append(", coverPreloadData=");
        sb.append(this.coverPreloadData);
        sb.append(", coverUrlModel=");
        sb.append(this.coverUrlModel);
        sb.append(", typeForMob=");
        sb.append(this.typeForMob);
        sb.append(", livePlayHelper=");
        sb.append(this.livePlayHelper);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ShareLiveContent getContent() {
        return this.content;
    }

    public final C1746200vQt getCoverPreloadData() {
        return this.coverPreloadData;
    }

    public final UrlModel getCoverUrlModel() {
        return this.coverUrlModel;
    }

    public final C0MXR<? extends BaseContent> getData() {
        return this.data;
    }

    public final InterfaceC909240Zex getLivePlayHelper() {
        return this.livePlayHelper;
    }

    public final SessionInfo getMSessionInfo() {
        return this.mSessionInfo;
    }

    public final Message getMsg() {
        return this.msg;
    }

    public final Integer getTypeForMob() {
        return this.typeForMob;
    }

    public LiveStreamCoverState() {
        this(null, null, null, null, null, null, null, null);
    }

    public LiveStreamCoverState(Message message, ShareLiveContent shareLiveContent, C0MXR<? extends BaseContent> c0mxr, SessionInfo sessionInfo, C1746200vQt c1746200vQt, UrlModel urlModel, Integer num, InterfaceC909240Zex interfaceC909240Zex) {
        this.msg = message;
        this.content = shareLiveContent;
        this.data = c0mxr;
        this.mSessionInfo = sessionInfo;
        this.coverPreloadData = c1746200vQt;
        this.coverUrlModel = urlModel;
        this.typeForMob = num;
        this.livePlayHelper = interfaceC909240Zex;
    }
}
