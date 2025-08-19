package com.bytedance.android.livesdkapi.room.state;

import android.os.Bundle;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* loaded from: classes48.dex */
public interface IRoomState {
    String LIZ();

    boolean LIZIZ();

    String LIZJ();

    int LIZLLL();

    boolean LJ();

    String LJFF();

    String LJI();

    Map<String, String> getAdLiveParams();

    String getAnchorName();

    IImageModel getCartIcon();

    ImageModel getContentLabel();

    ImageModel getCover();

    Map<String, String> getEnterRoomParams();

    Bundle getExtra();

    int getItemType();

    IImageModel getLandscapeCartIcon();

    int getLiveSdkVersion();

    String getLogPb();

    Function0<Integer> getPanelHeight();

    Map<String, String> getReportParams();

    String getRequestId();

    String getRoomAnchorId();

    String getRoomAnchorSecId();

    String getRoomId();

    int getStreamType();

    StreamUrl getStreamUrl();

    String getTitle();

    boolean isAnchor();

    boolean isFollowed();

    boolean isGameRoom();

    Function0<Boolean> isInInteractionGameFun();

    Function0<Boolean> isKtvFun();

    boolean isLogin();

    Function0<Boolean> isLoginFunc();

    boolean isPortrait();

    boolean isReplayOpen();
}
