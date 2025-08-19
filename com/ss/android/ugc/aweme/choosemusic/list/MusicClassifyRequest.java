package com.ss.android.ugc.aweme.choosemusic.list;

import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest;
import java.io.Serializable;

/* loaded from: classes22.dex */
public final class MusicClassifyRequest implements Serializable {
    public ChooseMusicRequest chooseMusicRequest;

    public final ChooseMusicRequest getChooseMusicRequest() {
        return this.chooseMusicRequest;
    }

    public final void setChooseMusicRequest(ChooseMusicRequest chooseMusicRequest) {
        this.chooseMusicRequest = chooseMusicRequest;
    }

    public MusicClassifyRequest(ChooseMusicRequest chooseMusicRequest) {
        this.chooseMusicRequest = chooseMusicRequest;
    }
}
