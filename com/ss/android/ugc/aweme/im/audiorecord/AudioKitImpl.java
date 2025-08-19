package com.ss.android.ugc.aweme.im.audiorecord;

import X.C2372401Hn9;
import X.C2385161IIl;
import X.C2385181IIn;
import X.InterfaceC2385051IIa;
import android.media.AudioManager;
import android.media.AudioRecordingConfiguration;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.service.experiment.ABAudioKitRebuildCloseSetting;
import com.ss.android.ugc.aweme.im.service.experiment.ABAudioKitVolumeInValidSetting;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMAudioKitSingleInstanceSetting;
import com.ss.android.ugc.aweme.im.service.experiment.AudioRecordCommonSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.byteaudiokit.BAudioKitAudioInputStream;
import com.ss.byteaudiokit.ByteAudioKitDevice;
import com.ss.byteaudiokit.ByteAudioKitStreamModule;
import com.ss.byteaudiokit.IBAudioKitAudioRecorderObserver;
import com.ss.byteaudiokit.type.BAudioKitADMType;
import com.ss.byteaudiokit.type.BAudioKitAudioProperty;
import com.ss.byteaudiokit.type.BAudioKitAudioPropertyType;
import com.ss.byteaudiokit.type.BAudioKitMp4WriterConfig;
import com.ss.byteaudiokit.type.device.BAudioKitADMConfig;
import com.ss.byteaudiokit.type.device.BAudioKitADMInputReport;
import com.ss.byteaudiokit.type.device.BAudioKitAudioDevicePropertyKey;
import com.ss.byteaudiokit.type.device.BAudioKitAudioScenarioType;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioInputStreamConfig;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioStreamPropertyKey;
import com.ss.byteaudiokit.type.stream.BAudioKitInputStreamReport;
import com.ss.byteaudiokit.type.stream.BAudioKitRecordingResult;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class AudioKitImpl implements InterfaceC2385051IIa {
    public volatile int LIZ;
    public volatile boolean LIZIZ;
    public byte[] LIZJ;
    public boolean LIZLLL;
    public ByteAudioKitDevice LJIILIIL;
    public ByteAudioKitStreamModule LJIILJJIL;
    public BAudioKitAudioInputStream LJIILL;
    public BAudioKitAudioInputStream LJIILLIIL;
    public Function1<? super byte[], Unit> LJIIZILJ;
    public Function2<? super Integer, ? super String, Unit> LJIJ;
    public String LJ = "";
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(219));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 143));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 144));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 145));
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(361));
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(364));
    public final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(362));
    public final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(363));
    public final Lazy LJIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(352));

    @Override // X.InterfaceC2385051IIa
    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2385051IIa
    public final int LJFF() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2385051IIa
    public final boolean isDestroyed() {
        return this.LIZLLL;
    }

    public final C2385181IIn LJI() {
        return (C2385181IIn) this.LJI.getValue();
    }

    public final AudioManager LJII() {
        return (AudioManager) this.LJFF.getValue();
    }

    public final void LJIIIZ() {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        BAudioKitAudioInputStream bAudioKitAudioInputStream;
        IMModuleTag iMModuleTag = IMModuleTag.AUDIO_RECORD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fileInputStream stop ");
        BAudioKitAudioInputStream bAudioKitAudioInputStream2 = this.LJIILLIIL;
        if (bAudioKitAudioInputStream2 != null) {
            numValueOf = Integer.valueOf(bAudioKitAudioInputStream2.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(' ');
        ByteAudioKitStreamModule byteAudioKitStreamModule = this.LJIILJJIL;
        if (byteAudioKitStreamModule != null) {
            numValueOf2 = Integer.valueOf(byteAudioKitStreamModule.hashCode());
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        BAudioKitAudioInputStream bAudioKitAudioInputStream3 = this.LJIILLIIL;
        if (bAudioKitAudioInputStream3 != null) {
            bAudioKitAudioInputStream3.stop();
        }
        if (ABIMAudioKitCrashSetting.LIZ().LJI() && (bAudioKitAudioInputStream = this.LJIILL) != null) {
            bAudioKitAudioInputStream.removeAudioSink((C2372401Hn9) this.LJII.getValue());
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("pcmInputStream stop ");
        BAudioKitAudioInputStream bAudioKitAudioInputStream4 = this.LJIILL;
        if (bAudioKitAudioInputStream4 != null) {
            numValueOf3 = Integer.valueOf(bAudioKitAudioInputStream4.hashCode());
        } else {
            numValueOf3 = null;
        }
        sb2.append(numValueOf3);
        sb2.append(' ');
        ByteAudioKitStreamModule byteAudioKitStreamModule2 = this.LJIILJJIL;
        if (byteAudioKitStreamModule2 != null) {
            numValueOf4 = Integer.valueOf(byteAudioKitStreamModule2.hashCode());
        } else {
            numValueOf4 = null;
        }
        sb2.append(numValueOf4);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        BAudioKitAudioInputStream bAudioKitAudioInputStream5 = this.LJIILL;
        if (bAudioKitAudioInputStream5 != null) {
            bAudioKitAudioInputStream5.stop();
        }
        this.LJ = "";
        ByteAudioKitDevice byteAudioKitDevice = this.LJIILIIL;
        if (byteAudioKitDevice != null) {
            byteAudioKitDevice.enableCaptureVolumeReport(0);
        }
        ByteAudioKitDevice byteAudioKitDevice2 = this.LJIILIIL;
        if (byteAudioKitDevice2 != null) {
            byteAudioKitDevice2.stopCapture();
        }
    }

    @Override // X.InterfaceC2385051IIa
    public final void LIZJ(boolean z) {
        if (((Boolean) this.LJIJI.getValue()).booleanValue() && !z) {
            return;
        }
        LJIIIZ();
    }

    @Override // X.InterfaceC2385051IIa
    public final C2385161IIl LIZIZ(boolean z) {
        Integer numValueOf;
        Integer numValueOf2;
        BAudioKitRecordingResult bAudioKitRecordingResultStopMp4WriterWithResult;
        IMModuleTag iMModuleTag = IMModuleTag.AUDIO_RECORD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopFileWriter ");
        BAudioKitAudioInputStream bAudioKitAudioInputStream = this.LJIILLIIL;
        C2385161IIl c2385161IIl = null;
        if (bAudioKitAudioInputStream != null) {
            numValueOf = Integer.valueOf(bAudioKitAudioInputStream.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(' ');
        ByteAudioKitStreamModule byteAudioKitStreamModule = this.LJIILJJIL;
        if (byteAudioKitStreamModule != null) {
            numValueOf2 = Integer.valueOf(byteAudioKitStreamModule.hashCode());
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (((Boolean) AudioKitMoreInfoSettings.LIZ.getValue()).booleanValue()) {
            BAudioKitAudioInputStream bAudioKitAudioInputStream2 = this.LJIILLIIL;
            if (bAudioKitAudioInputStream2 != null && (bAudioKitRecordingResultStopMp4WriterWithResult = bAudioKitAudioInputStream2.stopMp4WriterWithResult()) != null) {
                c2385161IIl = new C2385161IIl();
                c2385161IIl.LIZ = bAudioKitRecordingResultStopMp4WriterWithResult.status;
                c2385161IIl.LIZIZ = bAudioKitRecordingResultStopMp4WriterWithResult.startTimestampMs;
                c2385161IIl.LIZJ = bAudioKitRecordingResultStopMp4WriterWithResult.firstFrameTimestampMs;
                c2385161IIl.LIZLLL = bAudioKitRecordingResultStopMp4WriterWithResult.firstNonMuteFrameTimestampMs;
                c2385161IIl.LJ = bAudioKitRecordingResultStopMp4WriterWithResult.stopTimestampMs;
                c2385161IIl.LJFF = bAudioKitRecordingResultStopMp4WriterWithResult.fileDurationMs;
                c2385161IIl.LJI = bAudioKitRecordingResultStopMp4WriterWithResult.fileAudioLevelAverage;
                c2385161IIl.LJII = bAudioKitRecordingResultStopMp4WriterWithResult.fileMute;
            }
        } else {
            BAudioKitAudioInputStream bAudioKitAudioInputStream3 = this.LJIILLIIL;
            if (bAudioKitAudioInputStream3 != null) {
                bAudioKitAudioInputStream3.stopMp4Writer();
            }
        }
        if (((Boolean) this.LJIJI.getValue()).booleanValue() && z) {
            LJIIIZ();
        }
        return c2385161IIl;
    }

    public final boolean LJIIIIZZ(boolean z) {
        List<AudioRecordingConfiguration> activeRecordingConfigurations;
        int clientAudioSource;
        AudioManager audioManagerLJII;
        Integer numValueOf;
        if (!((Boolean) AudioRecordCommunicationOpt.LIZ.getValue()).booleanValue() || LJII() == null || ((audioManagerLJII = LJII()) != null && audioManagerLJII.getMode() == 0)) {
            if (((Boolean) AudioRecordDowngradeOpt.LIZ.getValue()).booleanValue() && z) {
                IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "needUseCommunicationMode, hasInValidRecord", null);
                return true;
            }
            if (((Boolean) AudioRecordMediaSessionOpt.LIZ.getValue()).booleanValue() && Build.VERSION.SDK_INT >= 24) {
                try {
                    AudioManager audioManagerLJII2 = LJII();
                    if (audioManagerLJII2 != null && (activeRecordingConfigurations = audioManagerLJII2.getActiveRecordingConfigurations()) != null) {
                        for (AudioRecordingConfiguration audioRecordingConfiguration : activeRecordingConfigurations) {
                            if (Build.VERSION.SDK_INT >= 29) {
                                clientAudioSource = audioRecordingConfiguration.getAudioSource();
                            } else {
                                clientAudioSource = audioRecordingConfiguration.getClientAudioSource();
                            }
                            if (clientAudioSource == 7) {
                                IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "needUseCommunicationMode, hasCommunicationSession", null);
                                return true;
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.audiorecord.AudioKitImpl", "hasCommunicationSession", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            return false;
        }
        IMModuleTag iMModuleTag = IMModuleTag.AUDIO_RECORD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needUseCommunicationMode, is not normal model: ");
        AudioManager audioManagerLJII3 = LJII();
        if (audioManagerLJII3 != null) {
            numValueOf = Integer.valueOf(audioManagerLJII3.getMode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return true;
    }

    @Override // X.InterfaceC2385051IIa
    public final void LIZ(String audioId) {
        BAudioKitInputStreamReport inputStreamReport;
        BAudioKitADMInputReport aDMInputReport;
        Intrinsics.checkNotNullParameter(audioId, "audioId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        ByteAudioKitDevice byteAudioKitDevice = this.LJIILIIL;
        if (byteAudioKitDevice != null && (aDMInputReport = byteAudioKitDevice.getADMInputReport()) != null) {
            eventMapBuilderNewBuilder.appendParam("audioLayer", aDMInputReport.audioLayer);
            eventMapBuilderNewBuilder.appendParam("audioRouter", aDMInputReport.audioRouter);
            eventMapBuilderNewBuilder.appendParam("recordSampleRate", aDMInputReport.recordSampleRate);
            eventMapBuilderNewBuilder.appendParam("recordChannels", aDMInputReport.recordChannels);
            eventMapBuilderNewBuilder.appendParam("recordLevel", Double.valueOf(aDMInputReport.recordLevel));
            eventMapBuilderNewBuilder.appendParam("recordLevelRight", Double.valueOf(aDMInputReport.recordLevelRight));
            eventMapBuilderNewBuilder.appendParam("recordVolume", Float.valueOf(aDMInputReport.recordVolume));
            eventMapBuilderNewBuilder.appendParam("audioDeviceMode", aDMInputReport.audioDeviceMode);
            eventMapBuilderNewBuilder.appendParam("micMute", Boolean.valueOf(aDMInputReport.micMute));
            eventMapBuilderNewBuilder.appendParam("isRecordStarted", Boolean.valueOf(aDMInputReport.isRecordStarted));
            eventMapBuilderNewBuilder.appendParam("prepAecInputLevel", aDMInputReport.prepAecInputLevel);
            eventMapBuilderNewBuilder.appendParam("prepAecEnable", Boolean.valueOf(aDMInputReport.prepAecEnable));
            eventMapBuilderNewBuilder.appendParam("prepAecMode", aDMInputReport.prepAecMode);
            eventMapBuilderNewBuilder.appendParam("prepAecLevel", aDMInputReport.prepAecLevel);
            eventMapBuilderNewBuilder.appendParam("prepAnsEnable", Boolean.valueOf(aDMInputReport.prepAnsEnable));
            eventMapBuilderNewBuilder.appendParam("prepAnsMode", aDMInputReport.prepAnsMode);
            eventMapBuilderNewBuilder.appendParam("prepAnsLevel", aDMInputReport.prepAnsLevel);
            eventMapBuilderNewBuilder.appendParam("prepAnsOutputLevel", aDMInputReport.prepAnsOutputLevel);
            eventMapBuilderNewBuilder.appendParam("prepAgcEnable", Boolean.valueOf(aDMInputReport.prepAgcEnable));
            eventMapBuilderNewBuilder.appendParam("prepAgcMode", aDMInputReport.prepAgcMode);
            eventMapBuilderNewBuilder.appendParam("prepAgcOutputLevel", aDMInputReport.prepAgcOutputLevel);
            eventMapBuilderNewBuilder.appendParam("recordFrameRate", Double.valueOf(aDMInputReport.recordFrameRate));
            eventMapBuilderNewBuilder.appendParam("selectMic", aDMInputReport.selectMic);
            eventMapBuilderNewBuilder.appendParam("selectMicInputLevel", aDMInputReport.selectMicInputLevel);
            eventMapBuilderNewBuilder.appendParam("selectMicOutputLevel", aDMInputReport.selectMicOutputLevel);
        }
        BAudioKitAudioInputStream bAudioKitAudioInputStream = this.LJIILLIIL;
        if (bAudioKitAudioInputStream != null && (inputStreamReport = bAudioKitAudioInputStream.getInputStreamReport()) != null) {
            eventMapBuilderNewBuilder.appendParam("encInputGain", inputStreamReport.encInputGain);
            eventMapBuilderNewBuilder.appendParam("encInputAudioLevel", Double.valueOf(inputStreamReport.encInputAudioLevel));
            eventMapBuilderNewBuilder.appendParam("mixOutLevel", inputStreamReport.mixOutLevel);
            eventMapBuilderNewBuilder.appendParam("inputSinkFrameRate", Double.valueOf(inputStreamReport.inputSinkFrameRate));
        }
        eventMapBuilderNewBuilder.appendParam("audioId", audioId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("im_audio_kit_record_data", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.audiorecord.AudioKitImpl", "com.ss.android.ugc.aweme.im.audiorecord.AudioKitImpl", "reportAudioLog", "(Ljava/lang/String;)V", "0");
    }

    @Override // X.InterfaceC2385051IIa
    public final void release(boolean z) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        Integer numValueOf5;
        Integer numValueOf6;
        Integer numValueOf7;
        Integer numValueOf8;
        Integer numValueOf9;
        Integer numValueOf10;
        Integer numValueOf11;
        Integer numValueOf12;
        Integer numValueOf13;
        Integer numValueOf14;
        Integer numValueOf15;
        Integer numValueOf16;
        Integer numValueOf17;
        Integer numValueOf18;
        Integer numValueOf19;
        ByteAudioKitDevice byteAudioKitDevice;
        if (!z && ((Boolean) ABIMAudioKitSingleInstanceSetting.LIZ.getValue()).booleanValue()) {
            IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "audiokit singleInstance, return", null);
            this.LJIIZILJ = null;
            this.LJIJ = null;
            return;
        }
        this.LIZIZ = false;
        this.LJ = "";
        if (ABIMAudioKitCrashSetting.LIZ().LIZLLL()) {
            IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "release setAudioProperty DEVICE_MODULE_OPT_RESERVER1", null);
            ByteAudioKitDevice byteAudioKitDevice2 = this.LJIILIIL;
            if (byteAudioKitDevice2 != null) {
                BAudioKitAudioDevicePropertyKey bAudioKitAudioDevicePropertyKey = BAudioKitAudioDevicePropertyKey.DEVICE_MODULE_OPT_RESERVER1;
                BAudioKitAudioProperty bAudioKitAudioProperty = new BAudioKitAudioProperty();
                bAudioKitAudioProperty.dataType = BAudioKitAudioPropertyType.BOOL;
                bAudioKitAudioProperty.data.boolValue = true;
                byteAudioKitDevice2.setAudioProperty(bAudioKitAudioDevicePropertyKey, bAudioKitAudioProperty);
            }
        }
        if (z) {
            IMModuleTag iMModuleTag = IMModuleTag.AUDIO_RECORD;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fileInputStream release ");
            BAudioKitAudioInputStream bAudioKitAudioInputStream = this.LJIILLIIL;
            if (bAudioKitAudioInputStream != null) {
                numValueOf15 = Integer.valueOf(bAudioKitAudioInputStream.hashCode());
            } else {
                numValueOf15 = null;
            }
            sb.append(numValueOf15);
            sb.append(' ');
            ByteAudioKitStreamModule byteAudioKitStreamModule = this.LJIILJJIL;
            if (byteAudioKitStreamModule != null) {
                numValueOf16 = Integer.valueOf(byteAudioKitStreamModule.hashCode());
            } else {
                numValueOf16 = null;
            }
            sb.append(numValueOf16);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            ByteAudioKitStreamModule byteAudioKitStreamModule2 = this.LJIILJJIL;
            if (byteAudioKitStreamModule2 != null) {
                byteAudioKitStreamModule2.destroyAudioInputStreamSafe("fileInputStream");
            }
            this.LJIILLIIL = null;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("pcmInputStream release  ");
            BAudioKitAudioInputStream bAudioKitAudioInputStream2 = this.LJIILL;
            if (bAudioKitAudioInputStream2 != null) {
                numValueOf17 = Integer.valueOf(bAudioKitAudioInputStream2.hashCode());
            } else {
                numValueOf17 = null;
            }
            sb2.append(numValueOf17);
            sb2.append(' ');
            ByteAudioKitStreamModule byteAudioKitStreamModule3 = this.LJIILJJIL;
            if (byteAudioKitStreamModule3 != null) {
                numValueOf18 = Integer.valueOf(byteAudioKitStreamModule3.hashCode());
            } else {
                numValueOf18 = null;
            }
            sb2.append(numValueOf18);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            ByteAudioKitStreamModule byteAudioKitStreamModule4 = this.LJIILJJIL;
            if (byteAudioKitStreamModule4 != null) {
                byteAudioKitStreamModule4.destroyAudioInputStreamSafe("pcmInputStream");
            }
            this.LJIILL = null;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("streamModule release ");
            ByteAudioKitStreamModule byteAudioKitStreamModule5 = this.LJIILJJIL;
            if (byteAudioKitStreamModule5 != null) {
                numValueOf19 = Integer.valueOf(byteAudioKitStreamModule5.hashCode());
            } else {
                numValueOf19 = null;
            }
            sb3.append(numValueOf19);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
            ByteAudioKitStreamModule byteAudioKitStreamModule6 = this.LJIILJJIL;
            if (byteAudioKitStreamModule6 != null) {
                byteAudioKitStreamModule6.release();
            }
            this.LJIILJJIL = null;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("removeOtherObserver ");
            sb4.append(hashCode());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb4), null);
            ByteAudioKitDevice byteAudioKitDevice3 = this.LJIILIIL;
            if (byteAudioKitDevice3 != null) {
                byteAudioKitDevice3.removeOtherObserver(LJI());
            }
            if (((Boolean) ABAudioKitRebuildCloseSetting.LIZ.getValue()).booleanValue() && (byteAudioKitDevice = this.LJIILIIL) != null) {
                byteAudioKitDevice.close();
            }
            this.LJIILIIL = null;
            this.LIZLLL = true;
            return;
        }
        if (ABIMAudioKitCrashSetting.LIZ().LIZJ()) {
            IMModuleTag iMModuleTag2 = IMModuleTag.AUDIO_RECORD;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("fileInputStream release ");
            BAudioKitAudioInputStream bAudioKitAudioInputStream3 = this.LJIILLIIL;
            if (bAudioKitAudioInputStream3 != null) {
                numValueOf10 = Integer.valueOf(bAudioKitAudioInputStream3.hashCode());
            } else {
                numValueOf10 = null;
            }
            sb5.append(numValueOf10);
            sb5.append(' ');
            ByteAudioKitStreamModule byteAudioKitStreamModule7 = this.LJIILJJIL;
            if (byteAudioKitStreamModule7 != null) {
                numValueOf11 = Integer.valueOf(byteAudioKitStreamModule7.hashCode());
            } else {
                numValueOf11 = null;
            }
            sb5.append(numValueOf11);
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb5), null);
            ByteAudioKitStreamModule byteAudioKitStreamModule8 = this.LJIILJJIL;
            if (byteAudioKitStreamModule8 != null) {
                byteAudioKitStreamModule8.destroyAudioInputStreamSafe("fileInputStream");
            }
            this.LJIILLIIL = null;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("pcmInputStream release  ");
            BAudioKitAudioInputStream bAudioKitAudioInputStream4 = this.LJIILL;
            if (bAudioKitAudioInputStream4 != null) {
                numValueOf12 = Integer.valueOf(bAudioKitAudioInputStream4.hashCode());
            } else {
                numValueOf12 = null;
            }
            sb6.append(numValueOf12);
            sb6.append(' ');
            ByteAudioKitStreamModule byteAudioKitStreamModule9 = this.LJIILJJIL;
            if (byteAudioKitStreamModule9 != null) {
                numValueOf13 = Integer.valueOf(byteAudioKitStreamModule9.hashCode());
            } else {
                numValueOf13 = null;
            }
            sb6.append(numValueOf13);
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb6), null);
            ByteAudioKitStreamModule byteAudioKitStreamModule10 = this.LJIILJJIL;
            if (byteAudioKitStreamModule10 != null) {
                byteAudioKitStreamModule10.destroyAudioInputStreamSafe("pcmInputStream");
            }
            this.LJIILL = null;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("streamModule release ");
            ByteAudioKitStreamModule byteAudioKitStreamModule11 = this.LJIILJJIL;
            if (byteAudioKitStreamModule11 != null) {
                numValueOf14 = Integer.valueOf(byteAudioKitStreamModule11.hashCode());
            } else {
                numValueOf14 = null;
            }
            sb7.append(numValueOf14);
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb7), null);
            ByteAudioKitStreamModule byteAudioKitStreamModule12 = this.LJIILJJIL;
            if (byteAudioKitStreamModule12 != null) {
                byteAudioKitStreamModule12.release();
            }
            this.LJIILJJIL = null;
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("removeOtherObserver ");
            sb8.append(hashCode());
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb8), null);
            ByteAudioKitDevice byteAudioKitDevice4 = this.LJIILIIL;
            if (byteAudioKitDevice4 != null) {
                byteAudioKitDevice4.removeOtherObserver(LJI());
            }
            this.LJIILIIL = null;
        } else if (ABIMAudioKitCrashSetting.LIZ().LJFF()) {
            IMModuleTag iMModuleTag3 = IMModuleTag.AUDIO_RECORD;
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("fileInputStream release ");
            BAudioKitAudioInputStream bAudioKitAudioInputStream5 = this.LJIILLIIL;
            if (bAudioKitAudioInputStream5 != null) {
                numValueOf5 = Integer.valueOf(bAudioKitAudioInputStream5.hashCode());
            } else {
                numValueOf5 = null;
            }
            sb9.append(numValueOf5);
            sb9.append(' ');
            ByteAudioKitStreamModule byteAudioKitStreamModule13 = this.LJIILJJIL;
            if (byteAudioKitStreamModule13 != null) {
                numValueOf6 = Integer.valueOf(byteAudioKitStreamModule13.hashCode());
            } else {
                numValueOf6 = null;
            }
            sb9.append(numValueOf6);
            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb9), null);
            BAudioKitAudioInputStream bAudioKitAudioInputStream6 = this.LJIILLIIL;
            if (bAudioKitAudioInputStream6 != null) {
                bAudioKitAudioInputStream6.release();
            }
            ByteAudioKitStreamModule byteAudioKitStreamModule14 = this.LJIILJJIL;
            if (byteAudioKitStreamModule14 != null) {
                byteAudioKitStreamModule14.destroyAudioInputStream("fileInputStream");
            }
            this.LJIILLIIL = null;
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("pcmInputStream release ");
            BAudioKitAudioInputStream bAudioKitAudioInputStream7 = this.LJIILL;
            if (bAudioKitAudioInputStream7 != null) {
                numValueOf7 = Integer.valueOf(bAudioKitAudioInputStream7.hashCode());
            } else {
                numValueOf7 = null;
            }
            sb10.append(numValueOf7);
            sb10.append(' ');
            ByteAudioKitStreamModule byteAudioKitStreamModule15 = this.LJIILJJIL;
            if (byteAudioKitStreamModule15 != null) {
                numValueOf8 = Integer.valueOf(byteAudioKitStreamModule15.hashCode());
            } else {
                numValueOf8 = null;
            }
            sb10.append(numValueOf8);
            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb10), null);
            BAudioKitAudioInputStream bAudioKitAudioInputStream8 = this.LJIILL;
            if (bAudioKitAudioInputStream8 != null) {
                bAudioKitAudioInputStream8.release();
            }
            ByteAudioKitStreamModule byteAudioKitStreamModule16 = this.LJIILJJIL;
            if (byteAudioKitStreamModule16 != null) {
                byteAudioKitStreamModule16.destroyAudioInputStream("pcmInputStream");
            }
            this.LJIILL = null;
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("streamModule release ");
            ByteAudioKitStreamModule byteAudioKitStreamModule17 = this.LJIILJJIL;
            if (byteAudioKitStreamModule17 != null) {
                numValueOf9 = Integer.valueOf(byteAudioKitStreamModule17.hashCode());
            } else {
                numValueOf9 = null;
            }
            sb11.append(numValueOf9);
            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb11), null);
            ByteAudioKitStreamModule byteAudioKitStreamModule18 = this.LJIILJJIL;
            if (byteAudioKitStreamModule18 != null) {
                byteAudioKitStreamModule18.release();
            }
            this.LJIILJJIL = null;
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append("removeOtherObserver ");
            sb12.append(hashCode());
            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb12), null);
            ByteAudioKitDevice byteAudioKitDevice5 = this.LJIILIIL;
            if (byteAudioKitDevice5 != null) {
                byteAudioKitDevice5.removeOtherObserver(LJI());
            }
            this.LJIILIIL = null;
        } else {
            IMModuleTag iMModuleTag4 = IMModuleTag.AUDIO_RECORD;
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append("fileInputStream release ");
            BAudioKitAudioInputStream bAudioKitAudioInputStream9 = this.LJIILLIIL;
            if (bAudioKitAudioInputStream9 != null) {
                numValueOf = Integer.valueOf(bAudioKitAudioInputStream9.hashCode());
            } else {
                numValueOf = null;
            }
            sb13.append(numValueOf);
            sb13.append(' ');
            ByteAudioKitStreamModule byteAudioKitStreamModule19 = this.LJIILJJIL;
            if (byteAudioKitStreamModule19 != null) {
                numValueOf2 = Integer.valueOf(byteAudioKitStreamModule19.hashCode());
            } else {
                numValueOf2 = null;
            }
            sb13.append(numValueOf2);
            IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb13), null);
            BAudioKitAudioInputStream bAudioKitAudioInputStream10 = this.LJIILLIIL;
            if (bAudioKitAudioInputStream10 != null) {
                bAudioKitAudioInputStream10.release();
            }
            this.LJIILLIIL = null;
            ByteAudioKitStreamModule byteAudioKitStreamModule20 = this.LJIILJJIL;
            if (byteAudioKitStreamModule20 != null) {
                byteAudioKitStreamModule20.destroyAudioInputStream("fileInputStream");
            }
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append("pcmInputStream release ");
            BAudioKitAudioInputStream bAudioKitAudioInputStream11 = this.LJIILL;
            if (bAudioKitAudioInputStream11 != null) {
                numValueOf3 = Integer.valueOf(bAudioKitAudioInputStream11.hashCode());
            } else {
                numValueOf3 = null;
            }
            sb14.append(numValueOf3);
            sb14.append(' ');
            ByteAudioKitStreamModule byteAudioKitStreamModule21 = this.LJIILJJIL;
            if (byteAudioKitStreamModule21 != null) {
                numValueOf4 = Integer.valueOf(byteAudioKitStreamModule21.hashCode());
            } else {
                numValueOf4 = null;
            }
            sb14.append(numValueOf4);
            IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb14), null);
            BAudioKitAudioInputStream bAudioKitAudioInputStream12 = this.LJIILL;
            if (bAudioKitAudioInputStream12 != null) {
                bAudioKitAudioInputStream12.release();
            }
            this.LJIILL = null;
            ByteAudioKitStreamModule byteAudioKitStreamModule22 = this.LJIILJJIL;
            if (byteAudioKitStreamModule22 != null) {
                byteAudioKitStreamModule22.destroyAudioInputStream("pcmInputStream");
            }
            ByteAudioKitStreamModule byteAudioKitStreamModule23 = this.LJIILJJIL;
            if (byteAudioKitStreamModule23 != null) {
                byteAudioKitStreamModule23.release();
            }
            ByteAudioKitDevice byteAudioKitDevice6 = this.LJIILIIL;
            if (byteAudioKitDevice6 != null) {
                byteAudioKitDevice6.removeOtherObserver(LJI());
            }
            this.LJIILIIL = null;
            this.LJIILJJIL = null;
        }
        IMModuleTag iMModuleTag5 = IMModuleTag.AUDIO_RECORD;
        StringBuilder sb15 = StringBuilderCache.get();
        sb15.append("finish release ");
        sb15.append(hashCode());
        IMLog2.LJIIJ(iMModuleTag5, StringBuilderCache.release(sb15), null);
    }

    @Override // X.InterfaceC2385051IIa
    public final void LJ(Function1<? super byte[], Unit> function1, String filePath, Function2<? super Integer, ? super String, Unit> onError, boolean z, boolean z2) {
        BAudioKitAudioInputStream bAudioKitAudioInputStreamCreateAudioInputStream;
        BAudioKitAudioInputStream bAudioKitAudioInputStreamCreateAudioInputStream2;
        BAudioKitAudioInputStream bAudioKitAudioInputStream;
        ByteAudioKitDevice byteAudioKitDevice;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        Integer numValueOf5;
        ByteAudioKitDevice byteAudioKitDevice2;
        Integer numValueOf6;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.LJIIZILJ = function1;
        this.LJIJ = onError;
        this.LIZIZ = false;
        boolean z3 = true;
        if (this.LJIILIIL != null) {
            if (LJIIIIZZ(z2)) {
                ByteAudioKitDevice byteAudioKitDevice3 = this.LJIILIIL;
                if (byteAudioKitDevice3 != null) {
                    byteAudioKitDevice3.setAudioScenario(BAudioKitAudioScenarioType.COMMUNICATION);
                }
                ByteAudioKitDevice byteAudioKitDevice4 = this.LJIILIIL;
                if (byteAudioKitDevice4 != null) {
                    byteAudioKitDevice4.setServerConfigure((String) AudioRecordCommunicationConfigSetting.LIZ.getValue());
                }
                IMModuleTag iMModuleTag = IMModuleTag.AUDIO_RECORD;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("prepare, is not normal model: ");
                AudioManager audioManagerLJII = LJII();
                if (audioManagerLJII != null) {
                    numValueOf6 = Integer.valueOf(audioManagerLJII.getMode());
                } else {
                    numValueOf6 = null;
                }
                sb.append(numValueOf6);
                sb.append(' ');
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            } else if (z) {
                IMModuleTag iMModuleTag2 = IMModuleTag.AUDIO_RECORD;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("prepare, update server config ");
                sb2.append(hashCode());
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                if (((Boolean) ABAudioKitVolumeInValidSetting.LIZ.getValue()).booleanValue() && (byteAudioKitDevice2 = this.LJIILIIL) != null) {
                    byteAudioKitDevice2.setAudioScenario(BAudioKitAudioScenarioType.MEDIA);
                }
                ByteAudioKitDevice byteAudioKitDevice5 = this.LJIILIIL;
                if (byteAudioKitDevice5 != null) {
                    byteAudioKitDevice5.setServerConfigure((String) AudioRecordConfigSetting.LIZ.getValue());
                }
            } else {
                IMModuleTag iMModuleTag3 = IMModuleTag.AUDIO_RECORD;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("prepare, use cache config ");
                sb3.append(hashCode());
                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
            }
            if (ABIMAudioKitCrashSetting.LIZ().LIZLLL()) {
                IMModuleTag iMModuleTag4 = IMModuleTag.AUDIO_RECORD;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("setAudioProperty DEVICE_MODULE_OPT_RESERVER1 ");
                sb4.append(hashCode());
                IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb4), null);
                ByteAudioKitDevice byteAudioKitDevice6 = this.LJIILIIL;
                if (byteAudioKitDevice6 != null) {
                    BAudioKitAudioDevicePropertyKey bAudioKitAudioDevicePropertyKey = BAudioKitAudioDevicePropertyKey.DEVICE_MODULE_OPT_RESERVER1;
                    BAudioKitAudioProperty bAudioKitAudioProperty = new BAudioKitAudioProperty();
                    bAudioKitAudioProperty.dataType = BAudioKitAudioPropertyType.BOOL;
                    bAudioKitAudioProperty.data.boolValue = true;
                    byteAudioKitDevice6.setAudioProperty(bAudioKitAudioDevicePropertyKey, bAudioKitAudioProperty);
                }
            }
        } else {
            IMModuleTag iMModuleTag5 = IMModuleTag.AUDIO_RECORD;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("real prepare ");
            sb5.append(hashCode());
            IMLog2.LJIIJ(iMModuleTag5, StringBuilderCache.release(sb5), null);
            ByteAudioKitDevice byteAudioKitDeviceCreateByteAudioKitDevice = ByteAudioKitDevice.CreateByteAudioKitDevice(BAudioKitADMType.BUILDIN, null, (BAudioKitADMConfig) this.LJIIIZ.getValue());
            if (ABIMAudioKitCrashSetting.LIZ().LIZ()) {
                BAudioKitAudioDevicePropertyKey bAudioKitAudioDevicePropertyKey2 = BAudioKitAudioDevicePropertyKey.DEVICE_MODULE_OPT_RESERVER1;
                BAudioKitAudioProperty bAudioKitAudioProperty2 = new BAudioKitAudioProperty();
                bAudioKitAudioProperty2.dataType = BAudioKitAudioPropertyType.BOOL;
                bAudioKitAudioProperty2.data.boolValue = true;
                byteAudioKitDeviceCreateByteAudioKitDevice.setAudioProperty(bAudioKitAudioDevicePropertyKey2, bAudioKitAudioProperty2);
            }
            byteAudioKitDeviceCreateByteAudioKitDevice.addOtherObserver(LJI());
            if (LJIIIIZZ(z2)) {
                byteAudioKitDeviceCreateByteAudioKitDevice.setAudioScenario(BAudioKitAudioScenarioType.COMMUNICATION);
                byteAudioKitDeviceCreateByteAudioKitDevice.setServerConfigure((String) AudioRecordCommunicationConfigSetting.LIZ.getValue());
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("is not normal model: ");
                AudioManager audioManagerLJII2 = LJII();
                if (audioManagerLJII2 != null) {
                    numValueOf = Integer.valueOf(audioManagerLJII2.getMode());
                } else {
                    numValueOf = null;
                }
                sb6.append(numValueOf);
                sb6.append(' ');
                IMLog2.LJIIJ(iMModuleTag5, StringBuilderCache.release(sb6), null);
            } else {
                if (((Boolean) ABAudioKitVolumeInValidSetting.LIZ.getValue()).booleanValue()) {
                    byteAudioKitDeviceCreateByteAudioKitDevice.setAudioScenario(BAudioKitAudioScenarioType.MEDIA);
                }
                byteAudioKitDeviceCreateByteAudioKitDevice.setServerConfigure((String) AudioRecordConfigSetting.LIZ.getValue());
                z3 = false;
            }
            BAudioKitAudioDevicePropertyKey bAudioKitAudioDevicePropertyKey3 = BAudioKitAudioDevicePropertyKey.DEVICE_MODULE_OPT_REPORT_UPDATE_DURATION;
            BAudioKitAudioProperty bAudioKitAudioProperty3 = new BAudioKitAudioProperty();
            BAudioKitAudioPropertyType bAudioKitAudioPropertyType = BAudioKitAudioPropertyType.INT;
            bAudioKitAudioProperty3.dataType = bAudioKitAudioPropertyType;
            bAudioKitAudioProperty3.data.intValue = (int) AudioRecordCommonSetting.LIZ().getReportLogDelay();
            byteAudioKitDeviceCreateByteAudioKitDevice.setAudioProperty(bAudioKitAudioDevicePropertyKey3, bAudioKitAudioProperty3);
            this.LJIILIIL = byteAudioKitDeviceCreateByteAudioKitDevice;
            byteAudioKitDeviceCreateByteAudioKitDevice.open();
            if (z3 && (byteAudioKitDevice = this.LJIILIIL) != null) {
                byteAudioKitDevice.setAudioScenario(BAudioKitAudioScenarioType.COMMUNICATION);
            }
            ByteAudioKitStreamModule byteAudioKitStreamModuleCreateByteAudioKitStreamModule = ByteAudioKitStreamModule.createByteAudioKitStreamModule(this.LJIILIIL, null, 0L);
            this.LJIILJJIL = byteAudioKitStreamModuleCreateByteAudioKitStreamModule;
            if (byteAudioKitStreamModuleCreateByteAudioKitStreamModule != null && (bAudioKitAudioInputStreamCreateAudioInputStream = byteAudioKitStreamModuleCreateByteAudioKitStreamModule.createAudioInputStream("pcmInputStream")) != null) {
                bAudioKitAudioInputStreamCreateAudioInputStream.setAudioStreamConfig((BAudioKitAudioInputStreamConfig) this.LJIIJ.getValue());
            } else {
                bAudioKitAudioInputStreamCreateAudioInputStream = null;
            }
            this.LJIILL = bAudioKitAudioInputStreamCreateAudioInputStream;
            if (bAudioKitAudioInputStreamCreateAudioInputStream != null) {
                bAudioKitAudioInputStreamCreateAudioInputStream.init();
            }
            ByteAudioKitStreamModule byteAudioKitStreamModule = this.LJIILJJIL;
            if (byteAudioKitStreamModule != null && (bAudioKitAudioInputStreamCreateAudioInputStream2 = byteAudioKitStreamModule.createAudioInputStream("fileInputStream")) != null) {
                bAudioKitAudioInputStreamCreateAudioInputStream2.setAudioStreamConfig((BAudioKitAudioInputStreamConfig) this.LJIIJJI.getValue());
            } else {
                bAudioKitAudioInputStreamCreateAudioInputStream2 = null;
            }
            this.LJIILLIIL = bAudioKitAudioInputStreamCreateAudioInputStream2;
            if (ABIMAudioKitCrashSetting.LIZ().LIZIZ() > 0 && (bAudioKitAudioInputStream = this.LJIILLIIL) != null) {
                BAudioKitAudioStreamPropertyKey bAudioKitAudioStreamPropertyKey = BAudioKitAudioStreamPropertyKey.OUTPUT_STREAM_PROPERTY_BASE;
                BAudioKitAudioProperty bAudioKitAudioProperty4 = new BAudioKitAudioProperty();
                bAudioKitAudioProperty4.dataType = bAudioKitAudioPropertyType;
                bAudioKitAudioProperty4.data.intValue = ABIMAudioKitCrashSetting.LIZ().LIZIZ();
                bAudioKitAudioInputStream.setAudioProperty(bAudioKitAudioStreamPropertyKey, bAudioKitAudioProperty4);
            }
            BAudioKitAudioInputStream bAudioKitAudioInputStream2 = this.LJIILLIIL;
            if (bAudioKitAudioInputStream2 != null) {
                bAudioKitAudioInputStream2.init();
            }
        }
        ByteAudioKitDevice byteAudioKitDevice7 = this.LJIILIIL;
        if (byteAudioKitDevice7 != null) {
            byteAudioKitDevice7.enableCaptureVolumeReport(AudioRecordCommonSetting.LIZ().getVolumeReportInterval());
        }
        ByteAudioKitDevice byteAudioKitDevice8 = this.LJIILIIL;
        if (byteAudioKitDevice8 != null) {
            byteAudioKitDevice8.startCapture();
        }
        IMModuleTag iMModuleTag6 = IMModuleTag.AUDIO_RECORD;
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("pcmInputStream start ");
        BAudioKitAudioInputStream bAudioKitAudioInputStream3 = this.LJIILL;
        if (bAudioKitAudioInputStream3 != null) {
            numValueOf2 = Integer.valueOf(bAudioKitAudioInputStream3.hashCode());
        } else {
            numValueOf2 = null;
        }
        sb7.append(numValueOf2);
        sb7.append(' ');
        ByteAudioKitStreamModule byteAudioKitStreamModule2 = this.LJIILJJIL;
        if (byteAudioKitStreamModule2 != null) {
            numValueOf3 = Integer.valueOf(byteAudioKitStreamModule2.hashCode());
        } else {
            numValueOf3 = null;
        }
        sb7.append(numValueOf3);
        IMLog2.LJIIJ(iMModuleTag6, StringBuilderCache.release(sb7), null);
        if (ABIMAudioKitCrashSetting.LIZ().LJI()) {
            BAudioKitAudioInputStream bAudioKitAudioInputStream4 = this.LJIILL;
            if (bAudioKitAudioInputStream4 != null) {
                bAudioKitAudioInputStream4.start(null, false);
            }
            BAudioKitAudioInputStream bAudioKitAudioInputStream5 = this.LJIILL;
            if (bAudioKitAudioInputStream5 != null) {
                bAudioKitAudioInputStream5.addAudioSink((C2372401Hn9) this.LJII.getValue(), false);
            }
        } else {
            BAudioKitAudioInputStream bAudioKitAudioInputStream6 = this.LJIILL;
            if (bAudioKitAudioInputStream6 != null) {
                bAudioKitAudioInputStream6.start((C2372401Hn9) this.LJII.getValue(), false);
            }
        }
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("fileInputStream start ");
        BAudioKitAudioInputStream bAudioKitAudioInputStream7 = this.LJIILLIIL;
        if (bAudioKitAudioInputStream7 != null) {
            numValueOf4 = Integer.valueOf(bAudioKitAudioInputStream7.hashCode());
        } else {
            numValueOf4 = null;
        }
        sb8.append(numValueOf4);
        sb8.append(' ');
        ByteAudioKitStreamModule byteAudioKitStreamModule3 = this.LJIILJJIL;
        if (byteAudioKitStreamModule3 != null) {
            numValueOf5 = Integer.valueOf(byteAudioKitStreamModule3.hashCode());
        } else {
            numValueOf5 = null;
        }
        sb8.append(numValueOf5);
        IMLog2.LJIIJ(iMModuleTag6, StringBuilderCache.release(sb8), null);
        BAudioKitAudioInputStream bAudioKitAudioInputStream8 = this.LJIILLIIL;
        if (bAudioKitAudioInputStream8 != null) {
            bAudioKitAudioInputStream8.start(null, false);
        }
        this.LJ = filePath;
        if (((Boolean) AudioKitMoreInfoSettings.LIZ.getValue()).booleanValue()) {
            BAudioKitAudioInputStream bAudioKitAudioInputStream9 = this.LJIILLIIL;
            if (bAudioKitAudioInputStream9 != null) {
                BAudioKitMp4WriterConfig bAudioKitMp4WriterConfig = (BAudioKitMp4WriterConfig) this.LJIIL.getValue();
                bAudioKitMp4WriterConfig.filePath = filePath;
                bAudioKitAudioInputStream9.startMp4WriterWithResult(bAudioKitMp4WriterConfig, (IBAudioKitAudioRecorderObserver) this.LJIIIIZZ.getValue());
                return;
            }
            return;
        }
        BAudioKitAudioInputStream bAudioKitAudioInputStream10 = this.LJIILLIIL;
        if (bAudioKitAudioInputStream10 == null) {
            return;
        }
        BAudioKitMp4WriterConfig bAudioKitMp4WriterConfig2 = (BAudioKitMp4WriterConfig) this.LJIIL.getValue();
        bAudioKitMp4WriterConfig2.filePath = filePath;
        bAudioKitAudioInputStream10.startMp4Writer(bAudioKitMp4WriterConfig2, (IBAudioKitAudioRecorderObserver) this.LJIIIIZZ.getValue());
    }
}
