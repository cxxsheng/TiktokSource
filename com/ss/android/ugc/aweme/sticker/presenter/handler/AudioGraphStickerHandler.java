package com.ss.android.ugc.aweme.sticker.presenter.handler;

import X.C0R6E;
import X.C0R6F;
import X.C0R6Q;
import X.C0R6W;
import X.C0R6X;
import X.C0RQ2;
import X.C0RQX;
import X.C512470JwY;
import X.C699860RQn;
import X.C700330RSi;
import X.InterfaceC699930RQu;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.shortvideo.sticker.AudioGraph;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.ugc.aweme.creation.camera.AutoPlayType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AudioGraphStickerHandler extends C0RQ2 implements ByteXGenericLifecycleObserver {
    public static AudioGraph q;
    public static boolean r;
    public static boolean s;
    public final LifecycleOwner b;
    public final MicStickerAudioController c;
    public final C0R6F d;
    public final boolean e;
    public final Function0<Boolean> f;
    public final Function0<Boolean> g;
    public final Function0<Boolean> h;
    public final Function0<Unit> i;
    public final Function0<Unit> j;
    public final Function1<AudioGraphParams, Unit> k;
    public final Function0<Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public final Function0<Unit> f12794m;
    public final Function0<Boolean> n;
    public final AutoPlayType o;
    public final MutableLiveData<C700330RSi> p;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        this.j.invoke();
    }

    @Override // X.C0RQ2
    public final void LJ() {
        AutoPlayType autoPlayType = this.o;
        if (autoPlayType == null || autoPlayType == AutoPlayType.AUTO_PLAY_TYPE_DEFAULT) {
            this.j.invoke();
        }
        this.k.invoke(new AudioGraphParams(false, false, false, false));
        C0R6Q.LIZIZ(false);
        s = false;
        AudioGraph audioGraph = q;
        if (audioGraph != null && audioGraph.enableMic()) {
            this.c.LIZ(C0R6W.LIZ);
        }
        q = null;
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        AudioGraph audioGraph = (AudioGraph) GsonProtectorUtils.fromJson(CukaieManifest.LJ(), C699860RQn.LIZLLL(session.LIZ.getSdkExtra(), "audio_graph"), AudioGraph.class);
        if (audioGraph != null) {
            q = audioGraph;
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AudioGraph name ");
            sb.append(session.LIZ.getName());
            sb.append(", mic ");
            sb.append(audioGraph.enableMic());
            sb.append(", music ");
            sb.append(audioGraph.enableMusic());
            sb.append(", output ");
            sb.append(audioGraph.getUseOutput());
            sb.append(", defaultDisableMic ");
            sb.append(C0RQX.LIZ(session.LIZ));
            interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
            return true;
        }
        return false;
    }

    public final void LJIIIZ(C700330RSi c700330RSi) {
        boolean z;
        boolean zBooleanValue;
        boolean z2;
        Boolean useOutput;
        if (this.f.invoke().booleanValue() && !C699860RQn.LJIIJJI(c700330RSi.LIZ) && !C0RQX.LIZ(c700330RSi.LIZ) && this.n.invoke().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        C0R6Q.LIZIZ(z);
        s = this.g.invoke().booleanValue();
        this.j.invoke();
        Function1<AudioGraphParams, Unit> function1 = this.k;
        String effectId = c700330RSi.LIZ.getEffectId();
        AudioGraph audioGraph = q;
        if (audioGraph != null && (useOutput = audioGraph.getUseOutput()) != null) {
            zBooleanValue = useOutput.booleanValue();
        } else {
            zBooleanValue = false;
        }
        function1.invoke(new AudioGraphParams(effectId, zBooleanValue, true, C0R6Q.LIZ(), s));
        this.l.invoke();
        this.f12794m.invoke();
        AudioGraph audioGraph2 = q;
        if (audioGraph2 != null && audioGraph2.enableMic()) {
            MicStickerAudioController micStickerAudioController = this.c;
            Effect effect = c700330RSi.LIZ;
            C0R6X c0r6x = C0R6X.LIZ;
            if (!C699860RQn.LJIIJJI(effect) && !C0RQX.LIZ(c700330RSi.LIZ)) {
                z2 = true;
            } else {
                z2 = false;
            }
            MicStickerAudioController.LJ(micStickerAudioController, effect, c0r6x, z2, 12);
        }
        AudioGraph audioGraph3 = q;
        if (audioGraph3 != null && audioGraph3.enableMusic()) {
            this.d.LIZ(c700330RSi.LIZ);
        }
        if (q != null && this.h.invoke().booleanValue()) {
            this.i.invoke();
        }
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        if (this.e) {
            this.p.setValue(session);
        } else {
            LJIIIZ(session);
        }
    }

    public static void LJIIIIZZ(AudioGraphStickerHandler audioGraphStickerHandler, Boolean bool, Boolean bool2, int i) {
        boolean zAreEqual;
        boolean zLIZ;
        boolean zBooleanValue;
        if ((i & 1) != 0) {
            bool = null;
        }
        if ((i & 2) != 0) {
            bool2 = null;
        }
        boolean z = false;
        if (q != null) {
            if (bool == null && bool2 == null) {
                return;
            }
            if (Intrinsics.areEqual(bool, Boolean.valueOf(C0R6Q.LIZ())) && Intrinsics.areEqual(bool2, Boolean.valueOf(s))) {
                return;
            }
            Function1<AudioGraphParams, Unit> function1 = audioGraphStickerHandler.k;
            AudioGraph audioGraph = q;
            if (audioGraph != null) {
                zAreEqual = Intrinsics.areEqual(audioGraph.getUseOutput(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (bool != null) {
                zLIZ = bool.booleanValue();
            } else {
                zLIZ = C0R6Q.LIZ();
            }
            if (zLIZ && audioGraphStickerHandler.n.invoke().booleanValue()) {
                z = true;
            }
            if (bool2 != null) {
                zBooleanValue = bool2.booleanValue();
            } else {
                zBooleanValue = s;
            }
            function1.invoke(new AudioGraphParams(zAreEqual, true, z, zBooleanValue));
            if (bool != null) {
                C0R6Q.LIZIZ(bool.booleanValue());
            }
            if (bool2 == null) {
                return;
            }
            s = bool2.booleanValue();
        }
    }

    public AudioGraphStickerHandler(LifecycleOwner lifecycleOwner, MicStickerAudioController micStickerAudioController, C0R6E musicStickerHandler, Function0 useMic, Function0 useBgm, Function0 shouldStartPrePlay, Function0 startPrePlay, Function0 stopPrePlay, Function1 useAudioGraphOutput, Function0 updateMusicBGMIfNeeded, Function0 updateAudioDevice, Function0 checkAudioPermission, AutoPlayType autoPlayType) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(micStickerAudioController, "micStickerAudioController");
        Intrinsics.checkNotNullParameter(musicStickerHandler, "musicStickerHandler");
        Intrinsics.checkNotNullParameter(useMic, "useMic");
        Intrinsics.checkNotNullParameter(useBgm, "useBgm");
        Intrinsics.checkNotNullParameter(shouldStartPrePlay, "shouldStartPrePlay");
        Intrinsics.checkNotNullParameter(startPrePlay, "startPrePlay");
        Intrinsics.checkNotNullParameter(stopPrePlay, "stopPrePlay");
        Intrinsics.checkNotNullParameter(useAudioGraphOutput, "useAudioGraphOutput");
        Intrinsics.checkNotNullParameter(updateMusicBGMIfNeeded, "updateMusicBGMIfNeeded");
        Intrinsics.checkNotNullParameter(updateAudioDevice, "updateAudioDevice");
        Intrinsics.checkNotNullParameter(checkAudioPermission, "checkAudioPermission");
        this.b = lifecycleOwner;
        this.c = micStickerAudioController;
        this.d = musicStickerHandler;
        this.e = true;
        this.f = useMic;
        this.g = useBgm;
        this.h = shouldStartPrePlay;
        this.i = startPrePlay;
        this.j = stopPrePlay;
        this.k = useAudioGraphOutput;
        this.l = updateMusicBGMIfNeeded;
        this.f12794m = updateAudioDevice;
        this.n = checkAudioPermission;
        this.o = autoPlayType;
        MutableLiveData<C700330RSi> mutableLiveData = new MutableLiveData<>();
        this.p = mutableLiveData;
        lifecycleOwner.getLifecycle().addObserver(this);
        mutableLiveData.observe(lifecycleOwner, new C512470JwY(new ALambdaS900S0100000_16(this, 846)));
    }
}
