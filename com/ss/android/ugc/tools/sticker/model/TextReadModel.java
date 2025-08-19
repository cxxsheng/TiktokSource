package com.ss.android.ugc.tools.sticker.model;

import X.C1FGX;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class TextReadModel implements C1FGX, Serializable {
    public List<String> audioPathList;
    public String audioText;
    public int audioTrackDuration;
    public String audioTrackFilePath;
    public int audioTrackIndex;
    public int endTime;
    public boolean hasReadTextAudio;
    public boolean isSelfTone;
    public String nleAudioTrackUuid;
    public List<String> readTextList;
    public String selectTabName;
    public String speakerID;
    public int startTime;
    public String templateBindTTSId;
    public String templateOriginalSlotId;
    public List<String> ttsChallenges;
    public int uiEndTime;
    public int uiStartTime;
    public String voiceEffectId;

    @Override // X.C1FGX
    public List<String> getAudioPathList() {
        return this.audioPathList;
    }

    @Override // X.C1FGX
    public String getAudioText() {
        return this.audioText;
    }

    @Override // X.C1FGX
    public int getAudioTrackDuration() {
        return this.audioTrackDuration;
    }

    @Override // X.C1FGX
    public String getAudioTrackFilePath() {
        return this.audioTrackFilePath;
    }

    @Override // X.C1FGX
    public int getAudioTrackIndex() {
        return this.audioTrackIndex;
    }

    @Override // X.C1FGX
    public int getEndTime() {
        return this.endTime;
    }

    @Override // X.C1FGX
    public boolean getHasReadTextAudio() {
        return this.hasReadTextAudio;
    }

    @Override // X.C1FGX
    public String getNleAudioTrackUuid() {
        return this.nleAudioTrackUuid;
    }

    @Override // X.C1FGX
    public List<String> getReadTextList() {
        return this.readTextList;
    }

    public String getSelectTabName() {
        return this.selectTabName;
    }

    @Override // X.C1FGX
    public String getSpeakerID() {
        return this.speakerID;
    }

    @Override // X.C1FGX
    public int getStartTime() {
        return this.startTime;
    }

    @Override // X.C1FGX
    public String getTemplateBindTTSId() {
        return this.templateBindTTSId;
    }

    @Override // X.C1FGX
    public String getTemplateOriginalSlotId() {
        return this.templateOriginalSlotId;
    }

    @Override // X.C1FGX
    public List<String> getTtsChallenges() {
        return this.ttsChallenges;
    }

    public int getUiEndTime() {
        return this.uiEndTime;
    }

    public int getUiStartTime() {
        return this.uiStartTime;
    }

    @Override // X.C1FGX
    public String getVoiceEffectId() {
        return this.voiceEffectId;
    }

    @Override // X.C1FGX
    public boolean isSelfTone() {
        return this.isSelfTone;
    }

    public TextReadModel() {
        this(0, -2, 0, -2, false, -1, "", 0, null, null, new ArrayList(), null, new ArrayList(), null, null, "", false, null, null);
    }

    @Override // X.C1FGX
    public void setAudioText(String str) {
        this.audioText = str;
    }

    @Override // X.C1FGX
    public void setAudioTrackDuration(int i) {
        this.audioTrackDuration = i;
    }

    @Override // X.C1FGX
    public void setAudioTrackFilePath(String str) {
        this.audioTrackFilePath = str;
    }

    @Override // X.C1FGX
    public void setAudioTrackIndex(int i) {
        this.audioTrackIndex = i;
    }

    public void setEndTime(int i) {
        this.endTime = i;
    }

    @Override // X.C1FGX
    public void setHasReadTextAudio(boolean z) {
        this.hasReadTextAudio = z;
    }

    @Override // X.C1FGX
    public void setSelfTone(boolean z) {
        this.isSelfTone = z;
    }

    @Override // X.C1FGX
    public void setSpeakerID(String str) {
        this.speakerID = str;
    }

    public void setStartTime(int i) {
        this.startTime = i;
    }

    public void setTemplateBindTTSId(String str) {
        this.templateBindTTSId = str;
    }

    public void setTemplateOriginalSlotId(String str) {
        this.templateOriginalSlotId = str;
    }

    @Override // X.C1FGX
    public void setTtsChallenges(List<String> list) {
        this.ttsChallenges = list;
    }

    public void setUiEndTime(int i) {
        this.uiEndTime = i;
    }

    public void setUiStartTime(int i) {
        this.uiStartTime = i;
    }

    @Override // X.C1FGX
    public void setVoiceEffectId(String str) {
        this.voiceEffectId = str;
    }

    public void setAudioPathList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.audioPathList = list;
    }

    @Override // X.C1FGX
    public void setNleAudioTrackUuid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nleAudioTrackUuid = str;
    }

    public void setReadTextList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.readTextList = list;
    }

    @Override // X.C1FGX
    public void setSelectTabName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectTabName = str;
    }

    public TextReadModel(int i, int i2, int i3, int i4, boolean z, int i5, String nleAudioTrackUuid, int i6, String str, String str2, List<String> audioPathList, String str3, List<String> readTextList, List<String> list, String str4, String selectTabName, boolean z2, String str5, String str6) {
        Intrinsics.checkNotNullParameter(nleAudioTrackUuid, "nleAudioTrackUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(readTextList, "readTextList");
        Intrinsics.checkNotNullParameter(selectTabName, "selectTabName");
        this.startTime = i;
        this.endTime = i2;
        this.uiStartTime = i3;
        this.uiEndTime = i4;
        this.hasReadTextAudio = z;
        this.audioTrackIndex = i5;
        this.nleAudioTrackUuid = nleAudioTrackUuid;
        this.audioTrackDuration = i6;
        this.audioTrackFilePath = str;
        this.audioText = str2;
        this.audioPathList = audioPathList;
        this.speakerID = str3;
        this.readTextList = readTextList;
        this.ttsChallenges = list;
        this.voiceEffectId = str4;
        this.selectTabName = selectTabName;
        this.isSelfTone = z2;
        this.templateBindTTSId = str5;
        this.templateOriginalSlotId = str6;
    }
}
