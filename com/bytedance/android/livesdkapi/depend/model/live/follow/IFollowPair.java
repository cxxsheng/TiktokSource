package com.bytedance.android.livesdkapi.depend.model.live.follow;

/* loaded from: classes34.dex */
public interface IFollowPair {

    public enum Type {
        Default,
        FromWeb
    }

    int getFollowStatus();

    long getRoomId();

    String getSecUserId();

    String getUserIdString();
}
