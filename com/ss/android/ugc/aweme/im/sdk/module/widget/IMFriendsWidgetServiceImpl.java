package com.ss.android.ugc.aweme.im.sdk.module.widget;

import com.ss.android.ugc.aweme.im.service.widget.IIMFriendsWidgetService;

/* loaded from: classes12.dex */
public final class IMFriendsWidgetServiceImpl implements IIMFriendsWidgetService {
    public static volatile IMFriendsWidgetServiceImpl LIZ;

    public static IMFriendsWidgetServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (IMFriendsWidgetServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new IMFriendsWidgetServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.widget.IIMFriendsWidgetService
    public final void LIZ() {
    }
}
