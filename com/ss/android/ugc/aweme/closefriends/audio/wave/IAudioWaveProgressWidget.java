package com.ss.android.ugc.aweme.closefriends.audio.wave;

import com.ss.android.ugc.aweme.closefriends.audio.wave.player.IAudioPlayerContext;
import com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioDataProvider;
import com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioUIProvider;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioControlView;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioViewContext;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;

/* loaded from: classes24.dex */
public interface IAudioWaveProgressWidget {
    void bindPlayControlView(IAudioControlView iAudioControlView);

    IAudioPlayerContext bindPlayer(IMomentPublishModel iMomentPublishModel);

    IAudioViewContext bindUI(IAudioDataProvider iAudioDataProvider, IAudioUIProvider iAudioUIProvider);
}
