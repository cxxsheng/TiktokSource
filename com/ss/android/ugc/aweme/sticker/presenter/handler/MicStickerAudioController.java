package com.ss.android.ugc.aweme.sticker.presenter.handler;

import X.C0R6O;
import X.C0R6Q;
import X.C0R6R;
import X.C0R6S;
import X.C0R6U;
import X.C0R6V;
import X.C0R6W;
import X.C689040Qtf;
import X.C694510R5y;
import X.C705340Rer;
import X.InterfaceC699930RQu;
import Y.AObjectS286S0100000_16;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.shortvideo.sticker.AudioGraph;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class MicStickerAudioController implements ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public final C0R6S b;
    public final C705340Rer<C689040Qtf<Boolean>> c;
    public final Function1<Boolean, Unit> d;
    public final Function1<Effect, Boolean> e;
    public final Function1<Boolean, Unit> f;
    public final Function4<Boolean, Boolean, Boolean, Boolean, Unit> g;
    public volatile Effect h;
    public volatile boolean i;
    public final String j;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.j);
        sb.append(" onStop currentSticker ");
        sb.append(this.h);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        if (this.h != null) {
            LIZIZ(C0R6V.LIZ);
        }
        this.h = null;
    }

    public final void LIZLLL(C0R6O c0r6o) {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.j);
        sb.append(" reopenAudioRecorder lifecycleOwner isActive: currentSticker ");
        sb.append(this.h);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        Effect effect = this.h;
        if (effect != null && this.e.invoke(effect).booleanValue()) {
            LIZJ(c0r6o, null);
        }
    }

    public final void LIZ(C0R6O c0r6o) {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.j);
        sb.append(" cancelSticker isStop ");
        sb.append(this.c.LIZLLL());
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        this.h = null;
        Function1<Boolean, Unit> function1 = this.d;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        if (this.e.invoke(this.h).booleanValue()) {
            C689040Qtf<Boolean> c689040QtfLIZLLL = this.c.LIZLLL();
            if (c689040QtfLIZLLL != null && Intrinsics.areEqual(c689040QtfLIZLLL.getValue(), Boolean.TRUE)) {
                LIZIZ(c0r6o);
            } else {
                this.i = true;
            }
        }
    }

    public final void LIZIZ(C0R6O c0r6o) {
        Function1<Boolean, Unit> function1 = this.f;
        Boolean bool = Boolean.FALSE;
        function1.invoke(bool);
        this.b.LIZ(c0r6o);
        if ((AudioGraphStickerHandler.q != null || C0R6Q.LIZ() || AudioGraphStickerHandler.s) && (Intrinsics.areEqual(C0R6V.LIZ, c0r6o) || Intrinsics.areEqual(C0R6W.LIZ, c0r6o) || Intrinsics.areEqual(C0R6U.LIZ, c0r6o))) {
            this.g.invoke(bool, bool, bool, bool);
            AudioGraphStickerHandler.q = null;
            C0R6Q.LIZIZ(false);
            AudioGraphStickerHandler.s = false;
            return;
        }
        AudioGraph audioGraph = AudioGraphStickerHandler.q;
        if (audioGraph == null) {
            return;
        }
        Function4<Boolean, Boolean, Boolean, Boolean, Unit> function4 = this.g;
        Boolean useOutput = audioGraph.getUseOutput();
        Boolean bool2 = Boolean.TRUE;
        function4.invoke(Boolean.valueOf(Intrinsics.areEqual(useOutput, bool2)), bool2, bool, Boolean.valueOf(AudioGraphStickerHandler.s));
    }

    public final void LIZJ(C0R6O c0r6o, Runnable runnable) {
        if (this.a.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            Function1<Boolean, Unit> function1 = this.f;
            Boolean bool = Boolean.TRUE;
            function1.invoke(bool);
            this.b.LIZIZ(c0r6o);
            AudioGraph audioGraph = AudioGraphStickerHandler.q;
            if (audioGraph != null) {
                this.g.invoke(Boolean.valueOf(Intrinsics.areEqual(audioGraph.getUseOutput(), bool)), bool, Boolean.valueOf(C0R6Q.LIZ()), Boolean.valueOf(AudioGraphStickerHandler.s));
            }
        }
    }

    public static void LJ(MicStickerAudioController micStickerAudioController, Effect effect, C0R6O c0r6o, boolean z, int i) {
        if ((i & 2) != 0) {
            c0r6o = null;
        }
        if ((i & 16) != 0) {
            z = true;
        }
        micStickerAudioController.getClass();
        Intrinsics.checkNotNullParameter(effect, "effect");
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(micStickerAudioController.j);
        sb.append(" useSticker lifecycleOwner isActive: sticker ");
        sb.append(effect);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        micStickerAudioController.h = effect;
        Function1<Boolean, Unit> function1 = micStickerAudioController.d;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        if (z && micStickerAudioController.e.invoke(micStickerAudioController.h).booleanValue()) {
            micStickerAudioController.i = false;
            micStickerAudioController.LIZJ(c0r6o, null);
        }
    }

    public MicStickerAudioController(LifecycleOwner lifecycleOwner, C0R6R processor, C694510R5y recordControlGetHasStopEvent, Function1 function1, Function1 allowStartAudioRecorderByMicState, Function1 openMicCallback, Function4 useAudioGraphOutput) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(processor, "processor");
        Intrinsics.checkNotNullParameter(recordControlGetHasStopEvent, "recordControlGetHasStopEvent");
        Intrinsics.checkNotNullParameter(allowStartAudioRecorderByMicState, "allowStartAudioRecorderByMicState");
        Intrinsics.checkNotNullParameter(openMicCallback, "openMicCallback");
        Intrinsics.checkNotNullParameter(useAudioGraphOutput, "useAudioGraphOutput");
        this.a = lifecycleOwner;
        this.b = processor;
        this.c = recordControlGetHasStopEvent;
        this.d = function1;
        this.e = allowStartAudioRecorderByMicState;
        this.f = openMicCallback;
        this.g = useAudioGraphOutput;
        this.j = "MicStickerAudioController";
        lifecycleOwner.getLifecycle().addObserver(this);
        recordControlGetHasStopEvent.observe(lifecycleOwner, new AObjectS286S0100000_16(this, 400));
    }
}
