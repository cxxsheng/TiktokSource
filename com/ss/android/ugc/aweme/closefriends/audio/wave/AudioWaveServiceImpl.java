package com.ss.android.ugc.aweme.closefriends.audio.wave;

import X.C0WF5;
import X.C1400800mRn;
import X.C1406500maz;
import X.C1406520mb1;
import X.C2396891IlY;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.closefriends.audio.wave.player.IAudioPlayerContext;
import com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioDataProvider;
import com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioUIProvider;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.storyflow.Story2AudioCardModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class AudioWaveServiceImpl implements IAudioWaveService {
    public static volatile AudioWaveServiceImpl LIZ;

    public static AudioWaveServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (AudioWaveServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AudioWaveServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.IAudioWaveService
    public final QUIModule LIZ() {
        return new Story2AudioCardModule();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.IAudioWaveService
    public final IAudioWaveProgressWidget createAudioWaveWidget(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        return new C1406500maz(container);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.IAudioWaveService
    public final View.OnClickListener getDefaultClickListener(IAudioPlayerContext playerContext) {
        Intrinsics.checkNotNullParameter(playerContext, "playerContext");
        return new C0WF5(playerContext);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.IAudioWaveService
    public final Pair<IAudioDataProvider, IAudioUIProvider> getMomentFeedViewProvider(Context context, IMomentPublishModel publishModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        C2396891IlY c2396891IlY = new C2396891IlY(publishModel);
        return TuplesKt.to(new C1400800mRn(context, c2396891IlY), new C1406520mb1(context, c2396891IlY));
    }
}
