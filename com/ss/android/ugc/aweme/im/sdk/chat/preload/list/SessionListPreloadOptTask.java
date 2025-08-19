package com.ss.android.ugc.aweme.im.sdk.chat.preload.list;

import com.ss.android.ugc.aweme.lego.WorkType;

/* loaded from: classes21.dex */
public final class SessionListPreloadOptTask extends BaseSessionListPreloadTask {
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.preload.list.BaseSessionListPreloadTask
    public final String LIZ() {
        return "opt_way";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.preload.list.BaseSessionListPreloadTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final String key() {
        return "im_init";
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }
}
