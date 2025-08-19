package com.ss.android.ugc.tools.sticker.text;

import X.C1FGX;
import X.InterfaceC735680Smh;
import android.graphics.Typeface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.tools.sticker.model.BaseStickerModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class TextStickerModel extends BaseStickerModel implements C1FGX {

    @SerializedName("ai_generated_text_cnt")
    public int aiGeneratedTextCnt;

    @SerializedName("align")
    public int alignMode;

    @SerializedName("alpha")
    public float alpha;
    public boolean applyShadow;
    public List<String> audioPathList;
    public String audioText;
    public int audioTrackDuration;
    public String audioTrackFilePath;
    public int audioTrackIndex;
    public List<? extends InterfaceC735680Smh> bubbleItems;

    @SerializedName("canUseUnderLine")
    public boolean canUseUnderLine;

    @SerializedName("x")
    public float centerX;

    @SerializedName("y")
    public float centerY;

    @SerializedName("click_action")
    public int clickAction;

    @SerializedName("create_time_stamp")
    public long createTimeStamp;

    @SerializedName("is_disallow_delete")
    public boolean deletable;

    @SerializedName("enable_pan")
    public boolean enablePan;

    @SerializedName("enable_rotate")
    public boolean enableRotate;

    @SerializedName("enable_scale")
    public boolean enableScale;

    @SerializedName("mEndTime")
    public int endTime;
    public int extraLineSpacing;
    public float fontSize;
    public String fontType;

    @SerializedName("has_edit_time")
    public boolean hasEditTime;
    public boolean hasReadTextAudio;

    @SerializedName("is_ai_generated_text")
    public int isAIGeneratedText;
    public boolean isAutoAdd;

    @SerializedName("is_disallow_all_interaction")
    public boolean isDisallowAllInteraction;

    @SerializedName("is_disallow_edit")
    public boolean isDisallowEdit;

    @SerializedName("isLeftAxis")
    public boolean isLeftAxis;
    public boolean isNoteNewSturct;

    @SerializedName("is_place_holder")
    public boolean isPlaceholder;
    public boolean isSelfTone;

    @SerializedName("maxTBPadding")
    public float maxTBPadding;

    @SerializedName("max_width")
    public int maxWidth;
    public boolean needBoarderLine;
    public String nleAudioTrackUuid;

    @SerializedName("normalized_center_x")
    public float normalizedCenterX;

    @SerializedName("normalized_center_y")
    public float normalizedCenterY;
    public float normalizedHeight;
    public float normalizedWidth;

    @SerializedName("r")
    public float rotation;

    @SerializedName("s")
    public float scale;
    public String selectTabName;
    public String speakerID;

    @SerializedName("mStartTime")
    public int startTime;

    @SerializedName("sticker_nle_uuid")
    public String stickerNleUuid;
    public float strokeWidth;
    public String templateBindTTSId;
    public String templateOriginalSlotId;

    @SerializedName("color")
    public int textColor;
    public List<? extends TextExtraStruct> textExtraList;
    public int textLabelDrawableResId;
    public int textLabelHeightInPx;

    @SerializedName("text_str_ary")
    public List<String> textList;

    @SerializedName("textMode")
    public int textMode;

    @SerializedName("text_sticker_type")
    public Integer textStickerType;

    @SerializedName("time_range_type")
    public int timeRangeType;
    public List<String> ttsChallenges;
    public Typeface typeface;

    @SerializedName("mUIEndTime")
    public int uiEndTime;

    @SerializedName("mUIStartTime")
    public int uiStartTime;
    public boolean useDefaultFontBackup;
    public boolean useVERender;
    public String voiceEffectId;
    public int yOffset;

    public static /* synthetic */ void getBubbleItems$annotations() {
    }

    public static /* synthetic */ void getExtraLineSpacing$annotations() {
    }

    public static /* synthetic */ void getTypeface$annotations() {
    }

    public static /* synthetic */ void getYOffset$annotations() {
    }

    public final int getAiGeneratedTextCnt() {
        return this.aiGeneratedTextCnt;
    }

    public final int getAlignMode() {
        return this.alignMode;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final boolean getApplyShadow() {
        return this.applyShadow;
    }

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

    public final List<InterfaceC735680Smh> getBubbleItems() {
        return this.bubbleItems;
    }

    public final boolean getCanUseUnderLine() {
        return this.canUseUnderLine;
    }

    @Override // com.ss.android.ugc.tools.sticker.model.BaseStickerModel
    public float getCenterX() {
        return this.centerX;
    }

    @Override // com.ss.android.ugc.tools.sticker.model.BaseStickerModel
    public float getCenterY() {
        return this.centerY;
    }

    public final int getClickAction() {
        return this.clickAction;
    }

    public final long getCreateTimeStamp() {
        return this.createTimeStamp;
    }

    public final boolean getDeletable() {
        return this.deletable;
    }

    public final boolean getEnablePan() {
        return this.enablePan;
    }

    public final boolean getEnableRotate() {
        return this.enableRotate;
    }

    public final boolean getEnableScale() {
        return this.enableScale;
    }

    @Override // com.ss.android.ugc.tools.sticker.model.BaseStickerModel, X.C1FGX
    public int getEndTime() {
        return this.endTime;
    }

    public final int getExtraLineSpacing() {
        return this.extraLineSpacing;
    }

    public final float getFontSize() {
        return this.fontSize;
    }

    public final String getFontType() {
        return this.fontType;
    }

    public final boolean getHasEditTime() {
        return this.hasEditTime;
    }

    @Override // X.C1FGX
    public boolean getHasReadTextAudio() {
        return this.hasReadTextAudio;
    }

    public final float getMaxTBPadding() {
        return this.maxTBPadding;
    }

    public final int getMaxWidth() {
        return this.maxWidth;
    }

    public final boolean getNeedBoarderLine() {
        return this.needBoarderLine;
    }

    @Override // X.C1FGX
    public String getNleAudioTrackUuid() {
        return this.nleAudioTrackUuid;
    }

    public final float getNormalizedCenterX() {
        return this.normalizedCenterX;
    }

    public final float getNormalizedCenterY() {
        return this.normalizedCenterY;
    }

    public final float getNormalizedHeight() {
        return this.normalizedHeight;
    }

    public final float getNormalizedWidth() {
        return this.normalizedWidth;
    }

    @Override // X.C1FGX
    public List<String> getReadTextList() {
        return this.textList;
    }

    @Override // com.ss.android.ugc.tools.sticker.model.BaseStickerModel
    public float getRotation() {
        return this.rotation;
    }

    @Override // com.ss.android.ugc.tools.sticker.model.BaseStickerModel
    public float getScale() {
        return this.scale;
    }

    public String getSelectTabName() {
        return this.selectTabName;
    }

    @Override // X.C1FGX
    public String getSpeakerID() {
        return this.speakerID;
    }

    @Override // com.ss.android.ugc.tools.sticker.model.BaseStickerModel, X.C1FGX
    public int getStartTime() {
        return this.startTime;
    }

    public final String getStickerNleUuid() {
        return this.stickerNleUuid;
    }

    public final float getStrokeWidth() {
        return this.strokeWidth;
    }

    @Override // X.C1FGX
    public String getTemplateBindTTSId() {
        return this.templateBindTTSId;
    }

    @Override // X.C1FGX
    public String getTemplateOriginalSlotId() {
        return this.templateOriginalSlotId;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final List<TextExtraStruct> getTextExtraList() {
        return this.textExtraList;
    }

    public final int getTextLabelDrawableResId() {
        return this.textLabelDrawableResId;
    }

    public final int getTextLabelHeightInPx() {
        return this.textLabelHeightInPx;
    }

    public final List<String> getTextList() {
        return this.textList;
    }

    public final int getTextMode() {
        return this.textMode;
    }

    public final Integer getTextStickerType() {
        return this.textStickerType;
    }

    public final int getTimeRangeType() {
        return this.timeRangeType;
    }

    @Override // X.C1FGX
    public List<String> getTtsChallenges() {
        return this.ttsChallenges;
    }

    public final Typeface getTypeface() {
        return this.typeface;
    }

    @Override // com.ss.android.ugc.tools.sticker.model.BaseStickerModel
    public int getUiEndTime() {
        return this.uiEndTime;
    }

    @Override // com.ss.android.ugc.tools.sticker.model.BaseStickerModel
    public int getUiStartTime() {
        return this.uiStartTime;
    }

    public final boolean getUseDefaultFontBackup() {
        return this.useDefaultFontBackup;
    }

    public final boolean getUseVERender() {
        return this.useVERender;
    }

    @Override // X.C1FGX
    public String getVoiceEffectId() {
        return this.voiceEffectId;
    }

    public final int getYOffset() {
        return this.yOffset;
    }

    public final int isAIGeneratedText() {
        return this.isAIGeneratedText;
    }

    public final boolean isAutoAdd() {
        return this.isAutoAdd;
    }

    public final boolean isDisallowAllInteraction() {
        return this.isDisallowAllInteraction;
    }

    public final boolean isDisallowEdit() {
        return this.isDisallowEdit;
    }

    public final boolean isLeftAxis() {
        return this.isLeftAxis;
    }

    public final boolean isNoteNewSturct() {
        return this.isNoteNewSturct;
    }

    public final boolean isPlaceholder() {
        return this.isPlaceholder;
    }

    @Override // X.C1FGX
    public boolean isSelfTone() {
        return this.isSelfTone;
    }

    public final void clearTextStickerLabel() {
        this.textLabelDrawableResId = -1;
        this.textLabelHeightInPx = -1;
    }

    public final boolean isInitPosition() {
        if (getCenterX() == 0.0f && getCenterY() == 0.0f && getScale() == 1.0f && getRotation() == 0.0f) {
            return true;
        }
        return false;
    }

    public TextStickerModel() {
        this(null, 0.0f, 0.0f, false, -1.0f, true, 0.0f, 1.0f, 0, 0, 0, 0, 1, -1, false, 2, new ArrayList(), 28.0f, null, 4.0f, false, -1, "", 0, null, null, null, null, new ArrayList(), null, false, -1, false, true, false, 1.0f, null, 0, 0, true, true, true, null, "", 0L, 0, false, 0.5f, 0.5f, null, false, -1);
    }

    @Override // com.ss.android.ugc.tools.sticker.model.BaseStickerModel
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public TextStickerModel mo991clone() {
        try {
            BaseStickerModel baseStickerModelMo991clone = super.mo991clone();
            Intrinsics.checkNotNull(baseStickerModelMo991clone, "null cannot be cast to non-null type com.ss.android.ugc.tools.sticker.text.TextStickerModel");
            return (TextStickerModel) baseStickerModelMo991clone;
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.st.tex.tex46", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return new TextStickerModel(null, 0.0f, 0.0f, false, -1.0f, true, 0.0f, 1.0f, 0, 0, 0, 0, 1, -1, false, 2, new ArrayList(), 28.0f, null, 4.0f, false, -1, "", 0, null, null, null, null, new ArrayList(), null, false, -1, false, true, false, 1.0f, null, 0, 0, true, true, true, null, "", 0L, 0, false, 0.5f, 0.5f, null, false, -1);
        }
    }

    public int hashCode() {
        int iHashCode;
        int i;
        int i2;
        int i3;
        int iHashCode2;
        int i4;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int i5;
        int i6;
        int i7;
        int i8;
        int iHashCode6;
        int i9;
        int i10;
        int iHashCode7;
        int iFloatToIntBits = Float.floatToIntBits(getCenterX()) * 31;
        Integer num = this.textStickerType;
        int iHashCode8 = 0;
        if (num != null) {
            iHashCode = num.hashCode();
        } else {
            iHashCode = 0;
        }
        int iFloatToIntBits2 = (((iFloatToIntBits + iHashCode) * 31) + Float.floatToIntBits(getCenterY())) * 31;
        int i11 = 1231;
        if (this.isLeftAxis) {
            i = 1231;
        } else {
            i = 1237;
        }
        int iFloatToIntBits3 = (((iFloatToIntBits2 + i) * 31) + Float.floatToIntBits(this.maxTBPadding)) * 31;
        if (this.canUseUnderLine) {
            i2 = 1231;
        } else {
            i2 = 1237;
        }
        int iFloatToIntBits4 = (((((((((((((((((iFloatToIntBits3 + i2) * 31) + Float.floatToIntBits(getRotation())) * 31) + Float.floatToIntBits(getScale())) * 31) + getStartTime()) * 31) + getEndTime()) * 31) + getUiStartTime()) * 31) + getUiEndTime()) * 31) + this.textMode) * 31) + this.textColor) * 31;
        if (this.applyShadow) {
            i3 = 1231;
        } else {
            i3 = 1237;
        }
        int iHashCode9 = (((((((iFloatToIntBits4 + i3) * 31) + this.alignMode) * 31) + this.textList.hashCode()) * 31) + Float.floatToIntBits(this.fontSize)) * 31;
        String str = this.fontType;
        if (str != null) {
            iHashCode2 = str.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int iFloatToIntBits5 = (((iHashCode9 + iHashCode2) * 31) + Float.floatToIntBits(this.strokeWidth)) * 31;
        if (getHasReadTextAudio()) {
            i4 = 1231;
        } else {
            i4 = 1237;
        }
        int audioTrackIndex = (((((((iFloatToIntBits5 + i4) * 31) + getAudioTrackIndex()) * 31) + getNleAudioTrackUuid().hashCode()) * 31) + getAudioTrackDuration()) * 31;
        String audioTrackFilePath = getAudioTrackFilePath();
        if (audioTrackFilePath != null) {
            iHashCode3 = audioTrackFilePath.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i12 = (audioTrackIndex + iHashCode3) * 31;
        String audioText = getAudioText();
        if (audioText != null) {
            iHashCode4 = audioText.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int iHashCode10 = (((i12 + iHashCode4) * 31) + getAudioPathList().hashCode()) * 31;
        String speakerID = getSpeakerID();
        if (speakerID != null) {
            iHashCode5 = speakerID.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i13 = (((iHashCode10 + iHashCode5) * 31) + this.maxWidth) * 31;
        if (this.isDisallowEdit) {
            i5 = 1231;
        } else {
            i5 = 1237;
        }
        int i14 = (i13 + i5) * 31;
        if (this.deletable) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        int i15 = (i14 + i6) * 31;
        if (this.isDisallowAllInteraction) {
            i7 = 1231;
        } else {
            i7 = 1237;
        }
        int iFloatToIntBits6 = (((((((((i15 + i7) * 31) + Float.floatToIntBits(this.alpha)) * 31) + this.typeface.hashCode()) * 31) + this.extraLineSpacing) * 31) + this.yOffset) * 31;
        if (this.useVERender) {
            i8 = 1231;
        } else {
            i8 = 1237;
        }
        int iHashCode11 = (((iFloatToIntBits6 + i8) * 31) + this.bubbleItems.hashCode()) * 31;
        List<? extends TextExtraStruct> list = this.textExtraList;
        if (list != null) {
            iHashCode6 = list.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i16 = (iHashCode11 + iHashCode6) * 31;
        if (this.isAutoAdd) {
            i9 = 1231;
        } else {
            i9 = 1237;
        }
        int iFloatToIntBits7 = (((((i16 + i9) * 31) + Float.floatToIntBits(this.normalizedWidth)) * 31) + Float.floatToIntBits(this.normalizedHeight)) * 31;
        if (this.useDefaultFontBackup) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        int i17 = (iFloatToIntBits7 + i10) * 31;
        String voiceEffectId = getVoiceEffectId();
        if (voiceEffectId != null) {
            iHashCode7 = voiceEffectId.hashCode();
        } else {
            iHashCode7 = 0;
        }
        int i18 = (((((i17 + iHashCode7) * 31) + this.isAIGeneratedText) * 31) + this.aiGeneratedTextCnt) * 31;
        List<String> ttsChallenges = getTtsChallenges();
        if (ttsChallenges != null) {
            iHashCode8 = ttsChallenges.hashCode();
        }
        int iHashCode12 = (((i18 + iHashCode8) * 31) + getSelectTabName().hashCode()) * 31;
        if (!isSelfTone()) {
            i11 = 1237;
        }
        return ((iHashCode12 + i11) * 31) + this.clickAction;
    }

    public final void setAIGeneratedText(int i) {
        this.isAIGeneratedText = i;
    }

    public final void setAiGeneratedTextCnt(int i) {
        this.aiGeneratedTextCnt = i;
    }

    public final void setAlignMode(int i) {
        this.alignMode = i;
    }

    public final void setAlpha(float f) {
        this.alpha = f;
    }

    public final void setApplyShadow(boolean z) {
        this.applyShadow = z;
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

    public final void setAutoAdd(boolean z) {
        this.isAutoAdd = z;
    }

    public final void setCanUseUnderLine(boolean z) {
        this.canUseUnderLine = z;
    }

    @Override // com.ss.android.ugc.tools.sticker.model.BaseStickerModel
    public void setCenterX(float f) {
        this.centerX = f;
    }

    @Override // com.ss.android.ugc.tools.sticker.model.BaseStickerModel
    public void setCenterY(float f) {
        this.centerY = f;
    }

    public final void setClickAction(int i) {
        this.clickAction = i;
    }

    public final void setCreateTimeStamp(long j) {
        this.createTimeStamp = j;
    }

    public final void setDeletable(boolean z) {
        this.deletable = z;
    }

    public final void setDisallowAllInteraction(boolean z) {
        this.isDisallowAllInteraction = z;
    }

    public final void setDisallowEdit(boolean z) {
        this.isDisallowEdit = z;
    }

    public final void setEnablePan(boolean z) {
        this.enablePan = z;
    }

    public final void setEnableRotate(boolean z) {
        this.enableRotate = z;
    }

    public final void setEnableScale(boolean z) {
        this.enableScale = z;
    }

    @Override // com.ss.android.ugc.tools.sticker.model.BaseStickerModel
    public void setEndTime(int i) {
        this.endTime = i;
    }

    public final void setExtraLineSpacing(int i) {
        this.extraLineSpacing = i;
    }

    public final void setFontSize(float f) {
        this.fontSize = f;
    }

    public final void setFontType(String str) {
        this.fontType = str;
    }

    public final void setHasEditTime(boolean z) {
        this.hasEditTime = z;
    }

    @Override // X.C1FGX
    public void setHasReadTextAudio(boolean z) {
        this.hasReadTextAudio = z;
    }

    public final void setLeftAxis(boolean z) {
        this.isLeftAxis = z;
    }

    public final void setMaxTBPadding(float f) {
        this.maxTBPadding = f;
    }

    public final void setMaxWidth(int i) {
        this.maxWidth = i;
    }

    public final void setNeedBoarderLine(boolean z) {
        this.needBoarderLine = z;
    }

    public final void setNormalizedCenterX(float f) {
        this.normalizedCenterX = f;
    }

    public final void setNormalizedCenterY(float f) {
        this.normalizedCenterY = f;
    }

    public final void setNormalizedHeight(float f) {
        this.normalizedHeight = f;
    }

    public final void setNormalizedWidth(float f) {
        this.normalizedWidth = f;
    }

    public final void setNoteNewSturct(boolean z) {
        this.isNoteNewSturct = z;
    }

    public final void setPlaceholder(boolean z) {
        this.isPlaceholder = z;
    }

    @Override // com.ss.android.ugc.tools.sticker.model.BaseStickerModel
    public void setRotation(float f) {
        this.rotation = f;
    }

    @Override // com.ss.android.ugc.tools.sticker.model.BaseStickerModel
    public void setScale(float f) {
        this.scale = f;
    }

    @Override // X.C1FGX
    public void setSelfTone(boolean z) {
        this.isSelfTone = z;
    }

    @Override // X.C1FGX
    public void setSpeakerID(String str) {
        this.speakerID = str;
    }

    @Override // com.ss.android.ugc.tools.sticker.model.BaseStickerModel
    public void setStartTime(int i) {
        this.startTime = i;
    }

    public final void setStickerNleUuid(String str) {
        this.stickerNleUuid = str;
    }

    public final void setStrokeWidth(float f) {
        this.strokeWidth = f;
    }

    public void setTemplateBindTTSId(String str) {
        this.templateBindTTSId = str;
    }

    public void setTemplateOriginalSlotId(String str) {
        this.templateOriginalSlotId = str;
    }

    public final void setTextColor(int i) {
        this.textColor = i;
    }

    public final void setTextExtraList(List<? extends TextExtraStruct> list) {
        this.textExtraList = list;
    }

    public final void setTextLabelDrawableResId(int i) {
        this.textLabelDrawableResId = i;
    }

    public final void setTextLabelHeightInPx(int i) {
        this.textLabelHeightInPx = i;
    }

    public final void setTextMode(int i) {
        this.textMode = i;
    }

    public final void setTextStickerType(Integer num) {
        this.textStickerType = num;
    }

    public final void setTimeRangeType(int i) {
        this.timeRangeType = i;
    }

    @Override // X.C1FGX
    public void setTtsChallenges(List<String> list) {
        this.ttsChallenges = list;
    }

    @Override // com.ss.android.ugc.tools.sticker.model.BaseStickerModel
    public void setUiEndTime(int i) {
        this.uiEndTime = i;
    }

    @Override // com.ss.android.ugc.tools.sticker.model.BaseStickerModel
    public void setUiStartTime(int i) {
        this.uiStartTime = i;
    }

    public final void setUseDefaultFontBackup(boolean z) {
        this.useDefaultFontBackup = z;
    }

    public final void setUseVERender(boolean z) {
        this.useVERender = z;
    }

    @Override // X.C1FGX
    public void setVoiceEffectId(String str) {
        this.voiceEffectId = str;
    }

    public final void setYOffset(int i) {
        this.yOffset = i;
    }

    public void setAudioPathList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.audioPathList = list;
    }

    public final void setBubbleItems(List<? extends InterfaceC735680Smh> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.bubbleItems = list;
    }

    @Override // X.C1FGX
    public void setNleAudioTrackUuid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nleAudioTrackUuid = str;
    }

    @Override // X.C1FGX
    public void setSelectTabName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectTabName = str;
    }

    public final void setTextList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.textList = list;
    }

    public final void setTypeface(Typeface typeface) {
        Intrinsics.checkNotNullParameter(typeface, "<set-?>");
        this.typeface = typeface;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(TextStickerModel.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.tools.sticker.text.TextStickerModel");
        TextStickerModel textStickerModel = (TextStickerModel) obj;
        if (Intrinsics.areEqual(this.textStickerType, textStickerModel.textStickerType) && getCenterX() == textStickerModel.getCenterX() && getCenterY() == textStickerModel.getCenterY() && this.isLeftAxis == textStickerModel.isLeftAxis && this.maxTBPadding == textStickerModel.maxTBPadding && this.canUseUnderLine == textStickerModel.canUseUnderLine && getRotation() == textStickerModel.getRotation() && getScale() == textStickerModel.getScale() && getStartTime() == textStickerModel.getStartTime() && getEndTime() == textStickerModel.getEndTime() && getUiStartTime() == textStickerModel.getUiStartTime() && getUiEndTime() == textStickerModel.getUiEndTime() && this.textMode == textStickerModel.textMode && this.textColor == textStickerModel.textColor && this.applyShadow == textStickerModel.applyShadow && this.alignMode == textStickerModel.alignMode && Intrinsics.areEqual(this.textList, textStickerModel.textList) && this.fontSize == textStickerModel.fontSize && Intrinsics.areEqual(this.fontType, textStickerModel.fontType) && this.strokeWidth == textStickerModel.strokeWidth && getHasReadTextAudio() == textStickerModel.getHasReadTextAudio() && getAudioTrackIndex() == textStickerModel.getAudioTrackIndex() && Intrinsics.areEqual(getNleAudioTrackUuid(), textStickerModel.getNleAudioTrackUuid()) && getAudioTrackDuration() == textStickerModel.getAudioTrackDuration() && Intrinsics.areEqual(getAudioTrackFilePath(), textStickerModel.getAudioTrackFilePath()) && Intrinsics.areEqual(getAudioText(), textStickerModel.getAudioText()) && Intrinsics.areEqual(getAudioPathList(), textStickerModel.getAudioPathList()) && Intrinsics.areEqual(getSpeakerID(), textStickerModel.getSpeakerID()) && this.maxWidth == textStickerModel.maxWidth && this.isDisallowEdit == textStickerModel.isDisallowEdit && this.deletable == textStickerModel.deletable && this.isDisallowAllInteraction == textStickerModel.isDisallowAllInteraction && this.alpha == textStickerModel.alpha && Intrinsics.areEqual(this.typeface, textStickerModel.typeface) && this.extraLineSpacing == textStickerModel.extraLineSpacing && this.yOffset == textStickerModel.yOffset && this.useVERender == textStickerModel.useVERender && Intrinsics.areEqual(this.bubbleItems, textStickerModel.bubbleItems) && Intrinsics.areEqual(this.textExtraList, textStickerModel.textExtraList) && this.isAutoAdd == textStickerModel.isAutoAdd && this.normalizedWidth == textStickerModel.normalizedWidth && this.normalizedHeight == textStickerModel.normalizedHeight && this.useDefaultFontBackup == textStickerModel.useDefaultFontBackup && Intrinsics.areEqual(getVoiceEffectId(), textStickerModel.getVoiceEffectId()) && this.isAIGeneratedText == textStickerModel.isAIGeneratedText && this.aiGeneratedTextCnt == textStickerModel.aiGeneratedTextCnt && Intrinsics.areEqual(getTtsChallenges(), textStickerModel.getTtsChallenges()) && Intrinsics.areEqual(getSelectTabName(), textStickerModel.getSelectTabName()) && isSelfTone() == textStickerModel.isSelfTone() && this.clickAction == textStickerModel.clickAction) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextStickerModel(Integer num, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, int i, int i2, int i3, int i4, int i5, int i6, boolean z3, int i7, List<String> textList, float f6, String str, float f7, boolean z4, int i8, String nleAudioTrackUuid, int i9, String str2, String str3, String str4, String str5, List<String> audioPathList, String str6, boolean z5, int i10, boolean z6, boolean z7, boolean z8, float f8, String str7, int i11, int i12, boolean z9, boolean z10, boolean z11, List<String> list, String selectTabName, long j, int i13, boolean z12, float f9, float f10, String str8, boolean z13, int i14) {
        super(f, f2, f4, f5, i, i2, i3, i4);
        Intrinsics.checkNotNullParameter(textList, "textList");
        Intrinsics.checkNotNullParameter(nleAudioTrackUuid, "nleAudioTrackUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(selectTabName, "selectTabName");
        this.textStickerType = num;
        this.centerX = f;
        this.centerY = f2;
        this.isLeftAxis = z;
        this.maxTBPadding = f3;
        this.canUseUnderLine = z2;
        this.rotation = f4;
        this.scale = f5;
        this.startTime = i;
        this.endTime = i2;
        this.uiStartTime = i3;
        this.uiEndTime = i4;
        this.textMode = i5;
        this.textColor = i6;
        this.applyShadow = z3;
        this.alignMode = i7;
        this.textList = textList;
        this.fontSize = f6;
        this.fontType = str;
        this.strokeWidth = f7;
        this.hasReadTextAudio = z4;
        this.audioTrackIndex = i8;
        this.nleAudioTrackUuid = nleAudioTrackUuid;
        this.audioTrackDuration = i9;
        this.audioTrackFilePath = str2;
        this.templateBindTTSId = str3;
        this.templateOriginalSlotId = str4;
        this.audioText = str5;
        this.audioPathList = audioPathList;
        this.speakerID = str6;
        this.isSelfTone = z5;
        this.maxWidth = i10;
        this.isDisallowEdit = z6;
        this.deletable = z7;
        this.isDisallowAllInteraction = z8;
        this.alpha = f8;
        this.voiceEffectId = str7;
        this.isAIGeneratedText = i11;
        this.aiGeneratedTextCnt = i12;
        this.enableRotate = z9;
        this.enableScale = z10;
        this.enablePan = z11;
        this.ttsChallenges = list;
        this.selectTabName = selectTabName;
        this.createTimeStamp = j;
        this.timeRangeType = i13;
        this.hasEditTime = z12;
        this.normalizedCenterX = f9;
        this.normalizedCenterY = f10;
        this.stickerNleUuid = str8;
        this.isPlaceholder = z13;
        this.clickAction = i14;
        Typeface DEFAULT = Typeface.DEFAULT;
        Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
        this.typeface = DEFAULT;
        this.bubbleItems = CollectionsKt__CollectionsKt.emptyList();
        this.normalizedWidth = 1.0f;
        this.normalizedHeight = 1.0f;
        this.textLabelDrawableResId = -1;
        this.textLabelHeightInPx = -1;
    }
}
