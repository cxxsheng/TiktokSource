package com.ss.android.ugc.aweme.minigame_api.merge.services.mgl;

import android.view.KeyEvent;

/* loaded from: classes50.dex */
public interface ISocialMiniGame {
    void destroy();

    ISocialGameMessageChannel getMessageChannel();

    boolean onKeyDown(int i, KeyEvent keyEvent);

    void pause();

    void resume();

    void setOnCloseClickListener(ISocialGameCloseListener iSocialGameCloseListener);

    void tryFinishApp();
}
