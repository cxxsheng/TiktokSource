package com.bytedance.android.livesdkapi.depend.live;

import android.content.Context;

/* loaded from: classes34.dex */
public interface IAnchorBacktrackService {

    /* loaded from: classes46.dex */
    public enum State {
        IDLE,
        BACKTRACK_DOING,
        BACKTRACK_DONE,
        DOWNLOAD,
        SAVE_DRAFT,
        DONE
    }

    void LIZIZ();

    int LIZJ();

    void LIZLLL();

    void LJ(Context context, String str);

    String LJFF();

    void LJI(Context context);

    long getDuration();

    State getState();

    void release();
}
