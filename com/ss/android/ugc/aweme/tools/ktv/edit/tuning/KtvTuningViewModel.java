package com.ss.android.ugc.aweme.tools.ktv.edit.tuning;

import X.C0S1H;
import X.C693740R2z;
import X.C705580RfF;
import X.C712410RqG;
import X.C712550RqU;
import X.C712680Rqh;
import X.C714770Ru4;
import X.C714780Ru5;
import X.C715310Ruw;
import X.C715390Rv4;
import X.C716390Rwg;
import X.InterfaceC678630Qcs;
import X.InterfaceC680210QfQ;
import X.InterfaceC714740Ru1;
import X.InterfaceC716520Rwt;
import Y.AConsumerS104S0100000_17;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.AudioParams;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmParams;
import com.ss.android.ugc.aweme.ktv.KtvAudioParam;
import com.ss.android.ugc.aweme.ktv.ReverberationData;
import com.ss.android.ugc.aweme.ktv.TuningData;
import com.ss.android.ugc.aweme.tools.ktv.experiment.KtvDefaultVolumeBgmPosition;
import com.ss.android.ugc.aweme.tools.ktv.experiment.KtvDefaultVolumeVoicePosition;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.vesdk.VEEditor;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS21S0100001_17;
import kotlin.jvm.internal.ALambdaS68S0201000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS87S0110000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class KtvTuningViewModel extends JediViewModel<KtvTuningState> implements InterfaceC678630Qcs, InterfaceC680210QfQ, LifecycleOwner {
    public final ObjectContainer a;
    public final C716390Rwg b;
    public final InterfaceC714740Ru1 c;
    public final Lifecycle d;
    public final List<C714780Ru5> e;
    public final PublishSubject<Integer> f;
    public Disposable g;
    public AudioParams h;
    public final Lazy i;
    public final Lazy j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f13607m;
    public final C714770Ru4 n;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.d;
    }

    @Override // X.InterfaceC678630Qcs
    public final Boolean VE() {
        XO();
        return Boolean.FALSE;
    }

    public final C0S1H bl1() {
        return (C0S1H) this.j.getValue();
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new KtvTuningState(new C693740R2z(), null, null, null);
    }

    @Override // X.InterfaceC678630Qcs
    public final void show() {
        this.c.LIZIZ();
        this.b.B0();
    }

    public final boolean cl1() {
        KtvAudioParam originTrack;
        TuningData tuningDataLJFF = this.c.LJFF();
        if (tuningDataLJFF == null || (originTrack = tuningDataLJFF.getOriginTrack()) == null || !(!originTrack.getTimeList().isEmpty()) || !originTrack.getEnableAudioTrack()) {
            return false;
        }
        return true;
    }

    public final void init() {
        this.g = this.f.debounce(1L, TimeUnit.SECONDS).subscribe(new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(this, 752), 25), new AConsumerS104S0100000_17(AFLambdaS373S0000000_17.get$arr$(272), 25));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    @Override // X.InterfaceC678630Qcs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void XO() {
        /*
            r3 = this;
            X.0Ru1 r0 = r3.c
            com.ss.android.ugc.aweme.ktv.TuningData r0 = r0.LJFF()
            if (r0 == 0) goto L5d
            java.lang.String r0 = r0.getTuningMidiPath()
            if (r0 == 0) goto L5d
            int r0 = r0.length()
            if (r0 <= 0) goto L55
            X.0Ru1 r0 = r3.c
            com.ss.android.ugc.aweme.ktv.TuningData r0 = r0.LJFF()
            if (r0 == 0) goto L57
            java.util.ArrayList r0 = r0.getGlobalWiredHeadset()
            if (r0 == 0) goto L57
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L55
            r2 = 1
        L2b:
            X.0Ru1 r0 = r3.c
            com.ss.android.ugc.aweme.ktv.TuningData r0 = r0.LJFF()
            if (r0 == 0) goto L58
            java.util.ArrayList r0 = r0.getGlobalWiredHeadset()
            if (r0 == 0) goto L58
            java.util.Iterator r1 = r0.iterator()
        L3d:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L58
            java.lang.Object r0 = r1.next()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r2 == 0) goto L53
            if (r0 == 0) goto L53
            r2 = 1
            goto L3d
        L53:
            r2 = 0
            goto L3d
        L55:
            r2 = 0
            goto L2b
        L57:
            return
        L58:
            if (r2 != 0) goto L5d
            r3.kl1(r2)
        L5d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.ktv.edit.tuning.KtvTuningViewModel.XO():void");
    }

    public final boolean dl1() {
        boolean enableAudioTrack;
        TuningData tuningDataLJFF;
        KtvAudioParam tuningAudioTrack;
        TuningData tuningDataLJFF2 = this.c.LJFF();
        if (tuningDataLJFF2 != null && (tuningAudioTrack = tuningDataLJFF2.getTuningAudioTrack()) != null) {
            enableAudioTrack = tuningAudioTrack.getEnableAudioTrack();
        } else {
            enableAudioTrack = false;
        }
        hl1(true);
        if (enableAudioTrack) {
            XO();
        }
        kl1(false);
        TuningData tuningDataLJFF3 = this.c.LJFF();
        if (tuningDataLJFF3 != null && tuningDataLJFF3.getTuningReverberation() != null && (tuningDataLJFF = this.c.LJFF()) != null && tuningDataLJFF.getTuningAudioTrack() != null) {
            C0S1H c0s1hBl1 = bl1();
            Intrinsics.checkNotNull(c0s1hBl1);
            C715310Ruw.LIZLLL("", c0s1hBl1, AFLambdaS373S0000000_17.get$arr$(274));
        }
        return enableAudioTrack;
    }

    @Override // X.InterfaceC678630Qcs
    public final int cY() {
        int playStart;
        int i;
        int curPosition;
        TuningData tuningDataLJFF = this.c.LJFF();
        if (tuningDataLJFF != null && tuningDataLJFF.getTuningAudioOutputPath() != null && tuningDataLJFF.getTuningMidiPath() != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            KtvAudioParam tuningAudioTrack = tuningDataLJFF.getTuningAudioTrack();
            boolean z = false;
            if (tuningAudioTrack != null) {
                playStart = tuningAudioTrack.getPlayStart();
            } else {
                playStart = 0;
            }
            float f = -((playStart + tuningDataLJFF.getAudioTrackStartTimeOffset()) / 1000);
            String[] strArr = (String[]) tuningDataLJFF.getAudioPaths().toArray(new String[0]);
            int size = tuningDataLJFF.getAudioDurations().size();
            int[] iArr = new int[size];
            for (int i2 = 0; i2 < size; i2++) {
                iArr[i2] = 0;
            }
            int[] intArray = CollectionsKt___CollectionsKt.toIntArray(tuningDataLJFF.getAudioDurations());
            String tuningMidiPath = tuningDataLJFF.getTuningMidiPath();
            Intrinsics.checkNotNull(tuningMidiPath);
            String tuningAudioOutputPath = tuningDataLJFF.getTuningAudioOutputPath();
            Intrinsics.checkNotNull(tuningAudioOutputPath);
            int iLJ = this.c.LJ(new C715390Rv4(strArr, iArr, intArray, f, tuningMidiPath, tuningAudioOutputPath));
            InterfaceC714740Ru1 interfaceC714740Ru1 = this.c;
            if (iLJ == 0) {
                i = 0;
            } else {
                i = 1;
            }
            interfaceC714740Ru1.LJIIJ(i, iLJ, System.currentTimeMillis() - jCurrentTimeMillis);
            if (iLJ == 0) {
                C0S1H c0s1hBl1 = bl1();
                if (c0s1hBl1 != null) {
                    curPosition = c0s1hBl1.getCurPosition();
                } else {
                    curPosition = 0;
                }
                hl1(false);
                C0S1H c0s1hBl12 = bl1();
                if (c0s1hBl12 != null) {
                    c0s1hBl12.LJJJJZ(curPosition, VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek);
                }
                C0S1H c0s1hBl13 = bl1();
                if (c0s1hBl13 != null) {
                    c0s1hBl13.play();
                }
                kl1(true);
                z = true;
            }
            tuningDataLJFF.setProcessTuningSuccess(z);
            return iLJ;
        }
        return -100;
    }

    public final void hl1(boolean z) {
        String tuningAudioOutputPath;
        TuningData tuningDataLJFF = this.c.LJFF();
        if (tuningDataLJFF != null && tuningDataLJFF.getTuningAudioTrack() != null) {
            TuningData tuningDataLJFF2 = this.c.LJFF();
            if (tuningDataLJFF2 != null && (tuningAudioOutputPath = tuningDataLJFF2.getTuningAudioOutputPath()) != null && tuningAudioOutputPath.length() == 0) {
                return;
            }
            C0S1H c0s1hBl1 = bl1();
            Intrinsics.checkNotNull(c0s1hBl1);
            C715310Ruw.LIZLLL("", c0s1hBl1, new ALambdaS87S0110000_17(this, z, 19));
        }
    }

    public final void il1(float f) {
        KtvAudioParam voiceTrack;
        TuningData tuningDataLJFF = this.c.LJFF();
        if (tuningDataLJFF != null && (voiceTrack = tuningDataLJFF.getVoiceTrack()) != null) {
            voiceTrack.setVolume(f);
        }
        C0S1H c0s1hBl1 = bl1();
        Intrinsics.checkNotNull(c0s1hBl1);
        C715310Ruw.LIZLLL("", c0s1hBl1, new ALambdaS21S0100001_17(this, f, 3));
    }

    public final void kl1(boolean z) {
        if (z) {
            C0S1H c0s1hBl1 = bl1();
            Intrinsics.checkNotNull(c0s1hBl1);
            C715310Ruw.LIZLLL("", c0s1hBl1, new ALambdaS901S0100000_17(this, 754));
        } else {
            C0S1H c0s1hBl12 = bl1();
            Intrinsics.checkNotNull(c0s1hBl12);
            C715310Ruw.LIZLLL("", c0s1hBl12, new ALambdaS901S0100000_17(this, 755));
        }
    }

    @Override // X.InterfaceC678630Qcs
    public final void fE0(final boolean z) {
        final float fFloatValue;
        final float fFloatValue2;
        List<Pair<Integer, Boolean>> volumeFilters;
        List<Pair<Integer, Boolean>> volumeFilters2;
        final TuningData tuningDataLJFF = this.c.LJFF();
        if (tuningDataLJFF != null) {
            KtvAudioParam voiceTrack = tuningDataLJFF.getVoiceTrack();
            if (voiceTrack != null) {
                fFloatValue = voiceTrack.getVolume();
            } else {
                fFloatValue = ((Number) KtvDefaultVolumeVoicePosition.LIZ.getValue()).floatValue();
            }
            KtvAudioParam subTrack = tuningDataLJFF.getSubTrack();
            if (subTrack != null) {
                fFloatValue2 = subTrack.getVolume();
            } else {
                fFloatValue2 = ((Number) KtvDefaultVolumeBgmPosition.LIZ.getValue()).floatValue();
            }
            KtvAudioParam subTrack2 = tuningDataLJFF.getSubTrack();
            if (subTrack2 != null && (volumeFilters2 = subTrack2.getVolumeFilters()) != null) {
                volumeFilters2.clear();
            }
            KtvAudioParam originTrack = tuningDataLJFF.getOriginTrack();
            if (originTrack != null && (volumeFilters = originTrack.getVolumeFilters()) != null) {
                volumeFilters.clear();
            }
            C715310Ruw.LJ("", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.ktv.edit.tuning.KtvTuningViewModel$restoreTuningConfigure$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    List<Pair<String, Boolean>> volumeFiltersNLE;
                    List<Pair<String, Boolean>> volumeFiltersNLE2;
                    if (!z) {
                        KtvAudioParam subTrack3 = tuningDataLJFF.getSubTrack();
                        if (subTrack3 != null && (volumeFiltersNLE2 = subTrack3.getVolumeFiltersNLE()) != null) {
                            volumeFiltersNLE2.clear();
                        }
                        KtvAudioParam originTrack2 = tuningDataLJFF.getOriginTrack();
                        if (originTrack2 != null && (volumeFiltersNLE = originTrack2.getVolumeFiltersNLE()) != null) {
                            volumeFiltersNLE.clear();
                        }
                    }
                    final KtvTuningViewModel ktvTuningViewModel = this;
                    final TuningData tuningData = tuningDataLJFF;
                    final float f = fFloatValue;
                    final float f2 = fFloatValue2;
                    C0S1H c0s1hBl1 = ktvTuningViewModel.bl1();
                    Intrinsics.checkNotNull(c0s1hBl1);
                    C715310Ruw.LIZLLL("", c0s1hBl1, new Function1<C712410RqG, Unit>() { // from class: com.ss.android.ugc.aweme.tools.ktv.edit.tuning.KtvTuningViewModel$setupTuningNLE$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX WARN: Removed duplicated region for block: B:126:0x02bb  */
                        @Override // kotlin.jvm.functions.Function1
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C712410RqG r14) {
                            /*
                                Method dump skipped, instructions count: 708
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.ktv.edit.tuning.KtvTuningViewModel$setupTuningNLE$1.invoke(java.lang.Object):java.lang.Object");
                        }
                    });
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public final void fl1(float f) {
        TuningData tuningDataLJFF = this.c.LJFF();
        if (tuningDataLJFF != null) {
            int videoDuration = tuningDataLJFF.getVideoDuration();
            KtvAudioParam subTrack = tuningDataLJFF.getSubTrack();
            if (subTrack != null) {
                subTrack.setVolume(f);
                if (cl1()) {
                    gl1(subTrack, videoDuration);
                } else {
                    C0S1H c0s1hBl1 = bl1();
                    Intrinsics.checkNotNull(c0s1hBl1);
                    C715310Ruw.LIZLLL("", c0s1hBl1, new ALambdaS21S0100001_17(f, this, 2));
                }
            }
            KtvAudioParam originTrack = tuningDataLJFF.getOriginTrack();
            if (originTrack != null) {
                if (cl1()) {
                    originTrack.setVolume(f);
                    gl1(originTrack, videoDuration);
                } else {
                    originTrack.setVolume(0.0f);
                    gl1(originTrack, videoDuration);
                }
            }
        }
    }

    public static void jl1(C712410RqG c712410RqG, float f) {
        C712680Rqh c712680RqhLIZIZ = c712410RqG.LJFF().LIZIZ();
        if (c712680RqhLIZIZ != null) {
            c712680RqhLIZIZ.LIZ = f;
            c712410RqG.LJFF().LJJLIIIJ(c712680RqhLIZIZ);
        }
    }

    public final void gl1(KtvAudioParam ktvAudioParam, int i) {
        C0S1H c0s1hBl1 = bl1();
        Intrinsics.checkNotNull(c0s1hBl1);
        C715310Ruw.LIZLLL("", c0s1hBl1, new ALambdaS68S0201000_17(ktvAudioParam, this, i, 12));
    }

    public static String al1(C712410RqG c712410RqG, String str) {
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        NLETrackSlot nLETrackSlot;
        if (str == null) {
            return null;
        }
        c712410RqG.getClass();
        NLETrack nLETrackLJJLIIIJJIZ = c712410RqG.LIZ.LJIIIZ().LJJLIIIJJIZ(str);
        if (nLETrackLJJLIIIJJIZ == null || (arrayListLJJLIIIJLLLLLLLZ = nLETrackLJJLIIIJJIZ.LJJLIIIJLLLLLLLZ()) == null || (nLETrackSlot = arrayListLJJLIIIJLLLLLLLZ.get(0)) == null) {
            return null;
        }
        return nLETrackSlot.getUUID();
    }

    public static ReverberationData ll1(String str, Effect effect) {
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ktv_resource reverberation id: ");
        sb.append(effect.getEffect_id());
        sb.append(" res_id: ");
        sb.append(effect.getResource_id());
        c705580RfF.logE(StringBuilderCache.release(sb));
        ReverberationData reverberationData = new ReverberationData();
        reverberationData.setId(effect.getEffect_id());
        reverberationData.setResId(effect.getResource_id());
        reverberationData.setPath(effect.getUnzipPath());
        reverberationData.setIndex(-1);
        reverberationData.setUuid(str);
        return reverberationData;
    }

    public static void el1(C712410RqG c712410RqG, String str, float f) {
        AudioParams audioParams;
        if (str != null && (audioParams = c712410RqG.LJFF().get(str)) != null) {
            audioParams.LJII = f;
            c712410RqG.LJFF().LJJ(audioParams);
        }
    }

    public final void ml1(TuningData tuningData, int i, KtvAudioParam ktvAudioParam, final int i2) {
        final int i3;
        final int videoDuration = tuningData.getVideoDuration();
        int i4 = -i;
        final int playStart = ktvAudioParam.getPlayStart() + tuningData.getAudioTrackStartTimeOffset();
        if (playStart < i4) {
            i3 = i4;
        } else {
            i3 = 0;
        }
        if (playStart >= i4) {
            playStart -= i4;
        }
        C0S1H c0s1hBl1 = bl1();
        Intrinsics.checkNotNull(c0s1hBl1);
        C715310Ruw.LIZLLL("updateVoiceDelayActual", c0s1hBl1, new Function1<C712410RqG, Unit>() { // from class: com.ss.android.ugc.aweme.tools.ktv.edit.tuning.KtvTuningViewModel$updateVoiceDelayActual$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C712410RqG c712410RqG) {
                AudioParams audioParamsLJIILL;
                C712410RqG editorPro = c712410RqG;
                Intrinsics.checkNotNullParameter(editorPro, "editorPro");
                int i5 = i2;
                if (i5 == 2) {
                    MusicBgmParams musicBgmParamsLJJLI = editorPro.LJFF().LJJLI();
                    if (musicBgmParamsLJJLI != null) {
                        int i6 = playStart;
                        int i7 = videoDuration;
                        int i8 = i3;
                        musicBgmParamsLJJLI.LIZLLL = i6;
                        musicBgmParamsLJJLI.LJ = (i6 + i7) - i8;
                        editorPro.LJFF().LJJJJI(musicBgmParamsLJJLI);
                    }
                } else if (i5 == 1 && (audioParamsLJIILL = editorPro.LJFF().LJIILL(AudioParams.Type.KTV_ORIGIN)) != null) {
                    int i9 = playStart;
                    int i10 = videoDuration;
                    int i11 = i3;
                    audioParamsLJIILL.LIZLLL = i9;
                    audioParamsLJIILL.LJ = (i9 + i10) - i11;
                    editorPro.LJFF().LJJ(audioParamsLJIILL);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public KtvTuningViewModel(ObjectContainer diContainer, C716390Rwg component, InterfaceC714740Ru1 config, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = diContainer;
        this.b = component;
        this.c = config;
        this.d = lifecycle;
        this.e = new ArrayList();
        PublishSubject<Integer> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.f = publishSubjectCreate;
        this.i = GamoraAlsExtKt.LIZ(this, InterfaceC716520Rwt.class);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 858));
        this.n = new C714770Ru4(config);
    }

    public static void Yk1(C712410RqG c712410RqG, String str, KtvAudioParam ktvAudioParam, double d) {
        C712550RqU c712550RqU = new C712550RqU(NLEEditorJniJNI.NLEFilterName_getAUDIO_LOUDNESS_BALANCE_FILTER());
        c712550RqU.LJII = Double.valueOf(ktvAudioParam.getLoudness());
        c712550RqU.LJIIIIZZ = Double.valueOf(ktvAudioParam.getPeak());
        c712550RqU.LJIIIZ = Double.valueOf(d);
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("syz audio ktv addBalanceFilterNLE, trackUUID=");
        sb.append(ktvAudioParam.getAudioTrackUuid());
        sb.append(" source_lufs=");
        sb.append(ktvAudioParam.getLoudness());
        sb.append(" peak=");
        sb.append(ktvAudioParam.getPeak());
        sb.append(" target_lufs=");
        sb.append(d);
        c705580RfF.logD(StringBuilderCache.release(sb));
        c712410RqG.LJFF().LJJJJJL(str, c712550RqU);
    }

    public static String Zk1(C712410RqG c712410RqG, String str, int i, int i2, float f) {
        if (i == i2) {
            return "";
        }
        C712550RqU c712550RqU = new C712550RqU(NLEEditorJniJNI.NLEFilterName_getAUDIO_VOLUME_FILTER());
        c712550RqU.LIZIZ = str;
        c712550RqU.LJI = Float.valueOf(f);
        c712550RqU.LJ = Long.valueOf(i);
        c712550RqU.LJFF = Long.valueOf(i2);
        return c712410RqG.LJFF().LJJJJJL(str, c712550RqU);
    }
}
