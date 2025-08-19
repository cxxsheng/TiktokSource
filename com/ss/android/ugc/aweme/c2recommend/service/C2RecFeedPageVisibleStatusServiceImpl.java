package com.ss.android.ugc.aweme.c2recommend.service;

import com.ss.android.ugc.aweme.feed.api.IPageVisibleStatusService;

/* loaded from: classes12.dex */
public final class C2RecFeedPageVisibleStatusServiceImpl implements IPageVisibleStatusService {
    public static volatile C2RecFeedPageVisibleStatusServiceImpl LIZ;

    public static C2RecFeedPageVisibleStatusServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (C2RecFeedPageVisibleStatusServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new C2RecFeedPageVisibleStatusServiceImpl();
                }
            }
        }
        return LIZ;
    }
}
