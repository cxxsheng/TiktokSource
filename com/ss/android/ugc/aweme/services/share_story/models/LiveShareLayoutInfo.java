package com.ss.android.ugc.aweme.services.share_story.models;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class LiveShareLayoutInfo {
    public final List<String> avatar;
    public final String nickname;

    public final List<String> getAvatar() {
        return this.avatar;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public LiveShareLayoutInfo(List<String> list, String nickname) {
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        this.avatar = list;
        this.nickname = nickname;
    }
}
