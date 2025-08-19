package com.ss.android.ugc.aweme.closefriends.widget;

/* loaded from: classes12.dex */
public final class CloseFriendsWidgetServiceImpl implements ICloseFriendsWidgetService {
    public static volatile CloseFriendsWidgetServiceImpl LIZ;

    public static CloseFriendsWidgetServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (CloseFriendsWidgetServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CloseFriendsWidgetServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.widget.ICloseFriendsWidgetService
    public final void LIZ() {
    }
}
