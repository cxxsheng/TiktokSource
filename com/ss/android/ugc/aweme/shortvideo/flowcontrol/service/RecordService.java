package com.ss.android.ugc.aweme.shortvideo.flowcontrol.service;

import X.C1339120kqJ;
import X.C1G59;
import X.C694220R4v;
import X.HandlerC285110Azi;
import Y.AObjectS350S0200000_16;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordService {
    public static final /* synthetic */ int LJI = 0;
    public LifecycleOwner LIZ;
    public ICaptureSessionProtoService LIZIZ;
    public IMediaController LIZJ;
    public IEffectController LIZLLL;
    public RecordControlCoreComponent<?> LJ;
    public HandlerC285110Azi LJFF;

    public static final class RecordConfig {
        public static final /* synthetic */ int LJIJJ = 0;
        public final int LIZ;
        public final RecordApiType LIZIZ;
        public final float LIZJ;
        public final String LIZLLL;
        public final String LJ;
        public final long LJFF;
        public final long LJI;
        public final boolean LJII;
        public final boolean LJIIIIZZ;
        public final int LJIIIZ;
        public final boolean LJIIJ;
        public final Function0<Boolean> LJIIJJI;
        public final Function0<Unit> LJIIL;
        public final Function0<Unit> LJIILIIL;
        public final Function2<? super Integer, ? super Boolean, Unit> LJIILJJIL;
        public final Function0<Unit> LJIILL;
        public final boolean LJIILLIIL;
        public final String LJIIZILJ;
        public final Function0<Unit> LJIJ;
        public final Function0<Unit> LJIJI;

        public static final class Builder {
            public int LIZ;
            public RecordApiType LIZIZ;
            public float LIZJ;
            public String LIZLLL;
            public String LJ;
            public long LJFF;
            public long LJI;
            public boolean LJII;
            public boolean LJIIIIZZ;
            public int LJIIIZ;
            public boolean LJIIJ;
            public boolean LJIILLIIL;
            public Function0<Boolean> LJIIJJI = AFLambdaS314S0000000_16.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
            public Function2<? super Integer, ? super Boolean, Unit> LJIIL = (RecordService$RecordConfig$Builder$startRecordStatusCallback$1) new Function2<Integer, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.flowcontrol.service.RecordService$RecordConfig$Builder$startRecordStatusCallback$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, Boolean bool) {
                    num.intValue();
                    bool.booleanValue();
                    return Unit.INSTANCE;
                }
            };
            public Function0<Unit> LJIILIIL = AFLambdaS314S0000000_16.get$arr$(509);
            public Function0<Unit> LJIILJJIL = AFLambdaS314S0000000_16.get$arr$(508);
            public Function0<Unit> LJIILL = AFLambdaS314S0000000_16.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR);
            public String LJIIZILJ = "";
            public Function0<Unit> LJIJ = AFLambdaS314S0000000_16.get$arr$(512);
            public Function0<Unit> LJIJI = AFLambdaS314S0000000_16.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID);
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class RecordApiType {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ RecordApiType[] $VALUES;
            public static final RecordApiType START_RECORD_ASYNC;
            public static final RecordApiType START_RECORD_MP4;
            public static final RecordApiType START_RECORD_MP4_ASYNC;

            public static EnumEntries<RecordApiType> getEntries() {
                return $ENTRIES;
            }

            public static RecordApiType[] values() {
                return (RecordApiType[]) $VALUES.clone();
            }

            static {
                RecordApiType recordApiType = new RecordApiType("START_RECORD_MP4_ASYNC", 0);
                START_RECORD_MP4_ASYNC = recordApiType;
                RecordApiType recordApiType2 = new RecordApiType("START_RECORD_MP4", 1);
                START_RECORD_MP4 = recordApiType2;
                RecordApiType recordApiType3 = new RecordApiType("START_RECORD_ASYNC", 2);
                START_RECORD_ASYNC = recordApiType3;
                RecordApiType[] recordApiTypeArr = {recordApiType, recordApiType2, recordApiType3};
                $VALUES = recordApiTypeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(recordApiTypeArr);
            }

            public static RecordApiType valueOf(String str) {
                return (RecordApiType) Enum.valueOf(RecordApiType.class, str);
            }

            public RecordApiType(String str, int i) {
            }
        }

        public final String toString() {
            return "RecordConfig(recordMode=" + this.LIZ + ", recordApiType=" + this.LIZIZ + ", speed=" + this.LIZJ + ", recordDraftMp4Path=" + this.LIZLLL + ", recordingMp4Path=null, bgmPath=" + this.LJ + ", musicStartTime=" + this.LJFF + ", shootingDuration=" + this.LJI + ", isLoopSwitchOn=" + this.LJII + ", disableBGM=" + this.LJIIIIZZ + ", recordState=" + this.LJIIIZ + ", isExceedMaxShootingDuration=" + this.LJIIJ + ", preventStartRecord=" + this.LJIIJJI + ", beforeStartRecord=" + this.LJIIL + ", afterStartRecord=" + this.LJIILIIL + ", startRecordStatusCallback=" + this.LJIILJJIL + ", handleGoNext=" + this.LJIILL + ", notTrigueStopRecordingForUI=" + this.LJIILLIIL + ", stopRecordReason='" + this.LJIIZILJ + "', stopRecordCallback=" + this.LJIJ + ", stopRecordSuccessCallback=" + this.LJIJI + ')';
        }

        public RecordConfig(Builder builder) {
            this.LIZ = builder.LIZ;
            this.LIZIZ = builder.LIZIZ;
            this.LIZJ = builder.LIZJ;
            this.LIZLLL = builder.LIZLLL;
            this.LJ = builder.LJ;
            this.LJFF = builder.LJFF;
            this.LJI = builder.LJI;
            this.LJII = builder.LJII;
            this.LJIIIIZZ = builder.LJIIIIZZ;
            this.LJIIIZ = builder.LJIIIZ;
            this.LJIIJ = builder.LJIIJ;
            this.LJIIJJI = builder.LJIIJJI;
            this.LJIIL = builder.LJIILIIL;
            this.LJIILIIL = builder.LJIILJJIL;
            this.LJIILJJIL = builder.LJIIL;
            this.LJIILL = builder.LJIILL;
            this.LJIILLIIL = builder.LJIILLIIL;
            this.LJIIZILJ = builder.LJIIZILJ;
            this.LJIJ = builder.LJIJ;
            this.LJIJI = builder.LJIJI;
        }
    }

    public final void LIZJ(RecordConfig config) {
        IMediaController iMediaController;
        MutableLiveData mutableLiveDataLJJLIIIJJIZ;
        Intrinsics.checkNotNullParameter(config, "config");
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startRecord config: ");
        sb.append(config);
        C1G59.LJIILJJIL(c1339120kqJ, "StartRecordService", StringBuilderCache.release(sb));
        IMediaController iMediaController2 = this.LIZJ;
        if (iMediaController2 != null && iMediaController2.LJJJJZ()) {
            C1G59.LJIILJJIL(c1339120kqJ, "VideoRecordFlowMachine", "startRecording but is pre playing wait for preplay stop");
            LifecycleOwner lifecycleOwner = this.LIZ;
            if (lifecycleOwner != null && (iMediaController = this.LIZJ) != null && (mutableLiveDataLJJLIIIJJIZ = iMediaController.LJJLIIIJJIZ()) != null) {
                mutableLiveDataLJJLIIIJJIZ.observe(lifecycleOwner, new AObjectS350S0200000_16(config, this, 21));
                return;
            }
            return;
        }
        LIZIZ(config);
    }

    public final void LIZIZ(RecordConfig recordConfig) {
        int i;
        IMediaController iMediaController;
        IMediaController iMediaController2;
        IMediaController iMediaController3;
        String str;
        recordConfig.LJIIL.invoke();
        try {
            if (recordConfig.LJIIJ) {
                recordConfig.LJIILL.invoke();
            } else {
                if (recordConfig.LJIIJJI.invoke().booleanValue()) {
                    C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "StartRecordService", "preventStartRecord");
                    return;
                }
                if (recordConfig.LIZ == 0 && (str = recordConfig.LJ) != null) {
                    if (recordConfig.LJIIIIZZ) {
                        IMediaController iMediaController4 = this.LIZJ;
                        if (iMediaController4 != null) {
                            iMediaController4.LJJLIIIJLJLI(0L, 0L, "", false);
                        }
                    } else {
                        IMediaController iMediaController5 = this.LIZJ;
                        if (iMediaController5 != null) {
                            iMediaController5.LJJLIIIJLJLI(recordConfig.LJFF, recordConfig.LJI, str, recordConfig.LJII);
                        }
                    }
                }
                if (recordConfig.LIZ == 1 && (iMediaController3 = this.LIZJ) != null) {
                    iMediaController3.LJFF(new ALambdaS900S0100000_16(this, 487));
                }
                RecordConfig.RecordApiType recordApiType = recordConfig.LIZIZ;
                if (recordApiType != null && (i = C694220R4v.LIZ[recordApiType.ordinal()]) != 1) {
                    if (i != 2) {
                        if (i == 3 && (iMediaController2 = this.LIZJ) != null) {
                            iMediaController2.startRecordAsync(recordConfig.LIZJ, new ALambdaS489S0200000_16(this, recordConfig, 193));
                        }
                    } else {
                        String str2 = recordConfig.LIZLLL;
                        if (str2 != null && (iMediaController = this.LIZJ) != null) {
                            iMediaController.startRecordMp4(str2, recordConfig.LIZJ, new ALambdaS489S0200000_16(this, recordConfig, 192));
                        }
                    }
                }
            }
        } finally {
            recordConfig.LJIILIIL.invoke();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.ss.android.ugc.aweme.shortvideo.flowcontrol.service.RecordService.RecordConfig r12) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.flowcontrol.service.RecordService.LIZLLL(com.ss.android.ugc.aweme.shortvideo.flowcontrol.service.RecordService$RecordConfig):void");
    }

    public static void LIZ(int i, RecordConfig recordConfig) {
        boolean z;
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordApiType: ");
        sb.append(recordConfig.LIZIZ);
        sb.append(" handleCallback ret: ");
        sb.append(i);
        C1G59.LJIILJJIL(c1339120kqJ, "StartRecordService", StringBuilderCache.release(sb));
        Function2<? super Integer, ? super Boolean, Unit> function2 = recordConfig.LJIILJJIL;
        Integer numValueOf = Integer.valueOf(i);
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        function2.invoke(numValueOf, Boolean.valueOf(z));
    }
}
