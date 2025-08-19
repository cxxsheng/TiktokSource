package com.ss.android.ugc.aweme.feed.model;

import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;

/* loaded from: classes28.dex */
public final class FeedFirstFrameParam extends FeedPlayBaseParam {
    public long curPos;
    public IBaseListFragmentPanel listFragmentPanel;
    public PlayerFirstFrameEvent playerEvent;

    public final long LIZJ() {
        return this.curPos;
    }

    public final PlayerFirstFrameEvent LIZLLL() {
        return this.playerEvent;
    }

    public final IBaseListFragmentPanel getListFragmentPanel() {
        return this.listFragmentPanel;
    }

    public FeedFirstFrameParam(IBaseListFragmentPanel iBaseListFragmentPanel, PlayerFirstFrameEvent playerFirstFrameEvent) {
        String id;
        this.listFragmentPanel = iBaseListFragmentPanel;
        this.playerEvent = playerFirstFrameEvent;
        if (playerFirstFrameEvent != null) {
            id = playerFirstFrameEvent.getId();
        } else {
            id = null;
        }
        LIZIZ(id);
    }
}
