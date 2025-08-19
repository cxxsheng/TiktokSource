package com.ss.android.ugc.aweme.closefriends.audio.wave;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.closefriends.audio.wave.player.IAudioPlayerContext;
import com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioDataProvider;
import com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioUIProvider;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import kotlin.Pair;

/* loaded from: classes24.dex */
public interface IAudioWaveService {
    QUIModule LIZ();

    IAudioWaveProgressWidget createAudioWaveWidget(ViewGroup viewGroup);

    View.OnClickListener getDefaultClickListener(IAudioPlayerContext iAudioPlayerContext);

    Pair<IAudioDataProvider, IAudioUIProvider> getMomentFeedViewProvider(Context context, IMomentPublishModel iMomentPublishModel);
}
