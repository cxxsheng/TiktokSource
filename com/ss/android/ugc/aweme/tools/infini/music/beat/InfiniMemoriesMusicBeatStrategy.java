package com.ss.android.ugc.aweme.tools.infini.music.beat;

import X.AbstractC1881540yxB;
import X.C1881550yxC;
import X.C723090SHw;
import X.InterfaceC1881510yx8;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class InfiniMemoriesMusicBeatStrategy extends InfiniStableMusicBeatStrategy {
    public final Function3<AVMusic, InfiniMusicPlayInfo, Boolean, Unit> LJJIIZI;
    public final InterfaceC741680SwN LJJIJ;
    public final long LJJIJIIJI;
    public final long LJJIJIIJIL;

    @Override // com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniStableMusicBeatStrategy
    public final void LJIJJLI() {
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniStableMusicBeatStrategy
    public final void LJJJ() {
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniStableMusicBeatStrategy
    public final long LJJIII() {
        return this.LJJIJIIJI;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniStableMusicBeatStrategy
    public final long LJJIIJZLJL() {
        return this.LJJIJIIJIL;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniStableMusicBeatStrategy
    public final Function3<AVMusic, InfiniMusicPlayInfo, Boolean, Unit> LJJIJIIJI() {
        return this.LJJIIZI;
    }

    @Override // X.InterfaceC1881510yx8
    public final AbstractC1881540yxB getStrategy() {
        return C1881550yxC.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniStableMusicBeatStrategy
    public final List<InterfaceC732090Sgu> LJJIFFI() {
        return this.LJJIJ.getEditor().LJIIJ().LLJ();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniStableMusicBeatStrategy
    public final Function0<Boolean> LJJII() {
        return AFLambdaS335S0000000_37.get$arr$(710);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniStableMusicBeatStrategy
    public final Function1<String, Observable<AVMusic>> LJJIIZ() {
        return AFLambdaS395S0000000_37.get$arr$(126);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniStableMusicBeatStrategy
    public final List<InfiniClipOriginalData> LJJIJ() {
        return this.LJJIJ.getData().getOriginDataList();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniStableMusicBeatStrategy
    public final Function1<InterfaceC1881510yx8, Unit> LJJIJIIJIL() {
        return AFLambdaS395S0000000_37.get$arr$(NitaOptAB.OPEN_ALL);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniStableMusicBeatStrategy, X.InterfaceC1881510yx8
    public final void LIZ() {
        super.LIZ();
        LJJIJLIJ(5);
        C723090SHw musicInfo = this.LIZLLL.getMusicInfo();
        if (musicInfo != null) {
            LJJIJL(musicInfo.LIZ, musicInfo.LIZJ.LIZ, new ALambdaS921S0100000_37(this, 540));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniMemoriesMusicBeatStrategy(FragmentActivity activity, LifecycleOwner lifecycleOwner, InfiniWindowsPreviewApi previewApi, InfiniAudioModel audioData, CreationData creationData, Function1<? super Boolean, Unit> setVolumeMuted, Function3<? super AVMusic, ? super InfiniMusicPlayInfo, ? super Boolean, Unit> playMusic, Function0<Boolean> shouldUpdatePackDuration, InterfaceC741680SwN infiniPack, Function0<Unit> hideMusicBeatLoading) {
        super(activity, lifecycleOwner, previewApi, audioData, creationData, setVolumeMuted, shouldUpdatePackDuration, hideMusicBeatLoading);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(previewApi, "previewApi");
        Intrinsics.checkNotNullParameter(audioData, "audioData");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(setVolumeMuted, "setVolumeMuted");
        Intrinsics.checkNotNullParameter(playMusic, "playMusic");
        Intrinsics.checkNotNullParameter(shouldUpdatePackDuration, "shouldUpdatePackDuration");
        Intrinsics.checkNotNullParameter(infiniPack, "infiniPack");
        Intrinsics.checkNotNullParameter(hideMusicBeatLoading, "hideMusicBeatLoading");
        this.LJJIIZI = playMusic;
        this.LJJIJ = infiniPack;
        this.LJJIJIIJI = PageSessionHandleDelay.DEFAULT;
        this.LJJIJIIJIL = 5000L;
    }
}
