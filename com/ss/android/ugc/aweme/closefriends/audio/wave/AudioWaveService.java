package com.ss.android.ugc.aweme.closefriends.audio.wave;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.closefriends.audio.wave.player.IAudioPlayerContext;
import com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioDataProvider;
import com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioUIProvider;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class AudioWaveService implements IAudioWaveService {
    public static final AudioWaveService INSTANCE = new AudioWaveService();
    public final /* synthetic */ IAudioWaveService LIZ;

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.IAudioWaveService
    public final QUIModule LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.IAudioWaveService
    public IAudioWaveProgressWidget createAudioWaveWidget(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        return this.LIZ.createAudioWaveWidget(container);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.IAudioWaveService
    public View.OnClickListener getDefaultClickListener(IAudioPlayerContext playerContext) {
        Intrinsics.checkNotNullParameter(playerContext, "playerContext");
        return this.LIZ.getDefaultClickListener(playerContext);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.IAudioWaveService
    public Pair<IAudioDataProvider, IAudioUIProvider> getMomentFeedViewProvider(Context context, IMomentPublishModel publishModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        return this.LIZ.getMomentFeedViewProvider(context, publishModel);
    }

    public AudioWaveService() {
        IAudioWaveService iAudioWaveServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAudioWaveService.class, false);
        if (serviceFromMap != null) {
            iAudioWaveServiceLIZIZ = (IAudioWaveService) serviceFromMap;
        } else {
            iAudioWaveServiceLIZIZ = AudioWaveServiceImpl.LIZIZ();
        }
        this.LIZ = iAudioWaveServiceLIZIZ;
    }
}
