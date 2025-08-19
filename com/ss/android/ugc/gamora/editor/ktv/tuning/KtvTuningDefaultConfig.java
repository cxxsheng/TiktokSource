package com.ss.android.ugc.gamora.editor.ktv.tuning;

import X.C0GDR;
import X.C0S1H;
import X.C405070Fni;
import X.C714760Ru3;
import X.C714850RuC;
import X.C715390Rv4;
import X.InterfaceC680210QfQ;
import X.InterfaceC714740Ru1;
import X.InterfaceC716520Rwt;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ttve.nativePort.TEVideoUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.ktv.TuningData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.gamora.editor.ktv.tuning.KtvTuningDefaultConfig;
import com.ss.android.ugc.gamora.editor.ktv.tuning.KtvTuningDefaultConfig$monitorFetchReverberation$1;
import com.ss.android.ugc.gamora.editor.ktv.tuning.KtvTuningDefaultConfig$monitorFetchReverberationPanel$1;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.LoudnessDetectResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS18S1101000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class KtvTuningDefaultConfig implements InterfaceC714740Ru1, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final VideoPublishEditModel b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC714740Ru1
    public final TuningData LJFF() {
        return this.b.getTuningData();
    }

    @Override // X.InterfaceC714740Ru1
    public final double LIZ() {
        return ((Number) this.f.getValue()).doubleValue();
    }

    @Override // X.InterfaceC714740Ru1
    public final void LIZIZ() {
        ((InterfaceC716520Rwt) this.c.getValue()).tc(false, false, false);
    }

    @Override // X.InterfaceC714740Ru1
    public final double LJI() {
        return ((Number) this.g.getValue()).doubleValue();
    }

    @Override // X.InterfaceC714740Ru1
    public final void LJIIIZ() {
        ((InterfaceC716520Rwt) this.c.getValue()).tc(true, false, true);
    }

    @Override // X.InterfaceC714740Ru1
    public final void LIZJ() {
        VideoPublishEditModel model = this.b;
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("click_rec_volume", new ALambdaS900S0100000_16(model, 1192));
    }

    @Override // X.InterfaceC714740Ru1
    public final void LIZLLL(final C714850RuC callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.onLoading();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ((C0GDR) this.e.getValue()).LJJJIL(new IFetchEffectChannelListener() { // from class: X.0Rv3
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
            public final void onFail(ExceptionResult exceptionResult) {
                String msg;
                callback.onLoadFailed();
                KtvTuningDefaultConfig ktvTuningDefaultConfig = this;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (exceptionResult != null) {
                    msg = exceptionResult.getMsg();
                } else {
                    msg = null;
                }
                ktvTuningDefaultConfig.getClass();
                CreativeMonitorExperiment.LJII("karaoke_fetch_reverberation_panel", new KtvTuningDefaultConfig$monitorFetchReverberationPanel$1(1, jCurrentTimeMillis2, msg));
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                List<? extends Effect> arrayList;
                List<Effect> all_category_effects;
                EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
                if (effectChannelResponse2 == null || (all_category_effects = effectChannelResponse2.getAll_category_effects()) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) all_category_effects)) == null) {
                    arrayList = new ArrayList<>();
                }
                callback.LIZ(arrayList);
                KtvTuningDefaultConfig ktvTuningDefaultConfig = this;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                ktvTuningDefaultConfig.getClass();
                CreativeMonitorExperiment.LJII("karaoke_fetch_reverberation_panel", new KtvTuningDefaultConfig$monitorFetchReverberationPanel$1(0, jCurrentTimeMillis2, null));
            }
        }, "reverberation", false, false);
    }

    @Override // X.InterfaceC714740Ru1
    public final int LJ(C715390Rv4 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        FileUtils.LJIJI(params.LJI);
        return TEVideoUtils.processAudioTuning(params.LIZ, params.LIZIZ, params.LIZJ, params.LIZLLL, params.LJ, params.LJFF, params.LJI);
    }

    @Override // X.InterfaceC714740Ru1
    public final void LJIIIIZZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        VideoPublishEditModel model = this.b;
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("pop_music_effect_click", new ALambdaS489S0200000_16(model, effect, 399));
    }

    @Override // X.InterfaceC714740Ru1
    public final boolean LLZZ(Effect effect) {
        if (((C0GDR) this.e.getValue()).LJIJI(effect)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC714740Ru1
    public final void LJIIJJI(int i, String track) {
        Intrinsics.checkNotNullParameter(track, "track");
        VideoPublishEditModel model = this.b;
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("pop_music_volume_control", new ALambdaS18S1101000_16(model, track, i, 9));
    }

    @Override // X.InterfaceC714740Ru1
    public final void LJII(Effect effect, final C714760Ru3 callback) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Effect effect2 = new Effect(effect);
        if (LLZZ(effect2)) {
            callback.LIZ(effect2);
        } else {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            ((C0GDR) this.e.getValue()).fetchEffect(effect2, new IFetchEffectListener() { // from class: X.0Rv5
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect3) {
                    callback.onLoading();
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect3) {
                    Effect effect4 = effect3;
                    if (effect4 != null) {
                        callback.LIZ(effect4);
                        KtvTuningDefaultConfig ktvTuningDefaultConfig = this;
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        ktvTuningDefaultConfig.getClass();
                        CreativeMonitorExperiment.LJII("karaoke_fetch_reverberation", new KtvTuningDefaultConfig$monitorFetchReverberation$1(0, jCurrentTimeMillis2, null));
                        return;
                    }
                    callback.onLoadFailed();
                    KtvTuningDefaultConfig ktvTuningDefaultConfig2 = this;
                    long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                    ktvTuningDefaultConfig2.getClass();
                    CreativeMonitorExperiment.LJII("karaoke_fetch_reverberation", new KtvTuningDefaultConfig$monitorFetchReverberation$1(1, jCurrentTimeMillis3, "response is null"));
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect3, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    callback.onLoadFailed();
                    KtvTuningDefaultConfig ktvTuningDefaultConfig = this;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    String msg = e.getMsg();
                    ktvTuningDefaultConfig.getClass();
                    CreativeMonitorExperiment.LJII("karaoke_fetch_reverberation", new KtvTuningDefaultConfig$monitorFetchReverberation$1(1, jCurrentTimeMillis2, msg));
                }
            });
        }
    }

    public KtvTuningDefaultConfig(ObjectContainer diContainer, VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(model, "model");
        this.a = diContainer;
        this.b = model;
        this.c = GamoraAlsExtKt.LIZ(this, InterfaceC716520Rwt.class);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 986));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(830));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(370));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(371));
    }

    @Override // X.InterfaceC714740Ru1
    public final void LJIIJ(final int i, final int i2, final long j) {
        CreativeMonitorExperiment.LJII("karaoke_audio_tuning", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.editor.ktv.tuning.KtvTuningDefaultConfig$monitorKtvAudioTuning$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", i);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("code", i2);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC714740Ru1
    public final C405070Fni[] LJIIL(int[] iArr, int[] iArr2, String[] strArr) {
        LoudnessDetectResult[] loudnessDetectResultArrLJJIJLIJ;
        double d;
        double d2;
        C0S1H c0s1h = (C0S1H) this.d.getValue();
        if (c0s1h != null && (loudnessDetectResultArrLJJIJLIJ = c0s1h.LJJIJLIJ(strArr, iArr, iArr2)) != null) {
            int i = 0;
            if (loudnessDetectResultArrLJJIJLIJ.length != 0) {
                int length = loudnessDetectResultArrLJJIJLIJ.length;
                C405070Fni[] c405070FniArr = new C405070Fni[length];
                for (int i2 = 0; i2 < length; i2++) {
                    c405070FniArr[i2] = new C405070Fni(0.0d, 0.0d);
                }
                int length2 = loudnessDetectResultArrLJJIJLIJ.length;
                int i3 = 0;
                while (i < length2) {
                    LoudnessDetectResult loudnessDetectResult = loudnessDetectResultArrLJJIJLIJ[i];
                    int i4 = i3 + 1;
                    if (loudnessDetectResult != null) {
                        d = loudnessDetectResult.avgLoudness;
                        d2 = loudnessDetectResult.peakLoudness;
                    } else {
                        d = 0.0d;
                        d2 = 0.0d;
                    }
                    c405070FniArr[i3] = new C405070Fni(d, d2);
                    i++;
                    i3 = i4;
                }
                return c405070FniArr;
            }
        }
        return null;
    }
}
