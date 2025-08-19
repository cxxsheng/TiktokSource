package com.ss.android.ugc.aweme.plugin.xground.player.api;

import android.content.res.Configuration;
import android.view.KeyEvent;
import android.view.View;

/* loaded from: classes22.dex */
public interface CloudGamePlayer {

    public interface Host {
        void exitGame(boolean z);

        void reStart(CloudGameInfo cloudGameInfo);

        void reserveGame(CloudGameInfo cloudGameInfo);
    }

    void bindHost(Host host);

    void dispatchKeyEvent(KeyEvent keyEvent);

    View getView();

    boolean onBackPressed();

    void onConfigurationChanged(Configuration configuration);

    void reEnterCloudGame();

    void resetCloudGameInfo(CloudGameInfo cloudGameInfo);

    void showReserveView(CloudGameInfo cloudGameInfo);

    void unBindHost();
}
