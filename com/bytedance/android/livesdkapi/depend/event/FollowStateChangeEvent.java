package com.bytedance.android.livesdkapi.depend.event;

import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;

/* loaded from: classes34.dex */
public class FollowStateChangeEvent {
    public final IFollowPair LIZ;

    public IFollowPair getFollowPair() {
        return this.LIZ;
    }

    public FollowStateChangeEvent(IFollowPair iFollowPair) {
        this.LIZ = iFollowPair;
    }
}
