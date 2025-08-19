package com.ss.android.ugc.aweme.feed.model;

import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public class FeedPlayReadyParam extends FeedPlayBaseParam {
    public Integer adPlayTimes = null;
    public Long currentPosition;
    public IFeedViewHolder feedViewHolder;
    public JSONObject getMobBaseJsonObject;
    public Boolean isDetail;
    public PlayerEvent playerEvent;
    public String reactSessionId;
    public int videoPlayAction;

    public final Integer LIZJ() {
        return this.adPlayTimes;
    }

    public final Long LIZLLL() {
        return this.currentPosition;
    }

    public final IFeedViewHolder LJ() {
        return this.feedViewHolder;
    }

    public final JSONObject LJFF() {
        return this.getMobBaseJsonObject;
    }

    public final PlayerEvent LJI() {
        return this.playerEvent;
    }

    public final String LJII() {
        return this.reactSessionId;
    }

    public final void LJIIIIZZ(Integer num) {
        this.adPlayTimes = num;
    }

    public final void LJIIIZ(IFeedViewHolder iFeedViewHolder) {
        this.feedViewHolder = iFeedViewHolder;
    }

    public final void LJIIJ(int i) {
        this.videoPlayAction = i;
    }

    public FeedPlayReadyParam(PlayerEvent playerEvent, String str, Long l, Boolean bool, JSONObject jSONObject) {
        this.playerEvent = playerEvent;
        this.reactSessionId = str;
        this.currentPosition = l;
        this.isDetail = bool;
        this.getMobBaseJsonObject = jSONObject;
        LIZIZ(playerEvent != null ? playerEvent.LIZ : null);
    }
}
