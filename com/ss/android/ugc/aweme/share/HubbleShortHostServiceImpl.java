package com.ss.android.ugc.aweme.share;

import com.ss.android.ugc.aweme.service.IShortHostService;

/* loaded from: classes38.dex */
public final class HubbleShortHostServiceImpl implements IShortHostService {
    @Override // com.ss.android.ugc.aweme.service.IShortHostService
    public String belong() {
        return "douyin_search";
    }

    @Override // com.ss.android.ugc.aweme.service.IShortHostService
    public String shortenShareHost() {
        return "https://lf.snssdk.com/";
    }
}
