package com.ss.android.ugc.aweme.music.service;

import X.C0GX3;
import android.app.Activity;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicLyricRequest;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest;
import com.ss.android.ugc.aweme.music.uipack.panel.cut.MusicTrimPanelView;
import com.ss.android.ugc.gamora.recorder.musicpanel.RecordMusicPanelScene;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public interface ChooseMusicService {
    MusicTrimPanelView LIZ(RecordMusicPanelScene recordMusicPanelScene);

    void LIZIZ(Activity activity, ChooseMusicLyricRequest chooseMusicLyricRequest, Function1 function1, Function0 function0);

    void LIZJ(Activity activity, ChooseMusicRequest chooseMusicRequest, Function1 function1, Function0 function0);

    void LIZLLL(FragmentActivity fragmentActivity, FrameLayout frameLayout, Object obj, C0GX3 c0gx3, Fragment fragment, ChooseMusicRequest chooseMusicRequest, Function1 function1, Function0 function0);
}
