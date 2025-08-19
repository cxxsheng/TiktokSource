package com.ss.android.ugc.aweme.tools.infini.generictemplate.tarotnodetask;

import X.C0R93;
import X.C0REJ;
import X.C0T42;
import X.C1879590yu2;
import X.C1900810zSG;
import X.C722780SGr;
import X.C740290Su8;
import X.InterfaceC1879520ytv;
import X.InterfaceC725620SRp;
import X.InterfaceC741680SwN;
import X.InterfaceC771310U7i;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.tarotnodetask.MusicBeatNodeTask;
import com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniMemoriesMusicBeatStrategy;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class MusicBeatNodeTask extends C0REJ {
    public final InfiniWindowsPreviewApi a;
    public final C740290Su8 b;
    public final LifecycleOwner c;
    public final InterfaceC725620SRp d;
    public final FragmentActivity e;
    public AVMusic f;
    public InterfaceC771310U7i g;

    @Override // X.C0REJ
    public final void LIZLLL(C0T42 args) {
        Object obj;
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(args, "args");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof AVMusic)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof AVMusic)) {
            next = null;
        }
        this.f = (AVMusic) next;
        Iterator<T> it2 = args.LIZ.iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 == null || (next2 instanceof InterfaceC771310U7i)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (next2 instanceof InterfaceC771310U7i) {
            obj = next2;
        }
        this.g = (InterfaceC771310U7i) obj;
    }

    @Override // X.C0REJ, X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        super.LIZJ(args, nodeCallback);
        if (this.f == null) {
            ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-38, new Throwable("music is null"));
            return;
        }
        if (this.b.LIZ.length() == 0) {
            ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-36, new Throwable("pack uuid is empty"));
            return;
        }
        List list = (List) this.a.uX().getValue();
        Object obj = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((InterfaceC741680SwN) next).getData().getPackComposerId(), this.b.LIZ)) {
                    obj = next;
                    break;
                }
            }
            InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) obj;
            if (interfaceC741680SwN != null) {
                InfiniAudioModel infiniAudioModel = new InfiniAudioModel();
                infiniAudioModel.setMusic(this.f, C722780SGr.LIZ, null);
                final InfiniMemoriesMusicBeatStrategy infiniMemoriesMusicBeatStrategy = new InfiniMemoriesMusicBeatStrategy(this.e, this.c, this.a, infiniAudioModel, new CreationData(), new ALambdaS921S0100000_37(this, 537), (MusicBeatNodeTask$run$strategy$2) new Function3<AVMusic, InfiniMusicPlayInfo, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.tarotnodetask.MusicBeatNodeTask$run$strategy$2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(AVMusic aVMusic, InfiniMusicPlayInfo infiniMusicPlayInfo, Boolean bool) {
                        bool.booleanValue();
                        return Unit.INSTANCE;
                    }
                }, AFLambdaS335S0000000_37.get$arr$(704), interfaceC741680SwN, AFLambdaS335S0000000_37.get$arr$(705));
                AVMusic music = this.f;
                Intrinsics.checkNotNull(music);
                final WaveNode.StartNodeCallback startNodeCallback = (WaveNode.StartNodeCallback) nodeCallback;
                InterfaceC1879520ytv interfaceC1879520ytv = new InterfaceC1879520ytv() { // from class: X.0ysk
                    @Override // X.InterfaceC1879520ytv
                    public final void LIZIZ(AVMusic aVMusic, boolean z) {
                    }

                    @Override // X.InterfaceC1879520ytv
                    public final void LIZ(AVMusic aVMusic, boolean z) {
                        if (z) {
                            infiniMemoriesMusicBeatStrategy.LIZ();
                            if (aVMusic != null) {
                                C0R93 c0r93 = startNodeCallback;
                                MusicBeatNodeTask musicBeatNodeTask = this;
                                c0r93.LIZIZ(aVMusic, false);
                                InterfaceC771310U7i interfaceC771310U7i = musicBeatNodeTask.g;
                                if (interfaceC771310U7i != null) {
                                    interfaceC771310U7i.LJII(aVMusic);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        startNodeCallback.LIZJ(-39, new Throwable("music beat fail"));
                    }
                };
                Intrinsics.checkNotNullParameter(music, "music");
                C1900810zSG.LJIIIIZZ(music);
                CompositeDisposable compositeDisposable = C1879590yu2.LIZ;
                C1879590yu2.LIZLLL(infiniMemoriesMusicBeatStrategy.LIZ, music, interfaceC1879520ytv, false);
                return;
            }
        }
        ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-37, new Throwable("cannot find pack by uuid"));
    }

    public MusicBeatNodeTask(InfiniWindowsPreviewApi previewApi, C740290Su8 packUUID, LifecycleOwner lifecycleOwner, InterfaceC725620SRp interfaceC725620SRp, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(previewApi, "previewApi");
        Intrinsics.checkNotNullParameter(packUUID, "packUUID");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = previewApi;
        this.b = packUUID;
        this.c = lifecycleOwner;
        this.d = interfaceC725620SRp;
        this.e = activity;
    }
}
