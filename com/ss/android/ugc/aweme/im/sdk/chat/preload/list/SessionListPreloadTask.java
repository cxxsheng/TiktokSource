package com.ss.android.ugc.aweme.im.sdk.chat.preload.list;

import com.ss.android.ugc.aweme.lego.WorkType;

/* loaded from: classes21.dex */
public final class SessionListPreloadTask extends BaseSessionListPreloadTask {
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.preload.list.BaseSessionListPreloadTask
    public final String LIZ() {
        return "normal way";
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }
}
