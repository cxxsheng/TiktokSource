package com.ss.android.ugc.aweme.tools.infini.music.beat;

import X.AbstractC1881540yxB;
import X.C1881550yxC;
import X.InterfaceC1881510yx8;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniScenario;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class InfiniSingleMusicBeatStrategy extends InfiniStableMusicBeatStrategy {
    public final InterfaceC741680SwN LJJIIZI;
    public final Function1<String, Observable<AVMusic>> LJJIJ;
    public final Function3<AVMusic, InfiniMusicPlayInfo, Boolean, Unit> LJJIJIIJI;
    public final InfiniScenario LJJIJIIJIL;
    public final Function1<InterfaceC1881510yx8, Unit> LJJIJIL;
    public final Function0<Boolean> LJJIJL;
    public final long LJJIJLIJ;
    public final long LJJIL;

    @Override // com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniStableMusicBeatStrategy
    public final void LJIJJLI() {
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniStableMusicBeatStrategy
    public final void LJJJ() {
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniStableMusicBeatStrategy
    public final Function0<Boolean> LJJII() {
        return this.LJJIJL;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniStableMusicBeatStrategy
    public final long LJJIII() {
        return this.LJJIJLIJ;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniStableMusicBeatStrategy
    public final long LJJIIJZLJL() {
        return this.LJJIL;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniStableMusicBeatStrategy
    public final Function1<String, Observable<AVMusic>> LJJIIZ() {
        return this.LJJIJ;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniStableMusicBeatStrategy
    public final Function3<AVMusic, InfiniMusicPlayInfo, Boolean, Unit> LJJIJIIJI() {
        return this.LJJIJIIJI;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniStableMusicBeatStrategy
    public final Function1<InterfaceC1881510yx8, Unit> LJJIJIIJIL() {
        return this.LJJIJIL;
    }

    @Override // X.InterfaceC1881510yx8
    public final AbstractC1881540yxB getStrategy() {
        return C1881550yxC.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniStableMusicBeatStrategy
    public final List<InterfaceC732090Sgu> LJJIFFI() {
        return this.LJJIIZI.getEditor().LJIIJ().LLJ();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniStableMusicBeatStrategy
    public final List<InfiniClipOriginalData> LJJIJ() {
        return this.LJJIIZI.getData().getOriginDataList();
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x020d  */
    @Override // com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniStableMusicBeatStrategy, X.InterfaceC1881510yx8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 641
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniSingleMusicBeatStrategy.LIZ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniSingleMusicBeatStrategy(FragmentActivity activity, LifecycleOwner lifeCycleOwner, InfiniWindowsPreviewApi previewApi, InfiniAudioModel audioData, InterfaceC741680SwN infiniPack, Function1<? super String, ? extends Observable<AVMusic>> loadMusic, Function3<? super AVMusic, ? super InfiniMusicPlayInfo, ? super Boolean, Unit> playMusic, CreationData creationData, Function1<? super Boolean, Unit> setVolumeMuted, Function0<Boolean> shouldUpdatePackDuration, InfiniScenario scenario, Function1<? super InterfaceC1881510yx8, Unit> showCancelableToast, Function0<Boolean> currentBeatState, Function0<Unit> hideMusicBeatLoading) {
        super(activity, lifeCycleOwner, previewApi, audioData, creationData, setVolumeMuted, shouldUpdatePackDuration, hideMusicBeatLoading);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        Intrinsics.checkNotNullParameter(previewApi, "previewApi");
        Intrinsics.checkNotNullParameter(audioData, "audioData");
        Intrinsics.checkNotNullParameter(infiniPack, "infiniPack");
        Intrinsics.checkNotNullParameter(loadMusic, "loadMusic");
        Intrinsics.checkNotNullParameter(playMusic, "playMusic");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(setVolumeMuted, "setVolumeMuted");
        Intrinsics.checkNotNullParameter(shouldUpdatePackDuration, "shouldUpdatePackDuration");
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        Intrinsics.checkNotNullParameter(showCancelableToast, "showCancelableToast");
        Intrinsics.checkNotNullParameter(currentBeatState, "currentBeatState");
        Intrinsics.checkNotNullParameter(hideMusicBeatLoading, "hideMusicBeatLoading");
        this.LJJIIZI = infiniPack;
        this.LJJIJ = loadMusic;
        this.LJJIJIIJI = playMusic;
        this.LJJIJIIJIL = scenario;
        this.LJJIJIL = showCancelableToast;
        this.LJJIJL = currentBeatState;
        this.LJJIJLIJ = PageSessionHandleDelay.DEFAULT;
        this.LJJIL = 5000L;
    }
}
