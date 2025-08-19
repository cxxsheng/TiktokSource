package com.ss.byteaudiokit.type.device;

/* loaded from: classes49.dex */
public class BAudioKitADMInputReport {
    public int aecChannelMode;
    public int aecDelayChange;
    public int aecDelayEstimate;
    public String audioDeviceMode;
    public int audioEmbeddingModelState;
    public String audioLayer;
    public int audioMusicModelState;
    public int audioMusicScene;
    public String audioRouter;
    public int captureLossCnt;
    public float[] captureSpectrumIndication;
    public int captureVadIndication;
    public int delayDiff;
    public int diagnoseDelay;
    public int diagnoseDelayChange;
    public double divergentFilterFraction;
    public long earMonitorDelayMs;
    public float earMonitorFilterInputLevel;
    public float earMonitorFilterOutputLevel;
    public float earMonitorFilterRtf;
    public int echoDelayUsed;
    public int howlDetectNums;
    public boolean howlDetectSwitch;
    public int howlSuppressNumThres;
    public int howlSuppressNums;
    public boolean hwEarMonitorEnable;
    public boolean isRecordStarted;
    public boolean isScreenStarted;
    public boolean loudnormEnable;
    public int micAagcType;
    public int micDagcType;
    public boolean micMute;
    public int micVolume;
    public boolean musicSceneSwitched;
    public double nlpDb;
    public float nnresGainMean;
    public int nnresModelState;
    public boolean pitchVad;
    public int prepAagcVolume;
    public boolean prepAecEnable;
    public int prepAecInputLevel;
    public int prepAecLevel;
    public int prepAecMode;
    public double prepAecOutputFullRange;
    public int prepAecOutputLevel;
    public double prepAecRtf;
    public int prepAecScene;
    public boolean prepAecTypeSwitchEnable;
    public boolean prepAecTypeSwitched;
    public boolean prepAgcEnable;
    public float prepAgcGainDb;
    public int prepAgcMode;
    public int prepAgcOutputLevel;
    public double prepAgcRtf;
    public boolean prepAnsEnable;
    public int prepAnsLevel;
    public int prepAnsMode;
    public int prepAnsOutputLevel;
    public double prepAnsRtf;
    public double prepAudioSceneRtf;
    public int prepBackFilterInputLevel;
    public int prepBackFilterOutputLevel;
    public double prepBackFilterRtf;
    public int prepChannelNumber;
    public int prepChannelSelect;
    public int prepDeclipperCount;
    public int prepDeclipperTime;
    public float prepDenoiseDb;
    public boolean prepEchoCheckEnable;
    public int prepEchoDelayMedianMs;
    public int prepEchoDelayMs;
    public int prepEchoDelayStandardDeviationMs;
    public double prepEchoReturnLoss;
    public double prepEchoReturnLossEnhancement;
    public int prepFrontAecDelayMs;
    public boolean prepFrontAecEnable;
    public int prepFrontAecLevel;
    public int prepFrontAecMode;
    public int prepFrontFilterInputLevel;
    public int prepFrontFilterOutputLevel;
    public double prepFrontFilterRtf;
    public int prepMicAinrStatus;
    public int prepMicAinrType;
    public boolean prepMicAnrEnable;
    public int prepMicNoiseLevel;
    public int prepMicNoiseLevelNs;
    public int prepMicNsGradde;
    public int prepMicSnr;
    public int prepMicSpeechLevel;
    public double prepNonlinearProcessSuppression;
    public int prepPlaybackLevel;
    public float prepQualityScore;
    public float prepResidualEchoLikelihood;
    public float prepResidualEchoLikelihoodMax;
    public int prepRnnoiseLevel;
    public int prepSampleRate;
    public double prepSmoothAudioLevel;
    public double prepTotalDuration;
    public double prepTotalEnergy;
    public boolean prepVadEnable;
    public boolean prepVadEnableProcess;
    public int prepVadLevel;
    public double prepVadProcessPowerRate;
    public double prepVadProcessRate;
    public double prepVadRtf;
    public int recordChannels;
    public double recordFrameRate;
    public double recordLevel;
    public double recordLevelFullRange;
    public double recordLevelRight;
    public long recordPtsMs;
    public int recordSampleRate;
    public int recordSmoothAudioLevel;
    public double recordTotalDuration;
    public double recordTotalEnergy;
    public float recordVolume;
    public int refDuration;
    public int refMissNum;
    public double screenFrameRate;
    public double screenInputLevel;
    public double screenInputLevelFullRange;
    public double screenInputTotalDuration;
    public double screenInputTotalEnergy;
    public double screenInputVolume;
    public int selectMic;
    public int selectMicInputLevel;
    public int selectMicOutputLevel;
    public boolean virtualBoostDetected;
    public int virtualBoostMisjudgeNum;
    public int vocalLoudnormInputLevel;
    public int vocalLoudnormOutputLevel;
    public double vocalLoudnormRtf;

    public String toString() {
        return "";
    }

    public static BAudioKitADMInputReport create() {
        return new BAudioKitADMInputReport();
    }

    private void setAecChannelMode(int i) {
        this.aecChannelMode = i;
    }

    private void setAecDelayChange(int i) {
        this.aecDelayChange = i;
    }

    private void setAecDelayEstimate(int i) {
        this.aecDelayEstimate = i;
    }

    private void setAudioDeviceMode(String str) {
        this.audioDeviceMode = str;
    }

    private void setAudioEmbeddingModelState(int i) {
        this.audioEmbeddingModelState = i;
    }

    private void setAudioLayer(String str) {
        this.audioLayer = str;
    }

    private void setAudioMusicModelState(int i) {
        this.audioMusicModelState = i;
    }

    private void setAudioMusicScene(int i) {
        this.audioMusicScene = i;
    }

    private void setAudioRouter(String str) {
        this.audioRouter = str;
    }

    private void setCaptureLossCnt(int i) {
        this.captureLossCnt = i;
    }

    private void setCaptureSpectrumIndication(float[] fArr) {
        this.captureSpectrumIndication = fArr;
    }

    private void setCaptureVadIndication(int i) {
        this.captureVadIndication = i;
    }

    private void setDelayDiff(int i) {
        this.delayDiff = i;
    }

    private void setDiagnoseDelay(int i) {
        this.diagnoseDelay = i;
    }

    private void setDiagnoseDelayChange(int i) {
        this.diagnoseDelayChange = i;
    }

    private void setDivergentFilterFraction(double d) {
        this.divergentFilterFraction = d;
    }

    private void setEarMonitorDelayMs(long j) {
        this.earMonitorDelayMs = j;
    }

    private void setEarMonitorFilterInputLevel(float f) {
        this.earMonitorFilterInputLevel = f;
    }

    private void setEarMonitorFilterOutputLevel(float f) {
        this.earMonitorFilterOutputLevel = f;
    }

    private void setEarMonitorFilterRtf(float f) {
        this.earMonitorFilterRtf = f;
    }

    private void setEchoDelayUsed(int i) {
        this.echoDelayUsed = i;
    }

    private void setHowlDetectNums(int i) {
        this.howlDetectNums = i;
    }

    private void setHowlDetectSwitch(boolean z) {
        this.howlDetectSwitch = z;
    }

    private void setHowlSuppressNumThres(int i) {
        this.howlSuppressNumThres = i;
    }

    private void setHowlSuppressNums(int i) {
        this.howlSuppressNums = i;
    }

    private void setHwEarMonitorEnable(boolean z) {
        this.hwEarMonitorEnable = z;
    }

    private void setLoudnormEnable(boolean z) {
        this.loudnormEnable = z;
    }

    private void setMicAagcType(int i) {
        this.micAagcType = i;
    }

    private void setMicDagcType(int i) {
        this.micDagcType = i;
    }

    private void setMicMute(boolean z) {
        this.micMute = z;
    }

    private void setMicVolume(int i) {
        this.micVolume = i;
    }

    private void setMusicSceneSwitched(boolean z) {
        this.musicSceneSwitched = z;
    }

    private void setNlpDb(double d) {
        this.nlpDb = d;
    }

    private void setNnresGainMean(float f) {
        this.nnresGainMean = f;
    }

    private void setNnresModelState(int i) {
        this.nnresModelState = i;
    }

    private void setPitchVad(boolean z) {
        this.pitchVad = z;
    }

    private void setPrepAagcVolume(int i) {
        this.prepAagcVolume = i;
    }

    private void setPrepAecEnable(boolean z) {
        this.prepAecEnable = z;
    }

    private void setPrepAecInputLevel(int i) {
        this.prepAecInputLevel = i;
    }

    private void setPrepAecLevel(int i) {
        this.prepAecLevel = i;
    }

    private void setPrepAecMode(int i) {
        this.prepAecMode = i;
    }

    private void setPrepAecOutputFullRange(double d) {
        this.prepAecOutputFullRange = d;
    }

    private void setPrepAecOutputLevel(int i) {
        this.prepAecOutputLevel = i;
    }

    private void setPrepAecRtf(double d) {
        this.prepAecRtf = d;
    }

    private void setPrepAecScene(int i) {
        this.prepAecScene = i;
    }

    private void setPrepAecTypeSwitchEnable(boolean z) {
        this.prepAecTypeSwitchEnable = z;
    }

    private void setPrepAecTypeSwitched(boolean z) {
        this.prepAecTypeSwitched = z;
    }

    private void setPrepAgcEnable(boolean z) {
        this.prepAgcEnable = z;
    }

    private void setPrepAgcGainDb(float f) {
        this.prepAgcGainDb = f;
    }

    private void setPrepAgcMode(int i) {
        this.prepAgcMode = i;
    }

    private void setPrepAgcOutputLevel(int i) {
        this.prepAgcOutputLevel = i;
    }

    private void setPrepAgcRtf(double d) {
        this.prepAgcRtf = d;
    }

    private void setPrepAnsEnable(boolean z) {
        this.prepAnsEnable = z;
    }

    private void setPrepAnsLevel(int i) {
        this.prepAnsLevel = i;
    }

    private void setPrepAnsMode(int i) {
        this.prepAnsMode = i;
    }

    private void setPrepAnsOutputLevel(int i) {
        this.prepAnsOutputLevel = i;
    }

    private void setPrepAnsRtf(double d) {
        this.prepAnsRtf = d;
    }

    private void setPrepBackFilterInputLevel(int i) {
        this.prepBackFilterInputLevel = i;
    }

    private void setPrepBackFilterOutputLevel(int i) {
        this.prepBackFilterOutputLevel = i;
    }

    private void setPrepBackFilterRtf(double d) {
        this.prepBackFilterRtf = d;
    }

    private void setPrepChannelNumber(int i) {
        this.prepChannelNumber = i;
    }

    private void setPrepChannelSelect(int i) {
        this.prepChannelSelect = i;
    }

    private void setPrepDeclipperCount(int i) {
        this.prepDeclipperCount = i;
    }

    private void setPrepDeclipperTime(int i) {
        this.prepDeclipperTime = i;
    }

    private void setPrepDenoiseDb(float f) {
        this.prepDenoiseDb = f;
    }

    private void setPrepEchoCheckEnable(boolean z) {
        this.prepEchoCheckEnable = z;
    }

    private void setPrepEchoDelayMedianMs(int i) {
        this.prepEchoDelayMedianMs = i;
    }

    private void setPrepEchoDelayMs(int i) {
        this.prepEchoDelayMs = i;
    }

    private void setPrepEchoDelayStandardDeviationMs(int i) {
        this.prepEchoDelayStandardDeviationMs = i;
    }

    private void setPrepEchoReturnLoss(double d) {
        this.prepEchoReturnLoss = d;
    }

    private void setPrepEchoReturnLossEnhancement(double d) {
        this.prepEchoReturnLossEnhancement = d;
    }

    private void setPrepFrontAecDelayMs(int i) {
        this.prepFrontAecDelayMs = i;
    }

    private void setPrepFrontAecEnable(boolean z) {
        this.prepFrontAecEnable = z;
    }

    private void setPrepFrontAecLevel(int i) {
        this.prepFrontAecLevel = i;
    }

    private void setPrepFrontAecMode(int i) {
        this.prepFrontAecMode = i;
    }

    private void setPrepFrontFilterInputLevel(int i) {
        this.prepFrontFilterInputLevel = i;
    }

    private void setPrepFrontFilterOutputLevel(int i) {
        this.prepFrontFilterOutputLevel = i;
    }

    private void setPrepFrontFilterRtf(double d) {
        this.prepFrontFilterRtf = d;
    }

    private void setPrepMicAinrStatus(int i) {
        this.prepMicAinrStatus = i;
    }

    private void setPrepMicAinrType(int i) {
        this.prepMicAinrType = i;
    }

    private void setPrepMicAnrEnable(boolean z) {
        this.prepMicAnrEnable = z;
    }

    private void setPrepMicNoiseLevel(int i) {
        this.prepMicNoiseLevel = i;
    }

    private void setPrepMicNoiseLevelNs(int i) {
        this.prepMicNoiseLevelNs = i;
    }

    private void setPrepMicNsGradde(int i) {
        this.prepMicNsGradde = i;
    }

    private void setPrepMicSnr(int i) {
        this.prepMicSnr = i;
    }

    private void setPrepMicSpeechLevel(int i) {
        this.prepMicSpeechLevel = i;
    }

    private void setPrepNonlinearProcessSuppression(double d) {
        this.prepNonlinearProcessSuppression = d;
    }

    private void setPrepPlaybackLevel(int i) {
        this.prepPlaybackLevel = i;
    }

    private void setPrepQualityScore(float f) {
        this.prepQualityScore = f;
    }

    private void setPrepResidualEchoLikelihood(float f) {
        this.prepResidualEchoLikelihood = f;
    }

    private void setPrepResidualEchoLikelihoodMax(float f) {
        this.prepResidualEchoLikelihoodMax = f;
    }

    private void setPrepRnnoiseLevel(int i) {
        this.prepRnnoiseLevel = i;
    }

    private void setPrepSampleRate(int i) {
        this.prepSampleRate = i;
    }

    private void setPrepSmoothAudioLevel(double d) {
        this.prepSmoothAudioLevel = d;
    }

    private void setPrepTotalDuration(double d) {
        this.prepTotalDuration = d;
    }

    private void setPrepTotalEnergy(double d) {
        this.prepTotalEnergy = d;
    }

    private void setPrepVadEnable(boolean z) {
        this.prepVadEnable = z;
    }

    private void setPrepVadEnableProcess(boolean z) {
        this.prepVadEnableProcess = z;
    }

    private void setPrepVadLevel(int i) {
        this.prepVadLevel = i;
    }

    private void setPrepVadProcessPowerRate(double d) {
        this.prepVadProcessPowerRate = d;
    }

    private void setPrepVadProcessRate(double d) {
        this.prepVadProcessRate = d;
    }

    private void setPrepVadRtf(double d) {
        this.prepVadRtf = d;
    }

    private void setRecordChannels(int i) {
        this.recordChannels = i;
    }

    private void setRecordFrameRate(double d) {
        this.recordFrameRate = d;
    }

    private void setRecordLevel(double d) {
        this.recordLevel = d;
    }

    private void setRecordLevelFullRange(double d) {
        this.recordLevelFullRange = d;
    }

    private void setRecordLevelRight(double d) {
        this.recordLevelRight = d;
    }

    private void setRecordPtsMs(long j) {
        this.recordPtsMs = j;
    }

    private void setRecordSampleRate(int i) {
        this.recordSampleRate = i;
    }

    private void setRecordSmoothAudioLevel(int i) {
        this.recordSmoothAudioLevel = i;
    }

    private void setRecordStarted(boolean z) {
        this.isRecordStarted = z;
    }

    private void setRecordTotalDuration(double d) {
        this.recordTotalDuration = d;
    }

    private void setRecordTotalEnergy(double d) {
        this.recordTotalEnergy = d;
    }

    private void setRecordVolume(float f) {
        this.recordVolume = f;
    }

    private void setRefDuration(int i) {
        this.refDuration = i;
    }

    private void setRefMissNum(int i) {
        this.refMissNum = i;
    }

    private void setScreenFrameRate(double d) {
        this.screenFrameRate = d;
    }

    private void setScreenInputLevel(double d) {
        this.screenInputLevel = d;
    }

    private void setScreenInputLevelFullRange(double d) {
        this.screenInputLevelFullRange = d;
    }

    private void setScreenInputTotalDuration(double d) {
        this.screenInputTotalDuration = d;
    }

    private void setScreenInputTotalEnergy(double d) {
        this.screenInputTotalEnergy = d;
    }

    private void setScreenInputVolume(double d) {
        this.screenInputVolume = d;
    }

    private void setScreenStarted(boolean z) {
        this.isScreenStarted = z;
    }

    private void setSelectMic(int i) {
        this.selectMic = i;
    }

    private void setSelectMicInputLevel(int i) {
        this.selectMicInputLevel = i;
    }

    private void setSelectMicOutputLevel(int i) {
        this.selectMicOutputLevel = i;
    }

    private void setVirtualBoostDetected(boolean z) {
        this.virtualBoostDetected = z;
    }

    private void setVirtualBoostMisjudgeNum(int i) {
        this.virtualBoostMisjudgeNum = i;
    }

    private void setVocalLoudnormInputLevel(int i) {
        this.vocalLoudnormInputLevel = i;
    }

    private void setVocalLoudnormOutputLevel(int i) {
        this.vocalLoudnormOutputLevel = i;
    }

    private void setVocalLoudnormRtf(double d) {
        this.vocalLoudnormRtf = d;
    }

    private void setPrepAudioSceneRtf(double d) {
        this.prepAudioSceneRtf = this.prepAudioSceneRtf;
    }
}
