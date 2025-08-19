package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicBizExtra;
import com.bytedance.android.livesdk.link.model.ILinkerGame;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBizExtraBridge;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.LinkGameInfo")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkerGame extends FlexModelBase<ILinkerGame> implements ILinkerGame {

    @SerializedName("link_biz_extra")
    public LinkmicBizExtra bizExtra;

    @SerializedName("game_app_id")
    public String gameAppId;

    @SerializedName("game_extra")
    public String gameExtra;

    @SerializedName("init_param")
    public String init_param;

    @SerializedName("open_id")
    public String open_id;

    @Override // com.bytedance.android.livesdk.link.model.ILinkerGame
    public ILinkMicBizExtraBridge getBizExtra() {
        return this.bizExtra;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerGame
    public String getGameAppId() {
        return this.gameAppId;
    }

    public String getGameExtra() {
        return this.gameExtra;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerGame
    public String getGame_extra() {
        return this.gameExtra;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerGame
    public String getInit_param() {
        return this.init_param;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerGame
    public String getOpen_id() {
        return this.open_id;
    }

    public LinkerGame() {
        super(ILinkerGame.class);
    }

    public void setBizExtra(LinkmicBizExtra linkmicBizExtra) {
        this.bizExtra = linkmicBizExtra;
    }

    public void setGameAppId(String str) {
        this.gameAppId = str;
    }

    public void setGameExtra(String str) {
        this.gameExtra = str;
    }

    public void setInit_param(String str) {
        this.init_param = str;
    }

    public void setOpen_id(String str) {
        this.open_id = str;
    }
}
