package com.ss.android.ugc.aweme.minigame_api.merge.depend;

import android.content.Context;

/* loaded from: classes19.dex */
public interface IMergeMiniGameGardenTaskDepend {

    public interface OnGardenDialogDismissListener {
        void onDismiss(boolean z, String str);
    }

    boolean applyContactsPermission();

    boolean checkContactsGrantStatus();

    void openRecommendFriends(Context context, OnGardenDialogDismissListener onGardenDialogDismissListener);
}
