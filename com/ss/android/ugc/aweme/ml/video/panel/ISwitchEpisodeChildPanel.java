package com.ss.android.ugc.aweme.ml.video.panel;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;

/* loaded from: classes14.dex */
public class ISwitchEpisodeChildPanel extends Fragment implements QViewModelOwner {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
    public final ViewModelProvider.NewInstanceFactory d = new ViewModelProvider.NewInstanceFactory();

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return this.d;
    }
}
