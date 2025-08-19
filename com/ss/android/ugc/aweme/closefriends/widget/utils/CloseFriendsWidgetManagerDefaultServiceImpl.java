package com.ss.android.ugc.aweme.closefriends.widget.utils;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CloseFriendsWidgetManagerDefaultServiceImpl implements ICloseFriendsWidgetManagerService {
    public static volatile CloseFriendsWidgetManagerDefaultServiceImpl LIZ;

    public static CloseFriendsWidgetManagerDefaultServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (CloseFriendsWidgetManagerDefaultServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CloseFriendsWidgetManagerDefaultServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.widget.utils.ICloseFriendsWidgetManagerService
    public final void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setVisibility(0);
    }
}
