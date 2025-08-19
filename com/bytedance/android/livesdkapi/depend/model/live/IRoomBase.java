package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfoBase;

/* loaded from: classes39.dex */
public interface IRoomBase {
    IEpisodeExtraInfoBase getEpisodeExtra();

    String getIdStr();

    IBaseUser getOwner();

    IRoomSpecificSceneTypeInfo getSceneTypeInfo();

    boolean isLiveTypeAudio();

    void setIdStr(String str);
}
